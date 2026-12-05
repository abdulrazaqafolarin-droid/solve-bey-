package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzanb {
    private static final Pattern zzd = Pattern.compile("\\s+");
    private static final zzgup zze = zzgup.zzj("auto", DevicePublicKeyStringDef.NONE);
    private static final zzgup zzf = zzgup.zzk("dot", "sesame", "circle");
    private static final zzgup zzg = zzgup.zzj("filled", "open");
    private static final zzgup zzh = zzgup.zzk("after", "before", "outside");
    public final int zza;
    public final int zzb;
    public final int zzc;

    private zzanb(int i, int i2, int i3) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = i3;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    @Nullable
    public static zzanb zza(@Nullable String str) {
        byte b;
        int i;
        if (str == null) {
            return null;
        }
        String strZza = zzgql.zza(str.trim());
        if (strZza.isEmpty()) {
            return null;
        }
        zzgup zzgupVarZzp = zzgup.zzp(TextUtils.split(strZza, zzd));
        String str2 = (String) zzgut.zzb(zzgwp.zza(zzh, zzgupVarZzp), "outside");
        int iHashCode = str2.hashCode();
        int i2 = -1;
        int i3 = 0;
        if (iHashCode != -1106037339) {
            if (iHashCode == 92734940 && str2.equals("after")) {
                b = 0;
            } else {
                b = -1;
            }
        } else if (str2.equals("outside")) {
            b = 1;
        } else {
            b = -1;
        }
        if (b != 0) {
            i = b != 1 ? 1 : -2;
        } else {
            i = 2;
        }
        zzgwo zzgwoVarZza = zzgwp.zza(zze, zzgupVarZzp);
        if (zzgwoVarZza.isEmpty()) {
            zzgwo zzgwoVarZza2 = zzgwp.zza(zzg, zzgupVarZzp);
            zzgwo zzgwoVarZza3 = zzgwp.zza(zzf, zzgupVarZzp);
            if (!zzgwoVarZza2.isEmpty() || !zzgwoVarZza3.isEmpty()) {
                String str3 = (String) zzgut.zzb(zzgwoVarZza2, "filled");
                int i4 = (str3.hashCode() == 3417674 && str3.equals("open")) ? 2 : 1;
                String str4 = (String) zzgut.zzb(zzgwoVarZza3, "circle");
                int iHashCode2 = str4.hashCode();
                if (iHashCode2 != -905816648) {
                    if (iHashCode2 == 99657 && str4.equals("dot")) {
                        i2 = 0;
                    }
                } else if (str4.equals("sesame")) {
                    i2 = 1;
                }
                if (i2 == 0) {
                    i2 = 2;
                } else if (i2 != 1) {
                    i3 = i4;
                    i2 = 1;
                } else {
                    i2 = 3;
                }
                i3 = i4;
            }
        } else {
            String str5 = (String) zzgwoVarZza.iterator().next();
            if (str5.hashCode() == 3387192 && str5.equals(DevicePublicKeyStringDef.NONE)) {
                i2 = 0;
            }
        }
        return new zzanb(i2, i3, i);
    }
}
