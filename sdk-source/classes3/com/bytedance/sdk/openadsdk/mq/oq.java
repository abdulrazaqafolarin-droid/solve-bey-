package com.bytedance.sdk.openadsdk.mq;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq {
    private kq csi;
    private int fou;
    private syt oq;
    private ScheduledExecutorService kq = null;
    private long bob = 0;

    public interface kq {
    }

    public oq(syt sytVar, int i) {
        this.oq = sytVar;
        this.fou = i;
    }

    public void kq(long j) {
        this.bob = j;
    }

    public boolean oq() {
        ScheduledExecutorService scheduledExecutorService = this.kq;
        if (scheduledExecutorService != null) {
            return scheduledExecutorService.isShutdown();
        }
        return true;
    }

    public void kq(int i) {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1);
        this.kq = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mq.oq.1
            @Override // java.lang.Runnable
            public void run() {
                System.currentTimeMillis();
                long unused = oq.this.bob;
                if (System.currentTimeMillis() - oq.this.bob > oq.this.fou) {
                    oq.this.kq.shutdown();
                    if (oq.this.oq != null) {
                        oq.this.oq.oq(0, "Automatic detection of stuck");
                    }
                    if (oq.this.csi != null) {
                        kq unused2 = oq.this.csi;
                    }
                }
            }
        }, 0L, i, TimeUnit.MILLISECONDS);
    }

    public void kq() {
        ScheduledExecutorService scheduledExecutorService = this.kq;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
        }
    }
}
