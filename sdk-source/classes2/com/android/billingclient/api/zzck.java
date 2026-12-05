package com.android.billingclient.api;

import androidx.annotation.Nullable;
import com.google.android.gms.internal.play_billing.zzhv;
import com.google.android.gms.internal.play_billing.zzhz;
import com.google.android.gms.internal.play_billing.zzih;
import com.google.android.gms.internal.play_billing.zzij;
import com.google.android.gms.internal.play_billing.zzjm;
import com.google.android.gms.internal.play_billing.zzjq;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
interface zzck {
    public static final /* synthetic */ int a = 0;

    static {
        com.google.android.gms.internal.play_billing.zzbv.zzc("com.android.vending.billing.PURCHASES_UPDATED", zzij.zzb, "com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED", zzij.zzc, "com.android.vending.billing.ALTERNATIVE_BILLING", zzij.zzd);
    }

    void a(zzih zzihVar);

    void b(zzjm zzjmVar);

    void c(@Nullable zzjq zzjqVar);

    void d(zzhv zzhvVar);

    void e(zzhz zzhzVar, long j2, boolean z);

    void f(@Nullable zzhv zzhvVar, int i2);

    void g(@Nullable zzhz zzhzVar);

    void h(zzhv zzhvVar, long j2, boolean z);

    void i(zzhv zzhvVar, int i2, long j2);

    void j(zzhv zzhvVar, int i2, long j2, boolean z);

    void k(@Nullable zzhz zzhzVar, int i2);
}
