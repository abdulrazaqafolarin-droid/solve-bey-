package com.flyjingfish.openimagelib.utils;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.blankj.utilcode.constant.MemoryConstants;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class FileUtils {
    /* JADX WARN: Code duplicated, block: B:25:0x0038 A[Catch: IOException -> 0x003b, TRY_LEAVE, TryCatch #8 {IOException -> 0x003b, blocks: (B:23:0x0033, B:25:0x0038), top: B:40:0x0033 }] */
    public static boolean b(File file, File file2) throws Throwable {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[MemoryConstants.KB];
                    while (true) {
                        int i = fileInputStream2.read(bArr);
                        if (i > 0) {
                            fileOutputStream.write(bArr, 0, i);
                        } else {
                            try {
                                break;
                            } catch (IOException unused) {
                            }
                        }
                    }
                    fileInputStream2.close();
                    fileOutputStream.close();
                    return true;
                } catch (Exception unused2) {
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused3) {
                            return false;
                        }
                    }
                    if (fileOutputStream == null) {
                        return false;
                    }
                    fileOutputStream.close();
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                        } catch (IOException unused4) {
                            throw th;
                        }
                    } else if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    throw th;
                }
            } catch (Exception unused5) {
                fileOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = null;
            }
        } catch (Exception unused6) {
            fileOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }

    public static String c(Context context, File file) {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(context.getApplicationContext(), Uri.fromFile(file));
        return MimeTypeMap.getSingleton().getExtensionFromMimeType(mediaMetadataRetriever.extractMetadata(12));
    }

    public static void e(ContentResolver contentResolver, Uri uri) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("is_pending", (Integer) 0);
        contentResolver.update(uri, contentValues, null, null);
    }

    public static String f(Context context, File file, boolean z2) throws Throwable {
        String strC;
        BufferedInputStream bufferedInputStream;
        OutputStream outputStreamOpenOutputStream;
        String str = System.currentTimeMillis() + "";
        String absolutePath = file.getAbsolutePath();
        OutputStream outputStream = null;
        if (z2) {
            try {
                strC = c(context, file);
            } catch (Throwable unused) {
                strC = null;
            }
            if (TextUtils.isEmpty(strC)) {
                strC = "mp4";
            }
        } else {
            strC = BitmapUtils.getImageTypeWithMime(context, absolutePath);
        }
        String str2 = str + '.' + strC;
        if (Build.VERSION.SDK_INT < 29) {
            String str3 = Environment.getExternalStorageDirectory().toString() + "/" + Environment.DIRECTORY_DCIM + "/Camera/";
            File file2 = new File(str3);
            if (!file2.exists() && !file2.mkdirs()) {
                return null;
            }
            File file3 = new File(str3 + str2);
            if (!(!file3.exists() ? b(file, file3) : true)) {
                return null;
            }
            new SingleMediaScanner(context, file3.getAbsolutePath(), new SingleMediaScanner.ScanListener() { // from class: com.flyjingfish.openimagelib.utils.a
                @Override // com.flyjingfish.openimagelib.utils.SingleMediaScanner.ScanListener
                public final void onScanFinish() {
                    FileUtils.d();
                }
            });
            return str3;
        }
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        StringBuilder sb = new StringBuilder();
        sb.append(z2 ? Environment.DIRECTORY_MOVIES : Environment.DIRECTORY_PICTURES);
        sb.append("/");
        String string = sb.toString();
        contentValues.put("description", str2);
        contentValues.put("_display_name", str2);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(z2 ? "video/" : "image/");
        sb2.append(strC);
        contentValues.put("mime_type", sb2.toString());
        contentValues.put("title", str2);
        contentValues.put("relative_path", string);
        Uri uriInsert = contentResolver.insert(z2 ? MediaStore.Video.Media.EXTERNAL_CONTENT_URI : MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        if (uriInsert == null) {
            return null;
        }
        try {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(file.getAbsolutePath()));
            try {
                outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                if (outputStreamOpenOutputStream != null) {
                    try {
                        byte[] bArr = new byte[MemoryConstants.KB];
                        while (true) {
                            int i = bufferedInputStream.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            outputStreamOpenOutputStream.write(bArr, 0, i);
                        }
                    } catch (Exception unused2) {
                        if (outputStreamOpenOutputStream != null) {
                            try {
                                outputStreamOpenOutputStream.close();
                            } catch (Exception unused3) {
                            }
                        }
                        if (bufferedInputStream == null) {
                            return null;
                        }
                        try {
                            bufferedInputStream.close();
                            return null;
                        } catch (Exception unused4) {
                            return null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        outputStream = outputStreamOpenOutputStream;
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Exception unused5) {
                            }
                        }
                        if (bufferedInputStream == null) {
                            throw th;
                        }
                        try {
                            bufferedInputStream.close();
                            throw th;
                        } catch (Exception unused6) {
                            throw th;
                        }
                    }
                }
                e(contentResolver, uriInsert);
                if (outputStreamOpenOutputStream != null) {
                    try {
                        outputStreamOpenOutputStream.close();
                    } catch (Exception unused7) {
                    }
                }
                try {
                    bufferedInputStream.close();
                } catch (Exception unused8) {
                }
                return string;
            } catch (Exception unused9) {
                outputStreamOpenOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception unused10) {
            outputStreamOpenOutputStream = null;
            bufferedInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            bufferedInputStream = null;
        }
    }

    public static /* synthetic */ void d() {
    }
}
