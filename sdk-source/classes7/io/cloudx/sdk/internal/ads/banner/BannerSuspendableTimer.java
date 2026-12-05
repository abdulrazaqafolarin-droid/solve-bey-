package io.cloudx.sdk.internal.ads.banner;

import com.tiktok.appevents.contents.TTContentsEventConstants;
import io.cloudx.sdk.CloudXDestroyable;
import io.cloudx.sdk.internal.common.SuspendableTimer;
import io.cloudx.sdk.internal.util.ThreadUtils;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BannerSuspendableTimer.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0018\b\u0000\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0011J\u001b\u0010\u0015\u001a\u00020\r*\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR$\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00038\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001fR*\u0010$\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00038\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u001f\"\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lio/cloudx/sdk/internal/ads/banner/BannerSuspendableTimer;", "Lio/cloudx/sdk/CloudXDestroyable;", "Lkotlinx/coroutines/flow/StateFlow;", "", "bannerContainerVisibility", "Lio/cloudx/sdk/internal/common/SuspendableTimer;", "suspendableTimer", "Lkotlinx/coroutines/CoroutineScope;", "scope", "<init>", "(Lkotlinx/coroutines/flow/StateFlow;Lio/cloudx/sdk/internal/common/SuspendableTimer;Lkotlinx/coroutines/CoroutineScope;)V", "", "millis", "", "awaitTimeout", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pause", "()V", "resume", "destroy", "b", "a", "(Lio/cloudx/sdk/internal/common/SuspendableTimer;Z)V", "Lio/cloudx/sdk/internal/common/SuspendableTimer;", "Lkotlinx/coroutines/CoroutineScope;", "c", "Z", "isVisible", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "d", "isAutoRefreshEnabled", "()Z", "e", "getBypassVisibilityCheck", "setBypassVisibilityCheck", "(Z)V", "bypassVisibilityCheck", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BannerSuspendableTimer implements CloudXDestroyable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SuspendableTimer suspendableTimer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean isVisible;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean isAutoRefreshEnabled;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean bypassVisibilityCheck;

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.banner.BannerSuspendableTimer$1, reason: invalid class name */
    /* JADX INFO: compiled from: BannerSuspendableTimer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.ads.banner.BannerSuspendableTimer$1", f = "BannerSuspendableTimer.kt", i = {}, l = {32}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ StateFlow<Boolean> $bannerContainerVisibility;
        int label;
        final /* synthetic */ BannerSuspendableTimer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(StateFlow<Boolean> stateFlow, BannerSuspendableTimer bannerSuspendableTimer, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$bannerContainerVisibility = stateFlow;
            this.this$0 = bannerSuspendableTimer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$bannerContainerVisibility, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Boolean> stateFlow = this.$bannerContainerVisibility;
                final BannerSuspendableTimer bannerSuspendableTimer = this.this$0;
                FlowCollector flowCollector = new FlowCollector() { // from class: io.cloudx.sdk.internal.ads.banner.BannerSuspendableTimer.1.1
                    public final Object a(boolean z, Continuation<? super Unit> continuation) {
                        bannerSuspendableTimer.isVisible = z;
                        bannerSuspendableTimer.b();
                        return Unit.INSTANCE;
                    }

                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return a(((Boolean) obj2).booleanValue(), continuation);
                    }
                };
                this.label = 1;
                if (stateFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public BannerSuspendableTimer(@NotNull StateFlow<Boolean> bannerContainerVisibility, @NotNull SuspendableTimer suspendableTimer, @NotNull CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(bannerContainerVisibility, "bannerContainerVisibility");
        Intrinsics.checkNotNullParameter(suspendableTimer, "suspendableTimer");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.suspendableTimer = suspendableTimer;
        this.scope = scope;
        this.isAutoRefreshEnabled = true;
        BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(bannerContainerVisibility, this, null), 3, (Object) null);
    }

    public final void a(SuspendableTimer suspendableTimer, boolean z) {
        if (z) {
            suspendableTimer.resume();
        } else {
            suspendableTimer.pause();
        }
    }

    @Nullable
    public final Object awaitTimeout(long j, @NotNull Continuation<? super Unit> continuation) {
        SuspendableTimer suspendableTimer = this.suspendableTimer;
        suspendableTimer.reset(j, false);
        b();
        Object objAwaitTimeout = suspendableTimer.awaitTimeout(continuation);
        return objAwaitTimeout == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitTimeout : Unit.INSTANCE;
    }

    public final void b() {
        a(this.suspendableTimer, (this.isVisible || this.bypassVisibilityCheck) && this.isAutoRefreshEnabled);
    }

    @Override // io.cloudx.sdk.CloudXDestroyable
    public void destroy() {
        CoroutineScopeKt.cancel$default(this.scope, (CancellationException) null, 1, (Object) null);
        this.suspendableTimer.destroy();
    }

    public final boolean getBypassVisibilityCheck() {
        return this.bypassVisibilityCheck;
    }

    /* JADX INFO: renamed from: isAutoRefreshEnabled, reason: from getter */
    public final boolean getIsAutoRefreshEnabled() {
        return this.isAutoRefreshEnabled;
    }

    public final void pause() {
        this.isAutoRefreshEnabled = false;
        b();
    }

    public final void resume() {
        this.isAutoRefreshEnabled = true;
        b();
    }

    public final void setBypassVisibilityCheck(boolean z) {
        this.bypassVisibilityCheck = z;
        b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ BannerSuspendableTimer(StateFlow stateFlow, SuspendableTimer suspendableTimer, CoroutineScope coroutineScope, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            suspendableTimer = new SuspendableTimer(null, 1, 0 == true ? 1 : 0);
        }
        this(stateFlow, suspendableTimer, (i & 4) != 0 ? ThreadUtils.INSTANCE.createMainScope("BannerSuspendableTimer") : coroutineScope);
    }
}
