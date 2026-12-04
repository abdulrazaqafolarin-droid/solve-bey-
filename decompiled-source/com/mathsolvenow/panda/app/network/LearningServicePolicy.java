package com.mathsolvenow.panda.app.network;

import com.mathsolvenow.panda.app.network.flashcards.FlashcardsHeaders;
import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: LearningServicePolicy.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ9\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\u0014\u0010\u001f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0017¨\u0006 "}, d2 = {"Lcom/mathsolvenow/panda/app/network/LearningServicePolicy;", "", "", "solvingBase", "cardsBase", "noteEnv", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lokhttp3/HttpUrl;", "url", "", "matches", "(Lokhttp3/HttpUrl;)Z", "flashcards", "uid", "version", "language", "", "headers", "(Lokhttp3/HttpUrl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;)Z", "Ljava/lang/String;", "Lokhttp3/HttpUrl;", V9EventType.ContentSection.SOLVING, "c", "cards", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "notes", "e", "notePrefix", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LearningServicePolicy {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String noteEnv;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final HttpUrl solving;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final HttpUrl cards;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final HttpUrl notes;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String notePrefix;

    public LearningServicePolicy(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "solvingBase");
        Intrinsics.checkNotNullParameter(str2, "cardsBase");
        Intrinsics.checkNotNullParameter(str3, "noteEnv");
        this.noteEnv = str3;
        HttpUrl.Companion companion = HttpUrl.Companion;
        this.solving = companion.get(str);
        this.cards = companion.get(str2);
        this.notes = companion.get("https://us-central1-solvely-a3b82.cloudfunctions.net/");
        this.notePrefix = Intrinsics.areEqual(str3, "test") ? "/aiNoteTest-" : "/aiNote-";
    }

    public final boolean a(HttpUrl url) {
        return b(url, this.notes) && StringsKt.startsWith$default(url.encodedPath(), this.notePrefix, false, 2, (Object) null) && url.encodedPath().length() > this.notePrefix.length();
    }

    public final boolean b(HttpUrl a, HttpUrl b) {
        return Intrinsics.areEqual(a.scheme(), b.scheme()) && Intrinsics.areEqual(a.host(), b.host()) && a.port() == b.port();
    }

    public final boolean flashcards(@NotNull HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return b(url, this.cards);
    }

    @NotNull
    public final Map<String, String> headers(@NotNull HttpUrl url, @NotNull String uid, @NotNull String version, @NotNull String language) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(language, "language");
        if (flashcards(url)) {
            return FlashcardsHeaders.INSTANCE.common(version, language);
        }
        if (a(url)) {
            return MapsKt.mapOf(new Pair[]{TuplesKt.to("solvely-note-platform", "Android"), TuplesKt.to("solvely-note-env", this.noteEnv)});
        }
        return matches(url) ? MapsKt.mapOf(new Pair[]{TuplesKt.to("x-solvely-app-version", version), TuplesKt.to("x-solvely-device-id", uid), TuplesKt.to("x-solvely-language", language), TuplesKt.to("x-solvely-platform", "android"), TuplesKt.to("x-solvely-user-group-label", V9HeaderInterceptorKt.USER_GROUP_LABEL), TuplesKt.to("x-solvely-user-global-label", V9HeaderInterceptorKt.USER_GLOBAL_LABEL), TuplesKt.to("x-solvely-request-id", UUID.randomUUID().toString()), TuplesKt.to("x-solvely-request-time", String.valueOf(System.currentTimeMillis()))}) : MapsKt.emptyMap();
    }

    public final boolean matches(@NotNull HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (!flashcards(url) && !a(url)) {
            if (!b(url, this.solving)) {
                return false;
            }
            if (!Intrinsics.areEqual(url.encodedPath(), "/solveNowServer") && !StringsKt.startsWith$default(url.encodedPath(), "/solveNowServer/", false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }
}
