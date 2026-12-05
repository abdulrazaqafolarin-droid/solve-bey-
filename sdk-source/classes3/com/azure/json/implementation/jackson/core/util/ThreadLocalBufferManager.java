package com.azure.json.implementation.jackson.core.util;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class ThreadLocalBufferManager {
    public final Object a = new Object();
    public final Map<SoftReference<BufferRecycler>, Boolean> b = new ConcurrentHashMap();
    public final ReferenceQueue<BufferRecycler> c = new ReferenceQueue<>();

    public static final class ThreadLocalBufferManagerHolder {
        public static final ThreadLocalBufferManager a = new ThreadLocalBufferManager();
    }

    public static ThreadLocalBufferManager a() {
        return ThreadLocalBufferManagerHolder.a;
    }

    public int b() {
        int i;
        synchronized (this.a) {
            try {
                c();
                Iterator<SoftReference<BufferRecycler>> it = this.b.keySet().iterator();
                i = 0;
                while (it.hasNext()) {
                    it.next().clear();
                    i++;
                }
                this.b.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    public final void c() {
        while (true) {
            SoftReference softReference = (SoftReference) this.c.poll();
            if (softReference == null) {
                return;
            } else {
                this.b.remove(softReference);
            }
        }
    }

    public SoftReference<BufferRecycler> d(BufferRecycler bufferRecycler) {
        SoftReference<BufferRecycler> softReference = new SoftReference<>(bufferRecycler, this.c);
        this.b.put(softReference, Boolean.TRUE);
        c();
        return softReference;
    }
}
