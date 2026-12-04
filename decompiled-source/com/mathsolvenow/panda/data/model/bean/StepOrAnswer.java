package com.mathsolvenow.panda.data.model.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AskRequestData.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/StepOrAnswer;", "", "content", "", "stepTitle", "sequence", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getStepTitle", "getSequence", "()Ljava/lang/Object;", "getType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StepOrAnswer {

    @NotNull
    private final String content;

    @Nullable
    private final Object sequence;

    @NotNull
    private final String stepTitle;

    @NotNull
    private final String type;

    public StepOrAnswer(@NotNull String str, @NotNull String str2, @Nullable Object obj, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(str2, "stepTitle");
        Intrinsics.checkNotNullParameter(str3, "type");
        this.content = str;
        this.stepTitle = str2;
        this.sequence = obj;
        this.type = str3;
    }

    public static /* synthetic */ StepOrAnswer copy$default(StepOrAnswer stepOrAnswer, String str, String str2, Object obj, String str3, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = stepOrAnswer.content;
        }
        if ((i & 2) != 0) {
            str2 = stepOrAnswer.stepTitle;
        }
        if ((i & 4) != 0) {
            obj = stepOrAnswer.sequence;
        }
        if ((i & 8) != 0) {
            str3 = stepOrAnswer.type;
        }
        return stepOrAnswer.copy(str, str2, obj, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStepTitle() {
        return this.stepTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Object getSequence() {
        return this.sequence;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final StepOrAnswer copy(@NotNull String content, @NotNull String stepTitle, @Nullable Object sequence, @NotNull String type) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(stepTitle, "stepTitle");
        Intrinsics.checkNotNullParameter(type, "type");
        return new StepOrAnswer(content, stepTitle, sequence, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StepOrAnswer)) {
            return false;
        }
        StepOrAnswer stepOrAnswer = (StepOrAnswer) other;
        return Intrinsics.areEqual(this.content, stepOrAnswer.content) && Intrinsics.areEqual(this.stepTitle, stepOrAnswer.stepTitle) && Intrinsics.areEqual(this.sequence, stepOrAnswer.sequence) && Intrinsics.areEqual(this.type, stepOrAnswer.type);
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    @Nullable
    public final Object getSequence() {
        return this.sequence;
    }

    @NotNull
    public final String getStepTitle() {
        return this.stepTitle;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((this.content.hashCode() * 31) + this.stepTitle.hashCode()) * 31;
        Object obj = this.sequence;
        return ((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "StepOrAnswer(content=" + this.content + ", stepTitle=" + this.stepTitle + ", sequence=" + this.sequence + ", type=" + this.type + ")";
    }

    public /* synthetic */ StepOrAnswer(String str, String str2, Object obj, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : obj, (i & 8) != 0 ? "step" : str3);
    }
}
