package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public interface zzcge extends zzcld, zzclg, zzbrd {
    Context getContext();

    void setBackgroundColor(int i);

    void zzA(int i);

    void zzB(int i);

    @Nullable
    zzcft zzdm();

    void zzdn(boolean z);

    @Nullable
    zzckr zzh();

    @Nullable
    zzbhq zzi();

    @Nullable
    Activity zzj();

    @Nullable
    com.google.android.gms.ads.internal.zza zzk();

    void zzl();

    String zzm();

    @Nullable
    String zzn();

    void zzo(int i);

    int zzp();

    zzbhr zzq();

    @Nullable
    zzchr zzr(String str);

    VersionInfoParcel zzs();

    void zzt(String str, zzchr zzchrVar);

    void zzu(boolean z, long j);

    void zzv(int i);

    void zzw(zzckr zzckrVar);

    int zzx();

    int zzy();

    void zzz();
}
