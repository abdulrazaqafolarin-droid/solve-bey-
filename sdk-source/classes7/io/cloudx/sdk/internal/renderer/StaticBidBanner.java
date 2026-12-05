package io.cloudx.sdk.internal.renderer;

import android.content.Context;
import android.view.ViewTreeObserver;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.adapter.CloudXAdViewAdapter;
import io.cloudx.sdk.adapter.CloudXAdViewAdapterListener;
import io.cloudx.sdk.adapter.CloudXAdapterErrorListener;
import io.cloudx.sdk.adapter.CloudXAdapterLoadParams;
import io.cloudx.sdk.internal.util.ThreadUtils;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: StaticBidBanner.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0015\u0010\"¨\u0006$"}, d2 = {"Lio/cloudx/sdk/internal/renderer/StaticBidBanner;", "Lio/cloudx/sdk/adapter/CloudXAdViewAdapter;", "Landroid/content/Context;", "context", "", "adm", "Lio/cloudx/sdk/adapter/CloudXAdViewAdapterListener;", "listener", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lio/cloudx/sdk/adapter/CloudXAdViewAdapterListener;)V", "Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;", "params", "", "load", "(Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;)V", "destroy", "()V", "a", "Landroid/content/Context;", "b", "Ljava/lang/String;", "c", "Lio/cloudx/sdk/adapter/CloudXAdViewAdapterListener;", "Lkotlinx/coroutines/CoroutineScope;", "d", "Lkotlinx/coroutines/CoroutineScope;", "scope", "", "e", "Z", "impressionFired", "Lio/cloudx/sdk/internal/renderer/StaticWebView;", "f", "Lkotlin/Lazy;", "()Lio/cloudx/sdk/internal/renderer/StaticWebView;", "staticWebView", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StaticBidBanner implements CloudXAdViewAdapter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String adm;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final CloudXAdViewAdapterListener listener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean impressionFired;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Lazy staticWebView;

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.renderer.StaticBidBanner$load$1, reason: invalid class name */
    /* JADX INFO: compiled from: StaticBidBanner.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.renderer.StaticBidBanner$load$1", f = "StaticBidBanner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(unit, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StaticBidBanner.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CloudXAdViewAdapterListener.DefaultImpls.onAdClicked$default(StaticBidBanner.this.listener, null, 1, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.renderer.StaticBidBanner$load$2, reason: invalid class name */
    /* JADX INFO: compiled from: StaticBidBanner.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.renderer.StaticBidBanner$load$2", f = "StaticBidBanner.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: io.cloudx.sdk.internal.renderer.StaticBidBanner$load$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: StaticBidBanner.kt */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "io.cloudx.sdk.internal.renderer.StaticBidBanner$load$2$1", f = "StaticBidBanner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
            /* synthetic */ boolean Z$0;
            int label;

            public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(this.Z$0);
            }

            public final Object invoke(boolean z, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StaticBidBanner.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Boolean> hasUnrecoverableError = StaticBidBanner.this.c().getHasUnrecoverableError();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
                this.label = 1;
                if (FlowKt.first(hasUnrecoverableError, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            CloudXAdapterErrorListener.DefaultImpls.onAdError$default(StaticBidBanner.this.listener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR(), null, null, 3, null), null, 2, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.renderer.StaticBidBanner$load$3, reason: invalid class name */
    /* JADX INFO: compiled from: StaticBidBanner.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.renderer.StaticBidBanner$load$3", f = "StaticBidBanner.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StaticBidBanner.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StaticWebView staticWebViewC = StaticBidBanner.this.c();
                String str = StaticBidBanner.this.adm;
                this.label = 1;
                obj = staticWebViewC.loadHtml(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                CloudXAdViewAdapterListener.DefaultImpls.onAdLoaded$default(StaticBidBanner.this.listener, StaticBidBanner.this.c(), null, 2, null);
                StaticBidBanner.this.c().setVisibility(0);
            } else {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(StaticBidBanner.this.listener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR(), null, null, 3, null), null, 2, null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public StaticBidBanner(@NotNull Context context, @NotNull String adm, @NotNull CloudXAdViewAdapterListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.context = context;
        this.adm = adm;
        this.listener = listener;
        this.scope = ThreadUtils.INSTANCE.createMainScope("StaticBidBanner");
        this.staticWebView = LazyKt.lazy(new Function0() { // from class: io.cloudx.sdk.internal.renderer.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StaticBidBanner.d(this.a);
            }
        });
    }

    public static final StaticWebView d(final StaticBidBanner staticBidBanner) {
        Context context = staticBidBanner.context;
        final StaticWebView staticWebView = new StaticWebView(context, new ExternalLinkHandlerImpl(context));
        staticWebView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: io.cloudx.sdk.internal.renderer.d
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                StaticBidBanner.e(this.a, staticWebView);
            }
        });
        return staticWebView;
    }

    public static final void e(StaticBidBanner staticBidBanner, StaticWebView staticWebView) {
        if (staticBidBanner.impressionFired || !staticWebView.isShown()) {
            return;
        }
        staticBidBanner.impressionFired = true;
        CloudXAdViewAdapterListener.DefaultImpls.onAdDisplayed$default(staticBidBanner.listener, null, 1, null);
        CloudXAdViewAdapterListener.DefaultImpls.onAdImpression$default(staticBidBanner.listener, null, 1, null);
    }

    public final StaticWebView c() {
        return (StaticWebView) this.staticWebView.getValue();
    }

    @Override // io.cloudx.sdk.CloudXDestroyable
    public void destroy() {
        CoroutineScopeKt.cancel$default(this.scope, (CancellationException) null, 1, (Object) null);
        c().destroy();
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdViewAdapter
    public void load(@NotNull CloudXAdapterLoadParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        FlowKt.launchIn(FlowKt.onEach(c().getClickthroughEvent(), new AnonymousClass1(null)), this.scope);
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(null), 3, (Object) null);
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(null), 3, (Object) null);
    }
}
