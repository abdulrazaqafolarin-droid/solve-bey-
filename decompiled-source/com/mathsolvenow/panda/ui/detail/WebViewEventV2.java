package com.mathsolvenow.panda.ui.detail;

import androidx.annotation.Keep;
import com.mathsolvenow.panda.data.model.bean.AnswerJsonObject;
import com.mathsolvenow.panda.data.model.bean.ArtMoreSelectAnswerInfo;
import com.mathsolvenow.panda.data.model.bean.ArtSingleSelectAnswerInfo;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveDetailEvent.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Keep
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u000e\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u000e\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f¨\u0006 "}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2;", "", "<init>", "()V", "SolveCreateWebViewV2", "SolveAppendStepTitleV2", "SolveUpdateStepTitleV2", "SolveAppendQuestionV2", "SolveAppendContentV2", "SolveDoneV2", "SolveErrorV2", "MoreQuestionSolveAllDataV2", "ArtSingleJudgeFinishDataV2", "ArtSingleFinishDataV2", "ArtMoreFinishDataV2", "SolveRenderTypeV2", "SolveGraphTypeV2", "SolveEmitFinalAnswerV2", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$ArtMoreFinishDataV2;", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$ArtSingleFinishDataV2;", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$ArtSingleJudgeFinishDataV2;", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$MoreQuestionSolveAllDataV2;", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveAppendContentV2;", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveAppendQuestionV2;", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveAppendStepTitleV2;", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveCreateWebViewV2;", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveDoneV2;", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveEmitFinalAnswerV2;", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveErrorV2;", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveGraphTypeV2;", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveRenderTypeV2;", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveUpdateStepTitleV2;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class WebViewEventV2 {

    /* JADX INFO: compiled from: SolveDetailEvent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0005\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$ArtMoreFinishDataV2;", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2;", "Lcom/mathsolvenow/panda/data/model/bean/ArtMoreSelectAnswerInfo;", "answerData", "", "isStream", "<init>", "(Lcom/mathsolvenow/panda/data/model/bean/ArtMoreSelectAnswerInfo;Z)V", "component1", "()Lcom/mathsolvenow/panda/data/model/bean/ArtMoreSelectAnswerInfo;", "component2", "()Z", "copy", "(Lcom/mathsolvenow/panda/data/model/bean/ArtMoreSelectAnswerInfo;Z)Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$ArtMoreFinishDataV2;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/mathsolvenow/panda/data/model/bean/ArtMoreSelectAnswerInfo;", "getAnswerData", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ArtMoreFinishDataV2 extends WebViewEventV2 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final ArtMoreSelectAnswerInfo answerData;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isStream;

        public /* synthetic */ ArtMoreFinishDataV2(ArtMoreSelectAnswerInfo artMoreSelectAnswerInfo, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(artMoreSelectAnswerInfo, (i & 2) != 0 ? false : z);
        }

        public static /* synthetic */ ArtMoreFinishDataV2 copy$default(ArtMoreFinishDataV2 artMoreFinishDataV2, ArtMoreSelectAnswerInfo artMoreSelectAnswerInfo, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                artMoreSelectAnswerInfo = artMoreFinishDataV2.answerData;
            }
            if ((i & 2) != 0) {
                z = artMoreFinishDataV2.isStream;
            }
            return artMoreFinishDataV2.copy(artMoreSelectAnswerInfo, z);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ArtMoreSelectAnswerInfo getAnswerData() {
            return this.answerData;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsStream() {
            return this.isStream;
        }

        @NotNull
        public final ArtMoreFinishDataV2 copy(@Nullable ArtMoreSelectAnswerInfo answerData, boolean isStream) {
            return new ArtMoreFinishDataV2(answerData, isStream);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ArtMoreFinishDataV2)) {
                return false;
            }
            ArtMoreFinishDataV2 artMoreFinishDataV2 = (ArtMoreFinishDataV2) other;
            return Intrinsics.areEqual(this.answerData, artMoreFinishDataV2.answerData) && this.isStream == artMoreFinishDataV2.isStream;
        }

        @Nullable
        public final ArtMoreSelectAnswerInfo getAnswerData() {
            return this.answerData;
        }

        public int hashCode() {
            ArtMoreSelectAnswerInfo artMoreSelectAnswerInfo = this.answerData;
            return ((artMoreSelectAnswerInfo == null ? 0 : artMoreSelectAnswerInfo.hashCode()) * 31) + Boolean.hashCode(this.isStream);
        }

        public final boolean isStream() {
            return this.isStream;
        }

        @NotNull
        public String toString() {
            return "ArtMoreFinishDataV2(answerData=" + this.answerData + ", isStream=" + this.isStream + ")";
        }

        public ArtMoreFinishDataV2(@Nullable ArtMoreSelectAnswerInfo artMoreSelectAnswerInfo, boolean z) {
            super(null);
            this.answerData = artMoreSelectAnswerInfo;
            this.isStream = z;
        }
    }

    /* JADX INFO: compiled from: SolveDetailEvent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0005\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$ArtSingleFinishDataV2;", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2;", "Lcom/mathsolvenow/panda/data/model/bean/ArtSingleSelectAnswerInfo;", "answerData", "", "isStream", "<init>", "(Lcom/mathsolvenow/panda/data/model/bean/ArtSingleSelectAnswerInfo;Z)V", "component1", "()Lcom/mathsolvenow/panda/data/model/bean/ArtSingleSelectAnswerInfo;", "component2", "()Z", "copy", "(Lcom/mathsolvenow/panda/data/model/bean/ArtSingleSelectAnswerInfo;Z)Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$ArtSingleFinishDataV2;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/mathsolvenow/panda/data/model/bean/ArtSingleSelectAnswerInfo;", "getAnswerData", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ArtSingleFinishDataV2 extends WebViewEventV2 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final ArtSingleSelectAnswerInfo answerData;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isStream;

        public /* synthetic */ ArtSingleFinishDataV2(ArtSingleSelectAnswerInfo artSingleSelectAnswerInfo, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(artSingleSelectAnswerInfo, (i & 2) != 0 ? false : z);
        }

        public static /* synthetic */ ArtSingleFinishDataV2 copy$default(ArtSingleFinishDataV2 artSingleFinishDataV2, ArtSingleSelectAnswerInfo artSingleSelectAnswerInfo, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                artSingleSelectAnswerInfo = artSingleFinishDataV2.answerData;
            }
            if ((i & 2) != 0) {
                z = artSingleFinishDataV2.isStream;
            }
            return artSingleFinishDataV2.copy(artSingleSelectAnswerInfo, z);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ArtSingleSelectAnswerInfo getAnswerData() {
            return this.answerData;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsStream() {
            return this.isStream;
        }

        @NotNull
        public final ArtSingleFinishDataV2 copy(@Nullable ArtSingleSelectAnswerInfo answerData, boolean isStream) {
            return new ArtSingleFinishDataV2(answerData, isStream);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ArtSingleFinishDataV2)) {
                return false;
            }
            ArtSingleFinishDataV2 artSingleFinishDataV2 = (ArtSingleFinishDataV2) other;
            return Intrinsics.areEqual(this.answerData, artSingleFinishDataV2.answerData) && this.isStream == artSingleFinishDataV2.isStream;
        }

        @Nullable
        public final ArtSingleSelectAnswerInfo getAnswerData() {
            return this.answerData;
        }

        public int hashCode() {
            ArtSingleSelectAnswerInfo artSingleSelectAnswerInfo = this.answerData;
            return ((artSingleSelectAnswerInfo == null ? 0 : artSingleSelectAnswerInfo.hashCode()) * 31) + Boolean.hashCode(this.isStream);
        }

        public final boolean isStream() {
            return this.isStream;
        }

        @NotNull
        public String toString() {
            return "ArtSingleFinishDataV2(answerData=" + this.answerData + ", isStream=" + this.isStream + ")";
        }

        public ArtSingleFinishDataV2(@Nullable ArtSingleSelectAnswerInfo artSingleSelectAnswerInfo, boolean z) {
            super(null);
            this.answerData = artSingleSelectAnswerInfo;
            this.isStream = z;
        }
    }

    /* JADX INFO: compiled from: SolveDetailEvent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0005\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$ArtSingleJudgeFinishDataV2;", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2;", "Lcom/mathsolvenow/panda/data/model/bean/ArtSingleSelectAnswerInfo;", "answerData", "", "isStream", "<init>", "(Lcom/mathsolvenow/panda/data/model/bean/ArtSingleSelectAnswerInfo;Z)V", "component1", "()Lcom/mathsolvenow/panda/data/model/bean/ArtSingleSelectAnswerInfo;", "component2", "()Z", "copy", "(Lcom/mathsolvenow/panda/data/model/bean/ArtSingleSelectAnswerInfo;Z)Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$ArtSingleJudgeFinishDataV2;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/mathsolvenow/panda/data/model/bean/ArtSingleSelectAnswerInfo;", "getAnswerData", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ArtSingleJudgeFinishDataV2 extends WebViewEventV2 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final ArtSingleSelectAnswerInfo answerData;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isStream;

        public /* synthetic */ ArtSingleJudgeFinishDataV2(ArtSingleSelectAnswerInfo artSingleSelectAnswerInfo, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(artSingleSelectAnswerInfo, (i & 2) != 0 ? false : z);
        }

        public static /* synthetic */ ArtSingleJudgeFinishDataV2 copy$default(ArtSingleJudgeFinishDataV2 artSingleJudgeFinishDataV2, ArtSingleSelectAnswerInfo artSingleSelectAnswerInfo, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                artSingleSelectAnswerInfo = artSingleJudgeFinishDataV2.answerData;
            }
            if ((i & 2) != 0) {
                z = artSingleJudgeFinishDataV2.isStream;
            }
            return artSingleJudgeFinishDataV2.copy(artSingleSelectAnswerInfo, z);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ArtSingleSelectAnswerInfo getAnswerData() {
            return this.answerData;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsStream() {
            return this.isStream;
        }

        @NotNull
        public final ArtSingleJudgeFinishDataV2 copy(@Nullable ArtSingleSelectAnswerInfo answerData, boolean isStream) {
            return new ArtSingleJudgeFinishDataV2(answerData, isStream);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ArtSingleJudgeFinishDataV2)) {
                return false;
            }
            ArtSingleJudgeFinishDataV2 artSingleJudgeFinishDataV2 = (ArtSingleJudgeFinishDataV2) other;
            return Intrinsics.areEqual(this.answerData, artSingleJudgeFinishDataV2.answerData) && this.isStream == artSingleJudgeFinishDataV2.isStream;
        }

        @Nullable
        public final ArtSingleSelectAnswerInfo getAnswerData() {
            return this.answerData;
        }

        public int hashCode() {
            ArtSingleSelectAnswerInfo artSingleSelectAnswerInfo = this.answerData;
            return ((artSingleSelectAnswerInfo == null ? 0 : artSingleSelectAnswerInfo.hashCode()) * 31) + Boolean.hashCode(this.isStream);
        }

        public final boolean isStream() {
            return this.isStream;
        }

        @NotNull
        public String toString() {
            return "ArtSingleJudgeFinishDataV2(answerData=" + this.answerData + ", isStream=" + this.isStream + ")";
        }

        public ArtSingleJudgeFinishDataV2(@Nullable ArtSingleSelectAnswerInfo artSingleSelectAnswerInfo, boolean z) {
            super(null);
            this.answerData = artSingleSelectAnswerInfo;
            this.isStream = z;
        }
    }

    /* JADX INFO: compiled from: SolveDetailEvent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$MoreQuestionSolveAllDataV2;", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2;", "Lcom/mathsolvenow/panda/data/model/bean/AnswerJsonObject;", "answerData", "<init>", "(Lcom/mathsolvenow/panda/data/model/bean/AnswerJsonObject;)V", "component1", "()Lcom/mathsolvenow/panda/data/model/bean/AnswerJsonObject;", "copy", "(Lcom/mathsolvenow/panda/data/model/bean/AnswerJsonObject;)Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$MoreQuestionSolveAllDataV2;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/mathsolvenow/panda/data/model/bean/AnswerJsonObject;", "getAnswerData", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class MoreQuestionSolveAllDataV2 extends WebViewEventV2 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final AnswerJsonObject answerData;

        public MoreQuestionSolveAllDataV2(@Nullable AnswerJsonObject answerJsonObject) {
            super(null);
            this.answerData = answerJsonObject;
        }

        public static /* synthetic */ MoreQuestionSolveAllDataV2 copy$default(MoreQuestionSolveAllDataV2 moreQuestionSolveAllDataV2, AnswerJsonObject answerJsonObject, int i, Object obj) {
            if ((i & 1) != 0) {
                answerJsonObject = moreQuestionSolveAllDataV2.answerData;
            }
            return moreQuestionSolveAllDataV2.copy(answerJsonObject);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AnswerJsonObject getAnswerData() {
            return this.answerData;
        }

        @NotNull
        public final MoreQuestionSolveAllDataV2 copy(@Nullable AnswerJsonObject answerData) {
            return new MoreQuestionSolveAllDataV2(answerData);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MoreQuestionSolveAllDataV2) && Intrinsics.areEqual(this.answerData, ((MoreQuestionSolveAllDataV2) other).answerData);
        }

        @Nullable
        public final AnswerJsonObject getAnswerData() {
            return this.answerData;
        }

        public int hashCode() {
            AnswerJsonObject answerJsonObject = this.answerData;
            if (answerJsonObject == null) {
                return 0;
            }
            return answerJsonObject.hashCode();
        }

        @NotNull
        public String toString() {
            return "MoreQuestionSolveAllDataV2(answerData=" + this.answerData + ")";
        }
    }

    /* JADX INFO: compiled from: SolveDetailEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveAppendContentV2;", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2;", "", "stepId", "detailContent", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveAppendContentV2;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getStepId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getDetailContent", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SolveAppendContentV2 extends WebViewEventV2 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String stepId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String detailContent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SolveAppendContentV2(@NotNull String str, @NotNull String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "stepId");
            Intrinsics.checkNotNullParameter(str2, "detailContent");
            this.stepId = str;
            this.detailContent = str2;
        }

        public static /* synthetic */ SolveAppendContentV2 copy$default(SolveAppendContentV2 solveAppendContentV2, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = solveAppendContentV2.stepId;
            }
            if ((i & 2) != 0) {
                str2 = solveAppendContentV2.detailContent;
            }
            return solveAppendContentV2.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStepId() {
            return this.stepId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDetailContent() {
            return this.detailContent;
        }

        @NotNull
        public final SolveAppendContentV2 copy(@NotNull String stepId, @NotNull String detailContent) {
            Intrinsics.checkNotNullParameter(stepId, "stepId");
            Intrinsics.checkNotNullParameter(detailContent, "detailContent");
            return new SolveAppendContentV2(stepId, detailContent);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SolveAppendContentV2)) {
                return false;
            }
            SolveAppendContentV2 solveAppendContentV2 = (SolveAppendContentV2) other;
            return Intrinsics.areEqual(this.stepId, solveAppendContentV2.stepId) && Intrinsics.areEqual(this.detailContent, solveAppendContentV2.detailContent);
        }

        @NotNull
        public final String getDetailContent() {
            return this.detailContent;
        }

        @NotNull
        public final String getStepId() {
            return this.stepId;
        }

        public int hashCode() {
            return (this.stepId.hashCode() * 31) + this.detailContent.hashCode();
        }

        @NotNull
        public String toString() {
            return "SolveAppendContentV2(stepId=" + this.stepId + ", detailContent=" + this.detailContent + ")";
        }
    }

    /* JADX INFO: compiled from: SolveDetailEvent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ0\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\n¨\u0006!"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveAppendQuestionV2;", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2;", "", "stepId", "Lcom/mathsolvenow/panda/ui/detail/SectionTypeV2;", "sectionType", "content", "<init>", "(Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/SectionTypeV2;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/mathsolvenow/panda/ui/detail/SectionTypeV2;", "component3", "copy", "(Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/SectionTypeV2;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveAppendQuestionV2;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getStepId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/ui/detail/SectionTypeV2;", "getSectionType", "c", "getContent", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SolveAppendQuestionV2 extends WebViewEventV2 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String stepId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SectionTypeV2 sectionType;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final String content;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SolveAppendQuestionV2(@NotNull String str, @NotNull SectionTypeV2 sectionTypeV2, @Nullable String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "stepId");
            Intrinsics.checkNotNullParameter(sectionTypeV2, "sectionType");
            this.stepId = str;
            this.sectionType = sectionTypeV2;
            this.content = str2;
        }

        public static /* synthetic */ SolveAppendQuestionV2 copy$default(SolveAppendQuestionV2 solveAppendQuestionV2, String str, SectionTypeV2 sectionTypeV2, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = solveAppendQuestionV2.stepId;
            }
            if ((i & 2) != 0) {
                sectionTypeV2 = solveAppendQuestionV2.sectionType;
            }
            if ((i & 4) != 0) {
                str2 = solveAppendQuestionV2.content;
            }
            return solveAppendQuestionV2.copy(str, sectionTypeV2, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStepId() {
            return this.stepId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final SectionTypeV2 getSectionType() {
            return this.sectionType;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        @NotNull
        public final SolveAppendQuestionV2 copy(@NotNull String stepId, @NotNull SectionTypeV2 sectionType, @Nullable String content) {
            Intrinsics.checkNotNullParameter(stepId, "stepId");
            Intrinsics.checkNotNullParameter(sectionType, "sectionType");
            return new SolveAppendQuestionV2(stepId, sectionType, content);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SolveAppendQuestionV2)) {
                return false;
            }
            SolveAppendQuestionV2 solveAppendQuestionV2 = (SolveAppendQuestionV2) other;
            return Intrinsics.areEqual(this.stepId, solveAppendQuestionV2.stepId) && this.sectionType == solveAppendQuestionV2.sectionType && Intrinsics.areEqual(this.content, solveAppendQuestionV2.content);
        }

        @Nullable
        public final String getContent() {
            return this.content;
        }

        @NotNull
        public final SectionTypeV2 getSectionType() {
            return this.sectionType;
        }

        @NotNull
        public final String getStepId() {
            return this.stepId;
        }

        public int hashCode() {
            int iHashCode = ((this.stepId.hashCode() * 31) + this.sectionType.hashCode()) * 31;
            String str = this.content;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "SolveAppendQuestionV2(stepId=" + this.stepId + ", sectionType=" + this.sectionType + ", content=" + this.content + ")";
        }
    }

    /* JADX INFO: compiled from: SolveDetailEvent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0010\u0010\u0014\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JD\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u0019\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0015J\u001a\u0010\u001c\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0005\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010\u000eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u0015¨\u0006+"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveCreateWebViewV2;", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2;", "", "stepId", "", "isAnswer", "Lcom/mathsolvenow/panda/ui/detail/SectionTypeV2;", "sectionType", "content", "", "index", "<init>", "(Ljava/lang/String;ZLcom/mathsolvenow/panda/ui/detail/SectionTypeV2;Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "()Lcom/mathsolvenow/panda/ui/detail/SectionTypeV2;", "component4", "component5", "()I", "copy", "(Ljava/lang/String;ZLcom/mathsolvenow/panda/ui/detail/SectionTypeV2;Ljava/lang/String;I)Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveCreateWebViewV2;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getStepId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "c", "Lcom/mathsolvenow/panda/ui/detail/SectionTypeV2;", "getSectionType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getContent", "e", "I", "getIndex", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SolveCreateWebViewV2 extends WebViewEventV2 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String stepId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isAnswer;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final SectionTypeV2 sectionType;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @Nullable
        public final String content;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final int index;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SolveCreateWebViewV2(@NotNull String str, boolean z, @NotNull SectionTypeV2 sectionTypeV2, @Nullable String str2, int i) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "stepId");
            Intrinsics.checkNotNullParameter(sectionTypeV2, "sectionType");
            this.stepId = str;
            this.isAnswer = z;
            this.sectionType = sectionTypeV2;
            this.content = str2;
            this.index = i;
        }

        public static /* synthetic */ SolveCreateWebViewV2 copy$default(SolveCreateWebViewV2 solveCreateWebViewV2, String str, boolean z, SectionTypeV2 sectionTypeV2, String str2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = solveCreateWebViewV2.stepId;
            }
            if ((i2 & 2) != 0) {
                z = solveCreateWebViewV2.isAnswer;
            }
            boolean z2 = z;
            if ((i2 & 4) != 0) {
                sectionTypeV2 = solveCreateWebViewV2.sectionType;
            }
            SectionTypeV2 sectionTypeV3 = sectionTypeV2;
            if ((i2 & 8) != 0) {
                str2 = solveCreateWebViewV2.content;
            }
            String str3 = str2;
            if ((i2 & 16) != 0) {
                i = solveCreateWebViewV2.index;
            }
            return solveCreateWebViewV2.copy(str, z2, sectionTypeV3, str3, i);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStepId() {
            return this.stepId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsAnswer() {
            return this.isAnswer;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final SectionTypeV2 getSectionType() {
            return this.sectionType;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        @NotNull
        public final SolveCreateWebViewV2 copy(@NotNull String stepId, boolean isAnswer, @NotNull SectionTypeV2 sectionType, @Nullable String content, int index) {
            Intrinsics.checkNotNullParameter(stepId, "stepId");
            Intrinsics.checkNotNullParameter(sectionType, "sectionType");
            return new SolveCreateWebViewV2(stepId, isAnswer, sectionType, content, index);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SolveCreateWebViewV2)) {
                return false;
            }
            SolveCreateWebViewV2 solveCreateWebViewV2 = (SolveCreateWebViewV2) other;
            return Intrinsics.areEqual(this.stepId, solveCreateWebViewV2.stepId) && this.isAnswer == solveCreateWebViewV2.isAnswer && this.sectionType == solveCreateWebViewV2.sectionType && Intrinsics.areEqual(this.content, solveCreateWebViewV2.content) && this.index == solveCreateWebViewV2.index;
        }

        @Nullable
        public final String getContent() {
            return this.content;
        }

        public final int getIndex() {
            return this.index;
        }

        @NotNull
        public final SectionTypeV2 getSectionType() {
            return this.sectionType;
        }

        @NotNull
        public final String getStepId() {
            return this.stepId;
        }

        public int hashCode() {
            int iHashCode = ((((this.stepId.hashCode() * 31) + Boolean.hashCode(this.isAnswer)) * 31) + this.sectionType.hashCode()) * 31;
            String str = this.content;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.index);
        }

        public final boolean isAnswer() {
            return this.isAnswer;
        }

        @NotNull
        public String toString() {
            return "SolveCreateWebViewV2(stepId=" + this.stepId + ", isAnswer=" + this.isAnswer + ", sectionType=" + this.sectionType + ", content=" + this.content + ", index=" + this.index + ")";
        }
    }

    /* JADX INFO: compiled from: SolveDetailEvent.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveDoneV2;", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2;", "", "Lcom/mathsolvenow/panda/ui/detail/StepItemV2;", "resultData", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveDoneV2;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getResultData", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SolveDoneV2 extends WebViewEventV2 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<StepItemV2> resultData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SolveDoneV2(@NotNull List<StepItemV2> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "resultData");
            this.resultData = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SolveDoneV2 copy$default(SolveDoneV2 solveDoneV2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = solveDoneV2.resultData;
            }
            return solveDoneV2.copy(list);
        }

        @NotNull
        public final List<StepItemV2> component1() {
            return this.resultData;
        }

        @NotNull
        public final SolveDoneV2 copy(@NotNull List<StepItemV2> resultData) {
            Intrinsics.checkNotNullParameter(resultData, "resultData");
            return new SolveDoneV2(resultData);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SolveDoneV2) && Intrinsics.areEqual(this.resultData, ((SolveDoneV2) other).resultData);
        }

        @NotNull
        public final List<StepItemV2> getResultData() {
            return this.resultData;
        }

        public int hashCode() {
            return this.resultData.hashCode();
        }

        @NotNull
        public String toString() {
            return "SolveDoneV2(resultData=" + this.resultData + ")";
        }
    }

    /* JADX INFO: compiled from: SolveDetailEvent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveEmitFinalAnswerV2;", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2;", "", "finalAnswerStepId", "Lcom/mathsolvenow/panda/ui/detail/SectionTypeV2;", "sectionType", "<init>", "(Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/SectionTypeV2;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/mathsolvenow/panda/ui/detail/SectionTypeV2;", "copy", "(Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/SectionTypeV2;)Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveEmitFinalAnswerV2;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getFinalAnswerStepId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/ui/detail/SectionTypeV2;", "getSectionType", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SolveEmitFinalAnswerV2 extends WebViewEventV2 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String finalAnswerStepId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SectionTypeV2 sectionType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SolveEmitFinalAnswerV2(@NotNull String str, @NotNull SectionTypeV2 sectionTypeV2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "finalAnswerStepId");
            Intrinsics.checkNotNullParameter(sectionTypeV2, "sectionType");
            this.finalAnswerStepId = str;
            this.sectionType = sectionTypeV2;
        }

        public static /* synthetic */ SolveEmitFinalAnswerV2 copy$default(SolveEmitFinalAnswerV2 solveEmitFinalAnswerV2, String str, SectionTypeV2 sectionTypeV2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = solveEmitFinalAnswerV2.finalAnswerStepId;
            }
            if ((i & 2) != 0) {
                sectionTypeV2 = solveEmitFinalAnswerV2.sectionType;
            }
            return solveEmitFinalAnswerV2.copy(str, sectionTypeV2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFinalAnswerStepId() {
            return this.finalAnswerStepId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final SectionTypeV2 getSectionType() {
            return this.sectionType;
        }

        @NotNull
        public final SolveEmitFinalAnswerV2 copy(@NotNull String finalAnswerStepId, @NotNull SectionTypeV2 sectionType) {
            Intrinsics.checkNotNullParameter(finalAnswerStepId, "finalAnswerStepId");
            Intrinsics.checkNotNullParameter(sectionType, "sectionType");
            return new SolveEmitFinalAnswerV2(finalAnswerStepId, sectionType);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SolveEmitFinalAnswerV2)) {
                return false;
            }
            SolveEmitFinalAnswerV2 solveEmitFinalAnswerV2 = (SolveEmitFinalAnswerV2) other;
            return Intrinsics.areEqual(this.finalAnswerStepId, solveEmitFinalAnswerV2.finalAnswerStepId) && this.sectionType == solveEmitFinalAnswerV2.sectionType;
        }

        @NotNull
        public final String getFinalAnswerStepId() {
            return this.finalAnswerStepId;
        }

        @NotNull
        public final SectionTypeV2 getSectionType() {
            return this.sectionType;
        }

        public int hashCode() {
            return (this.finalAnswerStepId.hashCode() * 31) + this.sectionType.hashCode();
        }

        @NotNull
        public String toString() {
            return "SolveEmitFinalAnswerV2(finalAnswerStepId=" + this.finalAnswerStepId + ", sectionType=" + this.sectionType + ")";
        }
    }

    /* JADX INFO: compiled from: SolveDetailEvent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveErrorV2;", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2;", "", "error", "<init>", "(Ljava/lang/Throwable;)V", "component1", "()Ljava/lang/Throwable;", "copy", "(Ljava/lang/Throwable;)Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveErrorV2;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Throwable;", "getError", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SolveErrorV2 extends WebViewEventV2 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Throwable error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SolveErrorV2(@NotNull Throwable th) {
            super(null);
            Intrinsics.checkNotNullParameter(th, "error");
            this.error = th;
        }

        public static /* synthetic */ SolveErrorV2 copy$default(SolveErrorV2 solveErrorV2, Throwable th, int i, Object obj) {
            if ((i & 1) != 0) {
                th = solveErrorV2.error;
            }
            return solveErrorV2.copy(th);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Throwable getError() {
            return this.error;
        }

        @NotNull
        public final SolveErrorV2 copy(@NotNull Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new SolveErrorV2(error);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SolveErrorV2) && Intrinsics.areEqual(this.error, ((SolveErrorV2) other).error);
        }

        @NotNull
        public final Throwable getError() {
            return this.error;
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        @NotNull
        public String toString() {
            return "SolveErrorV2(error=" + this.error + ")";
        }
    }

    /* JADX INFO: compiled from: SolveDetailEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ&\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveGraphTypeV2;", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2;", "", "stepId", "content", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveGraphTypeV2;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getStepId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getContent", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SolveGraphTypeV2 extends WebViewEventV2 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String stepId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final String content;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SolveGraphTypeV2(@NotNull String str, @Nullable String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "stepId");
            this.stepId = str;
            this.content = str2;
        }

        public static /* synthetic */ SolveGraphTypeV2 copy$default(SolveGraphTypeV2 solveGraphTypeV2, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = solveGraphTypeV2.stepId;
            }
            if ((i & 2) != 0) {
                str2 = solveGraphTypeV2.content;
            }
            return solveGraphTypeV2.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStepId() {
            return this.stepId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        @NotNull
        public final SolveGraphTypeV2 copy(@NotNull String stepId, @Nullable String content) {
            Intrinsics.checkNotNullParameter(stepId, "stepId");
            return new SolveGraphTypeV2(stepId, content);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SolveGraphTypeV2)) {
                return false;
            }
            SolveGraphTypeV2 solveGraphTypeV2 = (SolveGraphTypeV2) other;
            return Intrinsics.areEqual(this.stepId, solveGraphTypeV2.stepId) && Intrinsics.areEqual(this.content, solveGraphTypeV2.content);
        }

        @Nullable
        public final String getContent() {
            return this.content;
        }

        @NotNull
        public final String getStepId() {
            return this.stepId;
        }

        public int hashCode() {
            int iHashCode = this.stepId.hashCode() * 31;
            String str = this.content;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "SolveGraphTypeV2(stepId=" + this.stepId + ", content=" + this.content + ")";
        }
    }

    /* JADX INFO: compiled from: SolveDetailEvent.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0012J\u0010\u0010\u0018\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019JN\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0012J\u0010\u0010\u001d\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0019J\u001a\u0010 \u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\u0007\u0010\u0014R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u0016R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b-\u0010&\u001a\u0004\b.\u0010\u0012R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u0010\u0019¨\u00062"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveRenderTypeV2;", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2;", "Lcom/mathsolvenow/panda/ui/detail/RenderTypeV2;", "renderType", "", "stepId", "", "isAnswer", "Lcom/mathsolvenow/panda/ui/detail/SectionTypeV2;", "sectionType", "content", "", "index", "<init>", "(Lcom/mathsolvenow/panda/ui/detail/RenderTypeV2;Ljava/lang/String;ZLcom/mathsolvenow/panda/ui/detail/SectionTypeV2;Ljava/lang/String;I)V", "component1", "()Lcom/mathsolvenow/panda/ui/detail/RenderTypeV2;", "component2", "()Ljava/lang/String;", "component3", "()Z", "component4", "()Lcom/mathsolvenow/panda/ui/detail/SectionTypeV2;", "component5", "component6", "()I", "copy", "(Lcom/mathsolvenow/panda/ui/detail/RenderTypeV2;Ljava/lang/String;ZLcom/mathsolvenow/panda/ui/detail/SectionTypeV2;Ljava/lang/String;I)Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveRenderTypeV2;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/mathsolvenow/panda/ui/detail/RenderTypeV2;", "getRenderType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getStepId", "c", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/mathsolvenow/panda/ui/detail/SectionTypeV2;", "getSectionType", "e", "getContent", "f", "I", "getIndex", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SolveRenderTypeV2 extends WebViewEventV2 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final RenderTypeV2 renderType;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String stepId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean isAnswer;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final SectionTypeV2 sectionType;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @Nullable
        public final String content;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final int index;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SolveRenderTypeV2(@NotNull RenderTypeV2 renderTypeV2, @NotNull String str, boolean z, @NotNull SectionTypeV2 sectionTypeV2, @Nullable String str2, int i) {
            super(null);
            Intrinsics.checkNotNullParameter(renderTypeV2, "renderType");
            Intrinsics.checkNotNullParameter(str, "stepId");
            Intrinsics.checkNotNullParameter(sectionTypeV2, "sectionType");
            this.renderType = renderTypeV2;
            this.stepId = str;
            this.isAnswer = z;
            this.sectionType = sectionTypeV2;
            this.content = str2;
            this.index = i;
        }

        public static /* synthetic */ SolveRenderTypeV2 copy$default(SolveRenderTypeV2 solveRenderTypeV2, RenderTypeV2 renderTypeV2, String str, boolean z, SectionTypeV2 sectionTypeV2, String str2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                renderTypeV2 = solveRenderTypeV2.renderType;
            }
            if ((i2 & 2) != 0) {
                str = solveRenderTypeV2.stepId;
            }
            String str3 = str;
            if ((i2 & 4) != 0) {
                z = solveRenderTypeV2.isAnswer;
            }
            boolean z2 = z;
            if ((i2 & 8) != 0) {
                sectionTypeV2 = solveRenderTypeV2.sectionType;
            }
            SectionTypeV2 sectionTypeV3 = sectionTypeV2;
            if ((i2 & 16) != 0) {
                str2 = solveRenderTypeV2.content;
            }
            String str4 = str2;
            if ((i2 & 32) != 0) {
                i = solveRenderTypeV2.index;
            }
            return solveRenderTypeV2.copy(renderTypeV2, str3, z2, sectionTypeV3, str4, i);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RenderTypeV2 getRenderType() {
            return this.renderType;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getStepId() {
            return this.stepId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsAnswer() {
            return this.isAnswer;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final SectionTypeV2 getSectionType() {
            return this.sectionType;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        @NotNull
        public final SolveRenderTypeV2 copy(@NotNull RenderTypeV2 renderType, @NotNull String stepId, boolean isAnswer, @NotNull SectionTypeV2 sectionType, @Nullable String content, int index) {
            Intrinsics.checkNotNullParameter(renderType, "renderType");
            Intrinsics.checkNotNullParameter(stepId, "stepId");
            Intrinsics.checkNotNullParameter(sectionType, "sectionType");
            return new SolveRenderTypeV2(renderType, stepId, isAnswer, sectionType, content, index);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SolveRenderTypeV2)) {
                return false;
            }
            SolveRenderTypeV2 solveRenderTypeV2 = (SolveRenderTypeV2) other;
            return this.renderType == solveRenderTypeV2.renderType && Intrinsics.areEqual(this.stepId, solveRenderTypeV2.stepId) && this.isAnswer == solveRenderTypeV2.isAnswer && this.sectionType == solveRenderTypeV2.sectionType && Intrinsics.areEqual(this.content, solveRenderTypeV2.content) && this.index == solveRenderTypeV2.index;
        }

        @Nullable
        public final String getContent() {
            return this.content;
        }

        public final int getIndex() {
            return this.index;
        }

        @NotNull
        public final RenderTypeV2 getRenderType() {
            return this.renderType;
        }

        @NotNull
        public final SectionTypeV2 getSectionType() {
            return this.sectionType;
        }

        @NotNull
        public final String getStepId() {
            return this.stepId;
        }

        public int hashCode() {
            int iHashCode = ((((((this.renderType.hashCode() * 31) + this.stepId.hashCode()) * 31) + Boolean.hashCode(this.isAnswer)) * 31) + this.sectionType.hashCode()) * 31;
            String str = this.content;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.index);
        }

        public final boolean isAnswer() {
            return this.isAnswer;
        }

        @NotNull
        public String toString() {
            return "SolveRenderTypeV2(renderType=" + this.renderType + ", stepId=" + this.stepId + ", isAnswer=" + this.isAnswer + ", sectionType=" + this.sectionType + ", content=" + this.content + ", index=" + this.index + ")";
        }
    }

    /* JADX INFO: compiled from: SolveDetailEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveUpdateStepTitleV2;", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2;", "", "stepId", "contentStepId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveUpdateStepTitleV2;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getStepId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getContentStepId", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SolveUpdateStepTitleV2 extends WebViewEventV2 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String stepId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String contentStepId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SolveUpdateStepTitleV2(@NotNull String str, @NotNull String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "stepId");
            Intrinsics.checkNotNullParameter(str2, "contentStepId");
            this.stepId = str;
            this.contentStepId = str2;
        }

        public static /* synthetic */ SolveUpdateStepTitleV2 copy$default(SolveUpdateStepTitleV2 solveUpdateStepTitleV2, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = solveUpdateStepTitleV2.stepId;
            }
            if ((i & 2) != 0) {
                str2 = solveUpdateStepTitleV2.contentStepId;
            }
            return solveUpdateStepTitleV2.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStepId() {
            return this.stepId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getContentStepId() {
            return this.contentStepId;
        }

        @NotNull
        public final SolveUpdateStepTitleV2 copy(@NotNull String stepId, @NotNull String contentStepId) {
            Intrinsics.checkNotNullParameter(stepId, "stepId");
            Intrinsics.checkNotNullParameter(contentStepId, "contentStepId");
            return new SolveUpdateStepTitleV2(stepId, contentStepId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SolveUpdateStepTitleV2)) {
                return false;
            }
            SolveUpdateStepTitleV2 solveUpdateStepTitleV2 = (SolveUpdateStepTitleV2) other;
            return Intrinsics.areEqual(this.stepId, solveUpdateStepTitleV2.stepId) && Intrinsics.areEqual(this.contentStepId, solveUpdateStepTitleV2.contentStepId);
        }

        @NotNull
        public final String getContentStepId() {
            return this.contentStepId;
        }

        @NotNull
        public final String getStepId() {
            return this.stepId;
        }

        public int hashCode() {
            return (this.stepId.hashCode() * 31) + this.contentStepId.hashCode();
        }

        @NotNull
        public String toString() {
            return "SolveUpdateStepTitleV2(stepId=" + this.stepId + ", contentStepId=" + this.contentStepId + ")";
        }
    }

    public /* synthetic */ WebViewEventV2(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: SolveDetailEvent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ0\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\n¨\u0006!"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveAppendStepTitleV2;", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2;", "", "stepId", "Lcom/mathsolvenow/panda/ui/detail/SectionTypeV2;", "sectionType", "content", "<init>", "(Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/SectionTypeV2;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/mathsolvenow/panda/ui/detail/SectionTypeV2;", "component3", "copy", "(Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/SectionTypeV2;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveAppendStepTitleV2;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getStepId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/ui/detail/SectionTypeV2;", "getSectionType", "c", "getContent", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SolveAppendStepTitleV2 extends WebViewEventV2 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String stepId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SectionTypeV2 sectionType;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final String content;

        public /* synthetic */ SolveAppendStepTitleV2(String str, SectionTypeV2 sectionTypeV2, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? SectionTypeV2.STEP_TITLE : sectionTypeV2, str2);
        }

        public static /* synthetic */ SolveAppendStepTitleV2 copy$default(SolveAppendStepTitleV2 solveAppendStepTitleV2, String str, SectionTypeV2 sectionTypeV2, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = solveAppendStepTitleV2.stepId;
            }
            if ((i & 2) != 0) {
                sectionTypeV2 = solveAppendStepTitleV2.sectionType;
            }
            if ((i & 4) != 0) {
                str2 = solveAppendStepTitleV2.content;
            }
            return solveAppendStepTitleV2.copy(str, sectionTypeV2, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStepId() {
            return this.stepId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final SectionTypeV2 getSectionType() {
            return this.sectionType;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        @NotNull
        public final SolveAppendStepTitleV2 copy(@NotNull String stepId, @NotNull SectionTypeV2 sectionType, @Nullable String content) {
            Intrinsics.checkNotNullParameter(stepId, "stepId");
            Intrinsics.checkNotNullParameter(sectionType, "sectionType");
            return new SolveAppendStepTitleV2(stepId, sectionType, content);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SolveAppendStepTitleV2)) {
                return false;
            }
            SolveAppendStepTitleV2 solveAppendStepTitleV2 = (SolveAppendStepTitleV2) other;
            return Intrinsics.areEqual(this.stepId, solveAppendStepTitleV2.stepId) && this.sectionType == solveAppendStepTitleV2.sectionType && Intrinsics.areEqual(this.content, solveAppendStepTitleV2.content);
        }

        @Nullable
        public final String getContent() {
            return this.content;
        }

        @NotNull
        public final SectionTypeV2 getSectionType() {
            return this.sectionType;
        }

        @NotNull
        public final String getStepId() {
            return this.stepId;
        }

        public int hashCode() {
            int iHashCode = ((this.stepId.hashCode() * 31) + this.sectionType.hashCode()) * 31;
            String str = this.content;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "SolveAppendStepTitleV2(stepId=" + this.stepId + ", sectionType=" + this.sectionType + ", content=" + this.content + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SolveAppendStepTitleV2(@NotNull String str, @NotNull SectionTypeV2 sectionTypeV2, @Nullable String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "stepId");
            Intrinsics.checkNotNullParameter(sectionTypeV2, "sectionType");
            this.stepId = str;
            this.sectionType = sectionTypeV2;
            this.content = str2;
        }
    }

    private WebViewEventV2() {
    }
}
