package com.mathsolvenow.panda.viewmodel;

import com.mathsolvenow.panda.ui.detail.StepItemV2;
import com.mathsolvenow.panda.ui.detail.WebViewEventV2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppResolveDetailViewModelV2.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2$appendToCurrentStep$1$3", f = "AppResolveDetailViewModelV2.kt", i = {}, l = {1358}, m = "invokeSuspend", n = {}, s = {})
public final class AppResolveDetailViewModelV2$appendToCurrentStep$1$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ StepItemV2 $currentItem;
    final /* synthetic */ StepItemV2 $item;
    int label;
    final /* synthetic */ AppResolveDetailViewModelV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppResolveDetailViewModelV2$appendToCurrentStep$1$3(AppResolveDetailViewModelV2 appResolveDetailViewModelV2, StepItemV2 stepItemV2, StepItemV2 stepItemV3, Continuation<? super AppResolveDetailViewModelV2$appendToCurrentStep$1$3> continuation) {
        super(2, continuation);
        this.this$0 = appResolveDetailViewModelV2;
        this.$currentItem = stepItemV2;
        this.$item = stepItemV3;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppResolveDetailViewModelV2$appendToCurrentStep$1$3(this.this$0, this.$currentItem, this.$item, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AppResolveDetailViewModelV2 appResolveDetailViewModelV2 = this.this$0;
            String id = this.$currentItem.getId();
            String string = this.$item.getContent().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            WebViewEventV2.SolveAppendContentV2 solveAppendContentV2 = new WebViewEventV2.SolveAppendContentV2(id, string);
            this.label = 1;
            if (appResolveDetailViewModelV2.m(solveAppendContentV2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
