package com.mathsolvenow.panda.ui.detail.v9.render.mapper;

import com.blankj.utilcode.util.GsonUtils;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.data.model.bean.QuestionStatusFieldMapper;
import com.mathsolvenow.panda.ui.detail.GraphActivity;
import com.mathsolvenow.panda.ui.detail.RawGraphData;
import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import com.mathsolvenow.panda.ui.detail.v9.V9FinalAnswer;
import com.mathsolvenow.panda.ui.detail.v9.V9ImageGallery;
import com.mathsolvenow.panda.ui.detail.v9.V9QuestionMultipleData;
import com.mathsolvenow.panda.ui.detail.v9.V9QuestionSingleData;
import com.mathsolvenow.panda.ui.detail.v9.V9QuestionsStepStyle;
import com.mathsolvenow.panda.ui.detail.v9.V9SolvingData;
import com.mathsolvenow.panda.ui.detail.v9.V9VideoEntry;
import com.mathsolvenow.panda.ui.detail.v9.render.mapper.builders.ChartStepsComponentBuilder;
import com.mathsolvenow.panda.ui.detail.v9.render.mapper.builders.GraphContentBuilder;
import com.mathsolvenow.panda.ui.detail.v9.render.mapper.builders.QuestionMarkdownBuilder;
import com.mathsolvenow.panda.ui.detail.v9.render.mapper.builders.QuestionMultipleBuilder;
import com.mathsolvenow.panda.ui.detail.v9.render.mapper.builders.QuestionSingleBuilder;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import java.util.Collection;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CompatSolveContentMapper.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 52\u00020\u0001:\u0001JB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001c\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001c\u0010\u001dJ+\u0010\u001f\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001f\u0010 J#\u0010#\u001a\u0004\u0018\u00010\n2\u0006\u0010!\u001a\u00020\u000f2\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u0004\u0018\u00010\n2\u0006\u0010%\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010'J!\u0010(\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010)J)\u0010,\u001a\u00020*2\u0006\u0010+\u001a\u00020*2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020*2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b.\u0010/J!\u00102\u001a\u0004\u0018\u00010\n2\u0006\u00100\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u000fH\u0002¢\u0006\u0004\b2\u00103J\u0019\u00105\u001a\u0004\u0018\u00010\n2\u0006\u00104\u001a\u00020\u000fH\u0002¢\u0006\u0004\b5\u00106J\u001f\u00107\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u00104\u001a\u00020\u000fH\u0002¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020*2\u0006\u00104\u001a\u00020\u000fH\u0002¢\u0006\u0004\b9\u0010:J!\u0010>\u001a\u00020=2\u0006\u0010;\u001a\u00020\n2\b\u0010<\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b>\u0010?J+\u0010@\u001a\u00020\n2\u0006\u0010+\u001a\u00020*2\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\bB\u0010\u000eR \u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020D0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010ER\u0014\u0010I\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010H¨\u0006K"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatSolveContentMapper;", "", "<init>", "()V", "Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;", "solvingData", "Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMeta;", "meta", "Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMedia;", "media", "Lorg/json/JSONObject;", "fromSolvingData", "(Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMeta;Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMedia;)Lorg/json/JSONObject;", "fromFinalAnswerPlaceholder", "(Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMeta;)Lorg/json/JSONObject;", "", "markdownContent", "fromMarkdownContent", "(Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMeta;Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMedia;)Lorg/json/JSONObject;", "Lcom/mathsolvenow/panda/ui/detail/RawGraphData;", GraphActivity.GRAPH_DATA, "fromGraphContent", "(Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/RawGraphData;Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMeta;Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMedia;)Lorg/json/JSONObject;", "component", "fromChartStepsComponent", "(Lorg/json/JSONObject;Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMeta;Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMedia;)Lorg/json/JSONObject;", "Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionSingleData;", DataSchemeDataSource.SCHEME_DATA, "fromQuestionSingleData", "(Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionSingleData;Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMeta;Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMedia;)Lorg/json/JSONObject;", "Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionMultipleData;", "fromQuestionMultipleData", "(Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionMultipleData;Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMeta;Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMedia;)Lorg/json/JSONObject;", "componentType", "rawData", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;", "finalAnswer", CampaignEx.JSON_KEY_AD_K, "(Lorg/json/JSONObject;Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMeta;)Lorg/json/JSONObject;", "e", "(Lcom/mathsolvenow/panda/ui/detail/RawGraphData;Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMeta;)Lorg/json/JSONObject;", "Lorg/json/JSONArray;", "components", "a", "(Lorg/json/JSONArray;Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMeta;Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMedia;)Lorg/json/JSONArray;", "j", "(Lorg/json/JSONArray;)Lorg/json/JSONArray;", "status", "coverUrl", "g", "(Ljava/lang/String;Ljava/lang/String;)Lorg/json/JSONObject;", "htmlImagesJson", "c", "(Ljava/lang/String;)Lorg/json/JSONObject;", "h", "(Lorg/json/JSONObject;Ljava/lang/String;)Lorg/json/JSONObject;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)Lorg/json/JSONArray;", "stepsJson", "animatedIllustration", "", "i", "(Lorg/json/JSONObject;Ljava/lang/Object;)V", "l", "(Lorg/json/JSONArray;Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMeta;Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMedia;)Lorg/json/JSONObject;", "f", "", "Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/ComponentBuilder;", "Ljava/util/Map;", "builderRegistry", "Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/builders/ChartStepsComponentBuilder;", "Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/builders/ChartStepsComponentBuilder;", "chartStepsComponentBuilder", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCompatSolveContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompatSolveContentMapper.kt\ncom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatSolveContentMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,546:1\n1#2:547\n*E\n"})
public final class CompatSolveContentMapper {

