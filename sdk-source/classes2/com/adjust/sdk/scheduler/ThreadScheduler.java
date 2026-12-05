package com.adjust.sdk.scheduler;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public interface ThreadScheduler extends ThreadExecutor {
    void schedule(Runnable runnable, long j2);
}
