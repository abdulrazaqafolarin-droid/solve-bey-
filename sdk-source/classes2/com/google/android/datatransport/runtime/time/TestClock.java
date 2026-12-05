package com.google.android.datatransport.runtime.time;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class TestClock implements Clock {
    public final AtomicLong a;

    public TestClock(long j2) {
        this.a = new AtomicLong(j2);
    }

    public void advance(long j2) {
        if (j2 < 0) {
            throw new IllegalArgumentException("cannot advance time backwards.");
        }
        this.a.addAndGet(j2);
    }

    @Override // com.google.android.datatransport.runtime.time.Clock
    public long getTime() {
        return this.a.get();
    }

    public void tick() {
        advance(1L);
    }
}
