package com.bytedance.sdk.component.csi.fou.bob.kq;

import java.lang.ref.SoftReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob<K, V> {
    private final LinkedHashMap<K, SoftReference<V>> kq = new LinkedHashMap<>(0, 0.75f, true);
    private int oq;

    public bob(int i) {
        this.oq = i;
    }

    public synchronized V kq(K k) {
        V v2 = null;
        if (k == null) {
            return null;
        }
        if (this.oq <= 0) {
            return null;
        }
        SoftReference<V> softReference = this.kq.get(k);
        if (softReference != null) {
            v2 = softReference.get();
            if (v2 != null) {
                return v2;
            }
            this.kq.remove(k);
        }
        return v2;
    }

    public final synchronized String toString() {
        return String.format("LruCache[maxCount=%d,size=%d]", Integer.valueOf(this.oq), Integer.valueOf(this.kq.size()));
    }

    public synchronized void kq(K k, V v2) {
        if (this.oq <= 0) {
            return;
        }
        if (k == null || v2 == null) {
            return;
        }
        this.kq.put(k, new SoftReference<>(v2));
        int size = this.kq.size();
        int i = this.oq;
        if (size > i) {
            kq((int) (((double) i) * 0.7d));
        }
    }

    public synchronized void kq(int i) {
        int size = this.kq.size() - i;
        if (size > 0) {
            Iterator<Map.Entry<K, SoftReference<V>>> it = this.kq.entrySet().iterator();
            for (int i2 = 0; i2 < size; i2++) {
                it.next();
                it.remove();
            }
        }
        if (i == 0) {
            return;
        }
        Iterator<Map.Entry<K, SoftReference<V>>> it2 = this.kq.entrySet().iterator();
        while (it2.hasNext()) {
            if (it2.next().getValue().get() == null) {
                it2.remove();
            }
        }
    }
}
