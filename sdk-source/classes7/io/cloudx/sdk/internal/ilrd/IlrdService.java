package io.cloudx.sdk.internal.ilrd;

import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.ilrd.model.IlrdProviderEvent;
import io.cloudx.sdk.internal.ilrd.provider.IlrdProvider;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.CXResultKt;
import io.cloudx.sdk.internal.util.ThreadUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IlrdService.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 #2\u00020\u0001:\u0001#B%\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00190\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006$"}, d2 = {"Lio/cloudx/sdk/internal/ilrd/IlrdService;", "", "", "Lio/cloudx/sdk/internal/ilrd/provider/IlrdProvider$Platform;", "Lio/cloudx/sdk/internal/ilrd/provider/IlrdProvider;", "providers", "Lkotlinx/coroutines/CoroutineScope;", "scope", "<init>", "(Ljava/util/Map;Lkotlinx/coroutines/CoroutineScope;)V", "Lio/cloudx/sdk/internal/util/CXResult;", "", "subscribe", "()Lio/cloudx/sdk/internal/util/CXResult;", "unsubscribe", "()V", "a", "Ljava/util/Map;", "b", "Lkotlinx/coroutines/CoroutineScope;", "Lio/cloudx/sdk/CloudXLogger;", "c", "Lio/cloudx/sdk/CloudXLogger;", "logger", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lio/cloudx/sdk/internal/ilrd/model/IlrdProviderEvent;", "d", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "_events", "Lkotlinx/coroutines/flow/SharedFlow;", "e", "Lkotlinx/coroutines/flow/SharedFlow;", "getEvents", "()Lkotlinx/coroutines/flow/SharedFlow;", "events", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIlrdService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IlrdService.kt\nio/cloudx/sdk/internal/ilrd/IlrdService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 CXResult.kt\nio/cloudx/sdk/internal/util/CXResult\n*L\n1#1,82:1\n1869#2:83\n1870#2:89\n1869#2:90\n1870#2:95\n24#3,5:84\n46#3,4:91\n*S KotlinDebug\n*F\n+ 1 IlrdService.kt\nio/cloudx/sdk/internal/ilrd/IlrdService\n*L\n49#1:83\n49#1:89\n72#1:90\n72#1:95\n50#1:84,5\n73#1:91,4\n*E\n"})
public final class IlrdService {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<IlrdProvider.Platform, IlrdProvider> providers;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final MutableSharedFlow<IlrdProviderEvent> _events;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final SharedFlow<IlrdProviderEvent> events;

    /* JADX WARN: Multi-variable type inference failed */
    public IlrdService(@NotNull Map<IlrdProvider.Platform, ? extends IlrdProvider> providers, @NotNull CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(providers, "providers");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.providers = providers;
        this.scope = scope;
        this.logger = CXLogger.INSTANCE.forComponent("IlrdService");
        MutableSharedFlow<IlrdProviderEvent> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, (BufferOverflow) null, 7, (Object) null);
        this._events = mutableSharedFlowMutableSharedFlow$default;
        this.events = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
    }

    @NotNull
    public final SharedFlow<IlrdProviderEvent> getEvents() {
        return this.events;
    }

    @NotNull
    public final CXResult<Unit> subscribe() {
        boolean z = false;
        for (IlrdProvider ilrdProvider : this.providers.values()) {
            CXResult<Unit> cXResultSubscribe = ilrdProvider.subscribe();
            if (cXResultSubscribe instanceof CXResult.Success) {
                FlowKt.launchIn(FlowKt.onEach(ilrdProvider.getEvents(), new IlrdService$subscribe$1$1$1(this, null)), this.scope);
                z = true;
            } else {
                if (!(cXResultSubscribe instanceof CXResult.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                CloudXError error = ((CXResult.Failure) cXResultSubscribe).getError();
                CloudXLogger.DefaultImpls.w$default(this.logger, "ILRD provider " + ilrdProvider.getPlatform() + " failed to subscribe: " + error.getFormattedMessage(), null, 2, null);
            }
        }
        return z ? CXResultKt.toSuccess(Unit.INSTANCE) : CXResultKt.toFailure$default(CloudXErrorCode.INSTANCE.getINTERNAL_ERROR(), "All ILRD providers failed to subscribe", null, 2, null);
    }

    public final void unsubscribe() {
        for (IlrdProvider ilrdProvider : this.providers.values()) {
            CXResult<Unit> cXResultUnsubscribe = ilrdProvider.unsubscribe();
            if (cXResultUnsubscribe instanceof CXResult.Failure) {
                CloudXError error = ((CXResult.Failure) cXResultUnsubscribe).getError();
                CloudXLogger.DefaultImpls.w$default(this.logger, "ILRD provider " + ilrdProvider.getPlatform() + " failed to unsubscribe: " + error.getFormattedMessage(), null, 2, null);
            }
        }
    }

    public /* synthetic */ IlrdService(Map map, CoroutineScope coroutineScope, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, (i & 2) != 0 ? ThreadUtils.INSTANCE.createIOScope("IlrdService") : coroutineScope);
    }
}
