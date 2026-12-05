package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import android.view.accessibility.CaptioningManager;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Api;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzaaa extends zzaag implements zzmm {
    public static final /* synthetic */ int zzb = 0;
    private static final zzgvz zzc = zzgvz.zzc(zzzg.zza);

    @Nullable
    public final Context zza;
    private final Object zzd;

    @GuardedBy("lock")
    private zzzl zze;

    @Nullable
    @GuardedBy("lock")
    private Thread zzf;

    @Nullable
    private zzzp zzg;
    private zzd zzh;
    private Boolean zzi;
    private final zzyt zzj;

    public zzaaa(Context context) {
        zzyt zzytVar = new zzyt();
        zzzl zzzlVar = zzzl.zzJ;
        this.zzd = new Object();
        byte[] bArr = null;
        this.zza = context != null ? context.getApplicationContext() : null;
        this.zzj = zzytVar;
        if (zzzlVar != null) {
            this.zze = zzzlVar;
        } else {
            zzzk zzzkVar = new zzzk(zzzlVar, bArr);
            zzzkVar.zzx((zzbl) zzzlVar);
            this.zze = new zzzl(zzzkVar, bArr);
        }
        this.zzh = zzd.zza;
        if (this.zze.zzU && context == null) {
            zzee.zzc("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    @Nullable
    public static String zzi(@Nullable String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    public static int zzj(zzv zzvVar, @Nullable String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(zzvVar.zzd)) {
            return 4;
        }
        String strZzi = zzi(str);
        String strZzi2 = zzi(zzvVar.zzd);
        if (strZzi2 == null || strZzi == null) {
            return (z && strZzi2 == null) ? 1 : 0;
        }
        if (strZzi2.startsWith(strZzi) || strZzi.startsWith(strZzi2)) {
            return 3;
        }
        String str2 = zzfj.zza;
        return strZzi2.split("-", 2)[0].equals(strZzi.split("-", 2)[0]) ? 2 : 0;
    }

    public static /* synthetic */ int zzm(int i, int i2) {
        return (i == 0 || i != i2) ? Integer.bitCount(i & i2) : Api.BaseClientBuilder.API_PRIORITY_OTHER;
    }

    public static /* synthetic */ int zzn(zzv zzvVar, zzguf zzgufVar) {
        for (int i = 0; i < zzgufVar.size(); i++) {
            int i2 = 0;
            while (true) {
                List list = zzvVar.zzc;
                if (i2 < list.size()) {
                    if (((zzx) list.get(i2)).zzb.equals(zzgufVar.get(i))) {
                        return i;
                    }
                    i2++;
                }
            }
        }
        return Api.BaseClientBuilder.API_PRIORITY_OTHER;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzu, reason: merged with bridge method [inline-methods] */
    public final void zzl() {
        boolean z;
        zzzp zzzpVar;
        synchronized (this.zzd) {
            try {
                z = false;
                if (this.zze.zzU && Build.VERSION.SDK_INT >= 32 && (zzzpVar = this.zzg) != null && zzzpVar.zza()) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            zzs();
        }
    }

    private static void zzv(zzyn zzynVar, zzbl zzblVar, Map map) {
        for (int i = 0; i < zzynVar.zzb; i++) {
            if (((zzbh) zzblVar.zzH.get(zzynVar.zza(i))) != null) {
                throw null;
            }
        }
    }

    @Nullable
    private static final Pair zzw(int i, zzaaf zzaafVar, int[][][] iArr, zzzr zzzrVar, Comparator comparator) {
        RandomAccess randomAccessZzj;
        boolean z;
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 2; i2++) {
            if (i == zzaafVar.zza(i2)) {
                zzyn zzynVarZzb = zzaafVar.zzb(i2);
                for (int i3 = 0; i3 < zzynVarZzb.zzb; i3++) {
                    zzbg zzbgVarZza = zzynVarZzb.zza(i3);
                    List listZza = zzzrVar.zza(i2, zzbgVarZza, iArr[i2][i3]);
                    int i4 = zzbgVarZza.zza;
                    boolean[] zArr = new boolean[i4];
                    int i5 = 0;
                    while (i5 < i4) {
                        int i6 = i5 + 1;
                        zzzs zzzsVar = (zzzs) listZza.get(i5);
                        int iZza = zzzsVar.zza();
                        if (!zArr[i5] && iZza != 0) {
                            if (iZza == 1) {
                                randomAccessZzj = zzguf.zzj(zzzsVar);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(zzzsVar);
                                for (int i7 = i6; i7 < i4; i7++) {
                                    zzzs zzzsVar2 = (zzzs) listZza.get(i7);
                                    if (zzzsVar2.zza() == 2 && zzzsVar.zzc(zzzsVar2)) {
                                        arrayList2.add(zzzsVar2);
                                        z = true;
                                        zArr[i7] = true;
                                    } else {
                                        z = true;
                                    }
                                }
                                randomAccessZzj = arrayList2;
                            }
                            arrayList.add(randomAccessZzj);
                        }
                        i5 = i6;
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i8 = 0; i8 < list.size(); i8++) {
            iArr2[i8] = ((zzzs) list.get(i8)).zzc;
        }
        zzzs zzzsVar3 = (zzzs) list.get(0);
        return Pair.create(new zzaab(zzzsVar3.zzb, iArr2, 0), Integer.valueOf(zzzsVar3.zza));
    }

    @Override // com.google.android.gms.internal.ads.zzmm
    public final void zza(zzml zzmlVar) {
        synchronized (this.zzd) {
            boolean z = this.zze.zzY;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaaj
    public final void zzb() {
        zzzp zzzpVar;
        synchronized (this.zzd) {
            try {
                Thread thread = this.zzf;
                if (thread != null) {
                    zzgrc.zzj(thread == Thread.currentThread(), "DefaultTrackSelector is accessed on the wrong thread.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (Build.VERSION.SDK_INT >= 32 && (zzzpVar = this.zzg) != null) {
            zzzpVar.zze();
            this.zzg = null;
        }
        super.zzb();
    }

    public final zzzl zzc() {
        zzzl zzzlVar;
        synchronized (this.zzd) {
            zzzlVar = this.zze;
        }
        return zzzlVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaaj
    public final boolean zzd() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzaaj
    public final void zze(zzd zzdVar) {
        if (this.zzh.equals(zzdVar)) {
            return;
        }
        this.zzh = zzdVar;
        zzl();
    }

    public final void zzf(zzzk zzzkVar) {
        boolean zEquals;
        zzzl zzzlVar = new zzzl(zzzkVar, null);
        synchronized (this.zzd) {
            zEquals = this.zze.equals(zzzlVar);
            this.zze = zzzlVar;
        }
        if (zEquals) {
            return;
        }
        if (zzzlVar.zzU && this.zza == null) {
            zzee.zzc("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        zzs();
    }

    @Override // com.google.android.gms.internal.ads.zzaag
    public final Pair zzh(zzaaf zzaafVar, int[][][] iArr, final int[] iArr2, zzwk zzwkVar, zzbf zzbfVar) throws zziw {
        final zzzl zzzlVar;
        final boolean z;
        final String str;
        final String languageTag;
        int i;
        Context context;
        CaptioningManager captioningManager;
        Locale locale;
        Context context2;
        Context context3;
        int i2 = 1;
        synchronized (this.zzd) {
            this.zzf = Thread.currentThread();
            zzzlVar = this.zze;
        }
        if (this.zzi == null && (context3 = this.zza) != null) {
            this.zzi = Boolean.valueOf(zzfj.zzM(context3));
        }
        if (zzzlVar.zzU && Build.VERSION.SDK_INT >= 32 && this.zzg == null) {
            this.zzg = new zzzp(this.zza, this, this.zzi);
        }
        int i3 = 2;
        zzaab[] zzaabVarArr = new zzaab[2];
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i5 >= 2) {
                z = false;
                break;
            }
            if (zzaafVar.zza(i5) == 2 && zzaafVar.zzb(i5).zzb > 0) {
                z = true;
                break;
            }
            i5++;
        }
        Pair pairZzw = zzw(1, zzaafVar, iArr, new zzzr() { // from class: com.google.android.gms.internal.ads.zzzc
            @Override // com.google.android.gms.internal.ads.zzzr
            public final /* synthetic */ List zza(int i6, zzbg zzbgVar, int[] iArr3) {
                zzzc zzzcVar = this;
                final zzaaa zzaaaVar = zzzcVar.zza;
                final zzzl zzzlVar2 = zzzlVar;
                zzgrd zzgrdVar = new zzgrd() { // from class: com.google.android.gms.internal.ads.zzzf
                    @Override // com.google.android.gms.internal.ads.zzgrd
                    public final /* synthetic */ boolean zza(Object obj) {
                        return zzaaaVar.zzk(zzzlVar2, (zzv) obj);
                    }
                };
                int i7 = iArr2[i6];
                int i8 = zzguf.zzd;
                zzguc zzgucVar = new zzguc();
                int i9 = 0;
                while (i9 < zzbgVar.zza) {
                    zzgucVar.zzf(new zzyx(i6, zzbgVar, i9, zzzlVar2, iArr3[i9], z, zzgrdVar, i7));
                    i9++;
                    zzzcVar = this;
                }
                return zzgucVar.zzi();
            }
        }, zzyy.zza);
        if (pairZzw != null) {
            zzaabVarArr[((Integer) pairZzw.second).intValue()] = (zzaab) pairZzw.first;
        }
        if (pairZzw == null) {
            str = null;
        } else {
            Object obj = pairZzw.first;
            str = ((zzaab) obj).zza.zza(((zzaab) obj).zzb[0]).zzd;
        }
        int i6 = zzzlVar.zzw.zzb;
        final Point pointZzO = (!zzzlVar.zzk || (context2 = this.zza) == null) ? null : zzfj.zzO(context2);
        Pair pairZzw2 = zzw(2, zzaafVar, iArr, new zzzr() { // from class: com.google.android.gms.internal.ads.zzzh
            /* JADX WARN: Code duplicated, block: B:29:0x004c  */
            @Override // com.google.android.gms.internal.ads.zzzr
            public final /* synthetic */ List zza(int i7, zzbg zzbgVar, int[] iArr3) {
                int i8;
                int i9;
                int i10;
                int i11;
                Point point;
                int i12 = zzaaa.zzb;
                Point point2 = pointZzO;
                int i13 = iArr2[i7];
                zzzl zzzlVar2 = zzzlVar;
                int i14 = point2 != null ? point2.x : zzzlVar2.zzi;
                int i15 = point2 != null ? point2.y : zzzlVar2.zzj;
                boolean z2 = zzzlVar2.zzl;
                int i16 = -1;
                if (i14 == Integer.MAX_VALUE) {
                    i8 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
                } else if (i15 == Integer.MAX_VALUE) {
                    i8 = Integer.MAX_VALUE;
                } else {
                    int i17 = Integer.MAX_VALUE;
                    for (int i18 = 0; i18 < zzbgVar.zza; i18++) {
                        zzv zzvVarZza = zzbgVar.zza(i18);
                        int i19 = zzvVarZza.zzv;
                        if (i19 > 0 && (i9 = zzvVarZza.zzw) > 0) {
                            if (!z2) {
                                i10 = i15;
                                i11 = i14;
                            } else if ((i19 > i9) != (i14 > i15)) {
                                i11 = i15;
                                i10 = i14;
                            } else {
                                i10 = i15;
                                i11 = i14;
                            }
                            int i20 = i19 * i10;
                            int i21 = i9 * i11;
                            if (i20 >= i21) {
                                String str2 = zzfj.zza;
                                point = new Point(i11, ((i21 + i19) - 1) / i19);
                            } else {
                                String str3 = zzfj.zza;
                                point = new Point(((i20 + i9) - 1) / i9, i10);
                            }
                            int i22 = i19 * i9;
                            if (i19 >= ((int) (point.x * 0.98f)) && i9 >= ((int) (point.y * 0.98f)) && i22 < i17) {
                                i17 = i22;
                            }
                        }
                    }
                    i8 = i17;
                }
                int i23 = zzguf.zzd;
                zzguc zzgucVar = new zzguc();
                int i24 = 0;
                while (i24 < zzbgVar.zza) {
                    int iZzc = zzbgVar.zza(i24).zzc();
                    zzgucVar.zzf(new zzzz(i7, zzbgVar, i24, zzzlVar2, iArr3[i24], str, i13, i8 == Integer.MAX_VALUE || (iZzc != i16 && iZzc <= i8)));
                    i24++;
                    i16 = -1;
                }
                return zzgucVar.zzi();
            }
        }, zzzb.zza);
        int i7 = 4;
        Pair pairZzw3 = pairZzw2 == null ? zzw(4, zzaafVar, iArr, new zzzr() { // from class: com.google.android.gms.internal.ads.zzze
            @Override // com.google.android.gms.internal.ads.zzzr
            public final /* synthetic */ List zza(int i8, zzbg zzbgVar, int[] iArr3) {
                int i9 = zzaaa.zzb;
                int i10 = zzguf.zzd;
                zzguc zzgucVar = new zzguc();
                for (int i11 = 0; i11 < zzbgVar.zza; i11++) {
                    zzgucVar.zzf(new zzzi(i8, zzbgVar, i11, zzzlVar, iArr3[i11]));
                }
                return zzgucVar.zzi();
            }
        }, zzyz.zza) : null;
        if (pairZzw3 != null) {
            zzaabVarArr[((Integer) pairZzw3.second).intValue()] = (zzaab) pairZzw3.first;
        } else if (pairZzw2 != null) {
            zzaabVarArr[((Integer) pairZzw2.second).intValue()] = (zzaab) pairZzw2.first;
        }
        if (!zzzlVar.zzB || (context = this.zza) == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
            languageTag = null;
        } else {
            String str2 = zzfj.zza;
            languageTag = locale.toLanguageTag();
        }
        int i8 = 3;
        Pair pairZzw4 = zzw(3, zzaafVar, iArr, new zzzr() { // from class: com.google.android.gms.internal.ads.zzzd
            @Override // com.google.android.gms.internal.ads.zzzr
            public final /* synthetic */ List zza(int i9, zzbg zzbgVar, int[] iArr3) {
                int i10 = zzaaa.zzb;
                int i11 = zzguf.zzd;
                zzguc zzgucVar = new zzguc();
                for (int i12 = 0; i12 < zzbgVar.zza; i12++) {
                    String str3 = languageTag;
                    int i13 = i12;
                    zzgucVar.zzf(new zzzq(i9, zzbgVar, i13, zzzlVar, iArr3[i12], str, str3));
                }
                return zzgucVar.zzi();
            }
        }, zzza.zza);
        if (pairZzw4 != null) {
            zzaabVarArr[((Integer) pairZzw4.second).intValue()] = (zzaab) pairZzw4.first;
        }
        int i9 = 0;
        while (i9 < i3) {
            int iZza = zzaafVar.zza(i9);
            if (iZza != i3 && iZza != i2 && iZza != i8 && iZza != i7) {
                zzyn zzynVarZzb = zzaafVar.zzb(i9);
                int[][] iArr3 = iArr[i9];
                int i10 = i4;
                int i11 = i10;
                zzbg zzbgVar = null;
                zzzj zzzjVar = null;
                while (i10 < zzynVarZzb.zzb) {
                    zzbg zzbgVarZza = zzynVarZzb.zza(i10);
                    int[] iArr4 = iArr3[i10];
                    zzzj zzzjVar2 = zzzjVar;
                    for (int i12 = i4; i12 < zzbgVarZza.zza; i12++) {
                        if (zzmn.zzaa(iArr4[i12], zzzlVar.zzV)) {
                            zzzj zzzjVar3 = new zzzj(zzbgVarZza.zza(i12), iArr4[i12]);
                            if (zzzjVar2 == null || zzzjVar3.compareTo(zzzjVar2) > 0) {
                                zzzjVar2 = zzzjVar3;
                                zzbgVar = zzbgVarZza;
                                i11 = i12;
                            }
                        }
                        i2 = 1;
                    }
                    i10 += i2;
                    zzzjVar = zzzjVar2;
                    i4 = 0;
                }
                zzaabVarArr[i9] = zzbgVar == null ? null : new zzaab(zzbgVar, new int[]{i11}, 0);
                i2 = 1;
            }
            i9 += i2;
            i3 = 2;
            i4 = 0;
            i8 = 3;
            i7 = 4;
        }
        HashMap map = new HashMap();
        int i13 = 2;
        for (int i14 = 0; i14 < 2; i14 += i2) {
            zzv(zzaafVar.zzb(i14), zzzlVar, map);
        }
        zzv(zzaafVar.zze(), zzzlVar, map);
        for (int i15 = 0; i15 < 2; i15 += i2) {
            if (((zzbh) map.get(Integer.valueOf(zzaafVar.zza(i15)))) != null) {
                throw null;
            }
        }
        int i16 = 0;
        while (i16 < i13) {
            zzyn zzynVarZzb2 = zzaafVar.zzb(i16);
            if (zzzlVar.zzb(i16, zzynVarZzb2)) {
                if (zzzlVar.zzc(i16, zzynVarZzb2) != null) {
                    throw null;
                }
                zzaabVarArr[i16] = null;
            }
            i16++;
            i13 = 2;
        }
        int i17 = 0;
        for (int i18 = i13; i17 < i18; i18 = 2) {
            int iZza2 = zzaafVar.zza(i17);
            if (zzzlVar.zza(i17) || zzzlVar.zzI.contains(Integer.valueOf(iZza2))) {
                zzaabVarArr[i17] = null;
                i = 1;
            } else {
                i = 1;
            }
            i17 += i;
        }
        zzyt zzytVar = this.zzj;
        zzaas zzaasVarZzt = zzt();
        zzguf zzgufVarZzd = zzyu.zzd(zzaabVarArr);
        int i19 = 2;
        zzaac[] zzaacVarArr = new zzaac[2];
        int i20 = 0;
        while (i20 < i19) {
            zzaab zzaabVar = zzaabVarArr[i20];
            if (zzaabVar != null) {
                int[] iArr5 = zzaabVar.zzb;
                int length = iArr5.length;
                if (length == 0) {
                    i20 = i20;
                } else {
                    zzaacVarArr[i20] = length == 1 ? new zzaad(zzaabVar.zza, iArr5[0], 0, 0, null) : zzytVar.zza(zzaabVar.zza, iArr5, 0, zzaasVarZzt, (zzguf) zzgufVarZzd.get(i20));
                }
                i20++;
                i19 = 2;
            } else {
                i20 = i20;
            }
            i20++;
            i19 = 2;
        }
        zzmo[] zzmoVarArr = new zzmo[i19];
        for (int i21 = 0; i21 < i19; i21++) {
            zzmoVarArr[i21] = (zzzlVar.zza(i21) || zzzlVar.zzI.contains(Integer.valueOf(zzaafVar.zza(i21))) || (zzaafVar.zza(i21) != -2 && zzaacVarArr[i21] == null)) ? null : zzmo.zza;
        }
        return Pair.create(zzmoVarArr, zzaacVarArr);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final /* synthetic */ boolean zzk(zzzl zzzlVar, zzv zzvVar) {
        zzzp zzzpVar;
        zzzp zzzpVar2;
        if (!zzzlVar.zzU) {
            return true;
        }
        Boolean bool = this.zzi;
        if (bool != null && bool.booleanValue()) {
            return true;
        }
        int i = zzvVar.zzG;
        byte b = -1;
        if (i == -1 || i <= 2) {
            return true;
        }
        String str = zzvVar.zzo;
        if (str != null) {
            switch (str.hashCode()) {
                case -2123537834:
                    if (str.equals("audio/eac3-joc")) {
                        b = 2;
                    }
                    break;
                case 187078296:
                    if (str.equals("audio/ac3")) {
                        b = 0;
                    }
                    break;
                case 187078297:
                    if (str.equals("audio/ac4")) {
                        b = 3;
                    }
                    break;
                case 1504578661:
                    if (str.equals("audio/eac3")) {
                        b = 1;
                    }
                    break;
            }
            if ((b == 0 || b == 1 || b == 2 || b == 3) && (Build.VERSION.SDK_INT < 32 || (zzzpVar2 = this.zzg) == null || !zzzpVar2.zza())) {
                return true;
            }
        }
        if (Build.VERSION.SDK_INT >= 32 && (zzzpVar = this.zzg) != null && zzzpVar.zza() && zzzpVar.zzb() && this.zzg.zzc()) {
            return this.zzg.zzd(this.zzh, zzvVar);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzaaj
    @Nullable
    public final zzmm zzg() {
        return this;
    }
}
