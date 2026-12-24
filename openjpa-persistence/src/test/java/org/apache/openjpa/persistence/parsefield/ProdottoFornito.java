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

import java.util.Map;

import jakarta.persistence.Transient;

/**
 * Entita' usata nella suite di mutation testing di parseField: fornitore e perReparto sono relazioni non
 * persistenti per le annotazioni (@Transient), che l'XML puo' rendere persistenti; colore ha per
 * tipo un'interfaccia.
 */
public class ProdottoFornito {

    private long codice;

    private Colore colore;

    @Transient
    private Fornitore fornitore;

    @Transient
    private Map<Reparto, Fornitore> perReparto;
}
