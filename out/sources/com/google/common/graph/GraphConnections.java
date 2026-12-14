package com.google.common.graph;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes5.dex */
@ElementTypesAreNonnullByDefault
interface GraphConnections<N, V> {
    void addPredecessor(N n6, V v6);

    @CanIgnoreReturnValue
    @CheckForNull
    V addSuccessor(N n6, V v6);

    Set<N> adjacentNodes();

    Iterator<EndpointPair<N>> incidentEdgeIterator(N n6);

    Set<N> predecessors();

    void removePredecessor(N n6);

    @CanIgnoreReturnValue
    @CheckForNull
    V removeSuccessor(N n6);

    Set<N> successors();

    @CheckForNull
    V value(N n6);
}
