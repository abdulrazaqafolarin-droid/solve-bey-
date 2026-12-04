package com.mathsolvenow.panda.ui.examprep;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExamPrepModels.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u0000 52\u00020\u0001:\u00015B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017JR\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0011J\u0010\u0010\u001c\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b&\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u0017R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b/\u0010-\u001a\u0004\b0\u0010\u0017R\u0011\u00102\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b1\u0010\u0011R\u0011\u00104\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b3\u0010\u0011¨\u00066"}, d2 = {"Lcom/mathsolvenow/panda/ui/examprep/ExamPrepCourse;", "", "", "packageId", CampaignEx.JSON_KEY_TITLE, "examCode", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepLocation;", "location", "", "videos", "questions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mathsolvenow/panda/ui/examprep/ExamPrepLocation;Ljava/lang/Integer;Ljava/lang/Integer;)V", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepRoute;", "route", "()Lcom/mathsolvenow/panda/ui/examprep/ExamPrepRoute;", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lcom/mathsolvenow/panda/ui/examprep/ExamPrepLocation;", "component5", "()Ljava/lang/Integer;", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mathsolvenow/panda/ui/examprep/ExamPrepLocation;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/mathsolvenow/panda/ui/examprep/ExamPrepCourse;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getPackageId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getTitle", "c", "getExamCode", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepLocation;", "getLocation", "e", "Ljava/lang/Integer;", "getVideos", "f", "getQuestions", "getFamily", "family", "getSubject", "subject", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExamPrepModels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamPrepModels.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepCourse\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,73:1\n295#2,2:74\n1563#2:77\n1634#2,3:78\n1#3:76\n*S KotlinDebug\n*F\n+ 1 ExamPrepModels.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepCourse\n*L\n47#1:74,2\n59#1:77\n59#1:78,3\n*E\n"})
public final /* data */ class ExamPrepCourse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final List<Pair<Regex, String>> g;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String packageId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String examCode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final ExamPrepLocation location;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer videos;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer questions;

    /* JADX INFO: compiled from: ExamPrepModels.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\u0006\u0010\u000b\u001a\u00020\fR \u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/mathsolvenow/panda/ui/examprep/ExamPrepCourse$Companion;", "", "<init>", "()V", "subjectRules", "", "Lkotlin/Pair;", "Lkotlin/text/Regex;", "", "parse", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepCourse;", DataSchemeDataSource.SCHEME_DATA, "Lcom/google/gson/JsonElement;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nExamPrepModels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamPrepModels.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepCourse$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,73:1\n1617#2,9:74\n1869#2:83\n1870#2:86\n1626#2:87\n1669#2,8:88\n1#3:84\n1#3:85\n*S KotlinDebug\n*F\n+ 1 ExamPrepModels.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepCourse$Companion\n*L\n61#1:74,9\n61#1:83\n61#1:86\n61#1:87\n68#1:88,8\n61#1:85\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0068  */
        /* JADX WARN: Code duplicated, block: B:47:0x00a1  */
        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public final List<ExamPrepCourse> parse(@NotNull JsonElement data) {
            List<JsonElement> listListOf;
            JsonObject asJsonObject;
            String strText;
            JsonObject asJsonObject2;
            ExamPrepLocation examPrepLocationFrom$default;
            String strText2;
            String strText3;
            JsonObject asJsonObject3;
            Intrinsics.checkNotNullParameter(data, DataSchemeDataSource.SCHEME_DATA);
            if (data.isJsonArray()) {
                JsonArray asJsonArray = data.getAsJsonArray();
                Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
                listListOf = CollectionsKt.toList(asJsonArray);
            } else {
                listListOf = CollectionsKt.listOf(data);
            }
            ArrayList arrayList = new ArrayList();
            for (JsonElement jsonElement : listListOf) {
                Object examPrepCourse = null;
                if (!jsonElement.isJsonObject()) {
                    jsonElement = null;
                }
                if (jsonElement != null && (asJsonObject = jsonElement.getAsJsonObject()) != null && (strText = ExamPrepModelsKt.text(asJsonObject, "packageId")) != null) {
                    JsonElement jsonElement2 = asJsonObject.get("contentSummary");
                    if (jsonElement2 == null) {
                        asJsonObject2 = null;
                    } else {
                        if (!jsonElement2.isJsonObject()) {
                            jsonElement2 = null;
                        }
                        if (jsonElement2 != null) {
                            asJsonObject2 = jsonElement2.getAsJsonObject();
                        } else {
                            asJsonObject2 = null;
                        }
                    }
                    String strText4 = ExamPrepModelsKt.text(asJsonObject, "displayName");
                    String str = strText4 == null ? "" : strText4;
                    String strText5 = ExamPrepModelsKt.text(asJsonObject, "examCode");
                    String str2 = strText5 == null ? "" : strText5;
                    JsonElement jsonElement3 = asJsonObject.get("epInfo");
                    if (jsonElement3 == null) {
                        examPrepLocationFrom$default = null;
                    } else {
                        if (!jsonElement3.isJsonObject()) {
                            jsonElement3 = null;
                        }
                        if (jsonElement3 == null || (asJsonObject3 = jsonElement3.getAsJsonObject()) == null) {
                            examPrepLocationFrom$default = null;
                        } else {
                            examPrepLocationFrom$default = ExamPrepLocation.Companion.from$default(ExamPrepLocation.INSTANCE, asJsonObject3, null, 2, null);
                        }
                    }
                    Integer intOrNull = (asJsonObject2 == null || (strText3 = ExamPrepModelsKt.text(asJsonObject2, "videoLessonCount")) == null) ? null : StringsKt.toIntOrNull(strText3);
                    if (asJsonObject2 != null && (strText2 = ExamPrepModelsKt.text(asJsonObject2, "practiceQuestionCount")) != null) {
                        examPrepCourse = StringsKt.toIntOrNull(strText2);
                    }
                    examPrepCourse = new ExamPrepCourse(strText, str, str2, examPrepLocationFrom$default, intOrNull, examPrepCourse);
                }
                if (examPrepCourse != null) {
                    arrayList.add(examPrepCourse);
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (hashSet.add(((ExamPrepCourse) obj).getPackageId())) {
                    arrayList2.add(obj);
                }
            }
            return arrayList2;
        }

        public Companion() {
        }
    }

    static {
        List<Pair> listListOf = CollectionsKt.listOf(new Pair[]{TuplesKt.to("art.history", "arts"), TuplesKt.to("european.history|african.american", "social"), TuplesKt.to("business|economics", "business"), TuplesKt.to("calculus|statistics|mathematik", "math"), TuplesKt.to("biology|chemistry", "science"), TuplesKt.to("chinese", "language"), TuplesKt.to("government|politics", "social"), TuplesKt.to("computer.science|cybersecurity", "engineering"), TuplesKt.to("english", "language"), TuplesKt.to("environmental", "science"), TuplesKt.to("french|german", "language"), TuplesKt.to("human.geography|history", "social"), TuplesKt.to("art|drawing|music", "arts"), TuplesKt.to("physics", "science"), TuplesKt.to("psychology", "social"), TuplesKt.to("language|literature|latin|spanish|italian|japanese", "language")});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
        for (Pair pair : listListOf) {
            arrayList.add(TuplesKt.to(new Regex((String) pair.getFirst(), RegexOption.IGNORE_CASE), pair.getSecond()));
        }
        g = arrayList;
    }

    public ExamPrepCourse(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable ExamPrepLocation examPrepLocation, @Nullable Integer num, @Nullable Integer num2) {
        Intrinsics.checkNotNullParameter(str, "packageId");
        Intrinsics.checkNotNullParameter(str2, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.checkNotNullParameter(str3, "examCode");
        this.packageId = str;
        this.title = str2;
        this.examCode = str3;
        this.location = examPrepLocation;
        this.videos = num;
        this.questions = num2;
    }

    public static /* synthetic */ ExamPrepCourse copy$default(ExamPrepCourse examPrepCourse, String str, String str2, String str3, ExamPrepLocation examPrepLocation, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = examPrepCourse.packageId;
        }
        if ((i & 2) != 0) {
            str2 = examPrepCourse.title;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = examPrepCourse.examCode;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            examPrepLocation = examPrepCourse.location;
        }
        ExamPrepLocation examPrepLocation2 = examPrepLocation;
        if ((i & 16) != 0) {
            num = examPrepCourse.videos;
        }
        Integer num3 = num;
        if ((i & 32) != 0) {
            num2 = examPrepCourse.questions;
        }
        return examPrepCourse.copy(str, str4, str5, examPrepLocation2, num3, num2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPackageId() {
        return this.packageId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExamCode() {
        return this.examCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ExamPrepLocation getLocation() {
        return this.location;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getVideos() {
        return this.videos;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getQuestions() {
        return this.questions;
    }

    @NotNull
    public final ExamPrepCourse copy(@NotNull String packageId, @NotNull String title, @NotNull String examCode, @Nullable ExamPrepLocation location, @Nullable Integer videos, @Nullable Integer questions) {
        Intrinsics.checkNotNullParameter(packageId, "packageId");
        Intrinsics.checkNotNullParameter(title, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.checkNotNullParameter(examCode, "examCode");
        return new ExamPrepCourse(packageId, title, examCode, location, videos, questions);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExamPrepCourse)) {
            return false;
        }
        ExamPrepCourse examPrepCourse = (ExamPrepCourse) other;
        return Intrinsics.areEqual(this.packageId, examPrepCourse.packageId) && Intrinsics.areEqual(this.title, examPrepCourse.title) && Intrinsics.areEqual(this.examCode, examPrepCourse.examCode) && Intrinsics.areEqual(this.location, examPrepCourse.location) && Intrinsics.areEqual(this.videos, examPrepCourse.videos) && Intrinsics.areEqual(this.questions, examPrepCourse.questions);
    }

    @NotNull
    public final String getExamCode() {
        return this.examCode;
    }

    @NotNull
    public final String getFamily() {
        if (StringsKt.startsWith(this.examCode, "AP", true)) {
            return "AP";
        }
        return (StringsKt.equals(this.examCode, "SAT", true) || StringsKt.equals(this.examCode, "ACT", true)) ? "ADMISSIONS" : "OTHER";
    }

    @Nullable
    public final ExamPrepLocation getLocation() {
        return this.location;
    }

    @NotNull
    public final String getPackageId() {
        return this.packageId;
    }

    @Nullable
    public final Integer getQuestions() {
        return this.questions;
    }

    @NotNull
    public final String getSubject() {
        Object next;
        String str;
        String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(this.examCode + " " + this.title, '_', ' ', false, 4, (Object) null), '-', ' ', false, 4, (Object) null);
        Iterator<T> it = g.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((Regex) ((Pair) next).getFirst()).containsMatchIn(strReplace$default));
        Pair pair = (Pair) next;
        return (pair == null || (str = (String) pair.getSecond()) == null) ? "all" : str;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final Integer getVideos() {
        return this.videos;
    }

    public int hashCode() {
        int iHashCode = ((((this.packageId.hashCode() * 31) + this.title.hashCode()) * 31) + this.examCode.hashCode()) * 31;
        ExamPrepLocation examPrepLocation = this.location;
        int iHashCode2 = (iHashCode + (examPrepLocation == null ? 0 : examPrepLocation.hashCode())) * 31;
        Integer num = this.videos;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.questions;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public final ExamPrepRoute route() {
        ExamPrepRoute examPrepRoutePlan;
        ExamPrepLocation examPrepLocation = this.location;
        return (examPrepLocation == null || (examPrepRoutePlan = ExamPrepRoute.INSTANCE.plan(examPrepLocation.copy((107 & 1) != 0 ? examPrepLocation.epId : null, (107 & 2) != 0 ? examPrepLocation.outlineId : null, (107 & 4) != 0 ? examPrepLocation.packageId : this.packageId, (107 & 8) != 0 ? examPrepLocation.status : null, (107 & 16) != 0 ? examPrepLocation.examCode : this.examCode, (107 & 32) != 0 ? examPrepLocation.examFamily : null, (107 & 64) != 0 ? examPrepLocation.epType : null, (107 & 128) != 0 ? examPrepLocation.title : this.title))) == null) ? new ExamPrepRoute("course", MapsKt.mapOf(new Pair[]{TuplesKt.to("packageId", this.packageId), TuplesKt.to("examCode", this.examCode), TuplesKt.to("planTitle", this.title)})) : examPrepRoutePlan;
    }

    @NotNull
    public String toString() {
        return "ExamPrepCourse(packageId=" + this.packageId + ", title=" + this.title + ", examCode=" + this.examCode + ", location=" + this.location + ", videos=" + this.videos + ", questions=" + this.questions + ")";
    }
}
