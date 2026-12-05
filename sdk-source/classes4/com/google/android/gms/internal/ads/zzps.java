package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzps {

    @VisibleForTesting
    static final zzgui zzb;
    private final SparseArray zzd = new SparseArray();
    private final int zze;
    public static final zzps zza = new zzps(zzguf.zzj(zzpr.zza));

    @SuppressLint({"InlinedApi"})
    private static final zzguf zzc = zzguf.zzl(2, 5, 6);

    static {
        zzguh zzguhVar = new zzguh();
        zzguhVar.zza(5, 6);
        zzguhVar.zza(17, 6);
        zzguhVar.zza(7, 6);
        zzguhVar.zza(30, 10);
        zzguhVar.zza(18, 6);
        zzguhVar.zza(6, 8);
        zzguhVar.zza(8, 8);
        zzguhVar.zza(14, 8);
        zzb = zzguhVar.zzc();
    }

    private zzps(List list) {
        for (int i = 0; i < list.size(); i++) {
            zzpr zzprVar = (zzpr) list.get(i);
            this.zzd.put(zzprVar.zzb, zzprVar);
        }
        int iMax = 0;
        for (int i2 = 0; i2 < this.zzd.size(); i2++) {
            iMax = Math.max(iMax, ((zzpr) this.zzd.valueAt(i2)).zzc);
        }
        this.zze = iMax;
    }

    @SuppressLint({"UnprotectedReceiver"})
    public static zzps zza(Context context, zzd zzdVar, @Nullable AudioDeviceInfo audioDeviceInfo) {
        return zzb(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), zzdVar, audioDeviceInfo);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @SuppressLint({"InlinedApi"})
    public static zzps zzb(Context context, @Nullable Intent intent, zzd zzdVar, @Nullable AudioDeviceInfo audioDeviceInfo) {
        AudioManager audioManagerZza = zzcj.zza(context);
        if (audioDeviceInfo == null) {
            if (Build.VERSION.SDK_INT >= 33) {
                List listA = androidx.media3.exoplayer.audio.f.a(audioManagerZza, zzdVar.zza());
                if (listA.isEmpty()) {
                    audioDeviceInfo = null;
                } else {
                    audioDeviceInfo = (AudioDeviceInfo) listA.get(0);
                }
            } else {
                audioDeviceInfo = null;
            }
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 33 && (zzfj.zzM(context) || zzfj.zzN(context))) {
            List listA2 = androidx.media3.exoplayer.audio.g.a(audioManagerZza, zzdVar.zza());
            HashMap map = new HashMap();
            map.put(2, new HashSet(zzgxz.zzg(12)));
            for (int i2 = 0; i2 < listA2.size(); i2++) {
                AudioProfile audioProfileA = androidx.media3.exoplayer.audio.a.a(listA2.get(i2));
                if (androidx.media3.exoplayer.audio.b.a(audioProfileA) != 1) {
                    int iA = androidx.media3.exoplayer.audio.c.a(audioProfileA);
                    if (zzfj.zzA(iA) || zzb.containsKey(Integer.valueOf(iA))) {
                        Integer numValueOf = Integer.valueOf(iA);
                        if (map.containsKey(numValueOf)) {
                            Set set = (Set) map.get(numValueOf);
                            set.getClass();
                            set.addAll(zzgxz.zzg(androidx.media3.exoplayer.audio.d.a(audioProfileA)));
                        } else {
                            map.put(numValueOf, new HashSet(zzgxz.zzg(androidx.media3.exoplayer.audio.d.a(audioProfileA))));
                        }
                    }
                }
            }
            int i3 = zzguf.zzd;
            zzguc zzgucVar = new zzguc();
            for (Map.Entry entry : map.entrySet()) {
                zzgucVar.zzf(new zzpr(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
            }
            return new zzps(zzgucVar.zzi());
        }
        AudioDeviceInfo[] devices = audioDeviceInfo == null ? audioManagerZza.getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo};
        zzguo zzguoVar = new zzguo();
        zzguoVar.zzg(8, 7);
        if (i >= 31) {
            zzguoVar.zzg(26, 27);
        }
        if (i >= 33) {
            zzguoVar.zzf((Object) 30);
        }
        zzgup zzgupVarZzi = zzguoVar.zzi();
        for (AudioDeviceInfo audioDeviceInfo2 : devices) {
            if (zzgupVarZzi.contains(Integer.valueOf(audioDeviceInfo2.getType()))) {
                return zza;
            }
        }
        zzguo zzguoVar2 = new zzguo();
        zzguoVar2.zzf((Object) 2);
        if (Build.VERSION.SDK_INT >= 29 && (zzfj.zzM(context) || zzfj.zzN(context))) {
            int i4 = zzguf.zzd;
            zzguc zzgucVar2 = new zzguc();
            zzgwt it = zzb.keySet().iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                int iIntValue = num.intValue();
                if (Build.VERSION.SDK_INT >= zzfj.zzC(iIntValue) && androidx.media3.exoplayer.audio.e.a(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), zzdVar.zza())) {
                    zzgucVar2.zzf(num);
                }
            }
            zzgucVar2.zzf((Object) 2);
            zzguoVar2.zzh(zzgucVar2.zzi());
            return new zzps(zzf(zzgxz.zzf(zzguoVar2.zzi()), 10));
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if ((z || zze()) && Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            zzguoVar2.zzh(zzc);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new zzps(zzf(zzgxz.zzf(zzguoVar2.zzi()), 10));
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            zzguoVar2.zzh(zzgxz.zzg(intArrayExtra));
        }
        return new zzps(zzf(zzgxz.zzf(zzguoVar2.zzi()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)));
    }

    @Nullable
    public static Uri zzc() {
        if (zze()) {
            return Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        return null;
    }

    private static boolean zze() {
        String str = Build.MANUFACTURER;
        return str.equals("Amazon") || str.equals("Xiaomi");
    }

    private static zzguf zzf(@Nullable int[] iArr, int i) {
        int i2 = zzguf.zzd;
        zzguc zzgucVar = new zzguc();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i3 : iArr) {
            zzgucVar.zzf(new zzpr(i3, i));
        }
        return zzgucVar.zzi();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[RETURN] */
    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzps)) {
            return false;
        }
        zzps zzpsVar = (zzps) obj;
        SparseArray sparseArray = this.zzd;
        SparseArray sparseArray2 = zzpsVar.zzd;
        String str = zzfj.zza;
        if (Build.VERSION.SDK_INT < 31) {
            int size = sparseArray.size();
            if (size == sparseArray2.size()) {
                for (int i = 0; i < size; i++) {
                    if (Objects.equals(sparseArray.valueAt(i), sparseArray2.get(sparseArray.keyAt(i)))) {
                    }
                }
                if (this.zze == zzpsVar.zze) {
                    return true;
                }
            }
        } else if (androidx.media3.common.util.i.a(sparseArray, sparseArray2)) {
            if (this.zze == zzpsVar.zze) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iA;
        String str = zzfj.zza;
        int i = Build.VERSION.SDK_INT;
        SparseArray sparseArray = this.zzd;
        if (i >= 31) {
            iA = androidx.media3.common.util.h.a(sparseArray);
        } else {
            int iKeyAt = 17;
            for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                iKeyAt = (((iKeyAt * 31) + sparseArray.keyAt(i2)) * 31) + Objects.hashCode(sparseArray.valueAt(i2));
            }
            iA = iKeyAt;
        }
        return this.zze + (iA * 31);
    }

    public final String toString() {
        String string = this.zzd.toString();
        int i = this.zze;
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 50 + string.length() + 1);
        sb.append("AudioCapabilities[maxChannelCount=");
        sb.append(i);
        sb.append(", audioProfiles=");
        sb.append(string);
        sb.append("]");
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002e  */
    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:16:0x003a A[PHI: r1
  0x003a: PHI (r1v3 int) = (r1v2 int), (r1v7 int) binds: [B:11:0x002c, B:14:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x003e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0099  */
    @Nullable
    public final Pair zzd(zzv zzvVar, zzd zzdVar) {
        String str = zzvVar.zzo;
        str.getClass();
        int iZzg = zzas.zzg(str, zzvVar.zzk);
        if (!zzb.containsKey(Integer.valueOf(iZzg))) {
            return null;
        }
        int i = 8;
        if (iZzg != 18) {
            if (iZzg != 8) {
                if (iZzg == 30 && !zzfj.zza(this.zzd, 30)) {
                    iZzg = 7;
                }
            } else if (zzfj.zza(this.zzd, 8)) {
                iZzg = 8;
                if (iZzg == 30) {
                    iZzg = 7;
                }
            } else {
                iZzg = 7;
            }
        } else if (zzfj.zza(this.zzd, 18)) {
            iZzg = 18;
            if (iZzg != 8) {
                if (iZzg == 30) {
                    iZzg = 7;
                }
            } else if (zzfj.zza(this.zzd, 8)) {
                iZzg = 8;
                if (iZzg == 30) {
                    iZzg = 7;
                }
            } else {
                iZzg = 7;
            }
        } else {
            iZzg = 6;
        }
        SparseArray sparseArray = this.zzd;
        if (!zzfj.zza(sparseArray, iZzg)) {
            return null;
        }
        zzpr zzprVar = (zzpr) sparseArray.get(iZzg);
        zzprVar.getClass();
        int iZzb = zzvVar.zzG;
        if (iZzb == -1 || iZzg == 18) {
            int i2 = zzvVar.zzH;
            if (i2 == -1) {
                i2 = 48000;
            }
            iZzb = zzprVar.zzb(i2, zzdVar);
        } else if (!str.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
            if (!zzprVar.zza(iZzb)) {
                return null;
            }
        } else if (iZzb > 10) {
            return null;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 > 28) {
            i = iZzb;
        } else if (iZzb != 7) {
            if (iZzb == 3 || iZzb == 4 || iZzb == 5) {
                i = 6;
            } else {
                i = iZzb;
            }
        }
        if (i3 <= 26 && "fugu".equals(Build.DEVICE) && i == 1) {
            i = 2;
        }
        int iZzB = zzfj.zzB(i);
        if (iZzB != 0) {
            return Pair.create(Integer.valueOf(iZzg), Integer.valueOf(iZzB));
        }
        return null;
    }
}
