package com.mathsolvenow.panda.data.model.bean;

import com.blankj.utilcode.util.GsonUtils;
import com.google.gson.reflect.TypeToken;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QuestionStatusFieldMapper.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0018\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0005H\u0002J(\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00162\u0016\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001fH\u0002Jk\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00052\u001e\b\u0002\u0010\"\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001f\u0018\u00010\u00162\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00012\u0018\b\u0002\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001fH\u0002¢\u0006\u0002\u0010$J;\u0010%\u001a\u0004\u0018\u00010\u00012\u0016\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001f2\u0012\u0010'\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050(\"\u00020\u0005H\u0002¢\u0006\u0002\u0010)J\u001a\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00162\b\u0010+\u001a\u0004\u0018\u00010\u0001H\u0002J\u0019\u0010,\u001a\u0004\u0018\u00010\r2\b\u0010+\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0002\u0010-J\u0014\u0010.\u001a\u0004\u0018\u00010\u00052\b\u0010+\u001a\u0004\u0018\u00010\u0001H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/QuestionStatusFieldMapper;", "", "<init>", "()V", "MODULE_IMAGE_GALLERY", "", "MODULE_CHEMISTRY_DRAWING", "VIDEO_STATUS_NOT_STARTED", "VIDEO_STATUS_GENERATING", "VIDEO_STATUS_SUCCESS", "VIDEO_STATUS_FAILED", "VIDEO_STATUS_NOT_SUPPORTED", "applyQuestionMedia", "", "problem", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "bean", "Lcom/mathsolvenow/panda/data/model/bean/QuestionBeanV2;", "extractDisplayModulesJson", "extractAnswerAnnotationFields", "Lcom/mathsolvenow/panda/data/model/bean/AnswerHighlightAnnotationFields;", "parseDisplayModules", "", "json", "shouldShowImageGallery", "displayModulesJson", "extractHtmlImagesJson", "shouldApplyGenerationStatus", "status", "extractDisplayModules", "answerJsonObject", "", "hasHighlightAnnotation", "visualAnnotationsStatus", "visualAnnotations", "answerJsonWithReferences", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;)Lcom/mathsolvenow/panda/data/model/bean/AnswerHighlightAnnotationFields;", "findFirst", "map", "keys", "", "(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/Object;", "normalizeStringList", "raw", "normalizeBoolean", "(Ljava/lang/Object;)Ljava/lang/Boolean;", "normalizeJsonString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuestionStatusFieldMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuestionStatusFieldMapper.kt\ncom/mathsolvenow/panda/data/model/bean/QuestionStatusFieldMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,229:1\n1#2:230\n1#2:245\n13472#3,2:231\n13472#3,2:233\n1617#4,9:235\n1869#4:244\n1870#4:246\n1626#4:247\n1563#4:248\n1634#4,3:249\n774#4:252\n865#4,2:253\n*S KotlinDebug\n*F\n+ 1 QuestionStatusFieldMapper.kt\ncom/mathsolvenow/panda/data/model/bean/QuestionStatusFieldMapper\n*L\n190#1:245\n173#1:231,2\n178#1:233,2\n190#1:235,9\n190#1:244\n190#1:246\n190#1:247\n191#1:248\n191#1:249,3\n192#1:252\n192#1:253,2\n*E\n"})
public final class QuestionStatusFieldMapper {

    @NotNull
    public static final QuestionStatusFieldMapper INSTANCE = new QuestionStatusFieldMapper();

    @NotNull
    public static final String MODULE_CHEMISTRY_DRAWING = "chemistryDrawing";

    @NotNull
    public static final String MODULE_IMAGE_GALLERY = "imageGallery";

    @NotNull
    public static final String VIDEO_STATUS_FAILED = "failed";

    @NotNull
    public static final String VIDEO_STATUS_GENERATING = "generating";

    @NotNull
    public static final String VIDEO_STATUS_NOT_STARTED = "notStarted";

    @NotNull
    public static final String VIDEO_STATUS_NOT_SUPPORTED = "notSupported";

    @NotNull
    public static final String VIDEO_STATUS_SUCCESS = "success";

    private QuestionStatusFieldMapper() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AnswerHighlightAnnotationFields extractAnswerAnnotationFields$default(QuestionStatusFieldMapper questionStatusFieldMapper, Boolean bool, String str, List list, Object obj, Map map, int i, Object obj2) {
        if ((i & 1) != 0) {
            bool = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            list = null;
        }
        if ((i & 8) != 0) {
            obj = null;
        }
        if ((i & 16) != 0) {
            map = null;
        }
        return questionStatusFieldMapper.extractAnswerAnnotationFields(bool, str, list, obj, map);
    }

    private final List<String> extractDisplayModules(Map<String, ? extends Object> answerJsonObject) {
        Object objFindFirst = findFirst(answerJsonObject, "displayModules");
        return normalizeStringList(objFindFirst instanceof List ? (List) objFindFirst : null);
    }

    private final String extractHtmlImagesJson(QuestionBeanV2 bean) {
        List<Map<String, Object>> htmlImages = bean.getHtmlImages();
        if (htmlImages != null) {
            if (htmlImages.isEmpty()) {
                htmlImages = null;
            }
            if (htmlImages != null) {
                return GsonUtils.toJson(htmlImages);
            }
        }
        List<Map<String, Object>> visualsImages = bean.getVisualsImages();
        if (visualsImages != null) {
            if (visualsImages.isEmpty()) {
                visualsImages = null;
            }
            if (visualsImages != null) {
                return GsonUtils.toJson(visualsImages);
            }
        }
        Object objFindFirst = findFirst(bean.getAnswerJsonObject(), "htmlImages", "visualsImages");
        List list = objFindFirst instanceof List ? (List) objFindFirst : null;
        if (list == null) {
            return null;
        }
        if (list.isEmpty()) {
            list = null;
        }
        if (list != null) {
            return GsonUtils.toJson(list);
        }
        return null;
    }

    private final Object findFirst(Map<String, ? extends Object> map, String... keys) {
        if (map == null) {
            return null;
        }
        for (String str : keys) {
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        Object obj = map.get("content");
        Map map2 = obj instanceof Map ? (Map) obj : null;
        if (map2 != null) {
            for (String str2 : keys) {
                if (map2.containsKey(str2)) {
                    return map2.get(str2);
                }
            }
        }
        return null;
    }

    private final Boolean normalizeBoolean(Object raw) {
        if (raw instanceof Boolean) {
            return (Boolean) raw;
        }
        if (raw instanceof String) {
            return Boolean.valueOf(StringsKt.equals((String) raw, "true", true));
        }
        if (raw instanceof Number) {
            return Boolean.valueOf(((Number) raw).intValue() != 0);
        }
        return null;
    }

    private final String normalizeJsonString(Object raw) {
        if (raw == null) {
            return null;
        }
        if (!(raw instanceof String)) {
            return GsonUtils.toJson(raw);
        }
        if (StringsKt.isBlank((String) raw)) {
            raw = null;
        }
        return (String) raw;
    }

    private final List<String> normalizeStringList(Object raw) {
        List list = raw instanceof List ? (List) raw : null;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str = obj instanceof String ? (String) obj : null;
            if (str != null) {
                arrayList.add(str);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(StringsKt.trim((String) it.next()).toString());
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (((String) obj2).length() > 0) {
                arrayList3.add(obj2);
            }
        }
        return arrayList3;
    }

    private final boolean shouldApplyGenerationStatus(String status) {
        return (StringsKt.isBlank(status) || Intrinsics.areEqual(status, VIDEO_STATUS_NOT_STARTED)) ? false : true;
    }

    public final boolean applyQuestionMedia(@NotNull SolvedProblem problem, @NotNull QuestionBeanV2 bean) {
        Intrinsics.checkNotNullParameter(problem, "problem");
        Intrinsics.checkNotNullParameter(bean, "bean");
        String htmlVideoStatus = bean.getHtmlVideoStatus();
        if (htmlVideoStatus == null) {
            Object objFindFirst = findFirst(bean.getAnswerJsonObject(), "htmlVideoStatus");
            htmlVideoStatus = objFindFirst instanceof String ? (String) objFindFirst : null;
        }
        boolean z = true;
        boolean z2 = false;
        if (htmlVideoStatus != null) {
            if (!INSTANCE.shouldApplyGenerationStatus(htmlVideoStatus)) {
                htmlVideoStatus = null;
            }
            if (htmlVideoStatus != null && !Intrinsics.areEqual(problem.getHtmlVideoStatus(), htmlVideoStatus)) {
                problem.setHtmlVideoStatus(htmlVideoStatus);
                z2 = true;
            }
        }
        String htmlVideoUrl = bean.getHtmlVideoUrl();
        if (htmlVideoUrl == null) {
            Object objFindFirst2 = findFirst(bean.getAnswerJsonObject(), "htmlVideoUrl");
            htmlVideoUrl = objFindFirst2 instanceof String ? (String) objFindFirst2 : null;
        }
        if (htmlVideoUrl != null) {
            if (StringsKt.isBlank(htmlVideoUrl)) {
                htmlVideoUrl = null;
            }
            if (htmlVideoUrl != null && !Intrinsics.areEqual(problem.getHtmlVideoUrl(), htmlVideoUrl)) {
                problem.setHtmlVideoUrl(htmlVideoUrl);
                z2 = true;
            }
        }
        String htmlVideoCoverUrl = bean.getHtmlVideoCoverUrl();
        if (htmlVideoCoverUrl == null) {
            Object objFindFirst3 = findFirst(bean.getAnswerJsonObject(), "htmlVideoCoverUrl");
            htmlVideoCoverUrl = objFindFirst3 instanceof String ? (String) objFindFirst3 : null;
        }
        if (htmlVideoCoverUrl != null) {
            if (StringsKt.isBlank(htmlVideoCoverUrl)) {
                htmlVideoCoverUrl = null;
            }
            if (htmlVideoCoverUrl != null && !Intrinsics.areEqual(problem.getHtmlVideoCoverUrl(), htmlVideoCoverUrl)) {
                problem.setHtmlVideoCoverUrl(htmlVideoCoverUrl);
                z2 = true;
            }
        }
        String htmlImageStatus = bean.getHtmlImageStatus();
        if (htmlImageStatus == null) {
            htmlImageStatus = bean.getVisualsStatus();
        }
        if (htmlImageStatus != null) {
            String str = INSTANCE.shouldApplyGenerationStatus(htmlImageStatus) ? htmlImageStatus : null;
            if (str != null && !Intrinsics.areEqual(problem.getHtmlImageStatus(), str)) {
                problem.setHtmlImageStatus(str);
                z2 = true;
            }
        }
        String strExtractHtmlImagesJson = extractHtmlImagesJson(bean);
        if (strExtractHtmlImagesJson == null) {
            return z2;
        }
        if (Intrinsics.areEqual(problem.getHtmlImages(), strExtractHtmlImagesJson)) {
            z = z2;
        } else {
            problem.setHtmlImages(strExtractHtmlImagesJson);
        }
        return z;
    }

    @NotNull
    public final AnswerHighlightAnnotationFields extractAnswerAnnotationFields(@NotNull QuestionBeanV2 bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        return extractAnswerAnnotationFields(bean.getHasHighlightAnnotation(), bean.getVisualAnnotationsStatus(), bean.getVisualAnnotations(), bean.getAnswerJsonWithReferences(), bean.getAnswerJsonObject());
    }

    @Nullable
    public final String extractDisplayModulesJson(@NotNull QuestionBeanV2 bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        List<String> listNormalizeStringList = normalizeStringList(bean.getDisplayModules());
        if (listNormalizeStringList == null) {
            listNormalizeStringList = extractDisplayModules(bean.getAnswerJsonObject());
        }
        if (listNormalizeStringList != null) {
            return GsonUtils.toJson(listNormalizeStringList);
        }
        return null;
    }

    @NotNull
    public final List<String> parseDisplayModules(@Nullable String json) {
        if (json == null || StringsKt.isBlank(json)) {
            return CollectionsKt.emptyList();
        }
        try {
            List<String> listNormalizeStringList = normalizeStringList((List) GsonUtils.fromJson(json, new TypeToken<List<? extends String>>() { // from class: com.mathsolvenow.panda.data.model.bean.QuestionStatusFieldMapper$parseDisplayModules$list$1
            }.getType()));
            return listNormalizeStringList == null ? CollectionsKt.emptyList() : listNormalizeStringList;
        } catch (Exception unused) {
            return CollectionsKt.emptyList();
        }
    }

    public final boolean shouldShowImageGallery(@Nullable String displayModulesJson) {
        return parseDisplayModules(displayModulesJson).contains(MODULE_IMAGE_GALLERY);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    private final AnswerHighlightAnnotationFields extractAnswerAnnotationFields(Boolean hasHighlightAnnotation, String visualAnnotationsStatus, List<? extends Map<String, ? extends Object>> visualAnnotations, Object answerJsonWithReferences, Map<String, ? extends Object> answerJsonObject) {
        String json;
        if (hasHighlightAnnotation == null) {
            hasHighlightAnnotation = normalizeBoolean(findFirst(answerJsonObject, "hasHighlightAnnotation"));
        }
        String str = null;
        if (visualAnnotationsStatus == null) {
            Object objFindFirst = findFirst(answerJsonObject, "visualAnnotationsStatus");
            visualAnnotationsStatus = objFindFirst instanceof String ? (String) objFindFirst : null;
        }
        if (visualAnnotations == null) {
            Object objFindFirst2 = findFirst(answerJsonObject, "visualAnnotations");
            visualAnnotations = objFindFirst2 instanceof List ? (List) objFindFirst2 : null;
        }
        if (answerJsonWithReferences == null) {
            answerJsonWithReferences = findFirst(answerJsonObject, "answerJsonWithReferences");
        }
        if (visualAnnotations == null) {
            json = null;
        } else {
            if (visualAnnotations.isEmpty()) {
                visualAnnotations = null;
            }
            if (visualAnnotations != null) {
                json = GsonUtils.toJson(visualAnnotations);
            } else {
                json = null;
            }
        }
        if (visualAnnotationsStatus != null && INSTANCE.shouldApplyGenerationStatus(visualAnnotationsStatus)) {
            str = visualAnnotationsStatus;
        }
        return new AnswerHighlightAnnotationFields(hasHighlightAnnotation, str, json, normalizeJsonString(answerJsonWithReferences));
    }
}
