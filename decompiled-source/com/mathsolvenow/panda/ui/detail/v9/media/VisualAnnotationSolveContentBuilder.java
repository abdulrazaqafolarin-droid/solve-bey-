package com.mathsolvenow.panda.ui.detail.v9.media;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: VisualAnnotationSolveContentBuilder.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ1\u0010\u001e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010!¨\u0006#"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/media/VisualAnnotationSolveContentBuilder;", "", "<init>", "()V", "", "answerJsonWithReferences", "fallbackStreamContent", "", "darkMode", "language", "", "containerWidth", "initialSelectedAnnoId", "Lorg/json/JSONObject;", "build", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/String;)Lorg/json/JSONObject;", "root", "Lorg/json/JSONArray;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lorg/json/JSONObject;)Lorg/json/JSONArray;", "components", "c", "(Lorg/json/JSONArray;)Lorg/json/JSONArray;", "component", "fallbackType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lorg/json/JSONObject;Ljava/lang/String;)Lorg/json/JSONObject;", "", "e", "(Lorg/json/JSONObject;)V", "a", "(ZLjava/lang/String;ILjava/lang/String;)Lorg/json/JSONObject;", "", "Ljava/util/Set;", "allowedStepComponentTypes", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVisualAnnotationSolveContentBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VisualAnnotationSolveContentBuilder.kt\ncom/mathsolvenow/panda/ui/detail/v9/media/VisualAnnotationSolveContentBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,117:1\n1#2:118\n1869#3,2:119\n*S KotlinDebug\n*F\n+ 1 VisualAnnotationSolveContentBuilder.kt\ncom/mathsolvenow/panda/ui/detail/v9/media/VisualAnnotationSolveContentBuilder\n*L\n52#1:119,2\n*E\n"})
public final class VisualAnnotationSolveContentBuilder {

    @NotNull
    public static final VisualAnnotationSolveContentBuilder INSTANCE = new VisualAnnotationSolveContentBuilder();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> allowedStepComponentTypes = SetsKt.setOf(new String[]{"questions_step_style", "chart_steps_single", "jsxgraph_steps_single"});

    public final JSONObject a(boolean darkMode, String language, int containerWidth, String initialSelectedAnnoId) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("darkMode", darkMode);
        jSONObject.put("language", language);
        jSONObject.put("experimentTags", new JSONArray());
        jSONObject.put("isVisualAnnotation", true);
        jSONObject.put("isMultiModel", false);
        jSONObject.put("isStreamDone", true);
        jSONObject.put("containerWidth", containerWidth);
        jSONObject.put("isAITutorV2EnterEnable", false);
        jSONObject.put("aitutorEntryDismissed", true);
        if (initialSelectedAnnoId != null) {
            if (StringsKt.isBlank(initialSelectedAnnoId)) {
                initialSelectedAnnoId = null;
            }
            if (initialSelectedAnnoId != null) {
                jSONObject.put("initialSelectedAnnoId", initialSelectedAnnoId);
            }
        }
        return jSONObject;
    }

    public final JSONArray b(JSONObject root) {
        JSONArray jSONArrayOptJSONArray = root.optJSONArray("components");
        if (jSONArrayOptJSONArray != null) {
            return INSTANCE.c(jSONArrayOptJSONArray);
        }
        JSONArray jSONArray = new JSONArray();
        for (String str : allowedStepComponentTypes) {
            JSONObject jSONObjectOptJSONObject = root.optJSONObject(str);
            if (jSONObjectOptJSONObject != null) {
                jSONArray.put(INSTANCE.d(jSONObjectOptJSONObject, str));
            }
        }
        return jSONArray;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0014  */
    /* JADX WARN: Code duplicated, block: B:13:0x001b  */
    /* JADX WARN: Code duplicated, block: B:15:0x001e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0021 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:9:0x0012 A[DONT_INVERT] */
    @Nullable
    public final JSONObject build(@Nullable String answerJsonWithReferences, @Nullable String fallbackStreamContent, boolean darkMode, @NotNull String language, int containerWidth, @Nullable String initialSelectedAnnoId) throws JSONException {
        Object obj;
        Intrinsics.checkNotNullParameter(language, "language");
        if (answerJsonWithReferences == null) {
            if (fallbackStreamContent != null) {
                if (StringsKt.isBlank(fallbackStreamContent)) {
                    fallbackStreamContent = null;
                }
                answerJsonWithReferences = fallbackStreamContent;
            } else {
                answerJsonWithReferences = null;
            }
            if (answerJsonWithReferences == null) {
                return null;
            }
        } else {
            if (StringsKt.isBlank(answerJsonWithReferences)) {
                answerJsonWithReferences = null;
            }
            if (answerJsonWithReferences == null) {
                if (fallbackStreamContent != null) {
                    if (StringsKt.isBlank(fallbackStreamContent)) {
                        fallbackStreamContent = null;
                    }
                    answerJsonWithReferences = fallbackStreamContent;
                } else {
                    answerJsonWithReferences = null;
                }
                if (answerJsonWithReferences == null) {
                    return null;
                }
            }
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(new JSONObject(answerJsonWithReferences));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject == null) {
            return null;
        }
        JSONArray jSONArrayB = b(jSONObject);
        if (jSONArrayB.length() == 0) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("components", jSONArrayB);
        jSONObject2.put("meta", INSTANCE.a(darkMode, language, containerWidth, initialSelectedAnnoId));
        return jSONObject2;
    }

    public final JSONArray c(JSONArray components) {
        JSONArray jSONArray = new JSONArray();
        int length = components.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = components.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("componentType");
                if (allowedStepComponentTypes.contains(strOptString)) {
                    Intrinsics.checkNotNull(strOptString);
                    jSONArray.put(d(jSONObjectOptJSONObject, strOptString));
                }
            }
        }
        return jSONArray;
    }

    public final JSONObject d(JSONObject component, String fallbackType) throws JSONException {
        JSONObject jSONObject = new JSONObject(component.toString());
        if (!jSONObject.has("componentType")) {
            jSONObject.put("componentType", fallbackType);
        }
        INSTANCE.e(jSONObject);
        return jSONObject;
    }

    public final void e(JSONObject component) {
        JSONObject jSONObjectOptJSONObject;
        String strOptString = component.optString("componentType");
        if ((Intrinsics.areEqual(strOptString, "chart_steps_single") || Intrinsics.areEqual(strOptString, "jsxgraph_steps_single")) && (jSONObjectOptJSONObject = component.optJSONObject(DataSchemeDataSource.SCHEME_DATA)) != null) {
            jSONObjectOptJSONObject.remove("answerContent");
        }
    }
}
