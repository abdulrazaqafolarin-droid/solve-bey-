package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.IOException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzajh implements zzaeu {
    public static final /* synthetic */ int zza = 0;
    private static final byte[] zzb;
    private static final byte[] zzc;
    private static final byte[] zzd;
    private static final byte[] zze;
    private static final UUID zzf;
    private static final Map zzg;
    private long zzA;
    private long zzB;
    private boolean zzC;
    private boolean zzD;

    @Nullable
    private zzajg zzE;
    private boolean zzF;
    private int zzG;
    private long zzH;
    private final SparseArray zzI;
    private boolean zzJ;
    private long zzK;
    private int zzL;
    private long zzM;
    private long zzN;
    private int zzO;
    private boolean zzP;
    private long zzQ;
    private long zzR;
    private long zzS;
    private boolean zzT;
    private int zzU;
    private long zzV;
    private long zzW;
    private int zzX;
    private int zzY;
    private int[] zzZ;
    private int zzaa;
    private int zzab;
    private int zzac;
    private int zzad;
    private boolean zzae;
    private long zzaf;
    private int zzag;
    private int zzah;
    private int zzai;
    private boolean zzaj;
    private boolean zzak;
    private boolean zzal;
    private int zzam;
    private byte zzan;
    private boolean zzao;
    private zzaex zzap;
    private final zzaja zzaq;
    private final zzajj zzh;
    private final SparseArray zzi;
    private final boolean zzj;
    private final boolean zzk;
    private final zzamd zzl;
    private final zzer zzm;
    private final zzer zzn;
    private final zzer zzo;
    private final zzer zzp;
    private final zzer zzq;
    private final zzer zzr;
    private final zzer zzs;
    private final zzer zzt;
    private final zzer zzu;
    private final zzer zzv;
    private ByteBuffer zzw;
    private long zzx;
    private long zzy;
    private long zzz;

    static {
        int i = zzajd.zza;
        zzb = new byte[]{49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
        String str = zzfj.zza;
        zzc = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        zzd = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        zze = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        zzf = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", 270);
        zzg = Collections.unmodifiableMap(map);
    }

    @Deprecated
    public zzajh() {
        this(new zzaja(), 2, zzamd.zza);
    }

    private static int[] zzA(@Nullable int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        int length = iArr.length;
        return length >= i ? iArr : new int[Math.max(length + length, i)];
    }

    private final void zzB() {
        if (!this.zzD) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.zzi;
            if (i >= sparseArray.size()) {
                zzaex zzaexVar = this.zzap;
                zzaexVar.getClass();
                zzaexVar.zzv();
                this.zzD = false;
                return;
            }
            if (((zzajg) sparseArray.valueAt(i)).zzV) {
                return;
            } else {
                i++;
            }
        }
    }

    @EnsuresNonNull({"currentTrack"})
    private final void zzq(int i) throws zzat {
        if (this.zzE != null) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 32);
        sb.append("Element ");
        sb.append(i);
        sb.append(" must be in a TrackEntry");
        throw zzat.zzb(sb.toString(), null);
    }

    private final void zzr(int i) throws zzat {
        if (this.zzJ) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 26);
        sb.append("Element ");
        sb.append(i);
        sb.append(" must be in a Cues");
        throw zzat.zzb(sb.toString(), null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:35:0x008f  */
    @RequiresNonNull({"#1.output"})
    private final void zzs(zzajg zzajgVar, long j, int i, int i2, int i3) {
        byte b;
        byte[] bArrZzx;
        int i4;
        int iZze;
        zzagi zzagiVar = zzajgVar.zzU;
        if (zzagiVar != null) {
            zzagiVar.zzc(zzajgVar.zzY, j, i, i2, i3, zzajgVar.zzj);
        } else {
            String str = zzajgVar.zzc;
            if ("S_TEXT/UTF8".equals(str) || "S_TEXT/ASS".equals(str) || "S_TEXT/SSA".equals(str) || "S_TEXT/WEBVTT".equals(str)) {
                if (this.zzY > 1) {
                    zzee.zzc("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j2 = this.zzW;
                    if (j2 == -9223372036854775807L) {
                        zzee.zzc("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        zzer zzerVar = this.zzs;
                        byte[] bArrZzi = zzerVar.zzi();
                        switch (str) {
                            case "S_TEXT/ASS":
                                b = 1;
                                break;
                            case "S_TEXT/SSA":
                                b = 2;
                                break;
                            case "S_TEXT/WEBVTT":
                                b = 3;
                                break;
                            case "S_TEXT/UTF8":
                                b = 0;
                                break;
                            default:
                                b = -1;
                                break;
                        }
                        if (b == 0) {
                            bArrZzx = zzx(j2, "%02d:%02d:%02d,%03d", 1000L);
                            i4 = 19;
                        } else if (b == 1 || b == 2) {
                            bArrZzx = zzx(j2, "%01d:%02d:%02d:%02d", 10000L);
                            i4 = 21;
                        } else {
                            if (b != 3) {
                                throw new IllegalArgumentException();
                            }
                            bArrZzx = zzx(j2, "%02d:%02d:%02d.%03d", 1000L);
                            i4 = 25;
                        }
                        System.arraycopy(bArrZzx, 0, bArrZzi, i4, bArrZzx.length);
                        for (int iZzg = zzerVar.zzg(); iZzg < zzerVar.zze(); iZzg++) {
                            if (zzerVar.zzi()[iZzg] == 0) {
                                zzerVar.zzf(iZzg);
                                zzajgVar.zzY.zzc(zzerVar, zzerVar.zze());
                                iZze = i2 + zzerVar.zze();
                            }
                        }
                        zzajgVar.zzY.zzc(zzerVar, zzerVar.zze());
                        iZze = i2 + zzerVar.zze();
                    }
                }
                iZze = i2;
            } else {
                iZze = i2;
            }
            if ((i & 268435456) != 0) {
                if (this.zzY > 1) {
                    this.zzv.zza(0);
                } else {
                    zzer zzerVar2 = this.zzv;
                    int iZze2 = zzerVar2.zze();
                    zzajgVar.zzY.zzd(zzerVar2, iZze2, 2);
                    iZze += iZze2;
                }
            }
            zzajgVar.zzY.zze(j, i, iZze, i3, zzajgVar.zzj);
        }
        this.zzT = true;
    }

    private final void zzt(zzaev zzaevVar, int i) throws IOException {
        zzer zzerVar = this.zzo;
        if (zzerVar.zze() >= i) {
            return;
        }
        if (zzerVar.zzj() < i) {
            int iZzj = zzerVar.zzj();
            zzerVar.zzc(Math.max(iZzj + iZzj, i));
        }
        zzaevVar.zzc(zzerVar.zzi(), zzerVar.zze(), i - zzerVar.zze());
        zzerVar.zzf(i);
    }

    @RequiresNonNull({"#2.output"})
    private final int zzu(zzaev zzaevVar, zzajg zzajgVar, int i, boolean z) throws IOException {
        int i2;
        String str = zzajgVar.zzc;
        if ("S_TEXT/UTF8".equals(str)) {
            zzw(zzaevVar, zzb, i);
            int i3 = this.zzah;
            zzv();
            return i3;
        }
        if ("S_TEXT/ASS".equals(str) || "S_TEXT/SSA".equals(str)) {
            zzw(zzaevVar, zzd, i);
            int i4 = this.zzah;
            zzv();
            return i4;
        }
        if ("S_TEXT/WEBVTT".equals(str)) {
            zzw(zzaevVar, zze, i);
            int i5 = this.zzah;
            zzv();
            return i5;
        }
        if (zzajgVar.zzV) {
            zzajgVar.zzZ.getClass();
            int i6 = zzaet.zza;
            zzer zzerVar = new zzer(i);
            if (zzaevVar.zzh(zzerVar.zzi(), 0, i, true)) {
                zzaevVar.zzl();
                if (zzaet.zza(zzerVar.zzr()) == 1 && zzerVar.zzd() >= 10) {
                    byte[] bArr = new byte[10];
                    zzerVar.zzm(bArr, 0, 10);
                    zzerVar.zzh(0);
                    int iZzc = zzaet.zzc(bArr);
                    if (zzerVar.zzd() >= iZzc + 4) {
                        zzerVar.zzk(iZzc);
                        if (zzaet.zza(zzerVar.zzB()) == 2) {
                            zzt zztVarZza = zzajgVar.zzZ.zza();
                            zztVarZza.zzm("audio/vnd.dts.hd");
                            zzajgVar.zzZ = zztVarZza.zzM();
                        }
                    }
                }
            }
            zzajgVar.zzY.zzz(zzajgVar.zzZ);
            zzajgVar.zzV = false;
            zzB();
        }
        zzagh zzaghVar = zzajgVar.zzY;
        if (!this.zzaj) {
            if (zzajgVar.zzh) {
                this.zzac &= -1073741825;
                boolean z2 = this.zzak;
                int i7 = UserVerificationMethods.USER_VERIFY_PATTERN;
                if (!z2) {
                    zzer zzerVar2 = this.zzo;
                    zzaevVar.zzc(zzerVar2.zzi(), 0, 1);
                    this.zzag++;
                    if ((zzerVar2.zzi()[0] & 128) == 128) {
                        throw zzat.zzb("Extension bit is set in signal byte", null);
                    }
                    this.zzan = zzerVar2.zzi()[0];
                    this.zzak = true;
                }
                byte b = this.zzan;
                if ((b & 1) == 1) {
                    int i8 = b & 2;
                    this.zzac |= 1073741824;
                    if (!this.zzao) {
                        zzer zzerVar3 = this.zzt;
                        zzaevVar.zzc(zzerVar3.zzi(), 0, 8);
                        this.zzag += 8;
                        this.zzao = true;
                        zzer zzerVar4 = this.zzo;
                        if (i8 != 2) {
                            i7 = 0;
                        }
                        zzerVar4.zzi()[0] = (byte) (i7 | 8);
                        zzerVar4.zzh(0);
                        zzaghVar.zzd(zzerVar4, 1, 1);
                        this.zzah++;
                        zzerVar3.zzh(0);
                        zzaghVar.zzd(zzerVar3, 8, 1);
                        this.zzah += 8;
                    }
                    if (i8 == 2) {
                        if (!this.zzal) {
                            zzer zzerVar5 = this.zzo;
                            zzaevVar.zzc(zzerVar5.zzi(), 0, 1);
                            this.zzag++;
                            zzerVar5.zzh(0);
                            this.zzam = zzerVar5.zzs();
                            this.zzal = true;
                        }
                        int i9 = this.zzam * 4;
                        zzer zzerVar6 = this.zzo;
                        zzerVar6.zza(i9);
                        zzaevVar.zzc(zzerVar6.zzi(), 0, i9);
                        this.zzag += i9;
                        int i10 = (this.zzam >> 1) + 1;
                        int i11 = (i10 * 6) + 2;
                        ByteBuffer byteBuffer = this.zzw;
                        if (byteBuffer == null || byteBuffer.capacity() < i11) {
                            this.zzw = ByteBuffer.allocate(i11);
                        }
                        this.zzw.position(0);
                        this.zzw.putShort((short) i10);
                        int i12 = 0;
                        int i13 = 0;
                        while (true) {
                            i2 = this.zzam;
                            if (i12 >= i2) {
                                break;
                            }
                            int iZzH = zzerVar6.zzH();
                            int i14 = iZzH - i13;
                            if (i12 % 2 == 0) {
                                this.zzw.putShort((short) i14);
                            } else {
                                this.zzw.putInt(i14);
                            }
                            i12++;
                            i13 = iZzH;
                        }
                        int i15 = (i - this.zzag) - i13;
                        if ((i2 & 1) == 1) {
                            this.zzw.putInt(i15);
                        } else {
                            this.zzw.putShort((short) i15);
                            this.zzw.putInt(0);
                        }
                        zzer zzerVar7 = this.zzu;
                        zzerVar7.zzb(this.zzw.array(), i11);
                        zzaghVar.zzd(zzerVar7, i11, 1);
                        this.zzah += i11;
                    }
                }
            } else {
                byte[] bArr2 = zzajgVar.zzi;
                if (bArr2 != null) {
                    this.zzr.zzb(bArr2, bArr2.length);
                }
            }
            if (!"A_OPUS".equals(zzajgVar.zzc) ? zzajgVar.zzg > 0 : z) {
                this.zzac |= 268435456;
                this.zzv.zza(0);
                int iZze = (this.zzr.zze() + i) - this.zzag;
                zzer zzerVar8 = this.zzo;
                zzerVar8.zza(4);
                zzerVar8.zzi()[0] = (byte) ((iZze >> 24) & 255);
                zzerVar8.zzi()[1] = (byte) ((iZze >> 16) & 255);
                zzerVar8.zzi()[2] = (byte) ((iZze >> 8) & 255);
                zzerVar8.zzi()[3] = (byte) (iZze & 255);
                zzaghVar.zzd(zzerVar8, 4, 2);
                this.zzah += 4;
            }
            this.zzaj = true;
        }
        zzer zzerVar9 = this.zzr;
        int iZze2 = i + zzerVar9.zze();
        String str2 = zzajgVar.zzc;
        if (!"V_MPEG4/ISO/AVC".equals(str2) && !"V_MPEGH/ISO/HEVC".equals(str2)) {
            if (zzajgVar.zzU != null) {
                zzgrc.zzi(zzerVar9.zze() == 0);
                zzajgVar.zzU.zzb(zzaevVar);
            }
            while (true) {
                int i16 = this.zzag;
                if (i16 >= iZze2) {
                    break;
                }
                int iZzy = zzy(zzaevVar, zzaghVar, iZze2 - i16);
                this.zzag += iZzy;
                this.zzah += iZzy;
            }
        } else {
            zzer zzerVar10 = this.zzn;
            byte[] bArrZzi = zzerVar10.zzi();
            bArrZzi[0] = 0;
            bArrZzi[1] = 0;
            bArrZzi[2] = 0;
            int i17 = zzajgVar.zzaa;
            int i18 = 4 - i17;
            while (this.zzag < iZze2) {
                int i19 = this.zzai;
                if (i19 == 0) {
                    int iMin = Math.min(i17, zzerVar9.zzd());
                    zzaevVar.zzc(bArrZzi, i18 + iMin, i17 - iMin);
                    if (iMin > 0) {
                        zzerVar9.zzm(bArrZzi, i18, iMin);
                    }
                    this.zzag += i17;
                    zzerVar10.zzh(0);
                    this.zzai = zzerVar10.zzH();
                    zzer zzerVar11 = this.zzm;
                    zzerVar11.zzh(0);
                    zzaghVar.zzc(zzerVar11, 4);
                    this.zzah += 4;
                } else {
                    int iZzy2 = zzy(zzaevVar, zzaghVar, i19);
                    this.zzag += iZzy2;
                    this.zzah += iZzy2;
                    this.zzai -= iZzy2;
                }
            }
        }
        if ("A_VORBIS".equals(zzajgVar.zzc)) {
            zzer zzerVar12 = this.zzp;
            zzerVar12.zzh(0);
            zzaghVar.zzc(zzerVar12, 4);
            this.zzah += 4;
        }
        int i20 = this.zzah;
        zzv();
        return i20;
    }

    private final void zzv() {
        this.zzag = 0;
        this.zzah = 0;
        this.zzai = 0;
        this.zzaj = false;
        this.zzak = false;
        this.zzal = false;
        this.zzam = 0;
        this.zzan = (byte) 0;
        this.zzao = false;
        this.zzr.zza(0);
    }

    private final void zzw(zzaev zzaevVar, byte[] bArr, int i) throws IOException {
        int length = bArr.length;
        int i2 = length + i;
        zzer zzerVar = this.zzs;
        if (zzerVar.zzj() < i2) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i2 + i);
            zzerVar.zzb(bArrCopyOf, bArrCopyOf.length);
        } else {
            System.arraycopy(bArr, 0, zzerVar.zzi(), 0, length);
        }
        zzaevVar.zzc(zzerVar.zzi(), length, i);
        zzerVar.zzh(0);
        zzerVar.zzf(i2);
    }

    private static byte[] zzx(long j, String str, long j2) {
        zzgrc.zza(j != -9223372036854775807L);
        Locale locale = Locale.US;
        int i = (int) (j / 3600000000L);
        Integer numValueOf = Integer.valueOf(i);
        long j3 = j - (((long) i) * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        Integer numValueOf2 = Integer.valueOf(i2);
        long j4 = j3 - (((long) i2) * 60000000);
        int i3 = (int) (j4 / 1000000);
        String str2 = String.format(locale, str, numValueOf, numValueOf2, Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (((long) i3) * 1000000)) / j2)));
        String str3 = zzfj.zza;
        return str2.getBytes(StandardCharsets.UTF_8);
    }

    private final int zzy(zzaev zzaevVar, zzagh zzaghVar, int i) throws IOException {
        zzer zzerVar = this.zzr;
        int iZzd = zzerVar.zzd();
        if (iZzd <= 0) {
            return zzaghVar.zza(zzaevVar, i, false);
        }
        int iMin = Math.min(i, iZzd);
        zzaghVar.zzc(zzerVar, iMin);
        return iMin;
    }

    private final long zzz(long j) throws zzat {
        long j2 = this.zzz;
        if (j2 != -9223372036854775807L) {
            return zzfj.zzt(j, j2, 1000L, RoundingMode.DOWN);
        }
        throw zzat.zzb("Can't scale timecode prior to timecodeScale being set.", null);
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final boolean zza(zzaev zzaevVar) throws IOException {
        return new zzaji().zza(zzaevVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final void zzc(zzaex zzaexVar) {
        if (this.zzk) {
            zzaexVar = new zzamg(zzaexVar, this.zzl);
        }
        this.zzap = zzaexVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final int zzd(zzaev zzaevVar, zzafv zzafvVar) throws IOException {
        int i = 0;
        this.zzT = false;
        while (!this.zzT) {
            if (this.zzaq.zzc(zzaevVar)) {
                long jZzn = zzaevVar.zzn();
                if (this.zzP) {
                    this.zzR = jZzn;
                    zzafvVar.zza = this.zzQ;
                    this.zzP = false;
                    return 1;
                }
                if (this.zzF) {
                    long j = this.zzR;
                    if (j != -1) {
                        zzafvVar.zza = j;
                        this.zzR = -1L;
                        return 1;
                    }
                }
            } else {
                while (true) {
                    SparseArray sparseArray = this.zzi;
                    if (i >= sparseArray.size()) {
                        return -1;
                    }
                    zzajg zzajgVar = (zzajg) sparseArray.valueAt(i);
                    zzajgVar.zzb();
                    zzagi zzagiVar = zzajgVar.zzU;
                    if (zzagiVar != null) {
                        zzagiVar.zzd(zzajgVar.zzY, zzajgVar.zzj);
                    }
                    i++;
                }
            }
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    @CallSuper
    public final void zze(long j, long j2) {
        this.zzS = -9223372036854775807L;
        int i = 0;
        this.zzU = 0;
        this.zzaq.zzb();
        this.zzh.zza();
        zzv();
        this.zzJ = false;
        this.zzK = -9223372036854775807L;
        this.zzL = -1;
        this.zzM = -1L;
        this.zzN = -1L;
        if (!this.zzF) {
            this.zzI.clear();
        }
        while (true) {
            SparseArray sparseArray = this.zzi;
            if (i >= sparseArray.size()) {
                return;
            }
            zzagi zzagiVar = ((zzajg) sparseArray.valueAt(i)).zzU;
            if (zzagiVar != null) {
                zzagiVar.zza();
            }
            i++;
        }
    }

    @CallSuper
    public final void zzh(int i, long j, long j2) throws zzat {
        zzaex zzaexVar = this.zzap;
        zzaexVar.getClass();
        if (i == 160) {
            this.zzae = false;
            this.zzaf = 0L;
            return;
        }
        if (i == 174) {
            zzajg zzajgVar = new zzajg();
            this.zzE = zzajgVar;
            zzajgVar.zza = this.zzC;
            return;
        }
        if (i == 183) {
            if (this.zzF) {
                return;
            }
            zzr(i);
            this.zzL = -1;
            this.zzM = -1L;
            this.zzN = -1L;
            return;
        }
        if (i == 187) {
            if (this.zzF) {
                return;
            }
            zzr(i);
            this.zzK = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            this.zzG = -1;
            this.zzH = -1L;
            return;
        }
        if (i == 20533) {
            zzq(i);
            this.zzE.zzh = true;
            return;
        }
        if (i == 21968) {
            zzq(i);
            this.zzE.zzy = true;
            return;
        }
        if (i == 408125543) {
            long j3 = this.zzy;
            if (j3 != -1 && j3 != j) {
                throw zzat.zzb("Multiple Segment elements not supported", null);
            }
            this.zzy = j;
            this.zzx = j2;
            return;
        }
        if (i == 475249515) {
            if (this.zzF) {
                return;
            }
            this.zzJ = true;
        } else if (i == 524531317 && !this.zzF) {
            if (this.zzj && this.zzQ != -1) {
                this.zzP = true;
            } else {
                zzaexVar.zzw(new zzafx(this.zzB, 0L));
                this.zzF = true;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00de  */
    @CallSuper
    public final void zzi(int i) throws zzat {
        int i2;
        int i3;
        SparseArray sparseArray;
        List list;
        long jZza;
        long jZzb;
        long jZzb2;
        long jZza2;
        int i4 = 0;
        this.zzap.getClass();
        int i5 = 2;
        if (i == 160) {
            if (this.zzU == 2) {
                zzajg zzajgVar = (zzajg) this.zzi.get(this.zzaa);
                zzajgVar.zzb();
                if (this.zzaf > 0 && "A_OPUS".equals(zzajgVar.zzc)) {
                    zzer zzerVar = this.zzv;
                    byte[] bArrArray = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.zzaf).array();
                    zzerVar.zzb(bArrArray, bArrArray.length);
                }
                int i6 = 0;
                for (int i7 = 0; i7 < this.zzY; i7++) {
                    i6 += this.zzZ[i7];
                }
                int i8 = 0;
                while (i8 < this.zzY) {
                    long j = this.zzV + ((long) ((zzajgVar.zzf * i8) / 1000));
                    int i9 = this.zzac;
                    if (i8 == 0) {
                        if (!this.zzae) {
                            i9 |= 1;
                        }
                        i2 = i9;
                        i8 = 0;
                    } else {
                        i2 = i9;
                    }
                    int i10 = this.zzZ[i8];
                    int i11 = i6 - i10;
                    zzs(zzajgVar, j, i2, i10, i11);
                    i8++;
                    i6 = i11;
                }
                this.zzU = 0;
                return;
            }
            return;
        }
        int i12 = 20;
        if (i == 174) {
            zzajg zzajgVar2 = this.zzE;
            zzajgVar2.getClass();
            String str = zzajgVar2.zzc;
            if (str == null) {
                throw zzat.zzb("CodecId is missing in TrackEntry element", null);
            }
            switch (str) {
                case "V_VP8":
                case "V_VP9":
                case "V_AV1":
                case "V_MPEG2":
                case "V_MPEG4/ISO/SP":
                case "V_MPEG4/ISO/ASP":
                case "V_MPEG4/ISO/AP":
                case "V_MPEG4/ISO/AVC":
                case "V_MPEGH/ISO/HEVC":
                case "V_MS/VFW/FOURCC":
                case "V_THEORA":
                case "A_OPUS":
                case "A_VORBIS":
                case "A_AAC":
                case "A_MPEG/L2":
                case "A_MPEG/L3":
                case "A_AC3":
                case "A_EAC3":
                case "A_TRUEHD":
                case "A_DTS":
                case "A_DTS/EXPRESS":
                case "A_DTS/LOSSLESS":
                case "A_FLAC":
                case "A_MS/ACM":
                case "A_PCM/INT/LIT":
                case "A_PCM/INT/BIG":
                case "A_PCM/FLOAT/IEEE":
                case "S_TEXT/UTF8":
                case "S_TEXT/ASS":
                case "S_TEXT/SSA":
                case "S_TEXT/WEBVTT":
                case "S_VOBSUB":
                case "S_HDMV/PGS":
                case "S_DVBSUB":
                    zzajgVar2.zza(zzajgVar2.zzd);
                    zzajgVar2.zzY = this.zzap.zzu(zzajgVar2.zzd, zzajgVar2.zze);
                    this.zzi.put(zzajgVar2.zzd, zzajgVar2);
                    break;
            }
            this.zzE = null;
            return;
        }
        long j2 = -9223372036854775807L;
        if (i == 183) {
            if (this.zzF) {
                return;
            }
            zzr(i);
            if (this.zzK == -9223372036854775807L || (i3 = this.zzL) == -1 || this.zzM == -1) {
                return;
            }
            SparseArray sparseArray2 = this.zzI;
            List arrayList = (List) sparseArray2.get(i3);
            if (arrayList == null) {
                arrayList = new ArrayList();
                sparseArray2.put(this.zzL, arrayList);
            }
            arrayList.add(new zzaje(this.zzK, this.zzy + this.zzM, this.zzN, null));
            return;
        }
        if (i == 19899) {
            int i13 = this.zzG;
            if (i13 != -1) {
                long j3 = this.zzH;
                if (j3 != -1) {
                    if (i13 == 475249515) {
                        this.zzQ = j3;
                        return;
                    }
                    return;
                }
            }
            throw zzat.zzb("Mandatory element SeekID or SeekPosition not found", null);
        }
        if (i == 25152) {
            zzq(i);
            zzajg zzajgVar3 = this.zzE;
            if (zzajgVar3.zzh) {
                if (zzajgVar3.zzj == null) {
                    throw zzat.zzb("Encrypted Track found but ContentEncKeyID was not found", null);
                }
                zzajgVar3.zzl = new zzq(null, new zzp(zzg.zza, null, "video/webm", this.zzE.zzj.zzb));
                return;
            }
            return;
        }
        if (i == 28032) {
            zzq(i);
            zzajg zzajgVar4 = this.zzE;
            if (zzajgVar4.zzh && zzajgVar4.zzi != null) {
                throw zzat.zzb("Combining encryption and compression is not supported", null);
            }
            return;
        }
        if (i == 357149030) {
            if (this.zzz == -9223372036854775807L) {
                this.zzz = 1000000L;
            }
            long j4 = this.zzA;
            if (j4 != -9223372036854775807L) {
                this.zzB = zzz(j4);
                return;
            }
            return;
        }
        if (i == 374648427) {
            SparseArray sparseArray3 = this.zzi;
            if (sparseArray3.size() == 0) {
                throw zzat.zzb("No valid tracks were found", null);
            }
            boolean z = !this.zzj || this.zzQ == -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            for (int i18 = 0; i18 < sparseArray3.size(); i18++) {
                zzajg zzajgVar5 = (zzajg) sparseArray3.valueAt(i18);
                int i19 = zzajgVar5.zze;
                if (i19 == 2) {
                    if (zzajgVar5.zzX) {
                        i14 = zzajgVar5.zzd;
                    }
                    if (i15 == -1) {
                        i15 = zzajgVar5.zzd;
                    }
                } else if (i19 == 1) {
                    if (zzajgVar5.zzX) {
                        i16 = zzajgVar5.zzd;
                    }
                    if (i17 == -1) {
                        i17 = zzajgVar5.zzd;
                    }
                }
                if (z) {
                    zzajgVar5.zzb();
                    if (!zzajgVar5.zzV) {
                        zzagh zzaghVar = zzajgVar5.zzY;
                        zzv zzvVar = zzajgVar5.zzZ;
                        zzvVar.getClass();
                        zzaghVar.zzz(zzvVar);
                    }
                }
            }
            if (i14 != -1) {
                this.zzO = i14;
            } else if (i15 != -1) {
                this.zzO = i15;
            } else if (i16 != -1) {
                this.zzO = i16;
            } else if (i17 != -1) {
                this.zzO = i17;
            } else {
                this.zzO = sparseArray3.size() > 0 ? ((zzajg) sparseArray3.valueAt(0)).zzd : -1;
            }
            if (z) {
                zzB();
                return;
            }
            return;
        }
        if (i != 475249515 || this.zzF) {
            return;
        }
        int i20 = 0;
        while (true) {
            sparseArray = this.zzI;
            if (i20 < sparseArray.size()) {
                if (!((List) sparseArray.valueAt(i20)).isEmpty()) {
                    if (this.zzB != j2) {
                        for (int i21 = 0; i21 < sparseArray.size(); i21++) {
                            Collections.sort((List) sparseArray.valueAt(i21));
                        }
                        this.zzap.zzw(new zzajf(sparseArray, this.zzB, this.zzO, this.zzy, this.zzx));
                        break;
                    }
                    break;
                }
                i20++;
                j2 = -9223372036854775807L;
            }
            this.zzap.zzw(new zzafx(this.zzB, 0L));
            break;
        }
        this.zzF = true;
        this.zzJ = false;
        int i22 = 0;
        while (true) {
            SparseArray sparseArray4 = this.zzi;
            if (i22 >= sparseArray4.size()) {
                zzB();
                return;
            }
            zzajg zzajgVar6 = (zzajg) sparseArray4.valueAt(i22);
            long j5 = this.zzB;
            long j6 = this.zzy;
            long j7 = this.zzx;
            if (zzajgVar6.zze == i5 && (list = (List) sparseArray.get(zzajgVar6.zzd)) != null && !list.isEmpty()) {
                if (list.isEmpty()) {
                    jZza = -9223372036854775807L;
                } else {
                    int iMin = Math.min(list.size(), i12);
                    double d = 0.0d;
                    int i23 = i4;
                    int i24 = -1;
                    while (i23 < iMin) {
                        zzaje zzajeVar = (zzaje) list.get(i23);
                        if (zzajeVar.zza() > 10000000) {
                            break;
                        }
                        int i25 = i23 + 1;
                        if (i23 < list.size() - 1) {
                            zzaje zzajeVar2 = (zzaje) list.get(i25);
                            jZzb = zzajeVar2.zzb() + zzajeVar2.zzc();
                            jZzb2 = zzajeVar.zzb() + zzajeVar.zzc();
                            jZza2 = zzajeVar2.zza() - zzajeVar.zza();
                        } else {
                            jZzb = j6 + j7;
                            jZzb2 = zzajeVar.zzb() + zzajeVar.zzc();
                            jZza2 = j5 - zzajeVar.zza();
                        }
                        long j8 = jZzb - jZzb2;
                        int i26 = i23;
                        long j9 = jZza2;
                        long j10 = j5;
                        if (j9 > 0) {
                            double d2 = j8 / j9;
                            if (d2 > d) {
                                d = d2;
                                i24 = i26;
                            }
                        }
                        i23 = i25;
                        j5 = j10;
                    }
                    if (i24 == -1) {
                        jZza = -9223372036854775807L;
                    } else {
                        jZza = ((zzaje) list.get(i24)).zza();
                    }
                }
                if (jZza != -9223372036854775807L) {
                    zzv zzvVar2 = zzajgVar6.zzZ;
                    zzvVar2.getClass();
                    zzap zzapVar = zzvVar2.zzl;
                    zzahx zzahxVar = new zzahx(jZza);
                    zzap zzapVar2 = zzapVar == null ? new zzap(-9223372036854775807L, zzahxVar) : zzapVar.zzg(zzahxVar);
                    zzt zztVarZza = zzajgVar6.zzZ.zza();
                    zztVarZza.zzk(zzapVar2);
                    zzajgVar6.zzZ = zztVarZza.zzM();
                }
            }
            if (!zzajgVar6.zzV) {
                zzajgVar6.zzb();
                zzagh zzaghVar2 = zzajgVar6.zzY;
                zzv zzvVar3 = zzajgVar6.zzZ;
                zzvVar3.getClass();
                zzaghVar2.zzz(zzvVar3);
            }
            i22++;
            i5 = 2;
            i4 = 0;
            i12 = 20;
        }
    }

    @CallSuper
    public final void zzj(int i, long j) throws zzat {
        boolean z;
        if (i == 240) {
            if (this.zzF) {
                return;
            }
            zzr(i);
            if (this.zzN == -1) {
                this.zzN = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (this.zzF) {
                return;
            }
            zzr(i);
            if (this.zzM == -1) {
                this.zzM = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j == 0) {
                return;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 35);
            sb.append("ContentEncodingOrder ");
            sb.append(j);
            sb.append(" not supported");
            throw zzat.zzb(sb.toString(), null);
        }
        if (i == 20530) {
            if (j == 1) {
                return;
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(j).length() + 35);
            sb2.append("ContentEncodingScope ");
            sb2.append(j);
            sb2.append(" not supported");
            throw zzat.zzb(sb2.toString(), null);
        }
        switch (i) {
            case 131:
                int i2 = (int) j;
                if (i2 == 1) {
                    zzq(i);
                    this.zzE.zze = 2;
                    return;
                }
                if (i2 == 2) {
                    zzq(i);
                    this.zzE.zze = 1;
                    return;
                } else if (i2 == 17) {
                    zzq(i);
                    this.zzE.zze = 3;
                    return;
                } else if (i2 != 33) {
                    zzq(i);
                    this.zzE.zze = -1;
                    return;
                } else {
                    zzq(i);
                    this.zzE.zze = 5;
                    return;
                }
            case 136:
                z = j == 1;
                zzq(i);
                this.zzE.zzX = z;
                return;
            case 155:
                this.zzW = zzz(j);
                return;
            case 159:
                zzq(i);
                this.zzE.zzP = (int) j;
                return;
            case 176:
                zzq(i);
                this.zzE.zzm = (int) j;
                return;
            case 179:
                if (this.zzF) {
                    return;
                }
                zzr(i);
                this.zzK = zzz(j);
                return;
            case 186:
                zzq(i);
                this.zzE.zzn = (int) j;
                return;
            case 215:
                zzq(i);
                this.zzE.zzd = (int) j;
                return;
            case 231:
                this.zzS = zzz(j);
                return;
            case 238:
                this.zzad = (int) j;
                return;
            case 247:
                if (this.zzF) {
                    return;
                }
                zzr(i);
                this.zzL = (int) j;
                return;
            case 251:
                this.zzae = true;
                return;
            case 16871:
                zzq(i);
                this.zzE.zzd((int) j);
                return;
            case 16980:
                if (j == 3) {
                    return;
                }
                StringBuilder sb3 = new StringBuilder(String.valueOf(j).length() + 30);
                sb3.append("ContentCompAlgo ");
                sb3.append(j);
                sb3.append(" not supported");
                throw zzat.zzb(sb3.toString(), null);
            case 17029:
                if (j < 1 || j > 2) {
                    StringBuilder sb4 = new StringBuilder(String.valueOf(j).length() + 33);
                    sb4.append("DocTypeReadVersion ");
                    sb4.append(j);
                    sb4.append(" not supported");
                    throw zzat.zzb(sb4.toString(), null);
                }
                return;
            case 17143:
                if (j == 1) {
                    return;
                }
                StringBuilder sb5 = new StringBuilder(String.valueOf(j).length() + 30);
                sb5.append("EBMLReadVersion ");
                sb5.append(j);
                sb5.append(" not supported");
                throw zzat.zzb(sb5.toString(), null);
            case 18401:
                if (j == 5) {
                    return;
                }
                StringBuilder sb6 = new StringBuilder(String.valueOf(j).length() + 29);
                sb6.append("ContentEncAlgo ");
                sb6.append(j);
                sb6.append(" not supported");
                throw zzat.zzb(sb6.toString(), null);
            case 18408:
                if (j == 1) {
                    return;
                }
                StringBuilder sb7 = new StringBuilder(String.valueOf(j).length() + 36);
                sb7.append("AESSettingsCipherMode ");
                sb7.append(j);
                sb7.append(" not supported");
                throw zzat.zzb(sb7.toString(), null);
            case 21420:
                this.zzH = j + this.zzy;
                return;
            case 21432:
                int i3 = (int) j;
                zzq(i);
                if (i3 == 0) {
                    this.zzE.zzx = 0;
                    return;
                }
                if (i3 == 1) {
                    this.zzE.zzx = 2;
                    return;
                } else if (i3 == 3) {
                    this.zzE.zzx = 1;
                    return;
                } else {
                    if (i3 != 15) {
                        return;
                    }
                    this.zzE.zzx = 3;
                    return;
                }
            case 21680:
                zzq(i);
                this.zzE.zzp = (int) j;
                return;
            case 21682:
                zzq(i);
                this.zzE.zzr = (int) j;
                return;
            case 21690:
                zzq(i);
                this.zzE.zzq = (int) j;
                return;
            case 21930:
                z = j == 1;
                zzq(i);
                this.zzE.zzW = z;
                return;
            case 21938:
                zzq(i);
                zzajg zzajgVar = this.zzE;
                zzajgVar.zzy = true;
                zzajgVar.zzo = (int) j;
                return;
            case 21998:
                zzq(i);
                this.zzE.zzg = (int) j;
                return;
            case 22186:
                zzq(i);
                this.zzE.zzS = j;
                return;
            case 22203:
                zzq(i);
                this.zzE.zzT = j;
                return;
            case 25188:
                zzq(i);
                this.zzE.zzQ = (int) j;
                return;
            case 30114:
                this.zzaf = j;
                return;
            case 30321:
                int i4 = (int) j;
                zzq(i);
                if (i4 == 0) {
                    this.zzE.zzs = 0;
                    return;
                }
                if (i4 == 1) {
                    this.zzE.zzs = 1;
                    return;
                } else if (i4 == 2) {
                    this.zzE.zzs = 2;
                    return;
                } else {
                    if (i4 != 3) {
                        return;
                    }
                    this.zzE.zzs = 3;
                    return;
                }
            case 2352003:
                zzq(i);
                this.zzE.zzf = (int) j;
                return;
            case 2807729:
                this.zzz = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        int i5 = (int) j;
                        zzq(i);
                        if (i5 == 1) {
                            this.zzE.zzB = 2;
                            return;
                        } else {
                            if (i5 != 2) {
                                return;
                            }
                            this.zzE.zzB = 1;
                            return;
                        }
                    case 21946:
                        zzq(i);
                        int iZzc = zzi.zzc((int) j);
                        if (iZzc != -1) {
                            this.zzE.zzA = iZzc;
                            return;
                        }
                        return;
                    case 21947:
                        zzq(i);
                        this.zzE.zzy = true;
                        int iZzb = zzi.zzb((int) j);
                        if (iZzb != -1) {
                            this.zzE.zzz = iZzb;
                            return;
                        }
                        return;
                    case 21948:
                        zzq(i);
                        this.zzE.zzC = (int) j;
                        return;
                    case 21949:
                        zzq(i);
                        this.zzE.zzD = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    @CallSuper
    public final void zzk(int i, double d) throws zzat {
        if (i == 181) {
            zzq(i);
            this.zzE.zzR = (int) d;
            return;
        }
        if (i == 17545) {
            this.zzA = (long) d;
            return;
        }
        switch (i) {
            case 21969:
                zzq(i);
                this.zzE.zzE = (float) d;
                break;
            case 21970:
                zzq(i);
                this.zzE.zzF = (float) d;
                break;
            case 21971:
                zzq(i);
                this.zzE.zzG = (float) d;
                break;
            case 21972:
                zzq(i);
                this.zzE.zzH = (float) d;
                break;
            case 21973:
                zzq(i);
                this.zzE.zzI = (float) d;
                break;
            case 21974:
                zzq(i);
                this.zzE.zzJ = (float) d;
                break;
            case 21975:
                zzq(i);
                this.zzE.zzK = (float) d;
                break;
            case 21976:
                zzq(i);
                this.zzE.zzL = (float) d;
                break;
            case 21977:
                zzq(i);
                this.zzE.zzM = (float) d;
                break;
            case 21978:
                zzq(i);
                this.zzE.zzN = (float) d;
                break;
            default:
                switch (i) {
                    case 30323:
                        zzq(i);
                        this.zzE.zzt = (float) d;
                        break;
                    case 30324:
                        zzq(i);
                        this.zzE.zzu = (float) d;
                        break;
                    case 30325:
                        zzq(i);
                        this.zzE.zzv = (float) d;
                        break;
                }
                break;
        }
    }

    @CallSuper
    public final void zzl(int i, String str) throws zzat {
        if (i == 134) {
            zzq(i);
            this.zzE.zzc = str;
            return;
        }
        if (i != 17026) {
            if (i == 21358) {
                zzq(i);
                this.zzE.zzb = str;
                return;
            } else {
                if (i != 2274716) {
                    return;
                }
                zzq(i);
                this.zzE.zze(str);
                return;
            }
        }
        if ("webm".equals(str) || "matroska".equals(str)) {
            this.zzC = Objects.equals(str, "webm");
            return;
        }
        StringBuilder sb = new StringBuilder(str.length() + 22);
        sb.append("DocType ");
        sb.append(str);
        sb.append(" not supported");
        throw zzat.zzb(sb.toString(), null);
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0295  */
    /* JADX WARN: Code duplicated, block: B:113:0x0299  */
    /* JADX WARN: Code duplicated, block: B:115:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:117:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:119:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:120:0x02af  */
    @CallSuper
    public final void zzm(int i, int i2, zzaev zzaevVar) throws IOException {
        zzajg zzajgVar;
        int i3;
        zzajg zzajgVar2;
        zzajg zzajgVar3;
        long j;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9 = i;
        int i10 = 1;
        int i11 = 0;
        if (i9 != 161 && i9 != 163) {
            if (i9 == 165) {
                if (this.zzU != 2) {
                    return;
                }
                zzajg zzajgVar4 = (zzajg) this.zzi.get(this.zzaa);
                if (this.zzad != 4 || !"V_VP9".equals(zzajgVar4.zzc)) {
                    zzaevVar.zzf(i2);
                    return;
                }
                zzer zzerVar = this.zzv;
                zzerVar.zza(i2);
                zzaevVar.zzc(zzerVar.zzi(), 0, i2);
                return;
            }
            if (i9 == 16877) {
                zzq(i);
                zzajg zzajgVar5 = this.zzE;
                if (zzajgVar5.zzc() != 1685485123 && zzajgVar5.zzc() != 1685480259) {
                    zzaevVar.zzf(i2);
                    return;
                }
                byte[] bArr = new byte[i2];
                zzajgVar5.zzO = bArr;
                zzaevVar.zzc(bArr, 0, i2);
                return;
            }
            if (i9 == 16981) {
                zzq(i);
                byte[] bArr2 = new byte[i2];
                this.zzE.zzi = bArr2;
                zzaevVar.zzc(bArr2, 0, i2);
                return;
            }
            if (i9 == 18402) {
                byte[] bArr3 = new byte[i2];
                zzaevVar.zzc(bArr3, 0, i2);
                zzq(i);
                this.zzE.zzj = new zzagg(1, bArr3, 0, 0);
                return;
            }
            if (i9 == 21419) {
                zzer zzerVar2 = this.zzq;
                Arrays.fill(zzerVar2.zzi(), (byte) 0);
                zzaevVar.zzc(zzerVar2.zzi(), 4 - i2, i2);
                zzerVar2.zzh(0);
                this.zzG = (int) zzerVar2.zzz();
                return;
            }
            if (i9 == 25506) {
                zzq(i);
                byte[] bArr4 = new byte[i2];
                this.zzE.zzk = bArr4;
                zzaevVar.zzc(bArr4, 0, i2);
                return;
            }
            if (i9 != 30322) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 15);
                sb.append("Unexpected id: ");
                sb.append(i9);
                throw zzat.zzb(sb.toString(), null);
            }
            zzq(i);
            byte[] bArr5 = new byte[i2];
            this.zzE.zzw = bArr5;
            zzaevVar.zzc(bArr5, 0, i2);
            return;
        }
        int i12 = 8;
        if (this.zzU == 0) {
            zzajj zzajjVar = this.zzh;
            this.zzaa = (int) zzajjVar.zzb(zzaevVar, false, true, 8);
            this.zzab = zzajjVar.zzc();
            this.zzW = -9223372036854775807L;
            this.zzU = 1;
            this.zzo.zza(0);
        }
        zzajg zzajgVar6 = (zzajg) this.zzi.get(this.zzaa);
        if (zzajgVar6 == null) {
            zzaevVar.zzf(i2 - this.zzab);
            this.zzU = 0;
            return;
        }
        zzajgVar6.zzb();
        if (this.zzU == 1) {
            zzt(zzaevVar, 3);
            zzer zzerVar3 = this.zzo;
            int i13 = (zzerVar3.zzi()[2] & 6) >> 1;
            if (i13 == 0) {
                this.zzY = 1;
                int[] iArrZzA = zzA(this.zzZ, 1);
                this.zzZ = iArrZzA;
                iArrZzA[0] = (i2 - this.zzab) - 3;
            } else {
                zzt(zzaevVar, 4);
                int i14 = (zzerVar3.zzi()[3] & 255) + 1;
                this.zzY = i14;
                int[] iArrZzA2 = zzA(this.zzZ, i14);
                this.zzZ = iArrZzA2;
                if (i13 == 2) {
                    int i15 = (i2 - this.zzab) - 4;
                    int i16 = this.zzY;
                    Arrays.fill(iArrZzA2, 0, i16, i15 / i16);
                } else {
                    if (i13 == 1) {
                        int i17 = 0;
                        int i18 = 0;
                        int i19 = 4;
                        while (true) {
                            i4 = this.zzY - 1;
                            if (i17 >= i4) {
                                break;
                            }
                            this.zzZ[i17] = 0;
                            while (true) {
                                i5 = i19 + 1;
                                zzt(zzaevVar, i5);
                                int i20 = zzerVar3.zzi()[i19] & 255;
                                int[] iArr = this.zzZ;
                                i6 = iArr[i17] + i20;
                                iArr[i17] = i6;
                                if (i20 != 255) {
                                    break;
                                } else {
                                    i19 = i5;
                                }
                            }
                            i18 += i6;
                            i17++;
                            i19 = i5;
                        }
                        this.zzZ[i4] = ((i2 - this.zzab) - i19) - i18;
                    } else {
                        if (i13 != 3) {
                            throw zzat.zzb("Unexpected lacing value: 2", null);
                        }
                        int i21 = 0;
                        int i22 = 0;
                        int i23 = 4;
                        while (true) {
                            int i24 = this.zzY - 1;
                            if (i21 >= i24) {
                                zzajgVar2 = zzajgVar6;
                                this.zzZ[i24] = ((i2 - this.zzab) - i23) - i22;
                                break;
                            }
                            this.zzZ[i21] = i11;
                            int i25 = i23 + 1;
                            zzt(zzaevVar, i25);
                            if (zzerVar3.zzi()[i23] == 0) {
                                throw zzat.zzb("No valid varint length mask found", null);
                            }
                            int i26 = i11;
                            while (true) {
                                if (i26 >= i12) {
                                    zzajgVar3 = zzajgVar6;
                                    j = 0;
                                    break;
                                }
                                int i27 = i10 << (7 - i26);
                                if ((zzerVar3.zzi()[i23] & i27) != 0) {
                                    i25 += i26;
                                    zzt(zzaevVar, i25);
                                    j = zzerVar3.zzi()[i23] & 255 & (~i27);
                                    int i28 = i23 + 1;
                                    while (i28 < i25) {
                                        j = (j << i12) | ((long) (zzerVar3.zzi()[i28] & 255));
                                        i28++;
                                        zzajgVar6 = zzajgVar6;
                                        i12 = 8;
                                    }
                                    zzajgVar3 = zzajgVar6;
                                    if (i21 <= 0) {
                                        break;
                                    }
                                    j -= (1 << ((i26 * 7) + 6)) - 1;
                                    break;
                                }
                                i26++;
                                i10 = 1;
                                i12 = 8;
                            }
                            i23 = i25;
                            if (j < -2147483648L || j > 2147483647L) {
                                throw zzat.zzb("EBML lacing sample size out of range.", null);
                            }
                            int[] iArr2 = this.zzZ;
                            int i29 = (int) j;
                            if (i21 != 0) {
                                i29 += iArr2[i21 - 1];
                            }
                            iArr2[i21] = i29;
                            i22 += i29;
                            i21++;
                            zzajgVar6 = zzajgVar3;
                            i10 = 1;
                            i11 = 0;
                            i12 = 8;
                        }
                    }
                    this.zzV = this.zzS + zzz((zzerVar3.zzi()[0] << 8) | (zzerVar3.zzi()[1] & 255));
                    zzajgVar = zzajgVar2;
                    if (zzajgVar.zze != 1) {
                        if (i9 == 163) {
                            i7 = 2;
                            if ((zzerVar3.zzi()[2] & 128) == 128) {
                                i9 = 163;
                            } else {
                                i9 = 163;
                            }
                        } else {
                            i7 = 2;
                        }
                        i8 = 0;
                        this.zzac = i8;
                        this.zzU = i7;
                        this.zzX = 0;
                        i3 = 163;
                    } else {
                        i7 = 2;
                    }
                    i8 = 1;
                    this.zzac = i8;
                    this.zzU = i7;
                    this.zzX = 0;
                    i3 = 163;
                }
            }
            zzajgVar2 = zzajgVar6;
            this.zzV = this.zzS + zzz((zzerVar3.zzi()[0] << 8) | (zzerVar3.zzi()[1] & 255));
            zzajgVar = zzajgVar2;
            if (zzajgVar.zze != 1) {
                if (i9 == 163) {
                    i7 = 2;
                    if ((zzerVar3.zzi()[2] & 128) == 128) {
                        i9 = 163;
                    } else {
                        i9 = 163;
                    }
                } else {
                    i7 = 2;
                }
                i8 = 0;
                this.zzac = i8;
                this.zzU = i7;
                this.zzX = 0;
                i3 = 163;
            } else {
                i7 = 2;
            }
            i8 = 1;
            this.zzac = i8;
            this.zzU = i7;
            this.zzX = 0;
            i3 = 163;
        } else {
            zzajgVar = zzajgVar6;
            i3 = 163;
        }
        if (i9 == i3) {
            while (true) {
                int i30 = this.zzX;
                if (i30 >= this.zzY) {
                    this.zzU = 0;
                    return;
                }
                zzs(zzajgVar, ((long) ((this.zzX * zzajgVar.zzf) / 1000)) + this.zzV, this.zzac, zzu(zzaevVar, zzajgVar, this.zzZ[i30], false), 0);
                this.zzX++;
            }
        } else {
            while (true) {
                int i31 = this.zzX;
                if (i31 >= this.zzY) {
                    return;
                }
                int[] iArr3 = this.zzZ;
                iArr3[i31] = zzu(zzaevVar, zzajgVar, iArr3[i31], true);
                this.zzX++;
            }
        }
    }

    public zzajh(zzaja zzajaVar, int i, zzamd zzamdVar) {
        this.zzy = -1L;
        this.zzz = -9223372036854775807L;
        this.zzA = -9223372036854775807L;
        this.zzB = -9223372036854775807L;
        this.zzK = -9223372036854775807L;
        this.zzL = -1;
        this.zzM = -1L;
        this.zzN = -1L;
        this.zzO = -1;
        this.zzQ = -1L;
        this.zzR = -1L;
        this.zzS = -9223372036854775807L;
        this.zzaq = zzajaVar;
        zzajaVar.zza(new zzajc(this, null));
        this.zzl = zzamdVar;
        this.zzI = new SparseArray();
        this.zzj = 1 == ((i & 1) ^ 1);
        this.zzk = (i & 2) == 0;
        this.zzh = new zzajj();
        this.zzi = new SparseArray();
        this.zzo = new zzer(4);
        this.zzp = new zzer(ByteBuffer.allocate(4).putInt(-1).array());
        this.zzq = new zzer(4);
        this.zzm = new zzer(zzgm.zza);
        this.zzn = new zzer(4);
        this.zzr = new zzer();
        this.zzs = new zzer();
        this.zzt = new zzer(8);
        this.zzu = new zzer();
        this.zzv = new zzer();
        this.zzZ = new int[1];
        this.zzD = true;
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final void zzf() {
    }

    public zzajh(zzamd zzamdVar, int i) {
        this(new zzaja(), 0, zzamdVar);
    }
}
