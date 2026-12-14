package com.google.common.graph;

import com.google.common.annotations.Beta;
import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* JADX INFO: loaded from: classes5.dex */
@Beta
@ElementTypesAreNonnullByDefault
public interface MutableNetwork<N, E> extends Network<N, E> {
    @CanIgnoreReturnValue
    boolean addEdge(EndpointPair<N> endpointPair, E e7);

    @CanIgnoreReturnValue
    boolean addEdge(N n6, N n7, E e7);

    @CanIgnoreReturnValue
    boolean addNode(N n6);

    @CanIgnoreReturnValue
    boolean removeEdge(E e7);

    @CanIgnoreReturnValue
    boolean removeNode(N n6);
}
