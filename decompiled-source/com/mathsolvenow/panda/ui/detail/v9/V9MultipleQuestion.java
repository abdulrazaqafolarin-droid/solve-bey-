package com.mathsolvenow.panda.ui.detail.v9;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveDetailV9Event.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/V9MultipleQuestion;", "", V9EventType.ContentSection.QUESTION_TYPE, "", "number", "options", "", "Lcom/mathsolvenow/panda/ui/detail/v9/V9Option;", "answer", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getQuestionType", "()Ljava/lang/String;", "getNumber", "getOptions", "()Ljava/util/List;", "getAnswer", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class V9MultipleQuestion {

    @Nullable
    private final List<String> answer;

    @Nullable
    private final String number;

    @Nullable
    private final List<V9Option> options;

    @Nullable
    private final String questionType;

    public V9MultipleQuestion(@Nullable String str, @Nullable String str2, @Nullable List<V9Option> list, @Nullable List<String> list2) {
        this.questionType = str;
        this.number = str2;
        this.options = list;
        this.answer = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ V9MultipleQuestion copy$default(V9MultipleQuestion v9MultipleQuestion, String str, String str2, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = v9MultipleQuestion.questionType;
        }
        if ((i & 2) != 0) {
            str2 = v9MultipleQuestion.number;
        }
        if ((i & 4) != 0) {
            list = v9MultipleQuestion.options;
        }
        if ((i & 8) != 0) {
            list2 = v9MultipleQuestion.answer;
        }
        return v9MultipleQuestion.copy(str, str2, list, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQuestionType() {
        return this.questionType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNumber() {
        return this.number;
    }

    @Nullable
    public final List<V9Option> component3() {
        return this.options;
    }

    @Nullable
    public final List<String> component4() {
        return this.answer;
    }

    @NotNull
    public final V9MultipleQuestion copy(@Nullable String questionType, @Nullable String number, @Nullable List<V9Option> options, @Nullable List<String> answer) {
        return new V9MultipleQuestion(questionType, number, options, answer);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V9MultipleQuestion)) {
            return false;
        }
        V9MultipleQuestion v9MultipleQuestion = (V9MultipleQuestion) other;
        return Intrinsics.areEqual(this.questionType, v9MultipleQuestion.questionType) && Intrinsics.areEqual(this.number, v9MultipleQuestion.number) && Intrinsics.areEqual(this.options, v9MultipleQuestion.options) && Intrinsics.areEqual(this.answer, v9MultipleQuestion.answer);
    }

    @Nullable
    public final List<String> getAnswer() {
        return this.answer;
    }

    @Nullable
    public final String getNumber() {
        return this.number;
    }

    @Nullable
    public final List<V9Option> getOptions() {
        return this.options;
    }

    @Nullable
    public final String getQuestionType() {
        return this.questionType;
    }

    public int hashCode() {
        String str = this.questionType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.number;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<V9Option> list = this.options;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.answer;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "V9MultipleQuestion(questionType=" + this.questionType + ", number=" + this.number + ", options=" + this.options + ", answer=" + this.answer + ")";
    }
}
