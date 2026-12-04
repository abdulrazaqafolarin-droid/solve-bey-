package com.mathsolvenow.panda.ui.detail;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.util.TeXViewV2;
import com.mathsolvenow.panda.app.util.ThirdPartyModelUsageTracker;
import com.mathsolvenow.panda.ui.vip.VipBuyMoreAIActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: AnswerAttemptFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J&\u0010\u0005\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016¨\u0006\u000b"}, d2 = {"com/mathsolvenow/panda/ui/detail/AnswerAttemptFragment$ensureV2Container$1$1$1", "Lcom/mathsolvenow/panda/app/util/TeXViewV2$Callback;", "onStepComplete", "", "onTypingComplete", "onStepAskClick", "titleStepId", "", "titleContent", "contentStepId", "onReAnswerClick", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnswerAttemptFragment$ensureV2Container$1$1$1 implements TeXViewV2.Callback {
    public final /* synthetic */ AnswerAttemptFragment a;
    public final /* synthetic */ TeXViewV2 b;

    public AnswerAttemptFragment$ensureV2Container$1$1$1(AnswerAttemptFragment answerAttemptFragment, TeXViewV2 teXViewV2) {
        this.a = answerAttemptFragment;
        this.b = teXViewV2;
    }

    public static final Unit c(AnswerAttemptFragment answerAttemptFragment, String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "contentText");
        if (!answerAttemptFragment.isActive()) {
            return Unit.INSTANCE;
        }
        LifecycleOwner viewLifecycleOwner = answerAttemptFragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), Dispatchers.getIO(), (CoroutineStart) null, new AnswerAttemptFragment$ensureV2Container$1$1$1$onStepAskClick$2$1(answerAttemptFragment, str, str2, null), 2, (Object) null);
        return Unit.INSTANCE;
    }

    public static final void d(AnswerAttemptFragment answerAttemptFragment) {
        LogUtils.INSTANCE.debugInfo(answerAttemptFragment.TAG, "📝 [onTypingComplete-History] 历史记录渲染完成，更新ViewPager2高度");
        SolveDetailHelper solveDetailHelperM0 = answerAttemptFragment.M0();
        if (solveDetailHelperM0 != null) {
            solveDetailHelperM0.updatePagerHeightForCurrentPage(true, answerAttemptFragment.F0(), answerAttemptFragment.D0());
        }
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV2.Callback
    public void onHeightChange(int i) {
        TeXViewV2.Callback.DefaultImpls.onHeightChange(this, i);
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV2.Callback
    public void onReAnswerClick() {
        if (this.a.isAdded()) {
            this.a.h1(CollectionsKt.emptyList(), "", CollectionsKt.emptyList());
        }
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV2.Callback
    public void onReady() {
        TeXViewV2.Callback.DefaultImpls.onReady(this);
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV2.Callback
    public void onStepAsk(String str, String str2, String str3, String str4, int i) {
        TeXViewV2.Callback.DefaultImpls.onStepAsk(this, str, str2, str3, str4, i);
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV2.Callback
    public void onStepAskClick(String titleStepId, final String titleContent, String contentStepId) {
        if (!this.a.isAdded() || titleStepId == null) {
            return;
        }
        if (ThirdPartyModelUsageTracker.INSTANCE.shouldLockFollowup(this.a.I0())) {
            FragmentActivity activity = this.a.getActivity();
            if (activity != null) {
                VipBuyMoreAIActivity.Companion.start$default(VipBuyMoreAIActivity.INSTANCE, (Context) activity, VipBuyMoreAIActivity.FROM_ANSWER_STEP, true, false, 8, (Object) null);
                return;
            }
            return;
        }
        if (contentStepId == null || contentStepId.length() == 0) {
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Answer_Followup_Step_Clicked, this.a.K0());
            return;
        }
        TeXViewV2 teXViewV2 = this.a.texViewV2;
        if (teXViewV2 != null) {
            final AnswerAttemptFragment answerAttemptFragment = this.a;
            teXViewV2.getStepContentText(contentStepId, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.x0
                public final Object invoke(Object obj) {
                    return AnswerAttemptFragment$ensureV2Container$1$1$1.c(answerAttemptFragment, titleContent, (String) obj);
                }
            });
        }
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV2.Callback
    public void onStepComplete() {
        TeXViewV2.Callback.DefaultImpls.onStepComplete(this);
        LogUtils.INSTANCE.debugInfo(this.a.TAG_V2, "📝 [onStepComplete-History] 历史记录渲染step");
        this.a.Q0(true);
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV2.Callback
    public void onTypingComplete() {
        if (this.a.isActive()) {
            LogUtils.INSTANCE.debugInfo(this.a.TAG_V2, "📝 [onTypingComplete-History] 历史记录渲染完成，更新ViewPager2高度");
            this.a.isDone = true;
            this.a.Q0(true);
            this.a.A1();
            Handler handlerH0 = this.a.H0();
            final AnswerAttemptFragment answerAttemptFragment = this.a;
            handlerH0.postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.y0
                @Override // java.lang.Runnable
                public final void run() {
                    AnswerAttemptFragment$ensureV2Container$1$1$1.d(answerAttemptFragment);
                }
            }, 100L);
            this.b.setReAnswerVisible(!this.a.currentAttemptIsLegacyData && TextUtils.isEmpty(this.a.D0()));
        }
    }
}
