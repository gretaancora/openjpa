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
package org.apache.openjpa.persistence.startcallback;

/**
 * Entity listener il cui metodo riceve un tipo che non e' un supertipo di nessuna entita' dei test:
 * firma non ammessa per un callback di un listener (Jakarta Persistence 3.2, par. 3.6.2).
 */
public class AscoltatoreAltroTipo {

    public void primaDiSalvare(Integer valore) {
    }
}
