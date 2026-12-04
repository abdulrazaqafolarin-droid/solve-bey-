package com.mathsolvenow.panda.ui.view;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FaqAreaView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJN\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000eJ\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0012R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001f\u001a\u0004\b(\u0010\u000eR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u001f\u001a\u0004\b*\u0010\u000e¨\u0006+"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/FaqAnswer;", "", "", MimeTypes.BASE_TYPE_TEXT, "", "Lcom/mathsolvenow/panda/ui/view/FaqSubItem;", "subItems", "", "hasHyperlink", "hyperlinkText", "hyperlinkUrl", "<init>", "(Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "()Z", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/view/FaqAnswer;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getText", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "getSubItems", "c", "Z", "getHasHyperlink", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getHyperlinkText", "e", "getHyperlinkUrl", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FaqAnswer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final List<FaqSubItem> subItems;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean hasHyperlink;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final String hyperlinkText;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final String hyperlinkUrl;

    public FaqAnswer(@NotNull String str, @Nullable List<FaqSubItem> list, boolean z, @Nullable String str2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(str, MimeTypes.BASE_TYPE_TEXT);
        this.text = str;
        this.subItems = list;
        this.hasHyperlink = z;
        this.hyperlinkText = str2;
        this.hyperlinkUrl = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FaqAnswer copy$default(FaqAnswer faqAnswer, String str, List list, boolean z, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = faqAnswer.text;
        }
        if ((i & 2) != 0) {
            list = faqAnswer.subItems;
        }
        List list2 = list;
        if ((i & 4) != 0) {
            z = faqAnswer.hasHyperlink;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            str2 = faqAnswer.hyperlinkText;
        }
        String str4 = str2;
        if ((i & 16) != 0) {
            str3 = faqAnswer.hyperlinkUrl;
        }
        return faqAnswer.copy(str, list2, z2, str4, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final List<FaqSubItem> component2() {
        return this.subItems;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHasHyperlink() {
        return this.hasHyperlink;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHyperlinkText() {
        return this.hyperlinkText;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getHyperlinkUrl() {
        return this.hyperlinkUrl;
    }

    @NotNull
    public final FaqAnswer copy(@NotNull String text, @Nullable List<FaqSubItem> subItems, boolean hasHyperlink, @Nullable String hyperlinkText, @Nullable String hyperlinkUrl) {
        Intrinsics.checkNotNullParameter(text, MimeTypes.BASE_TYPE_TEXT);
        return new FaqAnswer(text, subItems, hasHyperlink, hyperlinkText, hyperlinkUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FaqAnswer)) {
            return false;
        }
        FaqAnswer faqAnswer = (FaqAnswer) other;
        return Intrinsics.areEqual(this.text, faqAnswer.text) && Intrinsics.areEqual(this.subItems, faqAnswer.subItems) && this.hasHyperlink == faqAnswer.hasHyperlink && Intrinsics.areEqual(this.hyperlinkText, faqAnswer.hyperlinkText) && Intrinsics.areEqual(this.hyperlinkUrl, faqAnswer.hyperlinkUrl);
    }

    public final boolean getHasHyperlink() {
        return this.hasHyperlink;
    }

    @Nullable
    public final String getHyperlinkText() {
        return this.hyperlinkText;
    }

    @Nullable
    public final String getHyperlinkUrl() {
        return this.hyperlinkUrl;
    }

    @Nullable
    public final List<FaqSubItem> getSubItems() {
        return this.subItems;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        List<FaqSubItem> list = this.subItems;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + Boolean.hashCode(this.hasHyperlink)) * 31;
        String str = this.hyperlinkText;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.hyperlinkUrl;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FaqAnswer(text=" + this.text + ", subItems=" + this.subItems + ", hasHyperlink=" + this.hasHyperlink + ", hyperlinkText=" + this.hyperlinkText + ", hyperlinkUrl=" + this.hyperlinkUrl + ")";
    }

    public /* synthetic */ FaqAnswer(String str, List list, boolean z, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : list, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3);
    }
}
