package com.android.billingclient.api;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.Objects;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class zzcf implements ServiceConnection {
    public final /* synthetic */ zzch a;

    public /* synthetic */ zzcf(zzch zzchVar, zzcg zzcgVar) {
        Objects.requireNonNull(zzchVar);
        this.a = zzchVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClientTesting", "Billing Override Service connected.");
        zzch zzchVar = this.a;
        zzchVar.M = com.google.android.gms.internal.play_billing.zzat.zzc(iBinder);
        zzchVar.L = 2;
        zzchVar.s1(26);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClientTesting", "Billing Override Service disconnected.");
        zzch zzchVar = this.a;
        zzchVar.M = null;
        zzchVar.L = 0;
    }
}
