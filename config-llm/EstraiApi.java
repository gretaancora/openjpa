import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

import javax.lang.model.element.Modifier;
import javax.tools.JavaCompiler;
import javax.tools.ToolProvider;

import com.sun.source.tree.BlockTree;
import com.sun.source.tree.ClassTree;
import com.sun.source.tree.CompilationUnitTree;
import com.sun.source.tree.MethodTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.VariableTree;
import com.sun.source.util.JavacTask;
import com.sun.source.util.SourcePositions;
import com.sun.source.util.Trees;

/**
 * Stampa le API di uno o piu' file Java: firme e Javadoc, senza corpi dei metodi e senza membri
 * privati. Le costanti (static final) tengono il valore. Non interpreta nulla: taglia il sorgente.
 *
 * Uso: java EstraiApi.java ARGOMENTO...
 *   File.java          tutte le API
 *   File.java+m1,m2    tutte le API, piu' la firma dei metodi privati m1 e m2
 *   File.java:m1,m2    solo i metodi m1 e m2 (il costruttore si chiama <init>)
 */
public class EstraiApi {

    private record Taglio(int da, int a, String testo) {
    }

    private static Set<String> privati;
    private static Set<String> soli;
    private static String src;
    private static SourcePositions pos;
    private static CompilationUnitTree unita;
    private static List<Taglio> tagli;

    public static void main(String[] args) throws Exception {
        JavaCompiler javac = ToolProvider.getSystemJavaCompiler();
        var gestore = javac.getStandardFileManager(null, null, null);
        for (String arg : args) {
            String[] parti = arg.split("\\.java", 2);
            Path p = Path.of(parti[0] + ".java");
            Set<String> nomi = parti[1].isEmpty() ? Set.of() : Set.of(parti[1].substring(1).split(","));
            privati = parti[1].startsWith("+") ? nomi : Set.of();
            soli = parti[1].startsWith(":") ? nomi : null;
            var task = (JavacTask) javac.getTask(null, gestore, null, List.of("-proc:none"), null,
                gestore.getJavaFileObjects(p));
            unita = task.parse().iterator().next();
            pos = Trees.instance(task).getSourcePositions();
            src = Files.readString(p);
            tagli = new ArrayList<>();
            // via la licenza: tutto cio' che precede "package"
            tagli.add(new Taglio(0, inizio(unita.getPackage()), ""));
            for (Tree t : unita.getImports()) {
                togli(t); // il package di ogni tipo si legge nella sua sezione
            }
            for (Tree t : unita.getTypeDecls()) {
                if (t instanceof ClassTree c) {
                    visita(c);
                }
            }
            tagli.sort(Comparator.comparingInt(Taglio::da));
            StringBuilder out = new StringBuilder();
            int cur = 0;
            for (Taglio t : tagli) {
                if (t.da() < cur) {
                    continue;
                }
                out.append(src, cur, t.da()).append(t.testo());
                cur = t.a();
            }
            out.append(src.substring(cur));
            if (soli != null) { // restano solo commenti di campi tolti
                out = new StringBuilder(out.toString().replaceAll("(?m)^\\s*//.*$", ""));
            }
            System.out.println("// ===== " + p.getFileName()
                + (soli == null ? "" : " (selected methods only)") + " =====");
            System.out.println(out.toString().replaceAll("[ \\t]+\\n", "\n").replaceAll("\\n{3,}", "\n\n").strip());
            System.out.println();
        }
    }

    private static void visita(ClassTree c) {
        boolean interfaccia = c.getKind() == Tree.Kind.INTERFACE || c.getKind() == Tree.Kind.ANNOTATION_TYPE;
        for (Tree m : c.getMembers()) {
            if (pos.getEndPosition(unita, m) < 0 || inizio(m) < 0) {
                continue; // costruttore implicito
            }
            if (soli != null && !(m instanceof MethodTree x && soli.contains(x.getName().toString()))) {
                togli(m);
                continue;
            }
            if (m instanceof MethodTree x) {
                boolean privato = x.getModifiers().getFlags().contains(Modifier.PRIVATE);
                if (privato && !privati.contains(x.getName().toString())) {
                    togli(m);
                } else if (x.getBody() != null) {
                    tagli.add(new Taglio(inizio(x.getBody()), fine(x.getBody()), ";"));
                }
            } else if (m instanceof VariableTree x) {
                Set<Modifier> f = x.getModifiers().getFlags();
                if (f.contains(Modifier.PRIVATE)) {
                    togli(m);
                } else if (x.getInitializer() != null && !interfaccia && !f.contains(Modifier.FINAL)
                    && c.getKind() != Tree.Kind.ENUM) {
                    int uguale = src.lastIndexOf('=', inizio(x.getInitializer()));
                    tagli.add(new Taglio(uguale, fine(x.getInitializer()), ""));
                }
            } else if (m instanceof BlockTree) {
                togli(m);
            } else if (m instanceof ClassTree x) {
                if (x.getModifiers().getFlags().contains(Modifier.PRIVATE)) {
                    togli(m);
                } else {
                    visita(x);
                }
            }
        }
    }

    /** Toglie un membro con il commento che lo precede. */
    private static void togli(Tree t) {
        int da = inizio(t);
        int i = da - 1;
        while (i >= 0 && Character.isWhitespace(src.charAt(i))) {
            i--;
        }
        if (i > 0 && src.charAt(i) == '/' && src.charAt(i - 1) == '*') {
            da = src.lastIndexOf("/*", i - 2);
        }
        tagli.add(new Taglio(da, fine(t), ""));
    }

    private static int inizio(Tree t) {
        return (int) pos.getStartPosition(unita, t);
    }

    private static int fine(Tree t) {
        return (int) pos.getEndPosition(unita, t);
    }
}
