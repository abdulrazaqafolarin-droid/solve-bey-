package com.mathsolvenow.panda.ui.studyset;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: StudySetCreationPolicy.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000bJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010 2\u0006\u0010\u001f\u001a\u00020\u0010H\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020\u00138\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\u00138\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010$R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040&8\u0006¢\u0006\f\n\u0004\b!\u0010'\u001a\u0004\b(\u0010)R\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00040 8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationPolicy;", "", "<init>", "()V", "", RewardPlus.NAME, "Lkotlin/Pair;", "", "fileType", "(Ljava/lang/String;)Lkotlin/Pair;", "limitedName", "(Ljava/lang/String;)Ljava/lang/String;", "fileName", "defaultName", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationInput;", "input", "Lcom/google/gson/JsonObject;", TtmlNode.TAG_BODY, "(Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationInput;)Lcom/google/gson/JsonObject;", "", "status", "raw", "Lcom/google/gson/JsonElement;", "response", "(ILjava/lang/String;)Lcom/google/gson/JsonElement;", "deck", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationAttempt;", "attempt", "", "matches", "(Lcom/google/gson/JsonObject;Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationAttempt;)Z", "row", "", "a", "(Lcom/google/gson/JsonObject;)Ljava/util/List;", "MAX_IMAGES", "I", "MAX_PAGES", "", "Ljava/util/Set;", "getEntrances", "()Ljava/util/Set;", "entrances", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "getPurposes", "()Ljava/util/List;", "purposes", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStudySetCreationPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetCreationPolicy.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetCreationPolicy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,126:1\n1#2:127\n1740#3,3:128\n1869#3:131\n1740#3,3:132\n1869#3,2:135\n1870#3:137\n1869#3,2:138\n1374#3:140\n1460#3,2:141\n1563#3:143\n1634#3,3:144\n1462#3,3:147\n1740#3,2:150\n360#3,7:152\n1742#3:159\n1563#3:160\n1634#3,3:161\n1563#3:164\n1634#3,3:165\n*S KotlinDebug\n*F\n+ 1 StudySetCreationPolicy.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetCreationPolicy\n*L\n59#1:128,3\n61#1:131\n69#1:132,3\n70#1:135,2\n61#1:137\n76#1:138,2\n100#1:140\n100#1:141,2\n103#1:143\n103#1:144,3\n100#1:147,3\n108#1:150,2\n109#1:152,7\n108#1:159\n121#1:160\n121#1:161,3\n122#1:164\n122#1:165,3\n*E\n"})
public final class StudySetCreationPolicy {
    public static final int MAX_IMAGES = 30;
    public static final int MAX_PAGES = 50;

    @NotNull
    public static final StudySetCreationPolicy INSTANCE = new StudySetCreationPolicy();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> entrances = SetsKt.setOf(new String[]{"flashcards", "quiz", "guide"});

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> purposes = CollectionsKt.listOf(new String[]{"exam_prep", "homework", "understand", "memorization", "general_review", "other"});

