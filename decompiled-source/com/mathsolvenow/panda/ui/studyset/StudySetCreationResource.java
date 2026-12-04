package com.mathsolvenow.panda.ui.studyset;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StudySetCreationPolicy.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0080\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0018\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JL\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0017\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010\rR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0011R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u0013¨\u0006*"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationResource;", "", "", RewardPlus.NAME, "type", "url", "", "", "pages", "pageCount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/util/List;", "component5", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;)Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationResource;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getName", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getType", "c", "getUrl", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/List;", "getPages", "e", "Ljava/lang/Integer;", "getPageCount", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StudySetCreationResource {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @SerializedName(RewardPlus.NAME)
    @NotNull
    private final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @SerializedName("type")
    @NotNull
    private final String type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @SerializedName("url")
    @NotNull
    private final String url;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @SerializedName("pages")
    @Nullable
    private final List<Integer> pages;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @SerializedName("pageCount")
    @Nullable
    private final Integer pageCount;

    public StudySetCreationResource(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable List<Integer> list, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(str, RewardPlus.NAME);
        Intrinsics.checkNotNullParameter(str2, "type");
        Intrinsics.checkNotNullParameter(str3, "url");
        this.name = str;
        this.type = str2;
        this.url = str3;
        this.pages = list;
        this.pageCount = num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StudySetCreationResource copy$default(StudySetCreationResource studySetCreationResource, String str, String str2, String str3, List list, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = studySetCreationResource.name;
        }
        if ((i & 2) != 0) {
            str2 = studySetCreationResource.type;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = studySetCreationResource.url;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            list = studySetCreationResource.pages;
        }
        List list2 = list;
        if ((i & 16) != 0) {
            num = studySetCreationResource.pageCount;
        }
        return studySetCreationResource.copy(str, str4, str5, list2, num);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    public final List<Integer> component4() {
        return this.pages;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getPageCount() {
        return this.pageCount;
    }

    @NotNull
    public final StudySetCreationResource copy(@NotNull String name, @NotNull String type, @NotNull String url, @Nullable List<Integer> pages, @Nullable Integer pageCount) {
        Intrinsics.checkNotNullParameter(name, RewardPlus.NAME);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(url, "url");
        return new StudySetCreationResource(name, type, url, pages, pageCount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StudySetCreationResource)) {
            return false;
        }
        StudySetCreationResource studySetCreationResource = (StudySetCreationResource) other;
        return Intrinsics.areEqual(this.name, studySetCreationResource.name) && Intrinsics.areEqual(this.type, studySetCreationResource.type) && Intrinsics.areEqual(this.url, studySetCreationResource.url) && Intrinsics.areEqual(this.pages, studySetCreationResource.pages) && Intrinsics.areEqual(this.pageCount, studySetCreationResource.pageCount);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final Integer getPageCount() {
        return this.pageCount;
    }

    @Nullable
    public final List<Integer> getPages() {
        return this.pages;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = ((((this.name.hashCode() * 31) + this.type.hashCode()) * 31) + this.url.hashCode()) * 31;
        List<Integer> list = this.pages;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.pageCount;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "StudySetCreationResource(name=" + this.name + ", type=" + this.type + ", url=" + this.url + ", pages=" + this.pages + ", pageCount=" + this.pageCount + ")";
    }

    public /* synthetic */ StudySetCreationResource(String str, String str2, String str3, List list, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : num);
    }
}
