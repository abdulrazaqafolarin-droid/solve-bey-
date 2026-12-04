package com.mathsolvenow.panda.data.model.bean;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveStreamInfo.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J5\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/Questions;", "Ljava/io/Serializable;", "question", "", "questionSteps", "", "Lcom/mathsolvenow/panda/data/model/bean/QuestionSteps;", "questionAnswer", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getQuestion", "()Ljava/lang/String;", "getQuestionSteps", "()Ljava/util/List;", "getQuestionAnswer", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Questions implements Serializable {

    @NotNull
    private final String question;

    @NotNull
    private final List<String> questionAnswer;

    @Nullable
    private final List<QuestionSteps> questionSteps;

    public Questions(@NotNull String str, @Nullable List<QuestionSteps> list, @NotNull List<String> list2) {
        Intrinsics.checkNotNullParameter(str, "question");
        Intrinsics.checkNotNullParameter(list2, "questionAnswer");
        this.question = str;
        this.questionSteps = list;
        this.questionAnswer = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Questions copy$default(Questions questions, String str, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = questions.question;
        }
        if ((i & 2) != 0) {
            list = questions.questionSteps;
        }
        if ((i & 4) != 0) {
            list2 = questions.questionAnswer;
        }
        return questions.copy(str, list, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQuestion() {
        return this.question;
    }

    @Nullable
    public final List<QuestionSteps> component2() {
        return this.questionSteps;
    }

    @NotNull
    public final List<String> component3() {
        return this.questionAnswer;
    }

    @NotNull
    public final Questions copy(@NotNull String question, @Nullable List<QuestionSteps> questionSteps, @NotNull List<String> questionAnswer) {
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(questionAnswer, "questionAnswer");
        return new Questions(question, questionSteps, questionAnswer);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Questions)) {
            return false;
        }
        Questions questions = (Questions) other;
        return Intrinsics.areEqual(this.question, questions.question) && Intrinsics.areEqual(this.questionSteps, questions.questionSteps) && Intrinsics.areEqual(this.questionAnswer, questions.questionAnswer);
    }

    @NotNull
    public final String getQuestion() {
        return this.question;
    }

    @NotNull
    public final List<String> getQuestionAnswer() {
        return this.questionAnswer;
    }

    @Nullable
    public final List<QuestionSteps> getQuestionSteps() {
        return this.questionSteps;
    }

    public int hashCode() {
        int iHashCode = this.question.hashCode() * 31;
        List<QuestionSteps> list = this.questionSteps;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.questionAnswer.hashCode();
    }

    @NotNull
    public String toString() {
        return "Questions(question=" + this.question + ", questionSteps=" + this.questionSteps + ", questionAnswer=" + this.questionAnswer + ")";
    }
}
