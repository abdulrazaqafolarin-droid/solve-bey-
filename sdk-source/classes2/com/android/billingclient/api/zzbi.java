package com.android.billingclient.api;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import com.google.android.gms.internal.play_billing.zzht;
import com.google.android.gms.internal.play_billing.zzhv;
import com.google.android.gms.internal.play_billing.zzhx;
import com.google.android.gms.internal.play_billing.zzhz;
import com.google.android.gms.internal.play_billing.zzia;
import com.google.android.gms.internal.play_billing.zzic;
import com.google.android.gms.internal.play_billing.zzie;
import com.google.android.gms.internal.play_billing.zzih;
import com.google.android.gms.internal.play_billing.zzjk;
import com.google.android.gms.internal.play_billing.zzjm;
import com.google.android.gms.internal.play_billing.zzjq;
import com.google.android.gms.internal.play_billing.zzjr;
import com.google.android.gms.internal.play_billing.zzjt;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class zzbi implements ServiceConnection {
    public final BillingClientStateListener a;
    public final com.google.android.gms.internal.play_billing.zzbh b;
    public final com.google.android.gms.internal.play_billing.zzbh c;
    public final int d;
    public final /* synthetic */ BillingClientImpl e;

    public /* synthetic */ zzbi(BillingClientImpl billingClientImpl, BillingClientStateListener billingClientStateListener, int i2, zzbs zzbsVar) {
        Objects.requireNonNull(billingClientImpl);
        this.e = billingClientImpl;
        this.b = com.google.android.gms.internal.play_billing.zzbh.zzc(billingClientImpl.J);
        this.c = com.google.android.gms.internal.play_billing.zzbh.zzc(billingClientImpl.J);
        this.a = billingClientStateListener;
        this.d = i2;
    }

    public static /* synthetic */ Object a(zzbi zzbiVar) {
        Bundle bundle;
        com.google.android.gms.internal.play_billing.zzam zzamVar;
        zzic zzicVar;
        BillingClientImpl billingClientImpl = zzbiVar.e;
        synchronized (billingClientImpl.a) {
            try {
                if (billingClientImpl.b != 3) {
                    boolean z = billingClientImpl.b == 1;
                    if (TextUtils.isEmpty(null)) {
                        bundle = null;
                    } else {
                        bundle = new Bundle();
                        bundle.putString("accountName", null);
                        com.google.android.gms.internal.play_billing.zzc.zzc(bundle, billingClientImpl.c, billingClientImpl.d, billingClientImpl.I.longValue());
                    }
                    zzic zzicVar2 = zzic.zza;
                    synchronized (billingClientImpl.a) {
                        zzamVar = billingClientImpl.f635i;
                    }
                    if (zzamVar == null) {
                        BillingClientImpl billingClientImpl2 = zzbiVar.e;
                        billingClientImpl2.V(0);
                        int i2 = zzbiVar.d;
                        zzic zzicVar3 = zzic.zzbc;
                        BillingResult billingResult = zzcm.f655j;
                        billingClientImpl2.U(zzicVar3, billingResult, i2);
                        zzbiVar.g(billingResult);
                    } else {
                        BillingClientImpl billingClientImpl3 = zzbiVar.e;
                        String packageName = billingClientImpl3.f633g.getPackageName();
                        int iZzw = 3;
                        int i3 = 27;
                        while (true) {
                            if (i3 < 3) {
                                i3 = 0;
                                break;
                            }
                            try {
                                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "trying subs apiVersion: " + i3);
                                iZzw = bundle == null ? zzamVar.zzw(i3, packageName, "subs") : zzamVar.zzc(i3, packageName, "subs", bundle);
                                if (iZzw == 0) {
                                    com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "highestLevelSupportedForSubs: " + i3);
                                    break;
                                }
                                i3--;
                            } catch (Exception e) {
                                com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                if (e instanceof DeadObjectException) {
                                    zzicVar = zzic.zzaM;
                                } else if (e instanceof RemoteException) {
                                    zzicVar = zzic.zzaL;
                                } else {
                                    zzicVar = e instanceof SecurityException ? zzic.zzaN : zzic.zzP;
                                }
                                String strZza = zzicVar.equals(zzic.zzP) ? zzcj.zza(e) : null;
                                zzbiVar.e.V(0);
                                zzbiVar.f(BillingClientImpl.X0(e), zzicVar, strZza, z);
                                zzbiVar.g(BillingClientImpl.X0(e));
                            }
                        }
                        billingClientImpl3.l = i3 >= 5;
                        billingClientImpl3.f637k = i3 >= 3;
                        if (i3 < 3) {
                            zzicVar2 = zzic.zzi;
                            com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "In-app billing API does not support subscription on this device.");
                        }
                        for (int i4 = 27; i4 >= 3; i4--) {
                            com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "trying inapp apiVersion: " + i4);
                            iZzw = bundle == null ? zzamVar.zzw(i4, packageName, "inapp") : zzamVar.zzc(i4, packageName, "inapp", bundle);
                            if (iZzw == 0) {
                                billingClientImpl3.m = i4;
                                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "mHighestLevelSupportedForInApp: " + billingClientImpl3.m);
                                break;
                            }
                        }
                        BillingClientImpl.f0(billingClientImpl3, billingClientImpl3.m);
                        if (billingClientImpl3.m < 3) {
                            zzicVar2 = zzic.zzJ;
                            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "In-app billing API version 3 is not supported on this device.");
                        }
                        BillingClientImpl.h0(billingClientImpl3, iZzw);
                        if (iZzw != 0) {
                            BillingResult billingResult2 = zzcm.b;
                            zzbiVar.f(billingResult2, zzicVar2, null, z);
                            zzbiVar.g(billingResult2);
                        } else {
                            try {
                                Long lE = zzbiVar.e(z);
                                if (z) {
                                    zzhx zzhxVarZza = zzhz.zza();
                                    zzhxVarZza.zzo(6);
                                    zzjr zzjrVarZza = zzjt.zza();
                                    int i5 = zzbiVar.d;
                                    zzjrVarZza.zza(i5 > 0);
                                    zzjrVarZza.zzb(i5);
                                    if (lE != null) {
                                        zzjrVarZza.zzc(lE.longValue());
                                    }
                                    BillingClientImpl billingClientImpl4 = zzbiVar.e;
                                    zzhxVarZza.zzn(zzjrVarZza);
                                    billingClientImpl4.T(zzhxVarZza.zzg());
                                } else {
                                    zzjk zzjkVarZza = zzjm.zza();
                                    zzia zziaVarZza = zzie.zza();
                                    zziaVarZza.zzo(0);
                                    zzjkVarZza.zza(zziaVarZza);
                                    if (lE != null) {
                                        zzjkVarZza.zzb(lE.longValue());
                                    }
                                    zzbiVar.e.f634h.b((zzjm) zzjkVarZza.zzg());
                                }
                            } catch (Throwable th) {
                                com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
                            }
                            zzbiVar.g(zzcm.f654i);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return null;
    }

    public static /* synthetic */ void b(zzbi zzbiVar) {
        BillingClientImpl billingClientImpl = zzbiVar.e;
        billingClientImpl.V(0);
        zzic zzicVar = zzic.zzx;
        BillingResult billingResult = zzcm.f656k;
        billingClientImpl.U(zzicVar, billingResult, zzbiVar.d);
        zzbiVar.g(billingResult);
    }

    public final void c() {
        synchronized (this.e.a) {
            com.google.android.gms.internal.play_billing.zzbh zzbhVar = this.b;
            zzbhVar.zzd();
            zzbhVar.zze();
        }
    }

    public final boolean d() {
        return this.d > 0;
    }

    @Nullable
    public final Long e(boolean z) {
        try {
            if (z) {
                synchronized (this.e.a) {
                    try {
                        com.google.android.gms.internal.play_billing.zzbh zzbhVar = this.b;
                        if (!zzbhVar.zzg()) {
                            return null;
                        }
                        zzbhVar.zzf();
                        return Long.valueOf(zzbhVar.zza(TimeUnit.MILLISECONDS));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            synchronized (this.e.a) {
                try {
                    com.google.android.gms.internal.play_billing.zzbh zzbhVar2 = this.c;
                    if (!zzbhVar2.zzg()) {
                        return null;
                    }
                    zzbhVar2.zzf();
                    return Long.valueOf(zzbhVar2.zza(TimeUnit.MILLISECONDS));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Exception getting connection establishment duration.", th3);
        }
        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Exception getting connection establishment duration.", th3);
        return null;
    }

    public final void f(BillingResult billingResult, zzic zzicVar, @Nullable String str, boolean z) {
        try {
            zzia zziaVarZza = zzie.zza();
            zziaVarZza.zzo(billingResult.getResponseCode());
            zziaVarZza.zzb(billingResult.getDebugMessage());
            zziaVarZza.zzn(zzicVar);
            if (str != null) {
                zziaVarZza.zza(str);
            }
            Long lE = e(z);
            if (!z) {
                zzjk zzjkVarZza = zzjm.zza();
                zzjkVarZza.zza(zziaVarZza);
                if (lE != null) {
                    zzjkVarZza.zzb(lE.longValue());
                }
                this.e.f634h.b((zzjm) zzjkVarZza.zzg());
                return;
            }
            zzjr zzjrVarZza = zzjt.zza();
            int i2 = this.d;
            zzjrVarZza.zza(i2 > 0);
            zzjrVarZza.zzb(i2);
            if (lE != null) {
                zzjrVarZza.zzc(lE.longValue());
            }
            BillingClientImpl billingClientImpl = this.e;
            zzht zzhtVarZza = zzhv.zza();
            zzhtVarZza.zzb(zziaVarZza);
            zzhtVarZza.zzp(6);
            zzhtVarZza.zzo(zzjrVarZza);
            billingClientImpl.R(zzhtVarZza.zzg());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
        }
    }

    public final void g(BillingResult billingResult) {
        BillingClientImpl billingClientImpl = this.e;
        synchronized (billingClientImpl.a) {
            try {
                if (billingClientImpl.b == 3) {
                    return;
                }
                try {
                    this.a.onBillingSetupFinished(billingResult);
                } catch (Throwable th) {
                    com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Exception while calling onBillingSetupFinished.", th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Billing service died.");
        try {
            BillingClientImpl billingClientImpl = this.e;
            if (BillingClientImpl.l0(billingClientImpl)) {
                zzck zzckVar = billingClientImpl.f634h;
                zzht zzhtVarZza = zzhv.zza();
                zzhtVarZza.zzp(6);
                zzia zziaVarZza = zzie.zza();
                zziaVarZza.zzn(zzic.zzbf);
                zzhtVarZza.zzb(zziaVarZza);
                zzjr zzjrVarZza = zzjt.zza();
                int i2 = this.d;
                zzjrVarZza.zza(i2 > 0);
                zzjrVarZza.zzb(i2);
                zzhtVarZza.zzo(zzjrVarZza);
                zzckVar.d((zzhv) zzhtVarZza.zzg());
            } else {
                billingClientImpl.f634h.a(zzih.zzb());
            }
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
        }
        BillingClientImpl billingClientImpl2 = this.e;
        synchronized (billingClientImpl2.a) {
            if (billingClientImpl2.b != 3 && billingClientImpl2.b != 0) {
                billingClientImpl2.V(0);
                billingClientImpl2.Y();
                try {
                    this.a.onBillingServiceDisconnected();
                } catch (Throwable th2) {
                    com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Billing service connected.");
        BillingClientImpl billingClientImpl = this.e;
        synchronized (billingClientImpl.a) {
            try {
                if (billingClientImpl.b == 3) {
                    return;
                }
                billingClientImpl.f635i = com.google.android.gms.internal.play_billing.zzal.zzs(iBinder);
                if (BillingClientImpl.i(new Callable() { // from class: com.android.billingclient.api.zzbg
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        zzbi.a(this.zza);
                        return null;
                    }
                }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, new Runnable() { // from class: com.android.billingclient.api.zzbh
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzbi.b(this.zza);
                    }
                }, billingClientImpl.q0(), billingClientImpl.h()) == null) {
                    int i2 = this.d;
                    BillingResult billingResultT0 = billingClientImpl.t0();
                    billingClientImpl.U(zzic.zzy, billingResultT0, i2);
                    g(billingResultT0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Billing service disconnected.");
        try {
            BillingClientImpl billingClientImpl = this.e;
            if (BillingClientImpl.l0(billingClientImpl)) {
                zzck zzckVar = billingClientImpl.f634h;
                zzht zzhtVarZza = zzhv.zza();
                zzhtVarZza.zzp(6);
                zzia zziaVarZza = zzie.zza();
                zziaVarZza.zzn(zzic.zzbe);
                zzhtVarZza.zzb(zziaVarZza);
                zzjr zzjrVarZza = zzjt.zza();
                int i2 = this.d;
                zzjrVarZza.zza(i2 > 0);
                zzjrVarZza.zzb(i2);
                zzhtVarZza.zzo(zzjrVarZza);
                zzckVar.d((zzhv) zzhtVarZza.zzg());
            } else {
                billingClientImpl.f634h.c(zzjq.zzb());
            }
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
        }
        BillingClientImpl billingClientImpl2 = this.e;
        synchronized (billingClientImpl2.a) {
            try {
                com.google.android.gms.internal.play_billing.zzbh zzbhVar = this.c;
                zzbhVar.zzd();
                zzbhVar.zze();
                if (billingClientImpl2.b == 3) {
                    return;
                }
                billingClientImpl2.V(0);
                try {
                    this.a.onBillingServiceDisconnected();
                } catch (Throwable th2) {
                    com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
