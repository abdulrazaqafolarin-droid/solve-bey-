package com.mathsolvenow.panda.ui.detail.v9;

import androidx.annotation.Keep;
import com.mathsolvenow.panda.ui.detail.GraphActivity;
import com.mathsolvenow.panda.ui.detail.RawGraphData;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveDetailV9Event.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event;", "", "<init>", "()V", "InitEvent", "OcrEvent", "QuestionTypeEvent", "ThinkingEvent", "SolvingEvent", "DoneEvent", "ErrorEvent", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$DoneEvent;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$ErrorEvent;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$InitEvent;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$OcrEvent;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$QuestionTypeEvent;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$ThinkingEvent;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class SolveDetailV9Event {

    /* JADX INFO: compiled from: SolveDetailV9Event.kt */
    @Keep
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$DoneEvent;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event;", "timestamp", "", "<init>", "(J)V", "getTimestamp", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DoneEvent extends SolveDetailV9Event {
        private final long timestamp;

        public DoneEvent() {
            this(0L, 1, null);
        }

        public static /* synthetic */ DoneEvent copy$default(DoneEvent doneEvent, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = doneEvent.timestamp;
            }
            return doneEvent.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getTimestamp() {
            return this.timestamp;
        }

        @NotNull
        public final DoneEvent copy(long timestamp) {
            return new DoneEvent(timestamp);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DoneEvent) && this.timestamp == ((DoneEvent) other).timestamp;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        public int hashCode() {
            return Long.hashCode(this.timestamp);
        }

        @NotNull
        public String toString() {
            return "DoneEvent(timestamp=" + this.timestamp + ")";
        }

        public /* synthetic */ DoneEvent(long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? System.currentTimeMillis() : j);
        }

        public DoneEvent(long j) {
            super(null);
            this.timestamp = j;
        }
    }

    /* JADX INFO: compiled from: SolveDetailV9Event.kt */
    @Keep
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$InitEvent;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event;", "renderStyle", "", "<init>", "(Ljava/lang/String;)V", "getRenderStyle", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class InitEvent extends SolveDetailV9Event {

        @NotNull
        private final String renderStyle;

        /* JADX WARN: Illegal instructions before constructor call */
        public InitEvent() {
            String str = null;
            this(str, 1, str);
        }

        public static /* synthetic */ InitEvent copy$default(InitEvent initEvent, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = initEvent.renderStyle;
            }
            return initEvent.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getRenderStyle() {
            return this.renderStyle;
        }

        @NotNull
        public final InitEvent copy(@NotNull String renderStyle) {
            Intrinsics.checkNotNullParameter(renderStyle, "renderStyle");
            return new InitEvent(renderStyle);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InitEvent) && Intrinsics.areEqual(this.renderStyle, ((InitEvent) other).renderStyle);
        }

        @NotNull
        public final String getRenderStyle() {
            return this.renderStyle;
        }

        public int hashCode() {
            return this.renderStyle.hashCode();
        }

        @NotNull
        public String toString() {
            return "InitEvent(renderStyle=" + this.renderStyle + ")";
        }

        public /* synthetic */ InitEvent(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "v9" : str);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InitEvent(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "renderStyle");
            this.renderStyle = str;
        }
    }

    /* JADX INFO: compiled from: SolveDetailV9Event.kt */
    @Keep
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J5\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\bHÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$OcrEvent;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event;", "questionText", "", "isImageSolve", "", "imageUrl", "autoRotateDegrees", "", "<init>", "(Ljava/lang/String;ZLjava/lang/String;I)V", "getQuestionText", "()Ljava/lang/String;", "()Z", "getImageUrl", "getAutoRotateDegrees", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OcrEvent extends SolveDetailV9Event {
        private final int autoRotateDegrees;

        @Nullable
        private final String imageUrl;
        private final boolean isImageSolve;

        @Nullable
        private final String questionText;

        public /* synthetic */ OcrEvent(String str, boolean z, String str2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? false : z, str2, (i2 & 8) != 0 ? 0 : i);
        }

        public static /* synthetic */ OcrEvent copy$default(OcrEvent ocrEvent, String str, boolean z, String str2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = ocrEvent.questionText;
            }
            if ((i2 & 2) != 0) {
                z = ocrEvent.isImageSolve;
            }
            if ((i2 & 4) != 0) {
                str2 = ocrEvent.imageUrl;
            }
            if ((i2 & 8) != 0) {
                i = ocrEvent.autoRotateDegrees;
            }
            return ocrEvent.copy(str, z, str2, i);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getQuestionText() {
            return this.questionText;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsImageSolve() {
            return this.isImageSolve;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getImageUrl() {
            return this.imageUrl;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getAutoRotateDegrees() {
            return this.autoRotateDegrees;
        }

        @NotNull
        public final OcrEvent copy(@Nullable String questionText, boolean isImageSolve, @Nullable String imageUrl, int autoRotateDegrees) {
            return new OcrEvent(questionText, isImageSolve, imageUrl, autoRotateDegrees);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OcrEvent)) {
                return false;
            }
            OcrEvent ocrEvent = (OcrEvent) other;
            return Intrinsics.areEqual(this.questionText, ocrEvent.questionText) && this.isImageSolve == ocrEvent.isImageSolve && Intrinsics.areEqual(this.imageUrl, ocrEvent.imageUrl) && this.autoRotateDegrees == ocrEvent.autoRotateDegrees;
        }

        public final int getAutoRotateDegrees() {
            return this.autoRotateDegrees;
        }

        @Nullable
        public final String getImageUrl() {
            return this.imageUrl;
        }

        @Nullable
        public final String getQuestionText() {
            return this.questionText;
        }

        public int hashCode() {
            String str = this.questionText;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.isImageSolve)) * 31;
            String str2 = this.imageUrl;
            return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.autoRotateDegrees);
        }

        public final boolean isImageSolve() {
            return this.isImageSolve;
        }

        @NotNull
        public String toString() {
            return "OcrEvent(questionText=" + this.questionText + ", isImageSolve=" + this.isImageSolve + ", imageUrl=" + this.imageUrl + ", autoRotateDegrees=" + this.autoRotateDegrees + ")";
        }

        public OcrEvent(@Nullable String str, boolean z, @Nullable String str2, int i) {
            super(null);
            this.questionText = str;
            this.isImageSolve = z;
            this.imageUrl = str2;
            this.autoRotateDegrees = i;
        }
    }

    /* JADX INFO: compiled from: SolveDetailV9Event.kt */
    @Keep
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000fHÆ\u0003J\u0089\u0001\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u00072\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000fHÆ\u0001J\u0013\u0010)\u001a\u00020\u00072\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006/"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$QuestionTypeEvent;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event;", "questionCategory", "", "realSubject", "subject", "isSmallQuestions", "", "hasThinking", "isGraph", "isCodeGraph", "completeness", "language", "hasHighlightAnnotation", "displayModules", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZLjava/lang/String;Ljava/lang/String;ZLjava/util/List;)V", "getQuestionCategory", "()Ljava/lang/String;", "getRealSubject", "getSubject", "()Z", "getHasThinking", "getCompleteness", "getLanguage", "getHasHighlightAnnotation", "getDisplayModules", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class QuestionTypeEvent extends SolveDetailV9Event {

        @Nullable
        private final String completeness;

        @Nullable
        private final List<String> displayModules;
        private final boolean hasHighlightAnnotation;
        private final boolean hasThinking;
        private final boolean isCodeGraph;
        private final boolean isGraph;
        private final boolean isSmallQuestions;

        @Nullable
        private final String language;

        @Nullable
        private final String questionCategory;

        @Nullable
        private final String realSubject;

        @Nullable
        private final String subject;

        public /* synthetic */ QuestionTypeEvent(String str, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, String str4, String str5, boolean z5, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? false : z3, (i & 64) != 0 ? false : z4, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : str5, (i & 512) != 0 ? false : z5, (i & 1024) != 0 ? null : list);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getQuestionCategory() {
            return this.questionCategory;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final boolean getHasHighlightAnnotation() {
            return this.hasHighlightAnnotation;
        }

        @Nullable
        public final List<String> component11() {
            return this.displayModules;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getRealSubject() {
            return this.realSubject;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSubject() {
            return this.subject;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsSmallQuestions() {
            return this.isSmallQuestions;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getHasThinking() {
            return this.hasThinking;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getIsGraph() {
            return this.isGraph;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getIsCodeGraph() {
            return this.isCodeGraph;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getCompleteness() {
            return this.completeness;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        @NotNull
        public final QuestionTypeEvent copy(@Nullable String questionCategory, @Nullable String realSubject, @Nullable String subject, boolean isSmallQuestions, boolean hasThinking, boolean isGraph, boolean isCodeGraph, @Nullable String completeness, @Nullable String language, boolean hasHighlightAnnotation, @Nullable List<String> displayModules) {
            return new QuestionTypeEvent(questionCategory, realSubject, subject, isSmallQuestions, hasThinking, isGraph, isCodeGraph, completeness, language, hasHighlightAnnotation, displayModules);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QuestionTypeEvent)) {
                return false;
            }
            QuestionTypeEvent questionTypeEvent = (QuestionTypeEvent) other;
            return Intrinsics.areEqual(this.questionCategory, questionTypeEvent.questionCategory) && Intrinsics.areEqual(this.realSubject, questionTypeEvent.realSubject) && Intrinsics.areEqual(this.subject, questionTypeEvent.subject) && this.isSmallQuestions == questionTypeEvent.isSmallQuestions && this.hasThinking == questionTypeEvent.hasThinking && this.isGraph == questionTypeEvent.isGraph && this.isCodeGraph == questionTypeEvent.isCodeGraph && Intrinsics.areEqual(this.completeness, questionTypeEvent.completeness) && Intrinsics.areEqual(this.language, questionTypeEvent.language) && this.hasHighlightAnnotation == questionTypeEvent.hasHighlightAnnotation && Intrinsics.areEqual(this.displayModules, questionTypeEvent.displayModules);
        }

        @Nullable
        public final String getCompleteness() {
            return this.completeness;
        }

        @Nullable
        public final List<String> getDisplayModules() {
            return this.displayModules;
        }

        public final boolean getHasHighlightAnnotation() {
            return this.hasHighlightAnnotation;
        }

        public final boolean getHasThinking() {
            return this.hasThinking;
        }

        @Nullable
        public final String getLanguage() {
            return this.language;
        }

        @Nullable
        public final String getQuestionCategory() {
            return this.questionCategory;
        }

        @Nullable
        public final String getRealSubject() {
            return this.realSubject;
        }

        @Nullable
        public final String getSubject() {
            return this.subject;
        }

        public int hashCode() {
            String str = this.questionCategory;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.realSubject;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.subject;
            int iHashCode3 = (((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.isSmallQuestions)) * 31) + Boolean.hashCode(this.hasThinking)) * 31) + Boolean.hashCode(this.isGraph)) * 31) + Boolean.hashCode(this.isCodeGraph)) * 31;
            String str4 = this.completeness;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.language;
            int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + Boolean.hashCode(this.hasHighlightAnnotation)) * 31;
            List<String> list = this.displayModules;
            return iHashCode5 + (list != null ? list.hashCode() : 0);
        }

        public final boolean isCodeGraph() {
            return this.isCodeGraph;
        }

        public final boolean isGraph() {
            return this.isGraph;
        }

        public final boolean isSmallQuestions() {
            return this.isSmallQuestions;
        }

        @NotNull
        public String toString() {
            return "QuestionTypeEvent(questionCategory=" + this.questionCategory + ", realSubject=" + this.realSubject + ", subject=" + this.subject + ", isSmallQuestions=" + this.isSmallQuestions + ", hasThinking=" + this.hasThinking + ", isGraph=" + this.isGraph + ", isCodeGraph=" + this.isCodeGraph + ", completeness=" + this.completeness + ", language=" + this.language + ", hasHighlightAnnotation=" + this.hasHighlightAnnotation + ", displayModules=" + this.displayModules + ")";
        }

        public QuestionTypeEvent(@Nullable String str, @Nullable String str2, @Nullable String str3, boolean z, boolean z2, boolean z3, boolean z4, @Nullable String str4, @Nullable String str5, boolean z5, @Nullable List<String> list) {
            super(null);
            this.questionCategory = str;
            this.realSubject = str2;
            this.subject = str3;
            this.isSmallQuestions = z;
            this.hasThinking = z2;
            this.isGraph = z3;
            this.isCodeGraph = z4;
            this.completeness = str4;
            this.language = str5;
            this.hasHighlightAnnotation = z5;
            this.displayModules = list;
        }
    }

    /* JADX INFO: compiled from: SolveDetailV9Event.kt */
    @Keep
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event;", "<init>", "()V", "SolvingCompleteEvent", "SolvingQuestionSingleEvent", "SolvingQuestionMultipleEvent", "SolvingGraphEvent", "SolvingChartStepsEvent", "SolvingMarkdownEvent", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent$SolvingChartStepsEvent;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent$SolvingCompleteEvent;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent$SolvingGraphEvent;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent$SolvingMarkdownEvent;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent$SolvingQuestionMultipleEvent;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent$SolvingQuestionSingleEvent;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class SolvingEvent extends SolveDetailV9Event {

        /* JADX INFO: compiled from: SolveDetailV9Event.kt */
        @Keep
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent$SolvingChartStepsEvent;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent;", "rawJson", "", "<init>", "(Ljava/lang/String;)V", "getRawJson", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class SolvingChartStepsEvent extends SolvingEvent {

            @NotNull
            private final String rawJson;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SolvingChartStepsEvent(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "rawJson");
                this.rawJson = str;
            }

            public static /* synthetic */ SolvingChartStepsEvent copy$default(SolvingChartStepsEvent solvingChartStepsEvent, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = solvingChartStepsEvent.rawJson;
                }
                return solvingChartStepsEvent.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getRawJson() {
                return this.rawJson;
            }

            @NotNull
            public final SolvingChartStepsEvent copy(@NotNull String rawJson) {
                Intrinsics.checkNotNullParameter(rawJson, "rawJson");
                return new SolvingChartStepsEvent(rawJson);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SolvingChartStepsEvent) && Intrinsics.areEqual(this.rawJson, ((SolvingChartStepsEvent) other).rawJson);
            }

            @NotNull
            public final String getRawJson() {
                return this.rawJson;
            }

            public int hashCode() {
                return this.rawJson.hashCode();
            }

            @NotNull
            public String toString() {
                return "SolvingChartStepsEvent(rawJson=" + this.rawJson + ")";
            }
        }

        /* JADX INFO: compiled from: SolveDetailV9Event.kt */
        @Keep
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent$SolvingCompleteEvent;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent;", "solvingData", "Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;", "<init>", "(Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;)V", "getSolvingData", "()Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class SolvingCompleteEvent extends SolvingEvent {

            @Nullable
            private final V9SolvingData solvingData;

            /* JADX WARN: Illegal instructions before constructor call */
            public SolvingCompleteEvent() {
                V9SolvingData v9SolvingData = null;
                this(v9SolvingData, 1, v9SolvingData);
            }

            public static /* synthetic */ SolvingCompleteEvent copy$default(SolvingCompleteEvent solvingCompleteEvent, V9SolvingData v9SolvingData, int i, Object obj) {
                if ((i & 1) != 0) {
                    v9SolvingData = solvingCompleteEvent.solvingData;
                }
                return solvingCompleteEvent.copy(v9SolvingData);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final V9SolvingData getSolvingData() {
                return this.solvingData;
            }

            @NotNull
            public final SolvingCompleteEvent copy(@Nullable V9SolvingData solvingData) {
                return new SolvingCompleteEvent(solvingData);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SolvingCompleteEvent) && Intrinsics.areEqual(this.solvingData, ((SolvingCompleteEvent) other).solvingData);
            }

            @Nullable
            public final V9SolvingData getSolvingData() {
                return this.solvingData;
            }

            public int hashCode() {
                V9SolvingData v9SolvingData = this.solvingData;
                if (v9SolvingData == null) {
                    return 0;
                }
                return v9SolvingData.hashCode();
            }

            @NotNull
            public String toString() {
                return "SolvingCompleteEvent(solvingData=" + this.solvingData + ")";
            }

            public /* synthetic */ SolvingCompleteEvent(V9SolvingData v9SolvingData, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : v9SolvingData);
            }

            public SolvingCompleteEvent(@Nullable V9SolvingData v9SolvingData) {
                super(null);
                this.solvingData = v9SolvingData;
            }
        }

        /* JADX INFO: compiled from: SolveDetailV9Event.kt */
        @Keep
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent$SolvingGraphEvent;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent;", "markdownContent", "", GraphActivity.GRAPH_DATA, "Lcom/mathsolvenow/panda/ui/detail/RawGraphData;", "<init>", "(Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/RawGraphData;)V", "getMarkdownContent", "()Ljava/lang/String;", "getGraphData", "()Lcom/mathsolvenow/panda/ui/detail/RawGraphData;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class SolvingGraphEvent extends SolvingEvent {

            @Nullable
            private final RawGraphData graphData;

            @NotNull
            private final String markdownContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SolvingGraphEvent(@NotNull String str, @Nullable RawGraphData rawGraphData) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "markdownContent");
                this.markdownContent = str;
                this.graphData = rawGraphData;
            }

            public static /* synthetic */ SolvingGraphEvent copy$default(SolvingGraphEvent solvingGraphEvent, String str, RawGraphData rawGraphData, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = solvingGraphEvent.markdownContent;
                }
                if ((i & 2) != 0) {
                    rawGraphData = solvingGraphEvent.graphData;
                }
                return solvingGraphEvent.copy(str, rawGraphData);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMarkdownContent() {
                return this.markdownContent;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final RawGraphData getGraphData() {
                return this.graphData;
            }

            @NotNull
            public final SolvingGraphEvent copy(@NotNull String markdownContent, @Nullable RawGraphData graphData) {
                Intrinsics.checkNotNullParameter(markdownContent, "markdownContent");
                return new SolvingGraphEvent(markdownContent, graphData);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SolvingGraphEvent)) {
                    return false;
                }
                SolvingGraphEvent solvingGraphEvent = (SolvingGraphEvent) other;
                return Intrinsics.areEqual(this.markdownContent, solvingGraphEvent.markdownContent) && Intrinsics.areEqual(this.graphData, solvingGraphEvent.graphData);
            }

            @Nullable
            public final RawGraphData getGraphData() {
                return this.graphData;
            }

            @NotNull
            public final String getMarkdownContent() {
                return this.markdownContent;
            }

            public int hashCode() {
                int iHashCode = this.markdownContent.hashCode() * 31;
                RawGraphData rawGraphData = this.graphData;
                return iHashCode + (rawGraphData == null ? 0 : rawGraphData.hashCode());
            }

            @NotNull
            public String toString() {
                return "SolvingGraphEvent(markdownContent=" + this.markdownContent + ", graphData=" + this.graphData + ")";
            }
        }

        /* JADX INFO: compiled from: SolveDetailV9Event.kt */
        @Keep
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent$SolvingMarkdownEvent;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent;", "content", "", "<init>", "(Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class SolvingMarkdownEvent extends SolvingEvent {

            @NotNull
            private final String content;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SolvingMarkdownEvent(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "content");
                this.content = str;
            }

            public static /* synthetic */ SolvingMarkdownEvent copy$default(SolvingMarkdownEvent solvingMarkdownEvent, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = solvingMarkdownEvent.content;
                }
                return solvingMarkdownEvent.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getContent() {
                return this.content;
            }

            @NotNull
            public final SolvingMarkdownEvent copy(@NotNull String content) {
                Intrinsics.checkNotNullParameter(content, "content");
                return new SolvingMarkdownEvent(content);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SolvingMarkdownEvent) && Intrinsics.areEqual(this.content, ((SolvingMarkdownEvent) other).content);
            }

            @NotNull
            public final String getContent() {
                return this.content;
            }

            public int hashCode() {
                return this.content.hashCode();
            }

            @NotNull
            public String toString() {
                return "SolvingMarkdownEvent(content=" + this.content + ")";
            }
        }

        /* JADX INFO: compiled from: SolveDetailV9Event.kt */
        @Keep
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent$SolvingQuestionMultipleEvent;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent;", "questionMultiple", "Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionMultiple;", "<init>", "(Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionMultiple;)V", "getQuestionMultiple", "()Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionMultiple;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class SolvingQuestionMultipleEvent extends SolvingEvent {

            @NotNull
            private final V9QuestionMultiple questionMultiple;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SolvingQuestionMultipleEvent(@NotNull V9QuestionMultiple v9QuestionMultiple) {
                super(null);
                Intrinsics.checkNotNullParameter(v9QuestionMultiple, "questionMultiple");
                this.questionMultiple = v9QuestionMultiple;
            }

            public static /* synthetic */ SolvingQuestionMultipleEvent copy$default(SolvingQuestionMultipleEvent solvingQuestionMultipleEvent, V9QuestionMultiple v9QuestionMultiple, int i, Object obj) {
                if ((i & 1) != 0) {
                    v9QuestionMultiple = solvingQuestionMultipleEvent.questionMultiple;
                }
                return solvingQuestionMultipleEvent.copy(v9QuestionMultiple);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final V9QuestionMultiple getQuestionMultiple() {
                return this.questionMultiple;
            }

            @NotNull
            public final SolvingQuestionMultipleEvent copy(@NotNull V9QuestionMultiple questionMultiple) {
                Intrinsics.checkNotNullParameter(questionMultiple, "questionMultiple");
                return new SolvingQuestionMultipleEvent(questionMultiple);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SolvingQuestionMultipleEvent) && Intrinsics.areEqual(this.questionMultiple, ((SolvingQuestionMultipleEvent) other).questionMultiple);
            }

            @NotNull
            public final V9QuestionMultiple getQuestionMultiple() {
                return this.questionMultiple;
            }

            public int hashCode() {
                return this.questionMultiple.hashCode();
            }

            @NotNull
            public String toString() {
                return "SolvingQuestionMultipleEvent(questionMultiple=" + this.questionMultiple + ")";
            }
        }

        /* JADX INFO: compiled from: SolveDetailV9Event.kt */
        @Keep
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent$SolvingQuestionSingleEvent;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent;", "questionSingle", "Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionSingle;", "<init>", "(Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionSingle;)V", "getQuestionSingle", "()Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionSingle;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class SolvingQuestionSingleEvent extends SolvingEvent {

            @NotNull
            private final V9QuestionSingle questionSingle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SolvingQuestionSingleEvent(@NotNull V9QuestionSingle v9QuestionSingle) {
                super(null);
                Intrinsics.checkNotNullParameter(v9QuestionSingle, "questionSingle");
                this.questionSingle = v9QuestionSingle;
            }

            public static /* synthetic */ SolvingQuestionSingleEvent copy$default(SolvingQuestionSingleEvent solvingQuestionSingleEvent, V9QuestionSingle v9QuestionSingle, int i, Object obj) {
                if ((i & 1) != 0) {
                    v9QuestionSingle = solvingQuestionSingleEvent.questionSingle;
                }
                return solvingQuestionSingleEvent.copy(v9QuestionSingle);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final V9QuestionSingle getQuestionSingle() {
                return this.questionSingle;
            }

            @NotNull
            public final SolvingQuestionSingleEvent copy(@NotNull V9QuestionSingle questionSingle) {
                Intrinsics.checkNotNullParameter(questionSingle, "questionSingle");
                return new SolvingQuestionSingleEvent(questionSingle);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SolvingQuestionSingleEvent) && Intrinsics.areEqual(this.questionSingle, ((SolvingQuestionSingleEvent) other).questionSingle);
            }

            @NotNull
            public final V9QuestionSingle getQuestionSingle() {
                return this.questionSingle;
            }

            public int hashCode() {
                return this.questionSingle.hashCode();
            }

            @NotNull
            public String toString() {
                return "SolvingQuestionSingleEvent(questionSingle=" + this.questionSingle + ")";
            }
        }

        public /* synthetic */ SolvingEvent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private SolvingEvent() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SolveDetailV9Event.kt */
    @Keep
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0011JH\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\bHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011¨\u0006 "}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$ThinkingEvent;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event;", "content", "", "componentId", V9EventType.ContentSection.THINKING, "status", "thinkingTime", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getContent", "()Ljava/lang/String;", "getComponentId", "getThinking", "getStatus", "getThinkingTime", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$ThinkingEvent;", "equals", "", "other", "", "hashCode", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ThinkingEvent extends SolveDetailV9Event {

        @Nullable
        private final String componentId;

        @NotNull
        private final String content;

        @Nullable
        private final String status;

        @Nullable
        private final String thinking;

        @Nullable
        private final Integer thinkingTime;

        public /* synthetic */ ThinkingEvent(String str, String str2, String str3, String str4, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : num);
        }

        public static /* synthetic */ ThinkingEvent copy$default(ThinkingEvent thinkingEvent, String str, String str2, String str3, String str4, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                str = thinkingEvent.content;
            }
            if ((i & 2) != 0) {
                str2 = thinkingEvent.componentId;
            }
            String str5 = str2;
            if ((i & 4) != 0) {
                str3 = thinkingEvent.thinking;
            }
            String str6 = str3;
            if ((i & 8) != 0) {
                str4 = thinkingEvent.status;
            }
            String str7 = str4;
            if ((i & 16) != 0) {
                num = thinkingEvent.thinkingTime;
            }
            return thinkingEvent.copy(str, str5, str6, str7, num);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getComponentId() {
            return this.componentId;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getThinking() {
            return this.thinking;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Integer getThinkingTime() {
            return this.thinkingTime;
        }

        @NotNull
        public final ThinkingEvent copy(@NotNull String content, @Nullable String componentId, @Nullable String thinking, @Nullable String status, @Nullable Integer thinkingTime) {
            Intrinsics.checkNotNullParameter(content, "content");
            return new ThinkingEvent(content, componentId, thinking, status, thinkingTime);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ThinkingEvent)) {
                return false;
            }
            ThinkingEvent thinkingEvent = (ThinkingEvent) other;
            return Intrinsics.areEqual(this.content, thinkingEvent.content) && Intrinsics.areEqual(this.componentId, thinkingEvent.componentId) && Intrinsics.areEqual(this.thinking, thinkingEvent.thinking) && Intrinsics.areEqual(this.status, thinkingEvent.status) && Intrinsics.areEqual(this.thinkingTime, thinkingEvent.thinkingTime);
        }

        @Nullable
        public final String getComponentId() {
            return this.componentId;
        }

        @NotNull
        public final String getContent() {
            return this.content;
        }

        @Nullable
        public final String getStatus() {
            return this.status;
        }

        @Nullable
        public final String getThinking() {
            return this.thinking;
        }

        @Nullable
        public final Integer getThinkingTime() {
            return this.thinkingTime;
        }

        public int hashCode() {
            int iHashCode = this.content.hashCode() * 31;
            String str = this.componentId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.thinking;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.status;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num = this.thinkingTime;
            return iHashCode4 + (num != null ? num.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ThinkingEvent(content=" + this.content + ", componentId=" + this.componentId + ", thinking=" + this.thinking + ", status=" + this.status + ", thinkingTime=" + this.thinkingTime + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ThinkingEvent(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Integer num) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "content");
            this.content = str;
            this.componentId = str2;
            this.thinking = str3;
            this.status = str4;
            this.thinkingTime = num;
        }
    }

    public /* synthetic */ SolveDetailV9Event(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: SolveDetailV9Event.kt */
    @Keep
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0001'BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0015JR\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020\tHÖ\u0001J\t\u0010&\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0018\u0010\u0015¨\u0006("}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$ErrorEvent;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event;", "error", "", "message", "", "errorType", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$ErrorEvent$ErrorType;", "statusCode", "", "contentSection", "ocrErrorCode", "<init>", "(Ljava/lang/Throwable;Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$ErrorEvent$ErrorType;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)V", "getError", "()Ljava/lang/Throwable;", "getMessage", "()Ljava/lang/String;", "getErrorType", "()Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$ErrorEvent$ErrorType;", "getStatusCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getContentSection", "getOcrErrorCode", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Throwable;Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$ErrorEvent$ErrorType;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$ErrorEvent;", "equals", "", "other", "", "hashCode", "toString", "ErrorType", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ErrorEvent extends SolveDetailV9Event {

        @Nullable
        private final String contentSection;

        @NotNull
        private final Throwable error;

        @NotNull
        private final ErrorType errorType;

        @Nullable
        private final String message;

        @Nullable
        private final Integer ocrErrorCode;

        @Nullable
        private final Integer statusCode;

        /* JADX INFO: compiled from: SolveDetailV9Event.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$ErrorEvent$ErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "SERVER_ERROR", "CLIENT_ERROR", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public enum ErrorType {
            SERVER_ERROR,
            CLIENT_ERROR;

            public static final /* synthetic */ EnumEntries b = EnumEntriesKt.enumEntries(d());

            @NotNull
            public static EnumEntries<ErrorType> getEntries() {
                return b;
            }
        }

        public /* synthetic */ ErrorEvent(Throwable th, String str, ErrorType errorType, Integer num, String str2, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(th, (i & 2) != 0 ? null : str, (i & 4) != 0 ? ErrorType.SERVER_ERROR : errorType, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : str2, (i & 32) == 0 ? num2 : null);
        }

        public static /* synthetic */ ErrorEvent copy$default(ErrorEvent errorEvent, Throwable th, String str, ErrorType errorType, Integer num, String str2, Integer num2, int i, Object obj) {
            if ((i & 1) != 0) {
                th = errorEvent.error;
            }
            if ((i & 2) != 0) {
                str = errorEvent.message;
            }
            String str3 = str;
            if ((i & 4) != 0) {
                errorType = errorEvent.errorType;
            }
            ErrorType errorType2 = errorType;
            if ((i & 8) != 0) {
                num = errorEvent.statusCode;
            }
            Integer num3 = num;
            if ((i & 16) != 0) {
                str2 = errorEvent.contentSection;
            }
            String str4 = str2;
            if ((i & 32) != 0) {
                num2 = errorEvent.ocrErrorCode;
            }
            return errorEvent.copy(th, str3, errorType2, num3, str4, num2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Throwable getError() {
            return this.error;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ErrorType getErrorType() {
            return this.errorType;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Integer getStatusCode() {
            return this.statusCode;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getContentSection() {
            return this.contentSection;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Integer getOcrErrorCode() {
            return this.ocrErrorCode;
        }

        @NotNull
        public final ErrorEvent copy(@NotNull Throwable error, @Nullable String message, @NotNull ErrorType errorType, @Nullable Integer statusCode, @Nullable String contentSection, @Nullable Integer ocrErrorCode) {
            Intrinsics.checkNotNullParameter(error, "error");
            Intrinsics.checkNotNullParameter(errorType, "errorType");
            return new ErrorEvent(error, message, errorType, statusCode, contentSection, ocrErrorCode);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorEvent)) {
                return false;
            }
            ErrorEvent errorEvent = (ErrorEvent) other;
            return Intrinsics.areEqual(this.error, errorEvent.error) && Intrinsics.areEqual(this.message, errorEvent.message) && this.errorType == errorEvent.errorType && Intrinsics.areEqual(this.statusCode, errorEvent.statusCode) && Intrinsics.areEqual(this.contentSection, errorEvent.contentSection) && Intrinsics.areEqual(this.ocrErrorCode, errorEvent.ocrErrorCode);
        }

        @Nullable
        public final String getContentSection() {
            return this.contentSection;
        }

        @NotNull
        public final Throwable getError() {
            return this.error;
        }

        @NotNull
        public final ErrorType getErrorType() {
            return this.errorType;
        }

        @Nullable
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        public final Integer getOcrErrorCode() {
            return this.ocrErrorCode;
        }

        @Nullable
        public final Integer getStatusCode() {
            return this.statusCode;
        }

        public int hashCode() {
            int iHashCode = this.error.hashCode() * 31;
            String str = this.message;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.errorType.hashCode()) * 31;
            Integer num = this.statusCode;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            String str2 = this.contentSection;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num2 = this.ocrErrorCode;
            return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ErrorEvent(error=" + this.error + ", message=" + this.message + ", errorType=" + this.errorType + ", statusCode=" + this.statusCode + ", contentSection=" + this.contentSection + ", ocrErrorCode=" + this.ocrErrorCode + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorEvent(@NotNull Throwable th, @Nullable String str, @NotNull ErrorType errorType, @Nullable Integer num, @Nullable String str2, @Nullable Integer num2) {
            super(null);
            Intrinsics.checkNotNullParameter(th, "error");
            Intrinsics.checkNotNullParameter(errorType, "errorType");
            this.error = th;
            this.message = str;
            this.errorType = errorType;
            this.statusCode = num;
            this.contentSection = str2;
            this.ocrErrorCode = num2;
        }
    }

    private SolveDetailV9Event() {
    }
}
