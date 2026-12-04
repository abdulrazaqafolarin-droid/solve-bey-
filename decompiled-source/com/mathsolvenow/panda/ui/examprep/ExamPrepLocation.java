package com.mathsolvenow.panda.ui.examprep;

import androidx.annotation.Keep;
import com.google.gson.JsonObject;
import com.mathsolvenow.panda.data.model.bean.QuestionStatusFieldMapper;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExamPrepModels.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0001,Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001dJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jg\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010'\u001a\u00020\u00172\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019¨\u0006-"}, d2 = {"Lcom/mathsolvenow/panda/ui/examprep/ExamPrepLocation;", "", "epId", "", "outlineId", "packageId", "status", "examCode", "examFamily", "epType", CampaignEx.JSON_KEY_TITLE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEpId", "()Ljava/lang/String;", "getOutlineId", "getPackageId", "getStatus", "getExamCode", "getExamFamily", "getEpType", "getTitle", "failed", "", "getFailed", "()Z", QuestionStatusFieldMapper.VIDEO_STATUS_GENERATING, "getGenerating", "parameters", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExamPrepModels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamPrepModels.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepLocation\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,73:1\n136#2,9:74\n216#2:83\n217#2:86\n145#2:87\n1#3:84\n1#3:85\n*S KotlinDebug\n*F\n+ 1 ExamPrepModels.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepLocation\n*L\n17#1:74,9\n17#1:83\n17#1:86\n17#1:87\n17#1:85\n*E\n"})
public final /* data */ class ExamPrepLocation {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String epId;

    @Nullable
    private final String epType;

    @Nullable
    private final String examCode;

    @Nullable
    private final String examFamily;

    @Nullable
    private final String outlineId;

    @Nullable
    private final String packageId;

    @Nullable
    private final String status;

    @Nullable
    private final String title;

    /* JADX INFO: compiled from: ExamPrepModels.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/ui/examprep/ExamPrepLocation$Companion;", "", "<init>", "()V", "from", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepLocation;", "json", "Lcom/google/gson/JsonObject;", CampaignEx.JSON_KEY_TITLE, "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ ExamPrepLocation from$default(Companion companion, JsonObject jsonObject, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            return companion.from(jsonObject, str);
        }

        @Nullable
        public final ExamPrepLocation from(@NotNull JsonObject json, @Nullable String title) {
            Intrinsics.checkNotNullParameter(json, "json");
            String strText = ExamPrepModelsKt.text(json, "epId");
            if (strText == null) {
                return null;
            }
            String strText2 = ExamPrepModelsKt.text(json, "outlineId");
            String strText3 = ExamPrepModelsKt.text(json, "packageId");
            String strText4 = ExamPrepModelsKt.text(json, "status");
            String strText5 = ExamPrepModelsKt.text(json, "examCode");
            String strText6 = ExamPrepModelsKt.text(json, "examFamily");
            if (strText6 == null) {
                strText6 = ExamPrepModelsKt.text(json, "examFamilyId");
            }
            return new ExamPrepLocation(strText, strText2, strText3, strText4, strText5, strText6, ExamPrepModelsKt.text(json, "epType"), title);
        }

        public Companion() {
        }
    }

    public ExamPrepLocation(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        Intrinsics.checkNotNullParameter(str, "epId");
        this.epId = str;
        this.outlineId = str2;
        this.packageId = str3;
        this.status = str4;
        this.examCode = str5;
        this.examFamily = str6;
        this.epType = str7;
        this.title = str8;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEpId() {
        return this.epId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOutlineId() {
        return this.outlineId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPackageId() {
        return this.packageId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getExamCode() {
        return this.examCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getExamFamily() {
        return this.examFamily;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getEpType() {
        return this.epType;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final ExamPrepLocation copy(@NotNull String epId, @Nullable String outlineId, @Nullable String packageId, @Nullable String status, @Nullable String examCode, @Nullable String examFamily, @Nullable String epType, @Nullable String title) {
        Intrinsics.checkNotNullParameter(epId, "epId");
        return new ExamPrepLocation(epId, outlineId, packageId, status, examCode, examFamily, epType, title);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExamPrepLocation)) {
            return false;
        }
        ExamPrepLocation examPrepLocation = (ExamPrepLocation) other;
        return Intrinsics.areEqual(this.epId, examPrepLocation.epId) && Intrinsics.areEqual(this.outlineId, examPrepLocation.outlineId) && Intrinsics.areEqual(this.packageId, examPrepLocation.packageId) && Intrinsics.areEqual(this.status, examPrepLocation.status) && Intrinsics.areEqual(this.examCode, examPrepLocation.examCode) && Intrinsics.areEqual(this.examFamily, examPrepLocation.examFamily) && Intrinsics.areEqual(this.epType, examPrepLocation.epType) && Intrinsics.areEqual(this.title, examPrepLocation.title);
    }

    @NotNull
    public final String getEpId() {
        return this.epId;
    }

    @Nullable
    public final String getEpType() {
        return this.epType;
    }

    @Nullable
    public final String getExamCode() {
        return this.examCode;
    }

    @Nullable
    public final String getExamFamily() {
        return this.examFamily;
    }

    public final boolean getFailed() {
        return Intrinsics.areEqual(this.status, "FAIL");
    }

    public final boolean getGenerating() {
        return (this.status == null || SetsKt.setOf(new String[]{"DONE", "READY", "SUCCESS", "FAIL"}).contains(this.status)) ? false : true;
    }

    @Nullable
    public final String getOutlineId() {
        return this.outlineId;
    }

    @Nullable
    public final String getPackageId() {
        return this.packageId;
    }

    @Nullable
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.epId.hashCode() * 31;
        String str = this.outlineId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.packageId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.status;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.examCode;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.examFamily;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.epType;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.title;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    @NotNull
    public final Map<String, String> parameters() {
        Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("epId", this.epId), TuplesKt.to("outlineId", this.outlineId), TuplesKt.to("packageId", this.packageId), TuplesKt.to("status", this.status), TuplesKt.to("examCode", this.examCode), TuplesKt.to("examFamily", this.examFamily), TuplesKt.to("epType", this.epType), TuplesKt.to("planTitle", this.title)});
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : mapMapOf.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            Pair pair = str2 != null ? TuplesKt.to(str, str2) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return MapsKt.toMap(arrayList);
    }

    @NotNull
    public String toString() {
        return "ExamPrepLocation(epId=" + this.epId + ", outlineId=" + this.outlineId + ", packageId=" + this.packageId + ", status=" + this.status + ", examCode=" + this.examCode + ", examFamily=" + this.examFamily + ", epType=" + this.epType + ", title=" + this.title + ")";
    }

    public /* synthetic */ ExamPrepLocation(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) == 0 ? str8 : null);
    }
}
