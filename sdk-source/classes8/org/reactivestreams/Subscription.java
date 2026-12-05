package org.reactivestreams;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
public interface Subscription {
    void cancel();

    void request(long j);
}
