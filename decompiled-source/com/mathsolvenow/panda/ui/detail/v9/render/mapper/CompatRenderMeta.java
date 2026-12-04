package com.mathsolvenow.panda.ui.detail.v9.render.mapper;

import com.mathsolvenow.panda.analytics.MetaAppDataContract;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CompatSolveContentMapper.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\bO\b\u0086\b\u0018\u00002\u00020\u0001B³\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001aJ\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\nHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001aJ\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001aJ\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b'\u0010\u001cJ\u0010\u0010(\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u001aJ\u0010\u0010)\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b)\u0010\u001cJ\u0010\u0010*\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b*\u0010\u001aJ\u0010\u0010+\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b+\u0010\u001aJ\u0010\u0010,\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b,\u0010\u001aJ\u0010\u0010-\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b-\u0010\u001aJ\u0010\u0010.\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b.\u0010\u001aJÂ\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b1\u0010\u001cJ\u0010\u00102\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b2\u0010\u001fJ\u001a\u00104\u001a\u00020\u00022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b4\u00105R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b<\u0010:\u001a\u0004\b=\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010\u001fR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bA\u00107\u001a\u0004\b\t\u0010\u001aR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010\"R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bE\u00107\u001a\u0004\b\f\u0010\u001aR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bF\u00107\u001a\u0004\b\r\u0010\u001aR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010&R\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bJ\u0010:\u001a\u0004\bK\u0010\u001cR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bL\u00107\u001a\u0004\bM\u0010\u001aR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bN\u0010:\u001a\u0004\bO\u0010\u001cR\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bP\u00107\u001a\u0004\bQ\u0010\u001aR\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bR\u00107\u001a\u0004\bS\u0010\u001aR\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bT\u00107\u001a\u0004\b\u0014\u0010\u001aR\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bU\u00107\u001a\u0004\bV\u0010\u001aR\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bW\u00107\u001a\u0004\bX\u0010\u001a¨\u0006Y"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMeta;", "", "", "darkMode", "", "language", "uiLanguage", "", "containerWidth", "isStreamDone", "", "experimentTags", "isVisualAnnotation", "isMultiModel", "hasThinking", "feedbackState", "showFollowUpHistory", "renderProtocol", "legacyCompatMode", "componentTabsInH5", "isAITutorV2EnterEnable", "aitutorEntryDismissed", "showUpgradeVip", "<init>", "(ZLjava/lang/String;Ljava/lang/String;IZLjava/util/List;ZZLjava/lang/Boolean;Ljava/lang/String;ZLjava/lang/String;ZZZZZ)V", "component1", "()Z", "component2", "()Ljava/lang/String;", "component3", "component4", "()I", "component5", "component6", "()Ljava/util/List;", "component7", "component8", "component9", "()Ljava/lang/Boolean;", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "(ZLjava/lang/String;Ljava/lang/String;IZLjava/util/List;ZZLjava/lang/Boolean;Ljava/lang/String;ZLjava/lang/String;ZZZZZ)Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMeta;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getDarkMode", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getLanguage", "c", "getUiLanguage", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "I", "getContainerWidth", "e", "f", "Ljava/util/List;", "getExperimentTags", "g", "h", "i", "Ljava/lang/Boolean;", "getHasThinking", "j", "getFeedbackState", CampaignEx.JSON_KEY_AD_K, "getShowFollowUpHistory", "l", "getRenderProtocol", "m", "getLegacyCompatMode", "n", "getComponentTabsInH5", "o", TtmlNode.TAG_P, "getAitutorEntryDismissed", CampaignEx.JSON_KEY_AD_Q, "getShowUpgradeVip", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CompatRenderMeta {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean darkMode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String language;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String uiLanguage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final int containerWidth;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean isStreamDone;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> experimentTags;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean isVisualAnnotation;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean isMultiModel;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    public final Boolean hasThinking;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String feedbackState;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final boolean showFollowUpHistory;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final String renderProtocol;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final boolean legacyCompatMode;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final boolean componentTabsInH5;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public final boolean isAITutorV2EnterEnable;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public final boolean aitutorEntryDismissed;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    public final boolean showUpgradeVip;

    public CompatRenderMeta(boolean z, @NotNull String str, @NotNull String str2, int i, boolean z2, @NotNull List<String> list, boolean z3, boolean z4, @Nullable Boolean bool, @NotNull String str3, boolean z5, @NotNull String str4, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        Intrinsics.checkNotNullParameter(str, "language");
        Intrinsics.checkNotNullParameter(str2, "uiLanguage");
        Intrinsics.checkNotNullParameter(list, "experimentTags");
        Intrinsics.checkNotNullParameter(str3, "feedbackState");
        Intrinsics.checkNotNullParameter(str4, "renderProtocol");
        this.darkMode = z;
        this.language = str;
        this.uiLanguage = str2;
        this.containerWidth = i;
        this.isStreamDone = z2;
        this.experimentTags = list;
        this.isVisualAnnotation = z3;
        this.isMultiModel = z4;
        this.hasThinking = bool;
        this.feedbackState = str3;
        this.showFollowUpHistory = z5;
        this.renderProtocol = str4;
        this.legacyCompatMode = z6;
        this.componentTabsInH5 = z7;
        this.isAITutorV2EnterEnable = z8;
        this.aitutorEntryDismissed = z9;
        this.showUpgradeVip = z10;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getDarkMode() {
        return this.darkMode;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getFeedbackState() {
        return this.feedbackState;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getShowFollowUpHistory() {
        return this.showFollowUpHistory;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getRenderProtocol() {
        return this.renderProtocol;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getLegacyCompatMode() {
        return this.legacyCompatMode;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getComponentTabsInH5() {
        return this.componentTabsInH5;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getIsAITutorV2EnterEnable() {
        return this.isAITutorV2EnterEnable;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getAitutorEntryDismissed() {
        return this.aitutorEntryDismissed;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getShowUpgradeVip() {
        return this.showUpgradeVip;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUiLanguage() {
        return this.uiLanguage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getContainerWidth() {
        return this.containerWidth;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsStreamDone() {
        return this.isStreamDone;
    }

    @NotNull
    public final List<String> component6() {
        return this.experimentTags;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsVisualAnnotation() {
        return this.isVisualAnnotation;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsMultiModel() {
        return this.isMultiModel;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getHasThinking() {
        return this.hasThinking;
    }

    @NotNull
    public final CompatRenderMeta copy(boolean darkMode, @NotNull String language, @NotNull String uiLanguage, int containerWidth, boolean isStreamDone, @NotNull List<String> experimentTags, boolean isVisualAnnotation, boolean isMultiModel, @Nullable Boolean hasThinking, @NotNull String feedbackState, boolean showFollowUpHistory, @NotNull String renderProtocol, boolean legacyCompatMode, boolean componentTabsInH5, boolean isAITutorV2EnterEnable, boolean aitutorEntryDismissed, boolean showUpgradeVip) {
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(uiLanguage, "uiLanguage");
        Intrinsics.checkNotNullParameter(experimentTags, "experimentTags");
        Intrinsics.checkNotNullParameter(feedbackState, "feedbackState");
        Intrinsics.checkNotNullParameter(renderProtocol, "renderProtocol");
        return new CompatRenderMeta(darkMode, language, uiLanguage, containerWidth, isStreamDone, experimentTags, isVisualAnnotation, isMultiModel, hasThinking, feedbackState, showFollowUpHistory, renderProtocol, legacyCompatMode, componentTabsInH5, isAITutorV2EnterEnable, aitutorEntryDismissed, showUpgradeVip);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompatRenderMeta)) {
            return false;
        }
        CompatRenderMeta compatRenderMeta = (CompatRenderMeta) other;
        return this.darkMode == compatRenderMeta.darkMode && Intrinsics.areEqual(this.language, compatRenderMeta.language) && Intrinsics.areEqual(this.uiLanguage, compatRenderMeta.uiLanguage) && this.containerWidth == compatRenderMeta.containerWidth && this.isStreamDone == compatRenderMeta.isStreamDone && Intrinsics.areEqual(this.experimentTags, compatRenderMeta.experimentTags) && this.isVisualAnnotation == compatRenderMeta.isVisualAnnotation && this.isMultiModel == compatRenderMeta.isMultiModel && Intrinsics.areEqual(this.hasThinking, compatRenderMeta.hasThinking) && Intrinsics.areEqual(this.feedbackState, compatRenderMeta.feedbackState) && this.showFollowUpHistory == compatRenderMeta.showFollowUpHistory && Intrinsics.areEqual(this.renderProtocol, compatRenderMeta.renderProtocol) && this.legacyCompatMode == compatRenderMeta.legacyCompatMode && this.componentTabsInH5 == compatRenderMeta.componentTabsInH5 && this.isAITutorV2EnterEnable == compatRenderMeta.isAITutorV2EnterEnable && this.aitutorEntryDismissed == compatRenderMeta.aitutorEntryDismissed && this.showUpgradeVip == compatRenderMeta.showUpgradeVip;
    }

    public final boolean getAitutorEntryDismissed() {
        return this.aitutorEntryDismissed;
    }

    public final boolean getComponentTabsInH5() {
        return this.componentTabsInH5;
    }

    public final int getContainerWidth() {
        return this.containerWidth;
    }

    public final boolean getDarkMode() {
        return this.darkMode;
    }

    @NotNull
    public final List<String> getExperimentTags() {
        return this.experimentTags;
    }

    @NotNull
    public final String getFeedbackState() {
        return this.feedbackState;
    }

    @Nullable
    public final Boolean getHasThinking() {
        return this.hasThinking;
    }

    @NotNull
    public final String getLanguage() {
        return this.language;
    }

    public final boolean getLegacyCompatMode() {
        return this.legacyCompatMode;
    }

    @NotNull
    public final String getRenderProtocol() {
        return this.renderProtocol;
    }

    public final boolean getShowFollowUpHistory() {
        return this.showFollowUpHistory;
    }

    public final boolean getShowUpgradeVip() {
        return this.showUpgradeVip;
    }

    @NotNull
    public final String getUiLanguage() {
        return this.uiLanguage;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((Boolean.hashCode(this.darkMode) * 31) + this.language.hashCode()) * 31) + this.uiLanguage.hashCode()) * 31) + Integer.hashCode(this.containerWidth)) * 31) + Boolean.hashCode(this.isStreamDone)) * 31) + this.experimentTags.hashCode()) * 31) + Boolean.hashCode(this.isVisualAnnotation)) * 31) + Boolean.hashCode(this.isMultiModel)) * 31;
        Boolean bool = this.hasThinking;
        return ((((((((((((((((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + this.feedbackState.hashCode()) * 31) + Boolean.hashCode(this.showFollowUpHistory)) * 31) + this.renderProtocol.hashCode()) * 31) + Boolean.hashCode(this.legacyCompatMode)) * 31) + Boolean.hashCode(this.componentTabsInH5)) * 31) + Boolean.hashCode(this.isAITutorV2EnterEnable)) * 31) + Boolean.hashCode(this.aitutorEntryDismissed)) * 31) + Boolean.hashCode(this.showUpgradeVip);
    }

    public final boolean isAITutorV2EnterEnable() {
        return this.isAITutorV2EnterEnable;
    }

    public final boolean isMultiModel() {
        return this.isMultiModel;
    }

    public final boolean isStreamDone() {
        return this.isStreamDone;
    }

    public final boolean isVisualAnnotation() {
        return this.isVisualAnnotation;
    }

    @NotNull
    public String toString() {
        return "CompatRenderMeta(darkMode=" + this.darkMode + ", language=" + this.language + ", uiLanguage=" + this.uiLanguage + ", containerWidth=" + this.containerWidth + ", isStreamDone=" + this.isStreamDone + ", experimentTags=" + this.experimentTags + ", isVisualAnnotation=" + this.isVisualAnnotation + ", isMultiModel=" + this.isMultiModel + ", hasThinking=" + this.hasThinking + ", feedbackState=" + this.feedbackState + ", showFollowUpHistory=" + this.showFollowUpHistory + ", renderProtocol=" + this.renderProtocol + ", legacyCompatMode=" + this.legacyCompatMode + ", componentTabsInH5=" + this.componentTabsInH5 + ", isAITutorV2EnterEnable=" + this.isAITutorV2EnterEnable + ", aitutorEntryDismissed=" + this.aitutorEntryDismissed + ", showUpgradeVip=" + this.showUpgradeVip + ")";
    }

    public /* synthetic */ CompatRenderMeta(boolean z, String str, String str2, int i, boolean z2, List list, boolean z3, boolean z4, Boolean bool, String str3, boolean z5, String str4, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, str, (i2 & 4) != 0 ? str : str2, i, (i2 & 16) != 0 ? true : z2, (i2 & 32) != 0 ? CollectionsKt.emptyList() : list, (i2 & 64) != 0 ? false : z3, (i2 & 128) != 0 ? false : z4, (i2 & 256) != 0 ? null : bool, (i2 & 512) != 0 ? "" : str3, (i2 & 1024) != 0 ? false : z5, (i2 & MetaAppDataContract.PROPERTY_MAX_LENGTH) != 0 ? "" : str4, (i2 & 4096) != 0 ? false : z6, (i2 & 8192) != 0 ? false : z7, (i2 & 16384) != 0 ? false : z8, (32768 & i2) != 0 ? true : z9, (i2 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? false : z10);
    }
}
