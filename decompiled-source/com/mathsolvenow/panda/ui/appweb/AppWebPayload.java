package com.mathsolvenow.panda.ui.appweb;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mathsolvenow.panda.app.network.flashcards.FlashcardsHeaders;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppWebPayload.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\"\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001&B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00070\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010\u001aR\u0014\u0010%\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010\u001a¨\u0006'"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebPayload;", "", "<init>", "()V", "Lcom/mathsolvenow/panda/ui/appweb/AppWebPayload$Input;", "input", "", "", "pointParams", "(Lcom/mathsolvenow/panda/ui/appweb/AppWebPayload$Input;)Ljava/util/Map;", "Lcom/google/gson/JsonObject;", "build", "(Lcom/mathsolvenow/panda/ui/appweb/AppWebPayload$Input;)Lcom/google/gson/JsonObject;", "script", "(Lcom/mathsolvenow/panda/ui/appweb/AppWebPayload$Input;)Ljava/lang/String;", "documentStartScript", "", "top", "", "webOwnsTopInset", "safeAreaChangeScript", "(FZ)Ljava/lang/String;", "dark", "themeChangeScript", "(Z)Ljava/lang/String;", "GLOBAL_NAME", "Ljava/lang/String;", "ENV_ANDROID_WEBVIEW", "PLATFORM_ANDROID", "PRESENTATION_PAGE", "", "a", "Ljava/util/Set;", "getPOINT_PARAM_ALLOWLIST", "()Ljava/util/Set;", "POINT_PARAM_ALLOWLIST", "TUTOR_ENTRY_SOURCE", "TUTOR_ENTRY_ORIGIN", "Input", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppWebPayload.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppWebPayload.kt\ncom/mathsolvenow/panda/ui/appweb/AppWebPayload\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,187:1\n490#2,7:188\n216#3,2:195\n1#4:197\n1869#5,2:198\n*S KotlinDebug\n*F\n+ 1 AppWebPayload.kt\ncom/mathsolvenow/panda/ui/appweb/AppWebPayload\n*L\n96#1:188,7\n111#1:195,2\n138#1:198,2\n*E\n"})
public final class AppWebPayload {

    @NotNull
    public static final String ENV_ANDROID_WEBVIEW = "android-webview";

    @NotNull
    public static final String GLOBAL_NAME = "__SOLVELY_APP_DATA__";

    @NotNull
    public static final String PLATFORM_ANDROID = "android";

    @NotNull
    public static final String PRESENTATION_PAGE = "page";

    @NotNull
    public static final String TUTOR_ENTRY_ORIGIN = "new_home";

    @NotNull
    public static final String TUTOR_ENTRY_SOURCE = "tutor_home";

    @NotNull
    public static final AppWebPayload INSTANCE = new AppWebPayload();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> POINT_PARAM_ALLOWLIST = SetsKt.setOf(new String[]{"x-solvely-device-id", "x-solvely-app-version", "x-solvely-platform", "x-solvely-language", "x-solvely-system", "x-solvely-user-group-label", "x-solvely-user-global-label", "x-solvely-installationTimestamp", AppWebUrls.APP_CONTAINER_PARAM, "writing_entry", "client_surface", "tutor_container", "tutor_entry", "tutor_entry_origin"});

    public static /* synthetic */ String safeAreaChangeScript$default(AppWebPayload appWebPayload, float f, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return appWebPayload.safeAreaChangeScript(f, z);
    }

