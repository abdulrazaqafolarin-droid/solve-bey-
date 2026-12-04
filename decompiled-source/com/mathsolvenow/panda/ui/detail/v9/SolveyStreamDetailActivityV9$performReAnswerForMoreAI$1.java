package com.mathsolvenow.panda.ui.detail.v9;

import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.StringUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.databinding.ActivitySolveyStreamDetailV9Binding;
import com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SolveyStreamDetailActivityV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$performReAnswerForMoreAI$1", f = "SolveyStreamDetailActivityV9.kt", i = {}, l = {1343}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSolveyStreamDetailActivityV9.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveyStreamDetailActivityV9.kt\ncom/mathsolvenow/panda/ui/detail/v9/SolveyStreamDetailActivityV9$performReAnswerForMoreAI$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,3284:1\n1563#2:3285\n1634#2,3:3286\n*S KotlinDebug\n*F\n+ 1 SolveyStreamDetailActivityV9.kt\ncom/mathsolvenow/panda/ui/detail/v9/SolveyStreamDetailActivityV9$performReAnswerForMoreAI$1\n*L\n1364#1:3285\n1364#1:3286,3\n*E\n"})
public final class SolveyStreamDetailActivityV9$performReAnswerForMoreAI$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $fromAnswerId;
    final /* synthetic */ String $modelId;
    int label;
    final /* synthetic */ SolveyStreamDetailActivityV9 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SolveyStreamDetailActivityV9$performReAnswerForMoreAI$1(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, String str, String str2, Continuation<? super SolveyStreamDetailActivityV9$performReAnswerForMoreAI$1> continuation) {
        super(2, continuation);
        this.this$0 = solveyStreamDetailActivityV9;
        this.$fromAnswerId = str;
        this.$modelId = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, int i) {
        ((ActivitySolveyStreamDetailV9Binding) solveyStreamDetailActivityV9.getMDatabind()).answersPager.setCurrentItem(i, true);
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SolveyStreamDetailActivityV9$performReAnswerForMoreAI$1(this.this$0, this.$fromAnswerId, this.$modelId, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        List<AnswerFragmentDataV9> allData;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SolveDetailV9ViewModel solveDetailV9ViewModel = (SolveDetailV9ViewModel) this.this$0.getMViewModel();
            String str = this.$fromAnswerId;
            String str2 = this.$modelId;
            this.label = 1;
            obj = solveDetailV9ViewModel.createNewAnswerForReAnswer(str, str2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        SolveDetailV9ViewModel.CreateAnswerResult createAnswerResult = (SolveDetailV9ViewModel.CreateAnswerResult) obj;
        if (createAnswerResult instanceof SolveDetailV9ViewModel.CreateAnswerResult.Success) {
            SolveDetailV9ViewModel.CreateAnswerResult.Success success = (SolveDetailV9ViewModel.CreateAnswerResult.Success) createAnswerResult;
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Reanswer_Click, MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, success.getQuestionId()), TuplesKt.to("answerId", success.getAnswerId()), TuplesKt.to("answerPosition", Boxing.boxInt(success.getAnswerData().getAttemptNo())), TuplesKt.to("fromAnswerId", success.getFromAnswerId()), TuplesKt.to("answerDisplayModel", success.getModelId())}));
            this.this$0.currentSolvingModel = success.getModelId();
            List list = this.this$0.multiModelOptions;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("multiModelOptions");
                list = null;
            }
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((ModelOption) it.next()).getId());
            }
            AnswersPagerAdapterV9 answersPagerAdapterV9 = this.this$0.answersAdapterV9;
            final int iAppendAttemptForModel = answersPagerAdapterV9 != null ? answersPagerAdapterV9.appendAttemptForModel(success.getAnswerData(), arrayList) : -1;
            if (iAppendAttemptForModel >= 0) {
                ViewPager2 viewPager2 = ((ActivitySolveyStreamDetailV9Binding) this.this$0.getMDatabind()).answersPager;
                final SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9 = this.this$0;
                viewPager2.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.e4
                    @Override // java.lang.Runnable
                    public final void run() {
                        SolveyStreamDetailActivityV9$performReAnswerForMoreAI$1.c(solveyStreamDetailActivityV9, iAppendAttemptForModel);
                    }
                });
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "多模型答案已插入，位置: " + iAppendAttemptForModel + ", 模型: " + createAnswerResult + ".modelId");
            } else {
                AnswersPagerAdapterV9 answersPagerAdapterV10 = this.this$0.answersAdapterV9;
                if (answersPagerAdapterV10 != null) {
                    answersPagerAdapterV10.appendAttempt(success.getAnswerData());
                }
                AnswersPagerAdapterV9 answersPagerAdapterV11 = this.this$0.answersAdapterV9;
                int lastIndex = (answersPagerAdapterV11 == null || (allData = answersPagerAdapterV11.getAllData()) == null) ? 0 : CollectionsKt.getLastIndex(allData);
                ((ActivitySolveyStreamDetailV9Binding) this.this$0.getMDatabind()).answersPager.setCurrentItem(lastIndex, true);
                ToastUtils.showShort(R.string.try_again);
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "多模型答案追加到末尾，位置: " + lastIndex + ", 模型: " + createAnswerResult + ".modelId");
            }
            this.this$0.E1();
            LiveEventBus.get(SolveyStreamDetailActivityV2.EVENT_HIDE_RE_ANSWER, Boolean.TYPE).post(Boxing.boxBoolean(false));
            String imagePath = success.getImagePath();
            if (imagePath == null) {
                imagePath = this.this$0.currentImagePath;
            }
            App.INSTANCE.getSolveVMV3().reAnswerForMoreAI(success.getQuestionId(), success.getAnswerId(), success.getFromAnswerId(), success.getModelId(), imagePath, success.getProblem(), (64 & 64) != 0 ? null : null);
        } else {
            if (!(createAnswerResult instanceof SolveDetailV9ViewModel.CreateAnswerResult.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "重解失败: " + ((SolveDetailV9ViewModel.CreateAnswerResult.Error) createAnswerResult).getMessage());
            this.this$0.E1();
            SolveyStreamDetailActivityV9 solveyStreamDetailActivityV10 = this.this$0;
            String string = StringUtils.getString(R.string.please_wait_the_answer);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            solveyStreamDetailActivityV10.i2(string);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
