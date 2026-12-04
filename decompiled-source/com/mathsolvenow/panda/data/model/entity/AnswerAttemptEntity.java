package com.mathsolvenow.panda.data.model.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import com.mathsolvenow.panda.analytics.MetaAppDataContract;
import com.mathsolvenow.panda.data.model.bean.QuestionStatusFieldMapper;
import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AnswerAttempt.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Entity(indices = {@Index({ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID})}, tableName = "answer_attempts")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\bB\b\u0087\b\u0018\u00002\u00020\u0001B\u009b\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0017\u001a\u00020\t\u0012\b\b\u0002\u0010\u0018\u001a\u00020\t\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0005¢\u0006\u0004\b \u0010!J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0005HÆ\u0003J\t\u0010A\u001a\u00020\u0005HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010C\u001a\u00020\tHÆ\u0003J\t\u0010D\u001a\u00020\tHÆ\u0003J\t\u0010E\u001a\u00020\tHÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010Q\u001a\u00020\tHÆ\u0003J\t\u0010R\u001a\u00020\tHÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010T\u001a\u00020\u0005HÆ\u0003J\t\u0010U\u001a\u00020\u001cHÆ\u0003J\t\u0010V\u001a\u00020\u0005HÆ\u0003J\t\u0010W\u001a\u00020\u0005HÆ\u0003J\t\u0010X\u001a\u00020\u0005HÆ\u0003J£\u0002\u0010Y\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0017\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\t2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u00052\b\b\u0002\u0010\u001e\u001a\u00020\u00052\b\b\u0002\u0010\u001f\u001a\u00020\u0005HÆ\u0001J\u0013\u0010Z\u001a\u00020\u001c2\b\u0010[\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\\\u001a\u00020\tHÖ\u0001J\t\u0010]\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b+\u0010)R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010%R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010%R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010%R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010%R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010%R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010%R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010%R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010%R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010#R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010#R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b6\u0010%R\u0011\u0010\u0017\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b7\u0010)R\u0011\u0010\u0018\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010)R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010%R\u0011\u0010\u001a\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b9\u0010%R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0011\u0010\u001d\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b<\u0010%R\u0011\u0010\u001e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b=\u0010%R\u0011\u0010\u001f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b>\u0010%¨\u0006^"}, d2 = {"Lcom/mathsolvenow/panda/data/model/entity/AnswerAttemptEntity;", "", "id", "", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "", "answerId", "fromAnswerId", "attemptNo", "", "status", V9EventType.ContentSection.QUESTION_TYPE, "renderType", "streamContent", V9EventType.ContentSection.THINKING, "selectedTags", "userInput", "imageUrls", "feedback", "answerDisplayModel", "createdAt", "updatedAt", "extra", "schemaVersion", "isLegacyData", "solveLanguage", "displayModules", "hasHighlightAnnotation", "", "visualAnnotationsStatus", "visualAnnotations", "answerJsonWithReferences", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;IILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()J", "getQuestionId", "()Ljava/lang/String;", "getAnswerId", "getFromAnswerId", "getAttemptNo", "()I", "getStatus", "getQuestionType", "getRenderType", "getStreamContent", "getThinking", "getSelectedTags", "getUserInput", "getImageUrls", "getFeedback", "getAnswerDisplayModel", "getCreatedAt", "getUpdatedAt", "getExtra", "getSchemaVersion", "getSolveLanguage", "getDisplayModules", "getHasHighlightAnnotation", "()Z", "getVisualAnnotationsStatus", "getVisualAnnotations", "getAnswerJsonWithReferences", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "copy", "equals", "other", "hashCode", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AnswerAttemptEntity {

    @Nullable
    private final String answerDisplayModel;

    @NotNull
    private final String answerId;

    @NotNull
    private final String answerJsonWithReferences;
    private final int attemptNo;
    private final long createdAt;

    @NotNull
    private final String displayModules;

    @Nullable
    private final String extra;

    @Nullable
    private final String feedback;

    @Nullable
    private final String fromAnswerId;
    private final boolean hasHighlightAnnotation;

    @PrimaryKey(autoGenerate = true)
    private final long id;

    @Nullable
    private final String imageUrls;
    private final int isLegacyData;

    @NotNull
    private final String questionId;
    private final int questionType;

    @Nullable
    private final String renderType;
    private final int schemaVersion;

    @Nullable
    private final String selectedTags;

    @ColumnInfo(name = "solve_language")
    @Nullable
    private final String solveLanguage;
    private final int status;

    @Nullable
    private final String streamContent;

    @Nullable
    private final String thinking;
    private final long updatedAt;

    @Nullable
    private final String userInput;

    @NotNull
    private final String visualAnnotations;

    @NotNull
    private final String visualAnnotationsStatus;

    public AnswerAttemptEntity(long j, @NotNull String str, @NotNull String str2, @Nullable String str3, int i, int i2, int i3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, long j2, long j3, @Nullable String str12, int i4, int i5, @Nullable String str13, @NotNull String str14, boolean z, @NotNull String str15, @NotNull String str16, @NotNull String str17) {
        Intrinsics.checkNotNullParameter(str, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(str2, "answerId");
        Intrinsics.checkNotNullParameter(str14, "displayModules");
        Intrinsics.checkNotNullParameter(str15, "visualAnnotationsStatus");
        Intrinsics.checkNotNullParameter(str16, "visualAnnotations");
        Intrinsics.checkNotNullParameter(str17, "answerJsonWithReferences");
        this.id = j;
        this.questionId = str;
        this.answerId = str2;
        this.fromAnswerId = str3;
        this.attemptNo = i;
        this.status = i2;
        this.questionType = i3;
        this.renderType = str4;
        this.streamContent = str5;
        this.thinking = str6;
        this.selectedTags = str7;
        this.userInput = str8;
        this.imageUrls = str9;
        this.feedback = str10;
        this.answerDisplayModel = str11;
        this.createdAt = j2;
        this.updatedAt = j3;
        this.extra = str12;
        this.schemaVersion = i4;
        this.isLegacyData = i5;
        this.solveLanguage = str13;
        this.displayModules = str14;
        this.hasHighlightAnnotation = z;
        this.visualAnnotationsStatus = str15;
        this.visualAnnotations = str16;
        this.answerJsonWithReferences = str17;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getThinking() {
        return this.thinking;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSelectedTags() {
        return this.selectedTags;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getUserInput() {
        return this.userInput;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getImageUrls() {
        return this.imageUrls;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getFeedback() {
        return this.feedback;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getAnswerDisplayModel() {
        return this.answerDisplayModel;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getExtra() {
        return this.extra;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final int getSchemaVersion() {
        return this.schemaVersion;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getQuestionId() {
        return this.questionId;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final int getIsLegacyData() {
        return this.isLegacyData;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getSolveLanguage() {
        return this.solveLanguage;
    }

    @NotNull
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getDisplayModules() {
        return this.displayModules;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final boolean getHasHighlightAnnotation() {
        return this.hasHighlightAnnotation;
    }

    @NotNull
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getVisualAnnotationsStatus() {
        return this.visualAnnotationsStatus;
    }

    @NotNull
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getVisualAnnotations() {
        return this.visualAnnotations;
    }

    @NotNull
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getAnswerJsonWithReferences() {
        return this.answerJsonWithReferences;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAnswerId() {
        return this.answerId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFromAnswerId() {
        return this.fromAnswerId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getAttemptNo() {
        return this.attemptNo;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getQuestionType() {
        return this.questionType;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRenderType() {
        return this.renderType;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getStreamContent() {
        return this.streamContent;
    }

    @NotNull
    public final AnswerAttemptEntity copy(long id, @NotNull String questionId, @NotNull String answerId, @Nullable String fromAnswerId, int attemptNo, int status, int questionType, @Nullable String renderType, @Nullable String streamContent, @Nullable String thinking, @Nullable String selectedTags, @Nullable String userInput, @Nullable String imageUrls, @Nullable String feedback, @Nullable String answerDisplayModel, long createdAt, long updatedAt, @Nullable String extra, int schemaVersion, int isLegacyData, @Nullable String solveLanguage, @NotNull String displayModules, boolean hasHighlightAnnotation, @NotNull String visualAnnotationsStatus, @NotNull String visualAnnotations, @NotNull String answerJsonWithReferences) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        Intrinsics.checkNotNullParameter(displayModules, "displayModules");
        Intrinsics.checkNotNullParameter(visualAnnotationsStatus, "visualAnnotationsStatus");
        Intrinsics.checkNotNullParameter(visualAnnotations, "visualAnnotations");
        Intrinsics.checkNotNullParameter(answerJsonWithReferences, "answerJsonWithReferences");
        return new AnswerAttemptEntity(id, questionId, answerId, fromAnswerId, attemptNo, status, questionType, renderType, streamContent, thinking, selectedTags, userInput, imageUrls, feedback, answerDisplayModel, createdAt, updatedAt, extra, schemaVersion, isLegacyData, solveLanguage, displayModules, hasHighlightAnnotation, visualAnnotationsStatus, visualAnnotations, answerJsonWithReferences);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnswerAttemptEntity)) {
            return false;
        }
        AnswerAttemptEntity answerAttemptEntity = (AnswerAttemptEntity) other;
        return this.id == answerAttemptEntity.id && Intrinsics.areEqual(this.questionId, answerAttemptEntity.questionId) && Intrinsics.areEqual(this.answerId, answerAttemptEntity.answerId) && Intrinsics.areEqual(this.fromAnswerId, answerAttemptEntity.fromAnswerId) && this.attemptNo == answerAttemptEntity.attemptNo && this.status == answerAttemptEntity.status && this.questionType == answerAttemptEntity.questionType && Intrinsics.areEqual(this.renderType, answerAttemptEntity.renderType) && Intrinsics.areEqual(this.streamContent, answerAttemptEntity.streamContent) && Intrinsics.areEqual(this.thinking, answerAttemptEntity.thinking) && Intrinsics.areEqual(this.selectedTags, answerAttemptEntity.selectedTags) && Intrinsics.areEqual(this.userInput, answerAttemptEntity.userInput) && Intrinsics.areEqual(this.imageUrls, answerAttemptEntity.imageUrls) && Intrinsics.areEqual(this.feedback, answerAttemptEntity.feedback) && Intrinsics.areEqual(this.answerDisplayModel, answerAttemptEntity.answerDisplayModel) && this.createdAt == answerAttemptEntity.createdAt && this.updatedAt == answerAttemptEntity.updatedAt && Intrinsics.areEqual(this.extra, answerAttemptEntity.extra) && this.schemaVersion == answerAttemptEntity.schemaVersion && this.isLegacyData == answerAttemptEntity.isLegacyData && Intrinsics.areEqual(this.solveLanguage, answerAttemptEntity.solveLanguage) && Intrinsics.areEqual(this.displayModules, answerAttemptEntity.displayModules) && this.hasHighlightAnnotation == answerAttemptEntity.hasHighlightAnnotation && Intrinsics.areEqual(this.visualAnnotationsStatus, answerAttemptEntity.visualAnnotationsStatus) && Intrinsics.areEqual(this.visualAnnotations, answerAttemptEntity.visualAnnotations) && Intrinsics.areEqual(this.answerJsonWithReferences, answerAttemptEntity.answerJsonWithReferences);
    }

    @Nullable
    public final String getAnswerDisplayModel() {
        return this.answerDisplayModel;
    }

    @NotNull
    public final String getAnswerId() {
        return this.answerId;
    }

    @NotNull
    public final String getAnswerJsonWithReferences() {
        return this.answerJsonWithReferences;
    }

    public final int getAttemptNo() {
        return this.attemptNo;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    @NotNull
    public final String getDisplayModules() {
        return this.displayModules;
    }

    @Nullable
    public final String getExtra() {
        return this.extra;
    }

    @Nullable
    public final String getFeedback() {
        return this.feedback;
    }

    @Nullable
    public final String getFromAnswerId() {
        return this.fromAnswerId;
    }

    public final boolean getHasHighlightAnnotation() {
        return this.hasHighlightAnnotation;
    }

    public final long getId() {
        return this.id;
    }

    @Nullable
    public final String getImageUrls() {
        return this.imageUrls;
    }

    @NotNull
    public final String getQuestionId() {
        return this.questionId;
    }

    public final int getQuestionType() {
        return this.questionType;
    }

    @Nullable
    public final String getRenderType() {
        return this.renderType;
    }

    public final int getSchemaVersion() {
        return this.schemaVersion;
    }

    @Nullable
    public final String getSelectedTags() {
        return this.selectedTags;
    }

    @Nullable
    public final String getSolveLanguage() {
        return this.solveLanguage;
    }

    public final int getStatus() {
        return this.status;
    }

    @Nullable
    public final String getStreamContent() {
        return this.streamContent;
    }

    @Nullable
    public final String getThinking() {
        return this.thinking;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    @Nullable
    public final String getUserInput() {
        return this.userInput;
    }

    @NotNull
    public final String getVisualAnnotations() {
        return this.visualAnnotations;
    }

    @NotNull
    public final String getVisualAnnotationsStatus() {
        return this.visualAnnotationsStatus;
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.id) * 31) + this.questionId.hashCode()) * 31) + this.answerId.hashCode()) * 31;
        String str = this.fromAnswerId;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.attemptNo)) * 31) + Integer.hashCode(this.status)) * 31) + Integer.hashCode(this.questionType)) * 31;
        String str2 = this.renderType;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.streamContent;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.thinking;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.selectedTags;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.userInput;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.imageUrls;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.feedback;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.answerDisplayModel;
        int iHashCode10 = (((((iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31) + Long.hashCode(this.createdAt)) * 31) + Long.hashCode(this.updatedAt)) * 31;
        String str10 = this.extra;
        int iHashCode11 = (((((iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31) + Integer.hashCode(this.schemaVersion)) * 31) + Integer.hashCode(this.isLegacyData)) * 31;
        String str11 = this.solveLanguage;
        return ((((((((((iHashCode11 + (str11 != null ? str11.hashCode() : 0)) * 31) + this.displayModules.hashCode()) * 31) + Boolean.hashCode(this.hasHighlightAnnotation)) * 31) + this.visualAnnotationsStatus.hashCode()) * 31) + this.visualAnnotations.hashCode()) * 31) + this.answerJsonWithReferences.hashCode();
    }

    public final int isLegacyData() {
        return this.isLegacyData;
    }

    @NotNull
    public String toString() {
        return "AnswerAttemptEntity(id=" + this.id + ", questionId=" + this.questionId + ", answerId=" + this.answerId + ", fromAnswerId=" + this.fromAnswerId + ", attemptNo=" + this.attemptNo + ", status=" + this.status + ", questionType=" + this.questionType + ", renderType=" + this.renderType + ", streamContent=" + this.streamContent + ", thinking=" + this.thinking + ", selectedTags=" + this.selectedTags + ", userInput=" + this.userInput + ", imageUrls=" + this.imageUrls + ", feedback=" + this.feedback + ", answerDisplayModel=" + this.answerDisplayModel + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ", extra=" + this.extra + ", schemaVersion=" + this.schemaVersion + ", isLegacyData=" + this.isLegacyData + ", solveLanguage=" + this.solveLanguage + ", displayModules=" + this.displayModules + ", hasHighlightAnnotation=" + this.hasHighlightAnnotation + ", visualAnnotationsStatus=" + this.visualAnnotationsStatus + ", visualAnnotations=" + this.visualAnnotations + ", answerJsonWithReferences=" + this.answerJsonWithReferences + ")";
    }

    public /* synthetic */ AnswerAttemptEntity(long j, String str, String str2, String str3, int i, int i2, int i3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, long j2, long j3, String str12, int i4, int i5, String str13, String str14, boolean z, String str15, String str16, String str17, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? 0L : j, str, str2, (i6 & 8) != 0 ? null : str3, i, (i6 & 32) != 0 ? 1 : i2, (i6 & 64) != 0 ? 0 : i3, (i6 & 128) != 0 ? null : str4, (i6 & 256) != 0 ? null : str5, (i6 & 512) != 0 ? null : str6, (i6 & 1024) != 0 ? null : str7, (i6 & MetaAppDataContract.PROPERTY_MAX_LENGTH) != 0 ? null : str8, (i6 & 4096) != 0 ? null : str9, (i6 & 8192) != 0 ? null : str10, (i6 & 16384) != 0 ? null : str11, (32768 & i6) != 0 ? System.currentTimeMillis() : j2, (65536 & i6) != 0 ? System.currentTimeMillis() : j3, (131072 & i6) != 0 ? null : str12, (262144 & i6) != 0 ? 1 : i4, (524288 & i6) != 0 ? 0 : i5, (1048576 & i6) != 0 ? null : str13, (2097152 & i6) != 0 ? "[]" : str14, (4194304 & i6) != 0 ? false : z, (8388608 & i6) != 0 ? QuestionStatusFieldMapper.VIDEO_STATUS_NOT_STARTED : str15, (16777216 & i6) != 0 ? "[]" : str16, (i6 & 33554432) != 0 ? "" : str17);
    }
}
