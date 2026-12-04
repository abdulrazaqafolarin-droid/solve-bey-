package com.mathsolvenow.panda.ui.detail;

import android.view.View;
import com.mathsolvenow.panda.app.util.TeXView;
import com.mathsolvenow.panda.databinding.LayoutAnswerAttemptPlaceholderBinding;
import kotlin.Metadata;

/* JADX INFO: compiled from: AnswerAttemptFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/mathsolvenow/panda/ui/detail/AnswerAttemptFragment$addViews$2", "Lcom/mathsolvenow/panda/app/util/TeXView$OnRequestScrollToBottomListener;", "onRequestScrollToBottom", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnswerAttemptFragment$addViews$2 implements TeXView.OnRequestScrollToBottomListener {
    public final /* synthetic */ AnswerAttemptFragment a;

    public AnswerAttemptFragment$addViews$2(AnswerAttemptFragment answerAttemptFragment) {
        this.a = answerAttemptFragment;
    }

    public static final void b(AnswerAttemptFragment answerAttemptFragment) {
        SolveDetailHelper solveDetailHelperM0 = answerAttemptFragment.M0();
        if (solveDetailHelperM0 != null) {
            solveDetailHelperM0.scrollOuterToBottom();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.panda.app.util.TeXView.OnRequestScrollToBottomListener
    public void onRequestScrollToBottom() {
        if (this.a.isActive()) {
            this.a.Q0(false);
            SolveDetailHelper solveDetailHelperM0 = this.a.M0();
            if (solveDetailHelperM0 == null || !solveDetailHelperM0.getAutoScrollEnabled() || ((LayoutAnswerAttemptPlaceholderBinding) this.a.getMDatabind()).animationLayout.getVisibility() == 0) {
                return;
            }
            View root = ((LayoutAnswerAttemptPlaceholderBinding) this.a.getMDatabind()).getRoot();
            final AnswerAttemptFragment answerAttemptFragment = this.a;
            root.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.w0
                @Override // java.lang.Runnable
                public final void run() {
                    AnswerAttemptFragment$addViews$2.b(answerAttemptFragment);
                }
            });
        }
    }
}
