package com.mathsolvenow.panda.data.model.bean;

import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AskRequestData.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003Jk\u0010$\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0006HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013¨\u0006+"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/AskRequestData;", "", "conversations", "", "Lcom/mathsolvenow/panda/data/model/bean/Conversation;", "deviceId", "", "instrusction", "language", "curLanguage", "questionContent", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "answerId", "sessionId", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getConversations", "()Ljava/util/List;", "getDeviceId", "()Ljava/lang/String;", "getInstrusction", "getLanguage", "getCurLanguage", "getQuestionContent", "getQuestionId", "getAnswerId", "getSessionId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AskRequestData {

    @NotNull
    private final String answerId;

    @NotNull
    private final List<Conversation> conversations;

    @NotNull
    private final String curLanguage;

    @NotNull
    private final String deviceId;

    @Nullable
    private final String instrusction;

    @NotNull
    private final String language;

    @NotNull
    private final String questionContent;

    @NotNull
    private final String questionId;

    @NotNull
    private final String sessionId;

    public AskRequestData(@NotNull List<Conversation> list, @NotNull String str, @Nullable String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8) {
        Intrinsics.checkNotNullParameter(list, "conversations");
        Intrinsics.checkNotNullParameter(str, "deviceId");
        Intrinsics.checkNotNullParameter(str3, "language");
        Intrinsics.checkNotNullParameter(str4, "curLanguage");
        Intrinsics.checkNotNullParameter(str5, "questionContent");
        Intrinsics.checkNotNullParameter(str6, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(str7, "answerId");
        Intrinsics.checkNotNullParameter(str8, "sessionId");
        this.conversations = list;
        this.deviceId = str;
        this.instrusction = str2;
        this.language = str3;
        this.curLanguage = str4;
        this.questionContent = str5;
        this.questionId = str6;
        this.answerId = str7;
        this.sessionId = str8;
    }

    @NotNull
    public final List<Conversation> component1() {
        return this.conversations;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getInstrusction() {
        return this.instrusction;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCurLanguage() {
        return this.curLanguage;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getQuestionContent() {
        return this.questionContent;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getQuestionId() {
        return this.questionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAnswerId() {
        return this.answerId;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    public final AskRequestData copy(@NotNull List<Conversation> conversations, @NotNull String deviceId, @Nullable String instrusction, @NotNull String language, @NotNull String curLanguage, @NotNull String questionContent, @NotNull String questionId, @NotNull String answerId, @NotNull String sessionId) {
        Intrinsics.checkNotNullParameter(conversations, "conversations");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(curLanguage, "curLanguage");
        Intrinsics.checkNotNullParameter(questionContent, "questionContent");
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return new AskRequestData(conversations, deviceId, instrusction, language, curLanguage, questionContent, questionId, answerId, sessionId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AskRequestData)) {
            return false;
        }
        AskRequestData askRequestData = (AskRequestData) other;
        return Intrinsics.areEqual(this.conversations, askRequestData.conversations) && Intrinsics.areEqual(this.deviceId, askRequestData.deviceId) && Intrinsics.areEqual(this.instrusction, askRequestData.instrusction) && Intrinsics.areEqual(this.language, askRequestData.language) && Intrinsics.areEqual(this.curLanguage, askRequestData.curLanguage) && Intrinsics.areEqual(this.questionContent, askRequestData.questionContent) && Intrinsics.areEqual(this.questionId, askRequestData.questionId) && Intrinsics.areEqual(this.answerId, askRequestData.answerId) && Intrinsics.areEqual(this.sessionId, askRequestData.sessionId);
    }

    @NotNull
    public final String getAnswerId() {
        return this.answerId;
    }

    @NotNull
    public final List<Conversation> getConversations() {
        return this.conversations;
    }

    @NotNull
    public final String getCurLanguage() {
        return this.curLanguage;
    }

    @NotNull
    public final String getDeviceId() {
        return this.deviceId;
    }

    @Nullable
    public final String getInstrusction() {
        return this.instrusction;
    }

    @NotNull
    public final String getLanguage() {
        return this.language;
    }

    @NotNull
    public final String getQuestionContent() {
        return this.questionContent;
    }

    @NotNull
    public final String getQuestionId() {
        return this.questionId;
    }

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        int iHashCode = ((this.conversations.hashCode() * 31) + this.deviceId.hashCode()) * 31;
        String str = this.instrusction;
        return ((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.language.hashCode()) * 31) + this.curLanguage.hashCode()) * 31) + this.questionContent.hashCode()) * 31) + this.questionId.hashCode()) * 31) + this.answerId.hashCode()) * 31) + this.sessionId.hashCode();
    }

    @NotNull
    public String toString() {
        return "AskRequestData(conversations=" + this.conversations + ", deviceId=" + this.deviceId + ", instrusction=" + this.instrusction + ", language=" + this.language + ", curLanguage=" + this.curLanguage + ", questionContent=" + this.questionContent + ", questionId=" + this.questionId + ", answerId=" + this.answerId + ", sessionId=" + this.sessionId + ")";
    }

    public /* synthetic */ AskRequestData(List list, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, str, (i & 4) != 0 ? "" : str2, str3, str4, str5, str6, str7, str8);
    }
}
