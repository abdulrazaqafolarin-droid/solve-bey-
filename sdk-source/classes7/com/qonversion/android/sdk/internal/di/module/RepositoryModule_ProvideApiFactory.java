package com.qonversion.android.sdk.internal.di.module;

import com.qonversion.android.sdk.internal.api.Api;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class RepositoryModule_ProvideApiFactory implements Factory<Api> {
    private final RepositoryModule module;
    private final Provider<Retrofit> retrofitProvider;

    public RepositoryModule_ProvideApiFactory(RepositoryModule repositoryModule, Provider<Retrofit> provider) {
        this.module = repositoryModule;
        this.retrofitProvider = provider;
    }

    public static RepositoryModule_ProvideApiFactory create(RepositoryModule repositoryModule, Provider<Retrofit> provider) {
        return new RepositoryModule_ProvideApiFactory(repositoryModule, provider);
    }

    public static Api provideApi(RepositoryModule repositoryModule, Retrofit retrofit) {
        return (Api) Preconditions.checkNotNull(repositoryModule.provideApi(retrofit), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public Api get() {
        return provideApi(this.module, this.retrofitProvider.get());
    }
}
