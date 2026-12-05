package com.bytedance.sdk.component.csi.bob.kq;

import android.util.Log;
import java.lang.ref.SoftReference;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob<K, V> {
    private int bob;
    private int csi;
    private int fou;
    private final LinkedHashMap<K, SoftReference<V>> kq;
    private int oq;
    private int rhi;
    private int rjo;
    private int syt;

    public bob(int i) {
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
        V v2;
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                SoftReference<V> softReference = this.kq.get(k);
                if (softReference != null) {
                    v2 = softReference.get();
                    if (v2 != null) {
                        this.rjo++;
                        return v2;
                    }
                    this.kq.remove(k);
                } else {
                    v2 = null;
                }
                this.syt++;
                V vOq = oq(k);
                if (vOq == null) {
                    return null;
                }
                synchronized (this) {
                    try {
                        this.csi++;
                        SoftReference<V> softReferencePut = this.kq.put(k, new SoftReference<>(vOq));
                        if (softReferencePut != null) {
                            v2 = softReferencePut.get();
                        }
                        if (v2 != null) {
                            this.kq.put(k, softReferencePut);
                        } else {
                            this.oq += bob(k, vOq);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (v2 != null) {
                    return v2;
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
        return String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.bob), Integer.valueOf(this.rjo), Integer.valueOf(this.syt), Integer.valueOf(i2 != 0 ? (i * 100) / i2 : 0));
    }

    public V oq(K k) {
        return null;
    }

    public final V kq(K k, V v2) {
        V v3;
        if (k != null && v2 != null) {
            synchronized (this) {
                try {
                    this.fou++;
                    this.oq += bob(k, v2);
                    SoftReference<V> softReferencePut = this.kq.put(k, new SoftReference<>(v2));
                    if (softReferencePut != null) {
                        v3 = softReferencePut.get();
                        if (v3 != null) {
                            this.oq -= bob(k, v3);
                        }
                    } else {
                        v3 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            kq(this.bob);
            return v3;
        }
        throw new NullPointerException("key == null || value == null");
    }

    public void kq(int i) {
        while (true) {
            synchronized (this) {
                try {
                    if (this.oq < 0 || (this.kq.isEmpty() && this.oq != 0)) {
                        break;
                        break;
                    }
                    if (this.oq <= i) {
                        return;
                    }
                    Map.Entry<K, SoftReference<V>> next = this.kq.entrySet().iterator().next();
                    if (next == null) {
                        return;
                    }
                    K key = next.getKey();
                    SoftReference<V> value = next.getValue();
                    this.kq.remove(key);
                    if (value != null) {
                        this.oq -= bob(key, value.get());
                    }
                    this.rhi++;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Log.e("LruCache", "oom maybe occured, clear cache. size= " + this.oq + ", maxSize: " + i);
        this.oq = 0;
        this.kq.clear();
    }
}
