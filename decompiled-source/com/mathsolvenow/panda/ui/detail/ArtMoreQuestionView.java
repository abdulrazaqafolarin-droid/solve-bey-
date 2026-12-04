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
import com.blankj.utilcode.util.StringUtils;
import com.mathsolvenow.libbaseimpl.ext.NumberExtKt;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.data.model.bean.ArtMisExplanations;
import com.mathsolvenow.panda.data.model.bean.ArtMoreExplanations;
import com.mathsolvenow.panda.data.model.bean.ArtMoreSelectAnswerInfo;
import com.mathsolvenow.panda.data.model.bean.ArtMoreSelectQuestions;
import com.mathsolvenow.panda.databinding.LayoutArtMoreQuestionBinding;
import com.mathsolvenow.panda.ui.view.SecondLineIndentSpan;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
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

/* JADX INFO: compiled from: ArtMoreQuestionView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u000eJ\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/ArtMoreQuestionView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/mathsolvenow/panda/data/model/bean/ArtMoreSelectAnswerInfo;", "answerInfo", "", "setData", "(Lcom/mathsolvenow/panda/data/model/bean/ArtMoreSelectAnswerInfo;)V", "Lcom/mathsolvenow/panda/ui/detail/ReAnswerConfig;", "config", "setupReAnswer", "(Lcom/mathsolvenow/panda/ui/detail/ReAnswerConfig;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "Lcom/mathsolvenow/panda/data/model/bean/ArtMoreExplanations;", "question", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/mathsolvenow/panda/data/model/bean/ArtMoreExplanations;)V", "Landroid/widget/LinearLayout;", "layoutMisException", "Lcom/mathsolvenow/panda/data/model/bean/ArtMisExplanations;", "info", "Landroid/view/View;", "c", "(Landroid/widget/LinearLayout;Lcom/mathsolvenow/panda/data/model/bean/ArtMisExplanations;)Landroid/view/View;", "Lcom/mathsolvenow/panda/databinding/LayoutArtMoreQuestionBinding;", "a", "Lkotlin/Lazy;", "getMBinding", "()Lcom/mathsolvenow/panda/databinding/LayoutArtMoreQuestionBinding;", "mBinding", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nArtMoreQuestionView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArtMoreQuestionView.kt\ncom/mathsolvenow/panda/ui/detail/ArtMoreQuestionView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,265:1\n1869#2,2:266\n1869#2:268\n1870#2:270\n1869#2,2:271\n1878#2,3:273\n1#3:269\n*S KotlinDebug\n*F\n+ 1 ArtMoreQuestionView.kt\ncom/mathsolvenow/panda/ui/detail/ArtMoreQuestionView\n*L\n58#1:266,2\n95#1:268\n95#1:270\n107#1:271,2\n168#1:273,3\n*E\n"})
public final class ArtMoreQuestionView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy mBinding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ArtMoreQuestionView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final LayoutArtMoreQuestionBinding f(Context context, ArtMoreQuestionView artMoreQuestionView) {
        return LayoutArtMoreQuestionBinding.inflate(LayoutInflater.from(context), artMoreQuestionView, true);
    }

    private final LayoutArtMoreQuestionBinding getMBinding() {
        return (LayoutArtMoreQuestionBinding) this.mBinding.getValue();
    }

    @SuppressLint({"SetTextI18n"})
    public final void b(ArtMoreExplanations question) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.item_art_more_question_have_mis_explanation, (ViewGroup) getMBinding().layoutQuestion, false);
        String string = StringUtils.getString(R.string.question);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String upperCase = string.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        ((TextView) viewInflate.findViewById(R.id.tvArtQuestionTitle)).setText(upperCase + " " + question.getNumber());
        ((TextView) viewInflate.findViewById(R.id.tvArtQuestionAnswerTitle)).setText(StringUtils.getString(R.string.right_answer) + ":");
        StringBuilder sb = new StringBuilder();
        List<String> answer = question.getAnswer();
        if (answer != null && !answer.isEmpty()) {
            int size = question.getAnswer().size();
            for (int i = 0; i < size; i++) {
                sb.append(question.getAnswer().get(i));
                if (i != question.getAnswer().size() - 1) {
                    sb.append("\n");
                }
            }
            if (StringsKt.endsWith$default(sb, "\n", false, 2, (Object) null)) {
                sb.deleteCharAt(sb.length() - 1);
            }
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.tvArtQuestionAnswerContent);
        SpannableString spannableString = new SpannableString(sb);
        spannableString.setSpan(new SecondLineIndentSpan(0, 1, null), 0, sb.length(), 17);
        textView.setText(spannableString);
        ((TextView) viewInflate.findViewById(R.id.tvArtQuestionExplanationContent)).setText(question.getExplanation());
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.layoutMisException);
        linearLayout.setVisibility(0);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.tvArtMisExceptionAnswerTitle);
        textView2.setText(StringUtils.getString(R.string.wrong_answer) + ":");
        List<ArtMisExplanations> misexplanations = question.getMisexplanations();
        if (misexplanations == null || misexplanations.isEmpty()) {
            textView2.setVisibility(8);
        }
        List<ArtMisExplanations> misexplanations2 = question.getMisexplanations();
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
        getMBinding().layoutQuestion.addView(viewInflate);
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

    public final void d(ArtMoreSelectAnswerInfo answerInfo) {
        List<ArtMoreSelectQuestions> questions = answerInfo.getQuestions();
        if (questions != null) {
            for (ArtMoreSelectQuestions artMoreSelectQuestions : questions) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.item_art_more_question, (ViewGroup) getMBinding().layoutFN, false);
                viewInflate.findViewById(R.id.tvArtQuestionNumber).setText(StringUtils.getString(R.string.q_text) + artMoreSelectQuestions.getNumber());
                StringBuilder sb = new StringBuilder();
                List<String> answer = artMoreSelectQuestions.getAnswer();
                if ((answer != null ? CollectionsKt.getIndices(answer) : null) != null) {
                    int size = artMoreSelectQuestions.getAnswer().size();
                    for (int i = 0; i < size; i++) {
                        sb.append(artMoreSelectQuestions.getAnswer().get(i));
                        if (i != artMoreSelectQuestions.getAnswer().size() - 1) {
                            sb.append("\n");
                        }
                    }
                }
                TextView textView = (TextView) viewInflate.findViewById(R.id.tvQuestion);
                SpannableString spannableString = new SpannableString(sb);
                spannableString.setSpan(new SecondLineIndentSpan(0, 1, null), 0, sb.length(), 17);
                textView.setText(spannableString);
                getMBinding().layoutFN.addView(viewInflate);
            }
        }
    }

    public final void e(ArtMoreSelectAnswerInfo answerInfo) {
        List<ArtMisExplanations> misexplanations = answerInfo.getMisexplanations();
        if (misexplanations != null) {
            for (ArtMisExplanations artMisExplanations : misexplanations) {
                List<ArtMoreExplanations> explanations = answerInfo.getExplanations();
                ArtMoreExplanations artMoreExplanations = null;
                Object obj = null;
                if (explanations != null) {
                    for (Object obj2 : explanations) {
                        if (Intrinsics.areEqual(((ArtMoreExplanations) obj2).getNumber(), artMisExplanations.getNumber())) {
                            obj = obj2;
                            break;
                        }
                    }
                    artMoreExplanations = (ArtMoreExplanations) obj;
                }
                if (artMoreExplanations != null) {
                    if (artMoreExplanations.getMisexplanations() == null) {
                        artMoreExplanations.setMisexplanations(new ArrayList());
                    }
                    List<ArtMisExplanations> misexplanations2 = artMoreExplanations.getMisexplanations();
                    if (misexplanations2 != null) {
                        misexplanations2.add(artMisExplanations);
                    }
                }
            }
        }
        List<ArtMoreExplanations> explanations2 = answerInfo.getExplanations();
        if (explanations2 != null) {
            Iterator<T> it = explanations2.iterator();
            while (it.hasNext()) {
                b((ArtMoreExplanations) it.next());
            }
        }
    }

    public final void setData(@NotNull ArtMoreSelectAnswerInfo answerInfo) {
        Intrinsics.checkNotNullParameter(answerInfo, "answerInfo");
        AppCompatTextView appCompatTextView = getMBinding().tvArtMoreFN;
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
    public ArtMoreQuestionView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ArtMoreQuestionView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ArtMoreQuestionView(@NotNull final Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mBinding = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.i1
            public final Object invoke() {
                return ArtMoreQuestionView.f(context, this);
            }
        });
    }
}
