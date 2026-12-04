package com.mathsolvenow.panda.app.util;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mbridge.msdk.MBridgeConstans;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UriIO.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/app/util/UriIO;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", "", "getDisplayName", "(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;", "getMimeType", "", "isGif", "(Landroid/content/Context;Landroid/net/Uri;)Z", "subDir", "Ljava/io/File;", "toCacheFile", "(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;)Ljava/io/File;", "Ljava/io/InputStream;", "input", "Ljava/io/FileOutputStream;", "output", "", "a", "(Ljava/io/InputStream;Ljava/io/FileOutputStream;)V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UriIO {

    @NotNull
    public static final UriIO INSTANCE = new UriIO();

    public final void a(InputStream input, FileOutputStream output) throws IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int i = input.read(bArr);
            if (i <= 0) {
                output.flush();
                return;
            }
            output.write(bArr, 0, i);
        }
    }

    @Nullable
    public final String getDisplayName(@NotNull Context context, @NotNull Uri uri) {
        Cursor cursorQuery;
        int columnIndex;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String string = null;
        try {
            cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst() && (columnIndex = cursorQuery.getColumnIndex("_display_name")) >= 0) {
                        string = cursorQuery.getString(columnIndex);
                    }
                } catch (Throwable unused) {
                    if (cursorQuery != null) {
                    }
                    return string;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        return string;
    }

    @Nullable
    public final String getMimeType(@NotNull Context context, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String type = context.getContentResolver().getType(uri);
        if (type != null && type.length() != 0) {
            return type;
        }
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(uri.toString());
        if (fileExtensionFromUrl == null || fileExtensionFromUrl.length() == 0) {
            return null;
        }
        return MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
    }

    public final boolean isGif(@NotNull Context context, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String mimeType = getMimeType(context, uri);
        return mimeType != null && StringsKt.equals(mimeType, "image/gif", true);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0249 A[Catch: Exception -> 0x0238, SecurityException -> 0x023b, FileNotFoundException -> 0x0242, TryCatch #23 {FileNotFoundException -> 0x0242, SecurityException -> 0x023b, Exception -> 0x0238, blocks: (B:91:0x01d2, B:94:0x01f1, B:96:0x0217, B:99:0x0224, B:109:0x0268, B:111:0x0273, B:114:0x0282, B:116:0x0288, B:118:0x0290, B:120:0x029e, B:121:0x02a1, B:123:0x02c4, B:112:0x027a, B:108:0x0249, B:137:0x02fc, B:139:0x0355, B:158:0x0389, B:159:0x038c), top: B:234:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0273 A[Catch: Exception -> 0x0238, SecurityException -> 0x023b, FileNotFoundException -> 0x0242, TryCatch #23 {FileNotFoundException -> 0x0242, SecurityException -> 0x023b, Exception -> 0x0238, blocks: (B:91:0x01d2, B:94:0x01f1, B:96:0x0217, B:99:0x0224, B:109:0x0268, B:111:0x0273, B:114:0x0282, B:116:0x0288, B:118:0x0290, B:120:0x029e, B:121:0x02a1, B:123:0x02c4, B:112:0x027a, B:108:0x0249, B:137:0x02fc, B:139:0x0355, B:158:0x0389, B:159:0x038c), top: B:234:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:112:0x027a A[Catch: Exception -> 0x0238, SecurityException -> 0x023b, FileNotFoundException -> 0x0242, TryCatch #23 {FileNotFoundException -> 0x0242, SecurityException -> 0x023b, Exception -> 0x0238, blocks: (B:91:0x01d2, B:94:0x01f1, B:96:0x0217, B:99:0x0224, B:109:0x0268, B:111:0x0273, B:114:0x0282, B:116:0x0288, B:118:0x0290, B:120:0x029e, B:121:0x02a1, B:123:0x02c4, B:112:0x027a, B:108:0x0249, B:137:0x02fc, B:139:0x0355, B:158:0x0389, B:159:0x038c), top: B:234:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:168:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:170:0x0404  */
    /* JADX WARN: Code duplicated, block: B:173:0x041d  */
    /* JADX WARN: Code duplicated, block: B:179:0x0465  */
    /* JADX WARN: Code duplicated, block: B:180:0x0468  */
    /* JADX WARN: Code duplicated, block: B:183:0x0480  */
    /* JADX WARN: Code duplicated, block: B:188:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:191:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:194:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:195:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:198:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:201:0x050a  */
    /* JADX WARN: Code duplicated, block: B:71:0x017e  */
    /* JADX WARN: Code duplicated, block: B:76:0x018b  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ef  */
    /* JADX WARN: Instruction removed from duplicated block: B:108:0x0249, please report this as an issue */
    @Nullable
    public final File toCacheFile(@NotNull Context context, @NotNull Uri uri, @NotNull String subDir) throws Throwable {
        String str;
        String message;
        String str2;
        String message2;
        String str3;
        String scheme;
        String authority;
        String path;
        String str4;
        String message3;
        Throwable th;
        boolean z;
        boolean z2;
        LogUtils logUtils;
        String str5;
        File file;
        boolean zConvertHeifFileToJpeg;
        String str6 = "uri_authority";
        String str7 = "uri_scheme";
        String str8 = "error_message";
        String str9 = "unknown";
        String str10 = "context_type";
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(subDir, "subDir");
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        firebaseLogger.logEvent("UriIO_to_Cache", MapsKt.mapOf(TuplesKt.to("uri", uri.toString())));
        File file2 = new File(context.getCacheDir(), subDir);
        String str11 = "UriIO";
        if (!file2.exists() && !file2.mkdirs()) {
            LogUtils.INSTANCE.debugInfo("UriIO", "Failed to create cache directory: " + file2.getAbsolutePath());
            firebaseLogger.logEvent("UriIO_CreateDir_Failed", MapsKt.mapOf(TuplesKt.to(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, file2.getAbsolutePath())));
            return null;
        }
        String displayName = getDisplayName(context, uri);
        String str12 = "UriIO";
        if (displayName == null) {
            displayName = System.currentTimeMillis() + ".jpg";
        }
        File file3 = new File(file2, displayName);
        try {
            try {
                try {
                    InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                    try {
                        try {
                            if (inputStreamOpenInputStream != null) {
                                str9 = "unknown";
                                str11 = str12;
                                try {
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file3);
                                        try {
                                            INSTANCE.a(inputStreamOpenInputStream, fileOutputStream);
                                            Unit unit = Unit.INSTANCE;
                                            str12 = "null";
                                            try {
                                                CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                                                try {
                                                    try {
                                                        CloseableKt.closeFinally(inputStreamOpenInputStream, (Throwable) null);
                                                        if (file3.exists() && file3.length() > 0) {
                                                            String mimeType = getMimeType(context, uri);
                                                            if (mimeType == null) {
                                                                z = false;
                                                                if (z) {
                                                                    z2 = false;
                                                                } else {
                                                                    z2 = false;
                                                                }
                                                                if (z) {
                                                                }
                                                                str6 = "uri_authority";
                                                                str7 = "uri_scheme";
                                                                logUtils = LogUtils.INSTANCE;
                                                                String absolutePath = file3.getAbsolutePath();
                                                                str = "error_message";
                                                                StringBuilder sb = new StringBuilder();
                                                                sb.append("Detected HEIF format, converting to JPEG: ");
                                                                sb.append(absolutePath);
                                                                logUtils.debugInfo(str11, sb.toString());
                                                                Pair pair = TuplesKt.to("uri", uri.toString());
                                                                if (mimeType == null) {
                                                                    mimeType = str9;
                                                                }
                                                                firebaseLogger.logEvent("UriIO_Heif_Detected", MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("mime_type", mimeType), TuplesKt.to("detected_by_header", Boolean.valueOf(z2))}));
                                                                if (StringsKt.equals(FilesKt.getExtension(file3), "jpg", true)) {
                                                                    str5 = FilesKt.getNameWithoutExtension(file3) + "_converted_" + System.currentTimeMillis() + ".jpg";
                                                                } else {
                                                                    str5 = FilesKt.getNameWithoutExtension(file3) + "_converted_" + System.currentTimeMillis() + ".jpg";
                                                                }
                                                                file = new File(file3.getParent(), str5);
                                                                if (z) {
                                                                    zConvertHeifFileToJpeg = HeifConverter.INSTANCE.convertHeifToJpeg(context, uri, file);
                                                                } else {
                                                                    zConvertHeifFileToJpeg = HeifConverter.INSTANCE.convertHeifFileToJpeg(context, file3, file);
                                                                }
                                                                if (zConvertHeifFileToJpeg) {
                                                                }
                                                                logUtils.debugInfo(str11, "HEIF conversion failed, keeping original file");
                                                                firebaseLogger.logEvent("UriIO_Heif_Convert_Failed", MapsKt.mapOf(TuplesKt.to("uri", uri.toString())));
                                                                return file3;
                                                            }
                                                            try {
                                                                if (StringsKt.equals(mimeType, "image/heif", true) || StringsKt.equals(mimeType, "image/heic", true) || StringsKt.equals(mimeType, "image/heif-sequence", true)) {
                                                                    z = true;
                                                                } else {
                                                                    z = false;
                                                                }
                                                                if (z || !HeifConverter.INSTANCE.isHeifFile(file3)) {
                                                                    z2 = false;
                                                                } else {
                                                                    z2 = true;
                                                                }
                                                                if (z && !z2) {
                                                                    LogUtils logUtils2 = LogUtils.INSTANCE;
                                                                    String absolutePath2 = file3.getAbsolutePath();
                                                                    try {
                                                                        logUtils2.debugInfo(str11, "Successfully copied uri to cache: " + absolutePath2 + ", size: " + file3.length());
                                                                        return file3;
                                                                    } catch (FileNotFoundException e) {
                                                                        e = e;
                                                                        str10 = "context_type";
                                                                        LogUtils.INSTANCE.debugInfo(str11, "FileNotFoundException for uri: " + uri + ", error: " + e.getMessage());
                                                                        FirebaseLogger firebaseLogger2 = FirebaseLogger.INSTANCE;
                                                                        scheme = uri.getScheme();
                                                                        if (scheme == null) {
                                                                            scheme = str12;
                                                                        }
                                                                        Pair pair2 = TuplesKt.to(str7, scheme);
                                                                        authority = uri.getAuthority();
                                                                        if (authority == null) {
                                                                            authority = str12;
                                                                        }
                                                                        Pair pair3 = TuplesKt.to(str6, authority);
                                                                        path = uri.getPath();
                                                                        if (path == null) {
                                                                            str4 = str12;
                                                                        } else {
                                                                            str4 = path;
                                                                        }
                                                                        Pair pair4 = TuplesKt.to("uri_path", str4);
                                                                        Pair pair5 = TuplesKt.to(str10, context.getClass().getSimpleName());
                                                                        message3 = e.getMessage();
                                                                        if (message3 == null) {
                                                                            message3 = str9;
                                                                        }
                                                                        firebaseLogger2.logEvent("UriIO_FileNotFound", MapsKt.mapOf(new Pair[]{pair2, pair3, pair4, pair5, TuplesKt.to(str8, message3)}));
                                                                        if (file3.exists()) {
                                                                            file3.delete();
                                                                        }
                                                                        return null;
                                                                    }
                                                                }
                                                                str6 = "uri_authority";
                                                                str7 = "uri_scheme";
                                                                try {
                                                                    logUtils = LogUtils.INSTANCE;
                                                                    String absolutePath3 = file3.getAbsolutePath();
                                                                    str = "error_message";
                                                                    try {
                                                                        StringBuilder sb2 = new StringBuilder();
                                                                        sb2.append("Detected HEIF format, converting to JPEG: ");
                                                                        sb2.append(absolutePath3);
                                                                        logUtils.debugInfo(str11, sb2.toString());
                                                                        Pair pair6 = TuplesKt.to("uri", uri.toString());
                                                                        if (mimeType == null) {
                                                                            mimeType = str9;
                                                                        }
                                                                        firebaseLogger.logEvent("UriIO_Heif_Detected", MapsKt.mapOf(new Pair[]{pair6, TuplesKt.to("mime_type", mimeType), TuplesKt.to("detected_by_header", Boolean.valueOf(z2))}));
                                                                        if (StringsKt.equals(FilesKt.getExtension(file3), "jpg", true) || StringsKt.equals(FilesKt.getExtension(file3), "jpeg", true)) {
                                                                            str5 = FilesKt.getNameWithoutExtension(file3) + "_converted_" + System.currentTimeMillis() + ".jpg";
                                                                        } else {
                                                                            str5 = FilesKt.getNameWithoutExtension(file3) + ".jpg";
                                                                        }
                                                                        file = new File(file3.getParent(), str5);
                                                                        if (z) {
                                                                            zConvertHeifFileToJpeg = HeifConverter.INSTANCE.convertHeifToJpeg(context, uri, file);
                                                                        } else {
                                                                            zConvertHeifFileToJpeg = HeifConverter.INSTANCE.convertHeifFileToJpeg(context, file3, file);
                                                                        }
                                                                        if (zConvertHeifFileToJpeg || !file.exists() || file.length() <= 0) {
                                                                            logUtils.debugInfo(str11, "HEIF conversion failed, keeping original file");
                                                                            firebaseLogger.logEvent("UriIO_Heif_Convert_Failed", MapsKt.mapOf(TuplesKt.to("uri", uri.toString())));
                                                                            return file3;
                                                                        }
                                                                        if (!Intrinsics.areEqual(file3.getAbsolutePath(), file.getAbsolutePath())) {
                                                                            file3.delete();
                                                                        }
                                                                        logUtils.debugInfo(str11, "Successfully converted HEIF to JPEG: " + file.getAbsolutePath() + ", size: " + file.length());
                                                                        return file;
                                                                    } catch (FileNotFoundException e2) {
                                                                        e = e2;
                                                                        str8 = str;
                                                                        str10 = "context_type";
                                                                        LogUtils.INSTANCE.debugInfo(str11, "FileNotFoundException for uri: " + uri + ", error: " + e.getMessage());
                                                                        FirebaseLogger firebaseLogger3 = FirebaseLogger.INSTANCE;
                                                                        scheme = uri.getScheme();
                                                                        if (scheme == null) {
                                                                            scheme = str12;
                                                                        }
                                                                        Pair pair7 = TuplesKt.to(str7, scheme);
                                                                        authority = uri.getAuthority();
                                                                        if (authority == null) {
                                                                            authority = str12;
                                                                        }
                                                                        Pair pair8 = TuplesKt.to(str6, authority);
                                                                        path = uri.getPath();
                                                                        if (path == null) {
                                                                            str4 = str12;
                                                                        } else {
                                                                            str4 = path;
                                                                        }
                                                                        Pair pair9 = TuplesKt.to("uri_path", str4);
                                                                        Pair pair10 = TuplesKt.to(str10, context.getClass().getSimpleName());
                                                                        message3 = e.getMessage();
                                                                        if (message3 == null) {
                                                                            message3 = str9;
                                                                        }
                                                                        firebaseLogger3.logEvent("UriIO_FileNotFound", MapsKt.mapOf(new Pair[]{pair7, pair8, pair9, pair10, TuplesKt.to(str8, message3)}));
                                                                        if (file3.exists()) {
                                                                            file3.delete();
                                                                        }
                                                                        return null;
                                                                    } catch (SecurityException e3) {
                                                                        e = e3;
                                                                        str8 = str;
                                                                        LogUtils.INSTANCE.debugInfo(str11, "SecurityException for uri: " + uri + ", error: " + e.getMessage());
                                                                        FirebaseLogger firebaseLogger4 = FirebaseLogger.INSTANCE;
                                                                        Pair pair11 = TuplesKt.to("uri", uri.toString());
                                                                        Pair pair12 = TuplesKt.to("context_type", context.getClass().getSimpleName());
                                                                        message2 = e.getMessage();
                                                                        if (message2 == null) {
                                                                            str3 = str9;
                                                                        } else {
                                                                            str3 = message2;
                                                                        }
                                                                        firebaseLogger4.logEvent("UriIO_SecurityException", MapsKt.mapOf(new Pair[]{pair11, pair12, TuplesKt.to(str8, str3)}));
                                                                        if (file3.exists()) {
                                                                            file3.delete();
                                                                        }
                                                                        return null;
                                                                    } catch (Exception e4) {
                                                                        e = e4;
                                                                        LogUtils.INSTANCE.debugInfo(str11, "Unexpected error copying uri: " + uri + ", error: " + e.getMessage());
                                                                        FirebaseLogger firebaseLogger5 = FirebaseLogger.INSTANCE;
                                                                        Pair pair13 = TuplesKt.to("uri", uri.toString());
                                                                        Pair pair14 = TuplesKt.to("context_type", context.getClass().getSimpleName());
                                                                        Pair pair15 = TuplesKt.to("error_type", e.getClass().getSimpleName());
                                                                        message = e.getMessage();
                                                                        if (message == null) {
                                                                            str2 = str9;
                                                                        } else {
                                                                            str2 = message;
                                                                        }
                                                                        firebaseLogger5.logEvent("UriIO_UnexpectedError", MapsKt.mapOf(new Pair[]{pair13, pair14, pair15, TuplesKt.to(str, str2)}));
                                                                        if (file3.exists()) {
                                                                            file3.delete();
                                                                        }
                                                                        return null;
                                                                    }
                                                                } catch (FileNotFoundException e5) {
                                                                    e = e5;
                                                                    str10 = "context_type";
                                                                    LogUtils.INSTANCE.debugInfo(str11, "FileNotFoundException for uri: " + uri + ", error: " + e.getMessage());
                                                                    FirebaseLogger firebaseLogger6 = FirebaseLogger.INSTANCE;
                                                                    scheme = uri.getScheme();
                                                                    if (scheme == null) {
                                                                        scheme = str12;
                                                                    }
                                                                    Pair pair16 = TuplesKt.to(str7, scheme);
                                                                    authority = uri.getAuthority();
                                                                    if (authority == null) {
                                                                        authority = str12;
                                                                    }
                                                                    Pair pair17 = TuplesKt.to(str6, authority);
                                                                    path = uri.getPath();
                                                                    if (path == null) {
                                                                        str4 = str12;
                                                                    } else {
                                                                        str4 = path;
                                                                    }
                                                                    Pair pair18 = TuplesKt.to("uri_path", str4);
                                                                    Pair pair19 = TuplesKt.to(str10, context.getClass().getSimpleName());
                                                                    message3 = e.getMessage();
                                                                    if (message3 == null) {
                                                                        message3 = str9;
                                                                    }
                                                                    firebaseLogger6.logEvent("UriIO_FileNotFound", MapsKt.mapOf(new Pair[]{pair16, pair17, pair18, pair19, TuplesKt.to(str8, message3)}));
                                                                    if (file3.exists()) {
                                                                        file3.delete();
                                                                    }
                                                                    return null;
                                                                }
                                                            } catch (FileNotFoundException e6) {
                                                                e = e6;
                                                                str10 = "context_type";
                                                                LogUtils.INSTANCE.debugInfo(str11, "FileNotFoundException for uri: " + uri + ", error: " + e.getMessage());
                                                                FirebaseLogger firebaseLogger7 = FirebaseLogger.INSTANCE;
                                                                scheme = uri.getScheme();
                                                                if (scheme == null) {
                                                                    scheme = str12;
                                                                }
                                                                Pair pair110 = TuplesKt.to(str7, scheme);
                                                                authority = uri.getAuthority();
                                                                if (authority == null) {
                                                                    authority = str12;
                                                                }
                                                                Pair pair111 = TuplesKt.to(str6, authority);
                                                                path = uri.getPath();
                                                                if (path == null) {
                                                                    str4 = str12;
                                                                } else {
                                                                    str4 = path;
                                                                }
                                                                Pair pair112 = TuplesKt.to("uri_path", str4);
                                                                Pair pair113 = TuplesKt.to(str10, context.getClass().getSimpleName());
                                                                message3 = e.getMessage();
                                                                if (message3 == null) {
                                                                    message3 = str9;
                                                                }
                                                                firebaseLogger7.logEvent("UriIO_FileNotFound", MapsKt.mapOf(new Pair[]{pair110, pair111, pair112, pair113, TuplesKt.to(str8, message3)}));
                                                                if (file3.exists()) {
                                                                    file3.delete();
                                                                }
                                                                return null;
                                                            }
                                                        }
                                                        LogUtils.INSTANCE.debugInfo(str11, "File copy failed or empty: " + file3.getAbsolutePath());
                                                        firebaseLogger.logEvent("UriIO_Copy_Empty", MapsKt.mapOf(new Pair[]{TuplesKt.to("uri", uri.toString()), TuplesKt.to("file_exists", Boolean.valueOf(file3.exists())), TuplesKt.to("file_size", Long.valueOf(file3.length()))}));
                                                        if (file3.exists()) {
                                                            file3.delete();
                                                        }
                                                    } catch (SecurityException e7) {
                                                        e = e7;
                                                        LogUtils.INSTANCE.debugInfo(str11, "SecurityException for uri: " + uri + ", error: " + e.getMessage());
                                                        FirebaseLogger firebaseLogger8 = FirebaseLogger.INSTANCE;
                                                        Pair pair114 = TuplesKt.to("uri", uri.toString());
                                                        Pair pair115 = TuplesKt.to("context_type", context.getClass().getSimpleName());
                                                        message2 = e.getMessage();
                                                        if (message2 == null) {
                                                            str3 = str9;
                                                        } else {
                                                            str3 = message2;
                                                        }
                                                        firebaseLogger8.logEvent("UriIO_SecurityException", MapsKt.mapOf(new Pair[]{pair114, pair115, TuplesKt.to(str8, str3)}));
                                                        if (file3.exists()) {
                                                            file3.delete();
                                                        }
                                                    }
                                                } catch (FileNotFoundException e8) {
                                                    e = e8;
                                                    str6 = "uri_authority";
                                                    str7 = "uri_scheme";
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                th = th;
                                                try {
                                                    throw th;
                                                } catch (Throwable th3) {
                                                    CloseableKt.closeFinally(inputStreamOpenInputStream, th);
                                                    throw th3;
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            try {
                                                throw th4;
                                            } catch (Throwable th5) {
                                                try {
                                                    CloseableKt.closeFinally(fileOutputStream, th4);
                                                    throw th5;
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    th = th;
                                                    throw th;
                                                }
                                            }
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                    }
                                } catch (FileNotFoundException e9) {
                                    e = e9;
                                } catch (SecurityException e10) {
                                    e = e10;
                                } catch (Exception e11) {
                                    e = e11;
                                    LogUtils.INSTANCE.debugInfo(str11, "Unexpected error copying uri: " + uri + ", error: " + e.getMessage());
                                    FirebaseLogger firebaseLogger9 = FirebaseLogger.INSTANCE;
                                    Pair pair116 = TuplesKt.to("uri", uri.toString());
                                    Pair pair117 = TuplesKt.to("context_type", context.getClass().getSimpleName());
                                    Pair pair118 = TuplesKt.to("error_type", e.getClass().getSimpleName());
                                    message = e.getMessage();
                                    if (message == null) {
                                        str2 = str9;
                                    } else {
                                        str2 = message;
                                    }
                                    firebaseLogger9.logEvent("UriIO_UnexpectedError", MapsKt.mapOf(new Pair[]{pair116, pair117, pair118, TuplesKt.to(str, str2)}));
                                    if (file3.exists()) {
                                        file3.delete();
                                    }
                                }
                                return null;
                            }
                            try {
                                str11 = str12;
                                try {
                                    LogUtils.INSTANCE.debugInfo(str11, "openInputStream returned null for uri: " + uri);
                                    String scheme2 = uri.getScheme();
                                    if (scheme2 == null) {
                                        scheme2 = "null";
                                    }
                                    Pair pair20 = TuplesKt.to("uri_scheme", scheme2);
                                    String authority2 = uri.getAuthority();
                                    if (authority2 == null) {
                                        authority2 = "null";
                                    }
                                    try {
                                        firebaseLogger.logEvent("UriIO_OpenStream_Null", MapsKt.mapOf(new Pair[]{pair20, TuplesKt.to("uri_authority", authority2), TuplesKt.to("context_type", context.getClass().getSimpleName())}));
                                        return null;
                                    } catch (FileNotFoundException e12) {
                                        e = e12;
                                        str12 = "null";
                                        LogUtils.INSTANCE.debugInfo(str11, "FileNotFoundException for uri: " + uri + ", error: " + e.getMessage());
                                        FirebaseLogger firebaseLogger10 = FirebaseLogger.INSTANCE;
                                        scheme = uri.getScheme();
                                        if (scheme == null) {
                                            scheme = str12;
                                        }
                                        Pair pair119 = TuplesKt.to(str7, scheme);
                                        authority = uri.getAuthority();
                                        if (authority == null) {
                                            authority = str12;
                                        }
                                        Pair pair1110 = TuplesKt.to(str6, authority);
                                        path = uri.getPath();
                                        if (path == null) {
                                            str4 = str12;
                                        } else {
                                            str4 = path;
                                        }
                                        Pair pair1111 = TuplesKt.to("uri_path", str4);
                                        Pair pair1112 = TuplesKt.to(str10, context.getClass().getSimpleName());
                                        message3 = e.getMessage();
                                        if (message3 == null) {
                                            message3 = str9;
                                        }
                                        firebaseLogger10.logEvent("UriIO_FileNotFound", MapsKt.mapOf(new Pair[]{pair119, pair1110, pair1111, pair1112, TuplesKt.to(str8, message3)}));
                                        if (file3.exists()) {
                                            file3.delete();
                                        }
                                        return null;
                                    }
                                } catch (FileNotFoundException e13) {
                                    e = e13;
                                } catch (SecurityException e14) {
                                    e = e14;
                                    LogUtils.INSTANCE.debugInfo(str11, "SecurityException for uri: " + uri + ", error: " + e.getMessage());
                                    FirebaseLogger firebaseLogger11 = FirebaseLogger.INSTANCE;
                                    Pair pair1113 = TuplesKt.to("uri", uri.toString());
                                    Pair pair1114 = TuplesKt.to("context_type", context.getClass().getSimpleName());
                                    message2 = e.getMessage();
                                    if (message2 == null) {
                                        str3 = str9;
                                    } else {
                                        str3 = message2;
                                    }
                                    firebaseLogger11.logEvent("UriIO_SecurityException", MapsKt.mapOf(new Pair[]{pair1113, pair1114, TuplesKt.to(str8, str3)}));
                                    if (file3.exists()) {
                                        file3.delete();
                                    }
                                    return null;
                                } catch (Exception e15) {
                                    e = e15;
                                    str = "error_message";
                                    LogUtils.INSTANCE.debugInfo(str11, "Unexpected error copying uri: " + uri + ", error: " + e.getMessage());
                                    FirebaseLogger firebaseLogger12 = FirebaseLogger.INSTANCE;
                                    Pair pair1115 = TuplesKt.to("uri", uri.toString());
                                    Pair pair1116 = TuplesKt.to("context_type", context.getClass().getSimpleName());
                                    Pair pair1117 = TuplesKt.to("error_type", e.getClass().getSimpleName());
                                    message = e.getMessage();
                                    if (message == null) {
                                        str2 = str9;
                                    } else {
                                        str2 = message;
                                    }
                                    firebaseLogger12.logEvent("UriIO_UnexpectedError", MapsKt.mapOf(new Pair[]{pair1115, pair1116, pair1117, TuplesKt.to(str, str2)}));
                                    if (file3.exists()) {
                                        file3.delete();
                                    }
                                    return null;
                                }
                            } catch (FileNotFoundException e16) {
                                e = e16;
                                str11 = str12;
                            } catch (SecurityException e17) {
                                e = e17;
                                str11 = str12;
                            } catch (Exception e18) {
                                e = e18;
                                str11 = str12;
                            }
                        } catch (Exception e19) {
                            e = e19;
                        }
                    } catch (SecurityException e20) {
                        e = e20;
                    }
                } catch (FileNotFoundException e21) {
                    e = e21;
                    str6 = "uri_authority";
                    str7 = "uri_scheme";
                    str9 = "unknown";
                    str11 = str12;
                    str12 = "null";
                } catch (SecurityException e22) {
                    e = e22;
                    str9 = "unknown";
                    str11 = str12;
                }
            } catch (Exception e23) {
                e = e23;
                str = "error_message";
                str9 = "unknown";
                str11 = str12;
            }
        } catch (FileNotFoundException e24) {
            e = e24;
            str9 = "unknown";
            str11 = str12;
        } catch (SecurityException e25) {
            e = e25;
            str9 = "unknown";
            str11 = str12;
        }
    }
}
