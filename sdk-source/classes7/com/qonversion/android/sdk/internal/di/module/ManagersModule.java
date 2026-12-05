package com.qonversion.android.sdk.internal.di.module;

import android.app.Application;
import com.qonversion.android.sdk.internal.IncrementalDelayCalculator;
import com.qonversion.android.sdk.internal.QIdentityManager;
import com.qonversion.android.sdk.internal.QUserPropertiesManager;
import com.qonversion.android.sdk.internal.di.scope.ApplicationScope;
import com.qonversion.android.sdk.internal.logger.Logger;
import com.qonversion.android.sdk.internal.provider.AppStateProvider;
import com.qonversion.android.sdk.internal.repository.QRepository;
import com.qonversion.android.sdk.internal.services.QUserInfoService;
import com.qonversion.android.sdk.internal.storage.UserPropertiesStorage;
import dagger.Module;
import dagger.Provides;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ManagersModule.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\b\u0010\t\u001a\u00020\nH\u0007J8\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0007¨\u0006\u0016"}, d2 = {"Lcom/qonversion/android/sdk/internal/di/module/ManagersModule;", "", "()V", "provideIdentityManager", "Lcom/qonversion/android/sdk/internal/QIdentityManager;", "repository", "Lcom/qonversion/android/sdk/internal/repository/QRepository;", "userInfoService", "Lcom/qonversion/android/sdk/internal/services/QUserInfoService;", "provideIncrementalDelayCalculator", "Lcom/qonversion/android/sdk/internal/IncrementalDelayCalculator;", "provideUserPropertiesManager", "Lcom/qonversion/android/sdk/internal/QUserPropertiesManager;", "appContext", "Landroid/app/Application;", "propertiesStorage", "Lcom/qonversion/android/sdk/internal/storage/UserPropertiesStorage;", "incrementalDelayCalculator", "appStateProvider", "Lcom/qonversion/android/sdk/internal/provider/AppStateProvider;", "logger", "Lcom/qonversion/android/sdk/internal/logger/Logger;", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@Module
public final class ManagersModule {
    @Provides
    @ApplicationScope
    @NotNull
    public final QIdentityManager provideIdentityManager(@NotNull QRepository repository, @NotNull QUserInfoService userInfoService) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(userInfoService, "userInfoService");
        return new QIdentityManager(repository, userInfoService);
    }

    @Provides
    @ApplicationScope
    @NotNull
    public final IncrementalDelayCalculator provideIncrementalDelayCalculator() {
        return new IncrementalDelayCalculator(new Random());
    }

    @Provides
    @ApplicationScope
    @NotNull
    public final QUserPropertiesManager provideUserPropertiesManager(@NotNull Application appContext, @NotNull QRepository repository, @NotNull UserPropertiesStorage propertiesStorage, @NotNull IncrementalDelayCalculator incrementalDelayCalculator, @NotNull AppStateProvider appStateProvider, @NotNull Logger logger) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(propertiesStorage, "propertiesStorage");
        Intrinsics.checkNotNullParameter(incrementalDelayCalculator, "incrementalDelayCalculator");
        Intrinsics.checkNotNullParameter(appStateProvider, "appStateProvider");
        Intrinsics.checkNotNullParameter(logger, "logger");
        return new QUserPropertiesManager(appContext, repository, propertiesStorage, incrementalDelayCalculator, appStateProvider, logger);
    }
}
