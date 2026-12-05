package com.flyjingfish.openimagelib.utils;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
abstract class OnceReadValue<P, T> {
    public volatile boolean a = false;
    public T b;

    public T a(P p2) {
        if (this.a) {
            return this.b;
        }
        synchronized (this) {
            try {
                if (!this.a) {
                    this.b = b(p2);
                    this.a = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.b;
    }

    public abstract T b(P p2);
}
