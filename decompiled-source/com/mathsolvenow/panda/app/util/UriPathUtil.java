package com.mathsolvenow.panda.app.util;

import android.annotation.SuppressLint;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UriPathUtil.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ)\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u000eJ5\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00102\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\b\b\u0002\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0014\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0014\u0010\nJ;\u0010\u0018\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\b2\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/mathsolvenow/panda/app/util/UriPathUtil;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", "", "getRealPathFromUri", "(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;", "subDir", "Ljava/io/File;", "resolveToReadableFile", "(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;)Ljava/io/File;", "resolveToReadableFileOfCopyFile", "", "uris", "resolveToReadableFiles", "(Landroid/content/Context;Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "selection", "", "selectionArgs", "a", "(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/net/Uri;)Z", "c", "URI_COPY_PATH", "Ljava/lang/String;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUriPathUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UriPathUtil.kt\ncom/mathsolvenow/panda/app/util/UriPathUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,201:1\n739#2,9:202\n1563#2:216\n1634#2,3:217\n37#3:211\n36#3,3:212\n1#4:215\n*S KotlinDebug\n*F\n+ 1 UriPathUtil.kt\ncom/mathsolvenow/panda/app/util/UriPathUtil\n*L\n68#1:202,9\n175#1:216\n175#1:217,3\n68#1:211\n68#1:212,3\n*E\n"})
public final class UriPathUtil {

    @NotNull
    public static final UriPathUtil INSTANCE = new UriPathUtil();

    @NotNull
    public static final String URI_COPY_PATH = "uriCopyPath";

    public static /* synthetic */ File resolveToReadableFile$default(UriPathUtil uriPathUtil, Context context, Uri uri, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = URI_COPY_PATH;
        }
        return uriPathUtil.resolveToReadableFile(context, uri, str);
    }

    public static /* synthetic */ File resolveToReadableFileOfCopyFile$default(UriPathUtil uriPathUtil, Context context, Uri uri, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = URI_COPY_PATH;
        }
        return uriPathUtil.resolveToReadableFileOfCopyFile(context, uri, str);
    }

    public static /* synthetic */ List resolveToReadableFiles$default(UriPathUtil uriPathUtil, Context context, List list, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = URI_COPY_PATH;
        }
        return uriPathUtil.resolveToReadableFiles(context, list, str);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0040  */
    public final String a(Context context, Uri uri, String selection, String[] selectionArgs) throws Throwable {
        Cursor cursorQuery;
        String[] strArr = {"_data"};
        Cursor cursor = null;
        string = null;
        string = null;
        string = null;
        String string = null;
        try {
            cursorQuery = context.getContentResolver().query(uri, strArr, selection, selectionArgs, null);
            if (cursorQuery != null) {
                try {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(strArr[0]));
                        }
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                        if (cursorQuery != null) {
                        }
                        return string;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        return string;
    }

    @SuppressLint({"NewApi"})
    public final String b(Context context, Uri uri) {
        List listEmptyList;
        if (!DocumentsContract.isDocumentUri(context, uri)) {
            if (StringsKt.equals("content", uri.getScheme(), true)) {
                return a(context, uri, null, null);
            }
            if (Intrinsics.areEqual("file", uri.getScheme())) {
                return uri.getPath();
            }
            return null;
        }
        String documentId = DocumentsContract.getDocumentId(uri);
        if (!d(uri)) {
            if (!c(uri)) {
                return null;
            }
            Uri uri2 = Uri.parse("content://downloads/public_downloads");
            Intrinsics.checkNotNull(documentId);
            Uri uriWithAppendedId = ContentUris.withAppendedId(uri2, Long.parseLong(documentId));
            Intrinsics.checkNotNullExpressionValue(uriWithAppendedId, "withAppendedId(...)");
            return a(context, uriWithAppendedId, null, null);
        }
        Intrinsics.checkNotNull(documentId);
        List listSplit = new Regex(":").split(documentId, 0);
        if (listSplit.isEmpty()) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            ListIterator listIterator = listSplit.listIterator(listSplit.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                }
            }
            listEmptyList = CollectionsKt.emptyList();
        }
        String[] strArr = {((String[]) listEmptyList.toArray(new String[0]))[1]};
        Uri uri3 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(uri3, "EXTERNAL_CONTENT_URI");
        return a(context, uri3, "_id=?", strArr);
    }

    public final boolean c(Uri uri) {
        return Intrinsics.areEqual("com.android.providers.downloads.documents", uri.getAuthority());
    }

    public final boolean d(Uri uri) {
        return Intrinsics.areEqual("com.android.providers.media.documents", uri.getAuthority());
    }

    @Nullable
    public final String getRealPathFromUri(@NotNull Context context, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return b(context, uri);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00c4  */
    @Nullable
    public final File resolveToReadableFile(@NotNull Context context, @NotNull Uri uri, @NotNull String subDir) {
        String realPathFromUri;
        File file;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(subDir, "subDir");
        LogUtils.INSTANCE.debugInfo("UriPathUtil", "Real path not available, trying cache copy for uri: " + uri);
        try {
            return UriIO.INSTANCE.toCacheFile(context, uri, subDir);
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("UriPathUtil", "Exception in resolveToReadableFile: " + e);
            FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
            Pair pair = TuplesKt.to("uri", uri.toString());
            Pair pair2 = TuplesKt.to("error_type", e.getClass().getSimpleName());
            String message = e.getMessage();
            if (message == null) {
                message = "unknown";
            }
            firebaseLogger.logEvent("UriPathUtil_Resolve_Exception", MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to("error_message", message)}));
            try {
                realPathFromUri = getRealPathFromUri(context, uri);
            } catch (Throwable th) {
                LogUtils.INSTANCE.debugInfo("UriPathUtil", "Failed to get real path for uri: " + uri + ", error: " + th.getMessage());
                realPathFromUri = null;
            }
            if (realPathFromUri != null) {
                file = new File(realPathFromUri);
                if (!file.exists() || !file.canRead() || file.length() <= 0) {
                    file = null;
                }
            } else {
                file = null;
            }
            if (file == null) {
                return null;
            }
            LogUtils.INSTANCE.debugInfo("UriPathUtil", "Using real path: " + file.getAbsolutePath());
            return file;
        }
    }

    @Nullable
    public final File resolveToReadableFileOfCopyFile(@NotNull Context context, @NotNull Uri uri, @NotNull String subDir) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(subDir, "subDir");
        try {
            return UriIO.INSTANCE.toCacheFile(context, uri, subDir);
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("UriPathUtil", "Exception in resolveToReadableFile: " + e);
            FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
            Pair pair = TuplesKt.to("uri", uri.toString());
            Pair pair2 = TuplesKt.to("error_type", e.getClass().getSimpleName());
            String message = e.getMessage();
            if (message == null) {
                message = "unknown";
            }
            firebaseLogger.logEvent("UriPathUtil_Resolve_Exception", MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to("error_message", message)}));
            return null;
        }
    }

    @NotNull
    public final List<File> resolveToReadableFiles(@NotNull Context context, @NotNull List<? extends Uri> uris, @NotNull String subDir) {
        File fileResolveToReadableFile;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uris, "uris");
        Intrinsics.checkNotNullParameter(subDir, "subDir");
        List<? extends Uri> list = uris;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            try {
                fileResolveToReadableFile = INSTANCE.resolveToReadableFile(context, (Uri) it.next(), subDir);
            } catch (Throwable unused) {
                fileResolveToReadableFile = null;
            }
            arrayList.add(fileResolveToReadableFile);
        }
        return arrayList;
    }
}
