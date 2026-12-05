package com.applovin.impl;

import android.content.Context;
import android.text.SpannedString;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.azure.core.implementation.logging.DefaultLogger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
class m extends s2 {
    private final n e;
    private final o f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i8 f887g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f888h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f889i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f890j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List f891k;

    public enum a {
        INFO,
        BIDDERS,
        WATERFALL,
        COUNT
    }

    public class b extends z3 {
        private final i8 p;

        public b(i8 i8Var, String str, boolean z) {
            super(i8Var.b().d(), m.this.a);
            this.p = i8Var;
            this.c = StringUtils.createSpannedString(i8Var.b().a(), -16777216, 18, 1);
            this.d = !TextUtils.isEmpty(str) ? new SpannedString(str) : null;
            this.b = z;
        }

        @Override // com.applovin.impl.r2
        public int g() {
            return -12303292;
        }

        @Override // com.applovin.impl.z3, com.applovin.impl.r2
        public boolean o() {
            return this.b;
        }

        public i8 v() {
            return this.p;
        }
    }

    public m(n nVar, o oVar, i8 i8Var, Context context) {
        super(context);
        this.e = nVar;
        this.f887g = i8Var;
        this.f = oVar != null ? oVar : nVar.f();
        this.f888h = oVar != null ? oVar.c() : nVar.d();
        this.f889i = h();
        this.f890j = e();
        this.f891k = l();
        notifyDataSetChanged();
    }

    private r2 f() {
        return r2.a().d("AB Test Experiment Name").c(j().b()).a();
    }

    private r2 g() {
        return r2.a().d("ID").c(this.e.c()).a();
    }

    private List h() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(g());
        arrayList.add(d());
        if (this.f.b() != null) {
            arrayList.add(f());
        }
        if (this.f887g != null) {
            arrayList.add(i());
        }
        return arrayList;
    }

    private r2 i() {
        return r2.a().d("Selected Network").c(this.f887g.b().a()).a();
    }

    private List l() {
        i8 i8Var = this.f887g;
        if (i8Var != null && i8Var.d()) {
            return new ArrayList();
        }
        List<i8> listE = this.f.e();
        ArrayList arrayList = new ArrayList(listE.size());
        for (i8 i8Var2 : listE) {
            i8 i8Var3 = this.f887g;
            if (i8Var3 == null || i8Var3.b().c().equals(i8Var2.b().c())) {
                arrayList.add(new b(i8Var2, null, this.f887g == null));
                for (a4 a4Var : i8Var2.c()) {
                    arrayList.add(r2.a().d(a4Var.a()).c(a4Var.b()).b(true).a());
                }
            }
        }
        return arrayList;
    }

    @Override // com.applovin.impl.s2
    public int b() {
        return a.COUNT.ordinal();
    }

    @Override // com.applovin.impl.s2
    public List c(int i2) {
        if (i2 == a.INFO.ordinal()) {
            return this.f889i;
        }
        return i2 == a.BIDDERS.ordinal() ? this.f890j : this.f891k;
    }

    @Override // com.applovin.impl.s2
    public int d(int i2) {
        if (i2 == a.INFO.ordinal()) {
            return this.f889i.size();
        }
        return i2 == a.BIDDERS.ordinal() ? this.f890j.size() : this.f891k.size();
    }

    @Override // com.applovin.impl.s2
    public r2 e(int i2) {
        if (i2 == a.INFO.ordinal()) {
            return new v4(DefaultLogger.INFO);
        }
        return i2 == a.BIDDERS.ordinal() ? new v4("BIDDERS") : new v4("WATERFALL");
    }

    public o j() {
        return this.f;
    }

    public String k() {
        return this.f888h;
    }

    private r2 d() {
        return r2.a().d("Ad Format").c(this.e.b()).a();
    }

    private List e() {
        i8 i8Var = this.f887g;
        if (i8Var != null && !i8Var.d()) {
            return new ArrayList();
        }
        List<i8> listA = this.f.a();
        ArrayList arrayList = new ArrayList(listA.size());
        for (i8 i8Var2 : listA) {
            i8 i8Var3 = this.f887g;
            if (i8Var3 == null || i8Var3.b().c().equals(i8Var2.b().c())) {
                arrayList.add(new b(i8Var2, i8Var2.a() != null ? i8Var2.a().a() : "", this.f887g == null));
            }
        }
        return arrayList;
    }
}
