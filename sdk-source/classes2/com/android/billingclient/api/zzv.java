package com.android.billingclient.api;

import android.content.Context;
import android.content.IntentFilter;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class zzv {
    public final Context a;
    public final PurchasesUpdatedListener b;
    public final zzb c;
    public final UserChoiceBillingListener d;
    public final zzck e;
    public final zzu f = new zzu(this, true);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final zzu f657g = new zzu(this, false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f658h;

    public zzv(Context context, PurchasesUpdatedListener purchasesUpdatedListener, zzcr zzcrVar, zzb zzbVar, UserChoiceBillingListener userChoiceBillingListener, zzck zzckVar) {
        this.a = context;
        this.b = purchasesUpdatedListener;
        this.c = zzbVar;
        this.d = userChoiceBillingListener;
        this.e = zzckVar;
    }

    @Nullable
    public final PurchasesUpdatedListener d() {
        return this.b;
    }

    public final void f() {
        zzu zzuVar = this.f;
        Context context = this.a;
        zzuVar.c(context);
        this.f657g.c(context);
    }

    public final void g(boolean z) {
        IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
        IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
        this.f658h = z;
        zzu zzuVar = this.f657g;
        Context context = this.a;
        zzuVar.a(context, intentFilter2);
        if (this.f658h) {
            this.f.b(context, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST");
        } else {
            this.f.a(context, intentFilter);
        }
    }
}
