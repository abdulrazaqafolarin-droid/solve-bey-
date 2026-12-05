package com.applovin.impl;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.applovin.impl.privacy.cmp.CmpServiceImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinCmpError;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.applovin.sdk.R;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class z0 {
    private final com.applovin.impl.sdk.k a;
    private final int b;
    private List d;
    private String e;
    private v0 f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private u0.c f1142g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private v0 f1143h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Dialog f1144i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f1145j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f1146k;
    private long l;
    private final t0 c = new t0();
    private u0.b m = new u0.b();
    private final com.applovin.impl.b n = new a();

    public class a extends com.applovin.impl.b {
        public a() {
        }

        @Override // com.applovin.impl.b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            super.onActivityResumed(activity);
            if ((activity instanceof AppLovinWebViewActivity) || z0.this.f1143h == null) {
                return;
            }
            if (z0.this.f1144i != null) {
                z0 z0Var = z0.this;
                if (!com.applovin.impl.d.d(z0Var.a(z0Var.f1144i))) {
                    z0.this.f1144i.dismiss();
                }
                z0.this.f1144i = null;
            }
            v0 v0Var = z0.this.f1143h;
            z0.this.f1143h = null;
            z0 z0Var2 = z0.this;
            z0Var2.a(z0Var2.f, v0Var, activity);
        }
    }

    public class b implements DialogInterface.OnClickListener {
        final /* synthetic */ boolean a;
        final /* synthetic */ x0 b;
        final /* synthetic */ v0 c;
        final /* synthetic */ Activity d;

        public b(boolean z, x0 x0Var, v0 v0Var, Activity activity) {
            this.a = z;
            this.b = x0Var;
            this.c = v0Var;
            this.d = activity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i2) {
            z0.this.f1143h = null;
            z0.this.f1144i = null;
            HashMap<String, String> mapHashMap = CollectionUtils.hashMap("duration_ms", String.valueOf(SystemClock.elapsedRealtime() - z0.this.l));
            CollectionUtils.putStringIfValid("details", String.valueOf(this.a), mapHashMap);
            z0.this.a.v0().d(d2.p, mapHashMap);
            v0 v0VarA = z0.this.a(this.b.a());
            if (v0VarA == null) {
                z0.this.a("Destination state for TOS/PP alert is null");
                return;
            }
            z0.this.a(this.c, v0VarA, this.d);
            if (v0VarA.d() != v0.b.ALERT) {
                dialogInterface.dismiss();
            }
        }
    }

    public class c extends ClickableSpan {
        final /* synthetic */ Uri a;
        final /* synthetic */ Activity b;

        public c(Uri uri, Activity activity) {
            this.a = uri;
            this.b = activity;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            n7.a(this.a, this.b, z0.this.a);
        }
    }

    public class d extends ClickableSpan {
        final /* synthetic */ Uri a;
        final /* synthetic */ Activity b;

        public d(Uri uri, Activity activity) {
            this.a = uri;
            this.b = activity;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            n7.a(this.a, this.b, z0.this.a);
        }
    }

    public class e implements CmpServiceImpl.e {
        final /* synthetic */ long a;
        final /* synthetic */ v0 b;
        final /* synthetic */ Activity c;

        public e(long j2, v0 v0Var, Activity activity) {
            this.a = j2;
            this.b = v0Var;
            this.c = activity;
        }

        @Override // com.applovin.impl.privacy.cmp.CmpServiceImpl.e
        public void a(AppLovinCmpError appLovinCmpError) {
            z0.this.m.a(appLovinCmpError);
            z0.this.a(appLovinCmpError, SystemClock.elapsedRealtime() - this.a);
            z0.this.a(this.b, this.c, Boolean.valueOf(appLovinCmpError == null));
        }
    }

    public class f implements CmpServiceImpl.e {
        final /* synthetic */ long a;
        final /* synthetic */ v0 b;
        final /* synthetic */ Activity c;

        public f(long j2, v0 v0Var, Activity activity) {
            this.a = j2;
            this.b = v0Var;
            this.c = activity;
        }

        @Override // com.applovin.impl.privacy.cmp.CmpServiceImpl.e
        public void a(AppLovinCmpError appLovinCmpError) {
            z0.this.m.a(appLovinCmpError);
            z0.this.a(appLovinCmpError, SystemClock.elapsedRealtime() - this.a);
            z0.this.a(this.b, this.c, Boolean.valueOf(appLovinCmpError == null));
        }
    }

    public class g implements CmpServiceImpl.f {
        final /* synthetic */ long a;
        final /* synthetic */ v0 b;
        final /* synthetic */ Activity c;

        public g(long j2, v0 v0Var, Activity activity) {
            this.a = j2;
            this.b = v0Var;
            this.c = activity;
        }

        @Override // com.applovin.impl.privacy.cmp.CmpServiceImpl.f
        public void a(AppLovinCmpError appLovinCmpError) {
            HashMap<String, String> mapHashMap = CollectionUtils.hashMap("duration_ms", String.valueOf(SystemClock.elapsedRealtime() - this.a));
            if (appLovinCmpError != null) {
                z0.this.m.a(appLovinCmpError);
                mapHashMap.putAll(z0.this.a(appLovinCmpError));
                z0.this.a.v0().d(d2.u, mapHashMap);
            } else {
                z0.this.m.c();
                z0.this.a.v0().d(d2.v, mapHashMap);
            }
            z0.this.b(this.b, this.c);
        }
    }

    public class h implements Runnable {
        final /* synthetic */ v0 a;

        public h(v0 v0Var) {
            this.a = v0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            z0 z0Var = z0.this;
            z0Var.a(z0Var.f, this.a, z0.this.a.u0());
        }
    }

    public z0(com.applovin.impl.sdk.k kVar) {
        this.a = kVar;
        this.b = ((Integer) kVar.a(x4.a7)).intValue();
    }

    private void c(final v0 v0Var, final Activity activity) {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.lg
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(v0Var, activity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(v0 v0Var, Activity activity) {
        a(v0Var, activity, (Boolean) null);
    }

    private void b() {
        HashMap<String, String> mapHashMap = CollectionUtils.hashMap("duration_ms", String.valueOf(SystemClock.elapsedRealtime() - this.f1145j));
        CollectionUtils.putStringIfValid("details", this.c.toString(), mapHashMap);
        this.a.v0().d(d2.w, mapHashMap);
        this.d = null;
        this.f = null;
        this.f1145j = 0L;
        this.f1146k = 0L;
        this.l = 0L;
        this.c.a();
        this.a.e().b(this.n);
        u0.c cVar = this.f1142g;
        if (cVar != null) {
            cVar.a(this.m);
            this.f1142g = null;
        }
        this.m = new u0.b();
    }

    public void a(Activity activity, u0.c cVar) {
        a(v0.a.IS_AL_GDPR.b(), activity, cVar);
    }

    public void a(int i2, Activity activity, u0.c cVar) {
        if (this.d != null) {
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("ConsentFlowStateMachine", "Unable to start states: " + this.d);
            }
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("ConsentFlowStateMachine", "Consent flow already in progress for states: " + this.d);
            }
            cVar.a(new u0.b(new s0(s0.d, "Consent flow is already in progress.")));
            return;
        }
        List listA = a1.a(this.a);
        this.d = listA;
        this.e = String.valueOf(listA);
        this.f1142g = cVar;
        v0 v0VarA = a(i2);
        this.a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.a.O().a("ConsentFlowStateMachine", "Starting consent flow with states: " + this.d + "\nInitial state: " + v0VarA);
        }
        com.applovin.impl.sdk.k.a(activity).a(this.n);
        this.a.v0().a(d2.n);
        this.f1145j = SystemClock.elapsedRealtime();
        a((v0) null, v0VarA, activity);
    }

    public boolean a() {
        return this.d != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(v0 v0Var, Activity activity, Boolean bool) {
        a(v0Var, a(v0Var.a(bool)), activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(v0 v0Var, v0 v0Var2, Activity activity) {
        this.f = v0Var;
        c(v0Var2, activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(v0 v0Var, final Activity activity) {
        boolean z;
        SpannableString spannableString;
        boolean z2;
        if (v0Var == null) {
            a("Consent flow state is null");
            return;
        }
        this.a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.a.O().a("ConsentFlowStateMachine", "Transitioning to state: " + v0Var);
        }
        long jElapsedRealtime = this.f != null ? SystemClock.elapsedRealtime() - this.f1146k : 0L;
        this.f1146k = SystemClock.elapsedRealtime();
        this.c.a(v0Var, jElapsedRealtime);
        if (v0Var.d() == v0.b.ALERT) {
            if (com.applovin.impl.d.d(activity)) {
                a(v0Var);
                return;
            }
            this.a.F().trackEvent("cf_start");
            w0 w0Var = (w0) v0Var;
            this.f1143h = w0Var;
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            builder.setCancelable(false);
            Uri uriH = this.a.x().h();
            final boolean z3 = uriH != null;
            for (x0 x0Var : w0Var.f()) {
                b bVar = new b(z3, x0Var, v0Var, activity);
                if (x0Var.c() == x0.a.POSITIVE) {
                    builder.setPositiveButton(x0Var.d(), bVar);
                } else if (x0Var.c() == x0.a.NEGATIVE) {
                    builder.setNegativeButton(x0Var.d(), bVar);
                } else {
                    builder.setNeutralButton(x0Var.d(), bVar);
                }
            }
            String strH = w0Var.h();
            if (StringUtils.isValidString(strH)) {
                spannableString = new SpannableString(strH);
                String strA = com.applovin.impl.sdk.k.a(R.string.applovin_terms_of_service_text);
                String strA2 = com.applovin.impl.sdk.k.a(R.string.applovin_privacy_policy_text);
                if (StringUtils.containsAtLeastOneSubstring(strH, Arrays.asList(strA, strA2))) {
                    if (z3) {
                        z2 = true;
                        StringUtils.addLinks(spannableString, Pattern.compile(strA), new c(uriH, activity), true);
                    } else {
                        z2 = true;
                    }
                    StringUtils.addLinks(spannableString, Pattern.compile(strA2), new d(this.a.x().f(), activity), z2);
                }
            } else {
                spannableString = null;
            }
            final AlertDialog alertDialogCreate = builder.setTitle(spannableString).setMessage(w0Var.g()).create();
            alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.applovin.impl.kg
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    this.a.a(alertDialogCreate, activity, z3, dialogInterface);
                }
            });
            this.f1144i = alertDialogCreate;
            alertDialogCreate.show();
            this.m.d();
            return;
        }
        if (v0Var.d() == v0.b.POST_ALERT) {
            if (this.a.x().k() && this.a.x().m()) {
                if (com.applovin.impl.d.d(activity)) {
                    a(v0Var);
                    return;
                } else {
                    this.a.v0().a(d2.q);
                    this.a.s().loadCmp(activity, new e(SystemClock.elapsedRealtime(), v0Var, activity));
                    return;
                }
            }
            a(v0Var, activity, Boolean.FALSE);
            return;
        }
        if (v0Var.d() == v0.b.EVENT) {
            y0 y0Var = (y0) v0Var;
            String strG = y0Var.g();
            Map<String, ?> mapF = y0Var.f();
            if (mapF == null) {
                mapF = new HashMap<>(1);
            }
            mapF.put("flow_type", "unified");
            this.a.F().trackEvent(strG, mapF);
            b(y0Var, activity);
            return;
        }
        if (v0Var.d() == v0.b.CMP_LOAD) {
            if (com.applovin.impl.d.d(activity)) {
                a(v0Var);
                return;
            } else if (this.a.x().m()) {
                this.a.s().preloadCmp(activity);
                a(v0Var, activity, Boolean.FALSE);
                return;
            } else {
                this.a.v0().a(d2.q);
                this.a.s().loadCmp(activity, new f(SystemClock.elapsedRealtime(), v0Var, activity));
                return;
            }
        }
        if (v0Var.d() == v0.b.CMP_SHOW) {
            if (com.applovin.impl.d.d(activity)) {
                a(v0Var);
                return;
            }
            if (!this.a.x().m()) {
                this.a.F().trackEvent("cf_start");
            }
            this.a.v0().a(d2.t);
            this.a.s().showCmp(activity, new g(SystemClock.elapsedRealtime(), v0Var, activity));
            return;
        }
        if (v0Var.d() == v0.b.DECISION) {
            v0.a aVarA = v0Var.a();
            if (aVarA == v0.a.IS_AL_GDPR) {
                boolean zK = this.a.x().k();
                this.c.a(v0Var, zK, jElapsedRealtime);
                a(v0Var, activity, Boolean.valueOf(zK));
                return;
            } else if (aVarA == v0.a.IS_ELIGIBLE_FOR_TERMS_AND_PRIVACY_POLICY_ALERT) {
                z = !this.a.z0() || ((Boolean) this.a.a(z4.t, Boolean.FALSE)).booleanValue();
                this.c.a(v0Var, z, jElapsedRealtime);
                a(v0Var, activity, Boolean.valueOf(z));
                return;
            } else {
                if (aVarA != v0.a.HAS_TERMS_OF_SERVICE_URI) {
                    a("Invalid consent flow decision type: " + aVarA);
                    return;
                }
                z = this.a.x().h() != null;
                this.c.a(v0Var, z, jElapsedRealtime);
                a(v0Var, activity, Boolean.valueOf(z));
                return;
            }
        }
        if (v0Var.d() == v0.b.REINIT) {
            b();
            return;
        }
        a("Invalid consent flow destination state: " + v0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(AlertDialog alertDialog, Activity activity, boolean z, DialogInterface dialogInterface) {
        TextView textView = (TextView) alertDialog.findViewById(alertDialog.getContext().getResources().getIdentifier("android:id/alertTitle", null, null));
        textView.setLinkTextColor(textView.getCurrentTextColor());
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setMaxLines(this.b);
        textView.setMinHeight(AppLovinSdkUtils.dpToPx(activity, 48));
        this.l = SystemClock.elapsedRealtime();
        this.a.v0().d(d2.o, CollectionUtils.hashMap("details", String.valueOf(z)));
    }

    private void a(v0 v0Var) {
        this.c.b();
        AppLovinSdkUtils.runOnUiThreadDelayed(new h(v0Var), TimeUnit.SECONDS.toMillis(1L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        l1.a(str, new Object[0]);
        this.a.D().a(d2.O0, str, CollectionUtils.hashMap("details", "Last started states: " + this.e + "\nLast successful state: " + this.f));
        this.c.b(str);
        u0.b bVar = this.m;
        if (bVar != null) {
            bVar.a(new s0(s0.e, str));
        }
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public v0 a(int i2) {
        List<v0> list = this.d;
        if (list == null) {
            return null;
        }
        for (v0 v0Var : list) {
            if (i2 == v0Var.c()) {
                return v0Var;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Activity a(Dialog dialog) {
        Context context = dialog.getContext();
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        if (baseContext instanceof Activity) {
            return (Activity) baseContext;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AppLovinCmpError appLovinCmpError, long j2) {
        HashMap<String, String> mapHashMap = CollectionUtils.hashMap("duration_ms", String.valueOf(j2));
        if (appLovinCmpError == null) {
            this.a.v0().d(d2.r, mapHashMap);
        } else {
            mapHashMap.putAll(a(appLovinCmpError));
            this.a.v0().d(d2.s, mapHashMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap a(AppLovinCmpError appLovinCmpError) {
        HashMap<String, String> mapHashMap = CollectionUtils.hashMap("error_message", appLovinCmpError.getMessage());
        CollectionUtils.putStringIfValid("mediated_network_error_message", appLovinCmpError.getCmpMessage(), mapHashMap);
        CollectionUtils.putStringIfValid("error_code", String.valueOf(appLovinCmpError.getCode().getValue()), mapHashMap);
        CollectionUtils.putStringIfValid("mediated_network_error_code", String.valueOf(appLovinCmpError.getCmpCode()), mapHashMap);
        return mapHashMap;
    }
}
