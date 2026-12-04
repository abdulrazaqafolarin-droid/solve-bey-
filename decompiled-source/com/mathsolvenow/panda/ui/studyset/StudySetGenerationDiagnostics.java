package com.mathsolvenow.panda.ui.studyset;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StudySetGenerationDiagnostics.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\bJ!\u0010\u000f\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetGenerationDiagnostics;", "", "<init>", "()V", "Lcom/google/gson/JsonElement;", DataSchemeDataSource.SCHEME_DATA, "", "summary", "(Lcom/google/gson/JsonElement;)Ljava/lang/String;", "extensions", "value", "e", "Lcom/google/gson/JsonObject;", "options", "key", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/google/gson/JsonObject;Ljava/lang/String;)Ljava/lang/String;", "", "a", "Ljava/util/Set;", "states", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStudySetGenerationDiagnostics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetGenerationDiagnostics.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetGenerationDiagnostics\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,48:1\n1#2:49\n1869#3:50\n1869#3,2:51\n1870#3:53\n1869#3,2:54\n*S KotlinDebug\n*F\n+ 1 StudySetGenerationDiagnostics.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetGenerationDiagnostics\n*L\n17#1:50\n22#1:51,2\n17#1:53\n37#1:54,2\n*E\n"})
public final class StudySetGenerationDiagnostics {

    @NotNull
    public static final StudySetGenerationDiagnostics INSTANCE = new StudySetGenerationDiagnostics();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> states = SetsKt.setOf(new String[]{"CREATED", "PENDING", "PROCESSING", "READY", "DONE", "FAIL", "NONE", "NOT_GENERATED"});

