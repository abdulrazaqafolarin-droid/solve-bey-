package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.TransportContext;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public interface WorkScheduler {
    void schedule(TransportContext transportContext, int i2);

    void schedule(TransportContext transportContext, int i2, boolean z);
}
