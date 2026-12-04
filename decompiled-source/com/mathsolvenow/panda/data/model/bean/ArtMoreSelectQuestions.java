package com.mathsolvenow.panda.data.model.bean;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ArtSelectInfo.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003JA\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/ArtMoreSelectQuestions;", "Ljava/io/Serializable;", "question_type", "", "number", "options", "", "Lcom/mathsolvenow/panda/data/model/bean/ArtMoreOptions;", "answer", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getQuestion_type", "()Ljava/lang/String;", "getNumber", "getOptions", "()Ljava/util/List;", "getAnswer", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ArtMoreSelectQuestions implements Serializable {

    @Nullable
    private final List<String> answer;

    @NotNull
    private final String number;

    @Nullable
    private final List<ArtMoreOptions> options;

    @NotNull
    private final String question_type;

    public ArtMoreSelectQuestions(@NotNull String str, @NotNull String str2, @Nullable List<ArtMoreOptions> list, @Nullable List<String> list2) {
        Intrinsics.checkNotNullParameter(str, "question_type");
        Intrinsics.checkNotNullParameter(str2, "number");
        this.question_type = str;
        this.number = str2;
        this.options = list;
        this.answer = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ArtMoreSelectQuestions copy$default(ArtMoreSelectQuestions artMoreSelectQuestions, String str, String str2, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = artMoreSelectQuestions.question_type;
        }
        if ((i & 2) != 0) {
            str2 = artMoreSelectQuestions.number;
        }
        if ((i & 4) != 0) {
            list = artMoreSelectQuestions.options;
        }
        if ((i & 8) != 0) {
            list2 = artMoreSelectQuestions.answer;
        }
        return artMoreSelectQuestions.copy(str, str2, list, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQuestion_type() {
        return this.question_type;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNumber() {
        return this.number;
    }

    @Nullable
    public final List<ArtMoreOptions> component3() {
        return this.options;
    }

    @Nullable
    public final List<String> component4() {
        return this.answer;
    }

    @NotNull
    public final ArtMoreSelectQuestions copy(@NotNull String question_type, @NotNull String number, @Nullable List<ArtMoreOptions> options, @Nullable List<String> answer) {
        Intrinsics.checkNotNullParameter(question_type, "question_type");
        Intrinsics.checkNotNullParameter(number, "number");
        return new ArtMoreSelectQuestions(question_type, number, options, answer);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArtMoreSelectQuestions)) {
            return false;
        }
        ArtMoreSelectQuestions artMoreSelectQuestions = (ArtMoreSelectQuestions) other;
        return Intrinsics.areEqual(this.question_type, artMoreSelectQuestions.question_type) && Intrinsics.areEqual(this.number, artMoreSelectQuestions.number) && Intrinsics.areEqual(this.options, artMoreSelectQuestions.options) && Intrinsics.areEqual(this.answer, artMoreSelectQuestions.answer);
    }

    @Nullable
    public final List<String> getAnswer() {
        return this.answer;
    }

    @NotNull
    public final String getNumber() {
        return this.number;
    }

    @Nullable
    public final List<ArtMoreOptions> getOptions() {
        return this.options;
    }

    @NotNull
    public final String getQuestion_type() {
        return this.question_type;
    }

    public int hashCode() {
        int iHashCode = ((this.question_type.hashCode() * 31) + this.number.hashCode()) * 31;
        List<ArtMoreOptions> list = this.options;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.answer;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ArtMoreSelectQuestions(question_type=" + this.question_type + ", number=" + this.number + ", options=" + this.options + ", answer=" + this.answer + ")";
    }
}
