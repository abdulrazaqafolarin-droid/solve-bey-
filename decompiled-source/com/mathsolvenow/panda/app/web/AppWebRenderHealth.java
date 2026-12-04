package com.mathsolvenow.panda.app.web;

import android.content.pm.PackageInfo;
import android.os.Build;
import androidx.webkit.WebViewCompat;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.panda.analytics.ActiveDurationTracker;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.ui.appweb.AppWebPayload;
import com.mathsolvenow.web.page.WebPageMonitoring;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.net.URI;
import java.net.URLDecoder;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppWebRenderHealth.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u000b0\nJ\u001f\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/mathsolvenow/panda/app/web/AppWebRenderHealth;", "", "<init>", "()V", "monitoring", "Lcom/mathsolvenow/web/page/WebPageMonitoring;", "initialScene", "", TtmlNode.ATTR_TTS_ORIGIN, "trusted", "Lkotlin/Function1;", "", "scene", "fallback", "url", "scene$Solvely_v3_0_6_11_27_00_41_release", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppWebRenderHealth.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppWebRenderHealth.kt\ncom/mathsolvenow/panda/app/web/AppWebRenderHealth\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,56:1\n1193#2,2:57\n1267#2,2:59\n1270#2:62\n1#3:61\n*S KotlinDebug\n*F\n+ 1 AppWebRenderHealth.kt\ncom/mathsolvenow/panda/app/web/AppWebRenderHealth\n*L\n40#1:57,2\n40#1:59,2\n40#1:62\n*E\n"})
public final class AppWebRenderHealth {

    @NotNull
    public static final AppWebRenderHealth INSTANCE = new AppWebRenderHealth();

    public static final String e(String str, String str2) {
        return INSTANCE.scene$Solvely_v3_0_6_11_27_00_41_release(str, str2);
    }

    public static final long f(Ref.LongRef longRef, Ref.BooleanRef booleanRef, String str) {
        return longRef.element + (booleanRef.element ? ActiveDurationTracker.INSTANCE.activeDurationMs(str) : 0L);
    }

    public static final Unit g(Ref.BooleanRef booleanRef, String str, Ref.LongRef longRef, boolean z) {
        if (z != booleanRef.element) {
            if (z) {
                ActiveDurationTracker.INSTANCE.start(str);
            } else {
                longRef.element += ActiveDurationTracker.INSTANCE.stop(str);
            }
            booleanRef.element = z;
        }
        return Unit.INSTANCE;
    }

    public static final Unit h(String str, Map map) {
        Object obj;
        String str2;
        Intrinsics.checkNotNullParameter(str, "event");
        Intrinsics.checkNotNullParameter(map, "params");
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        Pair pair = TuplesKt.to("android_sdk", Integer.valueOf(Build.VERSION.SDK_INT));
        Pair pair2 = TuplesKt.to("manufacturer", Build.MANUFACTURER);
        Pair pair3 = TuplesKt.to("model", Build.MODEL);
        try {
            Result.Companion companion = Result.Companion;
            PackageInfo currentWebViewPackage = WebViewCompat.getCurrentWebViewPackage(KtxKt.getAppContext());
            if (currentWebViewPackage == null || (str2 = currentWebViewPackage.versionName) == null) {
                str2 = "unknown";
            }
            obj = Result.constructor-impl(str2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        firebaseLogger.logEvent(str, MapsKt.plus(map, MapsKt.mapOf(new Pair[]{pair, pair2, pair3, TuplesKt.to("webview_ver", Result.isFailure-impl(obj) ? "unknown" : obj)})));
        return Unit.INSTANCE;
    }

    @NotNull
    public final WebPageMonitoring monitoring(@NotNull final String initialScene, @NotNull String origin, @NotNull Function1<? super String, Boolean> trusted) {
        Intrinsics.checkNotNullParameter(initialScene, "initialScene");
        Intrinsics.checkNotNullParameter(origin, TtmlNode.ATTR_TTS_ORIGIN);
        Intrinsics.checkNotNullParameter(trusted, "trusted");
        final String str = "web_render:" + UUID.randomUUID();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.LongRef longRef = new Ref.LongRef();
        return new WebPageMonitoring(initialScene, origin, trusted, new Function1() { // from class: com.mathsolvenow.panda.app.web.d
            public final Object invoke(Object obj) {
                return AppWebRenderHealth.e(initialScene, (String) obj);
            }
        }, new Function0() { // from class: com.mathsolvenow.panda.app.web.e
            public final Object invoke() {
                return Long.valueOf(AppWebRenderHealth.f(longRef, booleanRef, str));
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.app.web.f
            public final Object invoke(Object obj) {
                return AppWebRenderHealth.g(booleanRef, str, longRef, ((Boolean) obj).booleanValue());
            }
        }, new Function2() { // from class: com.mathsolvenow.panda.app.web.g
            public final Object invoke(Object obj, Object obj2) {
                return AppWebRenderHealth.h((String) obj, (Map) obj2);
            }
        });
    }

    @NotNull
    public final String scene$Solvely_v3_0_6_11_27_00_41_release(@NotNull String fallback, @Nullable String url) {
        Object obj;
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        if (!SetsKt.setOf(new String[]{"ep", "study_set", "ep_flashcard", "ep_quiz"}).contains(fallback)) {
            return fallback;
        }
        String str = SetsKt.setOf(new String[]{"ep_flashcard", "ep_quiz"}).contains(fallback) ? "study_set" : fallback;
        try {
            Result.Companion companion = Result.Companion;
            if (url == null) {
                return fallback;
            }
            String rawQuery = new URI(url).getRawQuery();
            List listSplit$default = StringsKt.split$default(rawQuery == null ? "" : rawQuery, new char[]{'&'}, false, 0, 6, (Object) null);
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10)), 16));
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                List listSplit$default2 = StringsKt.split$default((String) it.next(), new char[]{'='}, false, 2, 2, (Object) null);
                Pair pair = TuplesKt.to(listSplit$default2.get(0), URLDecoder.decode((String) (1 < listSplit$default2.size() ? listSplit$default2.get(1) : ""), C.UTF8_NAME));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            obj = Result.constructor-impl(linkedHashMap);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Map mapEmptyMap = MapsKt.emptyMap();
        if (Result.isFailure-impl(obj)) {
            obj = mapEmptyMap;
        }
        Map map = (Map) obj;
        String str2 = (String) map.get(AppWebPayload.PRESENTATION_PAGE);
        String str3 = str2 != null ? str2 : "";
        if (!StringsKt.startsWith$default(str3, "quiz", false, 2, (Object) null) && !StringsKt.startsWith$default(str3, "flashcard", false, 2, (Object) null)) {
            String str4 = (String) map.get("tab");
            if (str4 == null) {
                String str5 = (String) map.get("entrance");
                if (str5 != null) {
                    str3 = str5;
                }
            } else {
                str3 = str4;
            }
        }
        if (Intrinsics.areEqual(str3, "quiz") || StringsKt.startsWith$default(str3, "quiz-", false, 2, (Object) null)) {
            return "ep_quiz";
        }
        return (Intrinsics.areEqual(str3, "flashcards") || StringsKt.startsWith$default(str3, "flashcard", false, 2, (Object) null)) ? "ep_flashcard" : str;
    }
}
