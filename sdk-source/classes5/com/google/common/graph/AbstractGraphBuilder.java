package com.google.common.graph;

import com.google.common.base.Optional;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
@ElementTypesAreNonnullByDefault
abstract class AbstractGraphBuilder<N> {
    public final boolean a;
    public boolean b = false;
    public ElementOrder<N> c = ElementOrder.insertion();
    public ElementOrder<N> d = ElementOrder.unordered();
    public Optional<Integer> e = Optional.absent();

    public AbstractGraphBuilder(boolean z) {
        this.a = z;
    }
}
