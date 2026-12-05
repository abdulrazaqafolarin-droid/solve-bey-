package org.reactivestreams;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
public interface Publisher<T> {
    void subscribe(Subscriber<? super T> subscriber);
}
