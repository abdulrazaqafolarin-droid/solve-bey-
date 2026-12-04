package com.mathsolvenow.panda.ui.detail.v9.render.mapper;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CompatSolveContentMapper.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ>\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010\r¨\u0006$"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMedia;", "", "", "", "displayModules", "htmlVideoStatus", "htmlVideoCoverUrl", "htmlImagesJson", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMedia;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getDisplayModules", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getHtmlVideoStatus", "c", "getHtmlVideoCoverUrl", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getHtmlImagesJson", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CompatRenderMedia {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> displayModules;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String htmlVideoStatus;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String htmlVideoCoverUrl;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String htmlImagesJson;

    public CompatRenderMedia(@NotNull List<String> list, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(list, "displayModules");
        Intrinsics.checkNotNullParameter(str, "htmlVideoStatus");
        Intrinsics.checkNotNullParameter(str2, "htmlVideoCoverUrl");
        Intrinsics.checkNotNullParameter(str3, "htmlImagesJson");
        this.displayModules = list;
        this.htmlVideoStatus = str;
        this.htmlVideoCoverUrl = str2;
        this.htmlImagesJson = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CompatRenderMedia copy$default(CompatRenderMedia compatRenderMedia, List list, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = compatRenderMedia.displayModules;
        }
        if ((i & 2) != 0) {
            str = compatRenderMedia.htmlVideoStatus;
        }
        if ((i & 4) != 0) {
            str2 = compatRenderMedia.htmlVideoCoverUrl;
        }
        if ((i & 8) != 0) {
            str3 = compatRenderMedia.htmlImagesJson;
        }
        return compatRenderMedia.copy(list, str, str2, str3);
    }

    @NotNull
    public final List<String> component1() {
        return this.displayModules;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHtmlVideoStatus() {
        return this.htmlVideoStatus;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHtmlVideoCoverUrl() {
        return this.htmlVideoCoverUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHtmlImagesJson() {
        return this.htmlImagesJson;
    }

    @NotNull
    public final CompatRenderMedia copy(@NotNull List<String> displayModules, @NotNull String htmlVideoStatus, @NotNull String htmlVideoCoverUrl, @NotNull String htmlImagesJson) {
        Intrinsics.checkNotNullParameter(displayModules, "displayModules");
        Intrinsics.checkNotNullParameter(htmlVideoStatus, "htmlVideoStatus");
        Intrinsics.checkNotNullParameter(htmlVideoCoverUrl, "htmlVideoCoverUrl");
        Intrinsics.checkNotNullParameter(htmlImagesJson, "htmlImagesJson");
        return new CompatRenderMedia(displayModules, htmlVideoStatus, htmlVideoCoverUrl, htmlImagesJson);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompatRenderMedia)) {
            return false;
        }
        CompatRenderMedia compatRenderMedia = (CompatRenderMedia) other;
        return Intrinsics.areEqual(this.displayModules, compatRenderMedia.displayModules) && Intrinsics.areEqual(this.htmlVideoStatus, compatRenderMedia.htmlVideoStatus) && Intrinsics.areEqual(this.htmlVideoCoverUrl, compatRenderMedia.htmlVideoCoverUrl) && Intrinsics.areEqual(this.htmlImagesJson, compatRenderMedia.htmlImagesJson);
    }

    @NotNull
    public final List<String> getDisplayModules() {
        return this.displayModules;
    }

    @NotNull
    public final String getHtmlImagesJson() {
        return this.htmlImagesJson;
    }

    @NotNull
    public final String getHtmlVideoCoverUrl() {
        return this.htmlVideoCoverUrl;
    }

    @NotNull
    public final String getHtmlVideoStatus() {
        return this.htmlVideoStatus;
    }

    public int hashCode() {
        return (((((this.displayModules.hashCode() * 31) + this.htmlVideoStatus.hashCode()) * 31) + this.htmlVideoCoverUrl.hashCode()) * 31) + this.htmlImagesJson.hashCode();
    }

    @NotNull
    public String toString() {
        return "CompatRenderMedia(displayModules=" + this.displayModules + ", htmlVideoStatus=" + this.htmlVideoStatus + ", htmlVideoCoverUrl=" + this.htmlVideoCoverUrl + ", htmlImagesJson=" + this.htmlImagesJson + ")";
    }
}
