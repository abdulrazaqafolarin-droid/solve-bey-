package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
@ElementTypesAreNonnullByDefault
final class StandardMutableNetwork<N, E> extends StandardNetwork<N, E> implements MutableNetwork<N, E> {
    public StandardMutableNetwork(NetworkBuilder<? super N, ? super E> networkBuilder) {
        super(networkBuilder);
    }

    @Override // com.google.common.graph.MutableNetwork
    @CanIgnoreReturnValue
    public boolean addEdge(N n, N n2, E e) {
        Preconditions.checkNotNull(n, "nodeU");
        Preconditions.checkNotNull(n2, "nodeV");
        Preconditions.checkNotNull(e, "edge");
        if (e(e)) {
            EndpointPair<N> endpointPairIncidentNodes = incidentNodes(e);
            EndpointPair endpointPairB = EndpointPair.b(this, n, n2);
            Preconditions.checkArgument(endpointPairIncidentNodes.equals(endpointPairB), "Edge %s already exists between the following nodes: %s, so it cannot be reused to connect the following nodes: %s.", e, endpointPairIncidentNodes, endpointPairB);
            return false;
        }
        NetworkConnections<N, E> networkConnectionsE = this.f.e(n);
        if (!allowsParallelEdges()) {
            Preconditions.checkArgument(networkConnectionsE == null || !networkConnectionsE.b().contains(n2), "Nodes %s and %s are already connected by a different edge. To construct a graph that allows parallel edges, call allowsParallelEdges(true) on the Builder.", n, n2);
        }
        boolean zEquals = n.equals(n2);
        if (!allowsSelfLoops()) {
            Preconditions.checkArgument(!zEquals, "Cannot add self-loop edge on node %s, as self-loops are not allowed. To construct a graph that allows self-loops, call allowsSelfLoops(true) on the Builder.", n);
        }
        if (networkConnectionsE == null) {
            networkConnectionsE = g(n);
        }
        networkConnectionsE.i(e, n2);
        NetworkConnections<N, E> networkConnectionsE2 = this.f.e(n2);
        if (networkConnectionsE2 == null) {
            networkConnectionsE2 = g(n2);
        }
        networkConnectionsE2.j(e, n, zEquals);
        this.g.h(e, n);
        return true;
    }

    @Override // com.google.common.graph.MutableNetwork
    @CanIgnoreReturnValue
    public boolean addNode(N n) {
        Preconditions.checkNotNull(n, "node");
        if (f(n)) {
            return false;
        }
        g(n);
        return true;
    }

    @CanIgnoreReturnValue
    public final NetworkConnections<N, E> g(N n) {
        NetworkConnections<N, E> networkConnectionsH = h();
        Preconditions.checkState(this.f.h(n, networkConnectionsH) == null);
        return networkConnectionsH;
    }

    public final NetworkConnections<N, E> h() {
        if (isDirected()) {
            return allowsParallelEdges() ? DirectedMultiNetworkConnections.p() : DirectedNetworkConnections.n();
        }
        return allowsParallelEdges() ? UndirectedMultiNetworkConnections.p() : UndirectedNetworkConnections.m();
    }

    @Override // com.google.common.graph.MutableNetwork
    @CanIgnoreReturnValue
    public boolean removeEdge(E e) {
        Preconditions.checkNotNull(e, "edge");
        N nE = this.g.e(e);
        boolean z = false;
        if (nE == null) {
            return false;
        }
        NetworkConnections<N, E> networkConnectionsE = this.f.e(nE);
        Objects.requireNonNull(networkConnectionsE);
        NetworkConnections<N, E> networkConnections = networkConnectionsE;
        N nD = networkConnections.d(e);
        NetworkConnections<N, E> networkConnectionsE2 = this.f.e(nD);
        Objects.requireNonNull(networkConnectionsE2);
        NetworkConnections<N, E> networkConnections2 = networkConnectionsE2;
        networkConnections.f(e);
        if (allowsSelfLoops() && nE.equals(nD)) {
            z = true;
        }
        networkConnections2.h(e, z);
        this.g.i(e);
        return true;
    }

    @Override // com.google.common.graph.MutableNetwork
    @CanIgnoreReturnValue
    public boolean removeNode(N n) {
        Preconditions.checkNotNull(n, "node");
        NetworkConnections<N, E> networkConnectionsE = this.f.e(n);
        if (networkConnectionsE == null) {
            return false;
        }
        UnmodifiableIterator<E> it = ImmutableList.copyOf((Collection) networkConnectionsE.k()).iterator();
        while (it.hasNext()) {
            removeEdge(it.next());
        }
        this.f.i(n);
        return true;
    }

    @Override // com.google.common.graph.MutableNetwork
    @CanIgnoreReturnValue
    public boolean addEdge(EndpointPair<N> endpointPair, E e) {
        validateEndpoints(endpointPair);
        return addEdge(endpointPair.nodeU(), endpointPair.nodeV(), e);
    }
}
