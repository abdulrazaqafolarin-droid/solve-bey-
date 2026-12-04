package com.mathsolvenow.panda.data.model.bean;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ArtSelectInfo.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0003HÆ\u0003J?\u0010\u0013\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/ArtMoreSelectAnswerInfo;", "Ljava/io/Serializable;", "questions", "", "Lcom/mathsolvenow/panda/data/model/bean/ArtMoreSelectQuestions;", "explanations", "", "Lcom/mathsolvenow/panda/data/model/bean/ArtMoreExplanations;", "misexplanations", "Lcom/mathsolvenow/panda/data/model/bean/ArtMisExplanations;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getQuestions", "()Ljava/util/List;", "getExplanations", "getMisexplanations", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ArtMoreSelectAnswerInfo implements Serializable {

    @Nullable
    private final List<ArtMoreExplanations> explanations;

    @Nullable
    private final List<ArtMisExplanations> misexplanations;

    @Nullable
    private final List<ArtMoreSelectQuestions> questions;

    public ArtMoreSelectAnswerInfo(@Nullable List<ArtMoreSelectQuestions> list, @Nullable List<ArtMoreExplanations> list2, @Nullable List<ArtMisExplanations> list3) {
        this.questions = list;
        this.explanations = list2;
        this.misexplanations = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ArtMoreSelectAnswerInfo copy$default(ArtMoreSelectAnswerInfo artMoreSelectAnswerInfo, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = artMoreSelectAnswerInfo.questions;
        }
        if ((i & 2) != 0) {
            list2 = artMoreSelectAnswerInfo.explanations;
        }
        if ((i & 4) != 0) {
            list3 = artMoreSelectAnswerInfo.misexplanations;
        }
        return artMoreSelectAnswerInfo.copy(list, list2, list3);
    }

    @Nullable
    public final List<ArtMoreSelectQuestions> component1() {
        return this.questions;
    }

    @Nullable
    public final List<ArtMoreExplanations> component2() {
        return this.explanations;
    }

    @Nullable
    public final List<ArtMisExplanations> component3() {
        return this.misexplanations;
    }

    @NotNull
    public final ArtMoreSelectAnswerInfo copy(@Nullable List<ArtMoreSelectQuestions> questions, @Nullable List<ArtMoreExplanations> explanations, @Nullable List<ArtMisExplanations> misexplanations) {
        return new ArtMoreSelectAnswerInfo(questions, explanations, misexplanations);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArtMoreSelectAnswerInfo)) {
            return false;
        }
        ArtMoreSelectAnswerInfo artMoreSelectAnswerInfo = (ArtMoreSelectAnswerInfo) other;
        return Intrinsics.areEqual(this.questions, artMoreSelectAnswerInfo.questions) && Intrinsics.areEqual(this.explanations, artMoreSelectAnswerInfo.explanations) && Intrinsics.areEqual(this.misexplanations, artMoreSelectAnswerInfo.misexplanations);
    }

    @Nullable
    public final List<ArtMoreExplanations> getExplanations() {
        return this.explanations;
    }

    @Nullable
    public final List<ArtMisExplanations> getMisexplanations() {
        return this.misexplanations;
    }

    @Nullable
    public final List<ArtMoreSelectQuestions> getQuestions() {
        return this.questions;
    }

    public int hashCode() {
        List<ArtMoreSelectQuestions> list = this.questions;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<ArtMoreExplanations> list2 = this.explanations;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<ArtMisExplanations> list3 = this.misexplanations;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ArtMoreSelectAnswerInfo(questions=" + this.questions + ", explanations=" + this.explanations + ", misexplanations=" + this.misexplanations + ")";
    }
}
