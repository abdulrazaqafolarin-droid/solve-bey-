package com.vungle.ads.internal.executor;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Executors.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0012\u0010\n\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0012\u0010\f\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u0012\u0010\u000e\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0005R\u0012\u0010\u0010\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0005R\u0012\u0010\u0012\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0005¨\u0006\u0014"}, d2 = {"Lcom/vungle/ads/internal/executor/Executors;", "", "apiExecutor", "Lcom/vungle/ads/internal/executor/VungleThreadPoolExecutor;", "getApiExecutor", "()Lcom/vungle/ads/internal/executor/VungleThreadPoolExecutor;", "backgroundExecutor", "getBackgroundExecutor", "downloaderExecutor", "getDownloaderExecutor", "ioExecutor", "getIoExecutor", "jobExecutor", "getJobExecutor", "loggerExecutor", "getLoggerExecutor", "offloadExecutor", "getOffloadExecutor", "uaExecutor", "getUaExecutor", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface Executors {
    @NotNull
    VungleThreadPoolExecutor getApiExecutor();

    @NotNull
    VungleThreadPoolExecutor getBackgroundExecutor();

    @NotNull
    VungleThreadPoolExecutor getDownloaderExecutor();

    @NotNull
    VungleThreadPoolExecutor getIoExecutor();

    @NotNull
    VungleThreadPoolExecutor getJobExecutor();

    @NotNull
    VungleThreadPoolExecutor getLoggerExecutor();

    @NotNull
    VungleThreadPoolExecutor getOffloadExecutor();

    @NotNull
    VungleThreadPoolExecutor getUaExecutor();
}
