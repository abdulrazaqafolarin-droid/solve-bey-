package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.internal.ads.zzfva;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzek {
    private final String zza;
    private final List zzb;
    private final Set zzc;
    private final Bundle zzd;
    private final String zze;
    private final String zzf;
    private final int zzg;
    private final Set zzh;
    private final Bundle zzi;
    private final Set zzj;
    private final boolean zzk;
    private final String zzl;
    private final int zzm;
    private long zzn = 0;
    private long zzo;

    public zzek(zzej zzejVar, @Nullable zzfva zzfvaVar) {
        this.zzo = 0L;
        this.zza = zzejVar.zzx();
        this.zzb = zzejVar.zzy();
        this.zzc = Collections.unmodifiableSet(zzejVar.zzr());
        this.zzd = zzejVar.zzs();
        Collections.unmodifiableMap(zzejVar.zzt());
        this.zze = zzejVar.zzz();
        this.zzf = zzejVar.zzA();
        this.zzg = zzejVar.zzB();
        this.zzh = Collections.unmodifiableSet(zzejVar.zzu());
        this.zzi = zzejVar.zzv();
        this.zzj = Collections.unmodifiableSet(zzejVar.zzw());
        this.zzk = zzejVar.zzC();
        this.zzl = zzejVar.zzD();
        this.zzm = zzejVar.zzE();
        this.zzo = zzejVar.zzF();
    }

    public final String zza() {
        return this.zza;
    }

    public final List zzb() {
        return new ArrayList(this.zzb);
    }

    public final Set zzc() {
        return this.zzc;
    }

    @Nullable
    public final Bundle zzd(Class cls) {
        return this.zzd.getBundle(cls.getName());
    }

    @Nullable
    public final Bundle zze(Class cls) {
        Bundle bundle = this.zzd.getBundle("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter");
        if (bundle != null) {
            return bundle.getBundle(cls.getName());
        }
        return null;
    }

    public final String zzf() {
        return this.zze;
    }

    public final String zzg() {
        return this.zzf;
    }

    public final boolean zzh(Context context) {
        RequestConfiguration requestConfigurationZzp = zzex.zzb().zzp();
        zzbb.zza();
        Set set = this.zzh;
        String strZzD = com.google.android.gms.ads.internal.util.client.zzf.zzD(context);
        return set.contains(strZzD) || requestConfigurationZzp.getTestDeviceIds().contains(strZzD);
    }

    public final Bundle zzi() {
        return this.zzd;
    }

    public final int zzj() {
        return this.zzg;
    }

    public final Bundle zzk() {
        return this.zzi;
    }

    public final Set zzl() {
        return this.zzj;
    }

    @Deprecated
    public final boolean zzm() {
        return this.zzk;
    }

    @Nullable
    public final String zzn() {
        return this.zzl;
    }

    public final int zzo() {
        return this.zzm;
    }

    public final void zzp(long j) {
        this.zzn = j;
    }

    public final long zzq() {
        return this.zzn;
    }

    public final long zzr() {
        return this.zzo;
    }
}
