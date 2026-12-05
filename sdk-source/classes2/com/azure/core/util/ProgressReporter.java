package com.azure.core.util;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ProgressReporter {
    public static final AtomicLongFieldUpdater<ProgressReporter> e = AtomicLongFieldUpdater.newUpdater(ProgressReporter.class, "d");
    public final ProgressListener a;
    public final Lock b;
    public final ProgressReporter c;
    public volatile long d;

    public ProgressReporter(ProgressListener progressListener) {
        Objects.requireNonNull(progressListener, "'progressListener' must not be null");
        this.a = progressListener;
        this.b = new ReentrantLock();
        this.c = null;
    }

    public static ProgressReporter withProgressListener(ProgressListener progressListener) {
        return new ProgressReporter(progressListener);
    }

    public ProgressReporter createChild() {
        return new ProgressReporter(this);
    }

    public void reportProgress(long j2) {
        try {
            Lock lock = this.b;
            if (lock != null) {
                lock.lock();
            }
            long jAddAndGet = e.addAndGet(this, j2);
            ProgressReporter progressReporter = this.c;
            if (progressReporter != null) {
                progressReporter.reportProgress(j2);
            }
            ProgressListener progressListener = this.a;
            if (progressListener != null) {
                progressListener.handleProgress(jAddAndGet);
            }
        } finally {
            Lock lock2 = this.b;
            if (lock2 != null) {
                lock2.unlock();
            }
        }
    }

    public void reset() {
        try {
            Lock lock = this.b;
            if (lock != null) {
                lock.lock();
            }
            long andSet = e.getAndSet(this, 0L);
            ProgressReporter progressReporter = this.c;
            if (progressReporter != null) {
                progressReporter.reportProgress(andSet * (-1));
            }
            ProgressListener progressListener = this.a;
            if (progressListener != null) {
                progressListener.handleProgress(0L);
            }
        } finally {
            Lock lock2 = this.b;
            if (lock2 != null) {
                lock2.unlock();
            }
        }
    }

    public ProgressReporter(ProgressReporter progressReporter) {
        Objects.requireNonNull(progressReporter, "'parent' must not be null");
        this.c = progressReporter;
        this.a = null;
        this.b = null;
    }
}
