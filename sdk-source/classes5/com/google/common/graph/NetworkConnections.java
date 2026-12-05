package com.google.common.graph;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
@ElementTypesAreNonnullByDefault
interface NetworkConnections<N, E> {
    Set<N> a();

    Set<N> b();

    Set<N> c();

    N d(E e);

    Set<E> e();

    @CanIgnoreReturnValue
    N f(E e);

    Set<E> g();

    @CanIgnoreReturnValue
    @CheckForNull
    N h(E e, boolean z);

    void i(E e, N n);

    void j(E e, N n, boolean z);

    Set<E> k();

    Set<E> l(N n);
}
