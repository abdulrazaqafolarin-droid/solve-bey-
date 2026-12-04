package com.mathsolvenow.panda.app.service;

import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VisualAnnotationBannerPayload.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJB\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b\"\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b$\u0010\u000b¨\u0006%"}, d2 = {"Lcom/mathsolvenow/panda/app/service/VisualAnnotationBannerPayload;", "", "", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "answerId", "imagePath", "annotationsJson", "initialAnnotationId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/app/service/VisualAnnotationBannerPayload;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getQuestionId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getAnswerId", "c", "getImagePath", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getAnnotationsJson", "e", "getInitialAnnotationId", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VisualAnnotationBannerPayload {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String questionId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String answerId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String imagePath;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String annotationsJson;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String initialAnnotationId;

    public VisualAnnotationBannerPayload(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(str2, "answerId");
        Intrinsics.checkNotNullParameter(str3, "imagePath");
        Intrinsics.checkNotNullParameter(str4, "annotationsJson");
        Intrinsics.checkNotNullParameter(str5, "initialAnnotationId");
        this.questionId = str;
        this.answerId = str2;
        this.imagePath = str3;
        this.annotationsJson = str4;
        this.initialAnnotationId = str5;
    }

    public static /* synthetic */ VisualAnnotationBannerPayload copy$default(VisualAnnotationBannerPayload visualAnnotationBannerPayload, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = visualAnnotationBannerPayload.questionId;
        }
        if ((i & 2) != 0) {
            str2 = visualAnnotationBannerPayload.answerId;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = visualAnnotationBannerPayload.imagePath;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = visualAnnotationBannerPayload.annotationsJson;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = visualAnnotationBannerPayload.initialAnnotationId;
        }
        return visualAnnotationBannerPayload.copy(str, str6, str7, str8, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQuestionId() {
        return this.questionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAnswerId() {
        return this.answerId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImagePath() {
        return this.imagePath;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAnnotationsJson() {
        return this.annotationsJson;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getInitialAnnotationId() {
        return this.initialAnnotationId;
    }

    @NotNull
    public final VisualAnnotationBannerPayload copy(@NotNull String questionId, @NotNull String answerId, @NotNull String imagePath, @NotNull String annotationsJson, @NotNull String initialAnnotationId) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(annotationsJson, "annotationsJson");
        Intrinsics.checkNotNullParameter(initialAnnotationId, "initialAnnotationId");
        return new VisualAnnotationBannerPayload(questionId, answerId, imagePath, annotationsJson, initialAnnotationId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VisualAnnotationBannerPayload)) {
            return false;
        }
        VisualAnnotationBannerPayload visualAnnotationBannerPayload = (VisualAnnotationBannerPayload) other;
        return Intrinsics.areEqual(this.questionId, visualAnnotationBannerPayload.questionId) && Intrinsics.areEqual(this.answerId, visualAnnotationBannerPayload.answerId) && Intrinsics.areEqual(this.imagePath, visualAnnotationBannerPayload.imagePath) && Intrinsics.areEqual(this.annotationsJson, visualAnnotationBannerPayload.annotationsJson) && Intrinsics.areEqual(this.initialAnnotationId, visualAnnotationBannerPayload.initialAnnotationId);
    }

    @NotNull
    public final String getAnnotationsJson() {
        return this.annotationsJson;
    }

    @NotNull
    public final String getAnswerId() {
        return this.answerId;
    }

    @NotNull
    public final String getImagePath() {
        return this.imagePath;
    }

    @NotNull
    public final String getInitialAnnotationId() {
        return this.initialAnnotationId;
    }

    @NotNull
    public final String getQuestionId() {
        return this.questionId;
    }

    public int hashCode() {
        return (((((((this.questionId.hashCode() * 31) + this.answerId.hashCode()) * 31) + this.imagePath.hashCode()) * 31) + this.annotationsJson.hashCode()) * 31) + this.initialAnnotationId.hashCode();
    }

    @NotNull
    public String toString() {
        return "VisualAnnotationBannerPayload(questionId=" + this.questionId + ", answerId=" + this.answerId + ", imagePath=" + this.imagePath + ", annotationsJson=" + this.annotationsJson + ", initialAnnotationId=" + this.initialAnnotationId + ")";
    }
}
