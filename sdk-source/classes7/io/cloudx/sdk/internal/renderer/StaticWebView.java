package io.cloudx.sdk.internal.renderer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.webkit.WebSettings;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.util.ThreadUtils;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StaticWebView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\r0\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\b0\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lio/cloudx/sdk/internal/renderer/StaticWebView;", "Lio/cloudx/sdk/internal/renderer/BaseWebView;", "Landroid/content/Context;", "context", "Lio/cloudx/sdk/internal/renderer/ExternalLinkHandler;", "externalLinkHandler", "<init>", "(Landroid/content/Context;Lio/cloudx/sdk/internal/renderer/ExternalLinkHandler;)V", "", "destroy", "()V", "", "html", "", "loadHtml", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/cloudx/sdk/CloudXLogger;", "a", "Lio/cloudx/sdk/CloudXLogger;", "logger", "Lkotlinx/coroutines/CoroutineScope;", "b", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lio/cloudx/sdk/internal/renderer/WebViewClientImpl;", "c", "Lio/cloudx/sdk/internal/renderer/WebViewClientImpl;", "webViewClientImpl", "Lkotlinx/coroutines/flow/StateFlow;", "d", "Lkotlinx/coroutines/flow/StateFlow;", "getHasUnrecoverableError", "()Lkotlinx/coroutines/flow/StateFlow;", "hasUnrecoverableError", "Lkotlinx/coroutines/flow/SharedFlow;", "e", "Lkotlinx/coroutines/flow/SharedFlow;", "getClickthroughEvent", "()Lkotlinx/coroutines/flow/SharedFlow;", "clickthroughEvent", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"SetJavaScriptEnabled", "ViewConstructor"})
public final class StaticWebView extends BaseWebView {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final WebViewClientImpl webViewClientImpl;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final StateFlow<Boolean> hasUnrecoverableError;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final SharedFlow<Unit> clickthroughEvent;

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.renderer.StaticWebView$loadHtml$2, reason: invalid class name */
    /* JADX INFO: compiled from: StaticWebView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.renderer.StaticWebView$loadHtml$2", f = "StaticWebView.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $html;
        int label;

        /* JADX INFO: renamed from: io.cloudx.sdk.internal.renderer.StaticWebView$loadHtml$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: StaticWebView.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "io.cloudx.sdk.internal.renderer.StaticWebView$loadHtml$2$1", f = "StaticWebView.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
            final /* synthetic */ String $html;
            int label;
            final /* synthetic */ StaticWebView this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(StaticWebView staticWebView, String str, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = staticWebView;
                this.$html = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$html, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        BaseWebViewKt.loadDataWithDefaultBaseUrl(this.this$0, BaseWebViewKt.applyCSSRenderingFix(this.$html));
                    } catch (CancellationException e) {
                        throw e;
                    } catch (Exception e2) {
                        CloudXLogger.DefaultImpls.e$default(this.this$0.logger, e2.toString(), null, 2, null);
                    }
                    Flow flowFlowCombine = FlowKt.flowCombine(this.this$0.webViewClientImpl.d(), this.this$0.webViewClientImpl.c(), new StaticWebView$loadHtml$2$1$isLoaded$1(null));
                    StaticWebView$loadHtml$2$1$isLoaded$2 staticWebView$loadHtml$2$1$isLoaded$2 = new StaticWebView$loadHtml$2$1$isLoaded$2(null);
                    this.label = 1;
                    obj = FlowKt.first(flowFlowCombine, staticWebView$loadHtml$2$1$isLoaded$2, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Boxing.boxBoolean(((Boolean) ((Pair) obj).getFirst()).booleanValue());
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$html = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StaticWebView.this.new AnonymousClass2(this.$html, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(StaticWebView.this, this.$html, null);
                this.label = 1;
                obj = BuildersKt.withContext(main, anonymousClass1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StaticWebView(@NotNull Context context, @NotNull ExternalLinkHandler externalLinkHandler) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(externalLinkHandler, "externalLinkHandler");
        this.logger = CXLogger.INSTANCE.forComponent("StaticWebView");
        setScrollBarStyle(0);
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        WebSettings settings = getSettings();
        settings.setSupportZoom(false);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        setBackgroundColor(0);
        setVisibility(8);
        CoroutineScope coroutineScopeCreateMainScope = ThreadUtils.INSTANCE.createMainScope("StaticWebView");
        this.scope = coroutineScopeCreateMainScope;
        WebViewClientImpl webViewClientImpl = new WebViewClientImpl(coroutineScopeCreateMainScope, externalLinkHandler);
        setWebViewClient(webViewClientImpl);
        this.webViewClientImpl = webViewClientImpl;
        this.hasUnrecoverableError = webViewClientImpl.c();
        this.clickthroughEvent = webViewClientImpl.b();
    }

    @Override // io.cloudx.sdk.internal.renderer.BaseWebView, android.webkit.WebView
    public void destroy() {
        super.destroy();
        CoroutineScopeKt.cancel$default(this.scope, (CancellationException) null, 1, (Object) null);
    }

    @NotNull
    public final SharedFlow<Unit> getClickthroughEvent() {
        return this.clickthroughEvent;
    }

    @NotNull
    public final StateFlow<Boolean> getHasUnrecoverableError() {
        return this.hasUnrecoverableError;
    }

    @Nullable
    public final Object loadHtml(@NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(str, null), continuation);
    }
}
