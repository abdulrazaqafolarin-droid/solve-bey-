package io.cloudx.sdk.internal.renderer;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: StaticWebView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "isLoaded", "hasUnrecoverableError"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.renderer.StaticWebView$loadHtml$2$1$isLoaded$1", f = "StaticWebView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class StaticWebView$loadHtml$2$1$isLoaded$1 extends SuspendLambda implements Function3<Boolean, Boolean, Continuation<? super Pair<? extends Boolean, ? extends Boolean>>, Object> {
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    public StaticWebView$loadHtml$2$1$isLoaded$1(Continuation<? super StaticWebView$loadHtml$2$1$isLoaded$1> continuation) {
        super(3, continuation);
    }

    public final Object a(boolean z, boolean z2, Continuation<? super Pair<Boolean, Boolean>> continuation) {
        StaticWebView$loadHtml$2$1$isLoaded$1 staticWebView$loadHtml$2$1$isLoaded$1 = new StaticWebView$loadHtml$2$1$isLoaded$1(continuation);
        staticWebView$loadHtml$2$1$isLoaded$1.Z$0 = z;
        staticWebView$loadHtml$2$1$isLoaded$1.Z$1 = z2;
        return staticWebView$loadHtml$2$1$isLoaded$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Boolean bool2, Continuation<? super Pair<? extends Boolean, ? extends Boolean>> continuation) {
        return a(bool.booleanValue(), bool2.booleanValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return TuplesKt.to(Boxing.boxBoolean(this.Z$0), Boxing.boxBoolean(this.Z$1));
    }
}
