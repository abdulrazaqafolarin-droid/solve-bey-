package com.mathsolvenow.panda.data.model.bean;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveStreamInfo.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/SolveStreamInfo;", "Ljava/io/Serializable;", "answerStatus", "", "answerJsonObject", "Lcom/mathsolvenow/panda/data/model/bean/AnswerJsonObject;", "<init>", "(ILcom/mathsolvenow/panda/data/model/bean/AnswerJsonObject;)V", "getAnswerStatus", "()I", "getAnswerJsonObject", "()Lcom/mathsolvenow/panda/data/model/bean/AnswerJsonObject;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SolveStreamInfo implements Serializable {

    @Nullable
    private final AnswerJsonObject answerJsonObject;
    private final int answerStatus;

    public SolveStreamInfo(int i, @Nullable AnswerJsonObject answerJsonObject) {
        this.answerStatus = i;
        this.answerJsonObject = answerJsonObject;
    }

    public static /* synthetic */ SolveStreamInfo copy$default(SolveStreamInfo solveStreamInfo, int i, AnswerJsonObject answerJsonObject, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = solveStreamInfo.answerStatus;
        }
        if ((i2 & 2) != 0) {
            answerJsonObject = solveStreamInfo.answerJsonObject;
        }
        return solveStreamInfo.copy(i, answerJsonObject);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAnswerStatus() {
        return this.answerStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AnswerJsonObject getAnswerJsonObject() {
        return this.answerJsonObject;
    }

    @NotNull
    public final SolveStreamInfo copy(int answerStatus, @Nullable AnswerJsonObject answerJsonObject) {
        return new SolveStreamInfo(answerStatus, answerJsonObject);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SolveStreamInfo)) {
            return false;
        }
        SolveStreamInfo solveStreamInfo = (SolveStreamInfo) other;
        return this.answerStatus == solveStreamInfo.answerStatus && Intrinsics.areEqual(this.answerJsonObject, solveStreamInfo.answerJsonObject);
    }

    @Nullable
    public final AnswerJsonObject getAnswerJsonObject() {
        return this.answerJsonObject;
    }

    public final int getAnswerStatus() {
        return this.answerStatus;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.answerStatus) * 31;
        AnswerJsonObject answerJsonObject = this.answerJsonObject;
        return iHashCode + (answerJsonObject == null ? 0 : answerJsonObject.hashCode());
    }

    @NotNull
    public String toString() {
        return "SolveStreamInfo(answerStatus=" + this.answerStatus + ", answerJsonObject=" + this.answerJsonObject + ")";
    }
}
