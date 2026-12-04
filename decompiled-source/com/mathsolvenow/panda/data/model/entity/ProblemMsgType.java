package com.mathsolvenow.panda.data.model.entity;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProblemMessage.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/mathsolvenow/panda/data/model/entity/ProblemMsgType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "StepMsg", "FollowExplainStep", "InputMsg", "FastExplainMsg", "FastWrongStepMsg", "ServerMsg", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum ProblemMsgType {
    StepMsg(0),
    FollowExplainStep(1),
    InputMsg(2),
    FastExplainMsg(3),
    FastWrongStepMsg(4),
    ServerMsg(5);

    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: ProblemMessage.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/mathsolvenow/panda/data/model/entity/ProblemMsgType$Companion;", "", "<init>", "()V", "fromValue", "Lcom/mathsolvenow/panda/data/model/entity/ProblemMsgType;", "value", "", "(Ljava/lang/Integer;)Lcom/mathsolvenow/panda/data/model/entity/ProblemMsgType;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nProblemMessage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProblemMessage.kt\ncom/mathsolvenow/panda/data/model/entity/ProblemMsgType$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,127:1\n1#2:128\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final ProblemMsgType fromValue(@Nullable Integer value) {
            for (ProblemMsgType problemMsgType : ProblemMsgType.values()) {
                int value2 = problemMsgType.getValue();
                if (value != null && value2 == value.intValue()) {
                    return problemMsgType;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    ProblemMsgType(int i) {
        this.value = i;
    }

    @NotNull
    public static EnumEntries<ProblemMsgType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
