package com.mathsolvenow.panda.data.model.bean;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ArtSelectInfo.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J/\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/ArtMisExplanations;", "Ljava/io/Serializable;", "number", "", "answer", "", "misexplanation", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getNumber", "()Ljava/lang/String;", "getAnswer", "()Ljava/util/List;", "getMisexplanation", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ArtMisExplanations implements Serializable {

    @Nullable
    private final List<String> answer;

    @NotNull
    private final String misexplanation;

    @NotNull
    private final String number;

    public ArtMisExplanations(@NotNull String str, @Nullable List<String> list, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "number");
        Intrinsics.checkNotNullParameter(str2, "misexplanation");
        this.number = str;
        this.answer = list;
        this.misexplanation = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ArtMisExplanations copy$default(ArtMisExplanations artMisExplanations, String str, List list, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = artMisExplanations.number;
        }
        if ((i & 2) != 0) {
            list = artMisExplanations.answer;
        }
        if ((i & 4) != 0) {
            str2 = artMisExplanations.misexplanation;
        }
        return artMisExplanations.copy(str, list, str2);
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
    public final String getMisexplanation() {
        return this.misexplanation;
    }

    @NotNull
    public final ArtMisExplanations copy(@NotNull String number, @Nullable List<String> answer, @NotNull String misexplanation) {
        Intrinsics.checkNotNullParameter(number, "number");
        Intrinsics.checkNotNullParameter(misexplanation, "misexplanation");
        return new ArtMisExplanations(number, answer, misexplanation);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArtMisExplanations)) {
            return false;
        }
        ArtMisExplanations artMisExplanations = (ArtMisExplanations) other;
        return Intrinsics.areEqual(this.number, artMisExplanations.number) && Intrinsics.areEqual(this.answer, artMisExplanations.answer) && Intrinsics.areEqual(this.misexplanation, artMisExplanations.misexplanation);
    }

    @Nullable
    public final List<String> getAnswer() {
        return this.answer;
    }

    @NotNull
    public final String getMisexplanation() {
        return this.misexplanation;
    }

    @NotNull
    public final String getNumber() {
        return this.number;
    }

    public int hashCode() {
        int iHashCode = this.number.hashCode() * 31;
        List<String> list = this.answer;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.misexplanation.hashCode();
    }

    @NotNull
    public String toString() {
        return "ArtMisExplanations(number=" + this.number + ", answer=" + this.answer + ", misexplanation=" + this.misexplanation + ")";
    }
}
