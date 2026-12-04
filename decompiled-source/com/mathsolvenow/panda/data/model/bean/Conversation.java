package com.mathsolvenow.panda.data.model.bean;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AskRequestData.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/Conversation;", "", "conversationId", "", "messages", "", "Lcom/mathsolvenow/panda/data/model/bean/Message;", "stepOrAnswer", "Lcom/mathsolvenow/panda/data/model/bean/StepOrAnswer;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/mathsolvenow/panda/data/model/bean/StepOrAnswer;)V", "getConversationId", "()Ljava/lang/String;", "getMessages", "()Ljava/util/List;", "getStepOrAnswer", "()Lcom/mathsolvenow/panda/data/model/bean/StepOrAnswer;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Conversation {

    @NotNull
    private final String conversationId;

    @NotNull
    private final List<Message> messages;

    @Nullable
    private final StepOrAnswer stepOrAnswer;

    public Conversation(@NotNull String str, @NotNull List<Message> list, @Nullable StepOrAnswer stepOrAnswer) {
        Intrinsics.checkNotNullParameter(str, "conversationId");
        Intrinsics.checkNotNullParameter(list, "messages");
        this.conversationId = str;
        this.messages = list;
        this.stepOrAnswer = stepOrAnswer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Conversation copy$default(Conversation conversation, String str, List list, StepOrAnswer stepOrAnswer, int i, Object obj) {
        if ((i & 1) != 0) {
            str = conversation.conversationId;
        }
        if ((i & 2) != 0) {
            list = conversation.messages;
        }
        if ((i & 4) != 0) {
            stepOrAnswer = conversation.stepOrAnswer;
        }
        return conversation.copy(str, list, stepOrAnswer);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    @NotNull
    public final List<Message> component2() {
        return this.messages;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StepOrAnswer getStepOrAnswer() {
        return this.stepOrAnswer;
    }

    @NotNull
    public final Conversation copy(@NotNull String conversationId, @NotNull List<Message> messages, @Nullable StepOrAnswer stepOrAnswer) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(messages, "messages");
        return new Conversation(conversationId, messages, stepOrAnswer);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Conversation)) {
            return false;
        }
        Conversation conversation = (Conversation) other;
        return Intrinsics.areEqual(this.conversationId, conversation.conversationId) && Intrinsics.areEqual(this.messages, conversation.messages) && Intrinsics.areEqual(this.stepOrAnswer, conversation.stepOrAnswer);
    }

    @NotNull
    public final String getConversationId() {
        return this.conversationId;
    }

    @NotNull
    public final List<Message> getMessages() {
        return this.messages;
    }

    @Nullable
    public final StepOrAnswer getStepOrAnswer() {
        return this.stepOrAnswer;
    }

    public int hashCode() {
        int iHashCode = ((this.conversationId.hashCode() * 31) + this.messages.hashCode()) * 31;
        StepOrAnswer stepOrAnswer = this.stepOrAnswer;
        return iHashCode + (stepOrAnswer == null ? 0 : stepOrAnswer.hashCode());
    }

    @NotNull
    public String toString() {
        return "Conversation(conversationId=" + this.conversationId + ", messages=" + this.messages + ", stepOrAnswer=" + this.stepOrAnswer + ")";
    }
}