    @Deprecated
    @NotNull
    public static final String TAG = "CompatSolveContentMapper";

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<String, ComponentBuilder> builderRegistry = MapsKt.mapOf(new Pair[]{TuplesKt.to(V9EventType.ComponentType.QUESTION_MARKDOWN, new QuestionMarkdownBuilder()), TuplesKt.to("question_single", new QuestionSingleBuilder()), TuplesKt.to("question_multiple", new QuestionMultipleBuilder()), TuplesKt.to("chart_steps_single", new GraphContentBuilder()), TuplesKt.to("jsxgraph_steps_single", new GraphContentBuilder())});

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ChartStepsComponentBuilder chartStepsComponentBuilder = new ChartStepsComponentBuilder();

    public static /* synthetic */ JSONObject fromChartStepsComponent$default(CompatSolveContentMapper compatSolveContentMapper, JSONObject jSONObject, CompatRenderMeta compatRenderMeta, CompatRenderMedia compatRenderMedia, int i, Object obj) {
        if ((i & 4) != 0) {
            compatRenderMedia = null;
        }
        return compatSolveContentMapper.fromChartStepsComponent(jSONObject, compatRenderMeta, compatRenderMedia);
    }

    public static /* synthetic */ JSONObject fromGraphContent$default(CompatSolveContentMapper compatSolveContentMapper, String str, RawGraphData rawGraphData, CompatRenderMeta compatRenderMeta, CompatRenderMedia compatRenderMedia, int i, Object obj) {
        if ((i & 8) != 0) {
            compatRenderMedia = null;
        }
        return compatSolveContentMapper.fromGraphContent(str, rawGraphData, compatRenderMeta, compatRenderMedia);
    }

    public static /* synthetic */ JSONObject fromMarkdownContent$default(CompatSolveContentMapper compatSolveContentMapper, String str, CompatRenderMeta compatRenderMeta, CompatRenderMedia compatRenderMedia, int i, Object obj) {
        if ((i & 4) != 0) {
            compatRenderMedia = null;
        }
        return compatSolveContentMapper.fromMarkdownContent(str, compatRenderMeta, compatRenderMedia);
    }

