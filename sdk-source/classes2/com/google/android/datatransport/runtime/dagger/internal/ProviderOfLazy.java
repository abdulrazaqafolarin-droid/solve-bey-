package com.google.android.datatransport.runtime.dagger.internal;

import com.google.android.datatransport.runtime.dagger.Lazy;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ProviderOfLazy<T> implements Provider<Lazy<T>> {
    public final Provider<T> a;

    public ProviderOfLazy(Provider<T> provider) {
        this.a = provider;
    }

    public static <T> Provider<Lazy<T>> create(Provider<T> provider) {
        return new ProviderOfLazy((Provider) Preconditions.checkNotNull(provider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Lazy<T> m345get() {
        return DoubleCheck.lazy(this.a);
    }
}
