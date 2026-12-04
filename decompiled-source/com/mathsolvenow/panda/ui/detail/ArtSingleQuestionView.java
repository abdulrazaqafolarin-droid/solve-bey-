package com.mathsolvenow.panda.ui.detail;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.LifecycleOwner;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.StringUtils;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.libbaseimpl.ext.NumberExtKt;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.data.model.bean.ArtMisExplanations;
import com.mathsolvenow.panda.data.model.bean.ArtSingleOptionType;
import com.mathsolvenow.panda.data.model.bean.ArtSingleOptions;
import com.mathsolvenow.panda.data.model.bean.ArtSingleSelectAnswerInfo;
import com.mathsolvenow.panda.databinding.LayoutArtSingleQuestionBinding;
import com.mathsolvenow.panda.ui.view.SecondLineIndentSpan;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ArtSingleQuestionView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0015\u0010\u0012J#\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/ArtSingleQuestionView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/mathsolvenow/panda/ui/detail/ReAnswerConfig;", "config", "", "setupReAnswer", "(Lcom/mathsolvenow/panda/ui/detail/ReAnswerConfig;)V", "Lcom/mathsolvenow/panda/data/model/bean/ArtSingleSelectAnswerInfo;", "answerInfo", "setData", "(Lcom/mathsolvenow/panda/data/model/bean/ArtSingleSelectAnswerInfo;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/widget/LinearLayout;", "layoutMisException", "Lcom/mathsolvenow/panda/data/model/bean/ArtMisExplanations;", "info", "Landroid/view/View;", "c", "(Landroid/widget/LinearLayout;Lcom/mathsolvenow/panda/data/model/bean/ArtMisExplanations;)Landroid/view/View;", "Lcom/mathsolvenow/panda/databinding/LayoutArtSingleQuestionBinding;", "a", "Lkotlin/Lazy;", "getMBinding", "()Lcom/mathsolvenow/panda/databinding/LayoutArtSingleQuestionBinding;", "mBinding", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nArtSingleQuestionView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArtSingleQuestionView.kt\ncom/mathsolvenow/panda/ui/detail/ArtSingleQuestionView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,197:1\n1869#2,2:198\n1878#2,3:200\n*S KotlinDebug\n*F\n+ 1 ArtSingleQuestionView.kt\ncom/mathsolvenow/panda/ui/detail/ArtSingleQuestionView\n*L\n59#1:198,2\n144#1:200,3\n*E\n"})
public final class ArtSingleQuestionView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy mBinding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ArtSingleQuestionView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final LayoutArtSingleQuestionBinding f(Context context, ArtSingleQuestionView artSingleQuestionView) {
        return LayoutArtSingleQuestionBinding.inflate(LayoutInflater.from(context), artSingleQuestionView, true);
    }

    private final LayoutArtSingleQuestionBinding getMBinding() {
        return (LayoutArtSingleQuestionBinding) this.mBinding.getValue();
    }

    @SuppressLint({"SetTextI18n"})
    public final void b(ArtSingleSelectAnswerInfo answerInfo) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.item_art_single_have_mis_explanation, (ViewGroup) getMBinding().layoutException, false);
        ((TextView) viewInflate.findViewById(R.id.tvArtSingleAnswerTitle)).setText(StringUtils.getString(R.string.right_answer) + ":");
        StringBuilder sb = new StringBuilder();
        List<ArtSingleOptions> options = answerInfo.getOptions();
        if (options != null && !options.isEmpty()) {
            int size = answerInfo.getOptions().size();
            for (int i = 0; i < size; i++) {
                ArtSingleOptions artSingleOptions = answerInfo.getOptions().get(i);
                if (Intrinsics.areEqual(artSingleOptions.isCorrect(), ArtSingleOptionType.YES.getValue())) {
                    sb.append(artSingleOptions.getLabel());
                    sb.append(".");
                    sb.append(artSingleOptions.getText());
                    sb.append("\n");
                }
            }
            if (StringsKt.endsWith$default(sb, "\n", false, 2, (Object) null)) {
                sb.deleteCharAt(sb.length() - 1);
            }
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.tvArtSingleAnswerContent);
        SpannableString spannableString = new SpannableString(sb);
        spannableString.setSpan(new SecondLineIndentSpan(0, 1, null), 0, sb.length(), 17);
        textView.setText(spannableString);
        ((TextView) viewInflate.findViewById(R.id.tvArtSingleExplanationContent)).setText(answerInfo.getExplanation());
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.tvArtMisExceptionAnswerTitle);
        textView2.setText(StringUtils.getString(R.string.wrong_answer) + ":");
        List<ArtMisExplanations> misexplanations = answerInfo.getMisexplanations();
        if (misexplanations == null || misexplanations.isEmpty()) {
            textView2.setVisibility(8);
        }
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.layoutArtMisExplanation);
        List<ArtMisExplanations> misexplanations2 = answerInfo.getMisexplanations();
        if (misexplanations2 != null) {
            int i2 = 0;
            for (Object obj : misexplanations2) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                View viewC = c(linearLayout, (ArtMisExplanations) obj);
                if (viewC != null) {
                    ViewGroup.LayoutParams layoutParams = viewC.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.topMargin = i2 == 0 ? 0 : NumberExtKt.getDp(16);
                    viewC.setLayoutParams(marginLayoutParams);
                }
                i2 = i3;
            }
        }
        getMBinding().layoutException.addView(viewInflate);
    }

    @SuppressLint({"SetTextI18n"})
    public final View c(LinearLayout layoutMisException, ArtMisExplanations info) {
        if (layoutMisException == null) {
            return null;
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.item_art_more_mis_exception, (ViewGroup) layoutMisException, false);
        StringBuilder sb = new StringBuilder();
        List<String> answer = info.getAnswer();
        if (answer != null && !answer.isEmpty()) {
            int size = info.getAnswer().size();
            for (int i = 0; i < size; i++) {
                sb.append(info.getAnswer().get(i));
                if (i != info.getAnswer().size() - 1) {
                    sb.append("\n");
                }
            }
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.tvArtMisExceptionAnswerContent);
        SpannableString spannableString = new SpannableString(sb);
        spannableString.setSpan(new SecondLineIndentSpan(0, 1, null), 0, sb.length(), 17);
        textView.setText(spannableString);
        ((TextView) viewInflate.findViewById(R.id.tvArtMisExplanationContent)).setText(info.getMisexplanation());
        layoutMisException.addView(viewInflate);
        return viewInflate;
    }

    public final void d(ArtSingleSelectAnswerInfo answerInfo) {
        List<ArtSingleOptions> options = answerInfo.getOptions();
        if (options != null) {
            for (ArtSingleOptions artSingleOptions : options) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.item_art_question, (ViewGroup) getMBinding().layoutFN, false);
                String strValueOf = String.valueOf(artSingleOptions.getLabel());
                ShapeTextView shapeTextViewFindViewById = viewInflate.findViewById(R.id.tvArtQuestionNumber);
                shapeTextViewFindViewById.setText(strValueOf);
                TextView textView = (TextView) viewInflate.findViewById(R.id.tvQuestion);
                textView.setText(artSingleOptions.getText());
                int color = ColorUtils.getColor(2131100630);
                if (Intrinsics.areEqual(artSingleOptions.isCorrect(), ArtSingleOptionType.YES.getValue())) {
                    shapeTextViewFindViewById.setTextColor(ColorUtils.getColor(2131100715));
                    shapeTextViewFindViewById.getShapeDrawableBuilder().setSolidColor(color);
                    shapeTextViewFindViewById.getShapeDrawableBuilder().intoBackground();
                    textView.setTextColor(color);
                }
                getMBinding().layoutFN.addView(viewInflate);
            }
        }
    }

    public final void e(ArtSingleSelectAnswerInfo answerInfo) {
        AppCompatTextView appCompatTextView = getMBinding().tvSingleExplanationTitle;
        String string = StringUtils.getString(R.string.explanation);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String upperCase = string.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        appCompatTextView.setText(upperCase);
        b(answerInfo);
    }

    public final void setData(@NotNull ArtSingleSelectAnswerInfo answerInfo) {
        Intrinsics.checkNotNullParameter(answerInfo, "answerInfo");
        AppCompatTextView appCompatTextView = getMBinding().tvArtSingleFN;
        String string = StringUtils.getString(R.string.final_answer);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String upperCase = string.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        appCompatTextView.setText(upperCase);
        d(answerInfo);
        e(answerInfo);
    }

    public final void setupReAnswer(@NotNull ReAnswerConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        ReAnswerEntryView reAnswerEntryView = getMBinding().reAnswerEntry;
        Context context = getContext();
        reAnswerEntryView.bind(config, context instanceof LifecycleOwner ? (LifecycleOwner) context : null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ArtSingleQuestionView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ArtSingleQuestionView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ArtSingleQuestionView(@NotNull final Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mBinding = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.k1
            public final Object invoke() {
                return ArtSingleQuestionView.f(context, this);
            }
        });
    }
}
