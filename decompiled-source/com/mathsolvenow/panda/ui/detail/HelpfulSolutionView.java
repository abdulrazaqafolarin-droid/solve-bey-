package com.mathsolvenow.panda.ui.detail;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.panda.R;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: HelpfulSolutionView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\bR$\u0010\u001e\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR*\u0010&\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R*\u0010*\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010!\u001a\u0004\b(\u0010#\"\u0004\b)\u0010%R*\u0010.\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010!\u001a\u0004\b,\u0010#\"\u0004\b-\u0010%R\u001b\u00103\u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001b\u00106\u001a\u00020\u00178FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b4\u00100\u001a\u0004\b5\u0010\u001bR\u001b\u00109\u001a\u00020\u00178FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b7\u00100\u001a\u0004\b8\u0010\u001bR\u001b\u0010<\u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b:\u00100\u001a\u0004\b;\u00102R\u001b\u0010A\u001a\u00020=8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b>\u00100\u001a\u0004\b?\u0010@R\u001b\u0010C\u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u00100\u001a\u0004\bB\u00102¨\u0006D"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/HelpfulSolutionView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "feedback", "", "hasFeedback", "(Ljava/lang/String;)V", "isRward", "questionYesFeedback", "(I)V", "questionNoFeedback", "()V", "j", "Landroid/view/View;", "a", "Landroid/view/View;", "getMRootView", "()Landroid/view/View;", "setMRootView", "(Landroid/view/View;)V", "mRootView", "Lkotlin/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function0;", "getOnYesButtonClick", "()Lkotlin/jvm/functions/Function0;", "setOnYesButtonClick", "(Lkotlin/jvm/functions/Function0;)V", "onYesButtonClick", "c", "getOnNoButtonClick", "setOnNoButtonClick", "onNoButtonClick", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getLlTellSolvelyClick", "setLlTellSolvelyClick", "llTellSolvelyClick", "e", "Lkotlin/Lazy;", "getLlYesNoButton", "()Landroid/widget/LinearLayout;", "llYesNoButton", "f", "getYesButton", "yesButton", "g", "getNoButton", "noButton", "h", "getLlthankyou", "llthankyou", "Landroid/widget/TextView;", "i", "getLlThanksForYouFeddback", "()Landroid/widget/TextView;", "llThanksForYouFeddback", "getLlTellSolvely", "llTellSolvely", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class HelpfulSolutionView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public View mRootView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onYesButtonClick;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onNoButtonClick;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> llTellSolvelyClick;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy llYesNoButton;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Lazy yesButton;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Lazy noButton;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Lazy llthankyou;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy llThanksForYouFeddback;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy llTellSolvely;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HelpfulSolutionView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.llYesNoButton = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.n1
            public final Object invoke() {
                return HelpfulSolutionView.p(this.a);
            }
        });
        this.yesButton = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.o1
            public final Object invoke() {
                return HelpfulSolutionView.s(this.a);
            }
        });
        this.noButton = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.p1
            public final Object invoke() {
                return HelpfulSolutionView.r(this.a);
            }
        });
        this.llthankyou = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.q1
            public final Object invoke() {
                return HelpfulSolutionView.q(this.a);
            }
        });
        this.llThanksForYouFeddback = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.r1
            public final Object invoke() {
                return HelpfulSolutionView.o(this.a);
            }
        });
        this.llTellSolvely = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.s1
            public final Object invoke() {
                return HelpfulSolutionView.n(this.a);
            }
        });
        j(context, null);
    }

    public static final Unit k(HelpfulSolutionView helpfulSolutionView, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        Function0<Unit> function0 = helpfulSolutionView.onYesButtonClick;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Unit l(HelpfulSolutionView helpfulSolutionView, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        Function0<Unit> function0 = helpfulSolutionView.onNoButtonClick;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Unit m(HelpfulSolutionView helpfulSolutionView, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        Function0<Unit> function0 = helpfulSolutionView.llTellSolvelyClick;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final LinearLayout n(HelpfulSolutionView helpfulSolutionView) {
        return (LinearLayout) helpfulSolutionView.findViewById(R.id.ll_tell_solvely);
    }

    public static final TextView o(HelpfulSolutionView helpfulSolutionView) {
        return (TextView) helpfulSolutionView.findViewById(R.id.ll_thanks_for_you_feddback);
    }

    public static final LinearLayout p(HelpfulSolutionView helpfulSolutionView) {
        return (LinearLayout) helpfulSolutionView.findViewById(R.id.ll_yes_no_btn);
    }

    public static final LinearLayout q(HelpfulSolutionView helpfulSolutionView) {
        return (LinearLayout) helpfulSolutionView.findViewById(R.id.ll_thank_you);
    }

    public static final View r(HelpfulSolutionView helpfulSolutionView) {
        return helpfulSolutionView.findViewById(R.id.btn_no);
    }

    public static final View s(HelpfulSolutionView helpfulSolutionView) {
        return helpfulSolutionView.findViewById(R.id.btn_yes);
    }

    @NotNull
    public final LinearLayout getLlTellSolvely() {
        Object value = this.llTellSolvely.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    @Nullable
    public final Function0<Unit> getLlTellSolvelyClick() {
        return this.llTellSolvelyClick;
    }

    @NotNull
    public final TextView getLlThanksForYouFeddback() {
        Object value = this.llThanksForYouFeddback.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    @NotNull
    public final LinearLayout getLlYesNoButton() {
        Object value = this.llYesNoButton.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    @NotNull
    public final LinearLayout getLlthankyou() {
        Object value = this.llthankyou.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    @Nullable
    public final View getMRootView() {
        return this.mRootView;
    }

    @NotNull
    public final View getNoButton() {
        Object value = this.noButton.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    @Nullable
    public final Function0<Unit> getOnNoButtonClick() {
        return this.onNoButtonClick;
    }

    @Nullable
    public final Function0<Unit> getOnYesButtonClick() {
        return this.onYesButtonClick;
    }

    @NotNull
    public final View getYesButton() {
        Object value = this.yesButton.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void hasFeedback(@Nullable String feedback) {
        getLlTellSolvely().setVisibility(8);
        getLlthankyou().setVisibility(8);
        getLlThanksForYouFeddback().setVisibility(8);
        getLlYesNoButton().setVisibility(8);
        if (feedback != null) {
            switch (feedback.hashCode()) {
                case 48:
                    if (feedback.equals("0")) {
                        getLlTellSolvely().setVisibility(0);
                        return;
                    }
                    break;
                case 49:
                    if (feedback.equals("1")) {
                        getLlthankyou().setVisibility(0);
                        return;
                    }
                    break;
                case 50:
                    if (feedback.equals(MBridgeConstans.API_REUQEST_CATEGORY_APP)) {
                        getLlThanksForYouFeddback().setVisibility(0);
                        return;
                    }
                    break;
            }
        }
        getLlYesNoButton().setVisibility(0);
    }

    public final void j(Context context, AttributeSet attrs) {
        LayoutInflater.from(context).inflate(R.layout.view_helpful_solution, (ViewGroup) this, true);
        ViewExtKt.clickNoRepeatGlobal$default(getYesButton(), 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.t1
            public final Object invoke(Object obj) {
                return HelpfulSolutionView.k(this.a, (View) obj);
            }
        }, 1, null);
        ViewExtKt.clickNoRepeatGlobal$default(getNoButton(), 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.u1
            public final Object invoke(Object obj) {
                return HelpfulSolutionView.l(this.a, (View) obj);
            }
        }, 1, null);
        ViewExtKt.clickNoRepeat$default(getLlTellSolvely(), 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v1
            public final Object invoke(Object obj) {
                return HelpfulSolutionView.m(this.a, (View) obj);
            }
        }, 1, null);
    }

    public final void questionNoFeedback() {
        getLlYesNoButton().setVisibility(8);
        getLlthankyou().setVisibility(8);
    }

    public final void questionYesFeedback(int isRward) {
        getLlYesNoButton().setVisibility(8);
        getLlthankyou().setVisibility(0);
    }

    public final void setLlTellSolvelyClick(@Nullable Function0<Unit> function0) {
        this.llTellSolvelyClick = function0;
    }

    public final void setMRootView(@Nullable View view) {
        this.mRootView = view;
    }

    public final void setOnNoButtonClick(@Nullable Function0<Unit> function0) {
        this.onNoButtonClick = function0;
    }

    public final void setOnYesButtonClick(@Nullable Function0<Unit> function0) {
        this.onYesButtonClick = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HelpfulSolutionView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.llYesNoButton = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.n1
            public final Object invoke() {
                return HelpfulSolutionView.p(this.a);
            }
        });
        this.yesButton = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.o1
            public final Object invoke() {
                return HelpfulSolutionView.s(this.a);
            }
        });
        this.noButton = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.p1
            public final Object invoke() {
                return HelpfulSolutionView.r(this.a);
            }
        });
        this.llthankyou = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.q1
            public final Object invoke() {
                return HelpfulSolutionView.q(this.a);
            }
        });
        this.llThanksForYouFeddback = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.r1
            public final Object invoke() {
                return HelpfulSolutionView.o(this.a);
            }
        });
        this.llTellSolvely = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.s1
            public final Object invoke() {
                return HelpfulSolutionView.n(this.a);
            }
        });
        j(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HelpfulSolutionView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.llYesNoButton = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.n1
            public final Object invoke() {
                return HelpfulSolutionView.p(this.a);
            }
        });
        this.yesButton = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.o1
            public final Object invoke() {
                return HelpfulSolutionView.s(this.a);
            }
        });
        this.noButton = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.p1
            public final Object invoke() {
                return HelpfulSolutionView.r(this.a);
            }
        });
        this.llthankyou = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.q1
            public final Object invoke() {
                return HelpfulSolutionView.q(this.a);
            }
        });
        this.llThanksForYouFeddback = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.r1
            public final Object invoke() {
                return HelpfulSolutionView.o(this.a);
            }
        });
        this.llTellSolvely = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.s1
            public final Object invoke() {
                return HelpfulSolutionView.n(this.a);
            }
        });
        j(context, attributeSet);
    }
}
