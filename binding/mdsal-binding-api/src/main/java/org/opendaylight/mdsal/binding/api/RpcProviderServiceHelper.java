/*
 * Copyright (c) 2026 PANTHEON.tech, s.r.o. and others.  All rights reserved.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License v1.0 which accompanies this distribution,
 * and is available at http://www.eclipse.org/legal/epl-v10.html
 */
package org.opendaylight.mdsal.binding.api;

import com.google.common.collect.ImmutableClassToInstanceMap;
import java.util.Collection;
import org.eclipse.jdt.annotation.NonNull;
import org.opendaylight.yangtools.binding.Rpc;

final class RpcProviderServiceHelper {
    private RpcProviderServiceHelper() {
        // hidden on purpose
    }

    @SuppressWarnings("unchecked")
    static @NonNull ImmutableClassToInstanceMap<Rpc<?, ?>> indexImplementations(final Collection<Rpc<?, ?>> impls) {
        final var builder = ImmutableClassToInstanceMap.<Rpc<?, ?>>builder();
        for (var impl : impls) {
            builder.put((Class<Rpc<?, ?>>) impl.implementedInterface(), impl);
        }
        return builder.build();
    }
}
