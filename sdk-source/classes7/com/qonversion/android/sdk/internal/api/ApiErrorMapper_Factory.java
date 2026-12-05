package com.qonversion.android.sdk.internal.api;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class ApiErrorMapper_Factory implements Factory<ApiErrorMapper> {
    private final Provider<ApiHelper> helperProvider;

    public ApiErrorMapper_Factory(Provider<ApiHelper> provider) {
        this.helperProvider = provider;
    }

    public static ApiErrorMapper_Factory create(Provider<ApiHelper> provider) {
        return new ApiErrorMapper_Factory(provider);
    }

    public static ApiErrorMapper newInstance(ApiHelper apiHelper) {
        return new ApiErrorMapper(apiHelper);
    }

    @Override // javax.inject.Provider
    public ApiErrorMapper get() {
        return new ApiErrorMapper(this.helperProvider.get());
    }
}
