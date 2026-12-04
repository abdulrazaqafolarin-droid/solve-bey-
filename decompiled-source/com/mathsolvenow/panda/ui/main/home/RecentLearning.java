package com.mathsolvenow.panda.ui.main.home;

import androidx.annotation.Keep;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mathsolvenow.panda.analytics.MetaAppDataContract;
import com.mathsolvenow.panda.data.model.bean.FlashcardsDeckList;
import com.mathsolvenow.panda.ui.examprep.ExamPrepLocation;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RecentLearning.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b.\b\u0087\b\u0018\u0000 =2\u00020\u0001:\u0003;<=B\u0081\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\n\u0012\b\b\u0002\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010.\u001a\u00020\nHÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001fJ\t\u00100\u001a\u00020\nHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u00103\u001a\u00020\nHÆ\u0003J\t\u00104\u001a\u00020\nHÆ\u0003J\u0090\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\nHÆ\u0001¢\u0006\u0002\u00106J\u0013\u00107\u001a\u00020\n2\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020\fHÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0011\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0011\u0010\u0012\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0011\u0010'\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b(\u0010\u001d¨\u0006>"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/RecentLearning;", "", "id", "", CampaignEx.JSON_KEY_TITLE, "createdAt", "kind", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearning$Kind;", "epId", "failed", "", "progress", "", "publicExam", "examCode", "location", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepLocation;", "owned", "podcastOnly", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mathsolvenow/panda/ui/main/home/RecentLearning$Kind;Ljava/lang/String;ZLjava/lang/Integer;ZLjava/lang/String;Lcom/mathsolvenow/panda/ui/examprep/ExamPrepLocation;ZZ)V", "getId", "()Ljava/lang/String;", "getTitle", "getCreatedAt", "getKind", "()Lcom/mathsolvenow/panda/ui/main/home/RecentLearning$Kind;", "getEpId", "getFailed", "()Z", "getProgress", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPublicExam", "getExamCode", "getLocation", "()Lcom/mathsolvenow/panda/ui/examprep/ExamPrepLocation;", "getOwned", "getPodcastOnly", "availableInCurrentRelease", "getAvailableInCurrentRelease", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mathsolvenow/panda/ui/main/home/RecentLearning$Kind;Ljava/lang/String;ZLjava/lang/Integer;ZLjava/lang/String;Lcom/mathsolvenow/panda/ui/examprep/ExamPrepLocation;ZZ)Lcom/mathsolvenow/panda/ui/main/home/RecentLearning;", "equals", "other", "hashCode", "toString", "Kind", "Filter", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RecentLearning {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final String createdAt;

    @Nullable
    private final String epId;

    @Nullable
    private final String examCode;
    private final boolean failed;

    @NotNull
    private final String id;

    @NotNull
    private final Kind kind;

    @Nullable
    private final ExamPrepLocation location;
    private final boolean owned;
    private final boolean podcastOnly;

    @Nullable
    private final Integer progress;
    private final boolean publicExam;

    @NotNull
    private final String title;

    /* JADX INFO: compiled from: RecentLearning.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u000f*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/RecentLearning$Companion;", "", "<init>", "()V", "Lcom/mathsolvenow/panda/data/model/bean/FlashcardsDeckList;", "list", "", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearning;", "from", "(Lcom/mathsolvenow/panda/data/model/bean/FlashcardsDeckList;)Ljava/util/List;", "Lcom/google/gson/JsonElement;", "element", "a", "(Lcom/google/gson/JsonElement;)Lcom/mathsolvenow/panda/ui/main/home/RecentLearning;", "Lcom/google/gson/JsonObject;", "", "key", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/google/gson/JsonObject;Ljava/lang/String;)Ljava/lang/String;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRecentLearning.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecentLearning.kt\ncom/mathsolvenow/panda/ui/main/home/RecentLearning$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1617#2,9:101\n1869#2:110\n1870#2:112\n1626#2:113\n1617#2,9:114\n1869#2:123\n1870#2:125\n1626#2:126\n1563#2:127\n1634#2,3:128\n1669#2,8:131\n1#3:111\n1#3:124\n1#3:139\n*S KotlinDebug\n*F\n+ 1 RecentLearning.kt\ncom/mathsolvenow/panda/ui/main/home/RecentLearning$Companion\n*L\n40#1:101,9\n40#1:110\n40#1:112\n40#1:113\n41#1:114,9\n41#1:123\n41#1:125\n41#1:126\n41#1:127\n41#1:128,3\n42#1:131,8\n40#1:111\n41#1:124\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0040  */
        /* JADX WARN: Code duplicated, block: B:70:0x00e1  */
        public final RecentLearning a(JsonElement element) {
            JsonObject asJsonObject;
            String strB;
            String strB2;
            JsonObject asJsonObject2;
            Kind kind;
            String strB3;
            Integer intOrNull;
            String strB4;
            boolean z;
            String strB5;
            JsonElement jsonElement = element.isJsonObject() ? element : null;
            if (jsonElement == null || (asJsonObject = jsonElement.getAsJsonObject()) == null || (strB = b(asJsonObject, "id")) == null || (strB2 = b(asJsonObject, RewardPlus.NAME)) == null) {
                return null;
            }
            JsonElement jsonElement2 = asJsonObject.get("examPrediction");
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
            boolean zAreEqual = Intrinsics.areEqual(asJsonObject2 != null ? b(asJsonObject2, "status") : null, "FAIL");
            if (asJsonObject2 != null) {
                kind = Kind.EXAM_PREP;
            } else {
                JsonElement jsonElement3 = asJsonObject.get("noteInfo");
                if (jsonElement3 == null || !jsonElement3.isJsonObject()) {
                    kind = Intrinsics.areEqual(b(asJsonObject, "source"), "OLD") ? Kind.QUIZ : Kind.STUDY_SET;
                } else {
                    kind = Kind.LECTURE_NOTES;
                }
            }
            String strB6 = b(asJsonObject, "createAt");
            String strB7 = asJsonObject2 != null ? b(asJsonObject2, "epId") : null;
            Integer numValueOf = (zAreEqual || asJsonObject2 == null || (strB3 = b(asJsonObject2, "progressPercent")) == null || (intOrNull = StringsKt.toIntOrNull(strB3)) == null) ? null : Integer.valueOf(RangesKt.coerceIn(intOrNull.intValue(), 0, 100));
            if (asJsonObject2 == null || (strB4 = b(asJsonObject2, "epType")) == null) {
                strB4 = b(asJsonObject, "epType");
            }
            if (Intrinsics.areEqual(strB4, "PUBLIC-EXAM")) {
                z = true;
            } else {
                if ((asJsonObject2 != null ? b(asJsonObject2, "packageId") : null) != null) {
                    z = true;
                } else {
                    if ((asJsonObject2 != null ? b(asJsonObject2, "examCode") : null) != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            String strB8 = (asJsonObject2 == null || (strB5 = b(asJsonObject2, "examCode")) == null) ? b(asJsonObject, "examCode") : strB5;
            ExamPrepLocation examPrepLocationFrom = asJsonObject2 != null ? ExamPrepLocation.INSTANCE.from(asJsonObject2, strB2) : null;
            String strB9 = b(asJsonObject, "source");
            return new RecentLearning(strB, strB2, strB6, kind, strB7, zAreEqual, numValueOf, z, strB8, examPrepLocationFrom, false, strB9 != null && StringsKt.equals(strB9, "PODCAST", true), 1024, null);
        }

        public final String b(JsonObject jsonObject, String str) {
            JsonElement jsonElement = jsonObject.get(str);
            if (jsonElement == null) {
                return null;
            }
            if (!jsonElement.isJsonPrimitive()) {
                jsonElement = null;
            }
            if (jsonElement != null) {
                return jsonElement.getAsString();
            }
            return null;
        }

        @NotNull
        public final List<RecentLearning> from(@NotNull FlashcardsDeckList list) {
            Intrinsics.checkNotNullParameter(list, "list");
            List<JsonElement> decks = list.getDecks();
            if (decks == null) {
                decks = CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = decks.iterator();
            while (it.hasNext()) {
                RecentLearning recentLearningA = a((JsonElement) it.next());
                if (recentLearningA != null) {
                    arrayList.add(recentLearningA);
                }
            }
            List<JsonElement> sharedWithMe = list.getSharedWithMe();
            if (sharedWithMe == null) {
                sharedWithMe = CollectionsKt.emptyList();
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = sharedWithMe.iterator();
            while (it2.hasNext()) {
                RecentLearning recentLearningA2 = a((JsonElement) it2.next());
                if (recentLearningA2 != null) {
                    arrayList2.add(recentLearningA2);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                arrayList3.add(RecentLearning.copy$default((RecentLearning) it3.next(), null, null, null, null, null, false, null, false, null, null, false, false, 3071, null));
            }
            List listPlus = CollectionsKt.plus(arrayList, arrayList3);
            HashSet hashSet = new HashSet();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : listPlus) {
                RecentLearning recentLearning = (RecentLearning) obj;
                Kind kind = recentLearning.getKind();
                String epId = recentLearning.getEpId();
                if (epId == null) {
                    epId = recentLearning.getId();
                }
                if (hashSet.add(kind + ":" + epId)) {
                    arrayList4.add(obj);
                }
            }
            return arrayList4;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: RecentLearning.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u000b"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/RecentLearning$Filter;", "", "<init>", "(Ljava/lang/String;I)V", "ALL", "STUDY_SETS", "EXAM_PREP", "includes", "", "record", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearning;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Filter {
        ALL,
        STUDY_SETS,
        EXAM_PREP;

        public static final /* synthetic */ EnumEntries b = EnumEntriesKt.enumEntries(d());

        /* JADX INFO: compiled from: RecentLearning.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Filter.values().length];
                try {
                    iArr[Filter.ALL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Filter.STUDY_SETS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Filter.EXAM_PREP.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        @NotNull
        public static EnumEntries<Filter> getEntries() {
            return b;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final boolean includes(@NotNull RecentLearning record) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(record, "record");
            int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            if (i == 1) {
                return true;
            }
            if (i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (record.getKind() == Kind.EXAM_PREP) {
                    return true;
                }
            } else if (record.getKind() != Kind.EXAM_PREP) {
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: RecentLearning.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/RecentLearning$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "STUDY_SET", "QUIZ", "LECTURE_NOTES", "EXAM_PREP", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Kind {
        STUDY_SET,
        QUIZ,
        LECTURE_NOTES,
        EXAM_PREP;

        public static final /* synthetic */ EnumEntries b = EnumEntriesKt.enumEntries(d());

        @NotNull
        public static EnumEntries<Kind> getEntries() {
            return b;
        }
    }

    public RecentLearning(@NotNull String str, @NotNull String str2, @Nullable String str3, @NotNull Kind kind, @Nullable String str4, boolean z, @Nullable Integer num, boolean z2, @Nullable String str5, @Nullable ExamPrepLocation examPrepLocation, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.id = str;
        this.title = str2;
        this.createdAt = str3;
        this.kind = kind;
        this.epId = str4;
        this.failed = z;
        this.progress = num;
        this.publicExam = z2;
        this.examCode = str5;
        this.location = examPrepLocation;
        this.owned = z3;
        this.podcastOnly = z4;
    }

    public static /* synthetic */ RecentLearning copy$default(RecentLearning recentLearning, String str, String str2, String str3, Kind kind, String str4, boolean z, Integer num, boolean z2, String str5, ExamPrepLocation examPrepLocation, boolean z3, boolean z4, int i, Object obj) {
        return recentLearning.copy((i & 1) != 0 ? recentLearning.id : str, (i & 2) != 0 ? recentLearning.title : str2, (i & 4) != 0 ? recentLearning.createdAt : str3, (i & 8) != 0 ? recentLearning.kind : kind, (i & 16) != 0 ? recentLearning.epId : str4, (i & 32) != 0 ? recentLearning.failed : z, (i & 64) != 0 ? recentLearning.progress : num, (i & 128) != 0 ? recentLearning.publicExam : z2, (i & 256) != 0 ? recentLearning.examCode : str5, (i & 512) != 0 ? recentLearning.location : examPrepLocation, (i & 1024) != 0 ? recentLearning.owned : z3, (i & MetaAppDataContract.PROPERTY_MAX_LENGTH) != 0 ? recentLearning.podcastOnly : z4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ExamPrepLocation getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getOwned() {
        return this.owned;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getPodcastOnly() {
        return this.podcastOnly;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCreatedAt() {
        return this.createdAt;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Kind getKind() {
        return this.kind;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEpId() {
        return this.epId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getFailed() {
        return this.failed;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getPublicExam() {
        return this.publicExam;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getExamCode() {
        return this.examCode;
    }

    @NotNull
    public final RecentLearning copy(@NotNull String id, @NotNull String title, @Nullable String createdAt, @NotNull Kind kind, @Nullable String epId, boolean failed, @Nullable Integer progress, boolean publicExam, @Nullable String examCode, @Nullable ExamPrepLocation location, boolean owned, boolean podcastOnly) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.checkNotNullParameter(kind, "kind");
        return new RecentLearning(id, title, createdAt, kind, epId, failed, progress, publicExam, examCode, location, owned, podcastOnly);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecentLearning)) {
            return false;
        }
        RecentLearning recentLearning = (RecentLearning) other;
        return Intrinsics.areEqual(this.id, recentLearning.id) && Intrinsics.areEqual(this.title, recentLearning.title) && Intrinsics.areEqual(this.createdAt, recentLearning.createdAt) && this.kind == recentLearning.kind && Intrinsics.areEqual(this.epId, recentLearning.epId) && this.failed == recentLearning.failed && Intrinsics.areEqual(this.progress, recentLearning.progress) && this.publicExam == recentLearning.publicExam && Intrinsics.areEqual(this.examCode, recentLearning.examCode) && Intrinsics.areEqual(this.location, recentLearning.location) && this.owned == recentLearning.owned && this.podcastOnly == recentLearning.podcastOnly;
    }

    public final boolean getAvailableInCurrentRelease() {
        return (this.kind == Kind.LECTURE_NOTES || this.podcastOnly) ? false : true;
    }

    @Nullable
    public final String getCreatedAt() {
        return this.createdAt;
    }

    @Nullable
    public final String getEpId() {
        return this.epId;
    }

    @Nullable
    public final String getExamCode() {
        return this.examCode;
    }

    public final boolean getFailed() {
        return this.failed;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final Kind getKind() {
        return this.kind;
    }

    @Nullable
    public final ExamPrepLocation getLocation() {
        return this.location;
    }

    public final boolean getOwned() {
        return this.owned;
    }

    public final boolean getPodcastOnly() {
        return this.podcastOnly;
    }

    @Nullable
    public final Integer getProgress() {
        return this.progress;
    }

    public final boolean getPublicExam() {
        return this.publicExam;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.title.hashCode()) * 31;
        String str = this.createdAt;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.kind.hashCode()) * 31;
        String str2 = this.epId;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.failed)) * 31;
        Integer num = this.progress;
        int iHashCode4 = (((iHashCode3 + (num == null ? 0 : num.hashCode())) * 31) + Boolean.hashCode(this.publicExam)) * 31;
        String str3 = this.examCode;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ExamPrepLocation examPrepLocation = this.location;
        return ((((iHashCode5 + (examPrepLocation != null ? examPrepLocation.hashCode() : 0)) * 31) + Boolean.hashCode(this.owned)) * 31) + Boolean.hashCode(this.podcastOnly);
    }

    @NotNull
    public String toString() {
        return "RecentLearning(id=" + this.id + ", title=" + this.title + ", createdAt=" + this.createdAt + ", kind=" + this.kind + ", epId=" + this.epId + ", failed=" + this.failed + ", progress=" + this.progress + ", publicExam=" + this.publicExam + ", examCode=" + this.examCode + ", location=" + this.location + ", owned=" + this.owned + ", podcastOnly=" + this.podcastOnly + ")";
    }

    public /* synthetic */ RecentLearning(String str, String str2, String str3, Kind kind, String str4, boolean z, Integer num, boolean z2, String str5, ExamPrepLocation examPrepLocation, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, kind, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? false : z, (i & 64) != 0 ? null : num, (i & 128) != 0 ? false : z2, (i & 256) != 0 ? null : str5, (i & 512) != 0 ? null : examPrepLocation, (i & 1024) != 0 ? true : z3, (i & MetaAppDataContract.PROPERTY_MAX_LENGTH) != 0 ? false : z4);
    }
}
