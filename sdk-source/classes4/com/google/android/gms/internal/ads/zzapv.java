package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzapv implements zzapn {
    final /* synthetic */ zzapx zza;
    private final zzeq zzb;
    private final SparseArray zzc;
    private final SparseIntArray zzd;
    private final int zze;

    public zzapv(zzapx zzapxVar, int i) {
        Objects.requireNonNull(zzapxVar);
        this.zza = zzapxVar;
        this.zzb = new zzeq(new byte[5], 5);
        this.zzc = new SparseArray();
        this.zzd = new SparseIntArray();
        this.zze = i;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:23:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:26:0x00de  */
    @Override // com.google.android.gms.internal.ads.zzapn
    public final void zzb(zzer zzerVar) {
        zzfg zzfgVar;
        int i;
        int i2;
        if (zzerVar.zzs() == 2) {
            zzapx zzapxVar = this.zza;
            zzfg zzfgVar2 = (zzfg) zzapxVar.zzh().get(0);
            if ((zzerVar.zzs() & UserVerificationMethods.USER_VERIFY_PATTERN) != 0) {
                zzerVar.zzk(1);
                int iZzt = zzerVar.zzt();
                int i3 = 3;
                zzerVar.zzk(3);
                zzeq zzeqVar = this.zzb;
                zzerVar.zzl(zzeqVar, 2);
                zzeqVar.zzh(3);
                int i4 = 13;
                zzapxVar.zzq(zzeqVar.zzj(13));
                zzerVar.zzl(zzeqVar, 2);
                int i5 = 4;
                zzeqVar.zzh(4);
                int i6 = 12;
                zzerVar.zzk(zzeqVar.zzj(12));
                SparseArray sparseArray = this.zzc;
                sparseArray.clear();
                SparseIntArray sparseIntArray = this.zzd;
                sparseIntArray.clear();
                int iZzd = zzerVar.zzd();
                while (iZzd > 0) {
                    int i7 = 5;
                    zzerVar.zzl(zzeqVar, 5);
                    int iZzj = zzeqVar.zzj(8);
                    zzeqVar.zzh(i3);
                    int iZzj2 = zzeqVar.zzj(i4);
                    zzeqVar.zzh(i5);
                    int iZzj3 = zzeqVar.zzj(i6);
                    int iZzg = zzerVar.zzg();
                    int i8 = iZzg + iZzj3;
                    String str = null;
                    ArrayList arrayList = null;
                    int i9 = -1;
                    int iZzs = 0;
                    while (zzerVar.zzg() < i8) {
                        int iZzs2 = zzerVar.zzs();
                        int iZzg2 = zzerVar.zzg() + zzerVar.zzs();
                        if (iZzg2 > i8) {
                            break;
                        }
                        if (iZzs2 == i7) {
                            long jZzz = zzerVar.zzz();
                            if (jZzz == 1094921523) {
                                i9 = 129;
                            } else if (jZzz == 1161904947) {
                                i9 = 135;
                            } else if (jZzz == 1094921524) {
                                i9 = 172;
                            } else if (jZzz == 1212503619) {
                                i2 = 36;
                                i9 = i2;
                            }
                        } else if (iZzs2 == 106) {
                            i9 = 129;
                        } else if (iZzs2 == 122) {
                            i9 = 135;
                        } else if (iZzs2 == 127) {
                            int iZzs3 = zzerVar.zzs();
                            if (iZzs3 == 21) {
                                i9 = 172;
                            } else {
                                if (iZzs3 == 14) {
                                    i2 = 136;
                                } else if (iZzs3 == 33) {
                                    i2 = 139;
                                }
                                i9 = i2;
                            }
                        } else if (iZzs2 == 123) {
                            i2 = 138;
                            i9 = i2;
                        } else if (iZzs2 == 10) {
                            String strTrim = zzerVar.zzK(3, StandardCharsets.UTF_8).trim();
                            iZzs = zzerVar.zzs();
                            str = strTrim;
                        } else if (iZzs2 == 89) {
                            ArrayList arrayList2 = new ArrayList();
                            while (zzerVar.zzg() < iZzg2) {
                                zzeq zzeqVar2 = zzeqVar;
                                String strTrim2 = zzerVar.zzK(3, StandardCharsets.UTF_8).trim();
                                int iZzs4 = zzerVar.zzs();
                                zzfg zzfgVar3 = zzfgVar2;
                                byte[] bArr = new byte[4];
                                zzerVar.zzm(bArr, 0, 4);
                                arrayList2.add(new zzapy(strTrim2, iZzs4, bArr));
                                zzfgVar2 = zzfgVar3;
                                zzeqVar = zzeqVar2;
                                iZzt = iZzt;
                            }
                            zzfgVar2 = zzfgVar2;
                            iZzt = iZzt;
                            zzeqVar = zzeqVar;
                            arrayList = arrayList2;
                            i9 = 89;
                        } else {
                            zzfgVar2 = zzfgVar2;
                            iZzt = iZzt;
                            zzeqVar = zzeqVar;
                            if (iZzs2 == 111) {
                                i9 = 257;
                            }
                        }
                        zzerVar.zzk(iZzg2 - zzerVar.zzg());
                        zzfgVar2 = zzfgVar2;
                        zzeqVar = zzeqVar;
                        iZzt = iZzt;
                        i7 = 5;
                    }
                    zzfg zzfgVar4 = zzfgVar2;
                    int i10 = iZzt;
                    zzeq zzeqVar3 = zzeqVar;
                    zzerVar.zzh(i8);
                    zzapz zzapzVar = new zzapz(i9, str, iZzs, arrayList, Arrays.copyOfRange(zzerVar.zzi(), iZzg, i8));
                    if (iZzj == 6 || iZzj == 5) {
                        iZzj = zzapzVar.zza;
                    }
                    iZzd -= iZzj3 + 5;
                    if (!zzapxVar.zzk().get(iZzj2)) {
                        zzaqc zzaqcVarZzb = zzapxVar.zzi().zzb(iZzj, zzapzVar);
                        sparseIntArray.put(iZzj2, iZzj2);
                        sparseArray.put(iZzj2, zzaqcVarZzb);
                    }
                    i5 = 4;
                    zzfgVar2 = zzfgVar4;
                    zzeqVar = zzeqVar3;
                    iZzt = i10;
                    i3 = 3;
                    i4 = 13;
                    i6 = 12;
                }
                zzfg zzfgVar5 = zzfgVar2;
                int i11 = iZzt;
                int size = sparseIntArray.size();
                int i12 = 0;
                while (i12 < size) {
                    int iKeyAt = sparseIntArray.keyAt(i12);
                    int iValueAt = sparseIntArray.valueAt(i12);
                    zzapxVar.zzk().put(iKeyAt, true);
                    zzapxVar.zzl().put(iValueAt, true);
                    zzaqc zzaqcVar = (zzaqc) sparseArray.valueAt(i12);
                    if (zzaqcVar != null) {
                        i = i11;
                        zzfgVar = zzfgVar5;
                        zzaqcVar.zza(zzfgVar, zzapxVar.zzm(), new zzaqb(i, iKeyAt, 8192));
                        zzapxVar.zzj().put(iValueAt, zzaqcVar);
                    } else {
                        zzfgVar = zzfgVar5;
                        i = i11;
                    }
                    i12++;
                    zzfgVar5 = zzfgVar;
                    i11 = i;
                }
                zzapxVar.zzj().remove(this.zze);
                zzapxVar.zzo(0);
                if (zzapxVar.zzn() == 0) {
                    zzapxVar.zzm().zzv();
                    zzapxVar.zzp(true);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzapn
    public final void zza(zzfg zzfgVar, zzaex zzaexVar, zzaqb zzaqbVar) {
    }
}
