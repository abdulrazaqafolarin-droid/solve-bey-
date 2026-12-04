package com.mathsolvenow.panda.ui.detail.v9;

import com.hjq.shape.layout.ShapeConstraintLayout;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.databinding.ActivitySolveyStreamDetailV9Binding;
import com.mathsolvenow.panda.databinding.ViewLanguageSwitchButtonBinding;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$handleErrorEvent$1", f = "AnswerAttemptFragmentV9.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class AnswerAttemptFragmentV9$handleErrorEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AnswerAttemptFragmentV9 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnswerAttemptFragmentV9$handleErrorEvent$1(AnswerAttemptFragmentV9 answerAttemptFragmentV9, Continuation<? super AnswerAttemptFragmentV9$handleErrorEvent$1> continuation) {
        super(2, continuation);
        this.this$0 = answerAttemptFragmentV9;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnswerAttemptFragmentV9$handleErrorEvent$1(this.this$0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object invokeSuspend(Object obj) {
        ActivitySolveyStreamDetailV9Binding activitySolveyStreamDetailV9Binding;
        ViewLanguageSwitchButtonBinding viewLanguageSwitchButtonBinding;
        ShapeConstraintLayout root;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        SolveyStreamDetailActivityV9 activity = this.this$0.getActivity();
        SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9 = activity instanceof SolveyStreamDetailActivityV9 ? activity : null;
        if (solveyStreamDetailActivityV9 != null && (activitySolveyStreamDetailV9Binding = (ActivitySolveyStreamDetailV9Binding) solveyStreamDetailActivityV9.getMDatabind()) != null && (viewLanguageSwitchButtonBinding = activitySolveyStreamDetailV9Binding.layoutLanguageSwitch) != null && (root = viewLanguageSwitchButtonBinding.getRoot()) != null) {
            root.setVisibility(8);
        }
        LogUtils.INSTANCE.debugInfo(this.this$0.TAG, "首解错误，隐藏语言切换按钮: answerId=" + this.this$0.A0());
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
