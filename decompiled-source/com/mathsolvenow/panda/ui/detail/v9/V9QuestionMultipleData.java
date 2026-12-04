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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0003J?\u0010\u0012\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionMultipleData;", "", "questions", "", "Lcom/mathsolvenow/panda/ui/detail/v9/V9MultipleQuestion;", "explanations", "Lcom/mathsolvenow/panda/ui/detail/v9/V9Explanation;", "misexplanations", "Lcom/mathsolvenow/panda/ui/detail/v9/V9MisExplanation;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getQuestions", "()Ljava/util/List;", "getExplanations", "getMisexplanations", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class V9QuestionMultipleData {

    @Nullable
    private final List<V9Explanation> explanations;

    @Nullable
    private final List<V9MisExplanation> misexplanations;

    @Nullable
    private final List<V9MultipleQuestion> questions;

    public V9QuestionMultipleData(@Nullable List<V9MultipleQuestion> list, @Nullable List<V9Explanation> list2, @Nullable List<V9MisExplanation> list3) {
        this.questions = list;
        this.explanations = list2;
        this.misexplanations = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ V9QuestionMultipleData copy$default(V9QuestionMultipleData v9QuestionMultipleData, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = v9QuestionMultipleData.questions;
        }
        if ((i & 2) != 0) {
            list2 = v9QuestionMultipleData.explanations;
        }
        if ((i & 4) != 0) {
            list3 = v9QuestionMultipleData.misexplanations;
        }
        return v9QuestionMultipleData.copy(list, list2, list3);
    }

    @Nullable
    public final List<V9MultipleQuestion> component1() {
        return this.questions;
    }

    @Nullable
    public final List<V9Explanation> component2() {
        return this.explanations;
    }

    @Nullable
    public final List<V9MisExplanation> component3() {
        return this.misexplanations;
    }

    @NotNull
    public final V9QuestionMultipleData copy(@Nullable List<V9MultipleQuestion> questions, @Nullable List<V9Explanation> explanations, @Nullable List<V9MisExplanation> misexplanations) {
        return new V9QuestionMultipleData(questions, explanations, misexplanations);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V9QuestionMultipleData)) {
            return false;
        }
        V9QuestionMultipleData v9QuestionMultipleData = (V9QuestionMultipleData) other;
        return Intrinsics.areEqual(this.questions, v9QuestionMultipleData.questions) && Intrinsics.areEqual(this.explanations, v9QuestionMultipleData.explanations) && Intrinsics.areEqual(this.misexplanations, v9QuestionMultipleData.misexplanations);
    }

    @Nullable
    public final List<V9Explanation> getExplanations() {
        return this.explanations;
    }

    @Nullable
    public final List<V9MisExplanation> getMisexplanations() {
        return this.misexplanations;
    }

    @Nullable
    public final List<V9MultipleQuestion> getQuestions() {
        return this.questions;
    }

    public int hashCode() {
        List<V9MultipleQuestion> list = this.questions;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<V9Explanation> list2 = this.explanations;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<V9MisExplanation> list3 = this.misexplanations;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "V9QuestionMultipleData(questions=" + this.questions + ", explanations=" + this.explanations + ", misexplanations=" + this.misexplanations + ")";
    }
}
