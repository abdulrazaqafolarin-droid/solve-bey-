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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionsStepStyleData;", "", "questions", "", "Lcom/mathsolvenow/panda/ui/detail/v9/V9Question;", "<init>", "(Ljava/util/List;)V", "getQuestions", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class V9QuestionsStepStyleData {

    @Nullable
    private final List<V9Question> questions;

    public V9QuestionsStepStyleData(@Nullable List<V9Question> list) {
        this.questions = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ V9QuestionsStepStyleData copy$default(V9QuestionsStepStyleData v9QuestionsStepStyleData, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = v9QuestionsStepStyleData.questions;
        }
        return v9QuestionsStepStyleData.copy(list);
    }

    @Nullable
    public final List<V9Question> component1() {
        return this.questions;
    }

    @NotNull
    public final V9QuestionsStepStyleData copy(@Nullable List<V9Question> questions) {
        return new V9QuestionsStepStyleData(questions);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof V9QuestionsStepStyleData) && Intrinsics.areEqual(this.questions, ((V9QuestionsStepStyleData) other).questions);
    }

    @Nullable
    public final List<V9Question> getQuestions() {
        return this.questions;
    }

    public int hashCode() {
        List<V9Question> list = this.questions;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "V9QuestionsStepStyleData(questions=" + this.questions + ")";
    }
}
