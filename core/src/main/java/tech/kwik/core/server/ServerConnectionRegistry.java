/*
 * Copyright © 2021, 2022, 2023, 2024, 2025, 2026 Peter Doornbosch
 * Changed for Pic Sync (Dec 25 2026): stateless reset for a connection the server no longer has. See app/picsync/kwik/README.md.
 *
 * This file is part of Kwik, an implementation of the QUIC protocol in Java.
 *
 * Kwik is free software: you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the
 * Free Software Foundation, either version 3 of the License, or (at your option)
 * any later version.
 *
 * Kwik is distributed in the hope that it will be useful, but
 * WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or
 * FITNESS FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for
 * more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with this program. If not, see <http://www.gnu.org/licenses/>.
 */
package tech.kwik.core.server;

import tech.kwik.core.server.impl.ServerConnectionProxy;

import java.util.stream.Stream;

public interface ServerConnectionRegistry {

    void registerConnection(ServerConnectionProxy connection, byte[] connectionId);

    void deregisterConnection(ServerConnectionProxy connection, byte[] connectionId);

    void registerAdditionalConnectionId(byte[] currentConnectionId, byte[] newConnectionId);

    void deregisterConnectionId(byte[] connectionId);

    Stream<ServerConnectionProxy> getAllConnections();

    /**
     * The stateless reset token for one of this server's connection ids (RFC 9000 section 10.3): the same id always
     * gives the same token, so the server can answer a packet for a connection it no longer has. Null when this
     * registry does not derive tokens; a connection then sends random tokens, as before.
     */
    default byte[] statelessResetToken(byte[] connectionId) {
        return null;
    }
}
