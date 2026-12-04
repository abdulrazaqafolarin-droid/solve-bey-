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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/V9MisExplanation;", "", "number", "", "answer", "", "misexplanation", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getNumber", "()Ljava/lang/String;", "getAnswer", "()Ljava/util/List;", "getMisexplanation", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class V9MisExplanation {

    @Nullable
    private final List<String> answer;

    @Nullable
    private final String misexplanation;

    @Nullable
    private final String number;

    public V9MisExplanation(@Nullable String str, @Nullable List<String> list, @Nullable String str2) {
        this.number = str;
        this.answer = list;
        this.misexplanation = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ V9MisExplanation copy$default(V9MisExplanation v9MisExplanation, String str, List list, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = v9MisExplanation.number;
        }
        if ((i & 2) != 0) {
            list = v9MisExplanation.answer;
        }
        if ((i & 4) != 0) {
            str2 = v9MisExplanation.misexplanation;
        }
        return v9MisExplanation.copy(str, list, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNumber() {
        return this.number;
    }

    @Nullable
    public final List<String> component2() {
        return this.answer;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMisexplanation() {
        return this.misexplanation;
    }

    @NotNull
    public final V9MisExplanation copy(@Nullable String number, @Nullable List<String> answer, @Nullable String misexplanation) {
        return new V9MisExplanation(number, answer, misexplanation);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V9MisExplanation)) {
            return false;
        }
        V9MisExplanation v9MisExplanation = (V9MisExplanation) other;
        return Intrinsics.areEqual(this.number, v9MisExplanation.number) && Intrinsics.areEqual(this.answer, v9MisExplanation.answer) && Intrinsics.areEqual(this.misexplanation, v9MisExplanation.misexplanation);
    }

    @Nullable
    public final List<String> getAnswer() {
        return this.answer;
    }

    @Nullable
    public final String getMisexplanation() {
        return this.misexplanation;
    }

    @Nullable
    public final String getNumber() {
        return this.number;
    }

    public int hashCode() {
        String str = this.number;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.answer;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.misexplanation;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "V9MisExplanation(number=" + this.number + ", answer=" + this.answer + ", misexplanation=" + this.misexplanation + ")";
    }
}
