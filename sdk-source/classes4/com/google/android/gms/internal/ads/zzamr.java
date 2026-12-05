package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzamr implements zzamf {
    private static final byte[] zza = {0, 7, 8, 15};
    private static final byte[] zzb = {0, 119, -120, -1};
    private static final byte[] zzc = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    private final Paint zzd;
    private final Paint zze;
    private final Canvas zzf;
    private final zzamk zzg;
    private final zzamj zzh;
    private final zzamq zzi;
    private Bitmap zzj;

    public zzamr(List list) {
        zzer zzerVar = new zzer((byte[]) list.get(0));
        int iZzt = zzerVar.zzt();
        int iZzt2 = zzerVar.zzt();
        Paint paint = new Paint();
        this.zzd = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.zze = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.zzf = new Canvas();
        this.zzg = new zzamk(719, 575, 0, 719, 0, 575);
        this.zzh = new zzamj(0, zzd(), zze(), zzf());
        this.zzi = new zzamq(iZzt, iZzt2);
    }

    private static zzamj zzb(zzeq zzeqVar, int i) {
        int[] iArr;
        int iZzj;
        int iZzj2;
        int iZzj3;
        int iZzj4;
        int i2 = 8;
        int iZzj5 = zzeqVar.zzj(8);
        zzeqVar.zzh(8);
        int[] iArrZzd = zzd();
        int[] iArrZze = zze();
        int[] iArrZzf = zzf();
        int i3 = i - 2;
        while (i3 > 0) {
            int iZzj6 = zzeqVar.zzj(i2);
            int iZzj7 = zzeqVar.zzj(i2);
            if ((iZzj7 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0) {
                iArr = iArrZzd;
            } else {
                iArr = (iZzj7 & 64) != 0 ? iArrZze : iArrZzf;
            }
            if ((iZzj7 & 1) != 0) {
                iZzj3 = zzeqVar.zzj(i2);
                iZzj4 = zzeqVar.zzj(i2);
                iZzj = zzeqVar.zzj(i2);
                iZzj2 = zzeqVar.zzj(i2);
                i3 -= 6;
            } else {
                int iZzj8 = zzeqVar.zzj(6) << 2;
                int iZzj9 = zzeqVar.zzj(4) << 4;
                i3 -= 4;
                iZzj = zzeqVar.zzj(4) << 4;
                iZzj2 = zzeqVar.zzj(2) << 6;
                iZzj3 = iZzj8;
                iZzj4 = iZzj9;
            }
            if (iZzj3 == 0) {
                iZzj2 = 255;
            }
            if (iZzj3 == 0) {
                iZzj = 0;
            }
            if (iZzj3 == 0) {
                iZzj4 = 0;
            }
            double d = iZzj3;
            String str = zzfj.zza;
            double d2 = iZzj4 - 128;
            double d3 = iZzj - 128;
            iArr[iZzj6] = zzg((byte) (255 - (iZzj2 & 255)), Math.max(0, Math.min((int) (d + (1.402d * d2)), 255)), Math.max(0, Math.min((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 255)), Math.max(0, Math.min((int) (d + (d3 * 1.772d)), 255)));
            iZzj5 = iZzj5;
            i2 = 8;
        }
        return new zzamj(iZzj5, iArrZzd, iArrZze, iArrZzf);
    }

    private static zzaml zzc(zzeq zzeqVar) {
        byte[] bArr;
        int iZzj = zzeqVar.zzj(16);
        zzeqVar.zzh(4);
        int iZzj2 = zzeqVar.zzj(2);
        boolean zZzi = zzeqVar.zzi();
        zzeqVar.zzh(1);
        byte[] bArr2 = zzfj.zzb;
        if (iZzj2 != 1) {
            if (iZzj2 == 0) {
                int iZzj3 = zzeqVar.zzj(16);
                int iZzj4 = zzeqVar.zzj(16);
                if (iZzj3 > 0) {
                    bArr2 = new byte[iZzj3];
                    zzeqVar.zzn(bArr2, 0, iZzj3);
                }
                if (iZzj4 > 0) {
                    bArr = new byte[iZzj4];
                    zzeqVar.zzn(bArr, 0, iZzj4);
                }
            }
            return new zzaml(iZzj, zZzi, bArr2, bArr);
        }
        zzeqVar.zzh(zzeqVar.zzj(8) * 16);
        bArr = bArr2;
        return new zzaml(iZzj, zZzi, bArr2, bArr);
    }

    private static int[] zzd() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    private static int[] zze() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            int i2 = i & 4;
            int i3 = i & 2;
            int i4 = i & 1;
            if (i < 8) {
                iArr[i] = zzg(255, 1 != i4 ? 0 : 255, i3 != 0 ? 255 : 0, i2 != 0 ? 255 : 0);
            } else {
                iArr[i] = zzg(255, 1 != i4 ? 0 : 127, i3 != 0 ? 127 : 0, i2 == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    private static int[] zzf() {
        int[] iArr = new int[UserVerificationMethods.USER_VERIFY_HANDPRINT];
        iArr[0] = 0;
        for (int i = 0; i < 256; i++) {
            if (i < 8) {
                iArr[i] = zzg(63, 1 != (i & 1) ? 0 : 255, (i & 2) != 0 ? 255 : 0, (i & 4) == 0 ? 0 : 255);
            } else {
                int i2 = i & 136;
                if (i2 == 0) {
                    iArr[i] = zzg(255, (1 != (i & 1) ? 0 : 85) + ((i & 16) != 0 ? 170 : 0), ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0), ((i & 4) == 0 ? 0 : 85) + ((i & 64) == 0 ? 0 : 170));
                } else if (i2 == 8) {
                    iArr[i] = zzg(127, (1 != (i & 1) ? 0 : 85) + ((i & 16) != 0 ? 170 : 0), ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0), ((i & 4) == 0 ? 0 : 85) + ((i & 64) == 0 ? 0 : 170));
                } else if (i2 == 128) {
                    iArr[i] = zzg(255, (1 != (i & 1) ? 0 : 43) + 127 + ((i & 16) != 0 ? 85 : 0), ((i & 2) != 0 ? 43 : 0) + 127 + ((i & 32) != 0 ? 85 : 0), ((i & 4) == 0 ? 0 : 43) + 127 + ((i & 64) == 0 ? 0 : 85));
                } else if (i2 == 136) {
                    iArr[i] = zzg(255, (1 != (i & 1) ? 0 : 43) + ((i & 16) != 0 ? 85 : 0), ((i & 2) != 0 ? 43 : 0) + ((i & 32) != 0 ? 85 : 0), ((i & 4) == 0 ? 0 : 43) + ((i & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    private static int zzg(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0219  */
    /* JADX WARN: Code duplicated, block: B:119:0x0228 A[LOOP:3: B:88:0x0172->B:119:0x0228, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:143:0x0222 A[SYNTHETIC] */
    private static void zzh(byte[] bArr, int[] iArr, int i, int i2, int i3, @Nullable Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        char c;
        char c2;
        int iZzj;
        int i4;
        int iZzj2;
        int iZzj3;
        int i5;
        int i6;
        int iZzj4;
        zzeq zzeqVar = new zzeq(bArr, bArr.length);
        int i7 = i2;
        int i8 = i3;
        byte[] bArrZzi = null;
        byte[] bArrZzi2 = null;
        byte[] bArrZzi3 = null;
        while (zzeqVar.zzc() != 0) {
            int i9 = 8;
            int iZzj5 = zzeqVar.zzj(8);
            if (iZzj5 != 240) {
                int i10 = 4;
                int i11 = 1;
                int i12 = 2;
                switch (iZzj5) {
                    case 16:
                        int i13 = 1;
                        if (i == 3) {
                            if (bArrZzi == null) {
                                bArr3 = zzb;
                                bArr2 = bArr3;
                            } else {
                                bArr2 = bArrZzi;
                            }
                        } else if (i != 2) {
                            bArr2 = null;
                        } else if (bArrZzi3 == null) {
                            bArr3 = zza;
                            bArr2 = bArr3;
                        } else {
                            bArr2 = bArrZzi3;
                        }
                        int i14 = i7;
                        int i15 = 0;
                        while (true) {
                            int iZzj6 = zzeqVar.zzj(2);
                            if (iZzj6 != 0) {
                                iZzj = i13;
                            } else {
                                if (zzeqVar.zzi()) {
                                    iZzj = zzeqVar.zzj(3) + 3;
                                    iZzj6 = zzeqVar.zzj(2);
                                } else {
                                    if (zzeqVar.zzi()) {
                                        iZzj = i13;
                                        iZzj6 = 0;
                                    } else {
                                        int iZzj7 = zzeqVar.zzj(2);
                                        if (iZzj7 == 0) {
                                            c = 4;
                                            c2 = '\b';
                                            i15 = i13;
                                            iZzj6 = 0;
                                            iZzj = 0;
                                        } else if (iZzj7 == i13) {
                                            c = 4;
                                            c2 = '\b';
                                            i15 = i15;
                                            iZzj = 2;
                                            iZzj6 = 0;
                                        } else if (iZzj7 == 2) {
                                            c = 4;
                                            c2 = '\b';
                                            iZzj = zzeqVar.zzj(4) + 12;
                                            iZzj6 = zzeqVar.zzj(2);
                                            i15 = i15;
                                        } else if (iZzj7 != 3) {
                                            iZzj6 = 0;
                                            iZzj = 0;
                                        } else {
                                            c2 = '\b';
                                            iZzj = zzeqVar.zzj(8) + 29;
                                            iZzj6 = zzeqVar.zzj(2);
                                            i15 = i15;
                                            c = 4;
                                        }
                                    }
                                    c = 4;
                                    c2 = '\b';
                                }
                                if (iZzj == 0 && paint != null) {
                                    int i16 = i8 + 1;
                                    float f = i8;
                                    if (bArr2 != 0) {
                                        iZzj6 = bArr2[iZzj6];
                                    }
                                    paint.setColor(iArr[iZzj6]);
                                    canvas.drawRect(i14, f, i14 + iZzj, i16, paint);
                                }
                                i14 += iZzj;
                                if (i15 != 0) {
                                    zzeqVar.zzm();
                                    i7 = i14;
                                } else {
                                    i15 = i15;
                                    i13 = 1;
                                }
                            }
                            c = 4;
                            c2 = '\b';
                            if (iZzj == 0) {
                            }
                            i14 += iZzj;
                            if (i15 != 0) {
                                zzeqVar.zzm();
                                i7 = i14;
                            } else {
                                i15 = i15;
                                i13 = 1;
                            }
                            break;
                        }
                        break;
                    case 17:
                        byte[] bArr4 = i == 3 ? bArrZzi2 == null ? zzc : bArrZzi2 : null;
                        int i17 = i7;
                        boolean z = false;
                        while (true) {
                            int iZzj8 = zzeqVar.zzj(i10);
                            if (iZzj8 != 0) {
                                i4 = 1;
                                z = z;
                            } else if (zzeqVar.zzi()) {
                                if (zzeqVar.zzi()) {
                                    int iZzj9 = zzeqVar.zzj(i12);
                                    if (iZzj9 == 0) {
                                        i4 = 1;
                                    } else if (iZzj9 == 1) {
                                        i4 = i12;
                                    } else if (iZzj9 == i12) {
                                        iZzj2 = zzeqVar.zzj(i10) + 9;
                                        iZzj3 = zzeqVar.zzj(i10);
                                    } else if (iZzj9 != 3) {
                                        z = z;
                                        iZzj8 = 0;
                                        i4 = 0;
                                    } else {
                                        iZzj2 = zzeqVar.zzj(i9) + 25;
                                        iZzj3 = zzeqVar.zzj(i10);
                                    }
                                    iZzj8 = 0;
                                } else {
                                    iZzj2 = zzeqVar.zzj(i12) + i10;
                                    iZzj3 = zzeqVar.zzj(i10);
                                }
                                z = z;
                                i4 = iZzj2;
                                iZzj8 = iZzj3;
                            } else {
                                int iZzj10 = zzeqVar.zzj(3);
                                if (iZzj10 != 0) {
                                    i4 = iZzj10 + 2;
                                    iZzj8 = 0;
                                } else {
                                    z = true;
                                    iZzj8 = 0;
                                    i4 = 0;
                                }
                            }
                            if (i4 == 0 || paint == null) {
                                i5 = i12;
                            } else {
                                int i18 = i8 + 1;
                                float f2 = i8;
                                if (bArr4 != 0) {
                                    iZzj8 = bArr4[iZzj8];
                                }
                                paint.setColor(iArr[iZzj8]);
                                i5 = 2;
                                canvas.drawRect(i17, f2, i17 + i4, i18, paint);
                            }
                            i17 += i4;
                            if (z) {
                                zzeqVar.zzm();
                                i7 = i17;
                            } else {
                                i12 = i5;
                                z = z;
                                i10 = 4;
                                i9 = 8;
                            }
                            break;
                        }
                        break;
                    case 18:
                        int i19 = i7;
                        int i20 = 0;
                        while (true) {
                            int iZzj11 = zzeqVar.zzj(8);
                            if (iZzj11 != 0) {
                                i6 = i20;
                                iZzj4 = i11;
                            } else if (zzeqVar.zzi()) {
                                i6 = i20;
                                iZzj4 = zzeqVar.zzj(7);
                                iZzj11 = zzeqVar.zzj(8);
                            } else {
                                int iZzj12 = zzeqVar.zzj(7);
                                if (iZzj12 != 0) {
                                    i6 = i20;
                                    iZzj4 = iZzj12;
                                    iZzj11 = 0;
                                } else {
                                    i6 = i11;
                                    iZzj11 = 0;
                                    iZzj4 = 0;
                                }
                            }
                            if (iZzj4 != 0 && paint != null) {
                                paint.setColor(iArr[iZzj11]);
                                canvas.drawRect(i19, i8, i19 + iZzj4, i8 + 1, paint);
                            }
                            i19 += iZzj4;
                            if (i6 != 0) {
                                i7 = i19;
                            } else {
                                i11 = i11;
                                i20 = i6;
                            }
                            break;
                        }
                        break;
                    default:
                        switch (iZzj5) {
                            case UserVerificationMethods.USER_VERIFY_LOCATION /* 32 */:
                                bArrZzi3 = zzi(4, 4, zzeqVar);
                                break;
                            case 33:
                                bArrZzi = zzi(4, 8, zzeqVar);
                                break;
                            case 34:
                                bArrZzi2 = zzi(16, 8, zzeqVar);
                                break;
                        }
                        break;
                }
            } else {
                i8 += 2;
                i7 = i2;
            }
        }
    }

    private static byte[] zzi(int i, int i2, zzeq zzeqVar) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) zzeqVar.zzj(i2);
        }
        return bArr;
    }

    @Override // com.google.android.gms.internal.ads.zzamf
    public final void zza(byte[] bArr, int i, int i2, zzame zzameVar, zzdr zzdrVar) {
        zzalx zzalxVar;
        char c;
        char c2;
        char c3;
        int i3;
        int i4;
        int i5;
        zzamo zzamoVar;
        int i6;
        int iZzj;
        int iZzj2;
        int iZzj3;
        int iZzj4;
        int i7;
        int iZzj5;
        zzeq zzeqVar = new zzeq(bArr, i + i2);
        zzeqVar.zzf(i);
        while (zzeqVar.zzc() >= 48 && zzeqVar.zzj(8) == 15) {
            zzamq zzamqVar = this.zzi;
            int iZzj6 = zzeqVar.zzj(8);
            int iZzj7 = zzeqVar.zzj(16);
            int iZzj8 = zzeqVar.zzj(16);
            int iZze = zzeqVar.zze() + iZzj8;
            if (iZzj8 * 8 > zzeqVar.zzc()) {
                zzee.zzc("DvbParser", "Data field length exceeds limit");
                zzeqVar.zzh(zzeqVar.zzc());
            } else {
                switch (iZzj6) {
                    case 16:
                        if (iZzj7 == zzamqVar.zza) {
                            zzamm zzammVar = zzamqVar.zzi;
                            int iZzj9 = zzeqVar.zzj(8);
                            int iZzj10 = zzeqVar.zzj(4);
                            int iZzj11 = zzeqVar.zzj(2);
                            zzeqVar.zzh(2);
                            SparseArray sparseArray = new SparseArray();
                            for (int i8 = iZzj8 - 2; i8 > 0; i8 -= 6) {
                                int iZzj12 = zzeqVar.zzj(8);
                                zzeqVar.zzh(8);
                                sparseArray.put(iZzj12, new zzamn(zzeqVar.zzj(16), zzeqVar.zzj(16)));
                            }
                            zzamm zzammVar2 = new zzamm(iZzj9, iZzj10, iZzj11, sparseArray);
                            if (zzammVar2.zzb != 0) {
                                zzamqVar.zzi = zzammVar2;
                                zzamqVar.zzc.clear();
                                zzamqVar.zzd.clear();
                                zzamqVar.zze.clear();
                            } else if (zzammVar != null) {
                                if (zzammVar.zza != zzammVar2.zza) {
                                    zzamqVar.zzi = zzammVar2;
                                }
                            }
                        }
                        break;
                    case 17:
                        zzamm zzammVar3 = zzamqVar.zzi;
                        if (iZzj7 == zzamqVar.zza && zzammVar3 != null) {
                            int iZzj13 = zzeqVar.zzj(8);
                            zzeqVar.zzh(4);
                            boolean zZzi = zzeqVar.zzi();
                            zzeqVar.zzh(3);
                            int iZzj14 = zzeqVar.zzj(16);
                            int iZzj15 = zzeqVar.zzj(16);
                            int iZzj16 = zzeqVar.zzj(3);
                            int iZzj17 = zzeqVar.zzj(3);
                            zzeqVar.zzh(2);
                            int iZzj18 = zzeqVar.zzj(8);
                            int iZzj19 = zzeqVar.zzj(8);
                            int iZzj20 = zzeqVar.zzj(4);
                            int iZzj21 = zzeqVar.zzj(2);
                            zzeqVar.zzh(2);
                            int i9 = iZzj8 - 10;
                            SparseArray sparseArray2 = new SparseArray();
                            while (i9 > 0) {
                                int iZzj22 = zzeqVar.zzj(16);
                                int iZzj23 = zzeqVar.zzj(2);
                                int iZzj24 = zzeqVar.zzj(2);
                                int iZzj25 = zzeqVar.zzj(12);
                                zzeqVar.zzh(4);
                                int iZzj26 = zzeqVar.zzj(12);
                                int i10 = i9 - 6;
                                if (iZzj23 == 1) {
                                    i9 -= 8;
                                    i6 = iZzj23;
                                    iZzj = zzeqVar.zzj(8);
                                    iZzj2 = zzeqVar.zzj(8);
                                } else if (iZzj23 == 2) {
                                    iZzj23 = 2;
                                    i9 -= 8;
                                    i6 = iZzj23;
                                    iZzj = zzeqVar.zzj(8);
                                    iZzj2 = zzeqVar.zzj(8);
                                } else {
                                    i6 = iZzj23;
                                    i9 = i10;
                                    iZzj = 0;
                                    iZzj2 = 0;
                                }
                                sparseArray2.put(iZzj22, new zzamp(i6, iZzj24, iZzj25, iZzj26, iZzj, iZzj2));
                            }
                            zzamo zzamoVar2 = new zzamo(iZzj13, zZzi, iZzj14, iZzj15, iZzj16, iZzj17, iZzj18, iZzj19, iZzj20, iZzj21, sparseArray2);
                            if (zzammVar3.zzb == 0 && (zzamoVar = (zzamo) zzamqVar.zzc.get(zzamoVar2.zza)) != null) {
                                int i11 = 0;
                                while (true) {
                                    SparseArray sparseArray3 = zzamoVar.zzj;
                                    if (i11 < sparseArray3.size()) {
                                        zzamoVar2.zzj.put(sparseArray3.keyAt(i11), (zzamp) sparseArray3.valueAt(i11));
                                        i11++;
                                    }
                                }
                            }
                            zzamqVar.zzc.put(zzamoVar2.zza, zzamoVar2);
                        }
                        break;
                    case 18:
                        if (iZzj7 == zzamqVar.zza) {
                            zzamj zzamjVarZzb = zzb(zzeqVar, iZzj8);
                            zzamqVar.zzd.put(zzamjVarZzb.zza, zzamjVarZzb);
                        } else if (iZzj7 == zzamqVar.zzb) {
                            zzamj zzamjVarZzb2 = zzb(zzeqVar, iZzj8);
                            zzamqVar.zzf.put(zzamjVarZzb2.zza, zzamjVarZzb2);
                        }
                        break;
                    case 19:
                        if (iZzj7 == zzamqVar.zza) {
                            zzaml zzamlVarZzc = zzc(zzeqVar);
                            zzamqVar.zze.put(zzamlVarZzc.zza, zzamlVarZzc);
                        } else if (iZzj7 == zzamqVar.zzb) {
                            zzaml zzamlVarZzc2 = zzc(zzeqVar);
                            zzamqVar.zzg.put(zzamlVarZzc2.zza, zzamlVarZzc2);
                        }
                        break;
                    case 20:
                        if (iZzj7 == zzamqVar.zza) {
                            zzeqVar.zzh(4);
                            boolean zZzi2 = zzeqVar.zzi();
                            zzeqVar.zzh(3);
                            int iZzj27 = zzeqVar.zzj(16);
                            int iZzj28 = zzeqVar.zzj(16);
                            if (zZzi2) {
                                int iZzj29 = zzeqVar.zzj(16);
                                iZzj3 = zzeqVar.zzj(16);
                                iZzj5 = zzeqVar.zzj(16);
                                iZzj4 = zzeqVar.zzj(16);
                                i7 = iZzj29;
                            } else {
                                iZzj3 = iZzj27;
                                iZzj4 = iZzj28;
                                i7 = 0;
                                iZzj5 = 0;
                            }
                            zzamqVar.zzh = new zzamk(iZzj27, iZzj28, i7, iZzj3, iZzj5, iZzj4);
                        }
                        break;
                }
                zzeqVar.zzo(iZze - zzeqVar.zze());
            }
        }
        zzamq zzamqVar2 = this.zzi;
        zzamm zzammVar4 = zzamqVar2.zzi;
        if (zzammVar4 == null) {
            zzalxVar = new zzalx(zzguf.zzi(), -9223372036854775807L, -9223372036854775807L);
        } else {
            zzamk zzamkVar = zzamqVar2.zzh;
            if (zzamkVar == null) {
                zzamkVar = this.zzg;
            }
            Bitmap bitmap = this.zzj;
            if (bitmap == null || zzamkVar.zza + 1 != bitmap.getWidth() || zzamkVar.zzb + 1 != this.zzj.getHeight()) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(zzamkVar.zza + 1, zzamkVar.zzb + 1, Bitmap.Config.ARGB_8888);
                this.zzj = bitmapCreateBitmap;
                this.zzf.setBitmap(bitmapCreateBitmap);
            }
            ArrayList arrayList = new ArrayList();
            SparseArray sparseArray4 = zzammVar4.zzc;
            int i12 = 0;
            while (i12 < sparseArray4.size()) {
                Canvas canvas = this.zzf;
                canvas.save();
                zzamn zzamnVar = (zzamn) sparseArray4.valueAt(i12);
                zzamo zzamoVar3 = (zzamo) zzamqVar2.zzc.get(sparseArray4.keyAt(i12));
                int i13 = zzamnVar.zza + zzamkVar.zzc;
                int i14 = zzamnVar.zzb + zzamkVar.zze;
                int i15 = zzamoVar3.zzc;
                int i16 = i13 + i15;
                int iMin = Math.min(i16, zzamkVar.zzd);
                int i17 = zzamoVar3.zzd;
                int i18 = i14 + i17;
                canvas.clipRect(i13, i14, iMin, Math.min(i18, zzamkVar.zzf));
                int i19 = zzamoVar3.zzf;
                zzamj zzamjVar = (zzamj) zzamqVar2.zzd.get(i19);
                if (zzamjVar == null && (zzamjVar = (zzamj) zzamqVar2.zzf.get(i19)) == null) {
                    zzamjVar = this.zzh;
                }
                SparseArray sparseArray5 = zzamoVar3.zzj;
                SparseArray sparseArray6 = sparseArray4;
                int i20 = i16;
                int i21 = 0;
                while (i21 < sparseArray5.size()) {
                    int iKeyAt = sparseArray5.keyAt(i21);
                    SparseArray sparseArray7 = sparseArray5;
                    zzamp zzampVar = (zzamp) sparseArray5.valueAt(i21);
                    int i22 = i15;
                    zzaml zzamlVar = (zzaml) zzamqVar2.zze.get(iKeyAt);
                    if (zzamlVar == null) {
                        zzamlVar = (zzaml) zzamqVar2.zzg.get(iKeyAt);
                    }
                    if (zzamlVar != null) {
                        Paint paint = zzamlVar.zzb ? null : this.zzd;
                        int i23 = zzamoVar3.zze;
                        int i24 = zzampVar.zza + i13;
                        int i25 = zzampVar.zzb + i14;
                        int i26 = i13;
                        int[] iArr = i23 == 3 ? zzamjVar.zzd : i23 == 2 ? zzamjVar.zzc : zzamjVar.zzb;
                        i5 = i22;
                        i4 = i26;
                        zzh(zzamlVar.zzc, iArr, i23, i24, i25, paint, canvas);
                        zzh(zzamlVar.zzd, iArr, i23, i24, i25 + 1, paint, canvas);
                    } else {
                        i4 = i13;
                        i5 = i22;
                    }
                    i21++;
                    i13 = i4;
                    zzamoVar3 = zzamoVar3;
                    i20 = i20;
                    sparseArray5 = sparseArray7;
                    zzamqVar2 = zzamqVar2;
                    i12 = i12;
                    arrayList = arrayList;
                    zzamkVar = zzamkVar;
                    i17 = i17;
                    i15 = i5;
                }
                zzamq zzamqVar3 = zzamqVar2;
                zzamk zzamkVar2 = zzamkVar;
                int i27 = i17;
                int i28 = i12;
                ArrayList arrayList2 = arrayList;
                int i29 = i15;
                int i30 = i13;
                zzamo zzamoVar4 = zzamoVar3;
                int i31 = i20;
                float f = i14;
                float f2 = i30;
                if (zzamoVar4.zzb) {
                    int i32 = zzamoVar4.zze;
                    if (i32 == 3) {
                        i3 = zzamjVar.zzd[zzamoVar4.zzg];
                        c3 = 2;
                    } else {
                        c3 = 2;
                        i3 = i32 == 2 ? zzamjVar.zzc[zzamoVar4.zzh] : zzamjVar.zzb[zzamoVar4.zzi];
                    }
                    Paint paint2 = this.zze;
                    paint2.setColor(i3);
                    float f3 = i18;
                    float f4 = i31;
                    c = c3;
                    c2 = 3;
                    canvas.drawRect(f2, f, f4, f3, paint2);
                } else {
                    c = 2;
                    c2 = 3;
                }
                zzcw zzcwVar = new zzcw();
                zzcwVar.zzc(Bitmap.createBitmap(this.zzj, i30, i14, i29, i27));
                zzamkVar = zzamkVar2;
                float f5 = zzamkVar.zza;
                zzcwVar.zzi(f2 / f5);
                zzcwVar.zzj(0);
                float f6 = zzamkVar.zzb;
                zzcwVar.zzf(f / f6, 0);
                zzcwVar.zzg(0);
                zzcwVar.zzm(i29 / f5);
                zzcwVar.zzn(i27 / f6);
                arrayList2.add(zzcwVar.zzr());
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                sparseArray4 = sparseArray6;
                arrayList = arrayList2;
                i12 = i28 + 1;
                zzamqVar2 = zzamqVar3;
            }
            zzalxVar = new zzalx(arrayList, -9223372036854775807L, -9223372036854775807L);
        }
        zzdrVar.zza(zzalxVar);
    }
}
