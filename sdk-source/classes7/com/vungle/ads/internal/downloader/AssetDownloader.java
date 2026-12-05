package com.vungle.ads.internal.downloader;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.unity3d.services.core.di.ServiceProvider;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.AssetWriteError;
import com.vungle.ads.InvalidAssetUrlError;
import com.vungle.ads.NoSpaceError;
import com.vungle.ads.OutOfMemory;
import com.vungle.ads.SingleValueMetric;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import com.vungle.ads.internal.model.AdAsset;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.task.PriorityRunnable;
import com.vungle.ads.internal.ui.AdActivity;
import com.vungle.ads.internal.util.FileUtility;
import com.vungle.ads.internal.util.Logger;
import com.vungle.ads.internal.util.PathProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Cache;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.RealResponseBody;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.GzipSource;
import okio.Okio;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AssetDownloader.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 +2\u00020\u0001:\u0002+,B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0013\u001a\u00020\u0011H\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000fH\u0002J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J$\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0002J\"\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u000f2\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0002J\u001c\u0010$\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u001c\u0010%\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0016\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J\u001a\u0010&\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J\"\u0010'\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020)2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J\u0018\u0010*\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/vungle/ads/internal/downloader/AssetDownloader;", "Lcom/vungle/ads/internal/downloader/Downloader;", "downloadExecutor", "Lcom/vungle/ads/internal/executor/VungleThreadPoolExecutor;", "pathProvider", "Lcom/vungle/ads/internal/util/PathProvider;", "(Lcom/vungle/ads/internal/executor/VungleThreadPoolExecutor;Lcom/vungle/ads/internal/util/PathProvider;)V", "okHttpClient", "Lokhttp3/OkHttpClient;", "getOkHttpClient", "()Lokhttp3/OkHttpClient;", "okHttpClient$delegate", "Lkotlin/Lazy;", "transitioning", "", "Lcom/vungle/ads/internal/downloader/DownloadRequest;", "cancel", "", AdActivity.REQUEST_KEY_EXTRA, "cancelAll", "checkSpaceAvailable", "", "downloadRequest", "decodeGzipIfNeeded", "Lokhttp3/ResponseBody;", "networkResponse", "Lokhttp3/Response;", "deliverError", "downloadListener", "Lcom/vungle/ads/internal/downloader/AssetDownloadListener;", "downloadError", "Lcom/vungle/ads/internal/downloader/AssetDownloadListener$DownloadError;", "deliverSuccess", "file", "Ljava/io/File;", "listener", NativeAdPresenter.DOWNLOAD, "launchRequest", "launchRequestWithRetry", "onProgressChanged", "progress", "Lcom/vungle/ads/internal/downloader/AssetDownloadListener$Progress;", "shouldRetryDownload", "Companion", "OkHttpSingleton", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AssetDownloader implements Downloader {

    @NotNull
    private static final String CONTENT_ENCODING = "Content-Encoding";

    @NotNull
    private static final String CONTENT_TYPE = "Content-Type";
    private static final int DOWNLOAD_CHUNK_SIZE = 2048;
    private static final long DOWNLOAD_RETRY_FAILURE = 2;
    private static final long DOWNLOAD_RETRY_SUCCESS = 1;

    @NotNull
    private static final String GZIP = "gzip";
    private static final int MAX_PERCENT = 100;
    private static final int MINIMUM_SPACE_REQUIRED_MB = 20971520;
    private static final int PROGRESS_STEP = 1;

    @NotNull
    private static final String TAG = "AssetDownloader";

    @NotNull
    private final VungleThreadPoolExecutor downloadExecutor;

    /* JADX INFO: renamed from: okHttpClient$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy okHttpClient;

    @NotNull
    private final PathProvider pathProvider;

    @NotNull
    private final List<DownloadRequest> transitioning;

    /* JADX INFO: compiled from: AssetDownloader.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/vungle/ads/internal/downloader/AssetDownloader$OkHttpSingleton;", "", "()V", "client", "Lokhttp3/OkHttpClient;", "createOkHttpClient", "pathProvider", "Lcom/vungle/ads/internal/util/PathProvider;", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class OkHttpSingleton {

        @NotNull
        public static final OkHttpSingleton INSTANCE = new OkHttpSingleton();

        @Nullable
        private static OkHttpClient client;

        private OkHttpSingleton() {
        }

        @NotNull
        public final OkHttpClient createOkHttpClient(@NotNull PathProvider pathProvider) {
            Intrinsics.checkNotNullParameter(pathProvider, "pathProvider");
            OkHttpClient okHttpClient = client;
            if (okHttpClient != null) {
                return okHttpClient;
            }
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            OkHttpClient.Builder builderFollowSslRedirects = builder.readTimeout(60L, timeUnit).connectTimeout(60L, timeUnit).cache((Cache) null).followRedirects(true).followSslRedirects(true);
            ConfigManager configManager = ConfigManager.INSTANCE;
            long cleverCacheDiskSize = configManager.getCleverCacheDiskSize();
            int cleverCacheDiskPercentage = configManager.getCleverCacheDiskPercentage();
            String absolutePath = pathProvider.getCleverCacheDir().getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "pathProvider.getCleverCacheDir().absolutePath");
            long jMin = Math.min(cleverCacheDiskSize, (pathProvider.getAvailableBytes(absolutePath) * ((long) cleverCacheDiskPercentage)) / ((long) 100));
            if (jMin > 0) {
                builderFollowSslRedirects.cache(new Cache(pathProvider.getCleverCacheDir(), jMin));
            } else {
                Logger.INSTANCE.w(AssetDownloader.TAG, "cache disk capacity size <=0, no clever cache active.");
            }
            OkHttpClient okHttpClientBuild = builderFollowSslRedirects.build();
            client = okHttpClientBuild;
            return okHttpClientBuild;
        }
    }

    public AssetDownloader(@NotNull VungleThreadPoolExecutor downloadExecutor, @NotNull PathProvider pathProvider) {
        Intrinsics.checkNotNullParameter(downloadExecutor, "downloadExecutor");
        Intrinsics.checkNotNullParameter(pathProvider, "pathProvider");
        this.downloadExecutor = downloadExecutor;
        this.pathProvider = pathProvider;
        this.okHttpClient = LazyKt.lazy(new Function0<OkHttpClient>() { // from class: com.vungle.ads.internal.downloader.AssetDownloader$okHttpClient$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final OkHttpClient invoke() {
                return AssetDownloader.OkHttpSingleton.INSTANCE.createOkHttpClient(this.this$0.pathProvider);
            }
        });
        this.transitioning = new ArrayList();
    }

    private final boolean checkSpaceAvailable(DownloadRequest downloadRequest) {
        PathProvider pathProvider = this.pathProvider;
        String absolutePath = pathProvider.getVungleDir().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "pathProvider.getVungleDir().absolutePath");
        long availableBytes = pathProvider.getAvailableBytes(absolutePath);
        if (availableBytes >= ServiceProvider.HTTP_CACHE_DISK_SIZE) {
            return true;
        }
        new NoSpaceError("Insufficient space " + availableBytes).setLogEntry$vungle_ads_release(downloadRequest.getLogEntry()).logErrorNoReturnValue$vungle_ads_release();
        return false;
    }

    private final ResponseBody decodeGzipIfNeeded(Response networkResponse) {
        ResponseBody responseBodyBody = networkResponse.body();
        if (!StringsKt.equals(GZIP, Response.header$default(networkResponse, CONTENT_ENCODING, (String) null, 2, (Object) null), true) || responseBodyBody == null) {
            return responseBodyBody;
        }
        return new RealResponseBody(Response.header$default(networkResponse, "Content-Type", (String) null, 2, (Object) null), -1L, Okio.buffer(new GzipSource(responseBodyBody.source())));
    }

    private final void deliverError(DownloadRequest downloadRequest, AssetDownloadListener downloadListener, AssetDownloadListener.DownloadError downloadError) {
        if (downloadListener != null) {
            downloadListener.onError(downloadError, downloadRequest);
        }
    }

    private final void deliverSuccess(File file, DownloadRequest downloadRequest, AssetDownloadListener listener) {
        Logger.INSTANCE.d(TAG, "On success " + downloadRequest);
        if (listener != null) {
            listener.onSuccess(file, downloadRequest);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: download$lambda-0, reason: not valid java name */
    public static final void m96download$lambda0(DownloadRequest downloadRequest, AssetDownloader this$0, AssetDownloadListener assetDownloadListener) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.deliverError(downloadRequest, assetDownloadListener, new AssetDownloadListener.DownloadError(-1, new OutOfMemory("Failed to execute download request: " + downloadRequest.getAsset().getServerPath()), AssetDownloadListener.DownloadError.ErrorReason.INSTANCE.getINTERNAL_ERROR()));
    }

    private final OkHttpClient getOkHttpClient() {
        return (OkHttpClient) this.okHttpClient.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x029d  */
    /* JADX WARN: Code duplicated, block: B:108:0x02ad A[Catch: all -> 0x03ae, Exception -> 0x03b6, TRY_LEAVE, TryCatch #7 {Exception -> 0x03b6, blocks: (B:106:0x02a7, B:108:0x02ad, B:112:0x02c6, B:116:0x02e9), top: B:264:0x02a7 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x02c6 A[Catch: all -> 0x03ae, Exception -> 0x03b6, TRY_ENTER, TRY_LEAVE, TryCatch #7 {Exception -> 0x03b6, blocks: (B:106:0x02a7, B:108:0x02ad, B:112:0x02c6, B:116:0x02e9), top: B:264:0x02a7 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x02e0 A[Catch: all -> 0x0299, Exception -> 0x029b, TRY_ENTER, TRY_LEAVE, TryCatch #35 {Exception -> 0x029b, all -> 0x0299, blocks: (B:96:0x028e, B:110:0x02b3, B:114:0x02e0), top: B:296:0x028e }] */
    /* JADX WARN: Code duplicated, block: B:116:0x02e9 A[Catch: all -> 0x03ae, Exception -> 0x03b6, TRY_ENTER, TRY_LEAVE, TryCatch #7 {Exception -> 0x03b6, blocks: (B:106:0x02a7, B:108:0x02ad, B:112:0x02c6, B:116:0x02e9), top: B:264:0x02a7 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:142:0x035e  */
    /* JADX WARN: Code duplicated, block: B:145:0x0368 A[Catch: all -> 0x0320, Exception -> 0x032d, TryCatch #43 {Exception -> 0x032d, all -> 0x0320, blocks: (B:127:0x0305, B:145:0x0368, B:147:0x036f, B:149:0x037b, B:151:0x0393, B:152:0x039a, B:160:0x03ba, B:161:0x03ec, B:164:0x03fc), top: B:281:0x0305 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x036d  */
    /* JADX WARN: Code duplicated, block: B:149:0x037b A[Catch: all -> 0x0320, Exception -> 0x032d, TryCatch #43 {Exception -> 0x032d, all -> 0x0320, blocks: (B:127:0x0305, B:145:0x0368, B:147:0x036f, B:149:0x037b, B:151:0x0393, B:152:0x039a, B:160:0x03ba, B:161:0x03ec, B:164:0x03fc), top: B:281:0x0305 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x0393 A[Catch: all -> 0x0320, Exception -> 0x032d, TryCatch #43 {Exception -> 0x032d, all -> 0x0320, blocks: (B:127:0x0305, B:145:0x0368, B:147:0x036f, B:149:0x037b, B:151:0x0393, B:152:0x039a, B:160:0x03ba, B:161:0x03ec, B:164:0x03fc), top: B:281:0x0305 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x03fc A[Catch: all -> 0x0320, Exception -> 0x032d, TRY_ENTER, TRY_LEAVE, TryCatch #43 {Exception -> 0x032d, all -> 0x0320, blocks: (B:127:0x0305, B:145:0x0368, B:147:0x036f, B:149:0x037b, B:151:0x0393, B:152:0x039a, B:160:0x03ba, B:161:0x03ec, B:164:0x03fc), top: B:281:0x0305 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x040c  */
    /* JADX WARN: Code duplicated, block: B:171:0x0417  */
    /* JADX WARN: Code duplicated, block: B:207:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:228:0x0571  */
    /* JADX WARN: Code duplicated, block: B:229:0x0576  */
    /* JADX WARN: Code duplicated, block: B:231:0x0579  */
    /* JADX WARN: Code duplicated, block: B:235:0x0586  */
    /* JADX WARN: Code duplicated, block: B:240:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:245:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:247:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:249:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:254:0x0622  */
    /* JADX WARN: Code duplicated, block: B:255:0x0627  */
    /* JADX WARN: Code duplicated, block: B:257:0x062a  */
    /* JADX WARN: Code duplicated, block: B:261:0x0637  */
    /* JADX WARN: Code duplicated, block: B:264:0x02a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x01db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x01a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:0x0222 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:0x028e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:312:0x02bc A[EDGE_INSN: B:312:0x02bc->B:111:0x02bc BREAK  A[LOOP:0: B:95:0x028c->B:153:0x039e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:313:0x03ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:314:0x02b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:317:0x039a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x01a3 A[Catch: all -> 0x04cb, Exception -> 0x04de, TRY_LEAVE, TryCatch #16 {Exception -> 0x04de, blocks: (B:40:0x019d, B:42:0x01a3, B:53:0x01cb), top: B:269:0x019d }] */
    /* JADX WARN: Code duplicated, block: B:53:0x01cb A[Catch: all -> 0x04cb, Exception -> 0x04de, TRY_ENTER, TRY_LEAVE, TryCatch #16 {Exception -> 0x04de, blocks: (B:40:0x019d, B:42:0x01a3, B:53:0x01cb), top: B:269:0x019d }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01ef A[Catch: all -> 0x01bc, Exception -> 0x01e5, TRY_LEAVE, TryCatch #20 {Exception -> 0x01e5, blocks: (B:57:0x01db, B:62:0x01ef), top: B:271:0x01db }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:76:0x0241  */
    /* JADX WARN: Code duplicated, block: B:80:0x0256  */
    /* JADX WARN: Code duplicated, block: B:90:0x0278  */
    /* JADX WARN: Instruction removed from duplicated block: B:245:0x05c5, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:249:0x05eb, please report this as an issue */
    private final AssetDownloadListener.DownloadError launchRequest(DownloadRequest downloadRequest, AssetDownloadListener downloadListener) throws Throwable {
        BufferedSource bufferedSource;
        Call callNewCall;
        BufferedSink bufferedSink;
        BufferedSink bufferedSink2;
        Response responseExecute;
        ResponseBody responseBodyBody;
        ResponseBody responseBodyBody2;
        AssetDownloadListener.DownloadError downloadError;
        int status;
        AssetDownloadListener.Progress.ProgressStatus.Companion companion;
        int currentRetryAttempt$vungle_ads_release;
        ResponseBody responseBodyBody3;
        ResponseBody responseBodyBody4;
        ResponseBody responseBodyDecodeGzipIfNeeded;
        String strHeader$default;
        BufferedSource bufferedSourceSource;
        BufferedSink bufferedSinkBuffer;
        long jContentLength;
        int i;
        long j;
        int i2;
        long j2;
        BufferedSource bufferedSource2;
        BufferedSink bufferedSink3;
        Response response;
        int status2;
        AssetDownloadListener.Progress.ProgressStatus.Companion companion2;
        ResponseBody responseBodyBody5;
        BufferedSource bufferedSource3;
        BufferedSink bufferedSink4;
        long j3;
        Long rangeEnd;
        long rangeStart;
        Response response2;
        int i3;
        AssetDownloadListener.Progress.ProgressStatus.Companion companion3;
        AssetDownloader assetDownloader = this;
        String str = "download status: ";
        AdAsset asset = downloadRequest.getAsset();
        Logger.Companion companion4 = Logger.INSTANCE;
        companion4.d(TAG, "launch request in thread: " + Thread.currentThread().getId() + " request: " + asset.getServerPath());
        if (downloadRequest.isCancelled()) {
            companion4.d(TAG, "Request " + asset.getServerPath() + " is cancelled before starting");
            new AssetDownloadListener.Progress().setStatus(AssetDownloadListener.Progress.ProgressStatus.INSTANCE.getCANCELLED());
            return null;
        }
        AssetDownloadListener.Progress progress = new AssetDownloadListener.Progress();
        progress.setTimestampDownloadStart(System.currentTimeMillis());
        String serverPath = asset.getServerPath();
        String localPath = asset.getLocalPath();
        int iCode = -1;
        if (serverPath.length() == 0 || !FileUtility.INSTANCE.isValidUrl(serverPath)) {
            return new AssetDownloadListener.DownloadError(-1, new InvalidAssetUrlError("invalid url: " + serverPath).setLogEntry$vungle_ads_release(downloadRequest.getLogEntry()).logError$vungle_ads_release(), AssetDownloadListener.DownloadError.ErrorReason.INSTANCE.getINTERNAL_ERROR());
        }
        if (localPath.length() == 0) {
            return new AssetDownloadListener.DownloadError(-1, new AssetWriteError("invalid path: " + localPath).setLogEntry$vungle_ads_release(downloadRequest.getLogEntry()).logError$vungle_ads_release(), AssetDownloadListener.DownloadError.ErrorReason.INSTANCE.getFILE_NOT_FOUND_ERROR());
        }
        if (!checkSpaceAvailable(downloadRequest)) {
            return new AssetDownloadListener.DownloadError(-1, new NoSpaceError(null, 1, null).setLogEntry$vungle_ads_release(downloadRequest.getLogEntry()).logError$vungle_ads_release(), AssetDownloadListener.DownloadError.ErrorReason.INSTANCE.getDISK_ERROR());
        }
        File file = new File(localPath);
        if (file.exists()) {
            companion4.d(TAG, "Deleting existing file before download: " + file.getAbsolutePath());
            if (!file.delete()) {
                return new AssetDownloadListener.DownloadError(-1, new AssetWriteError("Cannot delete partial file for restart").setLogEntry$vungle_ads_release(downloadRequest.getLogEntry()).logError$vungle_ads_release(), AssetDownloadListener.DownloadError.ErrorReason.INSTANCE.getDISK_ERROR());
            }
        }
        try {
            File parentFile = file.getParentFile();
            if (parentFile == null) {
                callNewCall = getOkHttpClient().newCall(new Request.Builder().url(serverPath).build());
                responseExecute = FirebasePerfOkHttpClient.execute(callNewCall);
                iCode = responseExecute.code();
                if (responseExecute.isSuccessful()) {
                    assetDownloader = assetDownloader;
                    asset = asset;
                    file = file;
                    throw new Downloader.RequestException(responseExecute.message());
                }
                if (responseExecute.cacheResponse() != null) {
                    responseBodyDecodeGzipIfNeeded = assetDownloader.decodeGzipIfNeeded(responseExecute);
                    iCode = iCode;
                    strHeader$default = Response.header$default(responseExecute, "Content-Type", (String) null, 2, (Object) null);
                    if (strHeader$default != null) {
                        downloadRequest.getAsset().setMimeType(strHeader$default);
                        Unit unit = Unit.INSTANCE;
                    }
                    if (responseBodyDecodeGzipIfNeeded != null) {
                        bufferedSourceSource = responseBodyDecodeGzipIfNeeded.source();
                    } else {
                        bufferedSourceSource = null;
                    }
                    StringBuilder sb = new StringBuilder();
                    str = "download status: ";
                    sb.append("Start download from url: ");
                    sb.append(serverPath);
                    sb.append(" mimeType=");
                    sb.append(strHeader$default);
                    companion4.d(TAG, sb.toString());
                    bufferedSinkBuffer = Okio.buffer(Okio.sink$default(file, false, 1, (Object) null));
                    if (responseBodyDecodeGzipIfNeeded != null) {
                        jContentLength = responseBodyDecodeGzipIfNeeded.contentLength();
                    } else {
                        jContentLength = 0;
                    }
                    progress.setStatus(AssetDownloadListener.Progress.ProgressStatus.INSTANCE.getSTARTED());
                    progress.setSizeBytes(jContentLength);
                    progress.setReadBytes(0L);
                    if (jContentLength > 0) {
                        callNewCall = callNewCall;
                        i = (int) (0 / jContentLength);
                    } else {
                        callNewCall = callNewCall;
                        i = 0;
                    }
                    progress.setProgressPercent(i);
                    asset.setContentLength(jContentLength);
                    assetDownloader = this;
                    assetDownloader.onProgressChanged(downloadRequest, progress, downloadListener);
                    j = 0;
                    i2 = 0;
                    while (true) {
                        if (bufferedSourceSource != null) {
                            j2 = bufferedSourceSource.read(bufferedSinkBuffer.getBuffer(), 2048L);
                        } else {
                            j2 = -1;
                        }
                        Unit unit2 = Unit.INSTANCE;
                        if (j2 > 0) {
                            break;
                            break;
                        }
                        if (file.exists()) {
                            new AssetWriteError("Asset save error " + serverPath).setLogEntry$vungle_ads_release(downloadRequest.getLogEntry()).logErrorNoReturnValue$vungle_ads_release();
                            throw new Downloader.RequestException("File is not existing");
                        }
                        if (downloadRequest.isCancelled()) {
                            progress.setStatus(AssetDownloadListener.Progress.ProgressStatus.INSTANCE.getCANCELLED());
                            break;
                        }
                        progress.setStatus(AssetDownloadListener.Progress.ProgressStatus.INSTANCE.getIN_PROGRESS());
                        bufferedSinkBuffer.emit();
                        bufferedSinkBuffer.flush();
                        j3 = j + j2;
                        progress.setReadBytes(j3);
                        rangeEnd = asset.getRangeEnd();
                        if (rangeEnd != null) {
                            rangeStart = rangeEnd.longValue();
                        } else {
                            rangeStart = asset.getRangeStart();
                        }
                        file = file;
                        long j4 = rangeStart;
                        if (asset.isWaitingForDownload()) {
                            bufferedSource3 = bufferedSourceSource;
                            bufferedSink4 = bufferedSinkBuffer;
                            response2 = responseExecute;
                        } else {
                            bufferedSource3 = bufferedSourceSource;
                            bufferedSink4 = bufferedSinkBuffer;
                            response2 = responseExecute;
                        }
                        if (jContentLength > 0) {
                            i3 = (int) ((((long) 100) * j3) / jContentLength);
                        } else {
                            i3 = i2;
                        }
                        while (progress.getPercent() + 1 <= Math.min(i3, 100)) {
                            companion3 = AssetDownloadListener.Progress.ProgressStatus.INSTANCE;
                            progress.setStatus(companion3.getIN_PROGRESS());
                            progress.setProgressPercent(progress.getPercent() + 1);
                            if (progress.getPercent() >= 100) {
                                progress.setStatus(companion3.getDONE());
                            }
                            assetDownloader.onProgressChanged(downloadRequest, progress, downloadListener);
                        }
                        i2 = i3;
                        bufferedSourceSource = bufferedSource3;
                        responseExecute = response2;
                        file = file;
                        bufferedSinkBuffer = bufferedSink4;
                        j = j3;
                        bufferedSource3 = bufferedSourceSource;
                        bufferedSink4 = bufferedSinkBuffer;
                        bufferedSource = bufferedSource3;
                        bufferedSink = bufferedSink4;
                        Logger.Companion companion5 = Logger.INSTANCE;
                        companion5.e(TAG, "Download exception for " + asset.getServerPath() + ": " + e);
                        progress.setStatus(AssetDownloadListener.Progress.ProgressStatus.INSTANCE.getERROR());
                        AssetDownloadListener.DownloadError downloadError2 = new AssetDownloadListener.DownloadError(iCode, e, AssetDownloadListener.DownloadError.ErrorReason.INSTANCE.getREQUEST_ERROR());
                        if (responseExecute != null) {
                            responseBodyBody3 = responseExecute.body();
                        } else {
                            responseBodyBody3 = null;
                        }
                        if (responseBodyBody3 != null) {
                            responseBodyBody4.close();
                            Unit unit3 = Unit.INSTANCE;
                        }
                        if (callNewCall != null) {
                            callNewCall.cancel();
                            Unit unit4 = Unit.INSTANCE;
                        }
                        FileUtility fileUtility = FileUtility.INSTANCE;
                        fileUtility.closeQuietly(bufferedSink);
                        fileUtility.closeQuietly(bufferedSource);
                        companion5.d(TAG, str + progress.getStatus());
                        downloadError = downloadError2;
                        status = progress.getStatus();
                        companion = AssetDownloadListener.Progress.ProgressStatus.INSTANCE;
                        if (status == companion.getERROR()) {
                            if (status == companion.getCANCELLED()) {
                                Logger.INSTANCE.d(TAG, "On cancel " + downloadRequest);
                                assetDownloader.onProgressChanged(downloadRequest, progress, downloadListener);
                            } else {
                                assetDownloader.deliverSuccess(file, downloadRequest, downloadListener);
                                currentRetryAttempt$vungle_ads_release = downloadRequest.getCurrentRetryAttempt$vungle_ads_release();
                                if (currentRetryAttempt$vungle_ads_release > 0) {
                                    AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(Sdk.SDKMetric.SDKMetricType.ASSET_DOWNLOAD_RETRY_STATUS, 1L, downloadRequest.getLogEntry(), "retryCount=" + currentRetryAttempt$vungle_ads_release + " url=" + downloadRequest.getAsset().getServerPath());
                                }
                            }
                            return null;
                        }
                        return downloadError;
                    }
                    file = file;
                    bufferedSource2 = bufferedSourceSource;
                    bufferedSink3 = bufferedSinkBuffer;
                    response = responseExecute;
                    bufferedSink3.flush();
                    status2 = progress.getStatus();
                    companion2 = AssetDownloadListener.Progress.ProgressStatus.INSTANCE;
                    if (status2 == companion2.getIN_PROGRESS()) {
                        progress.setStatus(companion2.getDONE());
                        assetDownloader.onProgressChanged(downloadRequest, progress, downloadListener);
                    }
                    if (response.body() != null) {
                        responseBodyBody5.close();
                    }
                    if (callNewCall != null) {
                        callNewCall.cancel();
                    }
                    FileUtility fileUtility2 = FileUtility.INSTANCE;
                    fileUtility2.closeQuietly(bufferedSink3);
                    fileUtility2.closeQuietly(bufferedSource2);
                    Logger.INSTANCE.d(TAG, str + progress.getStatus());
                    downloadError = null;
                    status = progress.getStatus();
                    companion = AssetDownloadListener.Progress.ProgressStatus.INSTANCE;
                    if (status == companion.getERROR()) {
                        if (status == companion.getCANCELLED()) {
                            Logger.INSTANCE.d(TAG, "On cancel " + downloadRequest);
                            assetDownloader.onProgressChanged(downloadRequest, progress, downloadListener);
                        } else {
                            assetDownloader.deliverSuccess(file, downloadRequest, downloadListener);
                            currentRetryAttempt$vungle_ads_release = downloadRequest.getCurrentRetryAttempt$vungle_ads_release();
                            if (currentRetryAttempt$vungle_ads_release > 0) {
                                AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(Sdk.SDKMetric.SDKMetricType.ASSET_DOWNLOAD_RETRY_STATUS, 1L, downloadRequest.getLogEntry(), "retryCount=" + currentRetryAttempt$vungle_ads_release + " url=" + downloadRequest.getAsset().getServerPath());
                            }
                        }
                        return null;
                    }
                    return downloadError;
                }
                AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(new SingleValueMetric(Sdk.SDKMetric.SDKMetricType.CACHED_ASSETS_USED), downloadRequest.getLogEntry(), serverPath);
                Unit unit5 = Unit.INSTANCE;
                responseBodyDecodeGzipIfNeeded = assetDownloader.decodeGzipIfNeeded(responseExecute);
                iCode = iCode;
                strHeader$default = Response.header$default(responseExecute, "Content-Type", (String) null, 2, (Object) null);
                if (strHeader$default != null) {
                    downloadRequest.getAsset().setMimeType(strHeader$default);
                    Unit unit6 = Unit.INSTANCE;
                }
                if (responseBodyDecodeGzipIfNeeded != null) {
                    bufferedSourceSource = responseBodyDecodeGzipIfNeeded.source();
                } else {
                    bufferedSourceSource = null;
                }
                StringBuilder sb2 = new StringBuilder();
                str = "download status: ";
                sb2.append("Start download from url: ");
                sb2.append(serverPath);
                sb2.append(" mimeType=");
                sb2.append(strHeader$default);
                companion4.d(TAG, sb2.toString());
                bufferedSinkBuffer = Okio.buffer(Okio.sink$default(file, false, 1, (Object) null));
                if (responseBodyDecodeGzipIfNeeded != null) {
                    jContentLength = responseBodyDecodeGzipIfNeeded.contentLength();
                } else {
                    jContentLength = 0;
                }
                progress.setStatus(AssetDownloadListener.Progress.ProgressStatus.INSTANCE.getSTARTED());
                progress.setSizeBytes(jContentLength);
                progress.setReadBytes(0L);
                if (jContentLength > 0) {
                    callNewCall = callNewCall;
                    i = (int) (0 / jContentLength);
                } else {
                    callNewCall = callNewCall;
                    i = 0;
                }
                progress.setProgressPercent(i);
                asset.setContentLength(jContentLength);
                assetDownloader = this;
                assetDownloader.onProgressChanged(downloadRequest, progress, downloadListener);
                j = 0;
                i2 = 0;
                while (true) {
                    if (bufferedSourceSource != null) {
                        j2 = bufferedSourceSource.read(bufferedSinkBuffer.getBuffer(), 2048L);
                    } else {
                        j2 = -1;
                    }
                    Unit unit7 = Unit.INSTANCE;
                    if (j2 > 0) {
                        break;
                        break;
                    }
                    if (file.exists()) {
                        new AssetWriteError("Asset save error " + serverPath).setLogEntry$vungle_ads_release(downloadRequest.getLogEntry()).logErrorNoReturnValue$vungle_ads_release();
                        throw new Downloader.RequestException("File is not existing");
                    }
                    if (downloadRequest.isCancelled()) {
                        progress.setStatus(AssetDownloadListener.Progress.ProgressStatus.INSTANCE.getCANCELLED());
                        break;
                    }
                    progress.setStatus(AssetDownloadListener.Progress.ProgressStatus.INSTANCE.getIN_PROGRESS());
                    bufferedSinkBuffer.emit();
                    bufferedSinkBuffer.flush();
                    j3 = j + j2;
                    progress.setReadBytes(j3);
                    rangeEnd = asset.getRangeEnd();
                    if (rangeEnd != null) {
                        rangeStart = rangeEnd.longValue();
                    } else {
                        rangeStart = asset.getRangeStart();
                    }
                    file = file;
                    long j5 = rangeStart;
                    if (asset.isWaitingForDownload()) {
                        bufferedSource3 = bufferedSourceSource;
                        bufferedSink4 = bufferedSinkBuffer;
                        response2 = responseExecute;
                    } else {
                        bufferedSource3 = bufferedSourceSource;
                        bufferedSink4 = bufferedSinkBuffer;
                        response2 = responseExecute;
                    }
                    if (jContentLength > 0) {
                        i3 = (int) ((((long) 100) * j3) / jContentLength);
                    } else {
                        i3 = i2;
                    }
                    while (progress.getPercent() + 1 <= Math.min(i3, 100)) {
                        companion3 = AssetDownloadListener.Progress.ProgressStatus.INSTANCE;
                        progress.setStatus(companion3.getIN_PROGRESS());
                        progress.setProgressPercent(progress.getPercent() + 1);
                        if (progress.getPercent() >= 100) {
                            progress.setStatus(companion3.getDONE());
                        }
                        assetDownloader.onProgressChanged(downloadRequest, progress, downloadListener);
                    }
                    i2 = i3;
                    bufferedSourceSource = bufferedSource3;
                    responseExecute = response2;
                    file = file;
                    bufferedSinkBuffer = bufferedSink4;
                    j = j3;
                    bufferedSource3 = bufferedSourceSource;
                    bufferedSink4 = bufferedSinkBuffer;
                    bufferedSource = bufferedSource3;
                    bufferedSink = bufferedSink4;
                    Logger.Companion companion6 = Logger.INSTANCE;
                    companion6.e(TAG, "Download exception for " + asset.getServerPath() + ": " + e);
                    progress.setStatus(AssetDownloadListener.Progress.ProgressStatus.INSTANCE.getERROR());
                    AssetDownloadListener.DownloadError downloadError3 = new AssetDownloadListener.DownloadError(iCode, e, AssetDownloadListener.DownloadError.ErrorReason.INSTANCE.getREQUEST_ERROR());
                    if (responseExecute != null) {
                        responseBodyBody3 = responseExecute.body();
                    } else {
                        responseBodyBody3 = null;
                    }
                    if (responseBodyBody3 != null) {
                        responseBodyBody4.close();
                        Unit unit8 = Unit.INSTANCE;
                    }
                    if (callNewCall != null) {
                        callNewCall.cancel();
                        Unit unit9 = Unit.INSTANCE;
                    }
                    FileUtility fileUtility3 = FileUtility.INSTANCE;
                    fileUtility3.closeQuietly(bufferedSink);
                    fileUtility3.closeQuietly(bufferedSource);
                    companion6.d(TAG, str + progress.getStatus());
                    downloadError = downloadError3;
                    status = progress.getStatus();
                    companion = AssetDownloadListener.Progress.ProgressStatus.INSTANCE;
                    if (status == companion.getERROR()) {
                        if (status == companion.getCANCELLED()) {
                            Logger.INSTANCE.d(TAG, "On cancel " + downloadRequest);
                            assetDownloader.onProgressChanged(downloadRequest, progress, downloadListener);
                        } else {
                            assetDownloader.deliverSuccess(file, downloadRequest, downloadListener);
                            currentRetryAttempt$vungle_ads_release = downloadRequest.getCurrentRetryAttempt$vungle_ads_release();
                            if (currentRetryAttempt$vungle_ads_release > 0) {
                                AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(Sdk.SDKMetric.SDKMetricType.ASSET_DOWNLOAD_RETRY_STATUS, 1L, downloadRequest.getLogEntry(), "retryCount=" + currentRetryAttempt$vungle_ads_release + " url=" + downloadRequest.getAsset().getServerPath());
                            }
                        }
                        return null;
                    }
                    return downloadError;
                }
                file = file;
                bufferedSource2 = bufferedSourceSource;
                bufferedSink3 = bufferedSinkBuffer;
                response = responseExecute;
                bufferedSink3.flush();
                status2 = progress.getStatus();
                companion2 = AssetDownloadListener.Progress.ProgressStatus.INSTANCE;
                if (status2 == companion2.getIN_PROGRESS()) {
                    progress.setStatus(companion2.getDONE());
                    assetDownloader.onProgressChanged(downloadRequest, progress, downloadListener);
                }
                if (response.body() != null) {
                    responseBodyBody5.close();
                }
                if (callNewCall != null) {
                    callNewCall.cancel();
                }
                FileUtility fileUtility4 = FileUtility.INSTANCE;
                fileUtility4.closeQuietly(bufferedSink3);
                fileUtility4.closeQuietly(bufferedSource2);
                Logger.INSTANCE.d(TAG, str + progress.getStatus());
                downloadError = null;
                status = progress.getStatus();
                companion = AssetDownloadListener.Progress.ProgressStatus.INSTANCE;
                if (status == companion.getERROR()) {
                    if (status == companion.getCANCELLED()) {
                        Logger.INSTANCE.d(TAG, "On cancel " + downloadRequest);
                        assetDownloader.onProgressChanged(downloadRequest, progress, downloadListener);
                    } else {
                        assetDownloader.deliverSuccess(file, downloadRequest, downloadListener);
                        currentRetryAttempt$vungle_ads_release = downloadRequest.getCurrentRetryAttempt$vungle_ads_release();
                        if (currentRetryAttempt$vungle_ads_release > 0) {
                            AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(Sdk.SDKMetric.SDKMetricType.ASSET_DOWNLOAD_RETRY_STATUS, 1L, downloadRequest.getLogEntry(), "retryCount=" + currentRetryAttempt$vungle_ads_release + " url=" + downloadRequest.getAsset().getServerPath());
                        }
                    }
                    return null;
                }
                return downloadError;
            }
            try {
                if (!parentFile.exists()) {
                    parentFile.mkdirs();
                }
                callNewCall = getOkHttpClient().newCall(new Request.Builder().url(serverPath).build());
                try {
                    responseExecute = FirebasePerfOkHttpClient.execute(callNewCall);
                    try {
                        try {
                            iCode = responseExecute.code();
                            try {
                                if (responseExecute.isSuccessful()) {
                                    assetDownloader = assetDownloader;
                                    asset = asset;
                                    file = file;
                                    try {
                                        throw new Downloader.RequestException(responseExecute.message());
                                    } catch (Exception e) {
                                        e = e;
                                        iCode = iCode;
                                        callNewCall = callNewCall;
                                        responseExecute = responseExecute;
                                        bufferedSink = null;
                                        bufferedSource = null;
                                        Logger.Companion companion7 = Logger.INSTANCE;
                                        companion7.e(TAG, "Download exception for " + asset.getServerPath() + ": " + e);
                                        progress.setStatus(AssetDownloadListener.Progress.ProgressStatus.INSTANCE.getERROR());
                                        AssetDownloadListener.DownloadError downloadError4 = new AssetDownloadListener.DownloadError(iCode, e, AssetDownloadListener.DownloadError.ErrorReason.INSTANCE.getREQUEST_ERROR());
                                        if (responseExecute != null) {
                                            responseBodyBody3 = responseExecute.body();
                                        } else {
                                            responseBodyBody3 = null;
                                        }
                                        if (responseBodyBody3 != null) {
                                            responseBodyBody4.close();
                                            Unit unit10 = Unit.INSTANCE;
                                        }
                                        if (callNewCall != null) {
                                            callNewCall.cancel();
                                            Unit unit11 = Unit.INSTANCE;
                                        }
                                        FileUtility fileUtility5 = FileUtility.INSTANCE;
                                        fileUtility5.closeQuietly(bufferedSink);
                                        fileUtility5.closeQuietly(bufferedSource);
                                        companion7.d(TAG, str + progress.getStatus());
                                        downloadError = downloadError4;
                                        status = progress.getStatus();
                                        companion = AssetDownloadListener.Progress.ProgressStatus.INSTANCE;
                                        if (status == companion.getERROR()) {
                                            if (status == companion.getCANCELLED()) {
                                                Logger.INSTANCE.d(TAG, "On cancel " + downloadRequest);
                                                assetDownloader.onProgressChanged(downloadRequest, progress, downloadListener);
                                            } else {
                                                assetDownloader.deliverSuccess(file, downloadRequest, downloadListener);
                                                currentRetryAttempt$vungle_ads_release = downloadRequest.getCurrentRetryAttempt$vungle_ads_release();
                                                if (currentRetryAttempt$vungle_ads_release > 0) {
                                                    AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(Sdk.SDKMetric.SDKMetricType.ASSET_DOWNLOAD_RETRY_STATUS, 1L, downloadRequest.getLogEntry(), "retryCount=" + currentRetryAttempt$vungle_ads_release + " url=" + downloadRequest.getAsset().getServerPath());
                                                }
                                            }
                                            return null;
                                        }
                                        return downloadError;
                                    } catch (Throwable th) {
                                        th = th;
                                        callNewCall = callNewCall;
                                        responseExecute = responseExecute;
                                        bufferedSource = null;
                                        bufferedSink2 = null;
                                        if (responseExecute != null) {
                                            responseBodyBody = responseExecute.body();
                                        } else {
                                            responseBodyBody = null;
                                        }
                                        if (responseBodyBody != null) {
                                            responseBodyBody2.close();
                                            Unit unit12 = Unit.INSTANCE;
                                        }
                                        if (callNewCall != null) {
                                            callNewCall.cancel();
                                            Unit unit13 = Unit.INSTANCE;
                                        }
                                        FileUtility fileUtility6 = FileUtility.INSTANCE;
                                        fileUtility6.closeQuietly(bufferedSink2);
                                        fileUtility6.closeQuietly(bufferedSource);
                                        Logger.INSTANCE.d(TAG, str + progress.getStatus());
                                        throw th;
                                    }
                                }
                                if (responseExecute.cacheResponse() != null) {
                                    responseBodyDecodeGzipIfNeeded = assetDownloader.decodeGzipIfNeeded(responseExecute);
                                    iCode = iCode;
                                    strHeader$default = Response.header$default(responseExecute, "Content-Type", (String) null, 2, (Object) null);
                                    if (strHeader$default != null) {
                                        downloadRequest.getAsset().setMimeType(strHeader$default);
                                        Unit unit14 = Unit.INSTANCE;
                                    }
                                    if (responseBodyDecodeGzipIfNeeded != null) {
                                        bufferedSourceSource = responseBodyDecodeGzipIfNeeded.source();
                                    } else {
                                        bufferedSourceSource = null;
                                    }
                                    StringBuilder sb3 = new StringBuilder();
                                    str = "download status: ";
                                    sb3.append("Start download from url: ");
                                    sb3.append(serverPath);
                                    sb3.append(" mimeType=");
                                    sb3.append(strHeader$default);
                                    companion4.d(TAG, sb3.toString());
                                    bufferedSinkBuffer = Okio.buffer(Okio.sink$default(file, false, 1, (Object) null));
                                    if (responseBodyDecodeGzipIfNeeded != null) {
                                        jContentLength = responseBodyDecodeGzipIfNeeded.contentLength();
                                    } else {
                                        jContentLength = 0;
                                    }
                                    progress.setStatus(AssetDownloadListener.Progress.ProgressStatus.INSTANCE.getSTARTED());
                                    progress.setSizeBytes(jContentLength);
                                    progress.setReadBytes(0L);
                                    if (jContentLength > 0) {
                                        callNewCall = callNewCall;
                                        i = (int) (0 / jContentLength);
                                    } else {
                                        callNewCall = callNewCall;
                                        i = 0;
                                    }
                                    progress.setProgressPercent(i);
                                    asset.setContentLength(jContentLength);
                                    assetDownloader = this;
                                    assetDownloader.onProgressChanged(downloadRequest, progress, downloadListener);
                                    j = 0;
                                    i2 = 0;
                                    while (true) {
                                        if (bufferedSourceSource != null) {
                                            j2 = bufferedSourceSource.read(bufferedSinkBuffer.getBuffer(), 2048L);
                                        } else {
                                            j2 = -1;
                                        }
                                        Unit unit15 = Unit.INSTANCE;
                                        if (j2 > 0) {
                                            break;
                                            break;
                                        }
                                        if (file.exists()) {
                                            new AssetWriteError("Asset save error " + serverPath).setLogEntry$vungle_ads_release(downloadRequest.getLogEntry()).logErrorNoReturnValue$vungle_ads_release();
                                            throw new Downloader.RequestException("File is not existing");
                                        }
                                        if (downloadRequest.isCancelled()) {
                                            progress.setStatus(AssetDownloadListener.Progress.ProgressStatus.INSTANCE.getCANCELLED());
                                            break;
                                        }
                                        progress.setStatus(AssetDownloadListener.Progress.ProgressStatus.INSTANCE.getIN_PROGRESS());
                                        bufferedSinkBuffer.emit();
                                        bufferedSinkBuffer.flush();
                                        j3 = j + j2;
                                        progress.setReadBytes(j3);
                                        rangeEnd = asset.getRangeEnd();
                                        if (rangeEnd != null) {
                                            rangeStart = rangeEnd.longValue();
                                        } else {
                                            rangeStart = asset.getRangeStart();
                                        }
                                        file = file;
                                        long j6 = rangeStart;
                                        if (asset.isWaitingForDownload()) {
                                            bufferedSource3 = bufferedSourceSource;
                                            bufferedSink4 = bufferedSinkBuffer;
                                            response2 = responseExecute;
                                        } else {
                                            bufferedSource3 = bufferedSourceSource;
                                            bufferedSink4 = bufferedSinkBuffer;
                                            response2 = responseExecute;
                                        }
                                        if (jContentLength > 0) {
                                            i3 = (int) ((((long) 100) * j3) / jContentLength);
                                        } else {
                                            i3 = i2;
                                        }
                                        while (progress.getPercent() + 1 <= Math.min(i3, 100)) {
                                            companion3 = AssetDownloadListener.Progress.ProgressStatus.INSTANCE;
                                            progress.setStatus(companion3.getIN_PROGRESS());
                                            progress.setProgressPercent(progress.getPercent() + 1);
                                            if (progress.getPercent() >= 100) {
                                                progress.setStatus(companion3.getDONE());
                                            }
                                            assetDownloader.onProgressChanged(downloadRequest, progress, downloadListener);
                                        }
                                        i2 = i3;
                                        bufferedSourceSource = bufferedSource3;
                                        responseExecute = response2;
                                        file = file;
                                        bufferedSinkBuffer = bufferedSink4;
                                        j = j3;
                                        bufferedSource3 = bufferedSourceSource;
                                        bufferedSink4 = bufferedSinkBuffer;
                                        bufferedSource = bufferedSource3;
                                        bufferedSink = bufferedSink4;
                                        Logger.Companion companion8 = Logger.INSTANCE;
                                        companion8.e(TAG, "Download exception for " + asset.getServerPath() + ": " + e);
                                        progress.setStatus(AssetDownloadListener.Progress.ProgressStatus.INSTANCE.getERROR());
                                        AssetDownloadListener.DownloadError downloadError5 = new AssetDownloadListener.DownloadError(iCode, e, AssetDownloadListener.DownloadError.ErrorReason.INSTANCE.getREQUEST_ERROR());
                                        if (responseExecute != null) {
                                            responseBodyBody3 = responseExecute.body();
                                        } else {
                                            responseBodyBody3 = null;
                                        }
                                        if (responseBodyBody3 != null) {
                                            responseBodyBody4.close();
                                            Unit unit16 = Unit.INSTANCE;
                                        }
                                        if (callNewCall != null) {
                                            callNewCall.cancel();
                                            Unit unit17 = Unit.INSTANCE;
                                        }
                                        FileUtility fileUtility7 = FileUtility.INSTANCE;
                                        fileUtility7.closeQuietly(bufferedSink);
                                        fileUtility7.closeQuietly(bufferedSource);
                                        companion8.d(TAG, str + progress.getStatus());
                                        downloadError = downloadError5;
                                        status = progress.getStatus();
                                        companion = AssetDownloadListener.Progress.ProgressStatus.INSTANCE;
                                        if (status == companion.getERROR()) {
                                            if (status == companion.getCANCELLED()) {
                                                Logger.INSTANCE.d(TAG, "On cancel " + downloadRequest);
                                                assetDownloader.onProgressChanged(downloadRequest, progress, downloadListener);
                                            } else {
                                                assetDownloader.deliverSuccess(file, downloadRequest, downloadListener);
                                                currentRetryAttempt$vungle_ads_release = downloadRequest.getCurrentRetryAttempt$vungle_ads_release();
                                                if (currentRetryAttempt$vungle_ads_release > 0) {
                                                    AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(Sdk.SDKMetric.SDKMetricType.ASSET_DOWNLOAD_RETRY_STATUS, 1L, downloadRequest.getLogEntry(), "retryCount=" + currentRetryAttempt$vungle_ads_release + " url=" + downloadRequest.getAsset().getServerPath());
                                                }
                                            }
                                            return null;
                                        }
                                        return downloadError;
                                    }
                                    file = file;
                                    bufferedSource2 = bufferedSourceSource;
                                    bufferedSink3 = bufferedSinkBuffer;
                                    response = responseExecute;
                                    bufferedSink3.flush();
                                    status2 = progress.getStatus();
                                    companion2 = AssetDownloadListener.Progress.ProgressStatus.INSTANCE;
                                    if (status2 == companion2.getIN_PROGRESS()) {
                                        progress.setStatus(companion2.getDONE());
                                        assetDownloader.onProgressChanged(downloadRequest, progress, downloadListener);
                                    }
                                    if (response.body() != null) {
                                        responseBodyBody5.close();
                                    }
                                    if (callNewCall != null) {
                                        callNewCall.cancel();
                                    }
                                    FileUtility fileUtility8 = FileUtility.INSTANCE;
                                    fileUtility8.closeQuietly(bufferedSink3);
                                    fileUtility8.closeQuietly(bufferedSource2);
                                    Logger.INSTANCE.d(TAG, str + progress.getStatus());
                                    downloadError = null;
                                    status = progress.getStatus();
                                    companion = AssetDownloadListener.Progress.ProgressStatus.INSTANCE;
                                    if (status == companion.getERROR()) {
                                        if (status == companion.getCANCELLED()) {
                                            Logger.INSTANCE.d(TAG, "On cancel " + downloadRequest);
                                            assetDownloader.onProgressChanged(downloadRequest, progress, downloadListener);
                                        } else {
                                            assetDownloader.deliverSuccess(file, downloadRequest, downloadListener);
                                            currentRetryAttempt$vungle_ads_release = downloadRequest.getCurrentRetryAttempt$vungle_ads_release();
                                            if (currentRetryAttempt$vungle_ads_release > 0) {
                                                AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(Sdk.SDKMetric.SDKMetricType.ASSET_DOWNLOAD_RETRY_STATUS, 1L, downloadRequest.getLogEntry(), "retryCount=" + currentRetryAttempt$vungle_ads_release + " url=" + downloadRequest.getAsset().getServerPath());
                                            }
                                        }
                                        return null;
                                    }
                                    return downloadError;
                                }
                                try {
                                    try {
                                        AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(new SingleValueMetric(Sdk.SDKMetric.SDKMetricType.CACHED_ASSETS_USED), downloadRequest.getLogEntry(), serverPath);
                                        Unit unit18 = Unit.INSTANCE;
                                        responseBodyDecodeGzipIfNeeded = assetDownloader.decodeGzipIfNeeded(responseExecute);
                                        iCode = iCode;
                                        try {
                                            strHeader$default = Response.header$default(responseExecute, "Content-Type", (String) null, 2, (Object) null);
                                            if (strHeader$default != null) {
                                                try {
                                                    downloadRequest.getAsset().setMimeType(strHeader$default);
                                                    Unit unit19 = Unit.INSTANCE;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    iCode = iCode;
                                                    bufferedSink = null;
                                                    bufferedSource = null;
                                                }
                                            }
                                            if (responseBodyDecodeGzipIfNeeded != null) {
                                                bufferedSourceSource = responseBodyDecodeGzipIfNeeded.source();
                                            } else {
                                                bufferedSourceSource = null;
                                            }
                                            try {
                                                StringBuilder sb4 = new StringBuilder();
                                                str = "download status: ";
                                                try {
                                                    sb4.append("Start download from url: ");
                                                    sb4.append(serverPath);
                                                    sb4.append(" mimeType=");
                                                    sb4.append(strHeader$default);
                                                    companion4.d(TAG, sb4.toString());
                                                    bufferedSinkBuffer = Okio.buffer(Okio.sink$default(file, false, 1, (Object) null));
                                                    if (responseBodyDecodeGzipIfNeeded != null) {
                                                        try {
                                                            jContentLength = responseBodyDecodeGzipIfNeeded.contentLength();
                                                        } catch (Exception e3) {
                                                            e = e3;
                                                            assetDownloader = this;
                                                            asset = asset;
                                                            file = file;
                                                            bufferedSource = bufferedSourceSource;
                                                            bufferedSink = bufferedSinkBuffer;
                                                            iCode = iCode;
                                                            str = str;
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            bufferedSource = bufferedSourceSource;
                                                            bufferedSink2 = bufferedSinkBuffer;
                                                            str = str;
                                                        }
                                                    } else {
                                                        jContentLength = 0;
                                                    }
                                                    try {
                                                        progress.setStatus(AssetDownloadListener.Progress.ProgressStatus.INSTANCE.getSTARTED());
                                                        progress.setSizeBytes(jContentLength);
                                                        progress.setReadBytes(0L);
                                                        if (jContentLength > 0) {
                                                            callNewCall = callNewCall;
                                                            try {
                                                                i = (int) (0 / jContentLength);
                                                            } catch (Exception e4) {
                                                                e = e4;
                                                                assetDownloader = this;
                                                                file = file;
                                                                bufferedSource = bufferedSourceSource;
                                                                bufferedSink = bufferedSinkBuffer;
                                                                callNewCall = callNewCall;
                                                                try {
                                                                    Logger.Companion companion9 = Logger.INSTANCE;
                                                                    companion9.e(TAG, "Download exception for " + asset.getServerPath() + ": " + e);
                                                                    progress.setStatus(AssetDownloadListener.Progress.ProgressStatus.INSTANCE.getERROR());
                                                                    AssetDownloadListener.DownloadError downloadError6 = new AssetDownloadListener.DownloadError(iCode, e, AssetDownloadListener.DownloadError.ErrorReason.INSTANCE.getREQUEST_ERROR());
                                                                    if (responseExecute != null) {
                                                                        responseBodyBody3 = responseExecute.body();
                                                                    } else {
                                                                        responseBodyBody3 = null;
                                                                    }
                                                                    if (responseBodyBody3 != null) {
                                                                        responseBodyBody4.close();
                                                                        Unit unit110 = Unit.INSTANCE;
                                                                    }
                                                                    if (callNewCall != null) {
                                                                        callNewCall.cancel();
                                                                        Unit unit111 = Unit.INSTANCE;
                                                                    }
                                                                    FileUtility fileUtility9 = FileUtility.INSTANCE;
                                                                    fileUtility9.closeQuietly(bufferedSink);
                                                                    fileUtility9.closeQuietly(bufferedSource);
                                                                    companion9.d(TAG, str + progress.getStatus());
                                                                    downloadError = downloadError6;
                                                                    status = progress.getStatus();
                                                                    companion = AssetDownloadListener.Progress.ProgressStatus.INSTANCE;
                                                                    if (status == companion.getERROR()) {
                                                                        if (status == companion.getCANCELLED()) {
                                                                            Logger.INSTANCE.d(TAG, "On cancel " + downloadRequest);
                                                                            assetDownloader.onProgressChanged(downloadRequest, progress, downloadListener);
                                                                        } else {
                                                                            assetDownloader.deliverSuccess(file, downloadRequest, downloadListener);
                                                                            currentRetryAttempt$vungle_ads_release = downloadRequest.getCurrentRetryAttempt$vungle_ads_release();
                                                                            if (currentRetryAttempt$vungle_ads_release > 0) {
                                                                                AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(Sdk.SDKMetric.SDKMetricType.ASSET_DOWNLOAD_RETRY_STATUS, 1L, downloadRequest.getLogEntry(), "retryCount=" + currentRetryAttempt$vungle_ads_release + " url=" + downloadRequest.getAsset().getServerPath());
                                                                            }
                                                                        }
                                                                        return null;
                                                                    }
                                                                    return downloadError;
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    bufferedSink2 = bufferedSink;
                                                                    if (responseExecute != null) {
                                                                        responseBodyBody = responseExecute.body();
                                                                    } else {
                                                                        responseBodyBody = null;
                                                                    }
                                                                    if (responseBodyBody != null) {
                                                                        responseBodyBody2.close();
                                                                        Unit unit112 = Unit.INSTANCE;
                                                                    }
                                                                    if (callNewCall != null) {
                                                                        callNewCall.cancel();
                                                                        Unit unit113 = Unit.INSTANCE;
                                                                    }
                                                                    FileUtility fileUtility10 = FileUtility.INSTANCE;
                                                                    fileUtility10.closeQuietly(bufferedSink2);
                                                                    fileUtility10.closeQuietly(bufferedSource);
                                                                    Logger.INSTANCE.d(TAG, str + progress.getStatus());
                                                                    throw th;
                                                                }
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                bufferedSource = bufferedSourceSource;
                                                                bufferedSink2 = bufferedSinkBuffer;
                                                                str = str;
                                                                callNewCall = callNewCall;
                                                                if (responseExecute != null) {
                                                                    responseBodyBody = responseExecute.body();
                                                                } else {
                                                                    responseBodyBody = null;
                                                                }
                                                                if (responseBodyBody != null) {
                                                                    responseBodyBody2.close();
                                                                    Unit unit114 = Unit.INSTANCE;
                                                                }
                                                                if (callNewCall != null) {
                                                                    callNewCall.cancel();
                                                                    Unit unit115 = Unit.INSTANCE;
                                                                }
                                                                FileUtility fileUtility11 = FileUtility.INSTANCE;
                                                                fileUtility11.closeQuietly(bufferedSink2);
                                                                fileUtility11.closeQuietly(bufferedSource);
                                                                Logger.INSTANCE.d(TAG, str + progress.getStatus());
                                                                throw th;
                                                            }
                                                        } else {
                                                            callNewCall = callNewCall;
                                                            i = 0;
                                                        }
                                                        try {
                                                            progress.setProgressPercent(i);
                                                            asset.setContentLength(jContentLength);
                                                            assetDownloader = this;
                                                            try {
                                                                assetDownloader.onProgressChanged(downloadRequest, progress, downloadListener);
                                                                j = 0;
                                                                i2 = 0;
                                                                try {
                                                                    while (true) {
                                                                        if (bufferedSourceSource != null) {
                                                                            try {
                                                                                j2 = bufferedSourceSource.read(bufferedSinkBuffer.getBuffer(), 2048L);
                                                                            } catch (Exception e5) {
                                                                                e = e5;
                                                                                file = file;
                                                                                bufferedSource = bufferedSourceSource;
                                                                                bufferedSink = bufferedSinkBuffer;
                                                                                callNewCall = callNewCall;
                                                                            } catch (Throwable th5) {
                                                                                th = th5;
                                                                                bufferedSource = bufferedSourceSource;
                                                                                bufferedSink2 = bufferedSinkBuffer;
                                                                                str = str;
                                                                                callNewCall = callNewCall;
                                                                            }
                                                                        } else {
                                                                            j2 = -1;
                                                                        }
                                                                        Unit unit116 = Unit.INSTANCE;
                                                                        if (j2 > 0) {
                                                                            break;
                                                                        }
                                                                        try {
                                                                            try {
                                                                                if (file.exists()) {
                                                                                    new AssetWriteError("Asset save error " + serverPath).setLogEntry$vungle_ads_release(downloadRequest.getLogEntry()).logErrorNoReturnValue$vungle_ads_release();
                                                                                    throw new Downloader.RequestException("File is not existing");
                                                                                }
                                                                                if (downloadRequest.isCancelled()) {
                                                                                    progress.setStatus(AssetDownloadListener.Progress.ProgressStatus.INSTANCE.getCANCELLED());
                                                                                    break;
                                                                                }
                                                                                progress.setStatus(AssetDownloadListener.Progress.ProgressStatus.INSTANCE.getIN_PROGRESS());
                                                                                bufferedSinkBuffer.emit();
                                                                                bufferedSinkBuffer.flush();
                                                                                j3 = j + j2;
                                                                                progress.setReadBytes(j3);
                                                                                rangeEnd = asset.getRangeEnd();
                                                                                if (rangeEnd != null) {
                                                                                    rangeStart = rangeEnd.longValue();
                                                                                } else {
                                                                                    rangeStart = asset.getRangeStart();
                                                                                }
                                                                                file = file;
                                                                                long j7 = rangeStart;
                                                                                try {
                                                                                    if (asset.isWaitingForDownload() || j3 < j7) {
                                                                                        bufferedSource3 = bufferedSourceSource;
                                                                                        bufferedSink4 = bufferedSinkBuffer;
                                                                                        response2 = responseExecute;
                                                                                    } else {
                                                                                        bufferedSource3 = bufferedSourceSource;
                                                                                        try {
                                                                                            Logger.Companion companion10 = Logger.INSTANCE;
                                                                                            response2 = responseExecute;
                                                                                            try {
                                                                                                StringBuilder sb5 = new StringBuilder();
                                                                                                bufferedSink4 = bufferedSinkBuffer;
                                                                                                try {
                                                                                                    sb5.append("Downloader totalRead=");
                                                                                                    sb5.append(j3);
                                                                                                    sb5.append(" requiredBytes=");
                                                                                                    sb5.append(j7);
                                                                                                    companion10.e(TAG, sb5.toString());
                                                                                                    asset.notifyDownloadEnough();
                                                                                                } catch (Exception e6) {
                                                                                                    e = e6;
                                                                                                    bufferedSource = bufferedSource3;
                                                                                                    responseExecute = response2;
                                                                                                    bufferedSink = bufferedSink4;
                                                                                                    Logger.Companion companion11 = Logger.INSTANCE;
                                                                                                    companion11.e(TAG, "Download exception for " + asset.getServerPath() + ": " + e);
                                                                                                    progress.setStatus(AssetDownloadListener.Progress.ProgressStatus.INSTANCE.getERROR());
                                                                                                    AssetDownloadListener.DownloadError downloadError7 = new AssetDownloadListener.DownloadError(iCode, e, AssetDownloadListener.DownloadError.ErrorReason.INSTANCE.getREQUEST_ERROR());
                                                                                                    if (responseExecute != null) {
                                                                                                        responseBodyBody3 = responseExecute.body();
                                                                                                    } else {
                                                                                                        responseBodyBody3 = null;
                                                                                                    }
                                                                                                    if (responseBodyBody3 != null) {
                                                                                                        responseBodyBody4.close();
                                                                                                        Unit unit117 = Unit.INSTANCE;
                                                                                                    }
                                                                                                    if (callNewCall != null) {
                                                                                                        callNewCall.cancel();
                                                                                                        Unit unit118 = Unit.INSTANCE;
                                                                                                    }
                                                                                                    FileUtility fileUtility12 = FileUtility.INSTANCE;
                                                                                                    fileUtility12.closeQuietly(bufferedSink);
                                                                                                    fileUtility12.closeQuietly(bufferedSource);
                                                                                                    companion11.d(TAG, str + progress.getStatus());
                                                                                                    downloadError = downloadError7;
                                                                                                    status = progress.getStatus();
                                                                                                    companion = AssetDownloadListener.Progress.ProgressStatus.INSTANCE;
                                                                                                    if (status == companion.getERROR()) {
                                                                                                        if (status == companion.getCANCELLED()) {
                                                                                                            Logger.INSTANCE.d(TAG, "On cancel " + downloadRequest);
                                                                                                            assetDownloader.onProgressChanged(downloadRequest, progress, downloadListener);
                                                                                                        } else {
                                                                                                            assetDownloader.deliverSuccess(file, downloadRequest, downloadListener);
                                                                                                            currentRetryAttempt$vungle_ads_release = downloadRequest.getCurrentRetryAttempt$vungle_ads_release();
                                                                                                            if (currentRetryAttempt$vungle_ads_release > 0) {
                                                                                                                AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(Sdk.SDKMetric.SDKMetricType.ASSET_DOWNLOAD_RETRY_STATUS, 1L, downloadRequest.getLogEntry(), "retryCount=" + currentRetryAttempt$vungle_ads_release + " url=" + downloadRequest.getAsset().getServerPath());
                                                                                                            }
                                                                                                        }
                                                                                                        return null;
                                                                                                    }
                                                                                                    return downloadError;
                                                                                                } catch (Throwable th6) {
                                                                                                    th = th6;
                                                                                                    bufferedSource = bufferedSource3;
                                                                                                    responseExecute = response2;
                                                                                                    bufferedSink2 = bufferedSink4;
                                                                                                    if (responseExecute != null) {
                                                                                                        responseBodyBody = responseExecute.body();
                                                                                                    } else {
                                                                                                        responseBodyBody = null;
                                                                                                    }
                                                                                                    if (responseBodyBody != null) {
                                                                                                        responseBodyBody2.close();
                                                                                                        Unit unit119 = Unit.INSTANCE;
                                                                                                    }
                                                                                                    if (callNewCall != null) {
                                                                                                        callNewCall.cancel();
                                                                                                        Unit unit1110 = Unit.INSTANCE;
                                                                                                    }
                                                                                                    FileUtility fileUtility13 = FileUtility.INSTANCE;
                                                                                                    fileUtility13.closeQuietly(bufferedSink2);
                                                                                                    fileUtility13.closeQuietly(bufferedSource);
                                                                                                    Logger.INSTANCE.d(TAG, str + progress.getStatus());
                                                                                                    throw th;
                                                                                                }
                                                                                            } catch (Exception e7) {
                                                                                                e = e7;
                                                                                                bufferedSink4 = bufferedSinkBuffer;
                                                                                            } catch (Throwable th7) {
                                                                                                th = th7;
                                                                                                bufferedSink4 = bufferedSinkBuffer;
                                                                                            }
                                                                                        } catch (Exception e8) {
                                                                                            e = e8;
                                                                                            bufferedSink4 = bufferedSinkBuffer;
                                                                                            bufferedSource = bufferedSource3;
                                                                                        } catch (Throwable th8) {
                                                                                            th = th8;
                                                                                            bufferedSink4 = bufferedSinkBuffer;
                                                                                            bufferedSource = bufferedSource3;
                                                                                            bufferedSink2 = bufferedSink4;
                                                                                            if (responseExecute != null) {
                                                                                                responseBodyBody = responseExecute.body();
                                                                                            } else {
                                                                                                responseBodyBody = null;
                                                                                            }
                                                                                            if (responseBodyBody != null) {
                                                                                                responseBodyBody2.close();
                                                                                                Unit unit1111 = Unit.INSTANCE;
                                                                                            }
                                                                                            if (callNewCall != null) {
                                                                                                callNewCall.cancel();
                                                                                                Unit unit1112 = Unit.INSTANCE;
                                                                                            }
                                                                                            FileUtility fileUtility14 = FileUtility.INSTANCE;
                                                                                            fileUtility14.closeQuietly(bufferedSink2);
                                                                                            fileUtility14.closeQuietly(bufferedSource);
                                                                                            Logger.INSTANCE.d(TAG, str + progress.getStatus());
                                                                                            throw th;
                                                                                        }
                                                                                    }
                                                                                    if (jContentLength > 0) {
                                                                                        i3 = (int) ((((long) 100) * j3) / jContentLength);
                                                                                    } else {
                                                                                        i3 = i2;
                                                                                    }
                                                                                    while (progress.getPercent() + 1 <= Math.min(i3, 100)) {
                                                                                        companion3 = AssetDownloadListener.Progress.ProgressStatus.INSTANCE;
                                                                                        progress.setStatus(companion3.getIN_PROGRESS());
                                                                                        progress.setProgressPercent(progress.getPercent() + 1);
                                                                                        if (progress.getPercent() >= 100) {
                                                                                            progress.setStatus(companion3.getDONE());
                                                                                        }
                                                                                        assetDownloader.onProgressChanged(downloadRequest, progress, downloadListener);
                                                                                    }
                                                                                    i2 = i3;
                                                                                    bufferedSourceSource = bufferedSource3;
                                                                                    responseExecute = response2;
                                                                                    file = file;
                                                                                    bufferedSinkBuffer = bufferedSink4;
                                                                                    j = j3;
                                                                                } catch (Exception e9) {
                                                                                    e = e9;
                                                                                    bufferedSource3 = bufferedSourceSource;
                                                                                }
                                                                            } catch (Exception e10) {
                                                                                e = e10;
                                                                                file = file;
                                                                            }
                                                                            status = progress.getStatus();
                                                                            companion = AssetDownloadListener.Progress.ProgressStatus.INSTANCE;
                                                                            if (status == companion.getERROR() || status == companion.getSTARTED()) {
                                                                                return downloadError;
                                                                            }
                                                                            if (status == companion.getCANCELLED()) {
                                                                                Logger.INSTANCE.d(TAG, "On cancel " + downloadRequest);
                                                                                assetDownloader.onProgressChanged(downloadRequest, progress, downloadListener);
                                                                            } else {
                                                                                assetDownloader.deliverSuccess(file, downloadRequest, downloadListener);
                                                                                currentRetryAttempt$vungle_ads_release = downloadRequest.getCurrentRetryAttempt$vungle_ads_release();
                                                                                if (currentRetryAttempt$vungle_ads_release > 0) {
                                                                                    AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(Sdk.SDKMetric.SDKMetricType.ASSET_DOWNLOAD_RETRY_STATUS, 1L, downloadRequest.getLogEntry(), "retryCount=" + currentRetryAttempt$vungle_ads_release + " url=" + downloadRequest.getAsset().getServerPath());
                                                                                }
                                                                            }
                                                                            return null;
                                                                        } catch (Throwable th9) {
                                                                            th = th9;
                                                                            bufferedSource3 = bufferedSourceSource;
                                                                        }
                                                                        bufferedSource3 = bufferedSourceSource;
                                                                        bufferedSink4 = bufferedSinkBuffer;
                                                                        bufferedSource = bufferedSource3;
                                                                        bufferedSink = bufferedSink4;
                                                                        Logger.Companion companion12 = Logger.INSTANCE;
                                                                        companion12.e(TAG, "Download exception for " + asset.getServerPath() + ": " + e);
                                                                        progress.setStatus(AssetDownloadListener.Progress.ProgressStatus.INSTANCE.getERROR());
                                                                        AssetDownloadListener.DownloadError downloadError8 = new AssetDownloadListener.DownloadError(iCode, e, AssetDownloadListener.DownloadError.ErrorReason.INSTANCE.getREQUEST_ERROR());
                                                                        if (responseExecute != null) {
                                                                            responseBodyBody3 = responseExecute.body();
                                                                        } else {
                                                                            responseBodyBody3 = null;
                                                                        }
                                                                        if (responseBodyBody3 != null && (responseBodyBody4 = responseExecute.body()) != null) {
                                                                            responseBodyBody4.close();
                                                                            Unit unit1113 = Unit.INSTANCE;
                                                                        }
                                                                        if (callNewCall != null) {
                                                                            callNewCall.cancel();
                                                                            Unit unit1114 = Unit.INSTANCE;
                                                                        }
                                                                        FileUtility fileUtility15 = FileUtility.INSTANCE;
                                                                        fileUtility15.closeQuietly(bufferedSink);
                                                                        fileUtility15.closeQuietly(bufferedSource);
                                                                        companion12.d(TAG, str + progress.getStatus());
                                                                        downloadError = downloadError8;
                                                                    }
                                                                    bufferedSink3.flush();
                                                                    status2 = progress.getStatus();
                                                                    companion2 = AssetDownloadListener.Progress.ProgressStatus.INSTANCE;
                                                                    if (status2 == companion2.getIN_PROGRESS()) {
                                                                        progress.setStatus(companion2.getDONE());
                                                                        assetDownloader.onProgressChanged(downloadRequest, progress, downloadListener);
                                                                    }
                                                                    if (response.body() != null && (responseBodyBody5 = response.body()) != null) {
                                                                        responseBodyBody5.close();
                                                                    }
                                                                    if (callNewCall != null) {
                                                                        callNewCall.cancel();
                                                                    }
                                                                    FileUtility fileUtility16 = FileUtility.INSTANCE;
                                                                    fileUtility16.closeQuietly(bufferedSink3);
                                                                    fileUtility16.closeQuietly(bufferedSource2);
                                                                    Logger.INSTANCE.d(TAG, str + progress.getStatus());
                                                                    downloadError = null;
                                                                } catch (Exception e11) {
                                                                    e = e11;
                                                                    str = str;
                                                                    bufferedSink = bufferedSink3;
                                                                    bufferedSource = bufferedSource2;
                                                                    iCode = iCode;
                                                                    callNewCall = callNewCall;
                                                                    responseExecute = response;
                                                                    Logger.Companion companion13 = Logger.INSTANCE;
                                                                    companion13.e(TAG, "Download exception for " + asset.getServerPath() + ": " + e);
                                                                    progress.setStatus(AssetDownloadListener.Progress.ProgressStatus.INSTANCE.getERROR());
                                                                    AssetDownloadListener.DownloadError downloadError9 = new AssetDownloadListener.DownloadError(iCode, e, AssetDownloadListener.DownloadError.ErrorReason.INSTANCE.getREQUEST_ERROR());
                                                                    if (responseExecute != null) {
                                                                        responseBodyBody3 = responseExecute.body();
                                                                    } else {
                                                                        responseBodyBody3 = null;
                                                                    }
                                                                    if (responseBodyBody3 != null) {
                                                                        responseBodyBody4.close();
                                                                        Unit unit1115 = Unit.INSTANCE;
                                                                    }
                                                                    if (callNewCall != null) {
                                                                        callNewCall.cancel();
                                                                        Unit unit1116 = Unit.INSTANCE;
                                                                    }
                                                                    FileUtility fileUtility17 = FileUtility.INSTANCE;
                                                                    fileUtility17.closeQuietly(bufferedSink);
                                                                    fileUtility17.closeQuietly(bufferedSource);
                                                                    companion13.d(TAG, str + progress.getStatus());
                                                                    downloadError = downloadError9;
                                                                } catch (Throwable th10) {
                                                                    th = th10;
                                                                    str = str;
                                                                    bufferedSink = bufferedSink3;
                                                                    bufferedSource = bufferedSource2;
                                                                    callNewCall = callNewCall;
                                                                    responseExecute = response;
                                                                    bufferedSink2 = bufferedSink;
                                                                    if (responseExecute != null) {
                                                                        responseBodyBody = responseExecute.body();
                                                                    } else {
                                                                        responseBodyBody = null;
                                                                    }
                                                                    if (responseBodyBody != null) {
                                                                        responseBodyBody2.close();
                                                                        Unit unit1117 = Unit.INSTANCE;
                                                                    }
                                                                    if (callNewCall != null) {
                                                                        callNewCall.cancel();
                                                                        Unit unit1118 = Unit.INSTANCE;
                                                                    }
                                                                    FileUtility fileUtility18 = FileUtility.INSTANCE;
                                                                    fileUtility18.closeQuietly(bufferedSink2);
                                                                    fileUtility18.closeQuietly(bufferedSource);
                                                                    Logger.INSTANCE.d(TAG, str + progress.getStatus());
                                                                    throw th;
                                                                }
                                                                file = file;
                                                                bufferedSource2 = bufferedSourceSource;
                                                                bufferedSink3 = bufferedSinkBuffer;
                                                                response = responseExecute;
                                                            } catch (Exception e12) {
                                                                e = e12;
                                                                file = file;
                                                                bufferedSink = bufferedSinkBuffer;
                                                                bufferedSource = bufferedSourceSource;
                                                                callNewCall = callNewCall;
                                                            } catch (Throwable th11) {
                                                                th = th11;
                                                                bufferedSink = bufferedSinkBuffer;
                                                                str = str;
                                                                bufferedSource = bufferedSourceSource;
                                                                callNewCall = callNewCall;
                                                                bufferedSink2 = bufferedSink;
                                                                if (responseExecute != null) {
                                                                    responseBodyBody = responseExecute.body();
                                                                } else {
                                                                    responseBodyBody = null;
                                                                }
                                                                if (responseBodyBody != null) {
                                                                    responseBodyBody2.close();
                                                                    Unit unit1119 = Unit.INSTANCE;
                                                                }
                                                                if (callNewCall != null) {
                                                                    callNewCall.cancel();
                                                                    Unit unit11110 = Unit.INSTANCE;
                                                                }
                                                                FileUtility fileUtility19 = FileUtility.INSTANCE;
                                                                fileUtility19.closeQuietly(bufferedSink2);
                                                                fileUtility19.closeQuietly(bufferedSource);
                                                                Logger.INSTANCE.d(TAG, str + progress.getStatus());
                                                                throw th;
                                                            }
                                                        } catch (Exception e13) {
                                                            e = e13;
                                                            assetDownloader = this;
                                                        } catch (Throwable th12) {
                                                            th = th12;
                                                        }
                                                    } catch (Exception e14) {
                                                        e = e14;
                                                        assetDownloader = this;
                                                        file = file;
                                                        bufferedSink = bufferedSinkBuffer;
                                                        str = str;
                                                        bufferedSource = bufferedSourceSource;
                                                        iCode = iCode;
                                                    } catch (Throwable th13) {
                                                        th = th13;
                                                        bufferedSink = bufferedSinkBuffer;
                                                        str = str;
                                                        bufferedSource = bufferedSourceSource;
                                                    }
                                                } catch (Exception e15) {
                                                    e = e15;
                                                    str = str;
                                                    bufferedSource = bufferedSourceSource;
                                                    iCode = iCode;
                                                    bufferedSink = null;
                                                } catch (Throwable th14) {
                                                    th = th14;
                                                    str = str;
                                                    bufferedSource = bufferedSourceSource;
                                                    bufferedSink2 = null;
                                                }
                                            } catch (Exception e16) {
                                                e = e16;
                                            } catch (Throwable th15) {
                                                th = th15;
                                            }
                                        } catch (Exception e17) {
                                            e = e17;
                                        }
                                    } catch (Throwable th16) {
                                        th = th16;
                                        bufferedSource = null;
                                        bufferedSink2 = null;
                                        if (responseExecute != null) {
                                            responseBodyBody = responseExecute.body();
                                        } else {
                                            responseBodyBody = null;
                                        }
                                        if (responseBodyBody != null) {
                                            responseBodyBody2.close();
                                            Unit unit11111 = Unit.INSTANCE;
                                        }
                                        if (callNewCall != null) {
                                            callNewCall.cancel();
                                            Unit unit11112 = Unit.INSTANCE;
                                        }
                                        FileUtility fileUtility110 = FileUtility.INSTANCE;
                                        fileUtility110.closeQuietly(bufferedSink2);
                                        fileUtility110.closeQuietly(bufferedSource);
                                        Logger.INSTANCE.d(TAG, str + progress.getStatus());
                                        throw th;
                                    }
                                } catch (Exception e18) {
                                    e = e18;
                                    assetDownloader = assetDownloader;
                                    asset = asset;
                                    file = file;
                                    bufferedSink = null;
                                    bufferedSource = null;
                                    Logger.Companion companion14 = Logger.INSTANCE;
                                    companion14.e(TAG, "Download exception for " + asset.getServerPath() + ": " + e);
                                    progress.setStatus(AssetDownloadListener.Progress.ProgressStatus.INSTANCE.getERROR());
                                    AssetDownloadListener.DownloadError downloadError10 = new AssetDownloadListener.DownloadError(iCode, e, AssetDownloadListener.DownloadError.ErrorReason.INSTANCE.getREQUEST_ERROR());
                                    if (responseExecute != null) {
                                        responseBodyBody3 = responseExecute.body();
                                    } else {
                                        responseBodyBody3 = null;
                                    }
                                    if (responseBodyBody3 != null) {
                                        responseBodyBody4.close();
                                        Unit unit11113 = Unit.INSTANCE;
                                    }
                                    if (callNewCall != null) {
                                        callNewCall.cancel();
                                        Unit unit11114 = Unit.INSTANCE;
                                    }
                                    FileUtility fileUtility111 = FileUtility.INSTANCE;
                                    fileUtility111.closeQuietly(bufferedSink);
                                    fileUtility111.closeQuietly(bufferedSource);
                                    companion14.d(TAG, str + progress.getStatus());
                                    downloadError = downloadError10;
                                    status = progress.getStatus();
                                    companion = AssetDownloadListener.Progress.ProgressStatus.INSTANCE;
                                    if (status == companion.getERROR()) {
                                        if (status == companion.getCANCELLED()) {
                                            Logger.INSTANCE.d(TAG, "On cancel " + downloadRequest);
                                            assetDownloader.onProgressChanged(downloadRequest, progress, downloadListener);
                                        } else {
                                            assetDownloader.deliverSuccess(file, downloadRequest, downloadListener);
                                            currentRetryAttempt$vungle_ads_release = downloadRequest.getCurrentRetryAttempt$vungle_ads_release();
                                            if (currentRetryAttempt$vungle_ads_release > 0) {
                                                AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(Sdk.SDKMetric.SDKMetricType.ASSET_DOWNLOAD_RETRY_STATUS, 1L, downloadRequest.getLogEntry(), "retryCount=" + currentRetryAttempt$vungle_ads_release + " url=" + downloadRequest.getAsset().getServerPath());
                                            }
                                        }
                                        return null;
                                    }
                                    return downloadError;
                                }
                                status = progress.getStatus();
                                companion = AssetDownloadListener.Progress.ProgressStatus.INSTANCE;
                                if (status == companion.getERROR()) {
                                    if (status == companion.getCANCELLED()) {
                                        Logger.INSTANCE.d(TAG, "On cancel " + downloadRequest);
                                        assetDownloader.onProgressChanged(downloadRequest, progress, downloadListener);
                                    } else {
                                        assetDownloader.deliverSuccess(file, downloadRequest, downloadListener);
                                        currentRetryAttempt$vungle_ads_release = downloadRequest.getCurrentRetryAttempt$vungle_ads_release();
                                        if (currentRetryAttempt$vungle_ads_release > 0) {
                                            AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(Sdk.SDKMetric.SDKMetricType.ASSET_DOWNLOAD_RETRY_STATUS, 1L, downloadRequest.getLogEntry(), "retryCount=" + currentRetryAttempt$vungle_ads_release + " url=" + downloadRequest.getAsset().getServerPath());
                                        }
                                    }
                                    return null;
                                }
                                return downloadError;
                            } catch (Exception e19) {
                                e = e19;
                                bufferedSink = null;
                                bufferedSource = null;
                                Logger.Companion companion15 = Logger.INSTANCE;
                                companion15.e(TAG, "Download exception for " + asset.getServerPath() + ": " + e);
                                progress.setStatus(AssetDownloadListener.Progress.ProgressStatus.INSTANCE.getERROR());
                                AssetDownloadListener.DownloadError downloadError11 = new AssetDownloadListener.DownloadError(iCode, e, AssetDownloadListener.DownloadError.ErrorReason.INSTANCE.getREQUEST_ERROR());
                                if (responseExecute != null) {
                                    responseBodyBody3 = responseExecute.body();
                                } else {
                                    responseBodyBody3 = null;
                                }
                                if (responseBodyBody3 != null) {
                                    responseBodyBody4.close();
                                    Unit unit11115 = Unit.INSTANCE;
                                }
                                if (callNewCall != null) {
                                    callNewCall.cancel();
                                    Unit unit11116 = Unit.INSTANCE;
                                }
                                FileUtility fileUtility112 = FileUtility.INSTANCE;
                                fileUtility112.closeQuietly(bufferedSink);
                                fileUtility112.closeQuietly(bufferedSource);
                                companion15.d(TAG, str + progress.getStatus());
                                downloadError = downloadError11;
                                status = progress.getStatus();
                                companion = AssetDownloadListener.Progress.ProgressStatus.INSTANCE;
                                if (status == companion.getERROR()) {
                                    if (status == companion.getCANCELLED()) {
                                        Logger.INSTANCE.d(TAG, "On cancel " + downloadRequest);
                                        assetDownloader.onProgressChanged(downloadRequest, progress, downloadListener);
                                    } else {
                                        assetDownloader.deliverSuccess(file, downloadRequest, downloadListener);
                                        currentRetryAttempt$vungle_ads_release = downloadRequest.getCurrentRetryAttempt$vungle_ads_release();
                                        if (currentRetryAttempt$vungle_ads_release > 0) {
                                            AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(Sdk.SDKMetric.SDKMetricType.ASSET_DOWNLOAD_RETRY_STATUS, 1L, downloadRequest.getLogEntry(), "retryCount=" + currentRetryAttempt$vungle_ads_release + " url=" + downloadRequest.getAsset().getServerPath());
                                        }
                                    }
                                    return null;
                                }
                                return downloadError;
                            }
                        } catch (Exception e20) {
                            e = e20;
                        }
                    } catch (Throwable th17) {
                        th = th17;
                    }
                } catch (Exception e21) {
                    e = e21;
                    bufferedSink = null;
                    bufferedSource = null;
                    responseExecute = null;
                } catch (Throwable th18) {
                    th = th18;
                    bufferedSource = null;
                    bufferedSink2 = null;
                    responseExecute = null;
                }
            } catch (Exception e22) {
                e = e22;
                assetDownloader = assetDownloader;
                bufferedSink = null;
                callNewCall = null;
                responseExecute = null;
                file = file;
                asset = asset;
                bufferedSource = null;
            } catch (Throwable th19) {
                th = th19;
                bufferedSource = null;
                callNewCall = null;
                bufferedSink2 = null;
                responseExecute = null;
            }
        } catch (Exception e23) {
            e = e23;
            bufferedSink = null;
            bufferedSource = null;
            callNewCall = null;
        } catch (Throwable th20) {
            th = th20;
            bufferedSource = null;
            callNewCall = null;
        }
        if (responseExecute != null) {
            responseBodyBody = responseExecute.body();
        } else {
            responseBodyBody = null;
        }
        if (responseBodyBody != null && (responseBodyBody2 = responseExecute.body()) != null) {
            responseBodyBody2.close();
            Unit unit11117 = Unit.INSTANCE;
        }
        if (callNewCall != null) {
            callNewCall.cancel();
            Unit unit11118 = Unit.INSTANCE;
        }
        FileUtility fileUtility113 = FileUtility.INSTANCE;
        fileUtility113.closeQuietly(bufferedSink2);
        fileUtility113.closeQuietly(bufferedSource);
        Logger.INSTANCE.d(TAG, str + progress.getStatus());
        throw th;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void launchRequestWithRetry(DownloadRequest downloadRequest, AssetDownloadListener downloadListener) throws Throwable {
        if (downloadListener != null) {
            downloadListener.onStart(downloadRequest);
        }
        AssetDownloadListener.DownloadError downloadErrorLaunchRequest = launchRequest(downloadRequest, downloadListener);
        while (downloadErrorLaunchRequest != null && shouldRetryDownload(downloadRequest, downloadErrorLaunchRequest)) {
            downloadRequest.incrementRetryAttempt$vungle_ads_release();
            downloadRequest.recordRetryReason$vungle_ads_release("Error: " + downloadErrorLaunchRequest.getCause().getMessage() + ", Code: " + downloadErrorLaunchRequest.getServerCode() + ", Reason: " + downloadErrorLaunchRequest.getReason());
            Logger.INSTANCE.w(TAG, "Download failed, retrying immediately. Attempt " + downloadRequest.getCurrentRetryAttempt$vungle_ads_release() + '/' + downloadRequest.getMaxRetries() + ". URL: " + downloadRequest.getAsset().getServerPath() + ", Error: " + downloadErrorLaunchRequest.getCause().getMessage());
            downloadErrorLaunchRequest = launchRequest(downloadRequest, downloadListener);
        }
        if (downloadErrorLaunchRequest != null) {
            Logger.INSTANCE.e(TAG, "Download failed after " + (downloadRequest.getCurrentRetryAttempt$vungle_ads_release() + 1) + " attempts. URL: " + downloadRequest.getAsset().getServerPath() + ". Retry history: " + downloadRequest.getRetryReasons$vungle_ads_release());
            if (downloadRequest.getCurrentRetryAttempt$vungle_ads_release() > 0) {
                AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(Sdk.SDKMetric.SDKMetricType.ASSET_DOWNLOAD_RETRY_STATUS, 2L, downloadRequest.getLogEntry(), "retryCount=" + downloadRequest.getCurrentRetryAttempt$vungle_ads_release() + " url=" + downloadRequest.getAsset().getServerPath());
            }
            deliverError(downloadRequest, downloadListener, downloadErrorLaunchRequest);
        }
    }

    private final void onProgressChanged(DownloadRequest downloadRequest, AssetDownloadListener.Progress progress, AssetDownloadListener downloadListener) {
        if (downloadListener != null) {
            downloadListener.onProgress(progress, downloadRequest);
        }
    }

    private final boolean shouldRetryDownload(DownloadRequest downloadRequest, AssetDownloadListener.DownloadError downloadError) {
        if (downloadRequest.isCancelled()) {
            Logger.INSTANCE.d(TAG, "Download cancelled, not retrying");
            return false;
        }
        Integer percentage = downloadRequest.getAsset().getPercentage();
        if (percentage != null && percentage.intValue() < 100) {
            Logger.INSTANCE.d(TAG, "Partial download asset (percentage=" + percentage + "), not retrying");
            return false;
        }
        if (!downloadRequest.canRetry$vungle_ads_release()) {
            Logger.INSTANCE.d(TAG, "Max retry attempts reached (" + downloadRequest.getMaxRetries() + ')');
            return false;
        }
        if (AssetDownloadListener.DownloadError.INSTANCE.shouldRetry(downloadError)) {
            return true;
        }
        Logger.INSTANCE.d(TAG, "Error reason " + downloadError.getReason() + " is not retryable");
        return false;
    }

    @Override // com.vungle.ads.internal.downloader.Downloader
    public void cancel(@Nullable DownloadRequest request) {
        if (request == null || request.isCancelled()) {
            return;
        }
        request.cancel();
    }

    @Override // com.vungle.ads.internal.downloader.Downloader
    public void cancelAll() {
        Iterator<T> it = this.transitioning.iterator();
        while (it.hasNext()) {
            cancel((DownloadRequest) it.next());
        }
        this.transitioning.clear();
    }

    @Override // com.vungle.ads.internal.downloader.Downloader
    public void download(@Nullable final DownloadRequest downloadRequest, @Nullable final AssetDownloadListener downloadListener) {
        if (downloadRequest == null) {
            return;
        }
        this.transitioning.add(downloadRequest);
        this.downloadExecutor.execute(new PriorityRunnable() { // from class: com.vungle.ads.internal.downloader.AssetDownloader.download.1
            @Override // com.vungle.ads.internal.task.PriorityRunnable
            public int getPriority() {
                return downloadRequest.getPriority();
            }

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                AssetDownloader.this.launchRequestWithRetry(downloadRequest, downloadListener);
            }
        }, new Runnable() { // from class: com.vungle.ads.internal.downloader.a
            @Override // java.lang.Runnable
            public final void run() {
                AssetDownloader.m96download$lambda0(downloadRequest, this, downloadListener);
            }
        });
    }
}
