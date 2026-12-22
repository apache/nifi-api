/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.apache.nifi.controller;

import org.apache.nifi.components.state.StateManager;
import org.apache.nifi.kerberos.KerberosContext;
import org.apache.nifi.logging.ComponentLog;

import java.util.Optional;

public interface ControllerServiceInitializationContext extends KerberosContext {

    /**
     * @return the identifier associated with the {@link ControllerService} with
     * which this context is associated
     */
    String getIdentifier();

    /**
     * @return the {@link ControllerServiceLookup} which can be used to obtain
     * Controller Services
     */
    ControllerServiceLookup getControllerServiceLookup();

    /**
     * @return a logger that can be used to log important events in a standard
     * way and generate bulletins when appropriate
     */
    ComponentLog getLogger();

    /**
     * @return the StateManager that can be used to store and retrieve state for this component
     */
    StateManager getStateManager();

    /**
     * @return the {@link NodeTypeProvider} which can be used to detect the node
     * type of this NiFi instance.
     */
    NodeTypeProvider getNodeTypeProvider();

    /**
     * Returns information about the Connector whose managed flow contains the Controller Service. The value is read
     * each time the method is called, so a rename or move is visible on the next call. It is empty while the service
     * is not attached to a Process Group, typically during {@code initialize} of a persisted service; an instance
     * created for configuration verification of a service that is already in a Process Group may resolve it there.
     *
     * @return the owning Connector, or empty if the Controller Service is not part of a Connector's managed flow
     */
    default Optional<ConnectorInfo> getConnectorInfo() {
        return Optional.empty();
    }

    /**
     * Returns the Process Group that is a direct child of the root Process Group and contains the Controller Service,
     * either directly or in a descendant group. The value is read each time the method is called, so a rename or move
     * is visible on the next call. It is empty while the service is not attached to a Process Group, typically during
     * {@code initialize} of a persisted service; an instance created for configuration verification of a service that
     * is already in a Process Group may resolve it there.
     *
     * @return the top-level Process Group, or empty if the Controller Service is in the root Process Group or in a
     * Connector's managed flow
     */
    default Optional<TopLevelProcessGroup> getTopLevelProcessGroup() {
        return Optional.empty();
    }
}
