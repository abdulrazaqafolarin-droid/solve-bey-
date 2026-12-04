package com.mathsolvenow.panda.viewmodel;

import com.mathsolvenow.panda.ui.detail.RenderTypeV2;
import com.mathsolvenow.panda.ui.detail.StepItemV2;
import com.mathsolvenow.panda.ui.detail.StreamDataInfoV2;
import com.mathsolvenow.panda.ui.detail.WebViewEventV2;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppResolveDetailViewModelV2.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2$advanceFinalAnswer$2$1", f = "AppResolveDetailViewModelV2.kt", i = {}, l = {1234}, m = "invokeSuspend", n = {}, s = {})
public final class AppResolveDetailViewModelV2$advanceFinalAnswer$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ StreamDataInfoV2 $data;
    final /* synthetic */ StepItemV2 $newItem;
    final /* synthetic */ Ref.ObjectRef<RenderTypeV2> $type;
    int label;
    final /* synthetic */ AppResolveDetailViewModelV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppResolveDetailViewModelV2$advanceFinalAnswer$2$1(AppResolveDetailViewModelV2 appResolveDetailViewModelV2, Ref.ObjectRef<RenderTypeV2> objectRef, StepItemV2 stepItemV2, StreamDataInfoV2 streamDataInfoV2, Continuation<? super AppResolveDetailViewModelV2$advanceFinalAnswer$2$1> continuation) {
        super(2, continuation);
        this.this$0 = appResolveDetailViewModelV2;
        this.$type = objectRef;
        this.$newItem = stepItemV2;
        this.$data = streamDataInfoV2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppResolveDetailViewModelV2$advanceFinalAnswer$2$1(this.this$0, this.$type, this.$newItem, this.$data, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AppResolveDetailViewModelV2 appResolveDetailViewModelV2 = this.this$0;
            WebViewEventV2.SolveRenderTypeV2 solveRenderTypeV2 = new WebViewEventV2.SolveRenderTypeV2((RenderTypeV2) this.$type.element, this.$newItem.getId(), true, this.$newItem.getSectionType(), this.$data.getContent(), ((List) this.this$0._steps.getValue()).size() - 1);
            this.label = 1;
            if (appResolveDetailViewModelV2.m(solveRenderTypeV2, this) == coroutine_suspended) {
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
