package com.mathsolvenow.panda.data.model.bean;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ArtSelectInfo.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003JA\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000f\"\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/ArtMoreExplanations;", "Ljava/io/Serializable;", "number", "", "answer", "", "explanation", "misexplanations", "", "Lcom/mathsolvenow/panda/data/model/bean/ArtMisExplanations;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "getNumber", "()Ljava/lang/String;", "getAnswer", "()Ljava/util/List;", "getExplanation", "getMisexplanations", "setMisexplanations", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ArtMoreExplanations implements Serializable {

    @Nullable
    private final List<String> answer;

    @NotNull
    private final String explanation;

    @Nullable
    private List<ArtMisExplanations> misexplanations;

    @NotNull
    private final String number;

    public ArtMoreExplanations(@NotNull String str, @Nullable List<String> list, @NotNull String str2, @Nullable List<ArtMisExplanations> list2) {
        Intrinsics.checkNotNullParameter(str, "number");
        Intrinsics.checkNotNullParameter(str2, "explanation");
        this.number = str;
        this.answer = list;
        this.explanation = str2;
        this.misexplanations = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ArtMoreExplanations copy$default(ArtMoreExplanations artMoreExplanations, String str, List list, String str2, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = artMoreExplanations.number;
        }
        if ((i & 2) != 0) {
            list = artMoreExplanations.answer;
        }
        if ((i & 4) != 0) {
            str2 = artMoreExplanations.explanation;
        }
        if ((i & 8) != 0) {
            list2 = artMoreExplanations.misexplanations;
        }
        return artMoreExplanations.copy(str, list, str2, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNumber() {
        return this.number;
    }

    @Nullable
    public final List<String> component2() {
        return this.answer;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExplanation() {
        return this.explanation;
    }

    @Nullable
    public final List<ArtMisExplanations> component4() {
        return this.misexplanations;
    }

    @NotNull
    public final ArtMoreExplanations copy(@NotNull String number, @Nullable List<String> answer, @NotNull String explanation, @Nullable List<ArtMisExplanations> misexplanations) {
        Intrinsics.checkNotNullParameter(number, "number");
        Intrinsics.checkNotNullParameter(explanation, "explanation");
        return new ArtMoreExplanations(number, answer, explanation, misexplanations);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArtMoreExplanations)) {
            return false;
        }
        ArtMoreExplanations artMoreExplanations = (ArtMoreExplanations) other;
        return Intrinsics.areEqual(this.number, artMoreExplanations.number) && Intrinsics.areEqual(this.answer, artMoreExplanations.answer) && Intrinsics.areEqual(this.explanation, artMoreExplanations.explanation) && Intrinsics.areEqual(this.misexplanations, artMoreExplanations.misexplanations);
    }

    @Nullable
    public final List<String> getAnswer() {
        return this.answer;
    }

    @NotNull
    public final String getExplanation() {
        return this.explanation;
    }

    @Nullable
    public final List<ArtMisExplanations> getMisexplanations() {
        return this.misexplanations;
    }

    @NotNull
    public final String getNumber() {
        return this.number;
    }

    public int hashCode() {
        int iHashCode = this.number.hashCode() * 31;
        List<String> list = this.answer;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.explanation.hashCode()) * 31;
        List<ArtMisExplanations> list2 = this.misexplanations;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final void setMisexplanations(@Nullable List<ArtMisExplanations> list) {
        this.misexplanations = list;
    }

    @NotNull
    public String toString() {
        return "ArtMoreExplanations(number=" + this.number + ", answer=" + this.answer + ", explanation=" + this.explanation + ", misexplanations=" + this.misexplanations + ")";
    }
}