    public final List<Integer> a(JsonObject row) {
        Object obj;
        ArrayList arrayList;
        JsonElement jsonElement = row.get("selectedPageIndex");
        if (jsonElement == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            if (jsonElement.isJsonArray()) {
                JsonArray asJsonArray = jsonElement.getAsJsonArray();
                Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(asJsonArray, 10));
                Iterator it = asJsonArray.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((JsonElement) it.next()).getAsInt()));
                }
            } else {
                String asString = jsonElement.getAsString();
                Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                List listSplit$default = StringsKt.split$default(asString, new char[]{','}, false, 0, 6, (Object) null);
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it2 = listSplit$default.iterator();
                while (it2.hasNext()) {
                    arrayList.add(Integer.valueOf(Integer.parseInt((String) it2.next())));
                }
            }
            obj = Result.constructor-impl(arrayList);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (List) (Result.isFailure-impl(obj) ? null : obj);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009d  */
    /* JADX WARN: Code duplicated, block: B:70:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:73:0x01e0 A[LOOP:3: B:71:0x01da->B:73:0x01e0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x01fd  */
    @NotNull
    public final JsonObject body(@NotNull StudySetCreationInput input) {
        int size;
        JsonObject jsonObject;
        JsonArray jsonArray;
        Iterator<T> it;
        Intrinsics.checkNotNullParameter(input, "input");
        if (!entrances.contains(input.getEntrance()) || StringsKt.trim(input.getName()).toString().length() <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (StringsKt.trim(input.getName()).toString().codePointCount(0, StringsKt.trim(input.getName()).toString().length()) > 62) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        List<String> purposes2 = input.getPurposes();
        if ((purposes2 instanceof Collection) && purposes2.isEmpty()) {
            size = input.getResources().size();
            if (1 <= size) {
                JsonArray jsonArray2 = new JsonArray();
                for (StudySetCreationResource studySetCreationResource : input.getResources()) {
                    if (!StringsKt.isBlank(studySetCreationResource.getName())) {
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                jsonObject = new JsonObject();
                jsonObject.addProperty(RewardPlus.NAME, StringsKt.trim(input.getName()).toString());
                jsonObject.addProperty(TtmlNode.TAG_STYLE, "{\"color\":\"#007AFF\"}");
                if (!input.getPurposes().isEmpty()) {
                    jsonArray = new JsonArray();
                    it = input.getPurposes().iterator();
                    while (it.hasNext()) {
                        jsonArray.add((String) it.next());
                    }
                    Unit unit = Unit.INSTANCE;
                    jsonObject.add("purposes", jsonArray);
                }
                if (!Intrinsics.areEqual(input.getEntrance(), "guide")) {
                    jsonObject.addProperty("createEntrance", input.getEntrance());
                }
                jsonObject.add("resources", jsonArray2);
                return jsonObject;
            }
        } else {
            Iterator<T> it2 = purposes2.iterator();
            while (it2.hasNext()) {
                if (purposes.contains((String) it2.next())) {
                }
            }
            size = input.getResources().size();
            if (1 <= size && size < 31) {
                JsonArray jsonArray3 = new JsonArray();
                while (r3.hasNext()) {
                    if (!StringsKt.isBlank(studySetCreationResource.getName()) || !Intrinsics.areEqual(new URI(studySetCreationResource.getUrl()).getScheme(), "https")) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    if (!SetsKt.setOf(new String[]{"PDF", "WORD", "PPT", "QUIZLET", "IMAGE"}).contains(studySetCreationResource.getType())) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    JsonObject jsonObject2 = new JsonObject();
                    jsonObject2.addProperty(RewardPlus.NAME, studySetCreationResource.getName());
                    jsonObject2.addProperty("type", studySetCreationResource.getType());
                    jsonObject2.addProperty("url", studySetCreationResource.getUrl());
                    if (Intrinsics.areEqual(studySetCreationResource.getType(), "PDF")) {
                        List<Integer> pages = studySetCreationResource.getPages();
                        if (pages == null) {
                            pages = CollectionsKt.emptyList();
                        }
                        List listSorted = CollectionsKt.sorted(CollectionsKt.distinct(pages));
                        int size2 = listSorted.size();
                        if (1 <= size2 && size2 < 51 && studySetCreationResource.getPageCount() != null) {
                            List list = listSorted;
                            if (!(list instanceof Collection) || !list.isEmpty()) {
                                Iterator it3 = list.iterator();
                                while (it3.hasNext()) {
                                    int iIntValue = ((Number) it3.next()).intValue();
                                    if (iIntValue < 0 || iIntValue >= studySetCreationResource.getPageCount().intValue()) {
                                    }
                                }
                            }
                            JsonArray jsonArray4 = new JsonArray();
                            Iterator it4 = listSorted.iterator();
                            while (it4.hasNext()) {
                                jsonArray4.add(Integer.valueOf(((Number) it4.next()).intValue()));
                            }
                            Unit unit2 = Unit.INSTANCE;
                            jsonObject2.add("selectedPageIndex", jsonArray4);
                        }
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    jsonArray3.add(jsonObject2);
                }
                jsonObject = new JsonObject();
                jsonObject.addProperty(RewardPlus.NAME, StringsKt.trim(input.getName()).toString());
                jsonObject.addProperty(TtmlNode.TAG_STYLE, "{\"color\":\"#007AFF\"}");
                if (!input.getPurposes().isEmpty()) {
                    jsonArray = new JsonArray();
                    it = input.getPurposes().iterator();
                    while (it.hasNext()) {
                        jsonArray.add((String) it.next());
                    }
                    Unit unit3 = Unit.INSTANCE;
                    jsonObject.add("purposes", jsonArray);
                }
                if (!Intrinsics.areEqual(input.getEntrance(), "guide")) {
                    jsonObject.addProperty("createEntrance", input.getEntrance());
                }
                jsonObject.add("resources", jsonArray3);
                return jsonObject;
            }
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    @NotNull
    public final String defaultName(@NotNull String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        String strLimitedName = limitedName(new Regex("\\s+").replace(StringsKt.trim(new Regex("[-_]+").replace(StringsKt.substringBeforeLast$default(fileName, '.', (String) null, 2, (Object) null), " ")).toString(), " "));
        String str = strLimitedName.length() >= 3 ? strLimitedName : null;
        return str == null ? "" : str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
    
        if (r6.equals("ppt") != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
    
        r0 = "PPT";
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
    
        if (r6.equals("doc") != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:
    
        r0 = "WORD";
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x002d, code lost:
    
        if (r6.equals("pptx") != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0034, code lost:
    
        if (r6.equals("docx") != false) goto L22;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kotlin.Pair<java.lang.String, java.lang.Long> fileType(@org.jetbrains.annotations.NotNull java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r0 = 46
            java.lang.String r1 = ""
            java.lang.String r6 = kotlin.text.StringsKt.substringAfterLast(r6, r0, r1)
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r6 = r6.toLowerCase(r0)
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            int r0 = r6.hashCode()
            java.lang.String r1 = "doc"
            java.lang.String r2 = "apkg"
            java.lang.String r3 = "docx"
            switch(r0) {
                case 99640: goto L56;
                case 110834: goto L4b;
                case 111220: goto L40;
                case 3000779: goto L37;
                case 3088960: goto L30;
                case 3447940: goto L27;
                default: goto L26;
            }
        L26:
            goto L7f
        L27:
            java.lang.String r0 = "pptx"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L7f
            goto L48
        L30:
            boolean r0 = r6.equals(r3)
            if (r0 == 0) goto L7f
            goto L5c
        L37:
            boolean r0 = r6.equals(r2)
            if (r0 == 0) goto L7f
            java.lang.String r0 = "QUIZLET"
            goto L5e
        L40:
            java.lang.String r0 = "ppt"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L7f
        L48:
            java.lang.String r0 = "PPT"
            goto L5e
        L4b:
            java.lang.String r0 = "pdf"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L7f
            java.lang.String r0 = "PDF"
            goto L5e
        L56:
            boolean r0 = r6.equals(r1)
            if (r0 == 0) goto L7f
        L5c:
            java.lang.String r0 = "WORD"
        L5e:
            java.lang.String[] r1 = new java.lang.String[]{r1, r3, r2}
            java.util.Set r1 = kotlin.collections.SetsKt.setOf(r1)
            boolean r6 = r1.contains(r6)
            if (r6 == 0) goto L6f
            r1 = 10
            goto L71
        L6f:
            r1 = 500(0x1f4, double:2.47E-321)
        L71:
            r6 = 1024(0x400, float:1.435E-42)
            long r3 = (long) r6
            long r1 = r1 * r3
            long r1 = r1 * r3
            java.lang.Long r6 = java.lang.Long.valueOf(r1)
            kotlin.Pair r6 = kotlin.TuplesKt.to(r0, r6)
            return r6
        L7f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "UNSUPPORTED_TYPE"
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mathsolvenow.panda.ui.studyset.StudySetCreationPolicy.fileType(java.lang.String):kotlin.Pair");
    }

    @NotNull
    public final Set<String> getEntrances() {
        return entrances;
    }

    @NotNull
    public final List<String> getPurposes() {
        return purposes;
    }

    @NotNull
    public final String limitedName(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, RewardPlus.NAME);
        int[] array = name.codePoints().limit(62L).toArray();
        Intrinsics.checkNotNullExpressionValue(array, "toArray(...)");
        return new String(array, 0, Math.min(62, name.codePointCount(0, name.length())));
    }

    public final boolean matches(@NotNull JsonObject deck, @NotNull StudySetCreationAttempt attempt) {
        JsonElement jsonElement;
        JsonArray asJsonArray;
        Collection collectionListOf;
        JsonElement jsonElement2;
        Intrinsics.checkNotNullParameter(deck, "deck");
        Intrinsics.checkNotNullParameter(attempt, "attempt");
        if ((deck.has("ownerInfo") && !deck.get("ownerInfo").isJsonNull()) || (jsonElement = deck.get("resources")) == null) {
            return false;
        }
        if (!jsonElement.isJsonArray()) {
            jsonElement = null;
        }
        if (jsonElement == null || (asJsonArray = jsonElement.getAsJsonArray()) == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = asJsonArray.iterator();
        while (it.hasNext()) {
            JsonObject asJsonObject = ((JsonElement) it.next()).getAsJsonObject();
            JsonElement jsonElement3 = asJsonObject.get("resourceType");
            if (Intrinsics.areEqual(jsonElement3 != null ? jsonElement3.getAsString() : null, "IMAGE") && (jsonElement2 = asJsonObject.get("children")) != null && jsonElement2.isJsonArray()) {
                JsonArray asJsonArray2 = asJsonObject.getAsJsonArray("children");
                Intrinsics.checkNotNullExpressionValue(asJsonArray2, "getAsJsonArray(...)");
                collectionListOf = new ArrayList(CollectionsKt.collectionSizeOrDefault(asJsonArray2, 10));
                Iterator it2 = asJsonArray2.iterator();
                while (it2.hasNext()) {
                    JsonObject jsonObjectDeepCopy = ((JsonElement) it2.next()).getAsJsonObject().deepCopy();
                    jsonObjectDeepCopy.addProperty("resourceType", "IMAGE");
                    collectionListOf.add(jsonObjectDeepCopy);
                }
            } else {
                collectionListOf = CollectionsKt.listOf(asJsonObject);
            }
            CollectionsKt.addAll(arrayList, collectionListOf);
        }
        List mutableList = CollectionsKt.toMutableList(arrayList);
        List<StudySetCreationResource> resources = attempt.getInput().getResources();
        if (mutableList.size() != resources.size()) {
            return false;
        }
        List<StudySetCreationResource> list = resources;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (StudySetCreationResource studySetCreationResource : list) {
                Iterator it3 = mutableList.iterator();
                int i = 0;
                while (true) {
                    if (!it3.hasNext()) {
                        i = -1;
                        break;
                    }
                    JsonObject jsonObject = (JsonObject) it3.next();
                    JsonElement jsonElement4 = jsonObject.get("originUrl");
                    if (Intrinsics.areEqual(jsonElement4 != null ? jsonElement4.getAsString() : null, studySetCreationResource.getUrl())) {
                        JsonElement jsonElement5 = jsonObject.get("resourceType");
                        if (Intrinsics.areEqual(jsonElement5 != null ? jsonElement5.getAsString() : null, studySetCreationResource.getType())) {
                            if (!Intrinsics.areEqual(studySetCreationResource.getType(), "PDF")) {
                                break;
                            }
                            StudySetCreationPolicy studySetCreationPolicy = INSTANCE;
                            Intrinsics.checkNotNull(jsonObject);
                            List<Integer> listA = studySetCreationPolicy.a(jsonObject);
                            List<Integer> pages = studySetCreationResource.getPages();
                            if (pages == null) {
                                pages = CollectionsKt.emptyList();
                            }
                            if (Intrinsics.areEqual(listA, CollectionsKt.sorted(CollectionsKt.distinct(pages)))) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                    i++;
                }
                if (i < 0) {
                    return false;
                }
                mutableList.remove(i);
            }
        }
        return true;
    }

    @NotNull
    public final JsonElement response(int status, @NotNull String raw) throws StudySetCreationError {
        Object obj;
        Object obj2;
        Object obj3;
        JsonElement jsonElement;
        JsonObject asJsonObject;
        JsonElement jsonElement2;
        Intrinsics.checkNotNullParameter(raw, "raw");
        if (status == 401) {
            throw new StudySetCreationError("UNAUTHORIZED", false, 2, null);
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(JsonParser.parseString(raw).getAsJsonObject());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        JsonObject jsonObject = (JsonObject) obj;
        if (jsonObject == null) {
            throw new StudySetCreationError("INVALID_RESPONSE", false, 2, null);
        }
        try {
            JsonElement jsonElement3 = jsonObject.get("code");
            obj2 = Result.constructor-impl(jsonElement3 != null ? Integer.valueOf(jsonElement3.getAsInt()) : null);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        Integer num = (Integer) obj2;
        if (num == null) {
            throw new StudySetCreationError("INVALID_RESPONSE", false, 2, null);
        }
        int iIntValue = num.intValue();
        if (iIntValue == 401) {
            throw new StudySetCreationError("UNAUTHORIZED", false, 2, null);
        }
        try {
            JsonArray asJsonArray = jsonObject.getAsJsonArray("errors");
            obj3 = Result.constructor-impl((asJsonArray == null || (jsonElement = (JsonElement) CollectionsKt.firstOrNull(asJsonArray)) == null || (asJsonObject = jsonElement.getAsJsonObject()) == null || (jsonElement2 = asJsonObject.get("detail")) == null) ? null : jsonElement2.getAsString());
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.Companion;
            obj3 = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        if (Result.isFailure-impl(obj3)) {
            obj3 = null;
        }
        String str = (String) obj3;
        if (iIntValue != 0 && Intrinsics.areEqual(str, "EXCEED_LIMIT")) {
            throw new StudySetCreationError("EXCEED_LIMIT", false, 2, null);
        }
        if (iIntValue != 0 || 200 > status || status >= 300) {
            throw new StudySetCreationError("REQUEST_FAILED", false, 2, null);
        }
        JsonElement jsonElement4 = jsonObject.get(DataSchemeDataSource.SCHEME_DATA);
        if (jsonElement4 != null) {
            if (jsonElement4.isJsonNull()) {
                jsonElement4 = null;
            }
            if (jsonElement4 != null) {
                return jsonElement4;
            }
        }
        throw new StudySetCreationError("INVALID_RESPONSE", false, 2, null);
    }
}
