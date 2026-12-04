package com.mathsolvenow.panda.ui.detail.v9;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.app.util.TeXViewV4;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mbridge.msdk.MBridgeConstans;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;

/* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$uploadUserFeedBack$1", f = "AnswerAttemptFragmentV9.kt", i = {}, l = {2765}, m = "invokeSuspend", n = {}, s = {})
public final class AnswerAttemptFragmentV9$uploadUserFeedBack$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<String> $selectedTags;
    final /* synthetic */ String $userInput;
    int label;
    final /* synthetic */ AnswerAttemptFragmentV9 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnswerAttemptFragmentV9$uploadUserFeedBack$1(AnswerAttemptFragmentV9 answerAttemptFragmentV9, List<String> list, String str, Continuation<? super AnswerAttemptFragmentV9$uploadUserFeedBack$1> continuation) {
        super(2, continuation);
        this.this$0 = answerAttemptFragmentV9;
        this.$selectedTags = list;
        this.$userInput = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit c(AnswerAttemptFragmentV9 answerAttemptFragmentV9) throws JSONException {
        ((AnswerAttemptV9ViewModel) answerAttemptFragmentV9.getMViewModel()).setFeedback(MBridgeConstans.API_REUQEST_CATEGORY_APP, answerAttemptFragmentV9.H0(), Integer.valueOf(answerAttemptFragmentV9.B0()));
        TeXViewV4 teXViewV4 = answerAttemptFragmentV9.texViewV4;
        if (teXViewV4 != null) {
            teXViewV4.updateHelpfulSolutionFeedback(MBridgeConstans.API_REUQEST_CATEGORY_APP);
        }
        CacheUtil.INSTANCE.setAlreadyFeedback(true);
        return Unit.INSTANCE;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnswerAttemptFragmentV9$uploadUserFeedBack$1(this.this$0, this.$selectedTags, this.$userInput, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object invokeSuspend(Object obj) {
        String solvelyTime;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AnswerAttemptV9ViewModel answerAttemptV9ViewModel = (AnswerAttemptV9ViewModel) this.this$0.getMViewModel();
                String strH0 = this.this$0.H0();
                this.label = 1;
                obj = answerAttemptV9ViewModel.getProblem(strH0, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            SolvedProblem solvedProblem = (SolvedProblem) obj;
            AnswerAttemptV9ViewModel answerAttemptV9ViewModel2 = (AnswerAttemptV9ViewModel) this.this$0.getMViewModel();
            String strH1 = this.this$0.H0();
            if (solvedProblem == null || (solvelyTime = solvedProblem.getSolvelyTime()) == null) {
                solvelyTime = "";
            }
            String str = solvelyTime;
            List<String> list = this.$selectedTags;
            String str2 = this.$userInput;
            Integer numBoxInt = Boxing.boxInt(0);
            int iB0 = this.this$0.B0();
            String strA0 = this.this$0.A0();
            final AnswerAttemptFragmentV9 answerAttemptFragmentV9 = this.this$0;
            answerAttemptV9ViewModel2.feedback(strH1, str, list, str2, numBoxInt, iB0, strA0, new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.l1
                public final Object invoke() {
                    return AnswerAttemptFragmentV9$uploadUserFeedBack$1.c(answerAttemptFragmentV9);
                }
            });
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(this.this$0.TAG, "上传反馈失败: " + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
