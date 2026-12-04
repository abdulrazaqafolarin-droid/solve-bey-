package com.mathsolvenow.panda.data.repository.request;

import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QuestionStatusRepository.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\"\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011JB\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000fJ\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\rJ\u001a\u0010\u0019\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b%\u0010\u0011R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010\u0011¨\u0006("}, d2 = {"Lcom/mathsolvenow/panda/data/repository/request/QuestionStatusApplyResult;", "", "", V9EventType.ContentSection.QUESTION_TYPE, "", "resultAnswerId", "", "graphSolved", "annotationChanged", "mediaChanged", "<init>", "(ILjava/lang/String;ZZZ)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "()Z", "component4", "component5", "copy", "(ILjava/lang/String;ZZZ)Lcom/mathsolvenow/panda/data/repository/request/QuestionStatusApplyResult;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getQuestionType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getResultAnswerId", "c", "Z", "getGraphSolved", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getAnnotationChanged", "e", "getMediaChanged", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class QuestionStatusApplyResult {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int questionType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String resultAnswerId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean graphSolved;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean annotationChanged;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean mediaChanged;

    public QuestionStatusApplyResult(int i, @NotNull String str, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(str, "resultAnswerId");
        this.questionType = i;
        this.resultAnswerId = str;
        this.graphSolved = z;
        this.annotationChanged = z2;
        this.mediaChanged = z3;
    }

    public static /* synthetic */ QuestionStatusApplyResult copy$default(QuestionStatusApplyResult questionStatusApplyResult, int i, String str, boolean z, boolean z2, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = questionStatusApplyResult.questionType;
        }
        if ((i2 & 2) != 0) {
            str = questionStatusApplyResult.resultAnswerId;
        }
        String str2 = str;
        if ((i2 & 4) != 0) {
            z = questionStatusApplyResult.graphSolved;
        }
        boolean z4 = z;
        if ((i2 & 8) != 0) {
            z2 = questionStatusApplyResult.annotationChanged;
        }
        boolean z5 = z2;
        if ((i2 & 16) != 0) {
            z3 = questionStatusApplyResult.mediaChanged;
        }
        return questionStatusApplyResult.copy(i, str2, z4, z5, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getQuestionType() {
        return this.questionType;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getResultAnswerId() {
        return this.resultAnswerId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getGraphSolved() {
        return this.graphSolved;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getAnnotationChanged() {
        return this.annotationChanged;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getMediaChanged() {
        return this.mediaChanged;
    }

    @NotNull
    public final QuestionStatusApplyResult copy(int questionType, @NotNull String resultAnswerId, boolean graphSolved, boolean annotationChanged, boolean mediaChanged) {
        Intrinsics.checkNotNullParameter(resultAnswerId, "resultAnswerId");
        return new QuestionStatusApplyResult(questionType, resultAnswerId, graphSolved, annotationChanged, mediaChanged);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuestionStatusApplyResult)) {
            return false;
        }
        QuestionStatusApplyResult questionStatusApplyResult = (QuestionStatusApplyResult) other;
        return this.questionType == questionStatusApplyResult.questionType && Intrinsics.areEqual(this.resultAnswerId, questionStatusApplyResult.resultAnswerId) && this.graphSolved == questionStatusApplyResult.graphSolved && this.annotationChanged == questionStatusApplyResult.annotationChanged && this.mediaChanged == questionStatusApplyResult.mediaChanged;
    }

    public final boolean getAnnotationChanged() {
        return this.annotationChanged;
    }

    public final boolean getGraphSolved() {
        return this.graphSolved;
    }

    public final boolean getMediaChanged() {
        return this.mediaChanged;
    }

    public final int getQuestionType() {
        return this.questionType;
    }

    @NotNull
    public final String getResultAnswerId() {
        return this.resultAnswerId;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.questionType) * 31) + this.resultAnswerId.hashCode()) * 31) + Boolean.hashCode(this.graphSolved)) * 31) + Boolean.hashCode(this.annotationChanged)) * 31) + Boolean.hashCode(this.mediaChanged);
    }

    @NotNull
    public String toString() {
        return "QuestionStatusApplyResult(questionType=" + this.questionType + ", resultAnswerId=" + this.resultAnswerId + ", graphSolved=" + this.graphSolved + ", annotationChanged=" + this.annotationChanged + ", mediaChanged=" + this.mediaChanged + ")";
    }

    public /* synthetic */ QuestionStatusApplyResult(int i, String str, boolean z, boolean z2, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, z, (i2 & 8) != 0 ? false : z2, z3);
    }
}
