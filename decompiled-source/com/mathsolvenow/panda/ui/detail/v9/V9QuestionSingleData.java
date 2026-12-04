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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0003J9\u0010\u0013\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionSingleData;", "", "options", "", "Lcom/mathsolvenow/panda/ui/detail/v9/V9Option;", "explanation", "", "misexplanations", "Lcom/mathsolvenow/panda/ui/detail/v9/V9MisExplanation;", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "getOptions", "()Ljava/util/List;", "getExplanation", "()Ljava/lang/String;", "getMisexplanations", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class V9QuestionSingleData {

    @Nullable
    private final String explanation;

    @Nullable
    private final List<V9MisExplanation> misexplanations;

    @Nullable
    private final List<V9Option> options;

    public V9QuestionSingleData(@Nullable List<V9Option> list, @Nullable String str, @Nullable List<V9MisExplanation> list2) {
        this.options = list;
        this.explanation = str;
        this.misexplanations = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ V9QuestionSingleData copy$default(V9QuestionSingleData v9QuestionSingleData, List list, String str, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = v9QuestionSingleData.options;
        }
        if ((i & 2) != 0) {
            str = v9QuestionSingleData.explanation;
        }
        if ((i & 4) != 0) {
            list2 = v9QuestionSingleData.misexplanations;
        }
        return v9QuestionSingleData.copy(list, str, list2);
    }

    @Nullable
    public final List<V9Option> component1() {
        return this.options;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExplanation() {
        return this.explanation;
    }

    @Nullable
    public final List<V9MisExplanation> component3() {
        return this.misexplanations;
    }

    @NotNull
    public final V9QuestionSingleData copy(@Nullable List<V9Option> options, @Nullable String explanation, @Nullable List<V9MisExplanation> misexplanations) {
        return new V9QuestionSingleData(options, explanation, misexplanations);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V9QuestionSingleData)) {
            return false;
        }
        V9QuestionSingleData v9QuestionSingleData = (V9QuestionSingleData) other;
        return Intrinsics.areEqual(this.options, v9QuestionSingleData.options) && Intrinsics.areEqual(this.explanation, v9QuestionSingleData.explanation) && Intrinsics.areEqual(this.misexplanations, v9QuestionSingleData.misexplanations);
    }

    @Nullable
    public final String getExplanation() {
        return this.explanation;
    }

    @Nullable
    public final List<V9MisExplanation> getMisexplanations() {
        return this.misexplanations;
    }

    @Nullable
    public final List<V9Option> getOptions() {
        return this.options;
    }

    public int hashCode() {
        List<V9Option> list = this.options;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.explanation;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<V9MisExplanation> list2 = this.misexplanations;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "V9QuestionSingleData(options=" + this.options + ", explanation=" + this.explanation + ", misexplanations=" + this.misexplanations + ")";
    }
}
