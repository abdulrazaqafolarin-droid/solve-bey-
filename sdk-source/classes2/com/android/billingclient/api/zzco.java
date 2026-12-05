package com.android.billingclient.api;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.play_billing.zzht;
import com.google.android.gms.internal.play_billing.zzhv;
import com.google.android.gms.internal.play_billing.zzhx;
import com.google.android.gms.internal.play_billing.zzhz;
import com.google.android.gms.internal.play_billing.zzih;
import com.google.android.gms.internal.play_billing.zzio;
import com.google.android.gms.internal.play_billing.zziq;
import com.google.android.gms.internal.play_billing.zziy;
import com.google.android.gms.internal.play_billing.zzje;
import com.google.android.gms.internal.play_billing.zzjg;
import com.google.android.gms.internal.play_billing.zzjm;
import com.google.android.gms.internal.play_billing.zzjq;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class zzco implements zzck {
    public zziq b;
    public final zzcq c;

    public zzco(Context context, zziq zziqVar) {
        this.c = new zzcq(context);
        this.b = zziqVar;
    }

    @Override // com.android.billingclient.api.zzck
    public final void a(zzih zzihVar) {
        try {
            zzje zzjeVarZza = zzjg.zza();
            zzjeVarZza.zzn(this.b);
            zzjeVarZza.zzc(zzihVar);
            this.c.a(zzjeVarZza.zzg());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.zzck
    public final void b(zzjm zzjmVar) {
        try {
            zzcq zzcqVar = this.c;
            zzje zzjeVarZza = zzjg.zza();
            zzjeVarZza.zzn(this.b);
            zzjeVarZza.zzo(zzjmVar);
            zzcqVar.a((zzjg) zzjeVarZza.zzg());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.zzck
    public final void c(@Nullable zzjq zzjqVar) {
        if (zzjqVar == null) {
            return;
        }
        try {
            zzje zzjeVarZza = zzjg.zza();
            zzjeVarZza.zzn(this.b);
            zzjeVarZza.zzp(zzjqVar);
            this.c.a((zzjg) zzjeVarZza.zzg());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.zzck
    public final void d(@Nullable zzhv zzhvVar) {
        try {
            l(zzhvVar, this.b);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.zzck
    public final void e(zzhz zzhzVar, long j2, boolean z) {
        zziq zziqVar;
        try {
            zzhx zzhxVarZzo = zzhzVar.zzo();
            zziy zziyVarZzo = zzhzVar.zzc().zzo();
            zziyVarZzo.zza(z);
            zzhxVarZzo.zzc(zziyVarZzo);
            zzhz zzhzVar2 = (zzhz) zzhxVarZzo.zzg();
            if (j2 == 0) {
                zziqVar = this.b;
            } else {
                zzio zzioVarZzo = this.b.zzo();
                zzioVarZzo.zzo(j2);
                zziqVar = (zziq) zzioVarZzo.zzg();
            }
            m(zzhzVar2, zziqVar);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.zzck
    public final void f(@Nullable zzhv zzhvVar, int i2) {
        try {
            zzio zzioVarZzo = this.b.zzo();
            zzioVarZzo.zzc(i2);
            this.b = zzioVarZzo.zzg();
            d(zzhvVar);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.zzck
    public final void g(@Nullable zzhz zzhzVar) {
        try {
            m(zzhzVar, this.b);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.zzck
    public final void h(zzhv zzhvVar, long j2, boolean z) {
        zziq zziqVar;
        try {
            zzht zzhtVarZzo = zzhvVar.zzo();
            zziy zziyVarZzo = zzhvVar.zzd().zzo();
            zziyVarZzo.zza(z);
            zzhtVarZzo.zzn(zziyVarZzo);
            zzhv zzhvVar2 = (zzhv) zzhtVarZzo.zzg();
            if (j2 == 0) {
                zziqVar = this.b;
            } else {
                zzio zzioVarZzo = this.b.zzo();
                zzioVarZzo.zzo(j2);
                zziqVar = (zziq) zzioVarZzo.zzg();
            }
            l(zzhvVar2, zziqVar);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.zzck
    public final void i(zzhv zzhvVar, int i2, long j2) {
        try {
            zzio zzioVarZzo = this.b.zzo();
            zzioVarZzo.zzc(i2);
            zziq zziqVar = (zziq) zzioVarZzo.zzg();
            this.b = zziqVar;
            if (j2 != 0) {
                zzio zzioVarZzo2 = zziqVar.zzo();
                zzioVarZzo2.zzo(j2);
                zziqVar = (zziq) zzioVarZzo2.zzg();
            }
            l(zzhvVar, zziqVar);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.zzck
    public final void j(zzhv zzhvVar, int i2, long j2, boolean z) {
        zziq zziqVar;
        try {
            zzio zzioVarZzo = this.b.zzo();
            zzioVarZzo.zzc(i2);
            this.b = zzioVarZzo.zzg();
            zzht zzhtVarZzo = zzhvVar.zzo();
            zziy zziyVarZzo = zzhvVar.zzd().zzo();
            zziyVarZzo.zza(z);
            zzhtVarZzo.zzn(zziyVarZzo);
            zzhv zzhvVar2 = (zzhv) zzhtVarZzo.zzg();
            if (j2 == 0) {
                zziqVar = this.b;
            } else {
                zzio zzioVarZzo2 = this.b.zzo();
                zzioVarZzo2.zzo(j2);
                zziqVar = (zziq) zzioVarZzo2.zzg();
            }
            l(zzhvVar2, zziqVar);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.zzck
    public final void k(@Nullable zzhz zzhzVar, int i2) {
        try {
            zzio zzioVarZzo = this.b.zzo();
            zzioVarZzo.zzc(i2);
            this.b = zzioVarZzo.zzg();
            g(zzhzVar);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    public final void l(@Nullable zzhv zzhvVar, zziq zziqVar) {
        if (zzhvVar == null) {
            return;
        }
        try {
            zzje zzjeVarZza = zzjg.zza();
            zzjeVarZza.zzn(zziqVar);
            zzjeVarZza.zza(zzhvVar);
            this.c.a(zzjeVarZza.zzg());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    public final void m(@Nullable zzhz zzhzVar, zziq zziqVar) {
        if (zzhzVar == null) {
            return;
        }
        try {
            zzje zzjeVarZza = zzjg.zza();
            zzjeVarZza.zzn(zziqVar);
            zzjeVarZza.zzb(zzhzVar);
            this.c.a((zzjg) zzjeVarZza.zzg());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }
}
