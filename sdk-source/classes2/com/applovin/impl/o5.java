package com.applovin.impl;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class o5 extends i5 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f968g;

    public interface a {
        void a(v.a aVar);
    }

    public o5(com.applovin.impl.sdk.k kVar, a aVar) {
        super("TaskCollectAdvertisingId", kVar, true);
        this.f968g = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f968g.a(this.a.A().f());
    }
}
