package com.flyjingfish.openimagelib.utils;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class BitmapUtils {
    public static void close(@Nullable Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public static int computeSize(int i, int i2) {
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

    public static InputStream getContentResolverOpenInputStream(Context context, Uri uri) {
        try {
            return context.getContentResolver().openInputStream(uri);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static int[] getImageSize(Context context, String str) throws Throwable {
        InputStream fileInputStream;
        int[] iArr = new int[2];
        InputStream inputStream = null;
        try {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                if (isContent(str)) {
                    fileInputStream = getContentResolverOpenInputStream(context, Uri.parse(str));
                } else if (isAsset(str)) {
                    fileInputStream = context.getResources().getAssets().open(str.substring(22));
                } else {
                    fileInputStream = new FileInputStream(str);
                }
                try {
                    BitmapFactory.decodeStream(fileInputStream, null, options);
                    iArr[0] = options.outWidth;
                    iArr[1] = options.outHeight;
                    close(fileInputStream);
                } catch (Exception e) {
                    inputStream = fileInputStream;
                    e = e;
                    e.printStackTrace();
                    close(inputStream);
                } catch (Throwable th) {
                    inputStream = fileInputStream;
                    th = th;
                    close(inputStream);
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

    public static String getImageTypeWithMime(Context context, String str) throws Throwable {
        String str2;
        String str3;
        InputStream fileInputStream;
        InputStream inputStream = null;
        try {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                if (isContent(str)) {
                    fileInputStream = getContentResolverOpenInputStream(context, Uri.parse(str));
                } else if (isAsset(str)) {
                    fileInputStream = context.getResources().getAssets().open(str.substring(22));
                } else {
                    fileInputStream = new FileInputStream(str);
                }
                try {
                    try {
                        BitmapFactory.decodeStream(fileInputStream, null, options);
                        str3 = options.outMimeType;
                        try {
                            Log.d("ImageUtil", "getImageTypeWithMime: path = " + str + ", type1 = " + str3);
                            close(fileInputStream);
                        } catch (Exception e) {
                            inputStream = fileInputStream;
                            e = e;
                            str2 = str3;
                            e.printStackTrace();
                            close(inputStream);
                            str3 = str2;
                        }
                    } catch (Exception e2) {
                        str2 = "";
                        inputStream = fileInputStream;
                        e = e2;
                    }
                } catch (Throwable th) {
                    inputStream = fileInputStream;
                    th = th;
                    close(inputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e3) {
            e = e3;
            str2 = "";
        }
        String strSubstring = TextUtils.isEmpty(str3) ? "" : str3.substring(6);
        Log.d("ImageUtil", "getImageTypeWithMime: path = " + str + ", type2 = " + strSubstring);
        return strSubstring;
    }

    public static int[] getMaxImageSize(int i, int i2) {
        boolean z2 = false;
        if (i == 0 && i2 == 0) {
            return new int[]{0, 0};
        }
        int iComputeSize = computeSize(i, i2);
        long totalMemory = getTotalMemory();
        int i3 = 0;
        int i4 = iComputeSize;
        int i5 = 0;
        while (!z2) {
            i5 = i / i4;
            i3 = i2 / i4;
            if (i5 * i3 * 4 > totalMemory) {
                i4 *= 2;
            } else {
                z2 = true;
            }
        }
        return new int[]{i5, i3};
    }

    public static int getMaxInSampleSize(int i, int i2) {
        if (i == 0 && i2 == 0) {
            return 1;
        }
        int iComputeSize = computeSize(i, i2);
        long totalMemory = getTotalMemory();
        boolean z2 = false;
        while (!z2) {
            if ((i / iComputeSize) * (i2 / iComputeSize) * 4 > totalMemory) {
                iComputeSize *= 2;
            } else {
                z2 = true;
            }
        }
        return iComputeSize;
    }

    public static long getTotalMemory() {
        long j = Runtime.getRuntime().totalMemory();
        if (j > 104857600) {
            return 104857600L;
        }
        return j;
    }

    public static boolean isAsset(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("file:///android_asset/");
    }

    public static boolean isContent(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("content://");
    }

    public static boolean isWeb(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("http://") || str.startsWith("https://");
    }
}
