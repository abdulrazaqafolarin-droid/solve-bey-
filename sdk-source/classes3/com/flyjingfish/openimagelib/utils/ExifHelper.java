package com.flyjingfish.openimagelib.utils;

import android.content.Context;
import android.database.Cursor;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import com.blankj.utilcode.constant.MemoryConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class ExifHelper {
    public static File a(Context context, InputStream inputStream) throws IOException {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        File file = new File(cacheDir, UUID.randomUUID().toString().replace("-", "") + ".jpg");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        byte[] bArr = new byte[MemoryConstants.KB];
        while (true) {
            int i = inputStream.read(bArr);
            if (i <= 0) {
                fileOutputStream.close();
                inputStream.close();
                return file;
            }
            fileOutputStream.write(bArr, 0, i);
        }
    }

    public static ExifInterface b(Context context, String str) {
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            try {
                File fileA = a(context, inputStreamOpen);
                if (fileA == null) {
                    if (inputStreamOpen == null) {
                        return null;
                    }
                    inputStreamOpen.close();
                    return null;
                }
                ExifInterface exifInterface = new ExifInterface(fileA.getAbsolutePath());
                fileA.delete();
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                return exifInterface;
            } catch (Throwable th) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
        e.printStackTrace();
        return null;
    }

    public static ExifInterface c(Context context, Uri uri) throws IOException {
        if (Build.VERSION.SDK_INT < 29) {
            String strD = d(context, uri);
            if (strD != null) {
                return new ExifInterface(strD);
            }
            return null;
        }
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream == null) {
            if (inputStreamOpenInputStream == null) {
                return null;
            }
            inputStreamOpenInputStream.close();
            return null;
        }
        try {
            ExifInterface exifInterface = new ExifInterface(inputStreamOpenInputStream);
            inputStreamOpenInputStream.close();
            return exifInterface;
        } catch (Throwable th) {
            try {
                inputStreamOpenInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static String d(Context context, Uri uri) {
        Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        try {
            if (cursorQuery.moveToFirst()) {
                return cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
            }
            return null;
        } finally {
            cursorQuery.close();
        }
    }

    public static ExifInterface getExifInterface(Context context, String str) {
        try {
            if (str.startsWith("file:///android_asset/")) {
                return b(context, str.replace("file:///android_asset/", ""));
            }
            return str.startsWith("content://") ? c(context, Uri.parse(str)) : new ExifInterface(str);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
