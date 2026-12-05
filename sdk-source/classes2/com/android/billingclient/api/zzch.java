package com.android.billingclient.api;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import androidx.annotation.AnyThread;
import androidx.annotation.Nullable;
import androidx.core.util.Consumer;
import com.google.android.gms.internal.play_billing.zzhv;
import com.google.android.gms.internal.play_billing.zzhz;
import com.google.android.gms.internal.play_billing.zzic;
import com.google.android.gms.internal.play_billing.zzij;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class zzch extends BillingClientImpl {
    public final Context K;
    public volatile int L;

    @Nullable
    public volatile com.google.android.gms.internal.play_billing.zzau M;
    public volatile zzcf N;

    @Nullable
    public volatile ScheduledExecutorService O;

    @AnyThread
    public zzch(@Nullable String str, Context context, @Nullable zzck zzckVar, @Nullable ExecutorService executorService, BillingClient.Builder builder) {
        super(null, context, null, null, builder);
        this.L = 0;
        this.K = context;
    }

    public static /* synthetic */ Object E1(zzch zzchVar, int i2, com.google.android.gms.internal.play_billing.zzp zzpVar) {
        String str;
        try {
            if (zzchVar.M == null) {
                throw null;
            }
            com.google.android.gms.internal.play_billing.zzau zzauVar = zzchVar.M;
            String packageName = zzchVar.K.getPackageName();
            if (i2 == 2) {
                str = "LAUNCH_BILLING_FLOW";
            } else if (i2 == 3) {
                str = "ACKNOWLEDGE_PURCHASE";
            } else if (i2 == 4) {
                str = "CONSUME_ASYNC";
            } else if (i2 != 5) {
                str = i2 != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION";
            } else {
                str = "IS_FEATURE_SUPPORTED";
            }
            zzauVar.zza(packageName, str, new zzce(zzpVar));
            return "billingOverrideService.getBillingOverride";
        } catch (Exception e) {
            zzchVar.r1(zzic.zzaQ, 28, zzcm.E);
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            zzpVar.zzb(0);
            return "billingOverrideService.getBillingOverride";
        }
    }

    public static final boolean o1(int i2) {
        return i2 > 0;
    }

    public final synchronized boolean C1() {
        return (this.L != 2 || this.M == null || this.N == null) ? false : true;
    }

    public final int H1(com.google.android.gms.internal.play_billing.zzcy zzcyVar) {
        try {
            return ((Integer) zzcyVar.get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            r1(zzic.zzaX, 28, zzcm.E);
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
            return 0;
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            r1(zzic.zzaQ, 28, zzcm.E);
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
            return 0;
        }
    }

    public final synchronized ScheduledExecutorService I1() {
        try {
            if (this.O == null) {
                this.O = Executors.newSingleThreadScheduledExecutor();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.O;
    }

    @Override // com.android.billingclient.api.BillingClientImpl, com.android.billingclient.api.BillingClient
    public final void acknowledgePurchase(final AcknowledgePurchaseParams acknowledgePurchaseParams, final AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener) {
        Objects.requireNonNull(acknowledgePurchaseResponseListener);
        t1(3, new Consumer() { // from class: com.android.billingclient.api.zzbz
            public final void accept(Object obj) {
                acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse((BillingResult) obj);
            }
        }, new Runnable() { // from class: com.android.billingclient.api.zzca
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.BillingClientImpl*/.acknowledgePurchase(acknowledgePurchaseParams, acknowledgePurchaseResponseListener);
            }
        });
    }

    @Override // com.android.billingclient.api.BillingClientImpl, com.android.billingclient.api.BillingClient
    public final void consumeAsync(final ConsumeParams consumeParams, final ConsumeResponseListener consumeResponseListener) {
        t1(4, new Consumer() { // from class: com.android.billingclient.api.zzbw
            public final void accept(Object obj) {
                consumeResponseListener.onConsumeResponse((BillingResult) obj, consumeParams.getPurchaseToken());
            }
        }, new Runnable() { // from class: com.android.billingclient.api.zzbx
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.BillingClientImpl*/.consumeAsync(consumeParams, consumeResponseListener);
            }
        });
    }

    @Override // com.android.billingclient.api.BillingClientImpl, com.android.billingclient.api.BillingClient
    public final void endConnection() {
        m1();
        super.endConnection();
    }

    @Override // com.android.billingclient.api.BillingClientImpl, com.android.billingclient.api.BillingClient
    public final BillingResult launchBillingFlow(final Activity activity, final BillingFlowParams billingFlowParams) {
        Consumer consumer = new Consumer() { // from class: com.android.billingclient.api.zzcb
            public final void accept(Object obj) {
                super/*com.android.billingclient.api.BillingClientImpl*/.Y0((BillingResult) obj);
            }
        };
        Callable callable = new Callable() { // from class: com.android.billingclient.api.zzcc
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return super/*com.android.billingclient.api.BillingClientImpl*/.launchBillingFlow(activity, billingFlowParams);
            }
        };
        int iH1 = H1(q1(2));
        if (o1(iH1)) {
            BillingResult billingResultP1 = p1(2, iH1);
            consumer.accept(billingResultP1);
            return billingResultP1;
        }
        try {
            return (BillingResult) callable.call();
        } catch (Exception e) {
            zzic zzicVar = zzic.zzaY;
            BillingResult billingResult = zzcm.f653h;
            r1(zzicVar, 2, billingResult);
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClientTesting", "An internal error occurred.", e);
            return billingResult;
        }
    }

    public final synchronized void m1() {
        s1(27);
        try {
            try {
                zzcg zzcgVar = null;
                if (this.N != null && this.M != null) {
                    com.google.android.gms.internal.play_billing.zzc.zzn("BillingClientTesting", "Unbinding from Billing Override Service.");
                    this.K.unbindService(this.N);
                    this.N = new zzcf(this, zzcgVar);
                }
                this.M = null;
                if (this.O != null) {
                    this.O.shutdownNow();
                    this.O = null;
                }
            } catch (RuntimeException e) {
                com.google.android.gms.internal.play_billing.zzc.zzp("BillingClientTesting", "There was an exception while ending Billing Override Service connection!", e);
            }
            this.L = 3;
        } catch (Throwable th) {
            this.L = 3;
            throw th;
        }
    }

    public final synchronized void n1() {
        if (C1()) {
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
            s1(26);
            return;
        }
        if (this.L == 1) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
            return;
        }
        if (this.L == 3) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
            r1(zzic.zzL, 26, zzcm.a(-1, "Billing Override Service connection is disconnected."));
            return;
        }
        this.L = 1;
        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClientTesting", "Starting Billing Override Service setup.");
        this.N = new zzcf(this, null);
        Intent intent = new Intent("com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND");
        intent.setPackage("com.google.android.apps.play.billingtestcompanion");
        Context context = this.K;
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        zzic zzicVar = zzic.zza;
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            zzicVar = zzic.zzO;
        } else {
            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
            if (serviceInfo != null) {
                String str = serviceInfo.packageName;
                String str2 = serviceInfo.name;
                if (!Objects.equals(str, "com.google.android.apps.play.billingtestcompanion") || str2 == null) {
                    zzicVar = zzic.zzM;
                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                } else {
                    ComponentName componentName = new ComponentName(str, str2);
                    Intent intent2 = new Intent(intent);
                    intent2.setComponent(componentName);
                    if (context.bindService(intent2, this.N, 1)) {
                        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClientTesting", "Billing Override Service was bonded successfully.");
                        return;
                    } else {
                        zzicVar = zzic.zzM;
                        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                    }
                }
            }
        }
        this.L = 0;
        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClientTesting", "Billing Override Service unavailable on device.");
        r1(zzicVar, 26, zzcm.a(2, "Billing Override Service unavailable on device."));
    }

    public final BillingResult p1(int i2, int i3) {
        BillingResult billingResultA = zzcm.a(i3, "Billing override value was set by a license tester.");
        r1(zzic.zzaO, i2, billingResultA);
        return billingResultA;
    }

    public final com.google.android.gms.internal.play_billing.zzcy q1(final int i2) {
        if (C1()) {
            return com.google.android.gms.internal.play_billing.zzu.zza(new com.google.android.gms.internal.play_billing.zzr() { // from class: com.android.billingclient.api.zzby
                public final Object zza(com.google.android.gms.internal.play_billing.zzp zzpVar) {
                    return zzch.E1(this.zza, i2, zzpVar);
                }
            });
        }
        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClientTesting", "Billing Override Service is not ready.");
        r1(zzic.zzaP, 28, zzcm.a(-1, "Billing Override Service connection is disconnected."));
        return com.google.android.gms.internal.play_billing.zzct.zza(0);
    }

    @Override // com.android.billingclient.api.BillingClientImpl, com.android.billingclient.api.BillingClient
    public final void queryProductDetailsAsync(final QueryProductDetailsParams queryProductDetailsParams, final ProductDetailsResponseListener productDetailsResponseListener) {
        t1(7, new Consumer() { // from class: com.android.billingclient.api.zzbu
            public final void accept(Object obj) {
                QueryProductDetailsResult queryProductDetailsResult = new QueryProductDetailsResult(new ArrayList(), new ArrayList());
                productDetailsResponseListener.onProductDetailsResponse((BillingResult) obj, queryProductDetailsResult);
            }
        }, new Runnable() { // from class: com.android.billingclient.api.zzbv
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.BillingClientImpl*/.queryProductDetailsAsync(queryProductDetailsParams, productDetailsResponseListener);
            }
        });
    }

    public final void r1(zzic zzicVar, int i2, BillingResult billingResult) {
        int i3 = zzcj.zza;
        zzhv zzhvVarZzb = zzcj.zzb(zzicVar, i2, billingResult, null, zzij.zza);
        Objects.requireNonNull(zzhvVarZzb, "ApiFailure should not be null");
        V0().d(zzhvVarZzb);
    }

    public final void s1(int i2) {
        int i3 = zzcj.zza;
        zzhz zzhzVarZzc = zzcj.zzc(i2, zzij.zza);
        Objects.requireNonNull(zzhzVarZzc, "ApiSuccess should not be null");
        V0().g(zzhzVarZzc);
    }

    @Override // com.android.billingclient.api.BillingClientImpl, com.android.billingclient.api.BillingClient
    public final void startConnection(BillingClientStateListener billingClientStateListener) {
        n1();
        super.startConnection(billingClientStateListener);
    }

    public final void t1(int i2, Consumer consumer, Runnable runnable) {
        com.google.android.gms.internal.play_billing.zzct.zzc(com.google.android.gms.internal.play_billing.zzct.zzb(q1(i2), 28500L, TimeUnit.MILLISECONDS, I1()), new zzcd(this, i2, consumer, runnable), h());
    }

    @AnyThread
    public zzch(@Nullable String str, PendingPurchasesParams pendingPurchasesParams, Context context, zzcr zzcrVar, @Nullable zzck zzckVar, @Nullable ExecutorService executorService, BillingClient.Builder builder) {
        super(null, pendingPurchasesParams, context, null, null, null, builder);
        this.L = 0;
        this.K = context;
    }

    @AnyThread
    public zzch(@Nullable String str, PendingPurchasesParams pendingPurchasesParams, Context context, PurchasesUpdatedListener purchasesUpdatedListener, @Nullable zzb zzbVar, @Nullable zzck zzckVar, @Nullable ExecutorService executorService, BillingClient.Builder builder) {
        super((String) null, pendingPurchasesParams, context, purchasesUpdatedListener, (zzb) null, (zzck) null, (ExecutorService) null, builder);
        this.L = 0;
        this.K = context;
    }

    @AnyThread
    public zzch(@Nullable String str, PendingPurchasesParams pendingPurchasesParams, Context context, PurchasesUpdatedListener purchasesUpdatedListener, @Nullable UserChoiceBillingListener userChoiceBillingListener, @Nullable zzck zzckVar, @Nullable ExecutorService executorService, BillingClient.Builder builder) {
        super((String) null, pendingPurchasesParams, context, purchasesUpdatedListener, userChoiceBillingListener, (zzck) null, (ExecutorService) null, builder);
        this.L = 0;
        this.K = context;
    }
}
