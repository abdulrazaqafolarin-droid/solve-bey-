package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Collection;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
@ElementTypesAreNonnullByDefault
final class StandardMutableValueGraph<N, V> extends StandardValueGraph<N, V> implements MutableValueGraph<N, V> {
    public final ElementOrder<N> f;

    public StandardMutableValueGraph(AbstractGraphBuilder<? super N> abstractGraphBuilder) {
        super(abstractGraphBuilder);
        this.f = (ElementOrder<N>) abstractGraphBuilder.d.a();
    }

    @Override // com.google.common.graph.MutableValueGraph
    @CanIgnoreReturnValue
    public boolean addNode(N n) {
        Preconditions.checkNotNull(n, "node");
        if (e(n)) {
            return false;
        }
        h(n);
        return true;
    }

    @CanIgnoreReturnValue
    public final GraphConnections<N, V> h(N n) {
        GraphConnections<N, V> graphConnectionsI = i();
        Preconditions.checkState(this.d.h(n, graphConnectionsI) == null);
        return graphConnectionsI;
    }

    public final GraphConnections<N, V> i() {
        return isDirected() ? DirectedGraphConnections.x(this.f) : UndirectedGraphConnections.l(this.f);
    }

    @Override // com.google.common.graph.AbstractValueGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    public ElementOrder<N> incidentEdgeOrder() {
        return this.f;
    }

    @Override // com.google.common.graph.MutableValueGraph
    @CanIgnoreReturnValue
    @CheckForNull
    public V putEdgeValue(N n, N n2, V v) {
        Preconditions.checkNotNull(n, "nodeU");
        Preconditions.checkNotNull(n2, "nodeV");
        Preconditions.checkNotNull(v, FirebaseAnalytics.Param.VALUE);
        if (!allowsSelfLoops()) {
            Preconditions.checkArgument(!n.equals(n2), "Cannot add self-loop edge on node %s, as self-loops are not allowed. To construct a graph that allows self-loops, call allowsSelfLoops(true) on the Builder.", n);
        }
        GraphConnections<N, V> graphConnectionsE = this.d.e(n);
        if (graphConnectionsE == null) {
            graphConnectionsE = h(n);
        }
        V vI = graphConnectionsE.i(n2, v);
        GraphConnections<N, V> graphConnectionsE2 = this.d.e(n2);
        if (graphConnectionsE2 == null) {
            graphConnectionsE2 = h(n2);
        }
        graphConnectionsE2.d(n, v);
        if (vI == null) {
            long j = this.e + 1;
            this.e = j;
            Graphs.e(j);
        }
        return vI;
    }

    @Override // com.google.common.graph.MutableValueGraph
    @CanIgnoreReturnValue
    @CheckForNull
    public V removeEdge(N n, N n2) {
        Preconditions.checkNotNull(n, "nodeU");
        Preconditions.checkNotNull(n2, "nodeV");
        GraphConnections<N, V> graphConnectionsE = this.d.e(n);
        GraphConnections<N, V> graphConnectionsE2 = this.d.e(n2);
        if (graphConnectionsE == null || graphConnectionsE2 == null) {
            return null;
        }
        V vF = graphConnectionsE.f(n2);
        if (vF != null) {
            graphConnectionsE2.g(n);
            long j = this.e - 1;
            this.e = j;
            Graphs.c(j);
        }
        return vF;
    }

    @Override // com.google.common.graph.MutableValueGraph
    @CanIgnoreReturnValue
    public boolean removeNode(N n) {
        Preconditions.checkNotNull(n, "node");
        GraphConnections graphConnections = (GraphConnections<N, V>) this.d.e(n);
        if (graphConnections == null) {
            return false;
        }
        if (allowsSelfLoops() && graphConnections.f(n) != null) {
            graphConnections.g(n);
            this.e--;
        }
        UnmodifiableIterator it = ImmutableList.copyOf((Collection) graphConnections.b()).iterator();
        while (it.hasNext()) {
            E next = it.next();
            GraphConnections<N, V> graphConnectionsG = this.d.g(next);
            Objects.requireNonNull(graphConnectionsG);
            graphConnectionsG.g(n);
            Objects.requireNonNull(graphConnections.f(next));
            this.e--;
        }
        if (isDirected()) {
            UnmodifiableIterator it2 = ImmutableList.copyOf((Collection) graphConnections.c()).iterator();
            while (it2.hasNext()) {
                E next2 = it2.next();
                GraphConnections<N, V> graphConnectionsG2 = this.d.g(next2);
                Objects.requireNonNull(graphConnectionsG2);
                Preconditions.checkState(graphConnectionsG2.f(n) != null);
                graphConnections.g(next2);
                this.e--;
            }
        }
        this.d.i(n);
        Graphs.c(this.e);
        return true;
    }

    @Override // com.google.common.graph.MutableValueGraph
    @CanIgnoreReturnValue
    @CheckForNull
    public V removeEdge(EndpointPair<N> endpointPair) {
        validateEndpoints(endpointPair);
        return removeEdge(endpointPair.nodeU(), endpointPair.nodeV());
    }

    @Override // com.google.common.graph.MutableValueGraph
    @CanIgnoreReturnValue
    @CheckForNull
    public V putEdgeValue(EndpointPair<N> endpointPair, V v) {
        validateEndpoints(endpointPair);
        return putEdgeValue(endpointPair.nodeU(), endpointPair.nodeV(), v);
    }
}
