package com.bytedance.adsdk.oq;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class suf<K, V> {
    private int bob;
    private int csi;
    private int fou;
    private final LinkedHashMap<K, V> kq;
    private int oq;
    private int rhi;
    private int rjo;
    private int syt;

    public suf(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.bob = i;
        this.kq = new LinkedHashMap<>(0, 0.75f, true);
    }

    private int bob(K k, V v2) {
        int iOq = oq(k, v2);
        if (iOq >= 0) {
            return iOq;
        }
        throw new IllegalStateException("Negative size: " + k + "=" + v2);
    }

    public final V kq(K k) {
        V vPut;
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                V v2 = this.kq.get(k);
                if (v2 != null) {
                    this.rjo++;
                    return v2;
                }
                this.syt++;
                V vOq = oq(k);
                if (vOq == null) {
                    return null;
                }
                synchronized (this) {
                    try {
                        this.csi++;
                        vPut = this.kq.put(k, vOq);
                        if (vPut != null) {
                            this.kq.put(k, vPut);
                        } else {
                            this.oq += bob(k, vOq);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (vPut != null) {
                    return vPut;
                }
                kq(this.bob);
                return vOq;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int oq(K k, V v2) {
        return 1;
    }

    public final synchronized String toString() {
        int i;
        int i2;
        try {
            i = this.rjo;
            i2 = this.syt + i;
        } catch (Throwable th) {
            throw th;
        }
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.bob), Integer.valueOf(this.rjo), Integer.valueOf(this.syt), Integer.valueOf(i2 != 0 ? (i * 100) / i2 : 0));
    }

    public V oq(K k) {
        return null;
    }

    public final V kq(K k, V v2) {
        V vPut;
        if (k != null && v2 != null) {
            synchronized (this) {
                try {
                    this.fou++;
                    this.oq += bob(k, v2);
                    vPut = this.kq.put(k, v2);
                    if (vPut != null) {
                        this.oq -= bob(k, vPut);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            kq(this.bob);
            return vPut;
        }
        throw new NullPointerException("key == null || value == null");
    }

    public void kq(int i) {
        while (true) {
            synchronized (this) {
                try {
                    if (this.oq < 0 || (this.kq.isEmpty() && this.oq != 0)) {
                        break;
                    }
                    if (this.oq > i && !this.kq.isEmpty()) {
                        Map.Entry<K, V> next = this.kq.entrySet().iterator().next();
                        K key = next.getKey();
                        V value = next.getValue();
                        this.kq.remove(key);
                        this.oq -= bob(key, value);
                        this.rhi++;
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
    }
}
