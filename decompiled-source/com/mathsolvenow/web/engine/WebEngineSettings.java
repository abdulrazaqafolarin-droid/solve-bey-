package com.mathsolvenow.web.engine;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WebEngine.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016JX\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0013J\u001a\u0010\u001e\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010!\u001a\u0004\b(\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0013R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010!\u001a\u0004\b-\u0010\u000eR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u0010\u0016¨\u00061"}, d2 = {"Lcom/mathsolvenow/web/engine/WebEngineSettings;", "", "", "debuggingEnabled", "javaScriptEnabled", "domStorageEnabled", "mediaRequiresGesture", "", "cacheMode", "blockNetworkLoads", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "<init>", "(ZZZZIZLjava/lang/Integer;)V", "component1", "()Z", "component2", "component3", "component4", "component5", "()I", "component6", "component7", "()Ljava/lang/Integer;", "copy", "(ZZZZIZLjava/lang/Integer;)Lcom/mathsolvenow/web/engine/WebEngineSettings;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getDebuggingEnabled", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getJavaScriptEnabled", "c", "getDomStorageEnabled", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getMediaRequiresGesture", "e", "I", "getCacheMode", "f", "getBlockNetworkLoads", "g", "Ljava/lang/Integer;", "getBackgroundColor", "web-engine_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WebEngineSettings {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean debuggingEnabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean javaScriptEnabled;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean domStorageEnabled;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean mediaRequiresGesture;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final int cacheMode;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean blockNetworkLoads;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer backgroundColor;

    public WebEngineSettings() {
        this(false, false, false, false, 0, false, null, 127, null);
    }

    public static /* synthetic */ WebEngineSettings copy$default(WebEngineSettings webEngineSettings, boolean z, boolean z2, boolean z3, boolean z4, int i, boolean z5, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = webEngineSettings.debuggingEnabled;
        }
        if ((i2 & 2) != 0) {
            z2 = webEngineSettings.javaScriptEnabled;
        }
        boolean z6 = z2;
        if ((i2 & 4) != 0) {
            z3 = webEngineSettings.domStorageEnabled;
        }
        boolean z7 = z3;
        if ((i2 & 8) != 0) {
            z4 = webEngineSettings.mediaRequiresGesture;
        }
        boolean z8 = z4;
        if ((i2 & 16) != 0) {
            i = webEngineSettings.cacheMode;
        }
        int i3 = i;
        if ((i2 & 32) != 0) {
            z5 = webEngineSettings.blockNetworkLoads;
        }
        boolean z9 = z5;
        if ((i2 & 64) != 0) {
            num = webEngineSettings.backgroundColor;
        }
        return webEngineSettings.copy(z, z6, z7, z8, i3, z9, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getDebuggingEnabled() {
        return this.debuggingEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getJavaScriptEnabled() {
        return this.javaScriptEnabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getDomStorageEnabled() {
        return this.domStorageEnabled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getMediaRequiresGesture() {
        return this.mediaRequiresGesture;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getCacheMode() {
        return this.cacheMode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getBlockNetworkLoads() {
        return this.blockNetworkLoads;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getBackgroundColor() {
        return this.backgroundColor;
    }

    @NotNull
    public final WebEngineSettings copy(boolean debuggingEnabled, boolean javaScriptEnabled, boolean domStorageEnabled, boolean mediaRequiresGesture, int cacheMode, boolean blockNetworkLoads, @Nullable Integer backgroundColor) {
        return new WebEngineSettings(debuggingEnabled, javaScriptEnabled, domStorageEnabled, mediaRequiresGesture, cacheMode, blockNetworkLoads, backgroundColor);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebEngineSettings)) {
            return false;
        }
        WebEngineSettings webEngineSettings = (WebEngineSettings) other;
        return this.debuggingEnabled == webEngineSettings.debuggingEnabled && this.javaScriptEnabled == webEngineSettings.javaScriptEnabled && this.domStorageEnabled == webEngineSettings.domStorageEnabled && this.mediaRequiresGesture == webEngineSettings.mediaRequiresGesture && this.cacheMode == webEngineSettings.cacheMode && this.blockNetworkLoads == webEngineSettings.blockNetworkLoads && Intrinsics.areEqual(this.backgroundColor, webEngineSettings.backgroundColor);
    }

    @Nullable
    public final Integer getBackgroundColor() {
        return this.backgroundColor;
    }

    public final boolean getBlockNetworkLoads() {
        return this.blockNetworkLoads;
    }

    public final int getCacheMode() {
        return this.cacheMode;
    }

    public final boolean getDebuggingEnabled() {
        return this.debuggingEnabled;
    }

    public final boolean getDomStorageEnabled() {
        return this.domStorageEnabled;
    }

    public final boolean getJavaScriptEnabled() {
        return this.javaScriptEnabled;
    }

    public final boolean getMediaRequiresGesture() {
        return this.mediaRequiresGesture;
    }

    public int hashCode() {
        int iHashCode = ((((((((((Boolean.hashCode(this.debuggingEnabled) * 31) + Boolean.hashCode(this.javaScriptEnabled)) * 31) + Boolean.hashCode(this.domStorageEnabled)) * 31) + Boolean.hashCode(this.mediaRequiresGesture)) * 31) + Integer.hashCode(this.cacheMode)) * 31) + Boolean.hashCode(this.blockNetworkLoads)) * 31;
        Integer num = this.backgroundColor;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    @NotNull
    public String toString() {
        return "WebEngineSettings(debuggingEnabled=" + this.debuggingEnabled + ", javaScriptEnabled=" + this.javaScriptEnabled + ", domStorageEnabled=" + this.domStorageEnabled + ", mediaRequiresGesture=" + this.mediaRequiresGesture + ", cacheMode=" + this.cacheMode + ", blockNetworkLoads=" + this.blockNetworkLoads + ", backgroundColor=" + this.backgroundColor + ")";
    }

    public WebEngineSettings(boolean z, boolean z2, boolean z3, boolean z4, int i, boolean z5, @Nullable Integer num) {
        this.debuggingEnabled = z;
        this.javaScriptEnabled = z2;
        this.domStorageEnabled = z3;
        this.mediaRequiresGesture = z4;
        this.cacheMode = i;
        this.blockNetworkLoads = z5;
        this.backgroundColor = num;
    }

    public /* synthetic */ WebEngineSettings(boolean z, boolean z2, boolean z3, boolean z4, int i, boolean z5, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? true : z2, (i2 & 4) != 0 ? true : z3, (i2 & 8) == 0 ? z4 : true, (i2 & 16) != 0 ? -1 : i, (i2 & 32) == 0 ? z5 : false, (i2 & 64) != 0 ? null : num);
    }
}
