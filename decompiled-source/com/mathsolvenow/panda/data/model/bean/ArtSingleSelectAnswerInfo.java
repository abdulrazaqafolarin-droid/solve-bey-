package com.mathsolvenow.panda.data.model.bean;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ArtSelectInfo.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0003J7\u0010\u0013\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/ArtSingleSelectAnswerInfo;", "Ljava/io/Serializable;", "options", "", "Lcom/mathsolvenow/panda/data/model/bean/ArtSingleOptions;", "explanation", "", "misexplanations", "Lcom/mathsolvenow/panda/data/model/bean/ArtMisExplanations;", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "getOptions", "()Ljava/util/List;", "getExplanation", "()Ljava/lang/String;", "getMisexplanations", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ArtSingleSelectAnswerInfo implements Serializable {

    @NotNull
    private final String explanation;

    @Nullable
    private final List<ArtMisExplanations> misexplanations;

    @Nullable
    private final List<ArtSingleOptions> options;

    public ArtSingleSelectAnswerInfo(@Nullable List<ArtSingleOptions> list, @NotNull String str, @Nullable List<ArtMisExplanations> list2) {
        Intrinsics.checkNotNullParameter(str, "explanation");
        this.options = list;
        this.explanation = str;
        this.misexplanations = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ArtSingleSelectAnswerInfo copy$default(ArtSingleSelectAnswerInfo artSingleSelectAnswerInfo, List list, String str, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = artSingleSelectAnswerInfo.options;
        }
        if ((i & 2) != 0) {
            str = artSingleSelectAnswerInfo.explanation;
        }
        if ((i & 4) != 0) {
            list2 = artSingleSelectAnswerInfo.misexplanations;
        }
        return artSingleSelectAnswerInfo.copy(list, str, list2);
    }

    @Nullable
    public final List<ArtSingleOptions> component1() {
        return this.options;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExplanation() {
        return this.explanation;
    }

    @Nullable
    public final List<ArtMisExplanations> component3() {
        return this.misexplanations;
    }

    @NotNull
    public final ArtSingleSelectAnswerInfo copy(@Nullable List<ArtSingleOptions> options, @NotNull String explanation, @Nullable List<ArtMisExplanations> misexplanations) {
        Intrinsics.checkNotNullParameter(explanation, "explanation");
        return new ArtSingleSelectAnswerInfo(options, explanation, misexplanations);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArtSingleSelectAnswerInfo)) {
            return false;
        }
        ArtSingleSelectAnswerInfo artSingleSelectAnswerInfo = (ArtSingleSelectAnswerInfo) other;
        return Intrinsics.areEqual(this.options, artSingleSelectAnswerInfo.options) && Intrinsics.areEqual(this.explanation, artSingleSelectAnswerInfo.explanation) && Intrinsics.areEqual(this.misexplanations, artSingleSelectAnswerInfo.misexplanations);
    }

    @NotNull
    public final String getExplanation() {
        return this.explanation;
    }

    @Nullable
    public final List<ArtMisExplanations> getMisexplanations() {
        return this.misexplanations;
    }

    @Nullable
    public final List<ArtSingleOptions> getOptions() {
        return this.options;
    }

    public int hashCode() {
        List<ArtSingleOptions> list = this.options;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + this.explanation.hashCode()) * 31;
        List<ArtMisExplanations> list2 = this.misexplanations;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ArtSingleSelectAnswerInfo(options=" + this.options + ", explanation=" + this.explanation + ", misexplanations=" + this.misexplanations + ")";
    }
}
