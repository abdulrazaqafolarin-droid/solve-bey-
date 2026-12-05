package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.RoundedCorner;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.annotation.RequiresApi;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.b2;
import androidx.core.view.c2;
import androidx.core.view.d2;
import androidx.core.view.h2;
import androidx.core.view.y1;
import com.applovin.impl.uc;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzeti implements zzfax {
    private final zzfax zza;
    private final zzfjk zzb;
    private final Context zzc;
    private final zzcdu zzd;

    public zzeti(zzevl zzevlVar, zzfjk zzfjkVar, Context context, zzcdu zzcduVar) {
        this.zza = zzevlVar;
        this.zzb = zzfjkVar;
        this.zzc = context;
        this.zzd = zzcduVar;
    }

    @RequiresApi(api = 31)
    private static final int zzd(WindowInsets windowInsets, int i) {
        RoundedCorner roundedCorner = windowInsets.getRoundedCorner(i);
        if (roundedCorner != null) {
            return uc.a(roundedCorner);
        }
        return 0;
    }

    private static final int zze(int i, float f) {
        if (f == 0.0f) {
            return 0;
        }
        return (int) Math.ceil(i / f);
    }

    private static final Insets zzf(Insets insets, float f) {
        return f == 0.0f ? Insets.NONE : Insets.of((int) Math.ceil(insets.left / f), (int) Math.ceil(insets.top / f), (int) Math.ceil(insets.right / f), (int) Math.ceil(insets.bottom / f));
    }

    @Override // com.google.android.gms.internal.ads.zzfax
    public final ListenableFuture zza() {
        return zzgzo.zzk(this.zza.zza(), new zzgqt() { // from class: com.google.android.gms.internal.ads.zzeth
            @Override // com.google.android.gms.internal.ads.zzgqt
            public final /* synthetic */ Object apply(Object obj) {
                return this.zza.zzc((zzfbg) obj);
            }
        }, zzcei.zzg);
    }

    @Override // com.google.android.gms.internal.ads.zzfax
    public final int zzb() {
        return 7;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:103:0x0207  */
    /* JADX WARN: Code duplicated, block: B:104:0x0222 A[PHI: r11
  0x0222: PHI (r11v6 androidx.core.graphics.Insets) = 
  (r11v5 androidx.core.graphics.Insets)
  (r11v5 androidx.core.graphics.Insets)
  (r11v10 androidx.core.graphics.Insets)
  (r11v10 androidx.core.graphics.Insets)
  (r11v15 androidx.core.graphics.Insets)
 binds: [B:100:0x01ed, B:106:0x0236, B:108:0x0254, B:110:0x025c, B:103:0x0207] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:105:0x0226  */
    /* JADX WARN: Code duplicated, block: B:107:0x0238  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:83:0x018f  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:91:0x01b6  */
    public final /* synthetic */ zzetj zzc(zzfbg zzfbgVar) {
        boolean z;
        String str;
        int i;
        int i2;
        int i3;
        float f;
        String strZzu;
        int iHeight;
        String str2;
        int i4;
        String str3;
        Window window;
        View decorView;
        WindowInsetsCompat rootWindowInsets;
        Insets insetsZzf;
        Insets insets;
        zzetg zzetgVar;
        WindowManager windowManager;
        Insets insetsOf;
        WindowManager windowManager2;
        WindowInsets windowInsetsA;
        WindowManager windowManager3;
        Context context;
        WindowManager windowManager4;
        Resources resources;
        DisplayMetrics displayMetrics;
        int i5;
        int i6;
        WindowManager windowManager5;
        DisplayMetrics displayMetrics2;
        com.google.android.gms.ads.internal.client.zzr zzrVar = this.zzb.zzf;
        com.google.android.gms.ads.internal.client.zzr[] zzrVarArr = zzrVar.zzg;
        if (zzrVarArr != null) {
            boolean z2 = false;
            boolean z3 = false;
            z = false;
            str = null;
            for (com.google.android.gms.ads.internal.client.zzr zzrVar2 : zzrVarArr) {
                boolean z4 = zzrVar2.zzi;
                if (!z4 && !z2) {
                    str = zzrVar2.zza;
                    z2 = true;
                }
                if (z4) {
                    if (z3) {
                        z3 = true;
                    } else {
                        z3 = true;
                        z = true;
                    }
                }
                if (z2 && z3) {
                    break;
                }
            }
        } else {
            str = zzrVar.zza;
            z = zzrVar.zzi;
        }
        Context context2 = this.zzc;
        Resources resources2 = context2.getResources();
        Activity activityZzd = com.google.android.gms.ads.internal.zzt.zzg().zzd();
        if (activityZzd == null) {
            i = -1;
        } else if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzoV)).booleanValue()) {
            try {
                i = context2.getPackageManager().getActivityInfo(activityZzd.getComponentName(), 0).screenOrientation;
            } catch (PackageManager.NameNotFoundException e) {
                com.google.android.gms.ads.internal.zzt.zzh().zzg(e, "AdSizeParcelSignal.Source.readOrientationFromManifest");
                i = -1;
            }
        } else {
            i = -1;
        }
        if (resources2 == null || (displayMetrics2 = resources2.getDisplayMetrics()) == null) {
            i2 = 0;
            i3 = 0;
            f = 0.0f;
            strZzu = null;
        } else {
            zzcdu zzcduVar = this.zzd;
            float f2 = displayMetrics2.density;
            i3 = displayMetrics2.widthPixels;
            i2 = displayMetrics2.heightPixels;
            strZzu = zzcduVar.zzo().zzu();
            f = f2;
        }
        zzbgv zzbgvVar = zzbhe.zzoS;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbgvVar)).booleanValue() || (i6 = Build.VERSION.SDK_INT) > 34 || i6 < 28 || (windowManager5 = (WindowManager) this.zzc.getSystemService("window")) == null) {
            iHeight = i2;
        } else if (i6 >= 30) {
            WindowMetrics windowMetricsA = androidx.window.layout.c.a(windowManager5);
            int iWidth = androidx.window.layout.b.a(windowMetricsA).width();
            iHeight = androidx.window.layout.b.a(windowMetricsA).height();
            i3 = iWidth;
        } else {
            Point point = new Point();
            windowManager5.getDefaultDisplay().getRealSize(point);
            int i7 = point.x;
            i2 = point.y;
            i3 = i7;
            iHeight = i2;
        }
        StringBuilder sb = new StringBuilder();
        com.google.android.gms.ads.internal.client.zzr[] zzrVarArr2 = zzrVar.zzg;
        if (zzrVarArr2 != null) {
            int i8 = 0;
            boolean z5 = false;
            while (i8 < zzrVarArr2.length) {
                com.google.android.gms.ads.internal.client.zzr zzrVar3 = zzrVarArr2[i8];
                com.google.android.gms.ads.internal.client.zzr[] zzrVarArr3 = zzrVarArr2;
                if (zzrVar3.zzi) {
                    z5 = true;
                } else {
                    if (sb.length() != 0) {
                        sb.append("|");
                    }
                    int i9 = zzrVar3.zze;
                    if (i9 == -1) {
                        i9 = f != 0.0f ? (int) (zzrVar3.zzf / f) : -1;
                    }
                    sb.append(i9);
                    sb.append("x");
                    int i10 = zzrVar3.zzb;
                    if (i10 == -2) {
                        i10 = f != 0.0f ? (int) (zzrVar3.zzc / f) : -2;
                    }
                    sb.append(i10);
                }
                i8++;
                zzrVarArr2 = zzrVarArr3;
            }
            if (z5) {
                if (sb.length() != 0) {
                    i5 = 0;
                    sb.insert(0, "|");
                } else {
                    i5 = 0;
                }
                sb.insert(i5, "320x50");
            }
        }
        String string = sb.toString();
        zzfjk zzfjkVar = this.zzb;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 35) {
            zzbgv zzbgvVar2 = zzbhe.zzoM;
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbgvVar2)).booleanValue()) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzoQ)).booleanValue()) {
                    context = this.zzc;
                    windowManager4 = (WindowManager) context.getSystemService("window");
                    if (windowManager4 == null) {
                        i4 = i;
                    } else {
                        i4 = i;
                        if (i11 >= 30) {
                            WindowMetrics windowMetricsA2 = androidx.window.layout.c.a(windowManager4);
                            int iWidth2 = androidx.window.layout.b.a(windowMetricsA2).width();
                            int iHeight2 = androidx.window.layout.b.a(windowMetricsA2).height();
                            resources = context.getResources();
                            if (resources == null) {
                            }
                        }
                    }
                    str3 = strZzu;
                } else {
                    i4 = i;
                    str3 = strZzu;
                }
                Context context3 = this.zzc;
                insetsOf = Insets.NONE;
                windowManager2 = (WindowManager) context3.getSystemService("window");
                if (windowManager2 != null) {
                    windowInsetsA = com.flyjingfish.openimagelib.utils.d.a(androidx.window.layout.c.a(windowManager2));
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbgvVar2)).booleanValue()) {
                        insetsOf = Insets.toCompatInsets(y1.a(windowInsetsA, b2.a() | h2.a() | c2.a() | d2.a()));
                    } else if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzoN)).booleanValue()) {
                        insetsOf = Insets.toCompatInsets(y1.a(windowInsetsA, h2.a()));
                        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzoO)).booleanValue()) {
                        }
                    }
                    str2 = string;
                } else {
                    str2 = string;
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzoP)).booleanValue()) {
                    int iMax = Math.max(insetsOf.left, insetsOf.right);
                    insetsOf = Insets.of(iMax, insetsOf.top, iMax, insetsOf.bottom);
                }
                insetsZzf = zzf(insetsOf, f);
                insets = insetsZzf;
            } else if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzoN)).booleanValue()) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzoQ)).booleanValue()) {
                    context = this.zzc;
                    windowManager4 = (WindowManager) context.getSystemService("window");
                    if (windowManager4 == null) {
                        i4 = i;
                    } else {
                        i4 = i;
                        if (i11 >= 30) {
                            WindowMetrics windowMetricsA3 = androidx.window.layout.c.a(windowManager4);
                            int iWidth3 = androidx.window.layout.b.a(windowMetricsA3).width();
                            int iHeight3 = androidx.window.layout.b.a(windowMetricsA3).height();
                            resources = context.getResources();
                            if (resources == null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                                str3 = strZzu;
                                int i12 = displayMetrics.widthPixels;
                                int i13 = displayMetrics.heightPixels;
                                if (iWidth3 > i12 || iHeight3 > i13) {
                                    str2 = string;
                                }
                            }
                        }
                    }
                    str3 = strZzu;
                } else {
                    i4 = i;
                    str3 = strZzu;
                }
                Context context4 = this.zzc;
                insetsOf = Insets.NONE;
                windowManager2 = (WindowManager) context4.getSystemService("window");
                if (windowManager2 != null) {
                    windowInsetsA = com.flyjingfish.openimagelib.utils.d.a(androidx.window.layout.c.a(windowManager2));
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbgvVar2)).booleanValue()) {
                        insetsOf = Insets.toCompatInsets(y1.a(windowInsetsA, b2.a() | h2.a() | c2.a() | d2.a()));
                    } else if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzoN)).booleanValue()) {
                        insetsOf = Insets.toCompatInsets(y1.a(windowInsetsA, h2.a()));
                        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzoO)).booleanValue() && (windowManager3 = (WindowManager) context4.getSystemService("window")) != null) {
                            WindowInsets windowInsetsA2 = com.flyjingfish.openimagelib.utils.d.a(androidx.window.layout.c.a(windowManager3));
                            int iZzd = zzd(windowInsetsA2, 0);
                            int iZzd2 = zzd(windowInsetsA2, 1);
                            str2 = string;
                            int iZzd3 = zzd(windowInsetsA2, 3);
                            int iZzd4 = zzd(windowInsetsA2, 2);
                            insetsOf = iHeight >= i3 ? Insets.of(insetsOf.left, Math.max(insetsOf.top, Math.max(iZzd, iZzd2)), insetsOf.right, Math.max(insetsOf.bottom, Math.max(iZzd3, iZzd4))) : Insets.of(Math.max(insetsOf.left, Math.max(iZzd, iZzd3)), insetsOf.top, Math.max(insetsOf.right, Math.max(iZzd2, iZzd4)), insetsOf.bottom);
                        }
                    }
                    str2 = string;
                } else {
                    str2 = string;
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzoP)).booleanValue() && iHeight < i3) {
                    int iMax2 = Math.max(insetsOf.left, insetsOf.right);
                    insetsOf = Insets.of(iMax2, insetsOf.top, iMax2, insetsOf.bottom);
                }
                insetsZzf = zzf(insetsOf, f);
                insets = insetsZzf;
            } else {
                str2 = string;
                i4 = i;
                str3 = strZzu;
            }
            insets = null;
        } else {
            str2 = string;
            i4 = i;
            str3 = strZzu;
            if (i11 > 34 || i11 < 28 || !((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbgvVar)).booleanValue()) {
                insets = null;
            } else {
                Insets insets2 = Insets.NONE;
                if (i11 >= 30) {
                    WindowManager windowManager6 = (WindowManager) this.zzc.getSystemService("window");
                    if (windowManager6 != null) {
                        insets2 = Insets.toCompatInsets(y1.a(com.flyjingfish.openimagelib.utils.d.a(androidx.window.layout.c.a(windowManager6)), b2.a() | h2.a() | c2.a() | d2.a()));
                    }
                } else {
                    Activity activityZzd2 = com.google.android.gms.ads.internal.zzt.zzg().zzd();
                    if (activityZzd2 != null && (window = activityZzd2.getWindow()) != null && (decorView = window.getDecorView()) != null && (rootWindowInsets = ViewCompat.getRootWindowInsets(decorView)) != null) {
                        insets2 = rootWindowInsets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
                    }
                }
                insetsZzf = zzf(insets2, f);
                insets = insetsZzf;
            }
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzoR)).booleanValue() || i11 < 31 || f == 0.0f || (windowManager = (WindowManager) this.zzc.getSystemService("window")) == null) {
            zzetgVar = null;
        } else {
            WindowInsets windowInsetsA3 = com.flyjingfish.openimagelib.utils.d.a(androidx.window.layout.c.a(windowManager));
            zzetgVar = new zzetg(zze(zzd(windowInsetsA3, 0), f), zze(zzd(windowInsetsA3, 1), f), zze(zzd(windowInsetsA3, 3), f), zze(zzd(windowInsetsA3, 2), f));
        }
        return new zzetj(zzrVar, str, z, str2, f, i3, iHeight, str3, i4, zzfjkVar.zzr, insets, zzetgVar);
    }
}
