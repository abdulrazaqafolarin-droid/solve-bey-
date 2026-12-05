package com.microsoft.cognitiveservices.speech.util;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class EventHandlerImpl<T> {
    public Runnable b;
    public AtomicInteger d;
    public ArrayList<EventHandler<T>> a = new ArrayList<>();
    public boolean c = false;

    public EventHandlerImpl(AtomicInteger atomicInteger) {
        this.d = atomicInteger;
    }

    public void addEventListener(EventHandler<T> eventHandler) {
        synchronized (this) {
            try {
                if (!this.c) {
                    this.c = true;
                    Runnable runnable = this.b;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.a.add(eventHandler);
    }

    public void fireEvent(Object obj, T t) {
        for (EventHandler<T> eventHandler : this.a) {
            AtomicInteger atomicInteger = this.d;
            if (atomicInteger != null) {
                atomicInteger.incrementAndGet();
            }
            eventHandler.onEvent(obj, t);
            AtomicInteger atomicInteger2 = this.d;
            if (atomicInteger2 != null) {
                atomicInteger2.decrementAndGet();
            }
        }
    }

    public boolean isUpdateNotificationOnConnectedFired() {
        return this.c;
    }

    public void removeEventListener(EventHandler<T> eventHandler) {
        this.a.remove(eventHandler);
    }

    public void updateNotificationOnConnected(Runnable runnable) {
        synchronized (this) {
            try {
                if (this.c) {
                    runnable.run();
                }
                this.b = runnable;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