    public static final CharSequence c(Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "it");
        return entry.getKey() + ":" + entry.getValue();
    }

    public static final CharSequence f(Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "it");
        return entry.getKey() + ":" + entry.getValue();
    }

    public final String d(JsonObject options, String key) {
        JsonElement jsonElement;
        String string;
        if (options != null && (jsonElement = options.get(key)) != null) {
            if (!jsonElement.isJsonPrimitive() || !jsonElement.getAsJsonPrimitive().isBoolean()) {
                jsonElement = null;
            }
            if (jsonElement != null && (string = Boolean.valueOf(jsonElement.getAsBoolean()).toString()) != null) {
                return string;
            }
        }
        return "unknown";
    }

    public final String e(JsonElement value) {
        Object obj;
        String asString;
        try {
            Result.Companion companion = Result.Companion;
            if (value == null || (asString = value.getAsString()) == null || !states.contains(asString)) {
                asString = null;
            }
            obj = Result.constructor-impl(asString);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        String str = (String) (Result.isFailure-impl(obj) ? null : obj);
        return str == null ? "UNKNOWN" : str;
    }

    @NotNull
    public final String extensions(@Nullable JsonElement data) {
        Object obj;
        JsonArray asJsonArray;
        try {
            Result.Companion companion = Result.Companion;
            if (data != null) {
                if (!data.isJsonArray()) {
                    data = null;
                }
                if (data != null && (asJsonArray = data.getAsJsonArray()) != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (JsonElement jsonElement : CollectionsKt.take(asJsonArray, 500)) {
                        if (!jsonElement.isJsonObject()) {
                            jsonElement = null;
                        }
                        JsonObject asJsonObject = jsonElement != null ? jsonElement.getAsJsonObject() : null;
                        String strE = e(asJsonObject != null ? asJsonObject.get("cardStatus") : null);
                        String str = strE + "/" + e(asJsonObject != null ? asJsonObject.get("quizStatus") : null);
                        Integer num = (Integer) linkedHashMap.get(str);
                        linkedHashMap.put(str, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                    }
                    Set setEntrySet = MapsKt.toSortedMap(linkedHashMap).entrySet();
                    Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                    obj = Result.constructor-impl("extensions=" + CollectionsKt.joinToString$default(setEntrySet, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mathsolvenow.panda.ui.studyset.n1
                        public final Object invoke(Object obj2) {
                            return StudySetGenerationDiagnostics.c((Map.Entry) obj2);
                        }
                    }, 30, (Object) null));
                    return (String) (Result.isFailure-impl(obj) ? "extensions=UNKNOWN" : obj);
                }
            }
            return "extensions=UNKNOWN";
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0033  */
    /* JADX WARN: Code duplicated, block: B:43:0x0079  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:82:0x00fa  */
    @NotNull
    public final String summary(@Nullable JsonElement data) {
        Object obj;
        JsonObject asJsonObject;
        JsonArray asJsonArray;
        JsonObject asJsonObject2;
        JsonObject asJsonObject3;
        List<JsonElement> listTake;
        JsonArray asJsonArray2;
        List<JsonElement> listListOf;
        JsonObject asJsonObject4;
        try {
            Result.Companion companion = Result.Companion;
            if (data != null) {
                if (!data.isJsonObject()) {
                    data = null;
                }
                if (data != null && (asJsonObject = data.getAsJsonObject()) != null) {
                    JsonElement jsonElement = asJsonObject.get("resources");
                    if (jsonElement == null) {
                        asJsonArray = null;
                    } else {
                        if (!jsonElement.isJsonArray()) {
                            jsonElement = null;
                        }
                        if (jsonElement != null) {
                            asJsonArray = jsonElement.getAsJsonArray();
                        } else {
                            asJsonArray = null;
                        }
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (asJsonArray != null && (listTake = CollectionsKt.take(asJsonArray, 500)) != null) {
                        for (JsonElement jsonElement2 : listTake) {
                            if (jsonElement2.isJsonObject()) {
                                JsonObject asJsonObject5 = jsonElement2.getAsJsonObject();
                                JsonElement jsonElement3 = asJsonObject5.get("children");
                                if (jsonElement3 == null) {
                                    asJsonArray2 = null;
                                } else {
                                    if (!jsonElement3.isJsonArray()) {
                                        jsonElement3 = null;
                                    }
                                    if (jsonElement3 != null) {
                                        asJsonArray2 = jsonElement3.getAsJsonArray();
                                    } else {
                                        asJsonArray2 = null;
                                    }
                                }
                                if (asJsonArray2 == null || (listListOf = CollectionsKt.take(asJsonArray2, 500)) == null) {
                                    listListOf = CollectionsKt.listOf(asJsonObject5);
                                }
                                for (JsonElement jsonElement4 : listListOf) {
                                    if (!jsonElement4.isJsonObject()) {
                                        jsonElement4 = null;
                                    }
                                    String strE = e((jsonElement4 == null || (asJsonObject4 = jsonElement4.getAsJsonObject()) == null) ? null : asJsonObject4.get("status"));
                                    Integer num = (Integer) linkedHashMap.get(strE);
                                    linkedHashMap.put(strE, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                                }
                            }
                        }
                    }
                    JsonElement jsonElement5 = asJsonObject.get("generationOptions");
                    if (jsonElement5 == null) {
                        asJsonObject2 = null;
                    } else {
                        if (!jsonElement5.isJsonObject()) {
                            jsonElement5 = null;
                        }
                        if (jsonElement5 != null) {
                            asJsonObject2 = jsonElement5.getAsJsonObject();
                        } else {
                            asJsonObject2 = null;
                        }
                    }
                    JsonElement jsonElement6 = asJsonObject.get("studyGuide");
                    if (jsonElement6 == null) {
                        asJsonObject3 = null;
                    } else {
                        if (!jsonElement6.isJsonObject()) {
                            jsonElement6 = null;
                        }
                        if (jsonElement6 != null) {
                            asJsonObject3 = jsonElement6.getAsJsonObject();
                        } else {
                            asJsonObject3 = null;
                        }
                    }
                    String strE2 = e(asJsonObject.get("status"));
                    String strE3 = e(asJsonObject3 != null ? asJsonObject3.get("status") : null);
                    Set setEntrySet = MapsKt.toSortedMap(linkedHashMap).entrySet();
                    Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                    obj = Result.constructor-impl("deck=" + strE2 + " guide=" + strE3 + " resources=" + CollectionsKt.joinToString$default(setEntrySet, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mathsolvenow.panda.ui.studyset.o1
                        public final Object invoke(Object obj2) {
                            return StudySetGenerationDiagnostics.f((Map.Entry) obj2);
                        }
                    }, 30, (Object) null) + " flashcard=" + d(asJsonObject2, "flashcard") + " question=" + d(asJsonObject2, "question"));
                    return (String) (Result.isFailure-impl(obj) ? "generation=UNKNOWN" : obj);
                }
            }
            return "generation=UNKNOWN";
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }
}
