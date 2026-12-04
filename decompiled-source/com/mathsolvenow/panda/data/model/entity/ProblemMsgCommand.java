package com.mathsolvenow.panda.data.model.entity;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ProblemMessage.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/mathsolvenow/panda/data/model/entity/ProblemMsgCommand;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "ExplainStep", "WrongStep", "WrongAnswer", "MoreConcise", "MoreDetailed", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum ProblemMsgCommand {
    ExplainStep(1),
    WrongStep(2),
    WrongAnswer(3),
    MoreConcise(4),
    MoreDetailed(5);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int value;

    ProblemMsgCommand(int i) {
        this.value = i;
    }

    @NotNull
    public static EnumEntries<ProblemMsgCommand> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
