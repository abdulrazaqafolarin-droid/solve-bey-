package com.mathsolvenow.panda.ui.appweb;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.io.File;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TutorImageStore.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0013\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/TutorImageStore;", "", "<init>", "()V", "", "needsLegacyPermission", "()Z", "Landroid/content/Context;", "context", "", "base64", "save", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "", "bytes", RewardPlus.NAME, "mime", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;[BLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "a", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTutorImageStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TutorImageStore.kt\ncom/mathsolvenow/panda/ui/appweb/TutorImageStore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,64:1\n1#2:65\n*E\n"})
public final class TutorImageStore {

    @NotNull
    public static final TutorImageStore INSTANCE = new TutorImageStore();

    public final String a(Context context, byte[] bytes, String name, String mime) {
        File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Solvely");
        if (!file.exists() && !file.mkdirs()) {
            return "image_save_failed";
        }
        File file2 = new File(file, name);
        FilesKt.writeBytes(file2, bytes);
        MediaScannerConnection.scanFile(context, new String[]{file2.getAbsolutePath()}, new String[]{mime}, null);
        return null;
    }

    public final String b(Context context, byte[] bytes, String name, String mime) {
        Object obj;
        Unit unit;
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", name);
        contentValues.put("mime_type", mime);
        contentValues.put("relative_path", "Pictures/Solvely");
        boolean z = true;
        contentValues.put("is_pending", (Integer) 1);
        Uri uriInsert = contentResolver.insert(MediaStore.Images.Media.getContentUri("external_primary"), contentValues);
        if (uriInsert == null) {
            return "image_save_failed";
        }
        try {
            Result.Companion companion = Result.Companion;
            OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
            if (outputStreamOpenOutputStream != null) {
                try {
                    outputStreamOpenOutputStream.write(bytes);
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(outputStreamOpenOutputStream, (Throwable) null);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(outputStreamOpenOutputStream, th);
                        throw th2;
                    }
                }
            } else {
                unit = null;
            }
            if (unit == null) {
                z = false;
            }
            obj = Result.constructor-impl(Boolean.valueOf(z));
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.isFailure-impl(obj)) {
            obj = bool;
        }
        if (!((Boolean) obj).booleanValue()) {
            contentResolver.delete(uriInsert, null, null);
            return "image_save_failed";
        }
        ContentValues contentValues2 = new ContentValues();
        contentValues2.put("is_pending", (Integer) 0);
        Unit unit3 = Unit.INSTANCE;
        contentResolver.update(uriInsert, contentValues2, null, null);
        return null;
    }

    public final boolean needsLegacyPermission() {
        return Build.VERSION.SDK_INT < 29;
    }

    @Nullable
    public final String save(@NotNull Context context, @NotNull String base64) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(base64, "base64");
        Pair<byte[], String> pairDecodeImage = AppWebBridge.INSTANCE.decodeImage(base64);
        if (pairDecodeImage == null) {
            return "invalid_image";
        }
        byte[] bArr = (byte[]) pairDecodeImage.component1();
        String str = (String) pairDecodeImage.component2();
        String str2 = "Solvely_" + System.currentTimeMillis() + "." + StringsKt.replace$default(StringsKt.substringAfter$default(str, '/', (String) null, 2, (Object) null), "jpeg", "jpg", false, 4, (Object) null);
        try {
            return needsLegacyPermission() ? a(context, bArr, str2, str) : b(context, bArr, str2, str);
        } catch (Exception e) {
            LogUtils.INSTANCE.warnInfo("TutorImageStore", "save image failed: " + e.getClass().getSimpleName());
            return "image_save_failed";
        }
    }
}
