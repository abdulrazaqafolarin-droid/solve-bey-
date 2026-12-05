package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.View;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzgkc implements zzgjf {
    private final zzgmu zza;
    private final zzgmg zzb;
    private final ExecutorService zzc;
    private final zzgmz zzd;
    private final zzgoe zze;
    private final Object zzf = new Object();
    private final String zzg;
    private final long zzh;
    private final long zzi;
    private zzgkb zzj;

    public zzgkc(zzikv zzikvVar, zzgmu zzgmuVar, zzgmg zzgmgVar, zzgmz zzgmzVar, zzgoe zzgoeVar, zzgbf zzgbfVar, ExecutorService executorService) {
        this.zza = zzgmuVar;
        this.zzb = zzgmgVar;
        this.zzc = executorService;
        this.zzd = zzgmzVar;
        this.zze = zzgoeVar;
        this.zzg = zzgbfVar.zzb();
        this.zzh = zzgbfVar.zzk();
        this.zzi = zzgbfVar.zzj();
    }

    private final String zzq(Map map) throws zzatt, zzatp {
        String strZzb;
        zzgoe zzgoeVar = this.zze;
        zzgoc zzgocVarZza = zzgoeVar.zza(20110);
        try {
            zzgocVarZza.zza();
            synchronized (this.zzf) {
                try {
                    zzgkb zzgkbVar = this.zzj;
                    if (zzgkbVar == null) {
                        zzgoeVar.zzb(20109);
                        strZzb = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                    } else {
                        strZzb = zzgkbVar.zzb(map);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            zzgocVarZza.zzc();
            return strZzb;
        } catch (Throwable th2) {
            try {
                zzgocVarZza.zzb(th2);
                throw th2;
            } catch (Throwable th3) {
                zzgocVarZza.zzc();
                throw th3;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgjf
    public final String zza() {
        synchronized (this.zzf) {
            try {
                zzgkb zzgkbVar = this.zzj;
                if (zzgkbVar == null) {
                    return "3.825731049.-1";
                }
                return zzgkbVar.zzd();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgjf
    public final ListenableFuture zzb() {
        zzgzg zzgzgVarZzw = zzgzg.zzw(this.zzb.zzb());
        zzgka zzgkaVar = zzgka.zza;
        ExecutorService executorService = this.zzc;
        return (zzgzg) zzgzo.zzj((zzgzg) zzgzo.zzg(zzgzgVarZzw, Throwable.class, zzgkaVar, executorService), new zzgyw() { // from class: com.google.android.gms.internal.ads.zzgjs
            @Override // com.google.android.gms.internal.ads.zzgyw
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return this.zza.zzi((zzgdu) obj);
            }
        }, executorService);
    }

    @Override // com.google.android.gms.internal.ads.zzgjf
    public final ListenableFuture zzc(final Context context) {
        return zzgzo.zzd(new Callable() { // from class: com.google.android.gms.internal.ads.zzgjt
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzj(context);
            }
        }, this.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzgjf
    public final ListenableFuture zzd(final Context context, String str, final View view, final Activity activity) {
        final String str2 = null;
        return zzgzo.zzd(new Callable(context, str2, view, activity) { // from class: com.google.android.gms.internal.ads.zzgju
            private final /* synthetic */ Context zzb;
            private final /* synthetic */ View zzc;
            private final /* synthetic */ Activity zzd;

            {
                this.zzc = view;
                this.zzd = activity;
            }

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzk(this.zzb, null, this.zzc, this.zzd);
            }
        }, this.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzgjf
    public final ListenableFuture zze(final Context context, final String str, final View view, Activity activity) {
        final Activity activity2 = null;
        return zzgzo.zzd(new Callable(context, str, view, activity2) { // from class: com.google.android.gms.internal.ads.zzgjv
            private final /* synthetic */ Context zzb;
            private final /* synthetic */ String zzc;
            private final /* synthetic */ View zzd;

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzl(this.zzb, this.zzc, this.zzd, null);
            }
        }, this.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzgjf
    public final void zzf(InputEvent inputEvent) {
        try {
            synchronized (this.zzf) {
                try {
                    zzgkb zzgkbVar = this.zzj;
                    if (zzgkbVar != null) {
                        HashMap map = new HashMap();
                        map.put("evt", inputEvent);
                        zzgkbVar.zzc(map);
                    } else {
                        this.zze.zzb(20105);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (zzatp | zzatt e) {
            this.zze.zzd(20104, e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgjf
    public final int zzg() {
        return 4;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x008e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:53:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d4  */
    public final void zzh(Map map) {
        String strZzb;
        zzgoc zzgocVarZza;
        String str;
        map.put("v", this.zzg);
        ListenableFuture listenableFuture = (ListenableFuture) map.get("gs");
        ListenableFuture listenableFuture2 = (ListenableFuture) map.get("ai");
        byte[] bArrZzaN = null;
        long jZzd = -1;
        if (listenableFuture != null) {
            zzgoc zzgocVarZza2 = this.zze.zza(20107);
            try {
                try {
                    zzgocVarZza2.zza();
                    zzaxg zzaxgVar = (zzaxg) listenableFuture.get(this.zzi, TimeUnit.MILLISECONDS);
                    if (zzaxgVar != null) {
                        bArrZzaN = zzaxgVar.zzh().zzaN();
                        strZzb = zzaxgVar.zzb().length() > 1 ? zzaxgVar.zzb() : "E";
                        try {
                            if (zzaxgVar.zzc()) {
                                jZzd = zzaxgVar.zzd();
                            }
                        } catch (ClassCastException e) {
                            e = e;
                            zzgocVarZza2.zzb(e);
                        } catch (InterruptedException e2) {
                            e = e2;
                            zzgocVarZza2.zzb(e);
                        } catch (ExecutionException e3) {
                            e = e3;
                            Throwable cause = e.getCause();
                            if (cause != null) {
                                e = cause;
                            }
                            zzgocVarZza2.zzb(e);
                        } catch (TimeoutException e4) {
                            e = e4;
                            zzgocVarZza2.zzb(e);
                        }
                    } else {
                        strZzb = "E";
                    }
                } catch (Throwable th) {
                    zzgocVarZza2.zzc();
                    throw th;
                }
            } catch (ClassCastException e5) {
                e = e5;
                strZzb = "E";
                zzgocVarZza2.zzb(e);
                zzgocVarZza2.zzc();
                if (strZzb.equals("E")) {
                    zzgocVarZza = this.zze.zza(20108);
                    try {
                        try {
                            zzgocVarZza.zza();
                            str = (String) listenableFuture2.get(this.zzh, TimeUnit.MILLISECONDS);
                            if (true != zzgrt.zzc(str)) {
                                strZzb = str;
                            }
                        } catch (ClassCastException e6) {
                            e = e6;
                            zzgocVarZza.zzb(e);
                        } catch (InterruptedException e7) {
                            e = e7;
                            zzgocVarZza.zzb(e);
                        } catch (ExecutionException e8) {
                            e = e8;
                            Throwable cause2 = e.getCause();
                            if (cause2 != null) {
                                e = cause2;
                            }
                            zzgocVarZza.zzb(e);
                        } catch (TimeoutException e9) {
                            e = e9;
                            zzgocVarZza.zzb(e);
                        }
                        zzgocVarZza.zzc();
                    } catch (Throwable th2) {
                        zzgocVarZza.zzc();
                        throw th2;
                    }
                }
                map.put("int", strZzb);
                if (bArrZzaN != null) {
                    map.put("att", bArrZzaN);
                }
                map.put("gv", Long.valueOf(jZzd));
            } catch (InterruptedException e10) {
                e = e10;
                strZzb = "E";
                zzgocVarZza2.zzb(e);
                zzgocVarZza2.zzc();
                if (strZzb.equals("E")) {
                    zzgocVarZza = this.zze.zza(20108);
                    zzgocVarZza.zza();
                    str = (String) listenableFuture2.get(this.zzh, TimeUnit.MILLISECONDS);
                    if (true != zzgrt.zzc(str)) {
                        strZzb = str;
                    }
                    zzgocVarZza.zzc();
                }
                map.put("int", strZzb);
                if (bArrZzaN != null) {
                    map.put("att", bArrZzaN);
                }
                map.put("gv", Long.valueOf(jZzd));
            } catch (ExecutionException e11) {
                e = e11;
                strZzb = "E";
            } catch (TimeoutException e12) {
                e = e12;
                strZzb = "E";
                zzgocVarZza2.zzb(e);
                zzgocVarZza2.zzc();
                if (strZzb.equals("E")) {
                    zzgocVarZza = this.zze.zza(20108);
                    zzgocVarZza.zza();
                    str = (String) listenableFuture2.get(this.zzh, TimeUnit.MILLISECONDS);
                    if (true != zzgrt.zzc(str)) {
                        strZzb = str;
                    }
                    zzgocVarZza.zzc();
                }
                map.put("int", strZzb);
                if (bArrZzaN != null) {
                    map.put("att", bArrZzaN);
                }
                map.put("gv", Long.valueOf(jZzd));
            }
            zzgocVarZza2.zzc();
        } else {
            strZzb = "E";
        }
        if (strZzb.equals("E") && listenableFuture2 != null) {
            zzgocVarZza = this.zze.zza(20108);
            zzgocVarZza.zza();
            str = (String) listenableFuture2.get(this.zzh, TimeUnit.MILLISECONDS);
            if (true != zzgrt.zzc(str)) {
                strZzb = str;
            }
            zzgocVarZza.zzc();
        }
        map.put("int", strZzb);
        if (bArrZzaN != null) {
            map.put("att", bArrZzaN);
        }
        map.put("gv", Long.valueOf(jZzd));
    }

    public final /* synthetic */ ListenableFuture zzi(zzgdu zzgduVar) {
        if (this.zza.zzb(zzgduVar)) {
            return zzgzo.zzk(this.zzb.zze(), new zzgqt() { // from class: com.google.android.gms.internal.ads.zzgjw
                @Override // com.google.android.gms.internal.ads.zzgqt
                public final /* synthetic */ Object apply(Object obj) {
                    this.zza.zzm((byte[]) obj);
                    return null;
                }
            }, zzhaf.zza());
        }
        this.zze.zzb(20103);
        throw new zzgjg(1);
    }

    public final /* synthetic */ String zzj(final Context context) throws zzatt, zzatp {
        final HashMap map = new HashMap();
        this.zze.zzf(20106, new Runnable() { // from class: com.google.android.gms.internal.ads.zzgjx
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzn(map, context);
            }
        });
        String strZzq = zzq(map);
        map.clear();
        return strZzq;
    }

    public final /* synthetic */ String zzk(final Context context, String str, final View view, final Activity activity) throws zzatt, zzatp {
        final HashMap map = new HashMap();
        final String str2 = null;
        this.zze.zzf(20106, new Runnable(map, context, view, activity, str2) { // from class: com.google.android.gms.internal.ads.zzgjy
            private final /* synthetic */ Map zzb;
            private final /* synthetic */ Context zzc;
            private final /* synthetic */ View zzd;
            private final /* synthetic */ Activity zze;

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzo(this.zzb, this.zzc, this.zzd, this.zze, null);
            }
        });
        String strZzq = zzq(map);
        map.clear();
        return strZzq;
    }

    public final /* synthetic */ String zzl(final Context context, final String str, final View view, Activity activity) throws zzatt, zzatp {
        final HashMap map = new HashMap();
        final Activity activity2 = null;
        this.zze.zzf(20106, new Runnable(map, context, view, activity2, str) { // from class: com.google.android.gms.internal.ads.zzgjz
            private final /* synthetic */ Map zzb;
            private final /* synthetic */ Context zzc;
            private final /* synthetic */ View zzd;
            private final /* synthetic */ String zze;

            {
                this.zze = str;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzp(this.zzb, this.zzc, this.zzd, null, this.zze);
            }
        });
        String strZzq = zzq(map);
        map.clear();
        return strZzq;
    }

    public final /* synthetic */ Void zzm(byte[] bArr) {
        zzatr zzatrVarZzc = zzgkf.zzc();
        zzgoc zzgocVarZza = this.zze.zza(20102);
        try {
            try {
                zzgocVarZza.zza();
                synchronized (this.zzf) {
                    this.zzj = zzgkb.zza(zzatrVarZzc, bArr);
                }
                zzgocVarZza.zzc();
                return null;
            } catch (zzatp e) {
                e = e;
                zzgocVarZza.zzb(e);
                throw new zzgjg(2, e);
            } catch (zzatt e2) {
                e = e2;
                zzgocVarZza.zzb(e);
                throw new zzgjg(2, e);
            } catch (Throwable th) {
                zzgocVarZza.zzb(th);
                throw th;
            }
        } catch (Throwable th2) {
            zzgocVarZza.zzc();
            throw th2;
        }
    }

    public final /* synthetic */ void zzn(Map map, Context context) {
        map.putAll(this.zzd.zzb());
        zzh(map);
        map.put("f", "q");
        map.put("ctx", context);
    }

    public final /* synthetic */ void zzo(Map map, Context context, View view, Activity activity, String str) {
        map.putAll(this.zzd.zzc(context, view));
        zzh(map);
        map.put("f", "v");
        map.put("ctx", context);
        map.put("view", view);
        map.put("act", activity);
        map.put("bds", null);
    }

    public final /* synthetic */ void zzp(Map map, Context context, View view, Activity activity, String str) {
        map.putAll(this.zzd.zzd());
        zzh(map);
        map.put("f", "c");
        map.put("ctx", context);
        map.put("view", view);
        map.put("act", null);
        map.put("bds", str);
    }
}
