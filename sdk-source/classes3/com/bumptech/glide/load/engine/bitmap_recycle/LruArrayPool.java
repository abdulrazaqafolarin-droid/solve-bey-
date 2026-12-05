package com.bumptech.glide.load.engine.bitmap_recycle;

import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.Preconditions;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class LruArrayPool implements ArrayPool {
    public final GroupedLinkedMap<Key, Object> a;
    public final KeyPool b;
    public final Map<Class<?>, NavigableMap<Integer, Integer>> c;
    public final Map<Class<?>, ArrayAdapterInterface<?>> d;
    public final int e;
    public int f;

    public static final class Key implements Poolable {
        public final KeyPool a;
        public int b;
        public Class<?> c;

        public Key(KeyPool keyPool) {
            this.a = keyPool;
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.Poolable
        public void a() {
            this.a.c(this);
        }

        public void b(int i, Class<?> cls) {
            this.b = i;
            this.c = cls;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof Key)) {
                return false;
            }
            Key key = (Key) obj;
            return this.b == key.b && this.c == key.c;
        }

        public int hashCode() {
            int i = this.b * 31;
            Class<?> cls = this.c;
            return i + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.b + "array=" + this.c + '}';
        }
    }

    public static final class KeyPool extends BaseKeyPool<Key> {
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.BaseKeyPool
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Key a() {
            return new Key(this);
        }

        public Key e(int i, Class<?> cls) {
            Key keyB = b();
            keyB.b(i, cls);
            return keyB;
        }
    }

    @VisibleForTesting
    public LruArrayPool() {
        this.a = new GroupedLinkedMap<>();
        this.b = new KeyPool();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = 4194304;
    }

    public final void a(int i, Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMapH = h(cls);
        Integer num = navigableMapH.get(Integer.valueOf(i));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapH.remove(Integer.valueOf(i));
                return;
            } else {
                navigableMapH.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
    }

    public final void b() {
        c(this.e);
    }

    public final void c(int i) {
        while (this.f > i) {
            Object objF = this.a.f();
            Preconditions.checkNotNull(objF);
            ArrayAdapterInterface arrayAdapterInterfaceD = d(objF);
            this.f -= arrayAdapterInterfaceD.getArrayLength(objF) * arrayAdapterInterfaceD.getElementSizeInBytes();
            a(arrayAdapterInterfaceD.getArrayLength(objF), objF.getClass());
            if (Log.isLoggable(arrayAdapterInterfaceD.getTag(), 2)) {
                Log.v(arrayAdapterInterfaceD.getTag(), "evicted: " + arrayAdapterInterfaceD.getArrayLength(objF));
            }
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool
    public synchronized void clearMemory() {
        c(0);
    }

    public final <T> ArrayAdapterInterface<T> d(T t2) {
        return e(t2.getClass());
    }

    public final <T> ArrayAdapterInterface<T> e(Class<T> cls) {
        ArrayAdapterInterface<T> byteArrayAdapter = (ArrayAdapterInterface) this.d.get(cls);
        if (byteArrayAdapter == null) {
            if (cls.equals(int[].class)) {
                byteArrayAdapter = new IntegerArrayAdapter();
            } else {
                if (!cls.equals(byte[].class)) {
                    throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
                }
                byteArrayAdapter = new ByteArrayAdapter();
            }
            this.d.put(cls, byteArrayAdapter);
        }
        return byteArrayAdapter;
    }

    @Nullable
    public final <T> T f(Key key) {
        return (T) this.a.a(key);
    }

    public final <T> T g(Key key, Class<T> cls) {
        ArrayAdapterInterface<T> arrayAdapterInterfaceE = e(cls);
        T t2 = (T) f(key);
        if (t2 != null) {
            this.f -= arrayAdapterInterfaceE.getArrayLength(t2) * arrayAdapterInterfaceE.getElementSizeInBytes();
            a(arrayAdapterInterfaceE.getArrayLength(t2), cls);
        }
        if (t2 != null) {
            return t2;
        }
        if (Log.isLoggable(arrayAdapterInterfaceE.getTag(), 2)) {
            Log.v(arrayAdapterInterfaceE.getTag(), "Allocated " + key.b + " bytes");
        }
        return arrayAdapterInterfaceE.newArray(key.b);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool
    public synchronized <T> T get(int i, Class<T> cls) {
        Integer numCeilingKey;
        try {
            numCeilingKey = h(cls).ceilingKey(Integer.valueOf(i));
        } catch (Throwable th) {
            throw th;
        }
        return (T) g(k(i, numCeilingKey) ? this.b.e(numCeilingKey.intValue(), cls) : this.b.e(i, cls), cls);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool
    public synchronized <T> T getExact(int i, Class<T> cls) {
        return (T) g(this.b.e(i, cls), cls);
    }

    public final NavigableMap<Integer, Integer> h(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.c.put(cls, treeMap);
        return treeMap;
    }

    public final boolean i() {
        int i = this.f;
        return i == 0 || this.e / i >= 2;
    }

    public final boolean j(int i) {
        return i <= this.e / 2;
    }

    public final boolean k(int i, Integer num) {
        return num != null && (i() || num.intValue() <= i * 8);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool
    @Deprecated
    public <T> void put(T t2, Class<T> cls) {
        put(t2);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool
    public synchronized void trimMemory(int i) {
        try {
            if (i >= 40) {
                clearMemory();
            } else if (i >= 20 || i == 15) {
                c(this.e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool
    public synchronized <T> void put(T t2) {
        Class<?> cls = t2.getClass();
        ArrayAdapterInterface<T> arrayAdapterInterfaceE = e(cls);
        int arrayLength = arrayAdapterInterfaceE.getArrayLength(t2);
        int elementSizeInBytes = arrayAdapterInterfaceE.getElementSizeInBytes() * arrayLength;
        if (j(elementSizeInBytes)) {
            Key keyE = this.b.e(arrayLength, cls);
            this.a.d(keyE, t2);
            NavigableMap<Integer, Integer> navigableMapH = h(cls);
            Integer num = navigableMapH.get(Integer.valueOf(keyE.b));
            Integer numValueOf = Integer.valueOf(keyE.b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapH.put(numValueOf, Integer.valueOf(iIntValue));
            this.f += elementSizeInBytes;
            b();
        }
    }

    public LruArrayPool(int i) {
        this.a = new GroupedLinkedMap<>();
        this.b = new KeyPool();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = i;
    }
}
