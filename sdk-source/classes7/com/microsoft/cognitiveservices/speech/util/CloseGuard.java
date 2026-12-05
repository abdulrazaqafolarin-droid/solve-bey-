package com.microsoft.cognitiveservices.speech.util;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class CloseGuard {
    public AtomicBoolean a = new AtomicBoolean();
    public AtomicInteger b = new AtomicInteger();

    public CloseGuard() {
        this.a.set(false);
        this.b.set(0);
    }

    public void closeObject() {
        this.a.set(true);
        while (true) {
            int i = 0;
            while (!this.b.compareAndSet(0, -1) && this.b.get() != -1) {
                int i2 = i + 1;
                if (i == 100) {
                    Thread.yield();
                } else {
                    i = i2;
                }
            }
            return;
        }
    }

    public void enterUseObject() {
        if (this.a.get()) {
            throw new IllegalStateException("Attempt to use closed object rejected.");
        }
        int i = 0;
        int i2 = 0;
        while (!this.b.compareAndSet(i, i + 1)) {
            int i3 = i2 + 1;
            if (i2 == 100) {
                Thread.yield();
                i2 = 0;
            } else {
                i2 = i3;
            }
            i = this.b.get();
            if (i == -1) {
                throw new IllegalStateException("Attempt to use closed object rejected.");
            }
        }
    }

    public void exitUseObject() {
        this.b.decrementAndGet();
    }
}
