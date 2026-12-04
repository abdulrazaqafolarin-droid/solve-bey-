package com.mathsolvenow.panda.data.model.bean;

import com.mathsolvenow.panda.data.model.entity.ProblemMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AskRequestData.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/MessageUiEvent;", "", "<init>", "()V", "StartRequest", "AppendContent", "StreamDone", "StreamError", "StreamInterrupted", "Lcom/mathsolvenow/panda/data/model/bean/MessageUiEvent$AppendContent;", "Lcom/mathsolvenow/panda/data/model/bean/MessageUiEvent$StartRequest;", "Lcom/mathsolvenow/panda/data/model/bean/MessageUiEvent$StreamDone;", "Lcom/mathsolvenow/panda/data/model/bean/MessageUiEvent$StreamError;", "Lcom/mathsolvenow/panda/data/model/bean/MessageUiEvent$StreamInterrupted;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class MessageUiEvent {

    /* JADX INFO: compiled from: AskRequestData.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/MessageUiEvent$AppendContent;", "Lcom/mathsolvenow/panda/data/model/bean/MessageUiEvent;", "message", "Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;", "contentChunk", "", "<init>", "(Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;Ljava/lang/String;)V", "getMessage", "()Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;", "getContentChunk", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AppendContent extends MessageUiEvent {

        @NotNull
        private final String contentChunk;

        @NotNull
        private final ProblemMessage message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AppendContent(@NotNull ProblemMessage problemMessage, @NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(problemMessage, "message");
            Intrinsics.checkNotNullParameter(str, "contentChunk");
            this.message = problemMessage;
            this.contentChunk = str;
        }

        public static /* synthetic */ AppendContent copy$default(AppendContent appendContent, ProblemMessage problemMessage, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                problemMessage = appendContent.message;
            }
            if ((i & 2) != 0) {
                str = appendContent.contentChunk;
            }
            return appendContent.copy(problemMessage, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ProblemMessage getMessage() {
            return this.message;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getContentChunk() {
            return this.contentChunk;
        }

        @NotNull
        public final AppendContent copy(@NotNull ProblemMessage message, @NotNull String contentChunk) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(contentChunk, "contentChunk");
            return new AppendContent(message, contentChunk);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AppendContent)) {
                return false;
            }
            AppendContent appendContent = (AppendContent) other;
            return Intrinsics.areEqual(this.message, appendContent.message) && Intrinsics.areEqual(this.contentChunk, appendContent.contentChunk);
        }

        @NotNull
        public final String getContentChunk() {
            return this.contentChunk;
        }

        @NotNull
        public final ProblemMessage getMessage() {
            return this.message;
        }

        public int hashCode() {
            return (this.message.hashCode() * 31) + this.contentChunk.hashCode();
        }

        @NotNull
        public String toString() {
            return "AppendContent(message=" + this.message + ", contentChunk=" + this.contentChunk + ")";
        }
    }

    /* JADX INFO: compiled from: AskRequestData.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/MessageUiEvent$StartRequest;", "Lcom/mathsolvenow/panda/data/model/bean/MessageUiEvent;", "message", "Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;", "<init>", "(Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;)V", "getMessage", "()Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class StartRequest extends MessageUiEvent {

        @NotNull
        private final ProblemMessage message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StartRequest(@NotNull ProblemMessage problemMessage) {
            super(null);
            Intrinsics.checkNotNullParameter(problemMessage, "message");
            this.message = problemMessage;
        }

        public static /* synthetic */ StartRequest copy$default(StartRequest startRequest, ProblemMessage problemMessage, int i, Object obj) {
            if ((i & 1) != 0) {
                problemMessage = startRequest.message;
            }
            return startRequest.copy(problemMessage);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ProblemMessage getMessage() {
            return this.message;
        }

        @NotNull
        public final StartRequest copy(@NotNull ProblemMessage message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new StartRequest(message);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StartRequest) && Intrinsics.areEqual(this.message, ((StartRequest) other).message);
        }

        @NotNull
        public final ProblemMessage getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        @NotNull
        public String toString() {
            return "StartRequest(message=" + this.message + ")";
        }
    }

    /* JADX INFO: compiled from: AskRequestData.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/MessageUiEvent$StreamDone;", "Lcom/mathsolvenow/panda/data/model/bean/MessageUiEvent;", "message", "Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;", "<init>", "(Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;)V", "getMessage", "()Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class StreamDone extends MessageUiEvent {

        @NotNull
        private final ProblemMessage message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StreamDone(@NotNull ProblemMessage problemMessage) {
            super(null);
            Intrinsics.checkNotNullParameter(problemMessage, "message");
            this.message = problemMessage;
        }

        public static /* synthetic */ StreamDone copy$default(StreamDone streamDone, ProblemMessage problemMessage, int i, Object obj) {
            if ((i & 1) != 0) {
                problemMessage = streamDone.message;
            }
            return streamDone.copy(problemMessage);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ProblemMessage getMessage() {
            return this.message;
        }

        @NotNull
        public final StreamDone copy(@NotNull ProblemMessage message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new StreamDone(message);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StreamDone) && Intrinsics.areEqual(this.message, ((StreamDone) other).message);
        }

        @NotNull
        public final ProblemMessage getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        @NotNull
        public String toString() {
            return "StreamDone(message=" + this.message + ")";
        }
    }

    /* JADX INFO: compiled from: AskRequestData.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/MessageUiEvent$StreamError;", "Lcom/mathsolvenow/panda/data/model/bean/MessageUiEvent;", "message", "Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;", "errorMsg", "", "<init>", "(Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;Ljava/lang/String;)V", "getMessage", "()Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;", "getErrorMsg", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class StreamError extends MessageUiEvent {

        @Nullable
        private final String errorMsg;

        @NotNull
        private final ProblemMessage message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StreamError(@NotNull ProblemMessage problemMessage, @Nullable String str) {
            super(null);
            Intrinsics.checkNotNullParameter(problemMessage, "message");
            this.message = problemMessage;
            this.errorMsg = str;
        }

        public static /* synthetic */ StreamError copy$default(StreamError streamError, ProblemMessage problemMessage, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                problemMessage = streamError.message;
            }
            if ((i & 2) != 0) {
                str = streamError.errorMsg;
            }
            return streamError.copy(problemMessage, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ProblemMessage getMessage() {
            return this.message;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getErrorMsg() {
            return this.errorMsg;
        }

        @NotNull
        public final StreamError copy(@NotNull ProblemMessage message, @Nullable String errorMsg) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new StreamError(message, errorMsg);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StreamError)) {
                return false;
            }
            StreamError streamError = (StreamError) other;
            return Intrinsics.areEqual(this.message, streamError.message) && Intrinsics.areEqual(this.errorMsg, streamError.errorMsg);
        }

        @Nullable
        public final String getErrorMsg() {
            return this.errorMsg;
        }

        @NotNull
        public final ProblemMessage getMessage() {
            return this.message;
        }

        public int hashCode() {
            int iHashCode = this.message.hashCode() * 31;
            String str = this.errorMsg;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "StreamError(message=" + this.message + ", errorMsg=" + this.errorMsg + ")";
        }
    }

    /* JADX INFO: compiled from: AskRequestData.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/MessageUiEvent$StreamInterrupted;", "Lcom/mathsolvenow/panda/data/model/bean/MessageUiEvent;", "message", "Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;", "<init>", "(Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;)V", "getMessage", "()Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class StreamInterrupted extends MessageUiEvent {

        @NotNull
        private final ProblemMessage message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StreamInterrupted(@NotNull ProblemMessage problemMessage) {
            super(null);
            Intrinsics.checkNotNullParameter(problemMessage, "message");
            this.message = problemMessage;
        }

        public static /* synthetic */ StreamInterrupted copy$default(StreamInterrupted streamInterrupted, ProblemMessage problemMessage, int i, Object obj) {
            if ((i & 1) != 0) {
                problemMessage = streamInterrupted.message;
            }
            return streamInterrupted.copy(problemMessage);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ProblemMessage getMessage() {
            return this.message;
        }

        @NotNull
        public final StreamInterrupted copy(@NotNull ProblemMessage message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new StreamInterrupted(message);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StreamInterrupted) && Intrinsics.areEqual(this.message, ((StreamInterrupted) other).message);
        }

        @NotNull
        public final ProblemMessage getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        @NotNull
        public String toString() {
            return "StreamInterrupted(message=" + this.message + ")";
        }
    }

    public /* synthetic */ MessageUiEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private MessageUiEvent() {
    }
}
