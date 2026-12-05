package com.qonversion.android.sdk.internal;

import android.os.Handler;
import android.os.Looper;
import com.qonversion.android.sdk.dto.QFallbackObject;
import com.qonversion.android.sdk.dto.QRemoteConfig;
import com.qonversion.android.sdk.dto.QRemoteConfigList;
import com.qonversion.android.sdk.dto.QonversionError;
import com.qonversion.android.sdk.internal.provider.UserStateProvider;
import com.qonversion.android.sdk.internal.services.QFallbacksService;
import com.qonversion.android.sdk.internal.services.QRemoteConfigService;
import com.qonversion.android.sdk.listeners.QonversionEmptyCallback;
import com.qonversion.android.sdk.listeners.QonversionExperimentAttachCallback;
import com.qonversion.android.sdk.listeners.QonversionRemoteConfigCallback;
import com.qonversion.android.sdk.listeners.QonversionRemoteConfigListCallback;
import com.qonversion.android.sdk.listeners.QonversionRemoteConfigurationAttachCallback;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QRemoteConfigManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0002FGB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u00142\u0006\u0010(\u001a\u00020)J\u0016\u0010*\u001a\u00020%2\u0006\u0010+\u001a\u00020\u00142\u0006\u0010(\u001a\u00020,J\u0016\u0010-\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00142\u0006\u0010(\u001a\u00020)J\u0016\u0010.\u001a\u00020%2\u0006\u0010+\u001a\u00020\u00142\u0006\u0010(\u001a\u00020,J+\u0010/\u001a\u00020%2\b\u00100\u001a\u0004\u0018\u00010\u00142\u0017\u00101\u001a\u0013\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020%02¢\u0006\u0002\b4H\u0002J(\u00105\u001a\u0002062\u000e\u00107\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u0001082\u0006\u00109\u001a\u00020:2\u0006\u0010(\u001a\u000206H\u0002J\u0006\u0010;\u001a\u00020%J\u0016\u0010<\u001a\u00020%2\f\u00101\u001a\b\u0012\u0004\u0012\u00020%0=H\u0002J\u0006\u0010>\u001a\u00020%J\u001a\u0010?\u001a\u00020%2\b\u00100\u001a\u0004\u0018\u00010\u00142\b\u0010(\u001a\u0004\u0018\u000103J\u000e\u0010@\u001a\u00020%2\u0006\u0010(\u001a\u000206J$\u0010@\u001a\u00020%2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u0014082\u0006\u00109\u001a\u00020:2\u0006\u0010(\u001a\u000206J\u0006\u0010A\u001a\u00020%J\u0016\u0010B\u001a\u00020%2\f\u00101\u001a\b\u0012\u0004\u0012\u00020%0=H\u0002J\u000e\u0010C\u001a\u00020%2\u0006\u0010D\u001a\u00020ER\u001d\u0010\u0007\u001a\u0004\u0018\u00010\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\u00150\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006H"}, d2 = {"Lcom/qonversion/android/sdk/internal/QRemoteConfigManager;", "", "remoteConfigService", "Lcom/qonversion/android/sdk/internal/services/QRemoteConfigService;", "fallbacksService", "Lcom/qonversion/android/sdk/internal/services/QFallbacksService;", "(Lcom/qonversion/android/sdk/internal/services/QRemoteConfigService;Lcom/qonversion/android/sdk/internal/services/QFallbacksService;)V", "fallbackData", "Lcom/qonversion/android/sdk/dto/QFallbackObject;", "getFallbackData", "()Lcom/qonversion/android/sdk/dto/QFallbackObject;", "fallbackData$delegate", "Lkotlin/Lazy;", "invalidationGeneration", "Ljava/util/concurrent/atomic/AtomicInteger;", "listRequests", "", "Lcom/qonversion/android/sdk/internal/QRemoteConfigManager$ListRequestData;", "loadingStates", "", "", "Lcom/qonversion/android/sdk/internal/QRemoteConfigManager$LoadingState;", "mainHandler", "Landroid/os/Handler;", "userPropertiesManager", "Lcom/qonversion/android/sdk/internal/QUserPropertiesManager;", "getUserPropertiesManager", "()Lcom/qonversion/android/sdk/internal/QUserPropertiesManager;", "setUserPropertiesManager", "(Lcom/qonversion/android/sdk/internal/QUserPropertiesManager;)V", "userStateProvider", "Lcom/qonversion/android/sdk/internal/provider/UserStateProvider;", "getUserStateProvider", "()Lcom/qonversion/android/sdk/internal/provider/UserStateProvider;", "setUserStateProvider", "(Lcom/qonversion/android/sdk/internal/provider/UserStateProvider;)V", "attachUserToExperiment", "", "experimentId", "groupId", "callback", "Lcom/qonversion/android/sdk/listeners/QonversionExperimentAttachCallback;", "attachUserToRemoteConfiguration", "remoteConfigurationId", "Lcom/qonversion/android/sdk/listeners/QonversionRemoteConfigurationAttachCallback;", "detachUserFromExperiment", "detachUserFromRemoteConfiguration", "fireToCallbacks", "contextKey", HandleInvocationsFromAdViewer.KEY_ACTION, "Lkotlin/Function1;", "Lcom/qonversion/android/sdk/listeners/QonversionRemoteConfigCallback;", "Lkotlin/ExtensionFunctionType;", "getRemoteConfigListCallbackWrapper", "Lcom/qonversion/android/sdk/listeners/QonversionRemoteConfigListCallback;", "contextKeys", "", "includeEmptyContextKey", "", "handlePendingRequests", "invalidateOnAnyThread", "Lkotlin/Function0;", "invalidateRemoteConfigsCache", "loadRemoteConfig", "loadRemoteConfigList", "onUserUpdate", "postToMainThread", "userChangingRequestFailedWithError", MRAIDPresenter.ERROR, "Lcom/qonversion/android/sdk/dto/QonversionError;", "ListRequestData", "LoadingState", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQRemoteConfigManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QRemoteConfigManager.kt\ncom/qonversion/android/sdk/internal/QRemoteConfigManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,446:1\n1855#2,2:447\n*S KotlinDebug\n*F\n+ 1 QRemoteConfigManager.kt\ncom/qonversion/android/sdk/internal/QRemoteConfigManager\n*L\n430#1:447,2\n*E\n"})
public final class QRemoteConfigManager {

    /* JADX INFO: renamed from: fallbackData$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy fallbackData;

    @NotNull
    private final QFallbacksService fallbacksService;

    @NotNull
    private final AtomicInteger invalidationGeneration;

    @NotNull
    private final List<ListRequestData> listRequests;

    @NotNull
    private Map<String, LoadingState> loadingStates;

    @NotNull
    private final Handler mainHandler;

    @NotNull
    private final QRemoteConfigService remoteConfigService;
    public QUserPropertiesManager userPropertiesManager;
    public UserStateProvider userStateProvider;

    /* JADX INFO: compiled from: QRemoteConfigManager.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0018\b\u0000\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0018\"\u0004\b!\u0010\u001a¨\u0006\""}, d2 = {"Lcom/qonversion/android/sdk/internal/QRemoteConfigManager$LoadingState;", "", "loadedConfig", "Lcom/qonversion/android/sdk/dto/QRemoteConfig;", "callbacks", "", "Lcom/qonversion/android/sdk/listeners/QonversionRemoteConfigCallback;", "isInProgress", "", "generation", "", "reissuedForGeneration", "retryBaseline", "(Lcom/qonversion/android/sdk/dto/QRemoteConfig;Ljava/util/List;ZILjava/lang/Integer;Lcom/qonversion/android/sdk/dto/QRemoteConfig;)V", "getCallbacks", "()Ljava/util/List;", "getGeneration", "()I", "setGeneration", "(I)V", "()Z", "setInProgress", "(Z)V", "getLoadedConfig", "()Lcom/qonversion/android/sdk/dto/QRemoteConfig;", "setLoadedConfig", "(Lcom/qonversion/android/sdk/dto/QRemoteConfig;)V", "getReissuedForGeneration", "()Ljava/lang/Integer;", "setReissuedForGeneration", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getRetryBaseline", "setRetryBaseline", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class LoadingState {

        @NotNull
        private final List<QonversionRemoteConfigCallback> callbacks;
        private int generation;
        private boolean isInProgress;

        @Nullable
        private QRemoteConfig loadedConfig;

        @Nullable
        private Integer reissuedForGeneration;

        @Nullable
        private QRemoteConfig retryBaseline;

        public LoadingState() {
            this(null, null, false, 0, null, null, 63, null);
        }

        @NotNull
        public final List<QonversionRemoteConfigCallback> getCallbacks() {
            return this.callbacks;
        }

        public final int getGeneration() {
            return this.generation;
        }

        @Nullable
        public final QRemoteConfig getLoadedConfig() {
            return this.loadedConfig;
        }

        @Nullable
        public final Integer getReissuedForGeneration() {
            return this.reissuedForGeneration;
        }

        @Nullable
        public final QRemoteConfig getRetryBaseline() {
            return this.retryBaseline;
        }

        /* JADX INFO: renamed from: isInProgress, reason: from getter */
        public final boolean getIsInProgress() {
            return this.isInProgress;
        }

        public final void setGeneration(int i) {
            this.generation = i;
        }

        public final void setInProgress(boolean z) {
            this.isInProgress = z;
        }

        public final void setLoadedConfig(@Nullable QRemoteConfig qRemoteConfig) {
            this.loadedConfig = qRemoteConfig;
        }

        public final void setReissuedForGeneration(@Nullable Integer num) {
            this.reissuedForGeneration = num;
        }

        public final void setRetryBaseline(@Nullable QRemoteConfig qRemoteConfig) {
            this.retryBaseline = qRemoteConfig;
        }

        public LoadingState(@Nullable QRemoteConfig qRemoteConfig, @NotNull List<QonversionRemoteConfigCallback> callbacks, boolean z, int i, @Nullable Integer num, @Nullable QRemoteConfig qRemoteConfig2) {
            Intrinsics.checkNotNullParameter(callbacks, "callbacks");
            this.loadedConfig = qRemoteConfig;
            this.callbacks = callbacks;
            this.isInProgress = z;
            this.generation = i;
            this.reissuedForGeneration = num;
            this.retryBaseline = qRemoteConfig2;
        }

        public /* synthetic */ LoadingState(QRemoteConfig qRemoteConfig, List list, boolean z, int i, Integer num, QRemoteConfig qRemoteConfig2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : qRemoteConfig, (i2 & 2) != 0 ? new ArrayList() : list, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? null : num, (i2 & 32) != 0 ? null : qRemoteConfig2);
        }
    }

    @Inject
    public QRemoteConfigManager(@NotNull QRemoteConfigService remoteConfigService, @NotNull QFallbacksService fallbacksService) {
        Intrinsics.checkNotNullParameter(remoteConfigService, "remoteConfigService");
        Intrinsics.checkNotNullParameter(fallbacksService, "fallbacksService");
        this.remoteConfigService = remoteConfigService;
        this.fallbacksService = fallbacksService;
        this.fallbackData = LazyKt.lazy(new Function0<QFallbackObject>() { // from class: com.qonversion.android.sdk.internal.QRemoteConfigManager$fallbackData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final QFallbackObject invoke() {
                return this.this$0.fallbacksService.obtainFallbackData();
            }
        });
        this.loadingStates = new LinkedHashMap();
        this.listRequests = new ArrayList();
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.invalidationGeneration = new AtomicInteger(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fireToCallbacks(String contextKey, Function1<? super QonversionRemoteConfigCallback, Unit> action) {
        LoadingState loadingState = this.loadingStates.get(contextKey);
        if (loadingState != null) {
            loadingState.setInProgress(false);
            List list = CollectionsKt.toList(loadingState.getCallbacks());
            loadingState.getCallbacks().clear();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                action.invoke((QonversionRemoteConfigCallback) it.next());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QFallbackObject getFallbackData() {
        return (QFallbackObject) this.fallbackData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QonversionRemoteConfigListCallback getRemoteConfigListCallbackWrapper(final List<String> contextKeys, final boolean includeEmptyContextKey, final QonversionRemoteConfigListCallback callback) {
        final Map<String, LoadingState> map = this.loadingStates;
        final int i = this.invalidationGeneration.get();
        return new QonversionRemoteConfigListCallback() { // from class: com.qonversion.android.sdk.internal.QRemoteConfigManager.getRemoteConfigListCallbackWrapper.1
            @Override // com.qonversion.android.sdk.listeners.QonversionRemoteConfigListCallback
            public void onError(@NotNull QonversionError error) {
                QRemoteConfigList remoteConfigList;
                QRemoteConfigList qRemoteConfigList;
                Intrinsics.checkNotNullParameter(error, "error");
                if (!QRemoteConfigManagerKt.getShouldFireRemoteConfigFallback(error)) {
                    callback.onError(error);
                    return;
                }
                QFallbackObject fallbackData = QRemoteConfigManager.this.getFallbackData();
                if (fallbackData == null || (remoteConfigList = fallbackData.getRemoteConfigList()) == null) {
                    callback.onError(error);
                    return;
                }
                Object obj = null;
                if (contextKeys == null) {
                    qRemoteConfigList = QRemoteConfigList.copy$default(remoteConfigList, null, 1, null);
                } else {
                    List<QRemoteConfig> remoteConfigs = remoteConfigList.getRemoteConfigs();
                    List<String> list = contextKeys;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : remoteConfigs) {
                        if (CollectionsKt.contains(list, ((QRemoteConfig) obj2).getSource().getContextKey())) {
                            arrayList.add(obj2);
                        }
                    }
                    List mutableList = CollectionsKt.toMutableList((Collection) arrayList);
                    if (includeEmptyContextKey) {
                        for (Object obj3 : remoteConfigList.getRemoteConfigs()) {
                            String contextKey = ((QRemoteConfig) obj3).getSource().getContextKey();
                            if (contextKey != null && contextKey.length() == 0) {
                                obj = obj3;
                                break;
                            }
                        }
                        QRemoteConfig qRemoteConfig = (QRemoteConfig) obj;
                        if (qRemoteConfig != null) {
                            mutableList.add(qRemoteConfig);
                        }
                    }
                    qRemoteConfigList = new QRemoteConfigList(CollectionsKt.toList(mutableList));
                }
                callback.onSuccess(qRemoteConfigList);
            }

            @Override // com.qonversion.android.sdk.listeners.QonversionRemoteConfigListCallback
            public void onSuccess(@NotNull QRemoteConfigList remoteConfigList) {
                Intrinsics.checkNotNullParameter(remoteConfigList, "remoteConfigList");
                if (QRemoteConfigManager.this.invalidationGeneration.get() == i) {
                    List<QRemoteConfig> remoteConfigs = remoteConfigList.getRemoteConfigs();
                    Map<String, LoadingState> map2 = map;
                    int i2 = i;
                    for (QRemoteConfig qRemoteConfig : remoteConfigs) {
                        String contextKey = qRemoteConfig.getSource().getContextKey();
                        LoadingState loadingState = map2.get(contextKey);
                        if (loadingState == null) {
                            loadingState = new LoadingState(null, null, false, 0, null, null, 63, null);
                        }
                        loadingState.setLoadedConfig(qRemoteConfig);
                        loadingState.setGeneration(i2);
                        map2.put(contextKey, loadingState);
                    }
                }
                callback.onSuccess(remoteConfigList);
            }
        };
    }

    private final void invalidateOnAnyThread(final Function0<Unit> action) {
        this.invalidationGeneration.incrementAndGet();
        postToMainThread(new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.QRemoteConfigManager.invalidateOnAnyThread.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Iterator it = QRemoteConfigManager.this.loadingStates.values().iterator();
                while (it.hasNext()) {
                    ((LoadingState) it.next()).setLoadedConfig(null);
                }
                action.invoke();
            }
        });
    }

    private final void postToMainThread(final Function0<Unit> action) {
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            action.invoke();
        } else {
            this.mainHandler.post(new Runnable() { // from class: com.qonversion.android.sdk.internal.c
                @Override // java.lang.Runnable
                public final void run() {
                    QRemoteConfigManager.postToMainThread$lambda$2(action);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void postToMainThread$lambda$2(Function0 tmp0) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke();
    }

    public final void attachUserToExperiment(@NotNull final String experimentId, @NotNull final String groupId, @NotNull final QonversionExperimentAttachCallback callback) {
        Intrinsics.checkNotNullParameter(experimentId, "experimentId");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        invalidateOnAnyThread(new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.QRemoteConfigManager.attachUserToExperiment.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                QRemoteConfigManager.this.remoteConfigService.attachUserToExperiment(experimentId, groupId, callback);
            }
        });
    }

    public final void attachUserToRemoteConfiguration(@NotNull final String remoteConfigurationId, @NotNull final QonversionRemoteConfigurationAttachCallback callback) {
        Intrinsics.checkNotNullParameter(remoteConfigurationId, "remoteConfigurationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        invalidateOnAnyThread(new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.QRemoteConfigManager.attachUserToRemoteConfiguration.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                QRemoteConfigManager.this.remoteConfigService.attachUserToRemoteConfiguration(remoteConfigurationId, callback);
            }
        });
    }

    public final void detachUserFromExperiment(@NotNull final String experimentId, @NotNull final QonversionExperimentAttachCallback callback) {
        Intrinsics.checkNotNullParameter(experimentId, "experimentId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        invalidateOnAnyThread(new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.QRemoteConfigManager.detachUserFromExperiment.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                QRemoteConfigManager.this.remoteConfigService.detachUserFromExperiment(experimentId, callback);
            }
        });
    }

    public final void detachUserFromRemoteConfiguration(@NotNull final String remoteConfigurationId, @NotNull final QonversionRemoteConfigurationAttachCallback callback) {
        Intrinsics.checkNotNullParameter(remoteConfigurationId, "remoteConfigurationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        invalidateOnAnyThread(new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.QRemoteConfigManager.detachUserFromRemoteConfiguration.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                QRemoteConfigManager.this.remoteConfigService.detachUserFromRemoteConfiguration(remoteConfigurationId, callback);
            }
        });
    }

    @NotNull
    public final QUserPropertiesManager getUserPropertiesManager() {
        QUserPropertiesManager qUserPropertiesManager = this.userPropertiesManager;
        if (qUserPropertiesManager != null) {
            return qUserPropertiesManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("userPropertiesManager");
        return null;
    }

    @NotNull
    public final UserStateProvider getUserStateProvider() {
        UserStateProvider userStateProvider = this.userStateProvider;
        if (userStateProvider != null) {
            return userStateProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("userStateProvider");
        return null;
    }

    public final void handlePendingRequests() {
        postToMainThread(new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.QRemoteConfigManager.handlePendingRequests.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Unit unit;
                Map map = QRemoteConfigManager.this.loadingStates;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    if (!((LoadingState) entry.getValue()).getCallbacks().isEmpty()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Set setKeySet = linkedHashMap.keySet();
                QRemoteConfigManager qRemoteConfigManager = QRemoteConfigManager.this;
                Iterator it = setKeySet.iterator();
                while (it.hasNext()) {
                    qRemoteConfigManager.loadRemoteConfig((String) it.next(), null);
                }
                List<ListRequestData> list = CollectionsKt.toList(QRemoteConfigManager.this.listRequests);
                QRemoteConfigManager.this.listRequests.clear();
                QRemoteConfigManager qRemoteConfigManager2 = QRemoteConfigManager.this;
                for (ListRequestData listRequestData : list) {
                    List<String> contextKeys = listRequestData.getContextKeys();
                    if (contextKeys != null) {
                        qRemoteConfigManager2.loadRemoteConfigList(contextKeys, listRequestData.getIncludeEmptyContextKey(), listRequestData.getCallback());
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        qRemoteConfigManager2.loadRemoteConfigList(listRequestData.getCallback());
                    }
                }
            }
        });
    }

    public final void invalidateRemoteConfigsCache() {
        invalidateOnAnyThread(new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.QRemoteConfigManager.invalidateRemoteConfigsCache.1
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }
        });
    }

    public final void loadRemoteConfig(@Nullable final String contextKey, @Nullable final QonversionRemoteConfigCallback callback) {
        postToMainThread(new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.QRemoteConfigManager.loadRemoteConfig.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                QRemoteConfig loadedConfig;
                List<QonversionRemoteConfigCallback> callbacks;
                LoadingState loadingState = (LoadingState) QRemoteConfigManager.this.loadingStates.get(contextKey);
                List listEmptyList = null;
                if (loadingState != null) {
                    if (loadingState.getGeneration() != QRemoteConfigManager.this.invalidationGeneration.get()) {
                        loadingState = null;
                    }
                    if (loadingState != null && (loadedConfig = loadingState.getLoadedConfig()) != null) {
                        if (!QRemoteConfigManager.this.getUserStateProvider().isUserStable()) {
                            loadedConfig = null;
                        }
                        if (loadedConfig != null) {
                            QRemoteConfigManager qRemoteConfigManager = QRemoteConfigManager.this;
                            String str = contextKey;
                            QonversionRemoteConfigCallback qonversionRemoteConfigCallback = callback;
                            QUserPropertiesManager.forceSendProperties$default(qRemoteConfigManager.getUserPropertiesManager(), null, 1, null);
                            LoadingState loadingState2 = (LoadingState) qRemoteConfigManager.loadingStates.get(str);
                            if (loadingState2 != null) {
                                loadingState2.setRetryBaseline(null);
                            }
                            LoadingState loadingState3 = (LoadingState) qRemoteConfigManager.loadingStates.get(str);
                            if (loadingState3 != null && (callbacks = loadingState3.getCallbacks()) != null) {
                                listEmptyList = CollectionsKt.toList(callbacks);
                                callbacks.clear();
                            }
                            if (listEmptyList == null) {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            List list = listEmptyList;
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                ((QonversionRemoteConfigCallback) it.next()).onSuccess(loadedConfig);
                            }
                            if (qonversionRemoteConfigCallback != null) {
                                if (!(list instanceof Collection) || !list.isEmpty()) {
                                    Iterator it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        if (((QonversionRemoteConfigCallback) it2.next()) == qonversionRemoteConfigCallback) {
                                            return;
                                        }
                                    }
                                }
                                qonversionRemoteConfigCallback.onSuccess(loadedConfig);
                                return;
                            }
                            return;
                        }
                    }
                }
                final LoadingState loadingState4 = (LoadingState) QRemoteConfigManager.this.loadingStates.get(contextKey);
                if (loadingState4 == null) {
                    loadingState4 = new LoadingState(null, null, false, 0, null, null, 63, null);
                }
                QRemoteConfigManager.this.loadingStates.put(contextKey, loadingState4);
                QonversionRemoteConfigCallback qonversionRemoteConfigCallback2 = callback;
                if (qonversionRemoteConfigCallback2 != null) {
                    loadingState4.getCallbacks().add(qonversionRemoteConfigCallback2);
                }
                if (!QRemoteConfigManager.this.getUserStateProvider().isUserStable() || loadingState4.getIsInProgress()) {
                    return;
                }
                loadingState4.setInProgress(true);
                loadingState4.setLoadedConfig(null);
                final int i = QRemoteConfigManager.this.invalidationGeneration.get();
                QUserPropertiesManager userPropertiesManager = QRemoteConfigManager.this.getUserPropertiesManager();
                final QRemoteConfigManager qRemoteConfigManager2 = QRemoteConfigManager.this;
                final String str2 = contextKey;
                userPropertiesManager.forceSendProperties(new QonversionEmptyCallback() { // from class: com.qonversion.android.sdk.internal.QRemoteConfigManager.loadRemoteConfig.1.5
                    @Override // com.qonversion.android.sdk.listeners.QonversionEmptyCallback
                    public void onComplete() {
                        QRemoteConfigService qRemoteConfigService = qRemoteConfigManager2.remoteConfigService;
                        final String str3 = str2;
                        final LoadingState loadingState5 = loadingState4;
                        final QRemoteConfigManager qRemoteConfigManager3 = qRemoteConfigManager2;
                        final int i2 = i;
                        qRemoteConfigService.loadRemoteConfig(str3, new QonversionRemoteConfigCallback() { // from class: com.qonversion.android.sdk.internal.QRemoteConfigManager$loadRemoteConfig$1$5$onComplete$1
                            @Override // com.qonversion.android.sdk.listeners.QonversionRemoteConfigCallback
                            public void onError(@NotNull final QonversionError error) {
                                QRemoteConfig remoteConfigForEmptyContextKey;
                                QFallbackObject fallbackData;
                                QRemoteConfigList remoteConfigList;
                                Intrinsics.checkNotNullParameter(error, "error");
                                final QRemoteConfig retryBaseline = loadingState5.getRetryBaseline();
                                Unit unit = null;
                                loadingState5.setRetryBaseline(null);
                                if (!QRemoteConfigManagerKt.getShouldFireRemoteConfigFallback(error) || (fallbackData = qRemoteConfigManager3.getFallbackData()) == null || (remoteConfigList = fallbackData.getRemoteConfigList()) == null) {
                                    remoteConfigForEmptyContextKey = null;
                                } else {
                                    String str4 = str3;
                                    remoteConfigForEmptyContextKey = str4 == null ? remoteConfigList.getRemoteConfigForEmptyContextKey() : remoteConfigList.remoteConfigForContextKey(str4);
                                }
                                if (retryBaseline == null) {
                                    retryBaseline = remoteConfigForEmptyContextKey;
                                }
                                if (retryBaseline != null) {
                                    qRemoteConfigManager3.fireToCallbacks(str3, new Function1<QonversionRemoteConfigCallback, Unit>() { // from class: com.qonversion.android.sdk.internal.QRemoteConfigManager$loadRemoteConfig$1$5$onComplete$1$onError$1$1
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(QonversionRemoteConfigCallback qonversionRemoteConfigCallback3) {
                                            invoke2(qonversionRemoteConfigCallback3);
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(@NotNull QonversionRemoteConfigCallback fireToCallbacks) {
                                            Intrinsics.checkNotNullParameter(fireToCallbacks, "$this$fireToCallbacks");
                                            fireToCallbacks.onSuccess(retryBaseline);
                                        }
                                    });
                                    unit = Unit.INSTANCE;
                                }
                                if (unit == null) {
                                    qRemoteConfigManager3.fireToCallbacks(str3, new Function1<QonversionRemoteConfigCallback, Unit>() { // from class: com.qonversion.android.sdk.internal.QRemoteConfigManager$loadRemoteConfig$1$5$onComplete$1$onError$2
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(QonversionRemoteConfigCallback qonversionRemoteConfigCallback3) {
                                            invoke2(qonversionRemoteConfigCallback3);
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(@NotNull QonversionRemoteConfigCallback fireToCallbacks) {
                                            Intrinsics.checkNotNullParameter(fireToCallbacks, "$this$fireToCallbacks");
                                            fireToCallbacks.onError(error);
                                        }
                                    });
                                }
                            }

                            @Override // com.qonversion.android.sdk.listeners.QonversionRemoteConfigCallback
                            public void onSuccess(@NotNull final QRemoteConfig remoteConfig) {
                                Integer reissuedForGeneration;
                                Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
                                loadingState5.setRetryBaseline(null);
                                int i3 = qRemoteConfigManager3.invalidationGeneration.get();
                                if (i3 == i2) {
                                    loadingState5.setLoadedConfig(remoteConfig);
                                    loadingState5.setGeneration(i2);
                                    qRemoteConfigManager3.fireToCallbacks(str3, new Function1<QonversionRemoteConfigCallback, Unit>() { // from class: com.qonversion.android.sdk.internal.QRemoteConfigManager$loadRemoteConfig$1$5$onComplete$1$onSuccess$1
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(QonversionRemoteConfigCallback qonversionRemoteConfigCallback3) {
                                            invoke2(qonversionRemoteConfigCallback3);
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(@NotNull QonversionRemoteConfigCallback fireToCallbacks) {
                                            Intrinsics.checkNotNullParameter(fireToCallbacks, "$this$fireToCallbacks");
                                            fireToCallbacks.onSuccess(remoteConfig);
                                        }
                                    });
                                    return;
                                }
                                Object obj = qRemoteConfigManager3.loadingStates.get(str3);
                                QRemoteConfigManager.LoadingState loadingState6 = loadingState5;
                                if (obj != loadingState6 || loadingState6.getCallbacks().isEmpty() || ((reissuedForGeneration = loadingState5.getReissuedForGeneration()) != null && reissuedForGeneration.intValue() == i3)) {
                                    qRemoteConfigManager3.fireToCallbacks(str3, new Function1<QonversionRemoteConfigCallback, Unit>() { // from class: com.qonversion.android.sdk.internal.QRemoteConfigManager$loadRemoteConfig$1$5$onComplete$1$onSuccess$3
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(QonversionRemoteConfigCallback qonversionRemoteConfigCallback3) {
                                            invoke2(qonversionRemoteConfigCallback3);
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(@NotNull QonversionRemoteConfigCallback fireToCallbacks) {
                                            Intrinsics.checkNotNullParameter(fireToCallbacks, "$this$fireToCallbacks");
                                            fireToCallbacks.onSuccess(remoteConfig);
                                        }
                                    });
                                    return;
                                }
                                loadingState5.setReissuedForGeneration(Integer.valueOf(i3));
                                loadingState5.setInProgress(false);
                                loadingState5.setRetryBaseline(remoteConfig);
                                final List list2 = CollectionsKt.toList(loadingState5.getCallbacks());
                                loadingState5.getCallbacks().clear();
                                qRemoteConfigManager3.loadRemoteConfig(str3, new QonversionRemoteConfigCallback() { // from class: com.qonversion.android.sdk.internal.QRemoteConfigManager$loadRemoteConfig$1$5$onComplete$1$onSuccess$2
                                    @Override // com.qonversion.android.sdk.listeners.QonversionRemoteConfigCallback
                                    public void onError(@NotNull QonversionError error) {
                                        Intrinsics.checkNotNullParameter(error, "error");
                                        List<QonversionRemoteConfigCallback> list3 = list2;
                                        QRemoteConfig qRemoteConfig = remoteConfig;
                                        Iterator<T> it3 = list3.iterator();
                                        while (it3.hasNext()) {
                                            ((QonversionRemoteConfigCallback) it3.next()).onSuccess(qRemoteConfig);
                                        }
                                    }

                                    @Override // com.qonversion.android.sdk.listeners.QonversionRemoteConfigCallback
                                    public void onSuccess(@NotNull QRemoteConfig remoteConfig2) {
                                        Intrinsics.checkNotNullParameter(remoteConfig2, "remoteConfig");
                                        Iterator<T> it3 = list2.iterator();
                                        while (it3.hasNext()) {
                                            ((QonversionRemoteConfigCallback) it3.next()).onSuccess(remoteConfig2);
                                        }
                                    }
                                });
                            }
                        });
                    }
                });
            }
        });
    }

    public final void loadRemoteConfigList(@NotNull final List<String> contextKeys, final boolean includeEmptyContextKey, @NotNull final QonversionRemoteConfigListCallback callback) {
        Intrinsics.checkNotNullParameter(contextKeys, "contextKeys");
        Intrinsics.checkNotNullParameter(callback, "callback");
        postToMainThread(new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.QRemoteConfigManager.loadRemoteConfigList.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                List<String> listPlus = includeEmptyContextKey ? CollectionsKt.plus((Collection<? extends String>) contextKeys, QRemoteConfigManagerKt.EmptyContextKey) : contextKeys;
                int i = this.invalidationGeneration.get();
                List<String> list = listPlus;
                QRemoteConfigManager qRemoteConfigManager = this;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (true) {
                    QRemoteConfig loadedConfig = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    LoadingState loadingState = (LoadingState) qRemoteConfigManager.loadingStates.get((String) it.next());
                    if (loadingState != null) {
                        if (loadingState.getGeneration() != i) {
                            loadingState = null;
                        }
                        if (loadingState != null) {
                            loadedConfig = loadingState.getLoadedConfig();
                        }
                    }
                    arrayList.add(loadedConfig);
                }
                if (!arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        if (((QRemoteConfig) it2.next()) == null) {
                            if (!this.getUserStateProvider().isUserStable()) {
                                this.listRequests.add(new ListRequestData(callback, contextKeys, includeEmptyContextKey));
                                return;
                            }
                            QUserPropertiesManager userPropertiesManager = this.getUserPropertiesManager();
                            final QRemoteConfigManager qRemoteConfigManager2 = this;
                            final List<String> list2 = contextKeys;
                            final boolean z = includeEmptyContextKey;
                            final QonversionRemoteConfigListCallback qonversionRemoteConfigListCallback = callback;
                            userPropertiesManager.forceSendProperties(new QonversionEmptyCallback() { // from class: com.qonversion.android.sdk.internal.QRemoteConfigManager.loadRemoteConfigList.1.2
                                @Override // com.qonversion.android.sdk.listeners.QonversionEmptyCallback
                                public void onComplete() {
                                    QRemoteConfigService qRemoteConfigService = qRemoteConfigManager2.remoteConfigService;
                                    List<String> list3 = list2;
                                    boolean z2 = z;
                                    qRemoteConfigService.loadRemoteConfigs(list3, z2, qRemoteConfigManager2.getRemoteConfigListCallbackWrapper(list3, z2, qonversionRemoteConfigListCallback));
                                }
                            });
                            return;
                        }
                    }
                }
                if (this.getUserStateProvider().isUserStable()) {
                    QUserPropertiesManager.forceSendProperties$default(this.getUserPropertiesManager(), null, 1, null);
                }
                callback.onSuccess(new QRemoteConfigList(CollectionsKt.filterNotNull(arrayList)));
            }
        });
    }

    public final void onUserUpdate() {
        this.invalidationGeneration.incrementAndGet();
        postToMainThread(new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.QRemoteConfigManager.onUserUpdate.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                QRemoteConfigManager.this.loadingStates = new LinkedHashMap();
            }
        });
    }

    public final void setUserPropertiesManager(@NotNull QUserPropertiesManager qUserPropertiesManager) {
        Intrinsics.checkNotNullParameter(qUserPropertiesManager, "<set-?>");
        this.userPropertiesManager = qUserPropertiesManager;
    }

    public final void setUserStateProvider(@NotNull UserStateProvider userStateProvider) {
        Intrinsics.checkNotNullParameter(userStateProvider, "<set-?>");
        this.userStateProvider = userStateProvider;
    }

    public final void userChangingRequestFailedWithError(@NotNull final QonversionError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        postToMainThread(new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.QRemoteConfigManager.userChangingRequestFailedWithError.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                List<String> list = CollectionsKt.toList(QRemoteConfigManager.this.loadingStates.keySet());
                QRemoteConfigManager qRemoteConfigManager = QRemoteConfigManager.this;
                final QonversionError qonversionError = error;
                for (String str : list) {
                    LoadingState loadingState = (LoadingState) qRemoteConfigManager.loadingStates.get(str);
                    if (loadingState != null) {
                        loadingState.setRetryBaseline(null);
                    }
                    qRemoteConfigManager.fireToCallbacks(str, new Function1<QonversionRemoteConfigCallback, Unit>() { // from class: com.qonversion.android.sdk.internal.QRemoteConfigManager$userChangingRequestFailedWithError$1$1$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(QonversionRemoteConfigCallback qonversionRemoteConfigCallback) {
                            invoke2(qonversionRemoteConfigCallback);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull QonversionRemoteConfigCallback fireToCallbacks) {
                            Intrinsics.checkNotNullParameter(fireToCallbacks, "$this$fireToCallbacks");
                            fireToCallbacks.onError(qonversionError);
                        }
                    });
                }
            }
        });
    }

    public final void loadRemoteConfigList(@NotNull final QonversionRemoteConfigListCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        postToMainThread(new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.QRemoteConfigManager.loadRemoteConfigList.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (!QRemoteConfigManager.this.getUserStateProvider().isUserStable()) {
                    QRemoteConfigManager.this.listRequests.add(new ListRequestData(callback, null, false, 6, null));
                } else {
                    QUserPropertiesManager userPropertiesManager = QRemoteConfigManager.this.getUserPropertiesManager();
                    final QRemoteConfigManager qRemoteConfigManager = QRemoteConfigManager.this;
                    final QonversionRemoteConfigListCallback qonversionRemoteConfigListCallback = callback;
                    userPropertiesManager.forceSendProperties(new QonversionEmptyCallback() { // from class: com.qonversion.android.sdk.internal.QRemoteConfigManager.loadRemoteConfigList.2.1
                        @Override // com.qonversion.android.sdk.listeners.QonversionEmptyCallback
                        public void onComplete() {
                            qRemoteConfigManager.remoteConfigService.loadRemoteConfigs(qRemoteConfigManager.getRemoteConfigListCallbackWrapper(null, true, qonversionRemoteConfigListCallback));
                        }
                    });
                }
            }
        });
    }

    /* JADX INFO: compiled from: QRemoteConfigManager.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/qonversion/android/sdk/internal/QRemoteConfigManager$ListRequestData;", "", "callback", "Lcom/qonversion/android/sdk/listeners/QonversionRemoteConfigListCallback;", "contextKeys", "", "", "includeEmptyContextKey", "", "(Lcom/qonversion/android/sdk/listeners/QonversionRemoteConfigListCallback;Ljava/util/List;Z)V", "getCallback", "()Lcom/qonversion/android/sdk/listeners/QonversionRemoteConfigListCallback;", "getContextKeys", "()Ljava/util/List;", "getIncludeEmptyContextKey", "()Z", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ListRequestData {

        @NotNull
        private final QonversionRemoteConfigListCallback callback;

        @Nullable
        private final List<String> contextKeys;
        private final boolean includeEmptyContextKey;

        public ListRequestData(@NotNull QonversionRemoteConfigListCallback callback, @Nullable List<String> list, boolean z) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.callback = callback;
            this.contextKeys = list;
            this.includeEmptyContextKey = z;
        }

        @NotNull
        public final QonversionRemoteConfigListCallback getCallback() {
            return this.callback;
        }

        @Nullable
        public final List<String> getContextKeys() {
            return this.contextKeys;
        }

        public final boolean getIncludeEmptyContextKey() {
            return this.includeEmptyContextKey;
        }

        public /* synthetic */ ListRequestData(QonversionRemoteConfigListCallback qonversionRemoteConfigListCallback, List list, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(qonversionRemoteConfigListCallback, (i & 2) != 0 ? null : list, (i & 4) != 0 ? false : z);
        }
    }
}
