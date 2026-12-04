package com.mathsolvenow.panda.app.ad.helper;

import kotlin.Metadata;

/* JADX INFO: compiled from: IAdRetryManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0007H&¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/helper/IAdRetryManager;", "", "startRetryTimer", "", "stopRetryTimer", "resetRetryTimer", "shouldEnableRetry", "", "performRetry", "isRetryTimerRunning", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IAdRetryManager {
    boolean isRetryTimerRunning();

    void performRetry();

    void resetRetryTimer();

    boolean shouldEnableRetry();

    void startRetryTimer();

    void stopRetryTimer();
}
