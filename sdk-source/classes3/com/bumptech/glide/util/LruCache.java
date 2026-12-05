package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class LruCache<T, Y> {
    public final Map<T, Entry<Y>> a = new LinkedHashMap(100, 0.75f, true);
    public final long b;
    public long c;
    public long d;

    public static final class Entry<Y> {
        public final Y a;
        public final int b;

        public Entry(Y y2, int i) {
            this.a = y2;
            this.b = i;
        }
    }

    public LruCache(long j) {
        this.b = j;
        this.c = j;
    }

    public final void a() {
        trimToSize(this.c);
    }

    public void clearMemory() {
        trimToSize(0L);
    }

    public synchronized boolean contains(@NonNull T t2) {
        return this.a.containsKey(t2);
    }

    @Nullable
    public synchronized Y get(@NonNull T t2) {
        Entry<Y> entry;
        entry = this.a.get(t2);
        return entry != null ? entry.a : null;
    }

    public synchronized int getCount() {
        return this.a.size();
    }

    public synchronized long getCurrentSize() {
        return this.d;
    }

    public synchronized long getMaxSize() {
        return this.c;
    }

    public int getSize(@Nullable Y y2) {
        return 1;
    }

    @Nullable
    public synchronized Y put(@NonNull T t2, @Nullable Y y2) {
        int size = getSize(y2);
        long j = size;
        if (j >= this.c) {
            onItemEvicted(t2, y2);
            return null;
        }
        if (y2 != null) {
            this.d += j;
        }
        Entry<Y> entryPut = this.a.put(t2, y2 == null ? null : new Entry<>(y2, size));
        if (entryPut != null) {
            this.d -= (long) entryPut.b;
            if (!entryPut.a.equals(y2)) {
                onItemEvicted(t2, entryPut.a);
            }
        }
        a();
        return entryPut != null ? entryPut.a : null;
    }

    @Nullable
    public synchronized Y remove(@NonNull T t2) {
        Entry<Y> entryRemove = this.a.remove(t2);
        if (entryRemove == null) {
            return null;
        }
        this.d -= (long) entryRemove.b;
        return entryRemove.a;
    }

    public synchronized void setSizeMultiplier(float f) {
        try {
            if (f < 0.0f) {
                throw new IllegalArgumentException("Multiplier must be >= 0");
            }
            this.c = Math.round(this.b * f);
            a();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void trimToSize(long j) {
        while (this.d > j) {
            Iterator<Map.Entry<T, Entry<Y>>> it = this.a.entrySet().iterator();
            Map.Entry<T, Entry<Y>> next = it.next();
            Entry<Y> value = next.getValue();
            this.d -= (long) value.b;
            T key = next.getKey();
            it.remove();
            onItemEvicted(key, value.a);
        }
    }

    public void onItemEvicted(@NonNull T t2, @Nullable Y y2) {
    }
}
