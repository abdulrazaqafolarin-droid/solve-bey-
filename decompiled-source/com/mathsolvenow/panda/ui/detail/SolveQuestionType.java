package com.mathsolvenow.panda.ui.detail;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveDetailEvent.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0087\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/SolveQuestionType;", "", "value", "", "typeName", "", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "getValue", "()I", "getTypeName", "()Ljava/lang/String;", "NORMAL", "ART_SINGLE", "ART_MORE", "ART_TRUE_FALSE", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum SolveQuestionType {
    NORMAL(0, "math"),
    ART_SINGLE(1, "multiple_choice"),
    ART_MORE(2, "multiple_selections"),
    ART_TRUE_FALSE(3, "true_false");


    @NotNull
    private final String typeName;
    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: SolveDetailEvent.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\n¨\u0006\u000b"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/SolveQuestionType$Companion;", "", "<init>", "()V", "fromValue", "Lcom/mathsolvenow/panda/ui/detail/SolveQuestionType;", "value", "", "fromTypeName", "typeName", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSolveDetailEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveDetailEvent.kt\ncom/mathsolvenow/panda/ui/detail/SolveQuestionType$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,373:1\n1#2:374\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final SolveQuestionType fromTypeName(@Nullable String typeName) {
            for (SolveQuestionType solveQuestionType : SolveQuestionType.values()) {
                if (Intrinsics.areEqual(solveQuestionType.getTypeName(), typeName)) {
                    return solveQuestionType;
                }
            }
            return null;
        }

        @Nullable
        public final SolveQuestionType fromValue(int value) {
            for (SolveQuestionType solveQuestionType : SolveQuestionType.values()) {
                if (solveQuestionType.getValue() == value) {
                    return solveQuestionType;
                }
            }
            return null;
        }

        public Companion() {
        }
    }

    SolveQuestionType(int i, String str) {
        this.value = i;
        this.typeName = str;
    }

    @NotNull
    public static EnumEntries<SolveQuestionType> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getTypeName() {
        return this.typeName;
    }

    public final int getValue() {
        return this.value;
    }
}
