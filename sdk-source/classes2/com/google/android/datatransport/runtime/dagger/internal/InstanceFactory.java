package com.google.android.datatransport.runtime.dagger.internal;

import com.google.android.datatransport.runtime.dagger.Lazy;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class InstanceFactory<T> implements Factory<T>, Lazy<T> {
    public static final InstanceFactory<Object> b = new InstanceFactory<>(null);
    public final T a;

    public InstanceFactory(T t) {
        this.a = t;
    }

    public static <T> InstanceFactory<T> a() {
        return (InstanceFactory<T>) b;
    }

    public static <T> Factory<T> create(T t) {
        return new InstanceFactory(Preconditions.checkNotNull(t, "instance cannot be null"));
    }

    public static <T> Factory<T> createNullable(T t) {
        return t == null ? a() : new InstanceFactory(t);
    }

    @Override // com.google.android.datatransport.runtime.dagger.Lazy
    public T get() {
        return this.a;
    }
}
