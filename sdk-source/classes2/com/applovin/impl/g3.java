package com.applovin.impl;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.sdk.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class g3 extends s2 {
    private final e3 e;
    private List f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f814g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f815h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f816i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f817j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private SpannedString f818k;

    public enum a {
        INTEGRATIONS,
        PERMISSIONS,
        CONFIGURATION,
        DEPENDENCIES,
        TEST_ADS,
        COUNT
    }

    public g3(e3 e3Var, Context context) {
        super(context);
        this.e = e3Var;
        if (e3Var.q() == e3.a.INVALID_INTEGRATION) {
            SpannableString spannableString = new SpannableString("Tap for more information");
            spannableString.setSpan(new AbsoluteSizeSpan(12, true), 0, spannableString.length(), 33);
            this.f818k = new SpannedString(spannableString);
        } else {
            this.f818k = new SpannedString("");
        }
        this.f = g();
        this.f814g = b(e3Var.n());
        this.f815h = e();
        this.f816i = a(e3Var.f());
        this.f817j = j();
        notifyDataSetChanged();
    }

    private r2 f() {
        if (this.e.H()) {
            return null;
        }
        return r2.a().d("Initialization Status").c(f(this.e.i())).a(false).a();
    }

    private List g() {
        ArrayList arrayList = new ArrayList(3);
        CollectionUtils.addObjectIfExists(i(), arrayList);
        CollectionUtils.addObjectIfExists(d(), arrayList);
        CollectionUtils.addObjectIfExists(f(), arrayList);
        return arrayList;
    }

    private r2 i() {
        r2.b bVarC = r2.a().d("SDK").c(this.e.p());
        if (TextUtils.isEmpty(this.e.p())) {
            bVarC.a(a(this.e.F())).b(b(this.e.F()));
        }
        return bVarC.a();
    }

    private List j() {
        ArrayList arrayList = new ArrayList(3);
        if (StringUtils.isValidString(this.e.v())) {
            arrayList.add(r2.a(r2.c.DETAIL).d(this.e.v()).a());
        }
        if (this.e.y() == e3.b.NOT_SUPPORTED) {
            return arrayList;
        }
        if (this.e.s() != null) {
            arrayList.add(c(this.e.s()));
        }
        arrayList.add(a(this.e.y()));
        return arrayList;
    }

    public boolean a(j2 j2Var) {
        return j2Var.b() == a.TEST_ADS.ordinal() && j2Var.a() == this.f817j.size() - 1;
    }

    @Override // com.applovin.impl.s2
    public int b() {
        return a.COUNT.ordinal();
    }

    @Override // com.applovin.impl.s2
    public List c(int i2) {
        if (i2 == a.INTEGRATIONS.ordinal()) {
            return this.f;
        }
        if (i2 == a.PERMISSIONS.ordinal()) {
            return this.f814g;
        }
        if (i2 == a.CONFIGURATION.ordinal()) {
            return this.f815h;
        }
        return i2 == a.DEPENDENCIES.ordinal() ? this.f816i : this.f817j;
    }

    @Override // com.applovin.impl.s2
    public int d(int i2) {
        if (i2 == a.INTEGRATIONS.ordinal()) {
            return this.f.size();
        }
        if (i2 == a.PERMISSIONS.ordinal()) {
            return this.f814g.size();
        }
        if (i2 == a.CONFIGURATION.ordinal()) {
            return this.f815h.size();
        }
        return i2 == a.DEPENDENCIES.ordinal() ? this.f816i.size() : this.f817j.size();
    }

    @Override // com.applovin.impl.s2
    public r2 e(int i2) {
        if (i2 == a.INTEGRATIONS.ordinal()) {
            return new v4("INTEGRATIONS");
        }
        if (i2 == a.PERMISSIONS.ordinal()) {
            return new v4("PERMISSIONS");
        }
        if (i2 == a.CONFIGURATION.ordinal()) {
            return new v4("CONFIGURATION");
        }
        return i2 == a.DEPENDENCIES.ordinal() ? new v4("DEPENDENCIES") : new v4("TEST ADS");
    }

    public e3 h() {
        return this.e;
    }

    public void k() {
        this.f = g();
    }

    public String toString() {
        return "MediatedNetworkListAdapter{}";
    }

    private List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        if (list.size() > 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                k1 k1Var = (k1) it.next();
                arrayList.add(a(k1Var.b(), k1Var.a(), k1Var.c(), true));
            }
        }
        return arrayList;
    }

    private List b(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        if (list.size() > 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                p4 p4Var = (p4) it.next();
                arrayList.add(a(p4Var.b(), p4Var.a(), p4Var.c(), true));
            }
        }
        return arrayList;
    }

    private String f(int i2) {
        if (MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS.getCode() != i2 && MaxAdapter.InitializationStatus.INITIALIZED_UNKNOWN.getCode() != i2 && MaxAdapter.InitializationStatus.DOES_NOT_APPLY.getCode() != i2) {
            if (MaxAdapter.InitializationStatus.INITIALIZED_FAILURE.getCode() == i2) {
                return "Failure";
            }
            if (MaxAdapter.InitializationStatus.INITIALIZING.getCode() == i2) {
                return "Initializing...";
            }
            return "Not Initialized";
        }
        return "Initialized";
    }

    private r2 a(e3.b bVar) {
        r2.b bVarA = r2.a();
        if (bVar == e3.b.READY) {
            bVarA.a(this.a);
        }
        return bVarA.d("Test Mode").c(bVar.c()).c(bVar.d()).b("Restart Required").a(bVar.b()).a(true).a();
    }

    private int b(boolean z) {
        return m0.a(z ? R.color.applovin_sdk_checkmarkColor : R.color.applovin_sdk_xmarkColor, this.a);
    }

    private r2 c(List list) {
        return r2.a().d("Region/VPN Required").c(CollectionUtils.implode(list, ", ", list.size())).a();
    }

    private r2 d() {
        r2.b bVarC = r2.a().d("Adapter").c(this.e.c());
        if (TextUtils.isEmpty(this.e.c())) {
            bVarC.a(a(this.e.z())).b(b(this.e.z()));
        }
        return bVarC.a();
    }

    private List e() {
        ArrayList arrayList = new ArrayList(1);
        if (this.e.D()) {
            arrayList.add(a("Java 8", "For optimal performance, please enable Java 8 support. See: https://support.axon.ai/en/max/android/overview/integration", com.applovin.impl.sdk.k.F0(), true));
        }
        return arrayList;
    }

    private int c(boolean z) {
        return z ? R.drawable.applovin_ic_x_mark : R.drawable.applovin_ic_warning;
    }

    private int d(boolean z) {
        return m0.a(z ? R.color.applovin_sdk_xmarkColor : R.color.applovin_sdk_warningColor, this.a);
    }

    private r2 a(String str, String str2, boolean z, boolean z2) {
        return r2.a(z ? r2.c.RIGHT_DETAIL : r2.c.DETAIL).d(str).a(z ? null : this.f818k).b("Instructions").a(str2).a(z ? R.drawable.applovin_ic_check_mark_bordered : c(z2)).b(z ? m0.a(R.color.applovin_sdk_checkmarkColor, this.a) : d(z2)).a(!z).a();
    }

    private int a(boolean z) {
        return z ? R.drawable.applovin_ic_check_mark_bordered : R.drawable.applovin_ic_x_mark;
    }
}
