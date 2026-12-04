package com.mathsolvenow.panda.app.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageDecoder;
import android.net.Uri;
import android.os.Build;
import androidx.annotation.RequiresApi;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: HeifConverter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0015\u0010\u0011J'\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0011J\u001f\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/mathsolvenow/panda/app/util/HeifConverter;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", "", "isHeifFormat", "(Landroid/content/Context;Landroid/net/Uri;)Z", "Ljava/io/File;", "file", "isHeifFile", "(Ljava/io/File;)Z", "outputFile", "convertHeifToJpeg", "(Landroid/content/Context;Landroid/net/Uri;Ljava/io/File;)Z", "inputFile", "convertHeifFileToJpeg", "(Landroid/content/Context;Ljava/io/File;Ljava/io/File;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/io/File;Ljava/io/File;)Z", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HeifConverter {

    @NotNull
    public static final HeifConverter INSTANCE = new HeifConverter();

    public static final void e(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        Intrinsics.checkNotNullParameter(imageDecoder, "decoder");
        Intrinsics.checkNotNullParameter(imageInfo, "info");
        Intrinsics.checkNotNullParameter(source, "source");
        com.bumptech.glide.load.resource.a.a(imageDecoder, 1);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0061 A[Catch: all -> 0x0054, Exception -> 0x0057, TRY_LEAVE, TryCatch #6 {Exception -> 0x0057, all -> 0x0054, blocks: (B:5:0x000e, B:7:0x0014, B:9:0x0025, B:11:0x002e, B:13:0x0038, B:22:0x005d, B:23:0x0060, B:24:0x0061, B:8:0x0019, B:20:0x005b), top: B:51:0x000e, inners: #3, #5 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /*  JADX ERROR: JadxRuntimeException in pass: SimplifyVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v10 int, still in use, count: 1, list:
          (r2v10 int) from MOVE (r2v16 ??) = (r2v10 int) A[SYNTHETIC]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyIf(SimplifyVisitor.java:298)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyInsn(SimplifyVisitor.java:138)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyBlock(SimplifyVisitor.java:86)
        	at jadx.core.dex.visitors.SimplifyVisitor.visit(SimplifyVisitor.java:71)
        */
    public final boolean b(java.io.File r7, java.io.File r8) throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.String r0 = "HeifConverter"
            r1 = 0
            r2 = 0
            java.lang.String r7 = r7.getAbsolutePath()     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            android.graphics.Bitmap r7 = android.graphics.BitmapFactory.decodeFile(r7)     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            if (r7 == 0) goto L61
            boolean r3 = r7.isRecycled()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57
            if (r3 != 0) goto L61
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57
            r3.<init>(r8)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57
            android.graphics.Bitmap$CompressFormat r4 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.lang.Throwable -> L5a
            r5 = 90
            r7.compress(r4, r5, r3)     // Catch: java.lang.Throwable -> L5a
            r3.flush()     // Catch: java.lang.Throwable -> L5a
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L5a
            kotlin.io.CloseableKt.closeFinally(r3, r2)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57
            boolean r2 = r8.exists()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57
            if (r2 == 0) goto L68
            long r2 = r8.length()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L68
            com.mathsolvenow.libbase.util.LogUtils r2 = com.mathsolvenow.libbase.util.LogUtils.INSTANCE     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57
            java.lang.String r8 = r8.getAbsolutePath()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57
            r3.<init>()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57
            java.lang.String r4 = "Successfully converted HEIF file to JPEG with BitmapFactory: "
            r3.append(r4)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57
            r3.append(r8)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57
            java.lang.String r8 = r3.toString()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57
            r2.debugInfo(r0, r8)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57
            r1 = 1
            goto L68
        L54:
            r8 = move-exception
            r2 = r7
            goto L9d
        L57:
            r8 = move-exception
            r2 = r7
            goto L77
        L5a:
            r8 = move-exception
            throw r8     // Catch: java.lang.Throwable -> L5c
        L5c:
            r2 = move-exception
            kotlin.io.CloseableKt.closeFinally(r3, r8)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57
            throw r2     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57
        L61:
            com.mathsolvenow.libbase.util.LogUtils r8 = com.mathsolvenow.libbase.util.LogUtils.INSTANCE     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57
            java.lang.String r2 = "BitmapFactory failed to decode HEIF file (may not be supported on this device)"
            r8.debugInfo(r0, r2)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57
        L68:
            if (r7 == 0) goto L9c
            boolean r8 = r7.isRecycled()
            if (r8 != 0) goto L9c
            r7.recycle()
            goto L9c
        L74:
            r8 = move-exception
            goto L9d
        L76:
            r8 = move-exception
        L77:
            com.mathsolvenow.libbase.util.LogUtils r7 = com.mathsolvenow.libbase.util.LogUtils.INSTANCE     // Catch: java.lang.Throwable -> L74
            java.lang.String r8 = r8.getMessage()     // Catch: java.lang.Throwable -> L74
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L74
            r3.<init>()     // Catch: java.lang.Throwable -> L74
            java.lang.String r4 = "BitmapFactory file conversion failed: "
            r3.append(r4)     // Catch: java.lang.Throwable -> L74
            r3.append(r8)     // Catch: java.lang.Throwable -> L74
            java.lang.String r8 = r3.toString()     // Catch: java.lang.Throwable -> L74
            r7.debugInfo(r0, r8)     // Catch: java.lang.Throwable -> L74
            if (r2 == 0) goto L9c
            boolean r7 = r2.isRecycled()
            if (r7 != 0) goto L9c
            r2.recycle()
        L9c:
            return r1
        L9d:
            if (r2 == 0) goto La8
            boolean r7 = r2.isRecycled()
            if (r7 != 0) goto La8
            r2.recycle()
        La8:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mathsolvenow.panda.app.util.HeifConverter.b(java.io.File, java.io.File):boolean");
    }

    public final boolean c(Context context, Uri uri, File outputFile) throws Throwable {
        boolean z = false;
        Bitmap bitmap = null;
        try {
            try {
                InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                if (inputStreamOpenInputStream == null) {
                    return false;
                }
                try {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream);
                    try {
                        Unit unit = Unit.INSTANCE;
                        try {
                            CloseableKt.closeFinally(inputStreamOpenInputStream, (Throwable) null);
                            if (bitmapDecodeStream == null || bitmapDecodeStream.isRecycled()) {
                                LogUtils.INSTANCE.debugInfo("HeifConverter", "BitmapFactory failed to decode HEIF (may not be supported on this device)");
                            } else {
                                FileOutputStream fileOutputStream = new FileOutputStream(outputFile);
                                try {
                                    bitmapDecodeStream.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                                    fileOutputStream.flush();
                                    CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                                    if (outputFile.exists() && outputFile.length() > 0) {
                                        LogUtils.INSTANCE.debugInfo("HeifConverter", "Successfully converted HEIF to JPEG with BitmapFactory: " + outputFile.getAbsolutePath());
                                        z = true;
                                    }
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        CloseableKt.closeFinally(fileOutputStream, th);
                                        throw th2;
                                    }
                                }
                            }
                            if (bitmapDecodeStream != null && !bitmapDecodeStream.isRecycled()) {
                                bitmapDecodeStream.recycle();
                            }
                        } catch (Exception e) {
                            e = e;
                            bitmap = bitmapDecodeStream;
                            LogUtils.INSTANCE.debugInfo("HeifConverter", "BitmapFactory conversion failed: " + e.getMessage());
                            if (bitmap != null) {
                                bitmap.recycle();
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            bitmap = bitmapDecodeStream;
                            if (bitmap != null && !bitmap.isRecycled()) {
                                bitmap.recycle();
                            }
                            throw th;
                        }
                        return z;
                    } catch (Throwable th4) {
                        th = th4;
                        bitmap = bitmapDecodeStream;
                        try {
                            throw th;
                        } catch (Throwable th5) {
                            CloseableKt.closeFinally(inputStreamOpenInputStream, th);
                            throw th5;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Exception e2) {
                e = e2;
            }
            return z;
        } catch (Throwable th7) {
            th = th7;
        }
        LogUtils.INSTANCE.debugInfo("HeifConverter", "BitmapFactory conversion failed: " + e.getMessage());
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
    }

    public final boolean convertHeifFileToJpeg(@NotNull Context context, @NotNull File inputFile, @NotNull File outputFile) throws Throwable {
        boolean zB;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inputFile, "inputFile");
        Intrinsics.checkNotNullParameter(outputFile, "outputFile");
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                Uri uriFromFile = Uri.fromFile(inputFile);
                Intrinsics.checkNotNull(uriFromFile);
                zB = d(context, uriFromFile, outputFile);
            } else {
                zB = b(inputFile, outputFile);
            }
            return zB;
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("HeifConverter", "Failed to convert HEIF file: " + e.getMessage());
            FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
            Pair pair = TuplesKt.to("error_type", e.getClass().getSimpleName());
            String message = e.getMessage();
            if (message == null) {
                message = "unknown";
            }
            firebaseLogger.logEvent("Heif_Convert_Failed", MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("error_message", message), TuplesKt.to("api_level", Integer.valueOf(Build.VERSION.SDK_INT))}));
            return false;
        }
    }

    public final boolean convertHeifToJpeg(@NotNull Context context, @NotNull Uri uri, @NotNull File outputFile) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(outputFile, "outputFile");
        try {
            return Build.VERSION.SDK_INT >= 28 ? d(context, uri, outputFile) : c(context, uri, outputFile);
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("HeifConverter", "Failed to convert HEIF: " + e.getMessage());
            FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
            Pair pair = TuplesKt.to("error_type", e.getClass().getSimpleName());
            String message = e.getMessage();
            if (message == null) {
                message = "unknown";
            }
            firebaseLogger.logEvent("Heif_Convert_Failed", MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("error_message", message), TuplesKt.to("api_level", Integer.valueOf(Build.VERSION.SDK_INT))}));
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    @RequiresApi(28)
    public final boolean d(Context context, Uri uri, File outputFile) throws Throwable {
        long length;
        boolean z = false;
        ?? r2 = 0;
         = 0;
        ?? r3 = 0;
        Bitmap bitmap = null;
        try {
            try {
                ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(context.getContentResolver(), uri);
                Intrinsics.checkNotNullExpressionValue(sourceCreateSource, "createSource(...)");
                Bitmap bitmapA = androidx.core.graphics.c.a(sourceCreateSource, new ImageDecoder.OnHeaderDecodedListener() { // from class: com.mathsolvenow.panda.app.util.g
                    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
                    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                        HeifConverter.e(imageDecoder, imageInfo, source);
                    }
                });
                try {
                    if (!bitmapA.isRecycled()) {
                        FileOutputStream fileOutputStream = new FileOutputStream(outputFile);
                        try {
                            bitmapA.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                            fileOutputStream.flush();
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                            if (outputFile.exists()) {
                                length = outputFile.length();
                                if (length > 0) {
                                    r3 = length;
                                    LogUtils.INSTANCE.debugInfo("HeifConverter", "Successfully converted HEIF to JPEG: " + outputFile.getAbsolutePath());
                                    String str = "Heif_Convert_Success";
                                    FirebaseLogger.INSTANCE.logEvent("Heif_Convert_Success", MapsKt.mapOf(new Pair[]{TuplesKt.to("output_size", Long.valueOf(outputFile.length())), TuplesKt.to("bitmap_width", Integer.valueOf(bitmapA.getWidth())), TuplesKt.to("bitmap_height", Integer.valueOf(bitmapA.getHeight()))}));
                                    z = true;
                                    r3 = str;
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(fileOutputStream, th);
                                throw th2;
                            }
                        }
                    }
                    r3 = length;
                    r2 = r3;
                    if (!bitmapA.isRecycled()) {
                        bitmapA.recycle();
                        r2 = r3;
                    }
                } catch (Exception e) {
                    e = e;
                    bitmap = bitmapA;
                    LogUtils.INSTANCE.debugInfo("HeifConverter", "ImageDecoder conversion failed: " + e.getMessage());
                    r2 = bitmap;
                    if (bitmap != null && !bitmap.isRecycled()) {
                        r2 = bitmap;
                        bitmap.recycle();
                        r2 = bitmap;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    r2 = bitmapA;
                    if (r2 != 0 && !r2.isRecycled()) {
                        r2.recycle();
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Exception e2) {
            e = e2;
        }
        r2 = bitmap;
        return z;
    }

    public final boolean isHeifFile(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        if (!file.exists() || file.length() < 12) {
            return false;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[12];
            fileInputStream.read(bArr);
            fileInputStream.close();
            String str = new String(bArr, Charsets.ISO_8859_1);
            return StringsKt.contains(str, "ftyp", true) || StringsKt.contains(str, "heic", true) || StringsKt.contains(str, "heif", true) || StringsKt.contains(str, "mif1", true);
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("HeifConverter", "Failed to check HEIF header: " + e.getMessage());
            return false;
        }
    }

    public final boolean isHeifFormat(@NotNull Context context, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String mimeType = UriIO.INSTANCE.getMimeType(context, uri);
        if (mimeType != null) {
            return StringsKt.equals(mimeType, "image/heif", true) || StringsKt.equals(mimeType, "image/heic", true) || StringsKt.equals(mimeType, "image/heif-sequence", true);
        }
        return false;
    }
}
