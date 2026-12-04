package com.mathsolvenow.panda.data.model.bean;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveStreamInfo.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0007\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/AnswerJsonObject;", "Ljava/io/Serializable;", "questions", "", "Lcom/mathsolvenow/panda/data/model/bean/Questions;", "finalAnswer", "", "other", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getQuestions", "()Ljava/util/List;", "getFinalAnswer", "()Ljava/lang/String;", "getOther", "component1", "component2", "component3", "copy", "equals", "", "", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AnswerJsonObject implements Serializable {

    @Nullable
    private final String finalAnswer;

    @Nullable
    private final String other;

    @Nullable
    private final List<Questions> questions;

    public AnswerJsonObject(@Nullable List<Questions> list, @Nullable String str, @Nullable String str2) {
        this.questions = list;
        this.finalAnswer = str;
        this.other = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AnswerJsonObject copy$default(AnswerJsonObject answerJsonObject, List list, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = answerJsonObject.questions;
        }
        if ((i & 2) != 0) {
            str = answerJsonObject.finalAnswer;
        }
        if ((i & 4) != 0) {
            str2 = answerJsonObject.other;
        }
        return answerJsonObject.copy(list, str, str2);
    }

    @Nullable
    public final List<Questions> component1() {
        return this.questions;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFinalAnswer() {
        return this.finalAnswer;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOther() {
        return this.other;
    }

    @NotNull
    public final AnswerJsonObject copy(@Nullable List<Questions> questions, @Nullable String finalAnswer, @Nullable String other) {
        return new AnswerJsonObject(questions, finalAnswer, other);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnswerJsonObject)) {
            return false;
        }
        AnswerJsonObject answerJsonObject = (AnswerJsonObject) other;
        return Intrinsics.areEqual(this.questions, answerJsonObject.questions) && Intrinsics.areEqual(this.finalAnswer, answerJsonObject.finalAnswer) && Intrinsics.areEqual(this.other, answerJsonObject.other);
    }

    @Nullable
    public final String getFinalAnswer() {
        return this.finalAnswer;
    }

    @Nullable
    public final String getOther() {
        return this.other;
    }

    @Nullable
    public final List<Questions> getQuestions() {
        return this.questions;
    }

    public int hashCode() {
        List<Questions> list = this.questions;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.finalAnswer;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.other;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AnswerJsonObject(questions=" + this.questions + ", finalAnswer=" + this.finalAnswer + ", other=" + this.other + ")";
    }
}