    @NotNull
    public final JsonObject build(@NotNull Input input) {
        Intrinsics.checkNotNullParameter(input, "input");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("env", ENV_ANDROID_WEBVIEW);
        jsonObject.addProperty("platform", "android");
        jsonObject.addProperty("container", input.getContainer());
        jsonObject.addProperty("bridgeProtocolVersion", 1);
        if (input.getWriting() || Intrinsics.areEqual(input.getContainer(), "tutor")) {
            jsonObject.addProperty("nativeFileSaveAvailable", Boolean.TRUE);
        }
        jsonObject.addProperty("uid", input.getUid());
        JsonObject jsonObject2 = new JsonObject();
        for (Map.Entry<String, String> entry : INSTANCE.pointParams(input).entrySet()) {
            jsonObject2.addProperty(entry.getKey(), entry.getValue());
        }
        Unit unit = Unit.INSTANCE;
        jsonObject.add("pointParams", jsonObject2);
        jsonObject.addProperty("nativePaymentEnabled", Boolean.valueOf(input.getNativePaymentEnabled()));
        jsonObject.addProperty("presentationMode", input.getPresentationMode());
        jsonObject.addProperty("topInsetOwner", input.getWebOwnsTopInset() ? "web" : "native");
        if (input.getSafeAreaTop() != null) {
            JsonObject jsonObject3 = new JsonObject();
            Float safeAreaTop = input.getSafeAreaTop();
            float fFloatValue = safeAreaTop.floatValue();
            if (Math.abs(fFloatValue) > Float.MAX_VALUE || fFloatValue < 0.0f) {
                safeAreaTop = null;
            }
            jsonObject3.addProperty("top", Float.valueOf(safeAreaTop != null ? safeAreaTop.floatValue() : 0.0f));
            jsonObject.add("safeAreaInsets", jsonObject3);
        }
        jsonObject.addProperty("uiLanguage", input.getLanguage());
        jsonObject.addProperty("uiTheme", input.getDarkTheme() ? "dark" : "light");
        jsonObject.addProperty("visibility", input.isVisible() ? "visible" : "hidden");
        jsonObject.addProperty("isVisible", Boolean.valueOf(input.isVisible()));
        if (input.getWriting()) {
            jsonObject.addProperty("writingOnboardingSeen", Boolean.valueOf(input.getWritingOnboardingSeen()));
        }
        if (Intrinsics.areEqual(input.getContainer(), "tutor")) {
            Boolean bool = Boolean.TRUE;
            jsonObject.addProperty("nativeImagePicker", bool);
            jsonObject.addProperty("nativeTutorCamera", bool);
            JsonObject jsonObject4 = new JsonObject();
            jsonObject4.addProperty("source", TUTOR_ENTRY_SOURCE);
            jsonObject4.addProperty(TtmlNode.ATTR_TTS_ORIGIN, TUTOR_ENTRY_ORIGIN);
            jsonObject.add("tutorEntry", jsonObject4);
            jsonObject.addProperty("nativeTutorHistoryAvailable", Boolean.FALSE);
            JsonArray jsonArray = new JsonArray();
            Iterator<T> it = input.getReportedExperiments().iterator();
            while (it.hasNext()) {
                jsonArray.add((String) it.next());
            }
            Unit unit2 = Unit.INSTANCE;
            jsonObject.add("reportedExperiments", jsonArray);
        }
        return jsonObject;
    }

    @NotNull
    public final String documentStartScript(@NotNull Input input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return "if (window.top === window) {\nif (!window.__solvelyAppDataInjected) {\n" + INSTANCE.script(input) + "\nwindow.__solvelyAppDataInjected = true;\nwindow.dispatchEvent(new Event('solvely:app-data-ready'));\n}\n}";
    }

    @NotNull
    public final Set<String> getPOINT_PARAM_ALLOWLIST() {
        return POINT_PARAM_ALLOWLIST;
    }

