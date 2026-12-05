package com.azure.core.util.paging;

import java.util.function.Predicate;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
class ContinuationState<C> {
    public final Predicate<C> a;
    public C b;
    public boolean c;

    public ContinuationState(C c, Predicate<C> predicate) {
        this.b = c;
        this.a = predicate;
    }

    public C a() {
        return this.b;
    }

    public boolean b() {
        return this.c;
    }

    public void c(C c) {
        this.c = !this.a.test(c);
        this.b = c;
    }
}
