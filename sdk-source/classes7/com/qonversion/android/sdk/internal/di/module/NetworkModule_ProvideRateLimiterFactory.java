package com.qonversion.android.sdk.internal.di.module;

import com.qonversion.android.sdk.internal.api.RateLimiter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class NetworkModule_ProvideRateLimiterFactory implements Factory<RateLimiter> {
    private final NetworkModule module;

    public NetworkModule_ProvideRateLimiterFactory(NetworkModule networkModule) {
        this.module = networkModule;
    }

    public static NetworkModule_ProvideRateLimiterFactory create(NetworkModule networkModule) {
        return new NetworkModule_ProvideRateLimiterFactory(networkModule);
    }

    public static RateLimiter provideRateLimiter(NetworkModule networkModule) {
        return (RateLimiter) Preconditions.checkNotNull(networkModule.provideRateLimiter(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public RateLimiter get() {
        return provideRateLimiter(this.module);
    }
}