    @NotNull
    public final Map<String, String> pointParams(@NotNull Input input) {
        Intrinsics.checkNotNullParameter(input, "input");
        LinkedHashMap linkedHashMapLinkedMapOf = MapsKt.linkedMapOf(new Pair[]{TuplesKt.to("x-solvely-device-id", input.getUid()), TuplesKt.to("x-solvely-app-version", input.getAppVersion()), TuplesKt.to("x-solvely-platform", "android")});
        if (input.getWriting()) {
            linkedHashMapLinkedMapOf.put(AppWebUrls.APP_CONTAINER_PARAM, AppWebUrls.APP_CONTAINER_ANDROID);
            linkedHashMapLinkedMapOf.put("writing_entry", input.getWritingEntry());
        } else {
            linkedHashMapLinkedMapOf.put("x-solvely-language", input.getLanguage());
            linkedHashMapLinkedMapOf.put("x-solvely-system", input.getSystem());
            linkedHashMapLinkedMapOf.put("x-solvely-user-group-label", input.getUserGroupLabel());
            linkedHashMapLinkedMapOf.put("x-solvely-user-global-label", input.getUserGlobalLabel());
            linkedHashMapLinkedMapOf.put("x-solvely-installationTimestamp", input.getInstallationTimestamp());
            if (Intrinsics.areEqual(input.getContainer(), "tutor")) {
                linkedHashMapLinkedMapOf.put(AppWebUrls.APP_CONTAINER_PARAM, "android_tutor");
                linkedHashMapLinkedMapOf.put("client_surface", AppWebUrls.APP_CONTAINER_ANDROID);
                linkedHashMapLinkedMapOf.put("tutor_container", "android_webview");
                linkedHashMapLinkedMapOf.put("tutor_entry", TUTOR_ENTRY_SOURCE);
                linkedHashMapLinkedMapOf.put("tutor_entry_origin", TUTOR_ENTRY_ORIGIN);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMapLinkedMapOf.entrySet()) {
            if (POINT_PARAM_ALLOWLIST.contains((String) entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @NotNull
    public final String safeAreaChangeScript(float top, boolean webOwnsTopInset) {
        Float fValueOf = Float.valueOf(top);
        float fFloatValue = fValueOf.floatValue();
        if (Math.abs(fFloatValue) > Float.MAX_VALUE || fFloatValue < 0.0f) {
            fValueOf = null;
        }
        float fFloatValue2 = fValueOf != null ? fValueOf.floatValue() : 0.0f;
        return "(function () { var d = window.__SOLVELY_APP_DATA__; if (window.top !== window || !d || d.env !== 'android-webview') return; d.topInsetOwner = '" + (webOwnsTopInset ? "web" : "native") + "'; d.safeAreaInsets = {top: " + fFloatValue2 + "}; window.dispatchEvent(new Event('solvely:safe-area-change')); })();";
    }

    @NotNull
    public final String script(@NotNull Input input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return "window.__SOLVELY_APP_DATA__ = " + new Gson().toJson(build(input)) + ";";
    }

    @NotNull
    public final String themeChangeScript(boolean dark) {
        return "(function () { var d = window.__SOLVELY_APP_DATA__; if (window.top !== window || !d || d.env !== 'android-webview') { return; } d.uiTheme = '" + (dark ? "dark" : "light") + "'; window.dispatchEvent(new Event('solvely:theme-change')); })();";
    }

    /* JADX INFO: compiled from: AppWebPayload.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0007\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b-\b\u0086\b\u0018\u00002\u00020\u0001B«\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001dJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001bJ\u0010\u0010!\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001bJ\u0010\u0010\"\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010\u001dJ\u0010\u0010#\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b#\u0010\u001dJ\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001bJ\u0010\u0010%\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b%\u0010\u001dJ\u0010\u0010&\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b&\u0010\u001dJ\u0010\u0010'\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b'\u0010\u001dJ\u0010\u0010(\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b(\u0010\u001dJ\u0010\u0010)\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b)\u0010\u001dJ\u0010\u0010*\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b*\u0010\u001bJ\u0016\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00040\u0013HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0012\u0010-\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b/\u0010\u001bJÌ\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u00022\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b2\u0010\u001dJ\u0010\u00104\u001a\u000203HÖ\u0001¢\u0006\u0004\b4\u00105J\u001a\u00107\u001a\u00020\u00022\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b7\u00108R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b?\u0010=\u001a\u0004\b@\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bA\u0010=\u001a\u0004\bB\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bC\u0010:\u001a\u0004\bD\u0010\u001bR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bE\u0010:\u001a\u0004\bF\u0010\u001bR\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bG\u0010=\u001a\u0004\bH\u0010\u001dR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bI\u0010=\u001a\u0004\bJ\u0010\u001dR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bK\u0010:\u001a\u0004\bL\u0010\u001bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bM\u0010=\u001a\u0004\bN\u0010\u001dR\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bO\u0010=\u001a\u0004\bP\u0010\u001dR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bQ\u0010=\u001a\u0004\bR\u0010\u001dR\u0017\u0010\u0010\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bS\u0010=\u001a\u0004\bT\u0010\u001dR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bU\u0010=\u001a\u0004\bV\u0010\u001dR\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bW\u0010:\u001a\u0004\b\u0012\u0010\u001bR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00138\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010,R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010.R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b^\u0010:\u001a\u0004\b_\u0010\u001b¨\u0006`"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebPayload$Input;", "", "", "writing", "", "uid", FlashcardsHeaders.APP_VERSION, "language", "darkTheme", "nativePaymentEnabled", "presentationMode", "writingEntry", "writingOnboardingSeen", "userGroupLabel", "userGlobalLabel", "installationTimestamp", "system", "container", "isVisible", "", "reportedExperiments", "", "safeAreaTop", "webOwnsTopInset", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/lang/Float;Z)V", "component1", "()Z", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "()Ljava/util/List;", "component17", "()Ljava/lang/Float;", "component18", "copy", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/lang/Float;Z)Lcom/mathsolvenow/panda/ui/appweb/AppWebPayload$Input;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getWriting", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getUid", "c", "getAppVersion", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getLanguage", "e", "getDarkTheme", "f", "getNativePaymentEnabled", "g", "getPresentationMode", "h", "getWritingEntry", "i", "getWritingOnboardingSeen", "j", "getUserGroupLabel", CampaignEx.JSON_KEY_AD_K, "getUserGlobalLabel", "l", "getInstallationTimestamp", "m", "getSystem", "n", "getContainer", "o", TtmlNode.TAG_P, "Ljava/util/List;", "getReportedExperiments", CampaignEx.JSON_KEY_AD_Q, "Ljava/lang/Float;", "getSafeAreaTop", CampaignEx.JSON_KEY_AD_R, "getWebOwnsTopInset", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Input {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean writing;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String uid;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String appVersion;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String language;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean darkTheme;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean nativePaymentEnabled;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final String presentationMode;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final String writingEntry;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final boolean writingOnboardingSeen;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        @NotNull
        public final String userGroupLabel;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        @NotNull
        public final String userGlobalLabel;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        @NotNull
        public final String installationTimestamp;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        @NotNull
        public final String system;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
        @NotNull
        public final String container;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
        public final boolean isVisible;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> reportedExperiments;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
        @Nullable
        public final Float safeAreaTop;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
        public final boolean webOwnsTopInset;

        public Input(boolean z, @NotNull String str, @NotNull String str2, @NotNull String str3, boolean z2, boolean z3, @NotNull String str4, @NotNull String str5, boolean z4, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, boolean z5, @NotNull List<String> list, @Nullable Float f, boolean z6) {
            Intrinsics.checkNotNullParameter(str, "uid");
            Intrinsics.checkNotNullParameter(str2, FlashcardsHeaders.APP_VERSION);
            Intrinsics.checkNotNullParameter(str3, "language");
            Intrinsics.checkNotNullParameter(str4, "presentationMode");
            Intrinsics.checkNotNullParameter(str5, "writingEntry");
            Intrinsics.checkNotNullParameter(str6, "userGroupLabel");
            Intrinsics.checkNotNullParameter(str7, "userGlobalLabel");
            Intrinsics.checkNotNullParameter(str8, "installationTimestamp");
            Intrinsics.checkNotNullParameter(str9, "system");
            Intrinsics.checkNotNullParameter(str10, "container");
            Intrinsics.checkNotNullParameter(list, "reportedExperiments");
            this.writing = z;
            this.uid = str;
            this.appVersion = str2;
            this.language = str3;
            this.darkTheme = z2;
            this.nativePaymentEnabled = z3;
            this.presentationMode = str4;
            this.writingEntry = str5;
            this.writingOnboardingSeen = z4;
            this.userGroupLabel = str6;
            this.userGlobalLabel = str7;
            this.installationTimestamp = str8;
            this.system = str9;
            this.container = str10;
            this.isVisible = z5;
            this.reportedExperiments = list;
            this.safeAreaTop = f;
            this.webOwnsTopInset = z6;
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getWriting() {
            return this.writing;
        }

        @NotNull
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getUserGroupLabel() {
            return this.userGroupLabel;
        }

        @NotNull
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getUserGlobalLabel() {
            return this.userGlobalLabel;
        }

        @NotNull
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getInstallationTimestamp() {
            return this.installationTimestamp;
        }

        @NotNull
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getSystem() {
            return this.system;
        }

        @NotNull
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getContainer() {
            return this.container;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final boolean getIsVisible() {
            return this.isVisible;
        }

        @NotNull
        public final List<String> component16() {
            return this.reportedExperiments;
        }

        @Nullable
        /* JADX INFO: renamed from: component17, reason: from getter */
        public final Float getSafeAreaTop() {
            return this.safeAreaTop;
        }

        /* JADX INFO: renamed from: component18, reason: from getter */
        public final boolean getWebOwnsTopInset() {
            return this.webOwnsTopInset;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUid() {
            return this.uid;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAppVersion() {
            return this.appVersion;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getDarkTheme() {
            return this.darkTheme;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getNativePaymentEnabled() {
            return this.nativePaymentEnabled;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getPresentationMode() {
            return this.presentationMode;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getWritingEntry() {
            return this.writingEntry;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final boolean getWritingOnboardingSeen() {
            return this.writingOnboardingSeen;
        }

        @NotNull
        public final Input copy(boolean writing, @NotNull String uid, @NotNull String appVersion, @NotNull String language, boolean darkTheme, boolean nativePaymentEnabled, @NotNull String presentationMode, @NotNull String writingEntry, boolean writingOnboardingSeen, @NotNull String userGroupLabel, @NotNull String userGlobalLabel, @NotNull String installationTimestamp, @NotNull String system, @NotNull String container, boolean isVisible, @NotNull List<String> reportedExperiments, @Nullable Float safeAreaTop, boolean webOwnsTopInset) {
            Intrinsics.checkNotNullParameter(uid, "uid");
            Intrinsics.checkNotNullParameter(appVersion, FlashcardsHeaders.APP_VERSION);
            Intrinsics.checkNotNullParameter(language, "language");
            Intrinsics.checkNotNullParameter(presentationMode, "presentationMode");
            Intrinsics.checkNotNullParameter(writingEntry, "writingEntry");
            Intrinsics.checkNotNullParameter(userGroupLabel, "userGroupLabel");
            Intrinsics.checkNotNullParameter(userGlobalLabel, "userGlobalLabel");
            Intrinsics.checkNotNullParameter(installationTimestamp, "installationTimestamp");
            Intrinsics.checkNotNullParameter(system, "system");
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(reportedExperiments, "reportedExperiments");
            return new Input(writing, uid, appVersion, language, darkTheme, nativePaymentEnabled, presentationMode, writingEntry, writingOnboardingSeen, userGroupLabel, userGlobalLabel, installationTimestamp, system, container, isVisible, reportedExperiments, safeAreaTop, webOwnsTopInset);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Input)) {
                return false;
            }
            Input input = (Input) other;
            return this.writing == input.writing && Intrinsics.areEqual(this.uid, input.uid) && Intrinsics.areEqual(this.appVersion, input.appVersion) && Intrinsics.areEqual(this.language, input.language) && this.darkTheme == input.darkTheme && this.nativePaymentEnabled == input.nativePaymentEnabled && Intrinsics.areEqual(this.presentationMode, input.presentationMode) && Intrinsics.areEqual(this.writingEntry, input.writingEntry) && this.writingOnboardingSeen == input.writingOnboardingSeen && Intrinsics.areEqual(this.userGroupLabel, input.userGroupLabel) && Intrinsics.areEqual(this.userGlobalLabel, input.userGlobalLabel) && Intrinsics.areEqual(this.installationTimestamp, input.installationTimestamp) && Intrinsics.areEqual(this.system, input.system) && Intrinsics.areEqual(this.container, input.container) && this.isVisible == input.isVisible && Intrinsics.areEqual(this.reportedExperiments, input.reportedExperiments) && Intrinsics.areEqual(this.safeAreaTop, input.safeAreaTop) && this.webOwnsTopInset == input.webOwnsTopInset;
        }

        @NotNull
        public final String getAppVersion() {
            return this.appVersion;
        }

        @NotNull
        public final String getContainer() {
            return this.container;
        }

        public final boolean getDarkTheme() {
            return this.darkTheme;
        }

        @NotNull
        public final String getInstallationTimestamp() {
            return this.installationTimestamp;
        }

        @NotNull
        public final String getLanguage() {
            return this.language;
        }

        public final boolean getNativePaymentEnabled() {
            return this.nativePaymentEnabled;
        }

        @NotNull
        public final String getPresentationMode() {
            return this.presentationMode;
        }

        @NotNull
        public final List<String> getReportedExperiments() {
            return this.reportedExperiments;
        }

        @Nullable
        public final Float getSafeAreaTop() {
            return this.safeAreaTop;
        }

        @NotNull
        public final String getSystem() {
            return this.system;
        }

        @NotNull
        public final String getUid() {
            return this.uid;
        }

        @NotNull
        public final String getUserGlobalLabel() {
            return this.userGlobalLabel;
        }

        @NotNull
        public final String getUserGroupLabel() {
            return this.userGroupLabel;
        }

        public final boolean getWebOwnsTopInset() {
            return this.webOwnsTopInset;
        }

        public final boolean getWriting() {
            return this.writing;
        }

        @NotNull
        public final String getWritingEntry() {
            return this.writingEntry;
        }

        public final boolean getWritingOnboardingSeen() {
            return this.writingOnboardingSeen;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((((((((((((((((Boolean.hashCode(this.writing) * 31) + this.uid.hashCode()) * 31) + this.appVersion.hashCode()) * 31) + this.language.hashCode()) * 31) + Boolean.hashCode(this.darkTheme)) * 31) + Boolean.hashCode(this.nativePaymentEnabled)) * 31) + this.presentationMode.hashCode()) * 31) + this.writingEntry.hashCode()) * 31) + Boolean.hashCode(this.writingOnboardingSeen)) * 31) + this.userGroupLabel.hashCode()) * 31) + this.userGlobalLabel.hashCode()) * 31) + this.installationTimestamp.hashCode()) * 31) + this.system.hashCode()) * 31) + this.container.hashCode()) * 31) + Boolean.hashCode(this.isVisible)) * 31) + this.reportedExperiments.hashCode()) * 31;
            Float f = this.safeAreaTop;
            return ((iHashCode + (f == null ? 0 : f.hashCode())) * 31) + Boolean.hashCode(this.webOwnsTopInset);
        }

        public final boolean isVisible() {
            return this.isVisible;
        }

        @NotNull
        public String toString() {
            return "Input(writing=" + this.writing + ", uid=" + this.uid + ", appVersion=" + this.appVersion + ", language=" + this.language + ", darkTheme=" + this.darkTheme + ", nativePaymentEnabled=" + this.nativePaymentEnabled + ", presentationMode=" + this.presentationMode + ", writingEntry=" + this.writingEntry + ", writingOnboardingSeen=" + this.writingOnboardingSeen + ", userGroupLabel=" + this.userGroupLabel + ", userGlobalLabel=" + this.userGlobalLabel + ", installationTimestamp=" + this.installationTimestamp + ", system=" + this.system + ", container=" + this.container + ", isVisible=" + this.isVisible + ", reportedExperiments=" + this.reportedExperiments + ", safeAreaTop=" + this.safeAreaTop + ", webOwnsTopInset=" + this.webOwnsTopInset + ")";
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Input(boolean z, String str, String str2, String str3, boolean z2, boolean z3, String str4, String str5, boolean z4, String str6, String str7, String str8, String str9, String str10, boolean z5, List list, Float f, boolean z6, int i, DefaultConstructorMarker defaultConstructorMarker) {
            String str11;
            boolean z7;
            String str12 = (i & 4096) != 0 ? "Android" : str9;
            if ((i & 8192) != 0) {
                str11 = z ? "writing" : "mini_games";
            } else {
                str11 = str10;
            }
            boolean z8 = (i & 16384) != 0 ? true : z5;
            List listEmptyList = (32768 & i) != 0 ? CollectionsKt.emptyList() : list;
            Float f2 = (65536 & i) != 0 ? null : f;
            if ((i & 131072) != 0) {
                z7 = z && Intrinsics.areEqual(str4, "tab");
            } else {
                z7 = z6;
            }
            this(z, str, str2, str3, z2, z3, str4, str5, z4, str6, str7, str8, str12, str11, z8, listEmptyList, f2, z7);
        }
    }
}