    public static /* synthetic */ JSONObject fromQuestionMultipleData$default(CompatSolveContentMapper compatSolveContentMapper, V9QuestionMultipleData v9QuestionMultipleData, CompatRenderMeta compatRenderMeta, CompatRenderMedia compatRenderMedia, int i, Object obj) {
        if ((i & 4) != 0) {
            compatRenderMedia = null;
        }
        return compatSolveContentMapper.fromQuestionMultipleData(v9QuestionMultipleData, compatRenderMeta, compatRenderMedia);
    }

    public static /* synthetic */ JSONObject fromQuestionSingleData$default(CompatSolveContentMapper compatSolveContentMapper, V9QuestionSingleData v9QuestionSingleData, CompatRenderMeta compatRenderMeta, CompatRenderMedia compatRenderMedia, int i, Object obj) {
        if ((i & 4) != 0) {
            compatRenderMedia = null;
        }
        return compatSolveContentMapper.fromQuestionSingleData(v9QuestionSingleData, compatRenderMeta, compatRenderMedia);
    }

    public static /* synthetic */ JSONObject fromSolvingData$default(CompatSolveContentMapper compatSolveContentMapper, V9SolvingData v9SolvingData, CompatRenderMeta compatRenderMeta, CompatRenderMedia compatRenderMedia, int i, Object obj) {
        if ((i & 4) != 0) {
            compatRenderMedia = null;
        }
        return compatSolveContentMapper.fromSolvingData(v9SolvingData, compatRenderMeta, compatRenderMedia);
    }

    public static /* synthetic */ JSONObject m(CompatSolveContentMapper compatSolveContentMapper, JSONArray jSONArray, CompatRenderMeta compatRenderMeta, CompatRenderMedia compatRenderMedia, int i, Object obj) {
        if ((i & 4) != 0) {
            compatRenderMedia = null;
        }
        return compatSolveContentMapper.l(jSONArray, compatRenderMeta, compatRenderMedia);
    }

