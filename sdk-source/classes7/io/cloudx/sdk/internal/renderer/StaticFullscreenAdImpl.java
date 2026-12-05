package io.cloudx.sdk.internal.renderer;

import android.content.Context;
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
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StaticFullscreenAd.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lio/cloudx/sdk/internal/renderer/StaticFullscreenAdImpl;", "Lio/cloudx/sdk/internal/renderer/FullscreenAd;", "Lio/cloudx/sdk/internal/renderer/FullscreenAd$Listener;", "Landroid/content/Context;", "context", "", "adm", "listener", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lio/cloudx/sdk/internal/renderer/FullscreenAd$Listener;)V", "", "load", "()V", "show", "destroy", "h", "a", "Landroid/content/Context;", "b", "Ljava/lang/String;", "c", "Lio/cloudx/sdk/internal/renderer/FullscreenAd$Listener;", "getListener", "()Lio/cloudx/sdk/internal/renderer/FullscreenAd$Listener;", "setListener", "(Lio/cloudx/sdk/internal/renderer/FullscreenAd$Listener;)V", "Lkotlinx/coroutines/CoroutineScope;", "d", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lio/cloudx/sdk/internal/renderer/StaticWebView;", "e", "Lkotlin/Lazy;", "g", "()Lio/cloudx/sdk/internal/renderer/StaticWebView;", "staticWebView", "", "f", "Z", "showCalled", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class StaticFullscreenAdImpl implements FullscreenAd<FullscreenAd.Listener> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String adm;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public FullscreenAd.Listener listener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy staticWebView;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean showCalled;

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.renderer.StaticFullscreenAdImpl$load$1, reason: invalid class name */
    /* JADX INFO: compiled from: StaticFullscreenAd.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.renderer.StaticFullscreenAdImpl$load$1", f = "StaticFullscreenAd.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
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
            return StaticFullscreenAdImpl.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            FullscreenAd.Listener listener = StaticFullscreenAdImpl.this.getListener();
            if (listener != null) {
                listener.onClick();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.renderer.StaticFullscreenAdImpl$load$2, reason: invalid class name */
    /* JADX INFO: compiled from: StaticFullscreenAd.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.renderer.StaticFullscreenAdImpl$load$2", f = "StaticFullscreenAd.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: io.cloudx.sdk.internal.renderer.StaticFullscreenAdImpl$load$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: StaticFullscreenAd.kt */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "io.cloudx.sdk.internal.renderer.StaticFullscreenAdImpl$load$2$1", f = "StaticFullscreenAd.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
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
            return StaticFullscreenAdImpl.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Boolean> hasUnrecoverableError = StaticFullscreenAdImpl.this.g().getHasUnrecoverableError();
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
            StaticFullscreenAdImpl.this.h();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.renderer.StaticFullscreenAdImpl$load$3, reason: invalid class name */
    /* JADX INFO: compiled from: StaticFullscreenAd.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.renderer.StaticFullscreenAdImpl$load$3", f = "StaticFullscreenAd.kt", i = {}, l = {45}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StaticFullscreenAdImpl.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StaticWebView staticWebViewG = StaticFullscreenAdImpl.this.g();
                String str = StaticFullscreenAdImpl.this.adm;
                this.label = 1;
                obj = staticWebViewG.loadHtml(str, this);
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
                FullscreenAd.Listener listener = StaticFullscreenAdImpl.this.getListener();
                if (listener != null) {
                    listener.onLoad();
                }
            } else {
                FullscreenAd.Listener listener2 = StaticFullscreenAdImpl.this.getListener();
                if (listener2 != null) {
                    listener2.onLoadError();
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.renderer.StaticFullscreenAdImpl$show$1, reason: invalid class name */
    /* JADX INFO: compiled from: StaticFullscreenAd.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.renderer.StaticFullscreenAdImpl$show$1", f = "StaticFullscreenAd.kt", i = {}, l = {59}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StaticFullscreenAdImpl.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StaticFullscreenAdImpl.this.showCalled = true;
                    FullscreenAd.Listener listener = StaticFullscreenAdImpl.this.getListener();
                    if (listener != null) {
                        listener.onShow();
                        listener.onImpression();
                    }
                    StaticAdActivity.Companion companion = StaticAdActivity.INSTANCE;
                    Context context = StaticFullscreenAdImpl.this.context;
                    StaticWebView staticWebViewG = StaticFullscreenAdImpl.this.g();
                    this.label = 1;
                    if (companion.show(context, staticWebViewG, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                FullscreenAd.Listener listener2 = StaticFullscreenAdImpl.this.getListener();
                if (listener2 != null) {
                    listener2.onComplete();
                }
                FullscreenAd.Listener listener3 = StaticFullscreenAdImpl.this.getListener();
                if (listener3 != null) {
                    listener3.onHide();
                }
                return Unit.INSTANCE;
            } catch (Throwable th) {
                FullscreenAd.Listener listener4 = StaticFullscreenAdImpl.this.getListener();
                if (listener4 != null) {
                    listener4.onComplete();
                }
                FullscreenAd.Listener listener5 = StaticFullscreenAdImpl.this.getListener();
                if (listener5 != null) {
                    listener5.onHide();
                }
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public StaticFullscreenAdImpl(@NotNull Context context, @NotNull String adm, @Nullable FullscreenAd.Listener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adm, "adm");
        this.context = context;
        this.adm = adm;
        this.listener = listener;
        this.scope = ThreadUtils.INSTANCE.createMainScope("StaticFullscreenAd");
        this.staticWebView = LazyKt.lazy(new Function0() { // from class: io.cloudx.sdk.internal.renderer.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StaticFullscreenAdImpl.i(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final StaticWebView g() {
        return (StaticWebView) this.staticWebView.getValue();
    }

    public static final StaticWebView i(StaticFullscreenAdImpl staticFullscreenAdImpl) {
        Context context = staticFullscreenAdImpl.context;
        return new StaticWebView(context, new ExternalLinkHandlerImpl(context));
    }

    @Override // io.cloudx.sdk.CloudXDestroyable
    public void destroy() {
        CoroutineScopeKt.cancel$default(this.scope, (CancellationException) null, 1, (Object) null);
        g().destroy();
    }

    @Override // io.cloudx.sdk.internal.renderer.FullscreenAd
    @Nullable
    public FullscreenAd.Listener getListener() {
        return this.listener;
    }

    public final void h() {
        if (this.showCalled) {
            FullscreenAd.Listener listener = getListener();
            if (listener != null) {
                listener.onShowError();
                return;
            }
            return;
        }
        FullscreenAd.Listener listener2 = getListener();
        if (listener2 != null) {
            listener2.onLoadError();
        }
    }

    @Override // io.cloudx.sdk.internal.renderer.FullscreenAd
    public void load() {
        FlowKt.launchIn(FlowKt.onEach(g().getClickthroughEvent(), new AnonymousClass1(null)), this.scope);
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(null), 3, (Object) null);
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(null), 3, (Object) null);
    }

    @Override // io.cloudx.sdk.internal.renderer.FullscreenAd
    public void setListener(@Nullable FullscreenAd.Listener listener) {
        this.listener = listener;
    }

    @Override // io.cloudx.sdk.internal.renderer.FullscreenAd
    public void show() {
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }
}
