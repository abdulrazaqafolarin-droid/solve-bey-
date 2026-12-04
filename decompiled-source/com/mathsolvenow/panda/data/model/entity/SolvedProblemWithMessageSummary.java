package com.mathsolvenow.panda.data.model.entity;

import androidx.annotation.Keep;
import androidx.room.Embedded;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolvedProblem.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/data/model/entity/SolvedProblemWithMessageSummary;", "", "problem", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "message", "Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;", "<init>", "(Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;)V", "getProblem", "()Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "getMessage", "()Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SolvedProblemWithMessageSummary {

    @Embedded
    @Nullable
    private final ProblemMessage message;

    @Embedded
    @NotNull
    private final SolvedProblem problem;

    public SolvedProblemWithMessageSummary(@NotNull SolvedProblem solvedProblem, @Nullable ProblemMessage problemMessage) {
        Intrinsics.checkNotNullParameter(solvedProblem, "problem");
        this.problem = solvedProblem;
        this.message = problemMessage;
    }

    public static /* synthetic */ SolvedProblemWithMessageSummary copy$default(SolvedProblemWithMessageSummary solvedProblemWithMessageSummary, SolvedProblem solvedProblem, ProblemMessage problemMessage, int i, Object obj) {
        if ((i & 1) != 0) {
            solvedProblem = solvedProblemWithMessageSummary.problem;
        }
        if ((i & 2) != 0) {
            problemMessage = solvedProblemWithMessageSummary.message;
        }
        return solvedProblemWithMessageSummary.copy(solvedProblem, problemMessage);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SolvedProblem getProblem() {
        return this.problem;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ProblemMessage getMessage() {
        return this.message;
    }

    @NotNull
    public final SolvedProblemWithMessageSummary copy(@NotNull SolvedProblem problem, @Nullable ProblemMessage message) {
        Intrinsics.checkNotNullParameter(problem, "problem");
        return new SolvedProblemWithMessageSummary(problem, message);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SolvedProblemWithMessageSummary)) {
            return false;
        }
        SolvedProblemWithMessageSummary solvedProblemWithMessageSummary = (SolvedProblemWithMessageSummary) other;
        return Intrinsics.areEqual(this.problem, solvedProblemWithMessageSummary.problem) && Intrinsics.areEqual(this.message, solvedProblemWithMessageSummary.message);
    }

    @Nullable
    public final ProblemMessage getMessage() {
        return this.message;
    }

    @NotNull
    public final SolvedProblem getProblem() {
        return this.problem;
    }

    public int hashCode() {
        int iHashCode = this.problem.hashCode() * 31;
        ProblemMessage problemMessage = this.message;
        return iHashCode + (problemMessage == null ? 0 : problemMessage.hashCode());
    }

    @NotNull
    public String toString() {
        return "SolvedProblemWithMessageSummary(problem=" + this.problem + ", message=" + this.message + ")";
    }
}
