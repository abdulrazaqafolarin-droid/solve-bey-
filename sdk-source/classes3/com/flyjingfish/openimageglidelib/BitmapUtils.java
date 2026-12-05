package com.flyjingfish.openimageglidelib;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.target.Target;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class BitmapUtils {
    public static void a(@Nullable Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public static int b(int i, int i2) {
        if (i % 2 == 1) {
            i++;
        }
        if (i2 % 2 == 1) {
            i2++;
        }
        int iMax = Math.max(i, i2);
        float fMin = Math.min(i, i2) / iMax;
        if (fMin > 1.0f || fMin <= 0.5625d) {
            double d = fMin;
            if (d > 0.5625d || d <= 0.5d) {
                return (int) Math.ceil(((double) iMax) / (1280.0d / d));
            }
            int i3 = iMax / 1280;
            if (i3 == 0) {
                return 1;
            }
            return i3;
        }
        if (iMax < 1664) {
            return 1;
        }
        if (iMax < 4990) {
            return 2;
        }
        if (iMax <= 4990 || iMax >= 10240) {
            return iMax / 1280;
        }
        return 4;
    }

    public static int[] c(Context context, String str) throws Throwable {
        InputStream fileInputStream;
        int[] iArr = new int[2];
        InputStream inputStream = null;
        try {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                if (g(str)) {
                    fileInputStream = PictureContentResolver.a(context, Uri.parse(str));
                } else if (f(str)) {
                    fileInputStream = context.getResources().getAssets().open(str.substring(22));
                } else {
                    fileInputStream = new FileInputStream(str);
                }
                try {
                    BitmapFactory.decodeStream(fileInputStream, null, options);
                    iArr[0] = options.outWidth;
                    iArr[1] = options.outHeight;
                    a(fileInputStream);
                } catch (Exception e) {
                    inputStream = fileInputStream;
                    e = e;
                    e.printStackTrace();
                    a(inputStream);
                } catch (Throwable th) {
                    inputStream = fileInputStream;
                    th = th;
                    a(inputStream);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
            return iArr;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static int[] d(int i, int i2) {
        int i3 = Target.SIZE_ORIGINAL;
        if (i == 0 && i2 == 0) {
            return new int[]{Target.SIZE_ORIGINAL, Target.SIZE_ORIGINAL};
        }
        int iB = b(i, i2);
        long jE = e();
        boolean z2 = false;
        int i4 = iB;
        int i5 = Integer.MIN_VALUE;
        while (!z2) {
            i3 = i / i4;
            i5 = i2 / i4;
            if (i3 * i5 * 4 > jE) {
                i4 *= 2;
            } else {
                z2 = true;
            }
        }
        return new int[]{i3, i5};
    }

    public static long e() {
        long j = Runtime.getRuntime().totalMemory();
        if (j > 104857600) {
            return 104857600L;
        }
        return j;
    }

    public static boolean f(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("file:///android_asset/");
    }

    public static boolean g(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("content://");
    }

    public static boolean h(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("http://") || str.startsWith("https://");
    }
}
