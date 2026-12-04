package com.mathsolvenow.panda.ui.detail.v9.media;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import com.blankj.utilcode.util.ToastUtils;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.mathsolvenow.panda.R;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IllustrationVideoHelper.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001*B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001cR\u001b\u0010$\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010(¨\u0006+"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/media/IllustrationVideoHelper;", "", "<init>", "()V", "", "needsLegacyStoragePermission", "()Z", "Landroid/content/Context;", "context", "", "videoUrl", "Lcom/mathsolvenow/panda/ui/detail/v9/media/IllustrationVideoHelper$DownloadResult;", "downloadToAlbum", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "(Ljava/lang/String;)Z", "Ljava/io/File;", "file", "h", "(Landroid/content/Context;Ljava/io/File;)Z", "j", "i", "", "resId", "", CampaignEx.JSON_KEY_AD_K, "(I)V", "REASON_INVALID_URL", "Ljava/lang/String;", "REASON_NETWORK_ERROR", "REASON_PERMISSION_DENIED", "REASON_SAVE_FAILED", "a", "Lkotlin/Lazy;", "e", "()Ljava/lang/String;", "ALBUM_DIR", "Lokhttp3/OkHttpClient;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "f", "()Lokhttp3/OkHttpClient;", "client", "DownloadResult", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIllustrationVideoHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IllustrationVideoHelper.kt\ncom/mathsolvenow/panda/ui/detail/v9/media/IllustrationVideoHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,195:1\n1#2:196\n*E\n"})
public final class IllustrationVideoHelper {

    @NotNull
    public static final String REASON_INVALID_URL = "invalid_url";

    @NotNull
    public static final String REASON_NETWORK_ERROR = "network_error";

    @NotNull
    public static final String REASON_PERMISSION_DENIED = "permission_denied";

    @NotNull
    public static final String REASON_SAVE_FAILED = "save_failed";

