package com.mathsolvenow.panda.ui.studyset;

import com.mbridge.msdk.MBridgeConstans;
import java.net.URI;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StudySetNetworkPolicy.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\tJ\u001f\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010R&\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetNetworkPolicy;", "", "<init>", "()V", "", "method", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "", "allowed", "(Ljava/lang/String;Ljava/lang/String;)Z", "requiresMembership", "", "contentGenerationDeckId", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Long;", "url", "uploadUrl", "(Ljava/lang/String;)Z", "", "", "a", "Ljava/util/Map;", "routes", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStudySetNetworkPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetNetworkPolicy.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetNetworkPolicy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,53:1\n1761#2,3:54\n1#3:57\n*S KotlinDebug\n*F\n+ 1 StudySetNetworkPolicy.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetNetworkPolicy\n*L\n19#1:54,3\n*E\n"})
public final class StudySetNetworkPolicy {

    @NotNull
    public static final StudySetNetworkPolicy INSTANCE = new StudySetNetworkPolicy();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Map<String, List<String>> routes = MapsKt.mapOf(new Pair[]{TuplesKt.to("GET", CollectionsKt.listOf(new String[]{"v8/decks/list", "v6/decks/[0-9]+", "v2/cards", "v1/resources/extensions", "v4/quizzes/[0-9]+/list", "v1/decks/[0-9]+/allowed/quiz", "v5/quizzes/[0-9]+", "v1/podcasts"})), TuplesKt.to("POST", CollectionsKt.listOf(new String[]{"v5/decks", "v1/upload/batch-presigned-url", "v1/resources/retry", "v4/decks/save-to-me", "v1/decks/[0-9]+/study-guide", "v1/decks/[0-9]+/generate-content", "v5/quizzes", "v2/decks/share/short-link"})), TuplesKt.to("PUT", CollectionsKt.listOf(new String[]{"v1/decks", "v4/quizzes", "v4/decks/[0-9]+/share"})), TuplesKt.to("PATCH", CollectionsKt.listOf(new String[]{"v1/cards/[0-9]+/status", "v1/decks/[0-9]+/tag"})), TuplesKt.to("DELETE", CollectionsKt.listOf(new String[]{"v1/decks/[0-9]+", "v1/quizzes/[0-9]+", "v1/exam-predictions/pub/[0-9]+"}))});

    public final boolean allowed(@NotNull String method, @NotNull String path) {
        Object obj;
        List<String> list;
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(path, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        try {
            Result.Companion companion = Result.Companion;
            URI uri = new URI(path);
            boolean z = false;
            if (path.length() <= 8192 && !uri.isAbsolute() && uri.getRawAuthority() == null && uri.getRawFragment() == null && Intrinsics.areEqual(uri.getRawPath(), uri.normalize().getRawPath())) {
                String rawPath = uri.getRawPath();
                Intrinsics.checkNotNullExpressionValue(rawPath, "getRawPath(...)");
                if (!StringsKt.contains$default(rawPath, '%', false, 2, (Object) null) && (list = routes.get(method)) != null) {
                    List<String> list2 = list;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            Regex regex = new Regex("/" + ((String) it.next()));
                            String rawPath2 = uri.getRawPath();
                            Intrinsics.checkNotNullExpressionValue(rawPath2, "getRawPath(...)");
                            if (regex.matches(rawPath2)) {
                                z = true;
                                break;
                            }
                        }
                    }
                }
            }
            obj = Result.constructor-impl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.isFailure-impl(obj)) {
            obj = bool;
        }
        return ((Boolean) obj).booleanValue();
    }

    @Nullable
    public final Long contentGenerationDeckId(@NotNull String method, @NotNull String path) {
        MatchResult matchResultMatchEntire;
        List groupValues;
        String str;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(path, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        if (!Intrinsics.areEqual(method, "POST") || (matchResultMatchEntire = new Regex("/v1/decks/([0-9]{1,15})/generate-content").matchEntire(StringsKt.substringBefore$default(path, '?', (String) null, 2, (Object) null))) == null || (groupValues = matchResultMatchEntire.getGroupValues()) == null || (str = (String) CollectionsKt.getOrNull(groupValues, 1)) == null || (longOrNull = StringsKt.toLongOrNull(str)) == null || longOrNull.longValue() <= 0) {
            return null;
        }
        return longOrNull;
    }

    public final boolean requiresMembership(@NotNull String method, @NotNull String path) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(path, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        return Intrinsics.areEqual(method, "POST") && new Regex("/v1/decks/[0-9]+/generate-content").matches(StringsKt.substringBefore$default(path, '?', (String) null, 2, (Object) null));
    }

    public final boolean uploadUrl(@NotNull String url) {
        Object obj;
        String host;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Result.Companion companion = Result.Companion;
            URI uri = new URI(url);
            boolean z = false;
            if (Intrinsics.areEqual(uri.getScheme(), "https") && SetsKt.setOf(new Integer[]{-1, 443}).contains(Integer.valueOf(uri.getPort())) && uri.getUserInfo() == null && uri.getFragment() == null && (host = uri.getHost()) != null && !StringsKt.isBlank(host)) {
                String host2 = uri.getHost();
                Intrinsics.checkNotNullExpressionValue(host2, "getHost(...)");
                if (!new Regex("[0-9.]+").matches(host2)) {
                    String host3 = uri.getHost();
                    Intrinsics.checkNotNullExpressionValue(host3, "getHost(...)");
                    if (StringsKt.endsWith$default(host3, ".amazonaws.com", false, 2, (Object) null) || Intrinsics.areEqual(uri.getHost(), "storage.googleapis.com")) {
                        z = true;
                    } else {
                        String host4 = uri.getHost();
                        Intrinsics.checkNotNullExpressionValue(host4, "getHost(...)");
                        if (StringsKt.endsWith$default(host4, ".solvely.ai", false, 2, (Object) null)) {
                            z = true;
                        }
                    }
                }
            }
            obj = Result.constructor-impl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.isFailure-impl(obj)) {
            obj = bool;
        }
        return ((Boolean) obj).booleanValue();
    }
}
