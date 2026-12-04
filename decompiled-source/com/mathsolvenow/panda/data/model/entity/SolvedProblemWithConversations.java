package com.mathsolvenow.panda.data.model.entity;

import androidx.annotation.Keep;
import androidx.room.Embedded;
import androidx.room.Relation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolvedProblem.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/mathsolvenow/panda/data/model/entity/SolvedProblemWithConversations;", "", "problem", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "conversations", "", "Lcom/mathsolvenow/panda/data/model/entity/ConversationWithMessages;", "<init>", "(Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;Ljava/util/List;)V", "getProblem", "()Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "getConversations", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SolvedProblemWithConversations {

    @Relation(entity = ProblemConversation.class, entityColumn = "question_id", parentColumn = "question_id")
    @NotNull
    private final List<ConversationWithMessages> conversations;

    @Embedded
    @NotNull
    private final SolvedProblem problem;

    public SolvedProblemWithConversations(@NotNull SolvedProblem solvedProblem, @NotNull List<ConversationWithMessages> list) {
        Intrinsics.checkNotNullParameter(solvedProblem, "problem");
        Intrinsics.checkNotNullParameter(list, "conversations");
        this.problem = solvedProblem;
        this.conversations = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SolvedProblemWithConversations copy$default(SolvedProblemWithConversations solvedProblemWithConversations, SolvedProblem solvedProblem, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            solvedProblem = solvedProblemWithConversations.problem;
        }
        if ((i & 2) != 0) {
            list = solvedProblemWithConversations.conversations;
        }
        return solvedProblemWithConversations.copy(solvedProblem, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SolvedProblem getProblem() {
        return this.problem;
    }

    @NotNull
    public final List<ConversationWithMessages> component2() {
        return this.conversations;
    }

    @NotNull
    public final SolvedProblemWithConversations copy(@NotNull SolvedProblem problem, @NotNull List<ConversationWithMessages> conversations) {
        Intrinsics.checkNotNullParameter(problem, "problem");
        Intrinsics.checkNotNullParameter(conversations, "conversations");
        return new SolvedProblemWithConversations(problem, conversations);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SolvedProblemWithConversations)) {
            return false;
        }
        SolvedProblemWithConversations solvedProblemWithConversations = (SolvedProblemWithConversations) other;
        return Intrinsics.areEqual(this.problem, solvedProblemWithConversations.problem) && Intrinsics.areEqual(this.conversations, solvedProblemWithConversations.conversations);
    }

    @NotNull
    public final List<ConversationWithMessages> getConversations() {
        return this.conversations;
    }

    @NotNull
    public final SolvedProblem getProblem() {
        return this.problem;
    }

    public int hashCode() {
        return (this.problem.hashCode() * 31) + this.conversations.hashCode();
    }

    @NotNull
    public String toString() {
        return "SolvedProblemWithConversations(problem=" + this.problem + ", conversations=" + this.conversations + ")";
    }
}
