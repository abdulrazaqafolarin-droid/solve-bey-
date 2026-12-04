package com.mathsolvenow.panda.ui.detail;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.ViewModelProvider;
import com.bumptech.glide.Glide;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.base.BaseActivity;
import com.mathsolvenow.libbaseimpl.ext.NumberExtKt;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.app.util.MathJaxUtil;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.databinding.ActivitySolveyDetailBinding;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mathsolvenow.panda.ui.gift.FlashDealViewModel;
import com.mathsolvenow.panda.ui.view.SolutionFeedbackDialog;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveyDetailActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 32\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00013B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\u0005J\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\bH\u0014¢\u0006\u0004\b\r\u0010\u0005J\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u0005J!\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0005J/\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001b\u00102\u001a\u00020-8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101¨\u00064"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/SolveyDetailActivity;", "Lcom/mathsolvenow/libbaseimpl/base/BaseActivity;", "Lcom/mathsolvenow/panda/ui/detail/SolveyDetailViewModel;", "Lcom/mathsolvenow/panda/databinding/ActivitySolveyDetailBinding;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "initView", "(Landroid/os/Bundle;)V", "recordLog", "showSolutionbackDialog", "onResume", "showAD", "", "keyCode", "Landroid/view/KeyEvent;", "event", "", "onKeyDown", "(ILandroid/view/KeyEvent;)Z", "E", "Landroid/content/Context;", "context", "Landroid/widget/LinearLayout;", TtmlNode.TAG_LAYOUT, "", "", "dataList", "A", "(Landroid/content/Context;Landroid/widget/LinearLayout;Ljava/util/List;)V", "Landroid/widget/TextView;", "C", "(Landroid/content/Context;)Landroid/widget/TextView;", "Landroid/view/View;", "B", "(Landroid/content/Context;)Landroid/view/View;", "Lcom/mathsolvenow/panda/ui/gift/FlashDealViewModel;", "a", "Lcom/mathsolvenow/panda/ui/gift/FlashDealViewModel;", "flashDealViewModel", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "isRward", "Lcom/mathsolvenow/panda/ui/detail/HelpfulSolutionView;", "c", "Lkotlin/Lazy;", "getHelpfulSolutionView", "()Lcom/mathsolvenow/panda/ui/detail/HelpfulSolutionView;", "helpfulSolutionView", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SolveyDetailActivity extends BaseActivity<SolveyDetailViewModel, ActivitySolveyDetailBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public FlashDealViewModel flashDealViewModel;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int isRward = 1;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy helpfulSolutionView = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.a2
        public final Object invoke() {
            return SolveyDetailActivity.D(this.a);
        }
    });

    /* JADX INFO: compiled from: SolveyDetailActivity.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t¨\u0006\u000b"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/SolveyDetailActivity$Companion;", "", "<init>", "()V", "toSolveyDetailActivity", "", "context", "Landroid/content/Context;", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "", "from", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void toSolveyDetailActivity$default(Companion companion, Context context, String str, String str2, int i, Object obj) {
            if ((i & 4) != 0) {
                str2 = "history";
            }
            companion.toSolveyDetailActivity(context, str, str2);
        }

        public final void toSolveyDetailActivity(@NotNull Context context, @NotNull String questionId, @NotNull String from) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
            Intrinsics.checkNotNullParameter(from, "from");
            Intent intent = new Intent(context, (Class<?>) SolveyDetailActivity.class);
            intent.setFlags(268435456);
            intent.putExtra(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId);
            intent.putExtra("from", from);
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    public static final HelpfulSolutionView D(SolveyDetailActivity solveyDetailActivity) {
        return (HelpfulSolutionView) solveyDetailActivity.findViewById(R.id.view_helpful_solution);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit F(final SolveyDetailActivity solveyDetailActivity) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Boolean isMultipleMode = App.INSTANCE.getAppResolveDetailViewModelV2().getIsMultipleMode();
        if (isMultipleMode != null) {
            linkedHashMap.put(FirebaseEvent.QNumber, isMultipleMode.booleanValue() ? FirebaseEvent.Multiple : FirebaseEvent.Single);
        }
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Solving_PageEnter_nohelp_click, linkedHashMap);
        ((SolveyDetailViewModel) solveyDetailActivity.getMViewModel()).questionFeedback(((SolveyDetailViewModel) solveyDetailActivity.getMViewModel()).getQuestionId(), "0", new Function1() { // from class: com.mathsolvenow.panda.ui.detail.h2
            public final Object invoke(Object obj) {
                return SolveyDetailActivity.G(this.a, ((Boolean) obj).booleanValue());
            }
        });
        solveyDetailActivity.showSolutionbackDialog();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit G(SolveyDetailActivity solveyDetailActivity, boolean z) {
        solveyDetailActivity.getHelpfulSolutionView().questionNoFeedback();
        ((SolveyDetailViewModel) solveyDetailActivity.getMViewModel()).setFeedback("0", ((SolveyDetailViewModel) solveyDetailActivity.getMViewModel()).getQuestionId());
        solveyDetailActivity.getHelpfulSolutionView().hasFeedback("0");
        return Unit.INSTANCE;
    }

    public static final Unit H(SolveyDetailActivity solveyDetailActivity) {
        solveyDetailActivity.showSolutionbackDialog();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit I(final SolveyDetailActivity solveyDetailActivity) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Boolean isMultipleMode = App.INSTANCE.getAppResolveDetailViewModelV2().getIsMultipleMode();
        if (isMultipleMode != null) {
            linkedHashMap.put(FirebaseEvent.QNumber, isMultipleMode.booleanValue() ? FirebaseEvent.Multiple : FirebaseEvent.Single);
        }
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Solving_PageEnter_helpful_click, linkedHashMap);
        ((SolveyDetailViewModel) solveyDetailActivity.getMViewModel()).questionFeedback(((SolveyDetailViewModel) solveyDetailActivity.getMViewModel()).getQuestionId(), "1", new Function1() { // from class: com.mathsolvenow.panda.ui.detail.g2
            public final Object invoke(Object obj) {
                return SolveyDetailActivity.J(this.a, ((Boolean) obj).booleanValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit J(SolveyDetailActivity solveyDetailActivity, boolean z) {
        solveyDetailActivity.getHelpfulSolutionView().questionYesFeedback(solveyDetailActivity.isRward);
        ((SolveyDetailViewModel) solveyDetailActivity.getMViewModel()).setFeedback("1", ((SolveyDetailViewModel) solveyDetailActivity.getMViewModel()).getQuestionId());
        solveyDetailActivity.getHelpfulSolutionView().hasFeedback("1");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit K(SolveyDetailActivity solveyDetailActivity, SolvedProblem solvedProblem) {
        String imagePath = solvedProblem.getImagePath();
        if (imagePath != null) {
            Glide.with(solveyDetailActivity).load(new File(imagePath)).into(((ActivitySolveyDetailBinding) solveyDetailActivity.getMDatabind()).viewImage);
        }
        LinearLayout linearLayout = ((ActivitySolveyDetailBinding) solveyDetailActivity.getMDatabind()).lySteps;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "lySteps");
        solveyDetailActivity.A(solveyDetailActivity, linearLayout, solvedProblem.getAnswer());
        solveyDetailActivity.getHelpfulSolutionView().hasFeedback(solvedProblem.getFeedback());
        return Unit.INSTANCE;
    }

    public static final void L(SolveyDetailActivity solveyDetailActivity, View view) {
        solveyDetailActivity.showAD();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit M(final SolveyDetailActivity solveyDetailActivity, SolutionFeedbackDialog solutionFeedbackDialog, String str, List list) {
        Intrinsics.checkNotNullParameter(str, "feedback");
        Intrinsics.checkNotNullParameter(list, "selectedTags");
        ((SolveyDetailViewModel) solveyDetailActivity.getMViewModel()).feedback((SolvedProblem) ((SolveyDetailViewModel) solveyDetailActivity.getMViewModel()).getSolvedProblem().getValue(), list, str, null, new Function0() { // from class: com.mathsolvenow.panda.ui.detail.c2
            public final Object invoke() {
                return SolveyDetailActivity.N(this.a);
            }
        });
        solutionFeedbackDialog.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit N(SolveyDetailActivity solveyDetailActivity) {
        ((SolveyDetailViewModel) solveyDetailActivity.getMViewModel()).setFeedback(MBridgeConstans.API_REUQEST_CATEGORY_APP, ((SolveyDetailViewModel) solveyDetailActivity.getMViewModel()).getQuestionId());
        solveyDetailActivity.getHelpfulSolutionView().hasFeedback(MBridgeConstans.API_REUQEST_CATEGORY_APP);
        CacheUtil.INSTANCE.setAlreadyFeedback(true);
        return Unit.INSTANCE;
    }

    public final void A(Context context, LinearLayout layout, List<String> dataList) {
        if (dataList != null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            int i = 0;
            for (String str : dataList) {
                int i2 = i + 1;
                View viewInflate = layoutInflaterFrom.inflate(R.layout.solvey_detail_item, (ViewGroup) layout, false);
                WebView webView = (WebView) viewInflate.findViewById(R.id.webview);
                RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(R.id.rl_index);
                if (i == dataList.size() - 1) {
                    viewInflate.findViewById(R.id.v_line).setVisibility(4);
                    relativeLayout.addView(B(context));
                } else {
                    viewInflate.findViewById(R.id.v_line).setVisibility(0);
                    TextView textViewC = C(context);
                    textViewC.setText(String.valueOf(i2));
                    relativeLayout.addView(textViewC);
                }
                MathJaxUtil mathJaxUtil = MathJaxUtil.INSTANCE;
                Intrinsics.checkNotNull(webView);
                mathJaxUtil.loadHtmlToWebView(webView, context, str);
                layout.addView(viewInflate);
                i = i2;
            }
        }
    }

    public final View B(Context context) {
        View view = new View(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(NumberExtKt.getDp(10), -1);
        layoutParams.addRule(14, -1);
        layoutParams.topMargin = NumberExtKt.getDp(20);
        layoutParams.bottomMargin = NumberExtKt.getDp(20);
        view.setLayoutParams(layoutParams);
        view.setBackgroundColor(Color.parseColor("#007AFF"));
        return view;
    }

    public final TextView C(Context context) {
        TextView textView = new TextView(context);
        textView.setTextColor(Color.parseColor("#111111"));
        textView.setTextSize(12.0f);
        textView.setGravity(17);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(NumberExtKt.getDp(20), NumberExtKt.getDp(20));
        layoutParams.addRule(14, -1);
        layoutParams.topMargin = NumberExtKt.getDp(28);
        textView.setLayoutParams(layoutParams);
        textView.setBackgroundResource(R.drawable.circle_c111111_shape);
        return textView;
    }

    public final void E() {
        getHelpfulSolutionView().setOnYesButtonClick(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.d2
            public final Object invoke() {
                return SolveyDetailActivity.I(this.a);
            }
        });
        getHelpfulSolutionView().setOnNoButtonClick(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.e2
            public final Object invoke() {
                return SolveyDetailActivity.F(this.a);
            }
        });
        getHelpfulSolutionView().setLlTellSolvelyClick(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.f2
            public final Object invoke() {
                return SolveyDetailActivity.H(this.a);
            }
        });
    }

    @NotNull
    public final HelpfulSolutionView getHelpfulSolutionView() {
        Object value = this.helpfulSolutionView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (HelpfulSolutionView) value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void initView(@Nullable Bundle savedInstanceState) {
        this.flashDealViewModel = (FlashDealViewModel) new ViewModelProvider(this).get(FlashDealViewModel.class);
        SolveyDetailViewModel solveyDetailViewModel = (SolveyDetailViewModel) getMViewModel();
        String stringExtra = getIntent().getStringExtra(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        if (stringExtra == null) {
            finish();
            return;
        }
        solveyDetailViewModel.setQuestionId(stringExtra);
        SolveyDetailViewModel solveyDetailViewModel2 = (SolveyDetailViewModel) getMViewModel();
        String stringExtra2 = getIntent().getStringExtra("from");
        if (stringExtra2 == null) {
            stringExtra2 = "ocr";
        }
        solveyDetailViewModel2.setFrom(stringExtra2);
        ((SolveyDetailViewModel) getMViewModel()).getSolveProblemByQuestionId();
        ((SolveyDetailViewModel) getMViewModel()).readProblem(((SolveyDetailViewModel) getMViewModel()).getQuestionId());
        E();
        ((SolveyDetailViewModel) getMViewModel()).getSolvedProblem().observe(this, new SolveyDetailActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.detail.y1
            public final Object invoke(Object obj) {
                return SolveyDetailActivity.K(this.a, (SolvedProblem) obj);
            }
        }));
        ((ActivitySolveyDetailBinding) getMDatabind()).btnBack.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.z1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SolveyDetailActivity.L(this.a, view);
            }
        });
        recordLog();
    }

    public boolean onKeyDown(int keyCode, @Nullable KeyEvent event) {
        LogUtils.INSTANCE.debugInfo("solveyDetailActivity onKeyDown keyCode:" + keyCode);
        if (keyCode == 4) {
            showAD();
        }
        return super.onKeyDown(keyCode, event);
    }

    public void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void recordLog() {
        CacheUtil cacheUtil = CacheUtil.INSTANCE;
        if (cacheUtil.isFirstInSolveyDetail()) {
            FirebaseLogger.INSTANCE.logEvent("Solve_Solving_FirstPageEnter");
        }
        cacheUtil.recordInSolveyDetail();
        cacheUtil.recordUniqueSolveyDetail(((SolveyDetailViewModel) getMViewModel()).getQuestionId());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Boolean isMultipleMode = App.INSTANCE.getAppResolveDetailViewModelV2().getIsMultipleMode();
        if (isMultipleMode != null) {
            linkedHashMap.put(FirebaseEvent.QNumber, isMultipleMode.booleanValue() ? FirebaseEvent.Multiple : FirebaseEvent.Single);
        }
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Solving_PageEnter, linkedHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showAD() {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showSolutionbackDialog() {
        final SolutionFeedbackDialog solutionFeedbackDialog = new SolutionFeedbackDialog(this);
        solutionFeedbackDialog.show(new Function2() { // from class: com.mathsolvenow.panda.ui.detail.b2
            public final Object invoke(Object obj, Object obj2) {
                return SolveyDetailActivity.M(this.a, solutionFeedbackDialog, (String) obj, (List) obj2);
            }
        });
    }
}
