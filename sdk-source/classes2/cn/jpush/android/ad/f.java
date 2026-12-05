package cn.jpush.android.ad;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import cn.jpush.android.helper.Logger;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class f {
    private static int a(int i2, int i3) {
        if (i2 % 2 == 1) {
            i2++;
        }
        if (i3 % 2 == 1) {
            i3++;
        }
        int iMax = Math.max(i2, i3);
        float fMin = Math.min(i2, i3) / iMax;
        if (fMin > 1.0f || fMin <= 0.5625d) {
            double d = fMin;
            if (d > 0.5625d || d <= 0.5d) {
                return (int) Math.ceil(((double) iMax) / (1280.0d / d));
            }
            int i4 = iMax / 1280;
            if (i4 == 0) {
                return 1;
            }
            return i4;
        }
        if (iMax < 1664) {
            return 1;
        }
        if (iMax < 4990) {
            return 2;
        }
        if (iMax > 4990 && iMax < 10240) {
            return 4;
        }
        int i5 = iMax / 1280;
        if (i5 == 0) {
            return 1;
        }
        return i5;
    }

    private static Bitmap.CompressFormat a(String str) {
        str.hashCode();
        return !str.equals("image/png") ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.PNG;
    }

    public static Bitmap a(String str, int i2, int i3) {
        return BitmapFactory.decodeFile(str, new BitmapFactory.Options());
    }

    public static void a(String str, String str2) {
        String str3;
        if (str == null || str2 == null) {
            str3 = "File path or URL is null.";
        } else {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            options.inSampleSize = 1;
            BitmapFactory.decodeFile(str, options);
            int iA = a(options.outWidth, options.outHeight);
            Logger.d("ImageUtils", "compressImage computeSize=" + iA);
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inSampleSize = iA;
            options2.inJustDecodeBounds = false;
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, options2);
            if (bitmapDecodeFile == null) {
                str3 = "compressImage tagBitmap is null";
            } else {
                String strA = b.a(str2);
                Logger.d("ImageUtils", "compressImage file type=" + strA);
                try {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            boolean zCompress = bitmapDecodeFile.compress(a(strA), 60, byteArrayOutputStream);
                            Logger.d("ImageUtils", "compressImage compress=" + zCompress);
                            if (!zCompress) {
                                byteArrayOutputStream.close();
                                bitmapDecodeFile.recycle();
                                return;
                            }
                            File file = new File(str);
                            if (file.exists() && !file.delete()) {
                                Logger.d("ImageUtils", "Failed to delete original file: " + str);
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream(str);
                            try {
                                fileOutputStream.write(byteArrayOutputStream.toByteArray());
                                fileOutputStream.close();
                                byteArrayOutputStream.close();
                                bitmapDecodeFile.recycle();
                                return;
                            } catch (Throwable th) {
                                try {
                                    fileOutputStream.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    } catch (Throwable th5) {
                        bitmapDecodeFile.recycle();
                        throw th5;
                    }
                } catch (IOException e) {
                    Logger.d("ImageUtils", "compressImage IOException=" + e.getMessage());
                }
            }
        }
        Logger.d("ImageUtils", str3);
    }
}
