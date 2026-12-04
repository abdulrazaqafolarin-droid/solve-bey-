package com.mathsolvenow.panda.ui.detail.v9;

import androidx.fragment.app.FragmentActivity;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.ui.ask.AskIntentData;
import com.mathsolvenow.panda.ui.ask.SolveAskActivity;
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
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$toAskForMsg$1$1", f = "AnswerAttemptFragmentV9.kt", i = {}, l = {1186}, m = "invokeSuspend", n = {}, s = {})
public final class AnswerAttemptFragmentV9$toAskForMsg$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FragmentActivity $act;
    final /* synthetic */ String $msg;
    int label;
    final /* synthetic */ AnswerAttemptFragmentV9 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnswerAttemptFragmentV9$toAskForMsg$1$1(AnswerAttemptFragmentV9 answerAttemptFragmentV9, String str, FragmentActivity fragmentActivity, Continuation<? super AnswerAttemptFragmentV9$toAskForMsg$1$1> continuation) {
        super(2, continuation);
        this.this$0 = answerAttemptFragmentV9;
        this.$msg = str;
        this.$act = fragmentActivity;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnswerAttemptFragmentV9$toAskForMsg$1$1(this.this$0, this.$msg, this.$act, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object invokeSuspend(Object obj) {
        Object objPrepareAskMessageData;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AnswerAttemptV9ViewModel answerAttemptV9ViewModel = (AnswerAttemptV9ViewModel) this.this$0.getMViewModel();
                String strH0 = this.this$0.H0();
                String strA0 = this.this$0.A0();
                int iB0 = this.this$0.B0();
                String str = this.$msg;
                this.label = 1;
                objPrepareAskMessageData = answerAttemptV9ViewModel.prepareAskMessageData(strH0, strA0, iB0, str, this);
                if (objPrepareAskMessageData == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objPrepareAskMessageData = obj;
            }
            AnswerAttemptV9ViewModel.AskMessageData askMessageData = (AnswerAttemptV9ViewModel.AskMessageData) objPrepareAskMessageData;
            if (askMessageData != null && this.this$0.isActive()) {
                AskIntentData askIntentData = new AskIntentData(0, askMessageData.getQuestionId(), askMessageData.getQuestionText(), askMessageData.getSolveTime(), askMessageData.getAnswerPosition(), askMessageData.getAnswerId(), askMessageData.getAskMsg(), false, null, null, null, askMessageData.getLanguage(), null, false, 14080, null);
                FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Answer_Followup_Bottom_send);
                SolveAskActivity.INSTANCE.start(this.$act, askIntentData);
            }
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(this.this$0.TAG, "跳转追问页面失败: " + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
