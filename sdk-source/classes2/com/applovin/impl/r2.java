package com.applovin.impl;

import android.content.Context;
import android.text.SpannedString;
import android.text.TextUtils;
import com.applovin.sdk.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class r2 {
    protected c a;
    protected boolean b;
    protected SpannedString c;
    protected SpannedString d;
    protected String e;
    protected String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f997g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f998h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f999i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f1000j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected int f1001k;
    protected int l;
    protected boolean m;

    public static class b {
        final c a;
        boolean b;
        SpannedString c;
        SpannedString d;
        String e;
        String f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f1002g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f1003h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f1004i = -16777216;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f1005j = -16777216;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f1006k = 0;
        int l = 0;
        boolean m;

        public b(c cVar) {
            this.a = cVar;
        }

        public b a(boolean z) {
            this.b = z;
            return this;
        }

        public b b(SpannedString spannedString) {
            this.c = spannedString;
            return this;
        }

        public b c(String str) {
            return a(!TextUtils.isEmpty(str) ? new SpannedString(str) : null);
        }

        public b d(String str) {
            return b(!TextUtils.isEmpty(str) ? new SpannedString(str) : null);
        }

        public b a(SpannedString spannedString) {
            this.d = spannedString;
            return this;
        }

        public b b(String str) {
            this.e = str;
            return this;
        }

        public b a(String str) {
            this.f = str;
            return this;
        }

        public b b(int i2) {
            this.l = i2;
            return this;
        }

        public b c(int i2) {
            this.f1005j = i2;
            return this;
        }

        public b d(int i2) {
            this.f1004i = i2;
            return this;
        }

        public b a(int i2) {
            this.f1003h = i2;
            return this;
        }

        public b b(boolean z) {
            this.m = z;
            return this;
        }

        public b a(Context context) {
            this.f1003h = R.drawable.applovin_ic_disclosure_arrow;
            this.l = m0.a(R.color.applovin_sdk_disclosureButtonColor, context);
            return this;
        }

        public r2 a() {
            return new r2(this);
        }
    }

    public enum c {
        SECTION(0),
        SECTION_CENTERED(1),
        SIMPLE(2),
        DETAIL(3),
        RIGHT_DETAIL(4),
        COUNT(5);

        private final int a;

        c(int i2) {
            this.a = i2;
        }

        public int b() {
            if (this == SECTION) {
                return R.layout.mediation_debugger_list_section;
            }
            if (this == SECTION_CENTERED) {
                return R.layout.mediation_debugger_list_section_centered;
            }
            if (this == SIMPLE) {
                return android.R.layout.simple_list_item_1;
            }
            return this == DETAIL ? R.layout.applovin_debugger_list_item_detail : R.layout.mediation_debugger_list_item_right_detail;
        }

        public int c() {
            return this.a;
        }
    }

    public static b a() {
        return a(c.RIGHT_DETAIL);
    }

    public static int n() {
        return c.COUNT.c();
    }

    public String b() {
        return this.f;
    }

    public String c() {
        return this.e;
    }

    public int d() {
        return this.f998h;
    }

    public int e() {
        return this.l;
    }

    public SpannedString f() {
        return this.d;
    }

    public int g() {
        return this.f1000j;
    }

    public int h() {
        return this.f997g;
    }

    public int i() {
        return this.f1001k;
    }

    public int j() {
        return this.a.b();
    }

    public SpannedString k() {
        return this.c;
    }

    public int l() {
        return this.f999i;
    }

    public int m() {
        return this.a.c();
    }

    public boolean o() {
        return this.b;
    }

    public boolean p() {
        return this.m;
    }

    public r2(c cVar) {
        this.f997g = 0;
        this.f998h = 0;
        this.f999i = -16777216;
        this.f1000j = -16777216;
        this.f1001k = 0;
        this.l = 0;
        this.a = cVar;
    }

    public static b a(c cVar) {
        return new b(cVar);
    }

    private r2(b bVar) {
        this.f997g = 0;
        this.f998h = 0;
        this.f999i = -16777216;
        this.f1000j = -16777216;
        this.f1001k = 0;
        this.l = 0;
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
        this.f997g = bVar.f1002g;
        this.f998h = bVar.f1003h;
        this.f999i = bVar.f1004i;
        this.f1000j = bVar.f1005j;
        this.f1001k = bVar.f1006k;
        this.l = bVar.l;
        this.m = bVar.m;
    }
}
