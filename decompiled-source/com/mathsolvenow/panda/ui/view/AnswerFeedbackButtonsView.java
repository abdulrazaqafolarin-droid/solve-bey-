package com.mathsolvenow.panda.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.panda.data.model.bean.MoreAIType;
import com.mathsolvenow.panda.databinding.ViewAnswerFeedbackButtonsBinding;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AnswerFeedbackButtonsView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R*\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR*\u0010 \u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR*\u0010#\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0017\u001a\u0004\b!\u0010\u0019\"\u0004\b\"\u0010\u001b¨\u0006$"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/AnswerFeedbackButtonsView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "modelId", "", "updateButtonVisibility", "(Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()V", "Lcom/mathsolvenow/panda/databinding/ViewAnswerFeedbackButtonsBinding;", "a", "Lcom/mathsolvenow/panda/databinding/ViewAnswerFeedbackButtonsBinding;", "binding", "Lkotlin/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function0;", "getOnReAnswerClick", "()Lkotlin/jvm/functions/Function0;", "setOnReAnswerClick", "(Lkotlin/jvm/functions/Function0;)V", "onReAnswerClick", "c", "getOnMoreDetailedClick", "setOnMoreDetailedClick", "onMoreDetailedClick", "getOnMoreConciseClick", "setOnMoreConciseClick", "onMoreConciseClick", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnswerFeedbackButtonsView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ViewAnswerFeedbackButtonsBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onReAnswerClick;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onMoreDetailedClick;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onMoreConciseClick;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnswerFeedbackButtonsView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final Unit e(AnswerFeedbackButtonsView answerFeedbackButtonsView, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        Function0<Unit> function0 = answerFeedbackButtonsView.onReAnswerClick;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Unit f(AnswerFeedbackButtonsView answerFeedbackButtonsView, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        Function0<Unit> function0 = answerFeedbackButtonsView.onMoreDetailedClick;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Unit g(AnswerFeedbackButtonsView answerFeedbackButtonsView, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        Function0<Unit> function0 = answerFeedbackButtonsView.onMoreConciseClick;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public final void d() {
        ShapeLinearLayout shapeLinearLayout = this.binding.btnReAnswer;
        Intrinsics.checkNotNullExpressionValue(shapeLinearLayout, "btnReAnswer");
        ViewExtKt.clickNoRepeat$default(shapeLinearLayout, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.view.a
            public final Object invoke(Object obj) {
                return AnswerFeedbackButtonsView.e(this.a, (View) obj);
            }
        }, 1, null);
        ShapeConstraintLayout shapeConstraintLayout = this.binding.btnMoreDetailed;
        Intrinsics.checkNotNullExpressionValue(shapeConstraintLayout, "btnMoreDetailed");
        ViewExtKt.clickNoRepeat$default(shapeConstraintLayout, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.view.b
            public final Object invoke(Object obj) {
                return AnswerFeedbackButtonsView.f(this.a, (View) obj);
            }
        }, 1, null);
        ShapeConstraintLayout shapeConstraintLayout2 = this.binding.btnMoreConcise;
        Intrinsics.checkNotNullExpressionValue(shapeConstraintLayout2, "btnMoreConcise");
        ViewExtKt.clickNoRepeat$default(shapeConstraintLayout2, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.view.c
            public final Object invoke(Object obj) {
                return AnswerFeedbackButtonsView.g(this.a, (View) obj);
            }
        }, 1, null);
    }

    @Nullable
    public final Function0<Unit> getOnMoreConciseClick() {
        return this.onMoreConciseClick;
    }

    @Nullable
    public final Function0<Unit> getOnMoreDetailedClick() {
        return this.onMoreDetailedClick;
    }

    @Nullable
    public final Function0<Unit> getOnReAnswerClick() {
        return this.onReAnswerClick;
    }

    public final void setOnMoreConciseClick(@Nullable Function0<Unit> function0) {
        this.onMoreConciseClick = function0;
    }

    public final void setOnMoreDetailedClick(@Nullable Function0<Unit> function0) {
        this.onMoreDetailedClick = function0;
    }

    public final void setOnReAnswerClick(@Nullable Function0<Unit> function0) {
        this.onReAnswerClick = function0;
    }

    public final void updateButtonVisibility(@NotNull String modelId) {
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        this.binding.btnReAnswer.setVisibility(Intrinsics.areEqual(modelId, MoreAIType.Solvely.getValue()) ? 0 : 8);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnswerFeedbackButtonsView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ AnswerFeedbackButtonsView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnswerFeedbackButtonsView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewAnswerFeedbackButtonsBinding viewAnswerFeedbackButtonsBindingInflate = ViewAnswerFeedbackButtonsBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewAnswerFeedbackButtonsBindingInflate, "inflate(...)");
        this.binding = viewAnswerFeedbackButtonsBindingInflate;
        d();
    }
}