    public final JSONArray a(JSONArray components, CompatRenderMeta meta, CompatRenderMedia media) throws JSONException {
        JSONObject jSONObjectG;
        if (media == null || !meta.isStreamDone()) {
            return meta.getLegacyCompatMode() ? j(components) : components;
        }
        if (meta.getLegacyCompatMode()) {
            return j(components);
        }
        boolean zContains = media.getDisplayModules().contains(QuestionStatusFieldMapper.MODULE_IMAGE_GALLERY);
        JSONArray jSONArray = new JSONArray();
        int length = components.length();
        boolean z = false;
        boolean z2 = false;
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = components.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("componentType");
                if (Intrinsics.areEqual(strOptString, "video_entry")) {
                    if (!zContains) {
                        jSONArray.put(jSONObjectOptJSONObject);
                    }
                    z2 = true;
                } else if (Intrinsics.areEqual(strOptString, "image_gallery")) {
                    if (zContains) {
                        jSONArray.put(h(jSONObjectOptJSONObject, media.getHtmlImagesJson()));
                    }
                    z = true;
                } else {
                    jSONArray.put(jSONObjectOptJSONObject);
                }
            }
        }
        if (zContains && !z) {
            JSONObject jSONObjectC = c(media.getHtmlImagesJson());
            if (jSONObjectC != null) {
                jSONArray.put(jSONObjectC);
            }
        } else if (!zContains && !z2 && (jSONObjectG = g(media.getHtmlVideoStatus(), media.getHtmlVideoCoverUrl())) != null) {
            jSONArray.put(jSONObjectG);
        }
        return jSONArray;
    }

    public final JSONObject b(String componentType, Object rawData) {
        ComponentBuilder componentBuilder = this.builderRegistry.get(componentType);
        if (componentBuilder != null) {
            return componentBuilder.build(rawData);
        }
        return null;
    }

    public final JSONObject c(String htmlImagesJson) throws JSONException {
        JSONArray jSONArrayD = d(htmlImagesJson);
        if (jSONArrayD.length() == 0) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("images", jSONArrayD);
        jSONObject.put("status", "success");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("componentType", "image_gallery");
        jSONObject2.put(DataSchemeDataSource.SCHEME_DATA, jSONObject);
        return jSONObject2;
    }

    public final JSONArray d(String htmlImagesJson) {
        JSONArray jSONArray = new JSONArray();
        if (StringsKt.isBlank(htmlImagesJson)) {
            return jSONArray;
        }
        try {
            JSONArray jSONArray2 = new JSONArray(htmlImagesJson);
            int length = jSONArray2.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray2.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("url");
                    if (strOptString.length() == 0) {
                        strOptString = jSONObjectOptJSONObject.optString("imageUrl");
                    }
                    Intrinsics.checkNotNull(strOptString);
                    if (!StringsKt.isBlank(strOptString)) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("url", strOptString);
                        int iOptInt = jSONObjectOptJSONObject.optInt("width", jSONObjectOptJSONObject.optInt("imageWidth", 0));
                        int iOptInt2 = jSONObjectOptJSONObject.optInt("height", jSONObjectOptJSONObject.optInt("imageHeight", 0));
                        if (iOptInt > 0) {
                            jSONObject.put("width", iOptInt);
                        }
                        if (iOptInt2 > 0) {
                            jSONObject.put("height", iOptInt2);
                        }
                        jSONArray.put(jSONObject);
                    }
                }
            }
        } catch (Exception unused) {
        }
        return jSONArray;
    }

    public final JSONObject e(RawGraphData graphData, CompatRenderMeta meta) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(meta.getContainerWidth() - 48, PsExtractor.VIDEO_STREAM_MASK);
        JSONObject jSONObjectB = b("chart_steps_single", new GraphContentBuilder.GraphContentInput("", graphData, true, iCoerceAtLeast, iCoerceAtLeast, meta.getLanguage(), "<graph>" + GsonUtils.toJson(graphData) + "</graph>"));
        JSONObject jSONObjectOptJSONObject = jSONObjectB != null ? jSONObjectB.optJSONObject("legacyGeoGebraGraph") : null;
        LogUtils logUtils = LogUtils.INSTANCE;
        String str = jSONObjectOptJSONObject != null ? "成功" : "失败";
        logUtils.debugInfo(TAG, "legacy_geogebra_graph 组件构建" + str + ": commandCount=" + graphData.getCommands().size() + ", width=" + iCoerceAtLeast);
        return jSONObjectOptJSONObject;
    }

    public final JSONObject f(CompatRenderMeta meta) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("darkMode", meta.getDarkMode());
        jSONObject.put("language", meta.getLanguage());
        jSONObject.put("uiLanguage", meta.getUiLanguage());
        jSONObject.put("experimentTags", new JSONArray((Collection) meta.getExperimentTags()));
        jSONObject.put("isVisualAnnotation", meta.isVisualAnnotation());
        jSONObject.put("isMultiModel", meta.isMultiModel());
        jSONObject.put("isStreamDone", meta.isStreamDone());
        jSONObject.put("containerWidth", meta.getContainerWidth());
        jSONObject.put("isAITutorV2EnterEnable", meta.isAITutorV2EnterEnable());
        jSONObject.put("aitutorEntryDismissed", meta.getAitutorEntryDismissed());
        Boolean hasThinking = meta.getHasThinking();
        if (hasThinking != null) {
            jSONObject.put("hasThinking", hasThinking.booleanValue());
        }
        if (meta.getFeedbackState().length() > 0) {
            jSONObject.put("feedbackState", meta.getFeedbackState());
        }
        if (meta.getShowFollowUpHistory()) {
            jSONObject.put("showFollowUpHistory", true);
        }
        if (meta.getShowUpgradeVip()) {
            jSONObject.put("showUpgradeVip", true);
        }
        if (meta.getComponentTabsInH5()) {
            jSONObject.put("componentTabsInH5", true);
        }
        return jSONObject;
    }

    @NotNull
    public final JSONObject fromChartStepsComponent(@NotNull JSONObject component, @NotNull CompatRenderMeta meta, @Nullable CompatRenderMedia media) throws JSONException {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(meta, "meta");
        JSONObject jSONObjectBuild = this.chartStepsComponentBuilder.build(component);
        if (jSONObjectBuild == null) {
            return l(new JSONArray(), meta, media);
        }
        JSONArray jSONArrayPut = new JSONArray().put(jSONObjectBuild);
        Intrinsics.checkNotNullExpressionValue(jSONArrayPut, "put(...)");
        return l(jSONArrayPut, meta, media);
    }

    @NotNull
    public final JSONObject fromFinalAnswerPlaceholder(@NotNull CompatRenderMeta meta) throws JSONException {
        Intrinsics.checkNotNullParameter(meta, "meta");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("componentType", "final_answer");
        jSONObject.put("componentId", "1001");
        jSONObject.put("sortId", "0");
        jSONObject.put(DataSchemeDataSource.SCHEME_DATA, new JSONObject());
        JSONArray jSONArrayPut = new JSONArray().put(jSONObject);
        Intrinsics.checkNotNullExpressionValue(jSONArrayPut, "put(...)");
        return m(this, jSONArrayPut, meta, null, 4, null);
    }

    @NotNull
    public final JSONObject fromGraphContent(@NotNull String markdownContent, @Nullable RawGraphData graphData, @NotNull CompatRenderMeta meta, @Nullable CompatRenderMedia media) {
        String str;
        Intrinsics.checkNotNullParameter(markdownContent, "markdownContent");
        Intrinsics.checkNotNullParameter(meta, "meta");
        int iCoerceAtLeast = RangesKt.coerceAtLeast(meta.getContainerWidth() - 48, PsExtractor.VIDEO_STREAM_MASK);
        boolean legacyCompatMode = meta.getLegacyCompatMode();
        String language = meta.getLanguage();
        if (graphData != null) {
            str = "<graph>" + GsonUtils.toJson(graphData) + "</graph>";
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        JSONObject jSONObjectB = b("chart_steps_single", new GraphContentBuilder.GraphContentInput(markdownContent, graphData, legacyCompatMode, iCoerceAtLeast, iCoerceAtLeast, language, str));
        if (jSONObjectB == null) {
            return l(new JSONArray(), meta, media);
        }
        JSONArray jSONArrayPut = new JSONArray().put(jSONObjectB);
        JSONObject jSONObjectOptJSONObject = jSONObjectB.optJSONObject("legacyGeoGebraGraph");
        if (jSONObjectOptJSONObject != null) {
            jSONObjectB.remove("legacyGeoGebraGraph");
            jSONArrayPut.put(jSONObjectOptJSONObject);
        }
        Intrinsics.checkNotNull(jSONArrayPut);
        return l(jSONArrayPut, meta, media);
    }

    @NotNull
    public final JSONObject fromMarkdownContent(@NotNull String markdownContent, @NotNull CompatRenderMeta meta, @Nullable CompatRenderMedia media) {
        Intrinsics.checkNotNullParameter(markdownContent, "markdownContent");
        Intrinsics.checkNotNullParameter(meta, "meta");
        JSONObject jSONObjectB = b(V9EventType.ComponentType.QUESTION_MARKDOWN, markdownContent);
        if (jSONObjectB == null) {
            return l(new JSONArray(), meta, media);
        }
        JSONArray jSONArrayPut = new JSONArray().put(jSONObjectB);
        Intrinsics.checkNotNullExpressionValue(jSONArrayPut, "put(...)");
        return l(jSONArrayPut, meta, media);
    }

    @NotNull
    public final JSONObject fromQuestionMultipleData(@Nullable V9QuestionMultipleData data, @NotNull CompatRenderMeta meta, @Nullable CompatRenderMedia media) {
        Intrinsics.checkNotNullParameter(meta, "meta");
        JSONObject jSONObjectB = b("question_multiple", data);
        if (jSONObjectB == null) {
            return l(new JSONArray(), meta, media);
        }
        JSONArray jSONArrayPut = new JSONArray().put(jSONObjectB);
        Intrinsics.checkNotNullExpressionValue(jSONArrayPut, "put(...)");
        return l(jSONArrayPut, meta, media);
    }

    @NotNull
    public final JSONObject fromQuestionSingleData(@Nullable V9QuestionSingleData data, @NotNull CompatRenderMeta meta, @Nullable CompatRenderMedia media) {
        Intrinsics.checkNotNullParameter(meta, "meta");
        JSONObject jSONObjectB = b("question_single", data);
        if (jSONObjectB == null) {
            return l(new JSONArray(), meta, media);
        }
        JSONArray jSONArrayPut = new JSONArray().put(jSONObjectB);
        Intrinsics.checkNotNullExpressionValue(jSONArrayPut, "put(...)");
        return l(jSONArrayPut, meta, media);
    }

    @NotNull
    public final JSONObject fromSolvingData(@NotNull V9SolvingData solvingData, @NotNull CompatRenderMeta meta, @Nullable CompatRenderMedia media) throws JSONException {
        Intrinsics.checkNotNullParameter(solvingData, "solvingData");
        Intrinsics.checkNotNullParameter(meta, "meta");
        JSONArray jSONArray = new JSONArray();
        V9FinalAnswer finalAnswer = solvingData.getFinalAnswer();
        if (finalAnswer != null) {
            JSONObject jSONObject = new JSONObject(GsonUtils.toJson(finalAnswer));
            Object objK = k(jSONObject, meta);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(DataSchemeDataSource.SCHEME_DATA);
            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("content") : null;
            if (strOptString == null) {
                strOptString = "";
            }
            if (objK != null || !meta.getLegacyCompatMode() || !StringsKt.isBlank(strOptString)) {
                jSONArray.put(jSONObject);
            }
            if (objK != null) {
                jSONArray.put(objK);
            }
        }
        if (solvingData.getAnswerChemistryPic() != null) {
            jSONArray.put(new JSONObject(GsonUtils.toJson(solvingData.getAnswerChemistryPic())));
        }
        V9QuestionsStepStyle questionsStepStyle = solvingData.getQuestionsStepStyle();
        if (questionsStepStyle != null) {
            JSONObject jSONObject2 = new JSONObject(GsonUtils.toJson(questionsStepStyle));
            i(jSONObject2, solvingData.getAnimatedIllustration());
            jSONArray.put(jSONObject2);
        }
        V9VideoEntry videoEntry = solvingData.getVideoEntry();
        if (videoEntry != null) {
            jSONArray.put(new JSONObject(GsonUtils.toJson(videoEntry)));
        }
        V9ImageGallery imageGallery = solvingData.getImageGallery();
        if (imageGallery != null) {
            jSONArray.put(new JSONObject(GsonUtils.toJson(imageGallery)));
        }
        return l(jSONArray, meta, media);
    }

    public final JSONObject g(String status, String coverUrl) throws JSONException {
        if (StringsKt.isBlank(status)) {
            status = QuestionStatusFieldMapper.VIDEO_STATUS_NOT_STARTED;
        }
        if (Intrinsics.areEqual(status, "notSupported")) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", status);
        if (!StringsKt.isBlank(coverUrl)) {
            jSONObject.put("coverUrl", coverUrl);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("componentType", "video_entry");
        jSONObject2.put(DataSchemeDataSource.SCHEME_DATA, jSONObject);
        return jSONObject2;
    }

    public final JSONObject h(JSONObject component, String htmlImagesJson) throws JSONException {
        JSONArray jSONArrayD = d(htmlImagesJson);
        if (jSONArrayD.length() == 0) {
            return component;
        }
        JSONObject jSONObjectOptJSONObject = component.optJSONObject(DataSchemeDataSource.SCHEME_DATA);
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
            component.put(DataSchemeDataSource.SCHEME_DATA, jSONObjectOptJSONObject);
        }
        jSONObjectOptJSONObject.put("images", jSONArrayD);
        jSONObjectOptJSONObject.put("status", "success");
        return component;
    }

    public final void i(JSONObject stepsJson, Object animatedIllustration) throws JSONException {
        if (animatedIllustration == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject(GsonUtils.toJson(animatedIllustration));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(DataSchemeDataSource.SCHEME_DATA);
        if (jSONObjectOptJSONObject != null) {
            jSONObject = jSONObjectOptJSONObject;
        }
        JSONObject jSONObjectOptJSONObject2 = stepsJson.optJSONObject(DataSchemeDataSource.SCHEME_DATA);
        if (jSONObjectOptJSONObject2 == null) {
            jSONObjectOptJSONObject2 = new JSONObject();
            stepsJson.put(DataSchemeDataSource.SCHEME_DATA, jSONObjectOptJSONObject2);
        }
        jSONObjectOptJSONObject2.put("_animatedIllustrationData", jSONObject);
    }

    public final JSONArray j(JSONArray components) {
        JSONArray jSONArray = new JSONArray();
        int length = components.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = components.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("componentType");
                if (!Intrinsics.areEqual(strOptString, "video_entry") && !Intrinsics.areEqual(strOptString, "image_gallery")) {
                    jSONArray.put(jSONObjectOptJSONObject);
                }
            }
        }
        return jSONArray;
    }

    public final JSONObject k(JSONObject finalAnswer, CompatRenderMeta meta) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        if (!meta.getLegacyCompatMode() || (jSONObjectOptJSONObject = finalAnswer.optJSONObject(DataSchemeDataSource.SCHEME_DATA)) == null) {
            return null;
        }
        String strOptString = jSONObjectOptJSONObject.optString("content");
        if (strOptString == null) {
            strOptString = "";
        }
        LegacyGraphContentExtractor.ExtractedLegacyGraph extractedLegacyGraphExtract = LegacyGraphContentExtractor.INSTANCE.extract(strOptString, true);
        RawGraphData graphData = extractedLegacyGraphExtract.getGraphData();
        if (graphData == null) {
            if (StringsKt.contains$default(strOptString, "axisType", false, 2, (Object) null) && StringsKt.contains$default(strOptString, "commands", false, 2, (Object) null)) {
                LogUtils.INSTANCE.debugInfo(TAG, "legacy graph 疑似存在但解析失败: contentLength=" + strOptString.length());
            }
            return null;
        }
        jSONObjectOptJSONObject.put("content", extractedLegacyGraphExtract.getMarkdownContent());
        jSONObjectOptJSONObject.put("answerContent", extractedLegacyGraphExtract.getMarkdownContent());
        LogUtils.INSTANCE.debugInfo(TAG, "legacy graph 从 final_answer 拆分成功: contentLength=" + strOptString.length() + ", markdownLength=" + extractedLegacyGraphExtract.getMarkdownContent().length() + ", commandCount=" + graphData.getCommands().size());
        return e(graphData, meta);
    }

    public final JSONObject l(JSONArray components, CompatRenderMeta meta, CompatRenderMedia media) throws JSONException {
        JSONArray jSONArrayA = a(components, meta, media);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("components", jSONArrayA);
        jSONObject.put("meta", f(meta));
        return jSONObject;
    }
}
