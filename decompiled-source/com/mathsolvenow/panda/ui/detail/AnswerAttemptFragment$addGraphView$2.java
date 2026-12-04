package com.mathsolvenow.panda.ui.detail;

import android.os.Handler;
import android.view.View;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.util.TeXView;
import com.mathsolvenow.panda.databinding.LayoutAnswerAttemptPlaceholderBinding;
import kotlin.Metadata;

/* JADX INFO: compiled from: AnswerAttemptFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/mathsolvenow/panda/ui/detail/AnswerAttemptFragment$addGraphView$2", "Lcom/mathsolvenow/panda/app/util/TeXView$TypingListener;", "onTypingComplete", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnswerAttemptFragment$addGraphView$2 implements TeXView.TypingListener {
    public final /* synthetic */ AnswerAttemptFragment a;
    public final /* synthetic */ View b;
    public final /* synthetic */ View c;
    public final /* synthetic */ TeXView d;

    public AnswerAttemptFragment$addGraphView$2(AnswerAttemptFragment answerAttemptFragment, View view, View view2, TeXView teXView) {
        this.a = answerAttemptFragment;
        this.b = view;
        this.c = view2;
        this.d = teXView;
    }

    public static final void c(AnswerAttemptFragment answerAttemptFragment) {
        LogUtils.INSTANCE.debugInfo("流式", "graph 图表画完 调用 updatePagerHeightForCurrentPage");
        SolveDetailHelper solveDetailHelperM0 = answerAttemptFragment.M0();
        if (solveDetailHelperM0 != null) {
            solveDetailHelperM0.updatePagerHeightForCurrentPage(true, answerAttemptFragment.F0(), answerAttemptFragment.D0());
        }
    }

    public static final void d(AnswerAttemptFragment answerAttemptFragment) {
        SolveDetailHelper solveDetailHelperM0;
        if (answerAttemptFragment.isActive() && (solveDetailHelperM0 = answerAttemptFragment.M0()) != null) {
            solveDetailHelperM0.scrollOuterToBottom();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.panda.app.util.TeXView.TypingListener
    public void onTypingComplete() {
        if (this.a.isActive()) {
            this.a.j1();
            this.b.setVisibility(0);
            this.c.setVisibility(8);
            this.d.setVisibility(0);
            ((LayoutAnswerAttemptPlaceholderBinding) this.a.getMDatabind()).animationLayout.setVisibility(8);
            Handler handlerH0 = this.a.H0();
            final AnswerAttemptFragment answerAttemptFragment = this.a;
            handlerH0.postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.u0
                @Override // java.lang.Runnable
                public final void run() {
                    AnswerAttemptFragment$addGraphView$2.c(answerAttemptFragment);
                }
            }, 500L);
            SolveDetailHelper solveDetailHelperM0 = this.a.M0();
            if (solveDetailHelperM0 == null || !solveDetailHelperM0.getAutoScrollEnabled() || ((LayoutAnswerAttemptPlaceholderBinding) this.a.getMDatabind()).animationLayout.getVisibility() == 0) {
                return;
            }
            View root = ((LayoutAnswerAttemptPlaceholderBinding) this.a.getMDatabind()).getRoot();
            final AnswerAttemptFragment answerAttemptFragment2 = this.a;
            root.postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v0
                @Override // java.lang.Runnable
                public final void run() {
                    AnswerAttemptFragment$addGraphView$2.d(answerAttemptFragment2);
                }
            }, 500L);
        }
    }
}
