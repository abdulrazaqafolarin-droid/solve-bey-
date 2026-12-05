package androidx.media3.exoplayer.offline;

import androidx.annotation.Nullable;
import androidx.media3.common.MediaItem;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.RunnableFutureTask;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.cache.CacheDataSource;
import androidx.media3.datasource.cache.CacheWriter;
import java.io.IOException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@UnstableApi
public final class ProgressiveDownloader implements Downloader {
    private final CacheWriter cacheWriter;
    private final CacheDataSource dataSource;
    private final DataSpec dataSpec;
    private volatile RunnableFutureTask<Void, IOException> downloadRunnable;
    private final Executor executor;
    private volatile boolean isCanceled;

    @Nullable
    private final PriorityTaskManager priorityTaskManager;

    @Nullable
    private Downloader.ProgressListener progressListener;

    public ProgressiveDownloader(MediaItem mediaItem, CacheDataSource.Factory factory) {
        this(mediaItem, factory, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onProgress(long j2, long j3, long j4) {
        Downloader.ProgressListener progressListener = this.progressListener;
        if (progressListener == null) {
            return;
        }
        progressListener.onProgress(j2, j3, (j2 == -1 || j2 == 0) ? -1.0f : (j3 * 100.0f) / j2);
    }

    @Override // androidx.media3.exoplayer.offline.Downloader
    public void cancel() {
        this.isCanceled = true;
        RunnableFutureTask<Void, IOException> runnableFutureTask = this.downloadRunnable;
        if (runnableFutureTask != null) {
            runnableFutureTask.cancel(true);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0021 */
    @Override // androidx.media3.exoplayer.offline.Downloader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void download(@androidx.annotation.Nullable androidx.media3.exoplayer.offline.Downloader.ProgressListener r4) throws java.lang.InterruptedException, java.io.IOException {
        /*
            r3 = this;
            r3.progressListener = r4
            androidx.media3.common.PriorityTaskManager r4 = r3.priorityTaskManager
            r0 = -4000(0xfffffffffffff060, float:NaN)
            if (r4 == 0) goto Lb
            r4.add(r0)
        Lb:
            r4 = 0
        Lc:
            if (r4 != 0) goto L5f
            boolean r1 = r3.isCanceled     // Catch: java.lang.Throwable -> L21
            if (r1 != 0) goto L5f
            androidx.media3.exoplayer.offline.ProgressiveDownloader$1 r1 = new androidx.media3.exoplayer.offline.ProgressiveDownloader$1     // Catch: java.lang.Throwable -> L21
            r1.<init>()     // Catch: java.lang.Throwable -> L21
            r3.downloadRunnable = r1     // Catch: java.lang.Throwable -> L21
            androidx.media3.common.PriorityTaskManager r1 = r3.priorityTaskManager     // Catch: java.lang.Throwable -> L21
            if (r1 == 0) goto L23
            r1.proceed(r0)     // Catch: java.lang.Throwable -> L21
            goto L23
        L21:
            r4 = move-exception
            goto L4c
        L23:
            java.util.concurrent.Executor r1 = r3.executor     // Catch: java.lang.Throwable -> L21
            androidx.media3.common.util.RunnableFutureTask<java.lang.Void, java.io.IOException> r2 = r3.downloadRunnable     // Catch: java.lang.Throwable -> L21
            r1.execute(r2)     // Catch: java.lang.Throwable -> L21
            androidx.media3.common.util.RunnableFutureTask<java.lang.Void, java.io.IOException> r1 = r3.downloadRunnable     // Catch: java.lang.Throwable -> L21 java.util.concurrent.ExecutionException -> L31
            r1.get()     // Catch: java.lang.Throwable -> L21 java.util.concurrent.ExecutionException -> L31
            r4 = 1
            goto Lc
        L31:
            r1 = move-exception
            java.lang.Throwable r1 = r1.getCause()     // Catch: java.lang.Throwable -> L21
            java.lang.Object r1 = androidx.media3.common.util.Assertions.checkNotNull(r1)     // Catch: java.lang.Throwable -> L21
            java.lang.Throwable r1 = (java.lang.Throwable) r1     // Catch: java.lang.Throwable -> L21
            boolean r2 = r1 instanceof androidx.media3.common.PriorityTaskManager.PriorityTooLowException     // Catch: java.lang.Throwable -> L21
            if (r2 == 0) goto L41
            goto Lc
        L41:
            boolean r2 = r1 instanceof java.io.IOException     // Catch: java.lang.Throwable -> L21
            if (r2 != 0) goto L49
            androidx.media3.common.util.Util.sneakyThrow(r1)     // Catch: java.lang.Throwable -> L21
            goto Lc
        L49:
            java.io.IOException r1 = (java.io.IOException) r1     // Catch: java.lang.Throwable -> L21
            throw r1     // Catch: java.lang.Throwable -> L21
        L4c:
            androidx.media3.common.util.RunnableFutureTask<java.lang.Void, java.io.IOException> r1 = r3.downloadRunnable
            java.lang.Object r1 = androidx.media3.common.util.Assertions.checkNotNull(r1)
            androidx.media3.common.util.RunnableFutureTask r1 = (androidx.media3.common.util.RunnableFutureTask) r1
            r1.blockUntilFinished()
            androidx.media3.common.PriorityTaskManager r1 = r3.priorityTaskManager
            if (r1 == 0) goto L5e
            r1.remove(r0)
        L5e:
            throw r4
        L5f:
            androidx.media3.common.util.RunnableFutureTask<java.lang.Void, java.io.IOException> r4 = r3.downloadRunnable
            java.lang.Object r4 = androidx.media3.common.util.Assertions.checkNotNull(r4)
            androidx.media3.common.util.RunnableFutureTask r4 = (androidx.media3.common.util.RunnableFutureTask) r4
            r4.blockUntilFinished()
            androidx.media3.common.PriorityTaskManager r4 = r3.priorityTaskManager
            if (r4 == 0) goto L71
            r4.remove(r0)
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.offline.ProgressiveDownloader.download(androidx.media3.exoplayer.offline.Downloader$ProgressListener):void");
    }

    @Override // androidx.media3.exoplayer.offline.Downloader
    public void remove() {
        this.dataSource.getCache().removeResource(this.dataSource.getCacheKeyFactory().buildCacheKey(this.dataSpec));
    }

    public ProgressiveDownloader(MediaItem mediaItem, CacheDataSource.Factory factory, Executor executor) {
        this.executor = (Executor) Assertions.checkNotNull(executor);
        Assertions.checkNotNull(mediaItem.localConfiguration);
        DataSpec dataSpecBuild = new DataSpec.Builder().setUri(mediaItem.localConfiguration.uri).setKey(mediaItem.localConfiguration.customCacheKey).setFlags(4).build();
        this.dataSpec = dataSpecBuild;
        CacheDataSource cacheDataSourceCreateDataSourceForDownloading = factory.createDataSourceForDownloading();
        this.dataSource = cacheDataSourceCreateDataSourceForDownloading;
        this.cacheWriter = new CacheWriter(cacheDataSourceCreateDataSourceForDownloading, dataSpecBuild, (byte[]) null, new CacheWriter.ProgressListener() { // from class: androidx.media3.exoplayer.offline.o
            public final void onProgress(long j2, long j3, long j4) {
                this.a.onProgress(j2, j3, j4);
            }
        });
        this.priorityTaskManager = factory.getUpstreamPriorityTaskManager();
    }
}
