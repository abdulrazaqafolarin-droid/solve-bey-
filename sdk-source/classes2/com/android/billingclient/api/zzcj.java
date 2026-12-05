package com.android.billingclient.api;

import androidx.annotation.Nullable;
import com.google.android.gms.internal.play_billing.zzht;
import com.google.android.gms.internal.play_billing.zzhv;
import com.google.android.gms.internal.play_billing.zzhx;
import com.google.android.gms.internal.play_billing.zzhz;
import com.google.android.gms.internal.play_billing.zzia;
import com.google.android.gms.internal.play_billing.zzic;
import com.google.android.gms.internal.play_billing.zzie;
import com.google.android.gms.internal.play_billing.zzij;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final /* synthetic */ class zzcj {
    public static final /* synthetic */ int zza = 0;

    static {
        int i2 = zzck.a;
    }

    @Nullable
    public static String zza(Exception exc) {
        if (exc == null) {
            return null;
        }
        try {
            String str = exc.getClass().getSimpleName() + ":" + com.google.android.gms.internal.play_billing.zzbi.zzc(exc.getMessage());
            int i2 = com.google.android.gms.internal.play_billing.zzc.zza;
            return str.length() > 40 ? str.substring(0, 40) : str;
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    @Nullable
    public static zzhv zzb(@Nullable zzic zzicVar, int i2, BillingResult billingResult, @Nullable String str, zzij zzijVar) {
        try {
            zzia zziaVarZza = zzie.zza();
            zziaVarZza.zzo(billingResult.getResponseCode());
            zziaVarZza.zzb(billingResult.getDebugMessage());
            if (billingResult.getOnPurchasesUpdatedSubResponseCode() != 0) {
                zziaVarZza.zzc(billingResult.getOnPurchasesUpdatedSubResponseCode());
            }
            if (zzicVar != null) {
                zziaVarZza.zzn(zzicVar);
            }
            if (str != null) {
                zziaVarZza.zza(str);
            }
            zzht zzhtVarZza = zzhv.zza();
            zzhtVarZza.zzb(zziaVarZza);
            zzhtVarZza.zzp(i2);
            if (!zzijVar.equals(zzij.zza)) {
                zzhtVarZza.zza(zzijVar);
            }
            return zzhtVarZza.zzg();
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    @Nullable
    public static zzhz zzc(int i2, zzij zzijVar) {
        try {
            zzhx zzhxVarZza = zzhz.zza();
            zzhxVarZza.zzo(i2);
            if (!zzijVar.equals(zzij.zza)) {
                zzhxVarZza.zza(zzijVar);
            }
            return zzhxVarZza.zzg();
        } catch (Exception e) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
