package com.mathsolvenow.panda.ui.appweb;

import com.mathsolvenow.panda.viewmodel.AppWebViewModel;
import com.mathsolvenow.web.engine.WebEngine;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppWebFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.appweb.AppWebFragment$recoverWebSession$1", f = "AppWebFragment.kt", i = {}, l = {824}, m = "invokeSuspend", n = {}, s = {})
public final class AppWebFragment$recoverWebSession$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $generation;
    final /* synthetic */ String $url;
    final /* synthetic */ WebEngine $view;
    int label;
    final /* synthetic */ AppWebFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppWebFragment$recoverWebSession$1(AppWebFragment appWebFragment, WebEngine webEngine, long j, String str, Continuation<? super AppWebFragment$recoverWebSession$1> continuation) {
        super(2, continuation);
        this.this$0 = appWebFragment;
        this.$view = webEngine;
        this.$generation = j;
        this.$url = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppWebFragment$recoverWebSession$1(this.this$0, this.$view, this.$generation, this.$url, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AppWebViewModel appWebViewModelB0 = this.this$0.b0();
            this.label = 1;
            obj = appWebViewModelB0.recoverWebSession(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (this.this$0.d0() != this.$view || !this.this$0.m0(this.$generation)) {
            return Unit.INSTANCE;
        }
        if (zBooleanValue) {
            this.this$0.p0(this.$url);
        } else {
            this.this$0.X0();
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
