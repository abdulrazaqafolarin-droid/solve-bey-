package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.sdk.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public abstract class l0 extends n3 {
    private com.applovin.impl.sdk.k a;
    private s2 b;

    public class a extends s2 {
        final /* synthetic */ List e;
        final /* synthetic */ List f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ List f869g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ List f870h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ List f871i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, List list, List list2, List list3, List list4, List list5) {
            super(context);
            this.e = list;
            this.f = list2;
            this.f869g = list3;
            this.f870h = list4;
            this.f871i = list5;
        }

        @Override // com.applovin.impl.s2
        public int b() {
            return c.values().length;
        }

        @Override // com.applovin.impl.s2
        public List c(int i2) {
            List list;
            boolean z = true;
            if (i2 == c.MISSING_TC_NETWORKS.ordinal()) {
                list = this.e;
            } else if (i2 == c.MISSING_AC_NETWORKS.ordinal()) {
                list = this.f;
            } else {
                z = false;
                if (i2 == c.LISTED_TC_NETWORKS.ordinal()) {
                    list = this.f869g;
                } else {
                    list = i2 == c.LISTED_AC_NETWORKS.ordinal() ? this.f870h : this.f871i;
                }
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(l0.this.a((a7) it.next(), z));
            }
            return arrayList;
        }

        @Override // com.applovin.impl.s2
        public int d(int i2) {
            if (i2 == c.MISSING_TC_NETWORKS.ordinal()) {
                return this.e.size();
            }
            if (i2 == c.MISSING_AC_NETWORKS.ordinal()) {
                return this.f.size();
            }
            if (i2 == c.LISTED_TC_NETWORKS.ordinal()) {
                return this.f869g.size();
            }
            return i2 == c.LISTED_AC_NETWORKS.ordinal() ? this.f870h.size() : this.f871i.size();
        }

        @Override // com.applovin.impl.s2
        public r2 e(int i2) {
            if (i2 == c.MISSING_TC_NETWORKS.ordinal()) {
                return new v4("MISSING TCF VENDORS (TC STRING)");
            }
            if (i2 == c.MISSING_AC_NETWORKS.ordinal()) {
                return new v4("MISSING ATP NETWORKS (AC STRING)");
            }
            if (i2 == c.LISTED_TC_NETWORKS.ordinal()) {
                return new v4("LISTED TCF VENDORS (TC STRING)");
            }
            return i2 == c.LISTED_AC_NETWORKS.ordinal() ? new v4("LISTED ATP NETWORKS (AC STRING)") : new v4("NON-CONFIGURABLE NETWORKS");
        }
    }

    public class b implements s2.a {
        public b() {
        }

        @Override // com.applovin.impl.s2.a
        public void a(j2 j2Var, r2 r2Var) {
            n7.a(r2Var.c(), r2Var.b(), l0.this);
        }
    }

    public enum c {
        MISSING_TC_NETWORKS,
        MISSING_AC_NETWORKS,
        LISTED_TC_NETWORKS,
        LISTED_AC_NETWORKS,
        OTHER_NETWORKS
    }

    @Override // com.applovin.impl.n3
    public com.applovin.impl.sdk.k getSdk() {
        return this.a;
    }

    public void initialize(List<a7> list, List<a7> list2, List<a7> list3, List<a7> list4, List<a7> list5, com.applovin.impl.sdk.k kVar) {
        this.a = kVar;
        a aVar = new a(this, list, list2, list3, list4, list5);
        this.b = aVar;
        aVar.a(new b());
        this.b.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.n3, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mediation_debugger_list_view);
        setTitle("Configured CMP Networks");
        ((ListView) findViewById(R.id.listView)).setAdapter((ListAdapter) this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public r2 a(a7 a7Var, boolean z) {
        r2.b bVarA = r2.a();
        boolean zB = this.a.r0().b();
        a7.a aVarF = a7Var.f();
        a7.a aVar = a7.a.TCF_VENDOR;
        if (aVarF == aVar || (a7Var.f() == a7.a.ATP_NETWORK && zB)) {
            String strC = a7Var.c();
            String str = a7Var.f() == aVar ? "IAB Vendor ID: " : "Google ATP ID: ";
            bVarA.d(strC).d(z ? -65536 : -16777216).b(strC).a(str + a7Var.d()).a(true);
        } else {
            bVarA.d(a7Var.b());
        }
        return bVarA.a();
    }
}
