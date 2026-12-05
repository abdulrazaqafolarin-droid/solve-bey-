package com.android.billingclient.api;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.AnyThread;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.BundleCompat;
import androidx.media3.exoplayer.DefaultRenderersFactory;
import androidx.work.WorkRequest;
import com.android.billingclient.BuildConfig;
import com.azure.core.implementation.logging.LoggingKeys;
import com.google.android.gms.internal.play_billing.zzht;
import com.google.android.gms.internal.play_billing.zzhv;
import com.google.android.gms.internal.play_billing.zzhx;
import com.google.android.gms.internal.play_billing.zzhz;
import com.google.android.gms.internal.play_billing.zzia;
import com.google.android.gms.internal.play_billing.zzic;
import com.google.android.gms.internal.play_billing.zzie;
import com.google.android.gms.internal.play_billing.zzij;
import com.google.android.gms.internal.play_billing.zzio;
import com.google.android.gms.internal.play_billing.zziq;
import com.google.android.gms.internal.play_billing.zziu;
import com.google.android.gms.internal.play_billing.zzix;
import com.google.android.gms.internal.play_billing.zzjr;
import com.google.android.gms.internal.play_billing.zzjt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
class BillingClientImpl extends BillingClient {
    public boolean A;
    public boolean B;
    public boolean C;

    @Nullable
    public PendingPurchasesParams D;
    public boolean E;
    public boolean F;

    @Nullable
    public volatile BillingClientStateListener G;
    public ExecutorService H;
    public final Long I;
    public com.google.android.gms.internal.play_billing.zzbk J;
    public final Object a;
    public volatile int b;
    public final String c;

    @Nullable
    public final String d;
    public final Handler e;

    @Nullable
    public volatile zzv f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Context f633g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public zzck f634h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile com.google.android.gms.internal.play_billing.zzam f635i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile zzbi f636j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f637k;
    public boolean l;
    public int m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    @AnyThread
    public BillingClientImpl(Context context, PendingPurchasesParams pendingPurchasesParams, PurchasesUpdatedListener purchasesUpdatedListener, String str, String str2, @Nullable UserChoiceBillingListener userChoiceBillingListener, @Nullable zzck zzckVar, @Nullable ExecutorService executorService, BillingClient.Builder builder) {
        this.a = new Object();
        this.b = 0;
        this.e = new Handler(Looper.getMainLooper());
        this.m = 0;
        this.I = Long.valueOf(new Random().nextLong());
        this.J = com.google.android.gms.internal.play_billing.zzaz.zza();
        this.c = str;
        this.d = z0();
        a(context, purchasesUpdatedListener, pendingPurchasesParams, userChoiceBillingListener, str, null, builder);
    }

