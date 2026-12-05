package com.applovin.impl;

import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class n0 extends i5 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f951g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.applovin.impl.sdk.network.a f952h;

    public n0(String str, com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar) {
        super("CommunicatorRequestTask", kVar, str);
        this.f951g = str;
        this.f952h = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.q0().a(new a(this.f952h, this.a, d()));
    }

    public class a extends l6 {
        public a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar, boolean z) {
            super(aVar, kVar, z);
        }

        @Override // com.applovin.impl.l6, com.applovin.impl.q0.e
        public void a(String str, JSONObject jSONObject, int i2) {
            this.a.t().a(n0.this.f951g, n0.this.f952h.f(), i2, jSONObject, null, true);
        }

        @Override // com.applovin.impl.l6, com.applovin.impl.q0.e
        public void a(String str, int i2, String str2, JSONObject jSONObject) {
            this.a.t().a(n0.this.f951g, n0.this.f952h.f(), i2, jSONObject, str2, false);
        }
    }
}
