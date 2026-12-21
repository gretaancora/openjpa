/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */
package org.apache.openjpa.persistence.parsefield;

import jakarta.persistence.Transient;

/**
 * Entita' usata in XMLPersistenceMetaDataParserParseFieldTest: codice e' sia campo sia proprieta',
 * descrizione solo campo, prezzo solo proprieta', cache e nota non sono persistenti (transient di
 * Java e @Transient).
 */
public class Prodotto {

    private long codice;

    private String descrizione;

    private transient int cache;

    @Transient
    private String nota;

    public long getCodice() {
        return codice;
    }

    public void setCodice(long codice) {
        this.codice = codice;
    }

    public double getPrezzo() {
        return 0;
    }

    public void setPrezzo(double prezzo) {
    }
}