    @NotNull
    public static final IllustrationVideoHelper INSTANCE = new IllustrationVideoHelper();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Lazy ALBUM_DIR = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.e
        public final Object invoke() {
            return IllustrationVideoHelper.c();
        }
    });

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Lazy client = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.f
        public final Object invoke() {
            return IllustrationVideoHelper.d();
        }
    });

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.media.IllustrationVideoHelper$downloadToAlbum$2, reason: invalid class name */
    /* JADX INFO: compiled from: IllustrationVideoHelper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/panda/ui/detail/v9/media/IllustrationVideoHelper$DownloadResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.media.IllustrationVideoHelper$downloadToAlbum$2", f = "IllustrationVideoHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DownloadResult>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $videoUrl;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Context context, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$videoUrl = str;
            this.$context = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$videoUrl, this.$context, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            IllustrationVideoHelper illustrationVideoHelper = IllustrationVideoHelper.INSTANCE;
            boolean zH = false;
            if (!illustrationVideoHelper.g(this.$videoUrl)) {
                illustrationVideoHelper.k(R.string.network_error_toast);
                return new DownloadResult(false, IllustrationVideoHelper.REASON_INVALID_URL);
            }
            illustrationVideoHelper.k(R.string.download_start_toast);
            File file = new File(this.$context.getCacheDir(), "illustration_" + System.currentTimeMillis() + ".mp4");
            try {
                Response responseExecute = FirebasePerfOkHttpClient.execute(illustrationVideoHelper.f().newCall(new Request.Builder().url(this.$videoUrl).build()));
                try {
                    if (!responseExecute.isSuccessful()) {
                        illustrationVideoHelper.k(R.string.network_error_toast);
                        DownloadResult downloadResult = new DownloadResult(false, IllustrationVideoHelper.REASON_NETWORK_ERROR);
                        CloseableKt.closeFinally(responseExecute, (Throwable) null);
                        return downloadResult;
                    }
                    ResponseBody responseBodyBody = responseExecute.body();
                    if (responseBodyBody == null) {
                        illustrationVideoHelper.k(R.string.network_error_toast);
                        DownloadResult downloadResult2 = new DownloadResult(false, IllustrationVideoHelper.REASON_NETWORK_ERROR);
                        CloseableKt.closeFinally(responseExecute, (Throwable) null);
                        return downloadResult2;
                    }
                    InputStream inputStreamByteStream = responseBodyBody.byteStream();
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            ByteStreamsKt.copyTo$default(inputStreamByteStream, fileOutputStream, 0, 2, (Object) null);
                            CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                            CloseableKt.closeFinally(inputStreamByteStream, (Throwable) null);
                            CloseableKt.closeFinally(responseExecute, (Throwable) null);
                            try {
                                zH = illustrationVideoHelper.h(this.$context, file);
                            } catch (Exception unused) {
                            } finally {
                                file.delete();
                            }
                            IllustrationVideoHelper.INSTANCE.k(zH ? R.string.save_success_toast : R.string.save_failed_toast);
                            return new DownloadResult(zH, zH ? null : IllustrationVideoHelper.REASON_SAVE_FAILED);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(fileOutputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            CloseableKt.closeFinally(inputStreamByteStream, th3);
                            throw th4;
                        }
                    }
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        CloseableKt.closeFinally(responseExecute, th5);
                        throw th6;
                    }
                }
            } catch (Exception unused2) {
                file.delete();
                IllustrationVideoHelper.INSTANCE.k(R.string.network_error_toast);
                return new DownloadResult(false, IllustrationVideoHelper.REASON_NETWORK_ERROR);
            }
            file.delete();
            IllustrationVideoHelper.INSTANCE.k(R.string.network_error_toast);
            return new DownloadResult(false, IllustrationVideoHelper.REASON_NETWORK_ERROR);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DownloadResult> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final String c() {
        return Environment.DIRECTORY_DCIM + "/Solvely";
    }

    public static final OkHttpClient d() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return builder.connectTimeout(15L, timeUnit).readTimeout(60L, timeUnit).build();
    }

    @Nullable
    public final Object downloadToAlbum(@NotNull Context context, @NotNull String str, @NotNull Continuation<? super DownloadResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, context, null), continuation);
    }

    public final String e() {
        return (String) ALBUM_DIR.getValue();
    }

    public final OkHttpClient f() {
        return (OkHttpClient) client.getValue();
    }

    public final boolean g(String videoUrl) {
        if (StringsKt.isBlank(videoUrl)) {
            return false;
        }
        Uri uri = Uri.parse(videoUrl);
        return Intrinsics.areEqual(uri.getScheme(), "http") || Intrinsics.areEqual(uri.getScheme(), "https");
    }

    public final boolean h(Context context, File file) {
        return Build.VERSION.SDK_INT >= 29 ? j(context, file) : i(context, file);
    }

    public final boolean i(Context context, File file) {
        File file2 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM), "Solvely");
        if (!file2.exists() && !file2.mkdirs()) {
            return false;
        }
        File file3 = new File(file2, "Solvely_" + System.currentTimeMillis() + ".mp4");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file3);
            try {
                ByteStreamsKt.copyTo$default(fileInputStream, fileOutputStream, 0, 2, (Object) null);
                CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                MediaScannerConnection.scanFile(context, new String[]{file3.getAbsolutePath()}, new String[]{MimeTypes.VIDEO_MP4}, null);
                return true;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                CloseableKt.closeFinally(fileInputStream, th3);
                throw th4;
            }
        }
    }

    public final boolean j(Context context, File file) {
        OutputStream outputStreamOpenOutputStream;
        ContentResolver contentResolver = context.getContentResolver();
        String str = "Solvely_" + System.currentTimeMillis() + ".mp4";
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", MimeTypes.VIDEO_MP4);
        contentValues.put("relative_path", INSTANCE.e());
        contentValues.put("is_pending", (Integer) 1);
        Uri uriInsert = contentResolver.insert(MediaStore.Video.Media.getContentUri("external_primary"), contentValues);
        if (uriInsert == null || (outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert)) == null) {
            return false;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                ByteStreamsKt.copyTo$default(fileInputStream, outputStreamOpenOutputStream, 0, 2, (Object) null);
                CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                CloseableKt.closeFinally(outputStreamOpenOutputStream, (Throwable) null);
                contentValues.clear();
                contentValues.put("is_pending", (Integer) 0);
                contentResolver.update(uriInsert, contentValues, null, null);
                return true;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileInputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                CloseableKt.closeFinally(outputStreamOpenOutputStream, th3);
                throw th4;
            }
        }
    }

    public final void k(int resId) {
        ToastUtils.showShort(resId);
    }

    public final boolean needsLegacyStoragePermission() {
        return Build.VERSION.SDK_INT < 29;
    }

    /* JADX INFO: compiled from: IllustrationVideoHelper.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/media/IllustrationVideoHelper$DownloadResult;", "", "", "success", "", "reason", "<init>", "(ZLjava/lang/String;)V", "component1", "()Z", "component2", "()Ljava/lang/String;", "copy", "(ZLjava/lang/String;)Lcom/mathsolvenow/panda/ui/detail/v9/media/IllustrationVideoHelper$DownloadResult;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getSuccess", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getReason", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DownloadResult {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean success;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final String reason;

        public DownloadResult(boolean z, @Nullable String str) {
            this.success = z;
            this.reason = str;
        }

        public static /* synthetic */ DownloadResult copy$default(DownloadResult downloadResult, boolean z, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                z = downloadResult.success;
            }
            if ((i & 2) != 0) {
                str = downloadResult.reason;
            }
            return downloadResult.copy(z, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        @NotNull
        public final DownloadResult copy(boolean success, @Nullable String reason) {
            return new DownloadResult(success, reason);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DownloadResult)) {
                return false;
            }
            DownloadResult downloadResult = (DownloadResult) other;
            return this.success == downloadResult.success && Intrinsics.areEqual(this.reason, downloadResult.reason);
        }

        @Nullable
        public final String getReason() {
            return this.reason;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.success) * 31;
            String str = this.reason;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "DownloadResult(success=" + this.success + ", reason=" + this.reason + ")";
        }

        public /* synthetic */ DownloadResult(boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i & 2) != 0 ? null : str);
        }
    }
}
