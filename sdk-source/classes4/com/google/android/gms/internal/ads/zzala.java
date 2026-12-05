package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzala {
    private static final zzgrr zza = zzgrr.zza(zzgqq.zzc(':'));
    private static final zzgrr zzb = zzgrr.zza(zzgqq.zzc('*'));
    private final List zzc = new ArrayList();
    private int zzd = 0;
    private int zze;

    public final void zza() {
        this.zzc.clear();
        this.zzd = 0;
    }

    public final int zzb(zzaev zzaevVar, zzafv zzafvVar, List list) throws IOException {
        byte b;
        char c;
        int i = this.zzd;
        if (i == 0) {
            long jZzo = zzaevVar.zzo();
            zzafvVar.zza = (jZzo == -1 || jZzo < 8) ? 0L : jZzo - 8;
            this.zzd = 1;
            return 1;
        }
        int i2 = 2;
        if (i != 1) {
            short s = 2817;
            short s2 = 2816;
            short s3 = 2192;
            if (i != 2) {
                long jZzn = zzaevVar.zzn();
                int iZzo = (int) ((zzaevVar.zzo() - zzaevVar.zzn()) - ((long) this.zze));
                zzer zzerVar = new zzer(iZzo);
                zzaevVar.zzc(zzerVar.zzi(), 0, iZzo);
                int i3 = 0;
                while (true) {
                    List list2 = this.zzc;
                    if (i3 >= list2.size()) {
                        zzafvVar.zza = 0L;
                        return 1;
                    }
                    zzakz zzakzVar = (zzakz) list2.get(i3);
                    zzerVar.zzh((int) (zzakzVar.zza - jZzn));
                    zzerVar.zzk(4);
                    int iZzC = zzerVar.zzC();
                    Charset charset = StandardCharsets.UTF_8;
                    switch (zzerVar.zzK(iZzC, charset)) {
                        case "SlowMotion_Data":
                            b = 0;
                            break;
                        case "Super_SlowMotion_Edit_Data":
                            b = 3;
                            break;
                        case "Super_SlowMotion_Data":
                            b = 1;
                            break;
                        case "Super_SlowMotion_Deflickering_On":
                            b = 4;
                            break;
                        case "Super_SlowMotion_BGM":
                            b = 2;
                            break;
                        default:
                            b = -1;
                            break;
                    }
                    if (b == 0) {
                        c = 2192;
                    } else if (b == 1) {
                        c = 2816;
                    } else if (b == 2) {
                        c = 2817;
                    } else if (b == 3) {
                        c = 2819;
                    } else {
                        if (b != 4) {
                            throw zzat.zzb("Invalid SEF name", null);
                        }
                        c = 2820;
                    }
                    int i4 = zzakzVar.zzb - (iZzC + 8);
                    if (c == 2192) {
                        ArrayList arrayList = new ArrayList();
                        List listZze = zzb.zze(zzerVar.zzK(i4, charset));
                        for (int i5 = 0; i5 < listZze.size(); i5++) {
                            List listZze2 = zza.zze((CharSequence) listZze.get(i5));
                            if (listZze2.size() != 3) {
                                throw zzat.zzb(null, null);
                            }
                            try {
                                arrayList.add(new zzaiv(Long.parseLong((String) listZze2.get(0)), Long.parseLong((String) listZze2.get(1)), 1 << (Integer.parseInt((String) listZze2.get(2)) - 1)));
                            } catch (NumberFormatException e) {
                                throw zzat.zzb(null, e);
                            }
                        }
                        list.add(new zzaiw(arrayList));
                    } else if (c != 2816 && c != 2817 && c != 2819 && c != 2820) {
                        throw new IllegalStateException();
                    }
                    i3++;
                }
            } else {
                long jZzo2 = zzaevVar.zzo();
                int i6 = this.zze - 20;
                zzer zzerVar2 = new zzer(i6);
                zzaevVar.zzc(zzerVar2.zzi(), 0, i6);
                int i7 = 0;
                while (i7 < i6 / 12) {
                    zzerVar2.zzk(i2);
                    short sZzw = zzerVar2.zzw();
                    if (sZzw == s3 || sZzw == s2 || sZzw == s || sZzw == 2819 || sZzw == 2820) {
                        this.zzc.add(new zzakz(sZzw, (jZzo2 - ((long) this.zze)) - ((long) zzerVar2.zzC()), zzerVar2.zzC()));
                    } else {
                        zzerVar2.zzk(8);
                    }
                    i7++;
                    i6 = i6;
                    i2 = 2;
                    s = 2817;
                    s2 = 2816;
                    s3 = 2192;
                }
                List list3 = this.zzc;
                if (list3.isEmpty()) {
                    zzafvVar.zza = 0L;
                } else {
                    this.zzd = 3;
                    zzafvVar.zza = ((zzakz) list3.get(0)).zza;
                }
            }
        } else {
            zzer zzerVar3 = new zzer(8);
            zzaevVar.zzc(zzerVar3.zzi(), 0, 8);
            this.zze = zzerVar3.zzC() + 8;
            if (zzerVar3.zzB() != 1397048916) {
                zzafvVar.zza = 0L;
            } else {
                zzafvVar.zza = zzaevVar.zzn() - ((long) (this.zze - 12));
                this.zzd = 2;
            }
        }
        return 1;
    }
}
