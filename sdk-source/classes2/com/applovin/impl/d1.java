package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class d1 extends s2 {
    private com.applovin.impl.sdk.k e;
    private List f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f759g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List f760h;

    public enum a {
        RECENT_ADS,
        COUNT
    }

    public d1(Context context) {
        super(context);
        this.f759g = new AtomicBoolean();
        this.f760h = new ArrayList();
    }

    public void a(List list, com.applovin.impl.sdk.k kVar) {
        Activity activityU0;
        this.e = kVar;
        this.f = list;
        if (!(this.a instanceof Activity) && (activityU0 = kVar.u0()) != null) {
            this.a = activityU0;
        }
        if (list != null && this.f759g.compareAndSet(false, true)) {
            this.f760h = a(this.f);
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.n9
            @Override // java.lang.Runnable
            public final void run() {
                this.a.notifyDataSetChanged();
            }
        });
    }

    @Override // com.applovin.impl.s2
    public int b() {
        return a.COUNT.ordinal();
    }

    @Override // com.applovin.impl.s2
    public List c(int i2) {
        return this.f760h;
    }

    public List d() {
        return this.f;
    }

    public com.applovin.impl.sdk.k e() {
        return this.e;
    }

    public boolean f() {
        return this.f760h.size() == 0;
    }

    public void g() {
        this.f759g.compareAndSet(true, false);
    }

    public String toString() {
        return "CreativeDebuggerListAdapter{isInitialized=" + this.f759g.get() + "}";
    }

    @Override // com.applovin.impl.s2
    public int d(int i2) {
        return this.f760h.size();
    }

    @Override // com.applovin.impl.s2
    public r2 e(int i2) {
        return new v4("RECENT ADS");
    }

    private List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new p1((q1) it.next(), this.a));
        }
        return arrayList;
    }
}
