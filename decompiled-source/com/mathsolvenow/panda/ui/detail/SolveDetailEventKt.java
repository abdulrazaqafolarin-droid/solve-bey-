package com.mathsolvenow.panda.ui.detail;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveDetailEvent.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u001a*\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¨\u0006\t"}, d2 = {"getSolveQuestionType", "Lcom/mathsolvenow/panda/ui/detail/SolveQuestionType;", "realSubject", "Lcom/mathsolvenow/panda/ui/detail/RealSubject;", "questionCategory", "Lcom/mathsolvenow/panda/ui/detail/QuestionCategory;", "subType", "", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SolveDetailEventKt {
    @NotNull
    public static final SolveQuestionType getSolveQuestionType(@Nullable RealSubject realSubject, @Nullable QuestionCategory questionCategory, @Nullable List<String> list) {
        if (realSubject != RealSubject.HUMANITIES_AND_SOCIAL || !ArraysKt.contains(QuestionCategory.values(), questionCategory)) {
            return SolveQuestionType.NORMAL;
        }
        if (list == null || !list.contains(QuestionSubType.SMALL_QUESTIONS.getTypeName())) {
            return questionCategory == QuestionCategory.TRUE_FALSE ? SolveQuestionType.ART_TRUE_FALSE : SolveQuestionType.ART_SINGLE;
        }
        return SolveQuestionType.ART_MORE;
    }
}
