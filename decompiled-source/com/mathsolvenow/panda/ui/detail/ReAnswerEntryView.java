package com.mathsolvenow.panda.ui.detail;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.blankj.utilcode.util.StringUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.util.AppearanceManager;
import com.mathsolvenow.panda.databinding.ViewReanswerEntryBinding;
import com.mathsolvenow.panda.ui.dialog.ReAnswerBottomSheetDialog;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mathsolvenow.panda.ui.dialog.SubmitListener;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ReAnswerEntryView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010$R\u001e\u0010*\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010,¨\u00060"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/ReAnswerEntryView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/mathsolvenow/panda/ui/detail/ReAnswerConfig;", "config", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "", "bind", "(Lcom/mathsolvenow/panda/ui/detail/ReAnswerConfig;Landroidx/lifecycle/LifecycleOwner;)V", "", "eventVisible", "updateVisibilityWithEvent", "(Z)V", "e", "()V", "Lcom/mathsolvenow/panda/databinding/ViewReanswerEntryBinding;", "a", "Lcom/mathsolvenow/panda/databinding/ViewReanswerEntryBinding;", "binding", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "c", "answerId", "Landroidx/fragment/app/FragmentActivity;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/fragment/app/FragmentActivity;", "host", "Lcom/mathsolvenow/panda/ui/dialog/SubmitListener;", "Lcom/mathsolvenow/panda/ui/dialog/SubmitListener;", "submitListener", "Lkotlin/Function0;", "", "f", "Lkotlin/jvm/functions/Function0;", "attemptsProvider", "g", "Z", "inExp", "h", "isLegacyData", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReAnswerEntryView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReAnswerEntryView.kt\ncom/mathsolvenow/panda/ui/detail/ReAnswerEntryView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,108:1\n256#2,2:109\n256#2,2:111\n*S KotlinDebug\n*F\n+ 1 ReAnswerEntryView.kt\ncom/mathsolvenow/panda/ui/detail/ReAnswerEntryView\n*L\n92#1:109,2\n97#1:111,2\n*E\n"})
public final class ReAnswerEntryView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ViewReanswerEntryBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public String questionId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public String answerId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public FragmentActivity host;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public SubmitListener submitListener;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public Function0<Integer> attemptsProvider;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final boolean inExp;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean isLegacyData;

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public ReAnswerEntryView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static /* synthetic */ void bind$default(ReAnswerEntryView reAnswerEntryView, ReAnswerConfig reAnswerConfig, LifecycleOwner lifecycleOwner, int i, Object obj) {
        if ((i & 2) != 0) {
            lifecycleOwner = null;
        }
        reAnswerEntryView.bind(reAnswerConfig, lifecycleOwner);
    }

    public static final Unit c(ReAnswerEntryView reAnswerEntryView, Context context, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        FragmentActivity fragmentActivity = reAnswerEntryView.host;
        if (fragmentActivity == null) {
            return Unit.INSTANCE;
        }
        Function0<Integer> function0 = reAnswerEntryView.attemptsProvider;
        if ((function0 != null ? ((Number) function0.invoke()).intValue() : 1) < 3) {
            ReAnswerBottomSheetDialog.INSTANCE.show(fragmentActivity, reAnswerEntryView.questionId, reAnswerEntryView.answerId, 0, (96 & 16) != 0 ? null : reAnswerEntryView.submitListener, (96 & 32) != 0 ? null : null, (96 & 64) != 0 ? null : null);
            return Unit.INSTANCE;
        }
        ToastUtils toastUtils = new ToastUtils();
        toastUtils.setGravity(17, -1, -1);
        if (AppearanceManager.INSTANCE.isDarkMode(context)) {
            toastUtils.setMode("light");
        } else {
            toastUtils.setMode("dark");
        }
        toastUtils.show(StringUtils.getString(R.string.max_2_regenerations_per_question), new Object[0]);
        return Unit.INSTANCE;
    }

    public static final void d(ReAnswerEntryView reAnswerEntryView, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        reAnswerEntryView.updateVisibilityWithEvent(bool.booleanValue());
    }

    public final void bind(@NotNull ReAnswerConfig config, @Nullable LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.host = config.getHost();
        this.questionId = config.getQuestionId();
        this.answerId = config.getAnswerId();
        this.submitListener = config.getSubmitListener();
        this.attemptsProvider = config.getGetAttemptsCount();
        this.isLegacyData = config.isLegacyData();
        e();
        if (lifecycleOwner != null) {
            LiveEventBus.get(SolveyStreamDetailActivityV2.EVENT_HIDE_RE_ANSWER, Boolean.TYPE).observe(lifecycleOwner, new Observer() { // from class: com.mathsolvenow.panda.ui.detail.w1
                public final void onChanged(Object obj) {
                    ReAnswerEntryView.d(this.a, (Boolean) obj);
                }
            });
        }
    }

    public final void e() {
        setVisibility(this.inExp && !this.isLegacyData ? 0 : 8);
    }

    public final void updateVisibilityWithEvent(boolean eventVisible) {
        setVisibility(this.inExp && !this.isLegacyData && eventVisible ? 0 : 8);
    }

    public /* synthetic */ ReAnswerEntryView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ReAnswerEntryView(@NotNull final Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewReanswerEntryBinding viewReanswerEntryBindingInflate = ViewReanswerEntryBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewReanswerEntryBindingInflate, "inflate(...)");
        this.binding = viewReanswerEntryBindingInflate;
        this.questionId = "";
        this.answerId = "";
        this.inExp = true;
        setClickable(true);
        setFocusable(true);
        e();
        ConstraintLayout constraintLayout = viewReanswerEntryBindingInflate.layoutReAnswer;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "layoutReAnswer");
        ViewExtKt.clickNoRepeat$default(constraintLayout, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.x1
            public final Object invoke(Object obj) {
                return ReAnswerEntryView.c(this.a, context, (View) obj);
            }
        }, 1, null);
    }
}
