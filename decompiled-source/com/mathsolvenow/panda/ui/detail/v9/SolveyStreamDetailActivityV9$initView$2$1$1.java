package com.mathsolvenow.panda.ui.detail.v9;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.databinding.ActivitySolveyStreamDetailV9Binding;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SolveyStreamDetailActivityV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$initView$2$1$1", f = "SolveyStreamDetailActivityV9.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class SolveyStreamDetailActivityV9$initView$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $dbImagePath;
    final /* synthetic */ SolvedProblem $problem;
    int label;
    final /* synthetic */ SolveyStreamDetailActivityV9 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SolveyStreamDetailActivityV9$initView$2$1$1(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, String str, SolvedProblem solvedProblem, Continuation<? super SolveyStreamDetailActivityV9$initView$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = solveyStreamDetailActivityV9;
        this.$dbImagePath = str;
        this.$problem = solvedProblem;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SolveyStreamDetailActivityV9$initView$2$1$1(this.this$0, this.$dbImagePath, this.$problem, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.this$0.isFinishing() || this.this$0.isDestroyed()) {
            return Unit.INSTANCE;
        }
        String str = this.$dbImagePath;
        if (str == null || str.length() == 0) {
            ((ActivitySolveyStreamDetailV9Binding) this.this$0.getMDatabind()).layoutImage.setVisibility(8);
            LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "数据库中没有图片路径");
        } else {
            this.this$0.currentImagePath = this.$dbImagePath;
            List listH1 = this.this$0.H1(this.$problem);
            if (listH1 != null) {
                this.this$0.s0(listH1);
            } else {
                this.this$0.r0(this.$dbImagePath);
            }
            LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "从数据库加载图片: " + this.$dbImagePath);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