    public static final void E0(zzio zzioVar, Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                zzioVar.zzv((int) (memoryInfo.totalMem / 1048576));
                zzioVar.zzr(Build.BRAND);
                zzioVar.zzu(Build.MODEL);
                zzioVar.zzt(Build.MANUFACTURER);
                zzioVar.zzs(Build.FINGERPRINT);
            }
        } catch (RuntimeException e) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Runtime error while populating device info.", e);
        }
    }

    public static /* bridge */ /* synthetic */ BillingResult X0(Exception exc) {
        return exc instanceof DeadObjectException ? zzcm.f655j : zzcm.f653h;
    }

    public static /* synthetic */ Void c(BillingClientImpl billingClientImpl, ExternalOfferAvailabilityListener externalOfferAvailabilityListener) throws Exception {
        billingClientImpl.D(externalOfferAvailabilityListener);
        return null;
    }

    public static final String c0(int i2) {
        if (i2 == 0) {
            return "DISCONNECTED";
        }
        if (i2 != 1) {
            return i2 != 2 ? "CLOSED" : "CONNECTED";
        }
        return "CONNECTING";
    }

    public static /* synthetic */ Object c1(BillingClientImpl billingClientImpl, int i2, com.google.android.gms.internal.play_billing.zzp zzpVar) {
        billingClientImpl.X(new zzbf(billingClientImpl, zzpVar), i2);
        return "reconnectIfNeeded";
    }

    public static /* synthetic */ Void d(BillingClientImpl billingClientImpl, ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener) throws Exception {
        billingClientImpl.B0(externalOfferReportingDetailsListener);
        return null;
    }

    public static /* synthetic */ Object d1(BillingClientImpl billingClientImpl, ConsumeResponseListener consumeResponseListener, ConsumeParams consumeParams) {
        if (billingClientImpl.a0(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS)) {
            billingClientImpl.G(consumeParams, consumeResponseListener);
            return null;
        }
        zzic zzicVar = zzic.zzb;
        BillingResult billingResult = zzcm.f655j;
        billingClientImpl.I0(zzicVar, 4, billingResult);
        consumeResponseListener.onConsumeResponse(billingResult, consumeParams.getPurchaseToken());
        return null;
    }

    public static /* synthetic */ Void e(BillingClientImpl billingClientImpl, ExternalOfferInformationDialogListener externalOfferInformationDialogListener, Activity activity, ResultReceiver resultReceiver) throws Exception {
        billingClientImpl.F(externalOfferInformationDialogListener, activity, resultReceiver);
        return null;
    }

    public static /* synthetic */ Object e1(BillingClientImpl billingClientImpl, ProductDetailsResponseListener productDetailsResponseListener, QueryProductDetailsParams queryProductDetailsParams) throws JSONException {
        if (!billingClientImpl.a0(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS)) {
            zzic zzicVar = zzic.zzb;
            BillingResult billingResult = zzcm.f655j;
            billingClientImpl.I0(zzicVar, 7, billingResult);
            productDetailsResponseListener.onProductDetailsResponse(billingResult, new QueryProductDetailsResult(com.google.android.gms.internal.play_billing.zzbs.zzk(), com.google.android.gms.internal.play_billing.zzbs.zzk()));
            return null;
        }
        if (billingClientImpl.u) {
            zzbr zzbrVarS0 = billingClientImpl.S0(queryProductDetailsParams);
            productDetailsResponseListener.onProductDetailsResponse(zzcm.a(zzbrVarS0.a(), zzbrVarS0.b()), new QueryProductDetailsResult(zzbrVarS0.c(), zzbrVarS0.d()));
            return null;
        }
        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Querying product details is not supported.");
        zzic zzicVar2 = zzic.zzt;
        BillingResult billingResult2 = zzcm.r;
        billingClientImpl.I0(zzicVar2, 7, billingResult2);
        productDetailsResponseListener.onProductDetailsResponse(billingResult2, new QueryProductDetailsResult(com.google.android.gms.internal.play_billing.zzbs.zzk(), com.google.android.gms.internal.play_billing.zzbs.zzk()));
        return null;
    }

    public static /* synthetic */ Void f(BillingClientImpl billingClientImpl, AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener) throws Exception {
        billingClientImpl.A0(alternativeBillingOnlyReportingDetailsListener);
        return null;
    }

    public static /* bridge */ /* synthetic */ void f0(BillingClientImpl billingClientImpl, int i2) {
        billingClientImpl.m = i2;
        billingClientImpl.C = i2 >= 26;
        billingClientImpl.B = i2 >= 24;
        billingClientImpl.A = i2 >= 23;
        billingClientImpl.z = i2 >= 22;
        billingClientImpl.y = i2 >= 21;
        billingClientImpl.x = i2 >= 20;
        billingClientImpl.w = i2 >= 19;
        billingClientImpl.v = i2 >= 18;
        billingClientImpl.u = i2 >= 17;
        billingClientImpl.t = i2 >= 16;
        billingClientImpl.s = i2 >= 15;
        billingClientImpl.r = i2 >= 14;
        billingClientImpl.q = i2 >= 12;
        billingClientImpl.p = i2 >= 9;
        billingClientImpl.o = i2 >= 8;
        billingClientImpl.n = i2 >= 6;
    }

    public static /* synthetic */ Object f1(BillingClientImpl billingClientImpl, AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener, AcknowledgePurchaseParams acknowledgePurchaseParams) throws Exception {
        billingClientImpl.v0(acknowledgePurchaseResponseListener, acknowledgePurchaseParams);
        return null;
    }

    public static /* synthetic */ Void g(BillingClientImpl billingClientImpl, AlternativeBillingOnlyAvailabilityListener alternativeBillingOnlyAvailabilityListener) throws Exception {
        billingClientImpl.C0(alternativeBillingOnlyAvailabilityListener);
        return null;
    }

    public static /* synthetic */ Object g1(BillingClientImpl billingClientImpl, Bundle bundle, Activity activity, ResultReceiver resultReceiver) throws Exception {
        billingClientImpl.x0(bundle, activity, resultReceiver);
        return null;
    }

    public static /* bridge */ /* synthetic */ void h0(BillingClientImpl billingClientImpl, int i2) {
        if (i2 != 0) {
            billingClientImpl.V(0);
            return;
        }
        synchronized (billingClientImpl.a) {
            try {
                if (billingClientImpl.b == 3) {
                    return;
                }
                billingClientImpl.V(2);
                zzv zzvVar = billingClientImpl.f != null ? billingClientImpl.f : null;
                if (zzvVar != null) {
                    zzvVar.g(billingClientImpl.y);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ Object h1(BillingClientImpl billingClientImpl, BillingConfigResponseListener billingConfigResponseListener) throws Exception {
        billingClientImpl.w0(billingConfigResponseListener);
        return null;
    }

    @Nullable
    public static Future i(Callable callable, long j2, @Nullable final Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            final Future futureSubmit = executorService.submit(callable);
            handler.postDelayed(new Runnable() { // from class: com.android.billingclient.api.zzan
                @Override // java.lang.Runnable
                public final void run() {
                    Future future = futureSubmit;
                    if (future.isDone() || future.isCancelled()) {
                        return;
                    }
                    Runnable runnable2 = runnable;
                    future.cancel(true);
                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            }, (long) (j2 * 0.95d));
            return futureSubmit;
        } catch (Exception e) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static /* synthetic */ void j(BillingClientImpl billingClientImpl, ConsumeResponseListener consumeResponseListener, ConsumeParams consumeParams) {
        zzic zzicVar = zzic.zzx;
        BillingResult billingResult = zzcm.f656k;
        billingClientImpl.I0(zzicVar, 4, billingResult);
        consumeResponseListener.onConsumeResponse(billingResult, consumeParams.getPurchaseToken());
    }

    public static /* synthetic */ void k(BillingClientImpl billingClientImpl, PurchasesResponseListener purchasesResponseListener) {
        zzic zzicVar = zzic.zzx;
        BillingResult billingResult = zzcm.f656k;
        billingClientImpl.I0(zzicVar, 9, billingResult);
        purchasesResponseListener.onQueryPurchasesResponse(billingResult, com.google.android.gms.internal.play_billing.zzbs.zzk());
    }

    public static /* synthetic */ void l(BillingClientImpl billingClientImpl, BillingConfigResponseListener billingConfigResponseListener) {
        zzic zzicVar = zzic.zzx;
        BillingResult billingResult = zzcm.f656k;
        billingClientImpl.I0(zzicVar, 13, billingResult);
        billingConfigResponseListener.onBillingConfigResponse(billingResult, null);
    }

    public static /* bridge */ /* synthetic */ boolean l0(BillingClientImpl billingClientImpl) {
        boolean z;
        synchronized (billingClientImpl.a) {
            z = true;
            if (billingClientImpl.b != 1) {
                z = false;
            }
        }
        return z;
    }

    public static /* synthetic */ Void l1(BillingClientImpl billingClientImpl, AlternativeBillingOnlyInformationDialogListener alternativeBillingOnlyInformationDialogListener, Activity activity, ResultReceiver resultReceiver) throws Exception {
        billingClientImpl.E(alternativeBillingOnlyInformationDialogListener, activity, resultReceiver);
        return null;
    }

    public static /* synthetic */ void n(BillingClientImpl billingClientImpl, AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener) {
        zzic zzicVar = zzic.zzx;
        BillingResult billingResult = zzcm.f656k;
        billingClientImpl.I0(zzicVar, 3, billingResult);
        acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResult);
    }

    public static /* synthetic */ void p(BillingClientImpl billingClientImpl, ProductDetailsResponseListener productDetailsResponseListener) {
        zzic zzicVar = zzic.zzx;
        BillingResult billingResult = zzcm.f656k;
        billingClientImpl.I0(zzicVar, 7, billingResult);
        productDetailsResponseListener.onProductDetailsResponse(billingResult, new QueryProductDetailsResult(com.google.android.gms.internal.play_billing.zzbs.zzk(), com.google.android.gms.internal.play_billing.zzbs.zzk()));
    }

    public static /* synthetic */ void r(BillingClientImpl billingClientImpl, BillingResult billingResult) {
        if (billingClientImpl.f.d() != null) {
            billingClientImpl.f.d().onPurchasesUpdated(billingResult, null);
        } else {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "No valid listener is set in BroadcastManager");
        }
    }

    @Nullable
    @SuppressLint({"PrivateApi"})
    public static String z0() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public final /* synthetic */ Void A0(AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener) throws Exception {
        com.google.android.gms.internal.play_billing.zzam zzamVar;
        zzbs zzbsVar = null;
        try {
            if (!a0(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS)) {
                K(alternativeBillingOnlyReportingDetailsListener, zzcm.f655j, zzic.zzb, null);
            } else if (this.y) {
                synchronized (this.a) {
                    zzamVar = this.f635i;
                }
                if (zzamVar == null) {
                    K(alternativeBillingOnlyReportingDetailsListener, zzcm.f655j, zzic.zzbc, null);
                } else {
                    zzamVar.zzk(21, this.f633g.getPackageName(), com.google.android.gms.internal.play_billing.zzc.zzh(this.c, this.d, this.I.longValue()), new zzbj(alternativeBillingOnlyReportingDetailsListener, this.f634h, this.m, zzbsVar));
                }
            } else {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support alternative billing only.");
                K(alternativeBillingOnlyReportingDetailsListener, zzcm.C, zzic.zzan, null);
            }
        } catch (DeadObjectException e) {
            K(alternativeBillingOnlyReportingDetailsListener, zzcm.f655j, zzic.zzar, e);
        } catch (Exception e2) {
            K(alternativeBillingOnlyReportingDetailsListener, zzcm.f653h, zzic.zzar, e2);
        }
        return null;
    }

    public final /* synthetic */ Void B0(ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener) throws Exception {
        com.google.android.gms.internal.play_billing.zzam zzamVar;
        zzbs zzbsVar = null;
        try {
            if (!a0(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS)) {
                L(externalOfferReportingDetailsListener, zzcm.f655j, zzic.zzb, null);
            } else if (this.z) {
                synchronized (this.a) {
                    zzamVar = this.f635i;
                }
                if (zzamVar == null) {
                    L(externalOfferReportingDetailsListener, zzcm.f655j, zzic.zzbc, null);
                } else {
                    String packageName = this.f633g.getPackageName();
                    long j2 = this.f633g.getPackageManager().getPackageInfo(this.f633g.getPackageName(), 0).firstInstallTime;
                    String str = this.c;
                    String str2 = this.d;
                    long jLongValue = this.I.longValue();
                    int i2 = com.google.android.gms.internal.play_billing.zzc.zza;
                    Bundle bundle = new Bundle();
                    com.google.android.gms.internal.play_billing.zzc.zzc(bundle, str, str2, jLongValue);
                    bundle.putLong("appInstallTimeMillis", j2);
                    zzamVar.zzl(22, packageName, bundle, new zzbk(externalOfferReportingDetailsListener, this.f634h, this.m, zzbsVar));
                }
            } else {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support external offer.");
                L(externalOfferReportingDetailsListener, zzcm.t, zzic.zzaE, null);
            }
        } catch (DeadObjectException e) {
            L(externalOfferReportingDetailsListener, zzcm.f655j, zzic.zzaF, e);
        } catch (Exception e2) {
            L(externalOfferReportingDetailsListener, zzcm.f653h, zzic.zzaF, e2);
        }
        return null;
    }

    public final /* synthetic */ Void C0(AlternativeBillingOnlyAvailabilityListener alternativeBillingOnlyAvailabilityListener) throws Exception {
        com.google.android.gms.internal.play_billing.zzam zzamVar;
        zzbs zzbsVar = null;
        try {
            if (!a0(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS)) {
                I(alternativeBillingOnlyAvailabilityListener, zzcm.f655j, zzic.zzb, null);
            } else if (this.y) {
                synchronized (this.a) {
                    zzamVar = this.f635i;
                }
                if (zzamVar == null) {
                    I(alternativeBillingOnlyAvailabilityListener, zzcm.f655j, zzic.zzbc, null);
                } else {
                    zzamVar.zzp(21, this.f633g.getPackageName(), com.google.android.gms.internal.play_billing.zzc.zzh(this.c, this.d, this.I.longValue()), new zzbo(alternativeBillingOnlyAvailabilityListener, this.f634h, this.m, zzbsVar));
                }
            } else {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support alternative billing only.");
                I(alternativeBillingOnlyAvailabilityListener, zzcm.C, zzic.zzan, null);
            }
        } catch (DeadObjectException e) {
            I(alternativeBillingOnlyAvailabilityListener, zzcm.f655j, zzic.zzaq, e);
        } catch (Exception e2) {
            I(alternativeBillingOnlyAvailabilityListener, zzcm.f653h, zzic.zzaq, e2);
        }
        return null;
    }

    public final /* synthetic */ Void D(ExternalOfferAvailabilityListener externalOfferAvailabilityListener) throws Exception {
        com.google.android.gms.internal.play_billing.zzam zzamVar;
        zzbs zzbsVar = null;
        try {
            if (!a0(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS)) {
                M(externalOfferAvailabilityListener, zzcm.f655j, zzic.zzb, null);
            } else if (this.B) {
                synchronized (this.a) {
                    zzamVar = this.f635i;
                }
                if (zzamVar == null) {
                    M(externalOfferAvailabilityListener, zzcm.f655j, zzic.zzbc, null);
                } else {
                    zzamVar.zzq(24, this.f633g.getPackageName(), com.google.android.gms.internal.play_billing.zzc.zzh(this.c, this.d, this.I.longValue()), new zzbp(externalOfferAvailabilityListener, this.f634h, this.m, zzbsVar));
                }
            } else {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support external offer.");
                M(externalOfferAvailabilityListener, zzcm.t, zzic.zzaE, null);
            }
        } catch (DeadObjectException e) {
            M(externalOfferAvailabilityListener, zzcm.f655j, zzic.zzaC, e);
        } catch (Exception e2) {
            M(externalOfferAvailabilityListener, zzcm.f653h, zzic.zzaC, e2);
        }
        return null;
    }

    public final /* synthetic */ Void E(AlternativeBillingOnlyInformationDialogListener alternativeBillingOnlyInformationDialogListener, Activity activity, ResultReceiver resultReceiver) throws Exception {
        com.google.android.gms.internal.play_billing.zzam zzamVar;
        try {
            synchronized (this.a) {
                zzamVar = this.f635i;
            }
            if (zzamVar == null) {
                P(alternativeBillingOnlyInformationDialogListener, zzcm.f655j, zzic.zzbc, null);
            } else {
                zzamVar.zzm(21, this.f633g.getPackageName(), com.google.android.gms.internal.play_billing.zzc.zzh(this.c, this.d, this.I.longValue()), new zzbl(new WeakReference(activity), resultReceiver, null));
            }
        } catch (DeadObjectException e) {
            P(alternativeBillingOnlyInformationDialogListener, zzcm.f655j, zzic.zzav, e);
        } catch (Exception e2) {
            P(alternativeBillingOnlyInformationDialogListener, zzcm.f653h, zzic.zzav, e2);
        }
        return null;
    }

    public final /* synthetic */ Void F(ExternalOfferInformationDialogListener externalOfferInformationDialogListener, Activity activity, ResultReceiver resultReceiver) throws Exception {
        com.google.android.gms.internal.play_billing.zzam zzamVar;
        try {
            synchronized (this.a) {
                zzamVar = this.f635i;
            }
            if (zzamVar == null) {
                N(externalOfferInformationDialogListener, zzcm.f655j, zzic.zzbc, null);
            } else {
                zzamVar.zzo(22, this.f633g.getPackageName(), com.google.android.gms.internal.play_billing.zzc.zzh(this.c, this.d, this.I.longValue()), new zzbn(new WeakReference(activity), resultReceiver, null));
            }
        } catch (DeadObjectException e) {
            N(externalOfferInformationDialogListener, zzcm.f655j, zzic.zzaJ, e);
        } catch (Exception e2) {
            N(externalOfferInformationDialogListener, zzcm.f653h, zzic.zzaJ, e2);
        }
        return null;
    }

    public final zzdb F0(int i2, BillingResult billingResult, zzic zzicVar, String str, @Nullable Exception exc) {
        K0(zzicVar, 9, billingResult, zzcj.zza(exc));
        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", str, exc);
        return new zzdb(billingResult, null);
    }

    public final void G(ConsumeParams consumeParams, ConsumeResponseListener consumeResponseListener) {
        com.google.android.gms.internal.play_billing.zzam zzamVar;
        int iZza;
        String strZzk;
        String purchaseToken = consumeParams.getPurchaseToken();
        try {
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Consuming purchase with token: " + purchaseToken);
            synchronized (this.a) {
                zzamVar = this.f635i;
            }
            if (zzamVar == null) {
                J(consumeResponseListener, purchaseToken, zzcm.f655j, zzic.zzbc, "Service has been reset to null.", null);
                return;
            }
            if (this.p) {
                String packageName = this.f633g.getPackageName();
                boolean z = this.p;
                String str = this.c;
                String str2 = this.d;
                long jLongValue = this.I.longValue();
                Bundle bundle = new Bundle();
                if (z) {
                    com.google.android.gms.internal.play_billing.zzc.zzc(bundle, str, str2, jLongValue);
                }
                Bundle bundleZze = zzamVar.zze(9, packageName, purchaseToken, bundle);
                iZza = bundleZze.getInt("RESPONSE_CODE");
                strZzk = com.google.android.gms.internal.play_billing.zzc.zzk(bundleZze, "BillingClient");
            } else {
                iZza = zzamVar.zza(3, this.f633g.getPackageName(), purchaseToken);
                strZzk = "";
            }
            BillingResult billingResultA = zzcm.a(iZza, strZzk);
            if (iZza == 0) {
                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Successfully consumed purchase.");
                consumeResponseListener.onConsumeResponse(billingResultA, purchaseToken);
                return;
            }
            J(consumeResponseListener, purchaseToken, billingResultA, zzic.zzw, "Error consuming purchase with token. Response code: " + iZza, null);
        } catch (DeadObjectException e) {
            J(consumeResponseListener, purchaseToken, zzcm.f655j, zzic.zzC, "Error consuming purchase!", e);
        } catch (Exception e2) {
            J(consumeResponseListener, purchaseToken, zzcm.f653h, zzic.zzC, "Error consuming purchase!", e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x018a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x01eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0199  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:84:0x0205  */
    public final zzdb G0(String str, boolean z, int i2) {
        com.google.android.gms.internal.play_billing.zzam zzamVar;
        int i3;
        int i4;
        Bundle bundleZzi;
        zzic zzicVar;
        BillingResult billingResult;
        zzic zzicVar2;
        ArrayList<String> stringArrayList;
        ArrayList<String> stringArrayList2;
        ArrayList<String> stringArrayList3;
        int i5;
        boolean z2;
        Purchase purchase;
        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Querying owned items, item type: ".concat(String.valueOf(str)));
        ArrayList arrayList = new ArrayList();
        boolean z3 = this.p;
        boolean z4 = this.w;
        boolean zA = this.D.a();
        boolean zB = this.D.b();
        long jLongValue = this.I.longValue();
        Bundle bundle = new Bundle();
        com.google.android.gms.internal.play_billing.zzc.zzc(bundle, this.c, this.d, jLongValue);
        if (z3 && zA) {
            bundle.putBoolean("enablePendingPurchases", true);
        }
        if (z4 && zB) {
            bundle.putBoolean("enablePendingPurchaseForSubscriptions", true);
        }
        if (z) {
            bundle.putBoolean("includeSuspendedSubscriptions", true);
        }
        String string = null;
        do {
            try {
                synchronized (this.a) {
                    zzamVar = this.f635i;
                }
                if (zzamVar == null) {
                    return F0(9, zzcm.f655j, zzic.zzbc, "Service has been reset to null", null);
                }
                if (z && !this.C) {
                    return F0(9, zzcm.w, zzic.zzbH, "Include suspended subscriptions is not supported", null);
                }
                if (this.p) {
                    if (this.C) {
                        i4 = 26;
                    } else if (this.B) {
                        i4 = 24;
                    } else {
                        if (this.w) {
                            i4 = 19;
                        } else {
                            i3 = 9;
                        }
                        bundleZzi = zzamVar.zzi(i3, this.f633g.getPackageName(), str, string, bundle);
                    }
                    i3 = i4;
                    bundleZzi = zzamVar.zzi(i3, this.f633g.getPackageName(), str, string, bundle);
                } else {
                    bundleZzi = zzamVar.zzh(3, this.f633g.getPackageName(), str, string);
                }
                BillingResult billingResult2 = zzcm.f653h;
                if (bundleZzi == null) {
                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", String.format("%s got null owned items list", "getPurchase()"));
                    zzicVar = zzic.zzab;
                } else {
                    int iZzb = com.google.android.gms.internal.play_billing.zzc.zzb(bundleZzi, "BillingClient");
                    String strZzk = com.google.android.gms.internal.play_billing.zzc.zzk(bundleZzi, "BillingClient");
                    BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
                    builderNewBuilder.setResponseCode(iZzb);
                    builderNewBuilder.setDebugMessage(strZzk);
                    BillingResult billingResultBuild = builderNewBuilder.build();
                    if (iZzb != 0) {
                        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", String.format("%s failed. Response code: %s", "getPurchase()", Integer.valueOf(iZzb)));
                        zzicVar2 = zzic.zzw;
                        billingResult = billingResultBuild;
                    } else if (bundleZzi.containsKey("INAPP_PURCHASE_ITEM_LIST") && bundleZzi.containsKey("INAPP_PURCHASE_DATA_LIST") && bundleZzi.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                        ArrayList<String> stringArrayList4 = bundleZzi.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                        ArrayList<String> stringArrayList5 = bundleZzi.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        ArrayList<String> stringArrayList6 = bundleZzi.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                        if (stringArrayList4 == null) {
                            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", String.format("Bundle returned from %s contains null SKUs list.", "getPurchase()"));
                            zzicVar = zzic.zzad;
                        } else if (stringArrayList5 == null) {
                            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", String.format("Bundle returned from %s contains null purchases list.", "getPurchase()"));
                            zzicVar = zzic.zzae;
                        } else if (stringArrayList6 == null) {
                            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", String.format("Bundle returned from %s contains null signatures list.", "getPurchase()"));
                            zzicVar = zzic.zzaf;
                        } else {
                            billingResult = zzcm.f654i;
                            zzicVar2 = zzic.zza;
                        }
                    } else {
                        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", String.format("Bundle returned from %s doesn't contain required fields.", "getPurchase()"));
                        zzicVar = zzic.zzac;
                    }
                    if (billingResult != zzcm.f654i) {
                        return F0(9, billingResult, zzicVar2, "Purchase bundle invalid", null);
                    }
                    stringArrayList = bundleZzi.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                    stringArrayList2 = bundleZzi.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                    stringArrayList3 = bundleZzi.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                    z2 = false;
                    for (i5 = 0; i5 < stringArrayList2.size(); i5++) {
                        String str2 = stringArrayList2.get(i5);
                        String str3 = stringArrayList3.get(i5);
                        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList.get(i5))));
                        try {
                            purchase = new Purchase(str2, str3);
                            if (TextUtils.isEmpty(purchase.getPurchaseToken())) {
                                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "BUG: empty/null token!");
                                z2 = true;
                            }
                            arrayList.add(purchase);
                        } catch (JSONException e) {
                            return F0(9, zzcm.f653h, zzic.zzY, "Got an exception trying to decode the purchase!", e);
                        }
                    }
                    if (z2) {
                        I0(zzic.zzz, 9, billingResult2);
                    }
                    string = bundleZzi.getString("INAPP_CONTINUATION_TOKEN");
                    com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Continuation token: ".concat(String.valueOf(string)));
                }
                zzicVar2 = zzicVar;
                billingResult = billingResult2;
                if (billingResult != zzcm.f654i) {
                    return F0(9, billingResult, zzicVar2, "Purchase bundle invalid", null);
                }
                stringArrayList = bundleZzi.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                stringArrayList2 = bundleZzi.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                stringArrayList3 = bundleZzi.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                z2 = false;
                while (i5 < stringArrayList2.size()) {
                    String str4 = stringArrayList2.get(i5);
                    String str5 = stringArrayList3.get(i5);
                    com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList.get(i5))));
                    purchase = new Purchase(str4, str5);
                    if (TextUtils.isEmpty(purchase.getPurchaseToken())) {
                        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "BUG: empty/null token!");
                        z2 = true;
                    }
                    arrayList.add(purchase);
                }
                if (z2) {
                    I0(zzic.zzz, 9, billingResult2);
                }
                string = bundleZzi.getString("INAPP_CONTINUATION_TOKEN");
                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Continuation token: ".concat(String.valueOf(string)));
            } catch (DeadObjectException e2) {
                return F0(9, zzcm.f655j, zzic.zzZ, "Got exception trying to get purchases try to reconnect", e2);
            } catch (Exception e3) {
                return F0(9, zzcm.f653h, zzic.zzZ, "Got exception trying to get purchases try to reconnect", e3);
            }
        } while (!TextUtils.isEmpty(string));
        return new zzdb(zzcm.f654i, arrayList);
    }

    public final void H(AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener, BillingResult billingResult, zzic zzicVar, @Nullable Exception exc) {
        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Error in acknowledge purchase!", exc);
        K0(zzicVar, 3, billingResult, zzcj.zza(exc));
        acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResult);
    }

    public final void H0(BillingResult billingResult, zzic zzicVar, int i2) {
        zzhv zzhvVar = null;
        if (billingResult.getResponseCode() == 0) {
            int i3 = zzcj.zza;
            try {
                zzhx zzhxVarZza = zzhz.zza();
                zzhxVarZza.zzo(5);
                zziu zziuVarZza = zzix.zza();
                zziuVarZza.zza(i2);
                zzhxVarZza.zzb(zziuVarZza.zzg());
                zzhvVar = (zzhz) zzhxVarZza.zzg();
            } catch (Exception e) {
                com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to create logging payload", e);
            }
            T(zzhvVar);
            return;
        }
        int i4 = zzcj.zza;
        try {
            zzht zzhtVarZza = zzhv.zza();
            zzia zziaVarZza = zzie.zza();
            zziaVarZza.zzo(billingResult.getResponseCode());
            zziaVarZza.zzb(billingResult.getDebugMessage());
            zziaVarZza.zzn(zzicVar);
            zzhtVarZza.zzb(zziaVarZza);
            zzhtVarZza.zzp(5);
            zziu zziuVarZza2 = zzix.zza();
            zziuVarZza2.zza(i2);
            zzhtVarZza.zzc(zziuVarZza2.zzg());
            zzhvVar = (zzhv) zzhtVarZza.zzg();
        } catch (Exception e2) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to create logging payload", e2);
        }
        R(zzhvVar);
    }

    public final void I(AlternativeBillingOnlyAvailabilityListener alternativeBillingOnlyAvailabilityListener, BillingResult billingResult, zzic zzicVar, @Nullable Exception exc) {
        K0(zzicVar, 14, billingResult, zzcj.zza(exc));
        alternativeBillingOnlyAvailabilityListener.onAlternativeBillingOnlyAvailabilityResponse(billingResult);
    }

    public final void I0(zzic zzicVar, int i2, BillingResult billingResult) {
        try {
            int i3 = zzcj.zza;
            R(zzcj.zzb(zzicVar, i2, billingResult, null, zzij.zza));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
        }
    }

    public final void J(ConsumeResponseListener consumeResponseListener, String str, BillingResult billingResult, zzic zzicVar, String str2, @Nullable Exception exc) {
        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", str2, exc);
        K0(zzicVar, 4, billingResult, zzcj.zza(exc));
        consumeResponseListener.onConsumeResponse(billingResult, str);
    }

    public final void J0(zzic zzicVar, int i2, BillingResult billingResult, long j2) {
        try {
            int i3 = zzcj.zza;
            try {
                this.f634h.i(zzcj.zzb(zzicVar, 2, billingResult, null, zzij.zza), this.m, j2);
            } catch (Throwable th) {
                com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th2);
        }
    }

    public final void K(AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener, BillingResult billingResult, zzic zzicVar, @Nullable Exception exc) {
        K0(zzicVar, 15, billingResult, zzcj.zza(exc));
        alternativeBillingOnlyReportingDetailsListener.onAlternativeBillingOnlyTokenResponse(billingResult, null);
    }

    public final void K0(zzic zzicVar, int i2, BillingResult billingResult, @Nullable String str) {
        try {
            int i3 = zzcj.zza;
            R(zzcj.zzb(zzicVar, i2, billingResult, str, zzij.zza));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
        }
    }

    public final void L(ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener, BillingResult billingResult, zzic zzicVar, @Nullable Exception exc) {
        K0(zzicVar, 24, billingResult, zzcj.zza(exc));
        externalOfferReportingDetailsListener.onExternalOfferReportingDetailsResponse(billingResult, null);
    }

    public final void L0(zzic zzicVar, int i2, BillingResult billingResult, long j2, boolean z) {
        try {
            int i3 = zzcj.zza;
            S(zzcj.zzb(zzicVar, 2, billingResult, null, zzij.zza), j2, z);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
        }
    }

    public final void M(ExternalOfferAvailabilityListener externalOfferAvailabilityListener, BillingResult billingResult, zzic zzicVar, @Nullable Exception exc) {
        K0(zzicVar, 23, billingResult, zzcj.zza(exc));
        externalOfferAvailabilityListener.onExternalOfferAvailabilityResponse(billingResult);
    }

    public final void M0(zzic zzicVar, int i2, BillingResult billingResult, @Nullable String str, long j2, boolean z) {
        try {
            int i3 = zzcj.zza;
            S(zzcj.zzb(zzicVar, 2, billingResult, str, zzij.zza), j2, z);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
        }
    }

    public final void N(ExternalOfferInformationDialogListener externalOfferInformationDialogListener, BillingResult billingResult, zzic zzicVar, @Nullable Exception exc) {
        K0(zzicVar, 25, billingResult, zzcj.zza(exc));
        externalOfferInformationDialogListener.onExternalOfferInformationDialogResponse(billingResult);
    }

    public final void N0(int i2) {
        try {
            int i3 = zzcj.zza;
            T(zzcj.zzc(i2, zzij.zza));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
        }
    }

    public final void O(BillingConfigResponseListener billingConfigResponseListener, BillingResult billingResult, zzic zzicVar, @Nullable Exception exc) {
        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "getBillingConfig got an exception.", exc);
        K0(zzicVar, 13, billingResult, zzcj.zza(exc));
        billingConfigResponseListener.onBillingConfigResponse(billingResult, null);
    }

    public final void P(AlternativeBillingOnlyInformationDialogListener alternativeBillingOnlyInformationDialogListener, BillingResult billingResult, zzic zzicVar, @Nullable Exception exc) {
        K0(zzicVar, 16, billingResult, zzcj.zza(exc));
        alternativeBillingOnlyInformationDialogListener.onAlternativeBillingOnlyInformationDialogResponse(billingResult);
    }

    public final void Q(int i2, zzic zzicVar, @Nullable Exception exc) {
        zzhv zzhvVar;
        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "showInAppMessages error.", exc);
        zzck zzckVar = this.f634h;
        String strZza = zzcj.zza(exc);
        try {
            zzia zziaVarZza = zzie.zza();
            zziaVarZza.zzo(i2);
            if (zzicVar != null) {
                zziaVarZza.zzn(zzicVar);
            }
            if (strZza != null) {
                zziaVarZza.zza(strZza);
            }
            zzht zzhtVarZza = zzhv.zza();
            zzhtVarZza.zzb(zziaVarZza);
            zzhtVarZza.zzp(30);
            zzhvVar = (zzhv) zzhtVarZza.zzg();
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to create logging payload", th);
            zzhvVar = null;
        }
        zzckVar.d(zzhvVar);
    }

    public final void R(zzhv zzhvVar) {
        try {
            this.f634h.f(zzhvVar, this.m);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
        }
    }

    public final void S(zzhv zzhvVar, long j2, boolean z) {
        try {
            this.f634h.j(zzhvVar, this.m, j2, z);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
        }
    }

    @VisibleForTesting
    public final zzbr S0(QueryProductDetailsParams queryProductDetailsParams) throws JSONException {
        com.google.android.gms.internal.play_billing.zzam zzamVar;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String strZzb = queryProductDetailsParams.zzb();
        com.google.android.gms.internal.play_billing.zzbs zzbsVarZza = queryProductDetailsParams.zza();
        int size = zzbsVarZza.size();
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 20;
            ArrayList<QueryProductDetailsParams.Product> arrayList3 = new ArrayList(zzbsVarZza.subList(i2, i3 > size ? size : i3));
            ArrayList<String> arrayList4 = new ArrayList<>();
            int size2 = arrayList3.size();
            for (int i4 = 0; i4 < size2; i4++) {
                arrayList4.add(((QueryProductDetailsParams.Product) arrayList3.get(i4)).zza());
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
            String str = this.c;
            bundle.putString("playBillingLibraryVersion", str);
            try {
                synchronized (this.a) {
                    zzamVar = this.f635i;
                }
                if (zzamVar == null) {
                    return r0(zzcm.f655j, zzic.zzbc, "Service has been reset to null.", null);
                }
                boolean z = this.w && this.D.b();
                y0(queryProductDetailsParams);
                y0(queryProductDetailsParams);
                y0(queryProductDetailsParams);
                y0(queryProductDetailsParams);
                Bundle bundleZzj = zzamVar.zzj(true != this.x ? 17 : 20, this.f633g.getPackageName(), strZzb, bundle, com.google.android.gms.internal.play_billing.zzc.zzg(str, this.d, arrayList3, (String) null, (String) null, com.google.android.gms.internal.play_billing.zza.zza(z, true, true, true, false, true), this.I.longValue()));
                if (bundleZzj == null) {
                    return r0(zzcm.A, zzic.zzR, "queryProductDetailsAsync got empty product details response.", null);
                }
                if (!bundleZzj.containsKey("DETAILS_LIST")) {
                    int iZzb = com.google.android.gms.internal.play_billing.zzc.zzb(bundleZzj, "BillingClient");
                    String strZzk = com.google.android.gms.internal.play_billing.zzc.zzk(bundleZzj, "BillingClient");
                    if (iZzb == 0) {
                        return r0(zzcm.a(6, strZzk), zzic.zzS, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                    }
                    return r0(zzcm.a(iZzb, strZzk), zzic.zzw, "getSkuDetails() failed for queryProductDetailsAsync. Response code: " + iZzb, null);
                }
                ArrayList<String> stringArrayList = bundleZzj.getStringArrayList("DETAILS_LIST");
                if (stringArrayList == null) {
                    return r0(zzcm.A, zzic.zzT, "queryProductDetailsAsync got null response list", null);
                }
                ArrayList arrayList5 = new ArrayList();
                int size3 = stringArrayList.size();
                for (int i5 = 0; i5 < size3; i5++) {
                    try {
                        ProductDetails productDetails = new ProductDetails(stringArrayList.get(i5));
                        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Got product details: ".concat(productDetails.toString()));
                        arrayList5.add(productDetails);
                    } catch (JSONException e) {
                        return r0(zzcm.a(6, "Error trying to decode SkuDetails."), zzic.zzU, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e);
                    }
                }
                ArrayList<String> stringArrayList2 = bundleZzj.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                new ArrayList();
                try {
                    ArrayList arrayList6 = new ArrayList();
                    if (stringArrayList2 == null) {
                        for (QueryProductDetailsParams.Product product : arrayList3) {
                            Iterator it = arrayList5.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    arrayList6.add(new UnfetchedProduct(new JSONObject().put("productId", product.zza()).put("type", product.zzb()).put(LoggingKeys.STATUS_CODE_KEY, 0).toString()));
                                    break;
                                }
                                ProductDetails productDetails2 = (ProductDetails) it.next();
                                if (product.zza().equals(productDetails2.getProductId()) && product.zzb().equals(productDetails2.getProductType())) {
                                    break;
                                }
                            }
                        }
                    } else {
                        Iterator<String> it2 = stringArrayList2.iterator();
                        while (it2.hasNext()) {
                            UnfetchedProduct unfetchedProduct = new UnfetchedProduct(it2.next());
                            com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Got unfetchedProduct: ".concat(unfetchedProduct.toString()));
                            arrayList6.add(unfetchedProduct);
                        }
                    }
                    arrayList.addAll(arrayList5);
                    arrayList2.addAll(arrayList6);
                    i2 = i3;
                } catch (JSONException e2) {
                    return r0(zzcm.a(6, "Error trying to decode SkuDetails."), zzic.zzU, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e2);
                }
            } catch (DeadObjectException e3) {
                return r0(zzcm.f655j, zzic.zzQ, "queryProductDetailsAsync got a remote exception (try to reconnect).", e3);
            } catch (Exception e4) {
                return r0(zzcm.f653h, zzic.zzQ, "queryProductDetailsAsync got a remote exception (try to reconnect).", e4);
            }
        }
        return new zzbr(0, "", arrayList, arrayList2);
    }

    public final void T(zzhz zzhzVar) {
        try {
            this.f634h.k(zzhzVar, this.m);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
        }
    }

    public final void U(zzic zzicVar, BillingResult billingResult, int i2) {
        try {
            int i3 = zzcj.zza;
            zzht zzhtVarZzo = zzcj.zzb(zzicVar, 6, billingResult, null, zzij.zza).zzo();
            zzjr zzjrVarZza = zzjt.zza();
            zzjrVarZza.zza(i2 > 0);
            zzjrVarZza.zzb(i2);
            zzhtVarZzo.zzo(zzjrVarZza);
            R((zzhv) zzhtVarZzo.zzg());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
        }
    }

    public final void V(int i2) {
        synchronized (this.a) {
            try {
                if (this.b == 3) {
                    return;
                }
                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Setting clientState from " + c0(this.b) + " to " + c0(i2));
                this.b = i2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final zzck V0() {
        return this.f634h;
    }

    public final synchronized void W() {
        ExecutorService executorService = this.H;
        if (executorService != null) {
            executorService.shutdownNow();
            this.H = null;
        }
    }

    public final void X(BillingClientStateListener billingClientStateListener, int i2) {
        zzic zzicVar;
        BillingResult billingResultS0;
        BillingResult billingResult;
        synchronized (this.a) {
            try {
                if (b0()) {
                    billingResultS0 = s0(i2);
                } else {
                    if (this.b == 1) {
                        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Client is already in the process of connecting to billing service.");
                        zzic zzicVar2 = zzic.zzK;
                        billingResult = zzcm.d;
                        U(zzicVar2, billingResult, i2);
                    } else if (this.b == 3) {
                        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                        zzic zzicVar3 = zzic.zzL;
                        billingResult = zzcm.f655j;
                        U(zzicVar3, billingResult, i2);
                    } else {
                        V(1);
                        if (i2 == 0) {
                            this.G = billingClientStateListener;
                            i2 = 0;
                        }
                        Y();
                        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Starting in-app billing setup.");
                        this.f636j = new zzbi(this, billingClientStateListener, i2, null);
                        this.f636j.c();
                        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                        intent.setPackage("com.android.vending");
                        List<ResolveInfo> listQueryIntentServices = this.f633g.getPackageManager().queryIntentServices(intent, 0);
                        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                            zzicVar = zzic.zzO;
                        } else {
                            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                            if (serviceInfo != null) {
                                String str = serviceInfo.packageName;
                                String str2 = serviceInfo.name;
                                if (!Objects.equals(str, "com.android.vending") || str2 == null) {
                                    zzicVar = zzic.zzN;
                                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "The device doesn't have valid Play Store.");
                                } else {
                                    ComponentName componentName = new ComponentName(str, str2);
                                    Intent intent2 = new Intent(intent);
                                    intent2.setComponent(componentName);
                                    intent2.putExtra("playBillingLibraryVersion", this.c);
                                    synchronized (this.a) {
                                        try {
                                            if (this.b == 2) {
                                                billingResultS0 = s0(i2);
                                            } else if (this.b != 1) {
                                                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                                zzic zzicVar4 = zzic.zzba;
                                                billingResult = zzcm.f655j;
                                                U(zzicVar4, billingResult, i2);
                                            } else {
                                                zzbi zzbiVar = this.f636j;
                                                if ((i2 <= 0 || Build.VERSION.SDK_INT < 29) ? this.f633g.bindService(intent2, zzbiVar, 1) : this.f633g.bindService(intent2, 1, h(), zzbiVar)) {
                                                    com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Service was bonded successfully.");
                                                    billingResultS0 = null;
                                                } else {
                                                    zzicVar = zzic.zzM;
                                                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Connection to Billing service is blocked.");
                                                }
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                            } else {
                                zzicVar = zzic.zzN;
                                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        }
                        V(0);
                        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Billing service unavailable on device.");
                        BillingResult billingResult2 = zzcm.b;
                        U(zzicVar, billingResult2, i2);
                        billingResultS0 = billingResult2;
                    }
                    billingResultS0 = billingResult;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (billingResultS0 != null) {
            billingClientStateListener.onBillingSetupFinished(billingResultS0);
        }
    }

    public final void Y() {
        synchronized (this.a) {
            if (this.f636j != null) {
                try {
                    this.f633g.unbindService(this.f636j);
                    this.f635i = null;
                    this.f636j = null;
                } catch (Throwable th) {
                    try {
                        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "There was an exception while unbinding service!", th);
                        this.f635i = null;
                        this.f636j = null;
                    } catch (Throwable th2) {
                        this.f635i = null;
                        this.f636j = null;
                        throw th2;
                    }
                }
            }
        }
    }

    public final BillingResult Y0(final BillingResult billingResult) {
        if (Thread.interrupted()) {
            return billingResult;
        }
        this.e.post(new Runnable() { // from class: com.android.billingclient.api.zzaf
            @Override // java.lang.Runnable
            public final void run() {
                BillingClientImpl.r(this.zza, billingResult);
            }
        });
        return billingResult;
    }

    public final boolean Z(long j2) {
        try {
            BillingResult billingResult = (BillingResult) u0(1).get(Build.VERSION.SDK_INT < 29 ? 0L : 3000L, TimeUnit.MILLISECONDS);
            if (billingResult.getResponseCode() == 0) {
                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Reconnection succeeded with result: " + billingResult.getResponseCode());
            } else {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Reconnection failed with result: " + billingResult.getResponseCode());
            }
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Error during reconnection attempt: ", e);
        }
        return b0();
    }

    public final void a(Context context, PurchasesUpdatedListener purchasesUpdatedListener, PendingPurchasesParams pendingPurchasesParams, @Nullable UserChoiceBillingListener userChoiceBillingListener, String str, @Nullable zzck zzckVar, BillingClient.Builder builder) {
        this.f633g = context.getApplicationContext();
        zzio zzioVarZza = zziq.zza();
        zzioVarZza.zzx(str);
        String str2 = this.d;
        if (str2 != null) {
            zzioVarZza.zzy(str2);
        }
        zzioVarZza.zzq(this.f633g.getPackageName());
        zzioVarZza.zzn(this.I.longValue());
        zzioVarZza.zzw(builder.f632g);
        zzioVarZza.zza(Build.VERSION.SDK_INT);
        zzioVarZza.zzp(828052417L);
        E0(zzioVarZza, context);
        try {
            zzioVarZza.zzb(this.f633g.getPackageManager().getPackageInfo(this.f633g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Error getting app version code.", th);
        }
        if (zzckVar != null) {
            this.f634h = zzckVar;
        } else {
            this.f634h = new zzco(this.f633g, zzioVarZza.zzg());
        }
        if (purchasesUpdatedListener == null) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new zzv(this.f633g, purchasesUpdatedListener, null, null, userChoiceBillingListener, this.f634h);
        this.D = pendingPurchasesParams;
        this.F = userChoiceBillingListener != null;
        this.E = builder.f632g;
    }

    public final boolean a0(long j2) {
        com.google.android.gms.internal.play_billing.zzbh zzbhVarZzb = com.google.android.gms.internal.play_billing.zzbh.zzb(this.J);
        long jZza = 30000;
        for (int i2 = 1; i2 <= 3; i2++) {
            try {
                long jMax = Math.max(0L, jZza);
                if (jMax <= 0) {
                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "No time remaining for reconnection attempt.");
                    return b0();
                }
                BillingResult billingResult = (BillingResult) u0(i2).get(jMax, TimeUnit.MILLISECONDS);
                if (billingResult.getResponseCode() == 0) {
                    com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Reconnection succeeded with result: " + billingResult.getResponseCode());
                    return b0();
                }
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Reconnection failed with result: " + billingResult.getResponseCode());
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                jZza = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS - zzbhVarZzb.zza(timeUnit);
                long jPow = ((long) Math.pow(2.0d, i2 - 1)) * 1000;
                if (jZza < jPow) {
                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Reconnection failed due to timeout limit reached.");
                    return b0();
                }
                if (i2 < 3 && jPow > 0) {
                    try {
                        Thread.sleep(jPow);
                        jZza = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS - zzbhVarZzb.zza(timeUnit);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Error sleeping during reconnection attempt: ", e);
                    }
                }
            } catch (Exception e2) {
                if (e2 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Error during reconnection attempt: ", e2);
            }
        }
        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Max retries reached.");
        return b0();
    }

    @Override // com.android.billingclient.api.BillingClient
    public void acknowledgePurchase(final AcknowledgePurchaseParams acknowledgePurchaseParams, final AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener) {
        if (i(new Callable() { // from class: com.android.billingclient.api.zzad
            @Override // java.util.concurrent.Callable
            public final Object call() throws Exception {
                BillingClientImpl.f1(this.zza, acknowledgePurchaseResponseListener, acknowledgePurchaseParams);
                return null;
            }
        }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, new Runnable() { // from class: com.android.billingclient.api.zzae
            @Override // java.lang.Runnable
            public final void run() {
                BillingClientImpl.n(this.zza, acknowledgePurchaseResponseListener);
            }
        }, q0(), h()) == null) {
            BillingResult billingResultT0 = t0();
            I0(zzic.zzy, 3, billingResultT0);
            acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResultT0);
        }
    }

    public final void b(Context context, PurchasesUpdatedListener purchasesUpdatedListener, PendingPurchasesParams pendingPurchasesParams, @Nullable zzb zzbVar, String str, @Nullable zzck zzckVar, BillingClient.Builder builder) {
        this.f633g = context.getApplicationContext();
        zzio zzioVarZza = zziq.zza();
        zzioVarZza.zzx(str);
        String str2 = this.d;
        if (str2 != null) {
            zzioVarZza.zzy(str2);
        }
        zzioVarZza.zzq(this.f633g.getPackageName());
        zzioVarZza.zzn(this.I.longValue());
        zzioVarZza.zzw(builder.f632g);
        zzioVarZza.zza(Build.VERSION.SDK_INT);
        zzioVarZza.zzp(828052417L);
        E0(zzioVarZza, context);
        try {
            zzioVarZza.zzb(this.f633g.getPackageManager().getPackageInfo(this.f633g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Error getting app version code.", th);
        }
        if (zzckVar != null) {
            this.f634h = zzckVar;
        } else {
            this.f634h = new zzco(this.f633g, zzioVarZza.zzg());
        }
        if (purchasesUpdatedListener == null) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new zzv(this.f633g, purchasesUpdatedListener, null, zzbVar, null, this.f634h);
        this.D = pendingPurchasesParams;
        this.F = zzbVar != null;
        this.f633g.getPackageName();
        this.E = builder.f632g;
    }

    public final boolean b0() {
        boolean z;
        synchronized (this.a) {
            try {
                z = false;
                if (this.b == 2 && this.f635i != null && this.f636j != null) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // com.android.billingclient.api.BillingClient
    public void consumeAsync(final ConsumeParams consumeParams, final ConsumeResponseListener consumeResponseListener) {
        if (i(new Callable() { // from class: com.android.billingclient.api.zzao
            @Override // java.util.concurrent.Callable
            public final Object call() {
                BillingClientImpl.d1(this.zza, consumeResponseListener, consumeParams);
                return null;
            }
        }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, new Runnable() { // from class: com.android.billingclient.api.zzap
            @Override // java.lang.Runnable
            public final void run() {
                BillingClientImpl.j(this.zza, consumeResponseListener, consumeParams);
            }
        }, q0(), h()) == null) {
            BillingResult billingResultT0 = t0();
            I0(zzic.zzy, 4, billingResultT0);
            consumeResponseListener.onConsumeResponse(billingResultT0, consumeParams.getPurchaseToken());
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    @zzf
    public void createAlternativeBillingOnlyReportingDetailsAsync(final AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener) {
        if (i(new Callable() { // from class: com.android.billingclient.api.zzai
            @Override // java.util.concurrent.Callable
            public final Object call() throws Exception {
                BillingClientImpl.f(this.zza, alternativeBillingOnlyReportingDetailsListener);
                return null;
            }
        }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, new Runnable() { // from class: com.android.billingclient.api.zzaj
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.K(alternativeBillingOnlyReportingDetailsListener, zzcm.f656k, zzic.zzx, null);
            }
        }, q0(), h()) == null) {
            K(alternativeBillingOnlyReportingDetailsListener, t0(), zzic.zzy, null);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    @zzh
    public void createExternalOfferReportingDetailsAsync(final ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener) {
        if (i(new Callable() { // from class: com.android.billingclient.api.zzak
            @Override // java.util.concurrent.Callable
            public final Object call() throws Exception {
                BillingClientImpl.d(this.zza, externalOfferReportingDetailsListener);
                return null;
            }
        }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, new Runnable() { // from class: com.android.billingclient.api.zzas
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.L(externalOfferReportingDetailsListener, zzcm.f656k, zzic.zzx, null);
            }
        }, q0(), h()) == null) {
            L(externalOfferReportingDetailsListener, t0(), zzic.zzy, null);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public void endConnection() {
        N0(12);
        synchronized (this.a) {
            try {
                if (this.f != null) {
                    this.f.f();
                    try {
                        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Unbinding from service.");
                        Y();
                    } catch (Throwable th) {
                        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "There was an exception while unbinding from the service while ending connection!", th);
                    }
                    try {
                        W();
                        V(3);
                    } catch (Throwable th2) {
                        try {
                            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "There was an exception while shutting down the executor service while ending connection!", th2);
                            V(3);
                        } catch (Throwable th3) {
                            V(3);
                            this.G = null;
                            throw th3;
                        }
                    }
                    this.G = null;
                } else {
                    com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Unbinding from service.");
                    Y();
                    W();
                    V(3);
                    this.G = null;
                }
            } catch (Throwable th4) {
                com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "There was an exception while shutting down broadcast manager while ending connection!", th4);
            }
            throw th;
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    @zzi
    public void getBillingConfigAsync(GetBillingConfigParams getBillingConfigParams, final BillingConfigResponseListener billingConfigResponseListener) {
        if (i(new Callable() { // from class: com.android.billingclient.api.zzag
            @Override // java.util.concurrent.Callable
            public final Object call() throws Exception {
                BillingClientImpl.h1(this.zza, billingConfigResponseListener);
                return null;
            }
        }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, new Runnable() { // from class: com.android.billingclient.api.zzah
            @Override // java.lang.Runnable
            public final void run() {
                BillingClientImpl.l(this.zza, billingConfigResponseListener);
            }
        }, q0(), h()) == null) {
            BillingResult billingResultT0 = t0();
            I0(zzic.zzy, 13, billingResultT0);
            billingConfigResponseListener.onBillingConfigResponse(billingResultT0, null);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public final int getConnectionState() {
        int i2;
        synchronized (this.a) {
            i2 = this.b;
        }
        return i2;
    }

    public final synchronized ExecutorService h() {
        try {
            if (this.H == null) {
                this.H = Executors.newFixedThreadPool(com.google.android.gms.internal.play_billing.zzc.zza, new zzay(this));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.H;
    }

    @Override // com.android.billingclient.api.BillingClient
    @zzf
    public void isAlternativeBillingOnlyAvailableAsync(final AlternativeBillingOnlyAvailabilityListener alternativeBillingOnlyAvailabilityListener) {
        if (i(new Callable() { // from class: com.android.billingclient.api.zzal
            @Override // java.util.concurrent.Callable
            public final Object call() throws Exception {
                BillingClientImpl.g(this.zza, alternativeBillingOnlyAvailabilityListener);
                return null;
            }
        }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, new Runnable() { // from class: com.android.billingclient.api.zzam
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.I(alternativeBillingOnlyAvailabilityListener, zzcm.f656k, zzic.zzx, null);
            }
        }, q0(), h()) == null) {
            I(alternativeBillingOnlyAvailabilityListener, t0(), zzic.zzy, null);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    @zzh
    public void isExternalOfferAvailableAsync(final ExternalOfferAvailabilityListener externalOfferAvailabilityListener) {
        if (i(new Callable() { // from class: com.android.billingclient.api.zzax
            @Override // java.util.concurrent.Callable
            public final Object call() throws Exception {
                BillingClientImpl.c(this.zza, externalOfferAvailabilityListener);
                return null;
            }
        }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, new Runnable() { // from class: com.android.billingclient.api.zzy
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.M(externalOfferAvailabilityListener, zzcm.f656k, zzic.zzx, null);
            }
        }, q0(), h()) == null) {
            M(externalOfferAvailabilityListener, t0(), zzic.zzy, null);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:63:0x00f3  */
    @Override // com.android.billingclient.api.BillingClient
    public final BillingResult isFeatureSupported(String str) {
        if (!Z(3000L)) {
            BillingResult billingResult = zzcm.f655j;
            zzic zzicVar = zzic.zzb;
            if (billingResult.getResponseCode() != 0) {
                I0(zzicVar, 5, billingResult);
            } else {
                N0(5);
            }
            return billingResult;
        }
        BillingResult billingResult2 = zzcm.a;
        switch (str) {
            case "subscriptions":
                BillingResult billingResult3 = this.f637k ? zzcm.f654i : zzcm.l;
                H0(billingResult3, zzic.zzi, 2);
                return billingResult3;
            case "subscriptionsUpdate":
                BillingResult billingResult4 = this.l ? zzcm.f654i : zzcm.m;
                H0(billingResult4, zzic.zzj, 3);
                return billingResult4;
            case "priceChangeConfirmation":
                BillingResult billingResult5 = this.o ? zzcm.f654i : zzcm.n;
                H0(billingResult5, zzic.zzI, 4);
                return billingResult5;
            case "bbb":
                BillingResult billingResult6 = this.q ? zzcm.f654i : zzcm.s;
                H0(billingResult6, zzic.zzD, 5);
                return billingResult6;
            case "aaa":
                BillingResult billingResult7 = this.s ? zzcm.f654i : zzcm.o;
                H0(billingResult7, zzic.zzE, 6);
                return billingResult7;
            case "ddd":
                BillingResult billingResult8 = this.r ? zzcm.f654i : zzcm.q;
                H0(billingResult8, zzic.zzu, 7);
                return billingResult8;
            case "ccc":
                BillingResult billingResult9 = this.t ? zzcm.f654i : zzcm.p;
                H0(billingResult9, zzic.zzs, 8);
                return billingResult9;
            case "eee":
                BillingResult billingResult10 = this.t ? zzcm.f654i : zzcm.p;
                H0(billingResult10, zzic.zzai, 9);
                return billingResult10;
            case "fff":
                BillingResult billingResult11 = this.u ? zzcm.f654i : zzcm.r;
                H0(billingResult11, zzic.zzt, 10);
                return billingResult11;
            case "ggg":
                BillingResult billingResult12 = this.v ? zzcm.f654i : zzcm.y;
                H0(billingResult12, zzic.zzF, 11);
                return billingResult12;
            case "hhh":
                BillingResult billingResult13 = this.v ? zzcm.f654i : zzcm.z;
                H0(billingResult13, zzic.zzG, 12);
                return billingResult13;
            case "iii":
                BillingResult billingResult14 = this.x ? zzcm.f654i : zzcm.B;
                H0(billingResult14, zzic.zzah, 13);
                return billingResult14;
            case "jjj":
                BillingResult billingResult15 = this.y ? zzcm.f654i : zzcm.C;
                H0(billingResult15, zzic.zzan, 14);
                return billingResult15;
            case "kkk":
                BillingResult billingResult16 = this.B ? zzcm.f654i : zzcm.t;
                H0(billingResult16, zzic.zzaE, 18);
                return billingResult16;
            case "lll":
                BillingResult billingResult17 = this.A ? zzcm.f654i : zzcm.u;
                H0(billingResult17, zzic.zzaZ, 19);
                return billingResult17;
            case "mmm":
                BillingResult billingResult18 = this.B ? zzcm.f654i : zzcm.v;
                H0(billingResult18, zzic.zzbo, 20);
                return billingResult18;
            case "nnn":
                BillingResult billingResult19 = this.C ? zzcm.f654i : zzcm.w;
                H0(billingResult19, zzic.zzbH, 21);
                return billingResult19;
            default:
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Unsupported feature: ".concat(str));
                BillingResult billingResult20 = zzcm.x;
                H0(billingResult20, zzic.zzH, 1);
                return billingResult20;
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public final boolean isReady() {
        if (this.E) {
            return true;
        }
        return b0();
    }

    public final void j0(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            this.e.post(runnable);
        }
    }

    /* JADX WARN: Code duplicated, block: B:132:0x0392  */
    /* JADX WARN: Code duplicated, block: B:135:0x039d  */
    /* JADX WARN: Code duplicated, block: B:136:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:138:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:148:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:150:0x03eb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:152:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:154:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:155:0x03f7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [android.content.Intent] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v20, types: [long] */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r27v0, types: [com.android.billingclient.api.BillingClientImpl] */
    /* JADX WARN: Type inference failed for: r28v0, types: [android.app.Activity, android.content.Context] */
    /* JADX WARN: Type inference failed for: r6v2, types: [long] */
    /* JADX WARN: Type inference failed for: r6v3, types: [long] */
    @Override // com.android.billingclient.api.BillingClient
    public BillingResult launchBillingFlow(Activity activity, final BillingFlowParams billingFlowParams) {
        boolean zD;
        String productId;
        String productType;
        String str;
        boolean z;
        Future futureI;
        ?? r10;
        boolean z2;
        zzic zzicVarZzb;
        String string;
        Object obj;
        BillingFlowParams.ProductDetailsParams productDetailsParams;
        String str2;
        boolean z3;
        Intent intent;
        int i2;
        long jNextLong = new Random().nextLong();
        if (this.f == null || this.f.d() == null) {
            zzic zzicVar = zzic.zzl;
            BillingResult billingResult = zzcm.D;
            J0(zzicVar, 2, billingResult, jNextLong);
            return billingResult;
        }
        if (!Z(3000L)) {
            zzic zzicVar2 = zzic.zzb;
            BillingResult billingResult2 = zzcm.f655j;
            J0(zzicVar2, 2, billingResult2, jNextLong);
            Y0(billingResult2);
            return billingResult2;
        }
        synchronized (this.a) {
            try {
                zD = this.f636j != null ? this.f636j.d() : false;
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList arrayListZzj = billingFlowParams.zzj();
        List listZzk = billingFlowParams.zzk();
        SkuDetails skuDetails = (SkuDetails) com.google.android.gms.internal.play_billing.zzbx.zza(arrayListZzj, (Object) null);
        BillingFlowParams.ProductDetailsParams productDetailsParams2 = (BillingFlowParams.ProductDetailsParams) com.google.android.gms.internal.play_billing.zzbx.zza(listZzk, (Object) null);
        if (skuDetails != null) {
            productId = skuDetails.getSku();
            productType = skuDetails.getType();
        } else {
            productId = productDetailsParams2.zza().getProductId();
            productType = productDetailsParams2.zza().getProductType();
        }
        final String str3 = productId;
        final String str4 = productType;
        if (str4.equals("subs") && !this.f637k) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support subscriptions.");
            zzic zzicVar3 = zzic.zzi;
            BillingResult billingResult3 = zzcm.l;
            L0(zzicVar3, 2, billingResult3, jNextLong, zD);
            Y0(billingResult3);
            return billingResult3;
        }
        if (billingFlowParams.i() && !this.n) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support extra params for buy intent.");
            zzic zzicVar4 = zzic.zzr;
            BillingResult billingResult4 = zzcm.f;
            L0(zzicVar4, 2, billingResult4, jNextLong, zD);
            Y0(billingResult4);
            return billingResult4;
        }
        if (arrayListZzj.size() > 1 && !this.t) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support multi-item purchases.");
            zzic zzicVar5 = zzic.zzs;
            BillingResult billingResult5 = zzcm.p;
            L0(zzicVar5, 2, billingResult5, jNextLong, zD);
            Y0(billingResult5);
            return billingResult5;
        }
        if (!listZzk.isEmpty() && !this.u) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support purchases with ProductDetails.");
            zzic zzicVar6 = zzic.zzt;
            BillingResult billingResult6 = zzcm.r;
            L0(zzicVar6, 2, billingResult6, jNextLong, zD);
            Y0(billingResult6);
            return billingResult6;
        }
        BillingResult billingResultA = billingFlowParams.a();
        if (billingResultA != zzcm.f654i) {
            L0(zzic.zzbd, 2, billingResultA, jNextLong, zD);
            Y0(billingResultA);
            return billingResultA;
        }
        if (this.n) {
            z = zD;
            final Bundle bundleZzf = com.google.android.gms.internal.play_billing.zzc.zzf(billingFlowParams, this.p, this.w, this.D.a(), this.D.b(), this.F, this.c, this.d, this.I.longValue(), this.f633g.getPackageName(), jNextLong);
            if (arrayListZzj.isEmpty()) {
                productDetailsParams = productDetailsParams2;
                ArrayList<String> arrayList = new ArrayList<>(listZzk.size() - 1);
                ArrayList<String> arrayList2 = new ArrayList<>(listZzk.size() - 1);
                ArrayList<String> arrayList3 = new ArrayList<>();
                ArrayList<String> arrayList4 = new ArrayList<>();
                ArrayList<String> arrayList5 = new ArrayList<>();
                ArrayList<Integer> arrayList6 = new ArrayList<>();
                for (int i3 = 0; i3 < listZzk.size(); i3++) {
                    BillingFlowParams.ProductDetailsParams productDetailsParams3 = (BillingFlowParams.ProductDetailsParams) listZzk.get(i3);
                    ProductDetails productDetailsZza = productDetailsParams3.zza();
                    if (!productDetailsZza.a().isEmpty()) {
                        arrayList3.add(productDetailsZza.a());
                    }
                    String strZzb = productDetailsParams3.zzb();
                    arrayList4.add(strZzb);
                    String strB = productDetailsZza.b(strZzb);
                    if (!TextUtils.isEmpty(strB)) {
                        arrayList5.add(strB);
                    }
                    if (i3 > 0) {
                        arrayList.add(((BillingFlowParams.ProductDetailsParams) listZzk.get(i3)).zza().getProductId());
                        arrayList2.add(((BillingFlowParams.ProductDetailsParams) listZzk.get(i3)).zza().getProductType());
                    }
                }
                bundleZzf.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList4);
                if (!arrayList6.isEmpty()) {
                    bundleZzf.putIntegerArrayList("autoPayBalanceThresholdList", arrayList6);
                }
                if (!arrayList3.isEmpty()) {
                    bundleZzf.putStringArrayList("skuDetailsTokens", arrayList3);
                }
                if (!arrayList5.isEmpty()) {
                    bundleZzf.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList5);
                }
                if (!arrayList.isEmpty()) {
                    bundleZzf.putStringArrayList("additionalSkus", arrayList);
                    bundleZzf.putStringArrayList("additionalSkuTypes", arrayList2);
                }
            } else {
                ArrayList<String> arrayList7 = new ArrayList<>();
                ArrayList<String> arrayList8 = new ArrayList<>();
                ArrayList<String> arrayList9 = new ArrayList<>();
                ArrayList<Integer> arrayList10 = new ArrayList<>();
                ArrayList<String> arrayList11 = new ArrayList<>();
                Iterator it = arrayListZzj.iterator();
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                boolean z7 = false;
                while (it.hasNext()) {
                    SkuDetails skuDetails2 = (SkuDetails) it.next();
                    if (!skuDetails2.a().isEmpty()) {
                        arrayList7.add(skuDetails2.a());
                    }
                    String strZzc = skuDetails2.zzc();
                    Iterator it2 = it;
                    String strZzb2 = skuDetails2.zzb();
                    int iZza = skuDetails2.zza();
                    BillingFlowParams.ProductDetailsParams productDetailsParams4 = productDetailsParams2;
                    String strZze = skuDetails2.zze();
                    arrayList8.add(strZzc);
                    z4 |= !TextUtils.isEmpty(strZzc);
                    arrayList9.add(strZzb2);
                    z5 |= !TextUtils.isEmpty(strZzb2);
                    arrayList10.add(Integer.valueOf(iZza));
                    z6 |= iZza != 0;
                    z7 |= !TextUtils.isEmpty(strZze);
                    arrayList11.add(strZze);
                    it = it2;
                    productDetailsParams2 = productDetailsParams4;
                }
                productDetailsParams = productDetailsParams2;
                if (!arrayList7.isEmpty()) {
                    bundleZzf.putStringArrayList("skuDetailsTokens", arrayList7);
                }
                if (z4) {
                    bundleZzf.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList8);
                }
                if (z5) {
                    bundleZzf.putStringArrayList("SKU_OFFER_ID_LIST", arrayList9);
                }
                if (z6) {
                    bundleZzf.putIntegerArrayList("SKU_OFFER_TYPE_LIST", arrayList10);
                }
                if (z7) {
                    bundleZzf.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList11);
                }
                if (arrayListZzj.size() > 1) {
                    ArrayList<String> arrayList12 = new ArrayList<>(arrayListZzj.size() - 1);
                    ArrayList<String> arrayList13 = new ArrayList<>(arrayListZzj.size() - 1);
                    for (int i4 = 1; i4 < arrayListZzj.size(); i4++) {
                        arrayList12.add(((SkuDetails) arrayListZzj.get(i4)).getSku());
                        arrayList13.add(((SkuDetails) arrayListZzj.get(i4)).getType());
                    }
                    bundleZzf.putStringArrayList("additionalSkus", arrayList12);
                    bundleZzf.putStringArrayList("additionalSkuTypes", arrayList13);
                }
            }
            if (bundleZzf.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.r) {
                zzic zzicVar7 = zzic.zzu;
                BillingResult billingResult7 = zzcm.q;
                L0(zzicVar7, 2, billingResult7, jNextLong, z);
                Y0(billingResult7);
                return billingResult7;
            }
            if (skuDetails == null || TextUtils.isEmpty(skuDetails.zzd())) {
                if (productDetailsParams == null || TextUtils.isEmpty(productDetailsParams.zza().zza())) {
                    str2 = null;
                    z3 = false;
                } else {
                    bundleZzf.putString("skuPackageName", productDetailsParams.zza().zza());
                }
                if (!TextUtils.isEmpty(str2)) {
                    bundleZzf.putString("accountName", str2);
                }
                intent = activity.getIntent();
                if (intent == null) {
                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Activity's intent is null.");
                } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                    String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                    bundleZzf.putString("proxyPackage", stringExtra);
                    try {
                        bundleZzf.putString("proxyPackageVersion", this.f633g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                    } catch (PackageManager.NameNotFoundException unused) {
                        bundleZzf.putString("proxyPackageVersion", "package not found");
                    }
                }
                if (!this.u && !listZzk.isEmpty()) {
                    i2 = 17;
                } else if (!this.s && z3) {
                    i2 = 15;
                } else if (this.p) {
                    i2 = 9;
                } else {
                    i2 = 6;
                }
                final int i5 = i2;
                str = str2;
                jNextLong = jNextLong;
                futureI = i(new Callable() { // from class: com.android.billingclient.api.zzz
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return this.zza.o0(i5, str3, str4, billingFlowParams, bundleZzf);
                    }
                }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, null, this.e, h());
                r10 = bundleZzf;
            } else {
                bundleZzf.putString("skuPackageName", skuDetails.zzd());
            }
            str2 = null;
            z3 = true;
            if (!TextUtils.isEmpty(str2)) {
                bundleZzf.putString("accountName", str2);
            }
            intent = activity.getIntent();
            if (intent == null) {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Activity's intent is null.");
            } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                String stringExtra2 = intent.getStringExtra("PROXY_PACKAGE");
                bundleZzf.putString("proxyPackage", stringExtra2);
                bundleZzf.putString("proxyPackageVersion", this.f633g.getPackageManager().getPackageInfo(stringExtra2, 0).versionName);
            }
            if (!this.u) {
                if (!this.s) {
                    if (this.p) {
                        i2 = 9;
                    } else {
                        i2 = 6;
                    }
                } else if (this.p) {
                    i2 = 9;
                } else {
                    i2 = 6;
                }
            } else if (!this.s) {
                if (this.p) {
                    i2 = 9;
                } else {
                    i2 = 6;
                }
            } else if (this.p) {
                i2 = 9;
            } else {
                i2 = 6;
            }
            final int i6 = i2;
            str = str2;
            jNextLong = jNextLong;
            futureI = i(new Callable() { // from class: com.android.billingclient.api.zzz
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.zza.o0(i6, str3, str4, billingFlowParams, bundleZzf);
                }
            }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, null, this.e, h());
            r10 = bundleZzf;
        } else {
            str = null;
            z = zD;
            final String str5 = str3;
            futureI = i(new Callable() { // from class: com.android.billingclient.api.zzaa
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.zza.p0(str5, str4);
                }
            }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, null, this.e, h());
            r10 = str5;
        }
        try {
            if (futureI == null) {
                try {
                    zzic zzicVar8 = zzic.zzy;
                    BillingResult billingResult8 = zzcm.c;
                    L0(zzicVar8, 2, billingResult8, jNextLong, z);
                    Y0(billingResult8);
                    return billingResult8;
                } catch (CancellationException e) {
                    e = e;
                    r10 = jNextLong;
                    z2 = z;
                    com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                    zzic zzicVar9 = zzic.zzd;
                    BillingResult billingResult9 = zzcm.f656k;
                    M0(zzicVar9, 2, billingResult9, zzcj.zza(e), r10, z2);
                    Y0(billingResult9);
                    return billingResult9;
                } catch (TimeoutException e2) {
                    e = e2;
                    r10 = jNextLong;
                    z2 = z;
                    com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                    zzic zzicVar10 = zzic.zzd;
                    BillingResult billingResult10 = zzcm.f656k;
                    M0(zzicVar10, 2, billingResult10, zzcj.zza(e), r10, z2);
                    Y0(billingResult10);
                    return billingResult10;
                } catch (Exception e3) {
                    e = e3;
                    r10 = jNextLong;
                    z2 = z;
                    com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                    zzic zzicVar11 = zzic.zze;
                    BillingResult billingResult11 = zzcm.f655j;
                    M0(zzicVar11, 2, billingResult11, zzcj.zza(e), r10, z2);
                    Y0(billingResult11);
                    return billingResult11;
                }
            }
            r10 = jNextLong;
            Bundle bundle = (Bundle) futureI.get(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, TimeUnit.MILLISECONDS);
            int iZzb = com.google.android.gms.internal.play_billing.zzc.zzb(bundle, "BillingClient");
            String strZzk = com.google.android.gms.internal.play_billing.zzc.zzk(bundle, "BillingClient");
            if (iZzb == 0) {
                ?? intent2 = new Intent((Context) activity, (Class<?>) ProxyBillingActivity.class);
                intent2.putExtra("BUY_INTENT", (PendingIntent) bundle.getParcelable("BUY_INTENT"));
                intent2.putExtra("billingClientTransactionId", r10);
                z2 = z;
                try {
                    intent2.putExtra("wasServiceAutoReconnected", z2);
                    activity.startActivity(intent2);
                    return zzcm.f654i;
                } catch (CancellationException e4) {
                    e = e4;
                    com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                    zzic zzicVar12 = zzic.zzd;
                    BillingResult billingResult12 = zzcm.f656k;
                    M0(zzicVar12, 2, billingResult12, zzcj.zza(e), r10, z2);
                    Y0(billingResult12);
                    return billingResult12;
                } catch (TimeoutException e5) {
                    e = e5;
                    com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                    zzic zzicVar13 = zzic.zzd;
                    BillingResult billingResult13 = zzcm.f656k;
                    M0(zzicVar13, 2, billingResult13, zzcj.zza(e), r10, z2);
                    Y0(billingResult13);
                    return billingResult13;
                } catch (Exception e6) {
                    e = e6;
                    com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                    zzic zzicVar14 = zzic.zze;
                    BillingResult billingResult14 = zzcm.f655j;
                    M0(zzicVar14, 2, billingResult14, zzcj.zza(e), r10, z2);
                    Y0(billingResult14);
                    return billingResult14;
                }
            }
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Unable to buy item, Error response code: " + iZzb);
            BillingResult billingResultA2 = zzcm.a(iZzb, strZzk);
            try {
                if (bundle == null || (obj = bundle.get("LOG_REASON")) == null) {
                    zzicVarZzb = zzic.zza;
                } else if (obj instanceof Integer) {
                    zzicVarZzb = zzic.zzb(((Integer) obj).intValue());
                } else {
                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                    zzicVarZzb = zzic.zza;
                }
            } catch (Throwable th2) {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th2.getMessage())));
                zzicVarZzb = zzic.zza;
            }
            if (zzicVarZzb == zzic.zza) {
                zzicVarZzb = zzic.zzw;
            }
            zzic zzicVar15 = zzicVarZzb;
            if (bundle == null) {
                string = str;
            } else {
                try {
                    string = bundle.getString("ADDITIONAL_LOG_DETAILS");
                } catch (Throwable th3) {
                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th3.getMessage())));
                    string = str;
                }
            }
            M0(zzicVar15, 2, billingResultA2, string, r10, z);
            Y0(billingResultA2);
            return billingResultA2;
        } catch (CancellationException e7) {
            e = e7;
        } catch (TimeoutException e8) {
            e = e8;
        } catch (Exception e9) {
            e = e9;
        }
    }

    public final /* synthetic */ Bundle o0(int i2, String str, String str2, BillingFlowParams billingFlowParams, Bundle bundle) throws Exception {
        com.google.android.gms.internal.play_billing.zzam zzamVar;
        try {
            synchronized (this.a) {
                zzamVar = this.f635i;
            }
            return zzamVar == null ? com.google.android.gms.internal.play_billing.zzc.zzd(zzcm.f655j, zzic.zzbc) : zzamVar.zzg(i2, this.f633g.getPackageName(), str, str2, (String) null, bundle);
        } catch (DeadObjectException e) {
            return com.google.android.gms.internal.play_billing.zzc.zze(zzcm.f655j, zzic.zze, zzcj.zza(e));
        } catch (Exception e2) {
            return com.google.android.gms.internal.play_billing.zzc.zze(zzcm.f653h, zzic.zze, zzcj.zza(e2));
        }
    }

    public final /* synthetic */ Bundle p0(String str, String str2) throws Exception {
        com.google.android.gms.internal.play_billing.zzam zzamVar;
        try {
            synchronized (this.a) {
                zzamVar = this.f635i;
            }
            return zzamVar == null ? com.google.android.gms.internal.play_billing.zzc.zzd(zzcm.f655j, zzic.zzbc) : zzamVar.zzf(3, this.f633g.getPackageName(), str, str2, (String) null);
        } catch (DeadObjectException e) {
            return com.google.android.gms.internal.play_billing.zzc.zze(zzcm.f655j, zzic.zze, zzcj.zza(e));
        } catch (Exception e2) {
            return com.google.android.gms.internal.play_billing.zzc.zze(zzcm.f653h, zzic.zze, zzcj.zza(e2));
        }
    }

    public final Handler q0() {
        return Looper.myLooper() == null ? this.e : new Handler(Looper.myLooper());
    }

    @Override // com.android.billingclient.api.BillingClient
    public void queryProductDetailsAsync(final QueryProductDetailsParams queryProductDetailsParams, final ProductDetailsResponseListener productDetailsResponseListener) {
        if (i(new Callable() { // from class: com.android.billingclient.api.zzat
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                BillingClientImpl.e1(this.zza, productDetailsResponseListener, queryProductDetailsParams);
                return null;
            }
        }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, new Runnable() { // from class: com.android.billingclient.api.zzau
            @Override // java.lang.Runnable
            public final void run() {
                BillingClientImpl.p(this.zza, productDetailsResponseListener);
            }
        }, q0(), h()) == null) {
            BillingResult billingResultT0 = t0();
            I0(zzic.zzy, 7, billingResultT0);
            productDetailsResponseListener.onProductDetailsResponse(billingResultT0, new QueryProductDetailsResult(com.google.android.gms.internal.play_billing.zzbs.zzk(), com.google.android.gms.internal.play_billing.zzbs.zzk()));
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void queryPurchasesAsync(QueryPurchasesParams queryPurchasesParams, final PurchasesResponseListener purchasesResponseListener) {
        if (i(new zzaz(this, purchasesResponseListener, queryPurchasesParams.zza(), queryPurchasesParams.getIncludeSuspendedSubscriptions()), WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, new Runnable() { // from class: com.android.billingclient.api.zzaw
            @Override // java.lang.Runnable
            public final void run() {
                BillingClientImpl.k(this.zza, purchasesResponseListener);
            }
        }, q0(), h()) == null) {
            BillingResult billingResultT0 = t0();
            I0(zzic.zzy, 9, billingResultT0);
            purchasesResponseListener.onQueryPurchasesResponse(billingResultT0, com.google.android.gms.internal.play_billing.zzbs.zzk());
        }
    }

    public final zzbr r0(BillingResult billingResult, zzic zzicVar, String str, @Nullable Exception exc) {
        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", str, exc);
        K0(zzicVar, 7, billingResult, zzcj.zza(exc));
        return new zzbr(billingResult.getResponseCode(), billingResult.getDebugMessage(), new ArrayList(), new ArrayList());
    }

    public final BillingResult s0(int i2) {
        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Service connection is valid. No need to re-initialize.");
        zzhx zzhxVarZza = zzhz.zza();
        zzhxVarZza.zzo(6);
        zzjr zzjrVarZza = zzjt.zza();
        zzjrVarZza.zzn(true);
        zzjrVarZza.zza(i2 > 0);
        zzjrVarZza.zzb(i2);
        zzhxVarZza.zzn(zzjrVarZza);
        T((zzhz) zzhxVarZza.zzg());
        return zzcm.f654i;
    }

    @Override // com.android.billingclient.api.BillingClient
    @zzf
    public BillingResult showAlternativeBillingOnlyInformationDialog(final Activity activity, final AlternativeBillingOnlyInformationDialogListener alternativeBillingOnlyInformationDialogListener) {
        if (activity == null) {
            throw new IllegalArgumentException("Please provide a valid activity.");
        }
        if (!Z(3000L)) {
            zzic zzicVar = zzic.zzb;
            BillingResult billingResult = zzcm.f655j;
            I0(zzicVar, 16, billingResult);
            return billingResult;
        }
        if (!this.y) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current Play Store version doesn't support alternative billing only.");
            zzic zzicVar2 = zzic.zzan;
            BillingResult billingResult2 = zzcm.C;
            I0(zzicVar2, 16, billingResult2);
            return billingResult2;
        }
        Handler handler = this.e;
        final zzbb zzbbVar = new zzbb(this, handler, alternativeBillingOnlyInformationDialogListener);
        if (i(new Callable() { // from class: com.android.billingclient.api.zzab
            @Override // java.util.concurrent.Callable
            public final Object call() throws Exception {
                BillingClientImpl.l1(this.zza, alternativeBillingOnlyInformationDialogListener, activity, zzbbVar);
                return null;
            }
        }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, new Runnable() { // from class: com.android.billingclient.api.zzac
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.P(alternativeBillingOnlyInformationDialogListener, zzcm.f656k, zzic.zzx, null);
            }
        }, handler, h()) != null) {
            return zzcm.f654i;
        }
        BillingResult billingResultT0 = t0();
        I0(zzic.zzy, 16, billingResultT0);
        return billingResultT0;
    }

    @Override // com.android.billingclient.api.BillingClient
    @zzh
    public BillingResult showExternalOfferInformationDialog(final Activity activity, final ExternalOfferInformationDialogListener externalOfferInformationDialogListener) {
        if (activity == null) {
            throw new IllegalArgumentException("Please provide a valid activity.");
        }
        if (!Z(3000L)) {
            zzic zzicVar = zzic.zzb;
            BillingResult billingResult = zzcm.f655j;
            I0(zzicVar, 25, billingResult);
            return billingResult;
        }
        if (!this.z) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current Play Store version doesn't support external offer.");
            zzic zzicVar2 = zzic.zzaE;
            BillingResult billingResult2 = zzcm.t;
            I0(zzicVar2, 25, billingResult2);
            return billingResult2;
        }
        Handler handler = this.e;
        final zzbc zzbcVar = new zzbc(this, handler, externalOfferInformationDialogListener);
        if (i(new Callable() { // from class: com.android.billingclient.api.zzaq
            @Override // java.util.concurrent.Callable
            public final Object call() throws Exception {
                BillingClientImpl.e(this.zza, externalOfferInformationDialogListener, activity, zzbcVar);
                return null;
            }
        }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, new Runnable() { // from class: com.android.billingclient.api.zzar
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.N(externalOfferInformationDialogListener, zzcm.f656k, zzic.zzx, null);
            }
        }, handler, h()) != null) {
            return zzcm.f654i;
        }
        BillingResult billingResultT0 = t0();
        I0(zzic.zzy, 25, billingResultT0);
        return billingResultT0;
    }

    @Override // com.android.billingclient.api.BillingClient
    public final BillingResult showInAppMessages(final Activity activity, InAppMessageParams inAppMessageParams, InAppMessageResponseListener inAppMessageResponseListener) {
        if (!Z(3000L)) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Service disconnected.");
            return zzcm.f655j;
        }
        if (!this.q) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support showing in-app messages.");
            return zzcm.s;
        }
        View viewFindViewById = activity.findViewById(R.id.content);
        IBinder windowToken = viewFindViewById.getWindowToken();
        Rect rect = new Rect();
        viewFindViewById.getGlobalVisibleRect(rect);
        final Bundle bundle = new Bundle();
        BundleCompat.putBinder(bundle, "KEY_WINDOW_TOKEN", windowToken);
        bundle.putInt("KEY_DIMEN_LEFT", rect.left);
        bundle.putInt("KEY_DIMEN_TOP", rect.top);
        bundle.putInt("KEY_DIMEN_RIGHT", rect.right);
        bundle.putInt("KEY_DIMEN_BOTTOM", rect.bottom);
        bundle.putString("playBillingLibraryVersion", this.c);
        String str = this.d;
        if (str != null) {
            bundle.putString("playBillingLibraryWrapperVersion", str);
        }
        bundle.putIntegerArrayList("KEY_CATEGORY_IDS", inAppMessageParams.a());
        Handler handler = this.e;
        final zzba zzbaVar = new zzba(this, handler, inAppMessageResponseListener);
        i(new Callable() { // from class: com.android.billingclient.api.zzav
            @Override // java.util.concurrent.Callable
            public final Object call() throws Exception {
                BillingClientImpl.g1(this.zza, bundle, activity, zzbaVar);
                return null;
            }
        }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, null, handler, h());
        return zzcm.f654i;
    }

    @Override // com.android.billingclient.api.BillingClient
    public void startConnection(BillingClientStateListener billingClientStateListener) {
        X(billingClientStateListener, 0);
    }

    public final BillingResult t0() {
        BillingResult billingResult;
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i2 = 0; i2 < 2; i2++) {
                if (this.b == iArr[i2]) {
                    billingResult = zzcm.f655j;
                }
            }
            billingResult = zzcm.f653h;
        }
        return billingResult;
    }

    public final com.google.android.gms.internal.play_billing.zzcy u0(final int i2) {
        if (this.E && !b0()) {
            return com.google.android.gms.internal.play_billing.zzu.zza(new com.google.android.gms.internal.play_billing.zzr() { // from class: com.android.billingclient.api.zzx
                public final Object zza(com.google.android.gms.internal.play_billing.zzp zzpVar) {
                    return BillingClientImpl.c1(this.zza, i2, zzpVar);
                }
            });
        }
        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Already connected or not opted into auto reconnection.");
        return com.google.android.gms.internal.play_billing.zzct.zza(zzcm.f654i);
    }

    public final /* synthetic */ Object v0(AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener, AcknowledgePurchaseParams acknowledgePurchaseParams) throws Exception {
        com.google.android.gms.internal.play_billing.zzam zzamVar;
        try {
            if (!a0(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS)) {
                zzic zzicVar = zzic.zzb;
                BillingResult billingResult = zzcm.f655j;
                I0(zzicVar, 3, billingResult);
                acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResult);
            } else if (TextUtils.isEmpty(acknowledgePurchaseParams.getPurchaseToken())) {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Please provide a valid purchase token.");
                zzic zzicVar2 = zzic.zzz;
                BillingResult billingResult2 = zzcm.f652g;
                I0(zzicVar2, 3, billingResult2);
                acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResult2);
            } else if (this.p) {
                synchronized (this.a) {
                    zzamVar = this.f635i;
                }
                if (zzamVar != null) {
                    String packageName = this.f633g.getPackageName();
                    String purchaseToken = acknowledgePurchaseParams.getPurchaseToken();
                    String str = this.c;
                    String str2 = this.d;
                    long jLongValue = this.I.longValue();
                    int i2 = com.google.android.gms.internal.play_billing.zzc.zza;
                    Bundle bundle = new Bundle();
                    com.google.android.gms.internal.play_billing.zzc.zzc(bundle, str, str2, jLongValue);
                    Bundle bundleZzd = zzamVar.zzd(9, packageName, purchaseToken, bundle);
                    acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(zzcm.a(com.google.android.gms.internal.play_billing.zzc.zzb(bundleZzd, "BillingClient"), com.google.android.gms.internal.play_billing.zzc.zzk(bundleZzd, "BillingClient")));
                    return null;
                }
                H(acknowledgePurchaseResponseListener, zzcm.f655j, zzic.zzbc, null);
            } else {
                zzic zzicVar3 = zzic.zzA;
                BillingResult billingResult3 = zzcm.a;
                I0(zzicVar3, 3, billingResult3);
                acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResult3);
            }
            return null;
        } catch (DeadObjectException e) {
            H(acknowledgePurchaseResponseListener, zzcm.f655j, zzic.zzB, e);
            return null;
        } catch (Exception e2) {
            H(acknowledgePurchaseResponseListener, zzcm.f653h, zzic.zzB, e2);
            return null;
        }
    }

    public final /* synthetic */ Object w0(BillingConfigResponseListener billingConfigResponseListener) throws Exception {
        com.google.android.gms.internal.play_billing.zzam zzamVar;
        zzbs zzbsVar = null;
        try {
            if (!a0(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS)) {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Service disconnected.");
                zzic zzicVar = zzic.zzb;
                BillingResult billingResult = zzcm.f655j;
                I0(zzicVar, 13, billingResult);
                billingConfigResponseListener.onBillingConfigResponse(billingResult, null);
            } else if (this.v) {
                synchronized (this.a) {
                    zzamVar = this.f635i;
                }
                if (zzamVar == null) {
                    O(billingConfigResponseListener, zzcm.f655j, zzic.zzbc, null);
                } else {
                    String packageName = this.f633g.getPackageName();
                    String str = this.c;
                    String str2 = this.d;
                    long jLongValue = this.I.longValue();
                    int i2 = com.google.android.gms.internal.play_billing.zzc.zza;
                    Bundle bundle = new Bundle();
                    com.google.android.gms.internal.play_billing.zzc.zzc(bundle, str, str2, jLongValue);
                    zzamVar.zzn(18, packageName, bundle, new zzbm(billingConfigResponseListener, this.f634h, this.m, zzbsVar));
                }
            } else {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support get billing config.");
                zzic zzicVar2 = zzic.zzF;
                BillingResult billingResult2 = zzcm.y;
                I0(zzicVar2, 13, billingResult2);
                billingConfigResponseListener.onBillingConfigResponse(billingResult2, null);
            }
        } catch (DeadObjectException e) {
            O(billingConfigResponseListener, zzcm.f655j, zzic.zzaj, e);
        } catch (Exception e2) {
            O(billingConfigResponseListener, zzcm.f653h, zzic.zzaj, e2);
        }
        return null;
    }

    public final /* synthetic */ Object x0(Bundle bundle, Activity activity, ResultReceiver resultReceiver) throws Exception {
        com.google.android.gms.internal.play_billing.zzam zzamVar;
        try {
            synchronized (this.a) {
                zzamVar = this.f635i;
            }
            if (zzamVar == null) {
                Q(-1, zzic.zzbc, null);
            } else {
                zzamVar.zzr(12, this.f633g.getPackageName(), bundle, new zzbq(new WeakReference(activity), resultReceiver, null));
            }
        } catch (DeadObjectException e) {
            Q(-1, zzic.zzbb, e);
        } catch (Exception e2) {
            Q(6, zzic.zzbb, e2);
        }
        return null;
    }

    public final String y0(QueryProductDetailsParams queryProductDetailsParams) {
        if (TextUtils.isEmpty(null)) {
            return this.f633g.getPackageName();
        }
        return null;
    }

    @AnyThread
    public BillingClientImpl(@Nullable String str, Context context, @Nullable zzck zzckVar, @Nullable ExecutorService executorService, BillingClient.Builder builder) {
        this.a = new Object();
        this.b = 0;
        this.e = new Handler(Looper.getMainLooper());
        this.m = 0;
        Long lValueOf = Long.valueOf(new Random().nextLong());
        this.I = lValueOf;
        this.J = com.google.android.gms.internal.play_billing.zzaz.zza();
        this.c = BuildConfig.VERSION_NAME;
        String strZ0 = z0();
        this.d = strZ0;
        this.f633g = context.getApplicationContext();
        zzio zzioVarZza = zziq.zza();
        zzioVarZza.zzx(BuildConfig.VERSION_NAME);
        if (strZ0 != null) {
            zzioVarZza.zzy(strZ0);
        }
        zzioVarZza.zzq(this.f633g.getPackageName());
        zzioVarZza.zzn(lValueOf.longValue());
        zzioVarZza.zzw(builder.f632g);
        zzioVarZza.zza(Build.VERSION.SDK_INT);
        zzioVarZza.zzp(828052417L);
        E0(zzioVarZza, context);
        try {
            zzioVarZza.zzb(this.f633g.getPackageManager().getPackageInfo(this.f633g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Error getting app version code.", th);
        }
        this.f634h = new zzco(this.f633g, zzioVarZza.zzg());
        this.f633g.getPackageName();
        this.E = builder.f632g;
    }

    @AnyThread
    public BillingClientImpl(@Nullable String str, PendingPurchasesParams pendingPurchasesParams, Context context, zzcr zzcrVar, @Nullable zzck zzckVar, @Nullable ExecutorService executorService, BillingClient.Builder builder) {
        this.a = new Object();
        this.b = 0;
        this.e = new Handler(Looper.getMainLooper());
        this.m = 0;
        Long lValueOf = Long.valueOf(new Random().nextLong());
        this.I = lValueOf;
        this.J = com.google.android.gms.internal.play_billing.zzaz.zza();
        this.c = BuildConfig.VERSION_NAME;
        String strZ0 = z0();
        this.d = strZ0;
        this.f633g = context.getApplicationContext();
        zzio zzioVarZza = zziq.zza();
        zzioVarZza.zzx(BuildConfig.VERSION_NAME);
        if (strZ0 != null) {
            zzioVarZza.zzy(strZ0);
        }
        zzioVarZza.zzq(this.f633g.getPackageName());
        zzioVarZza.zzn(lValueOf.longValue());
        zzioVarZza.zzw(builder.f632g);
        zzioVarZza.zza(Build.VERSION.SDK_INT);
        zzioVarZza.zzp(828052417L);
        E0(zzioVarZza, context);
        try {
            zzioVarZza.zzb(this.f633g.getPackageManager().getPackageInfo(this.f633g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Error getting app version code.", th);
        }
        this.f634h = new zzco(this.f633g, zzioVarZza.zzg());
        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new zzv(this.f633g, null, null, null, null, this.f634h);
        this.D = pendingPurchasesParams;
        this.f633g.getPackageName();
        this.E = builder.f632g;
    }

    @AnyThread
    public BillingClientImpl(@Nullable String str, PendingPurchasesParams pendingPurchasesParams, Context context, PurchasesUpdatedListener purchasesUpdatedListener, @Nullable zzb zzbVar, @Nullable zzck zzckVar, @Nullable ExecutorService executorService, BillingClient.Builder builder) {
        this.a = new Object();
        this.b = 0;
        this.e = new Handler(Looper.getMainLooper());
        this.m = 0;
        this.I = Long.valueOf(new Random().nextLong());
        this.J = com.google.android.gms.internal.play_billing.zzaz.zza();
        this.c = BuildConfig.VERSION_NAME;
        this.d = z0();
        b(context, purchasesUpdatedListener, pendingPurchasesParams, null, BuildConfig.VERSION_NAME, null, builder);
    }

    @AnyThread
    public BillingClientImpl(@Nullable String str, PendingPurchasesParams pendingPurchasesParams, Context context, PurchasesUpdatedListener purchasesUpdatedListener, @Nullable UserChoiceBillingListener userChoiceBillingListener, @Nullable zzck zzckVar, @Nullable ExecutorService executorService, BillingClient.Builder builder) {
        this(context, pendingPurchasesParams, purchasesUpdatedListener, BuildConfig.VERSION_NAME, null, userChoiceBillingListener, null, null, builder);
    }
}
