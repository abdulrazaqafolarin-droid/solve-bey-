package com.mathsolvenow.panda.data.model.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QuestionBean.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/QuestionVideoGeneratorResultBean;", "", "htmlVideoStatus", "", "htmlVideoUrl", "htmlVideoCoverStatus", "htmlVideoCoverUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHtmlVideoStatus", "()Ljava/lang/String;", "getHtmlVideoUrl", "getHtmlVideoCoverStatus", "getHtmlVideoCoverUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class QuestionVideoGeneratorResultBean {

    @Nullable
    private final String htmlVideoCoverStatus;

    @Nullable
    private final String htmlVideoCoverUrl;

    @Nullable
    private final String htmlVideoStatus;

    @Nullable
    private final String htmlVideoUrl;

    public QuestionVideoGeneratorResultBean() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ QuestionVideoGeneratorResultBean copy$default(QuestionVideoGeneratorResultBean questionVideoGeneratorResultBean, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = questionVideoGeneratorResultBean.htmlVideoStatus;
        }
        if ((i & 2) != 0) {
            str2 = questionVideoGeneratorResultBean.htmlVideoUrl;
        }
        if ((i & 4) != 0) {
            str3 = questionVideoGeneratorResultBean.htmlVideoCoverStatus;
        }
        if ((i & 8) != 0) {
            str4 = questionVideoGeneratorResultBean.htmlVideoCoverUrl;
        }
        return questionVideoGeneratorResultBean.copy(str, str2, str3, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHtmlVideoStatus() {
        return this.htmlVideoStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHtmlVideoUrl() {
        return this.htmlVideoUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHtmlVideoCoverStatus() {
        return this.htmlVideoCoverStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHtmlVideoCoverUrl() {
        return this.htmlVideoCoverUrl;
    }

    @NotNull
    public final QuestionVideoGeneratorResultBean copy(@Nullable String htmlVideoStatus, @Nullable String htmlVideoUrl, @Nullable String htmlVideoCoverStatus, @Nullable String htmlVideoCoverUrl) {
        return new QuestionVideoGeneratorResultBean(htmlVideoStatus, htmlVideoUrl, htmlVideoCoverStatus, htmlVideoCoverUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuestionVideoGeneratorResultBean)) {
            return false;
        }
        QuestionVideoGeneratorResultBean questionVideoGeneratorResultBean = (QuestionVideoGeneratorResultBean) other;
        return Intrinsics.areEqual(this.htmlVideoStatus, questionVideoGeneratorResultBean.htmlVideoStatus) && Intrinsics.areEqual(this.htmlVideoUrl, questionVideoGeneratorResultBean.htmlVideoUrl) && Intrinsics.areEqual(this.htmlVideoCoverStatus, questionVideoGeneratorResultBean.htmlVideoCoverStatus) && Intrinsics.areEqual(this.htmlVideoCoverUrl, questionVideoGeneratorResultBean.htmlVideoCoverUrl);
    }

    @Nullable
    public final String getHtmlVideoCoverStatus() {
        return this.htmlVideoCoverStatus;
    }

    @Nullable
    public final String getHtmlVideoCoverUrl() {
        return this.htmlVideoCoverUrl;
    }

    @Nullable
    public final String getHtmlVideoStatus() {
        return this.htmlVideoStatus;
    }

    @Nullable
    public final String getHtmlVideoUrl() {
        return this.htmlVideoUrl;
    }

    public int hashCode() {
        String str = this.htmlVideoStatus;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.htmlVideoUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.htmlVideoCoverStatus;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.htmlVideoCoverUrl;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "QuestionVideoGeneratorResultBean(htmlVideoStatus=" + this.htmlVideoStatus + ", htmlVideoUrl=" + this.htmlVideoUrl + ", htmlVideoCoverStatus=" + this.htmlVideoCoverStatus + ", htmlVideoCoverUrl=" + this.htmlVideoCoverUrl + ")";
    }

    public QuestionVideoGeneratorResultBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.htmlVideoStatus = str;
        this.htmlVideoUrl = str2;
        this.htmlVideoCoverStatus = str3;
        this.htmlVideoCoverUrl = str4;
    }

    public /* synthetic */ QuestionVideoGeneratorResultBean(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }
}
