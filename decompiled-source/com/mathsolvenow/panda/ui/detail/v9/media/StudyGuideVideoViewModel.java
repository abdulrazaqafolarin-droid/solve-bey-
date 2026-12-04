package com.mathsolvenow.panda.ui.detail.v9.media;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.panda.analytics.ActiveDurationTracker;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.ui.appweb.AppWebSessions;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StudyGuideVideoViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u0000 *2\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0003J-\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00042\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\"\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00160\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\"\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010$\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010#R\u0016\u0010%\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010#R\u0016\u0010&\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010#R\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/media/StudyGuideVideoViewModel;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "<init>", "()V", "", "url", "rawPayload", "", "initialize", "(Ljava/lang/String;Ljava/lang/String;)Z", "validSession", "()Z", "event", "", "(Ljava/lang/String;)V", "reason", "finishSession", "onCleared", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, RewardPlus.NAME, "", "", "extra", "c", "(Ljava/lang/String;Ljava/util/Map;)V", "durationKey", "Ljava/lang/String;", "uid", "context", "Ljava/util/Map;", "", "expectedSeconds", "Ljava/lang/Integer;", "initialized", "Z", "started", "ended", "playing", "", "watchedMs", "J", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStudyGuideVideoViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudyGuideVideoViewModel.kt\ncom/mathsolvenow/panda/ui/detail/v9/media/StudyGuideVideoViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,101:1\n1#2:102\n1#2:113\n1617#3,9:103\n1869#3:112\n1870#3:114\n1626#3:115\n*S KotlinDebug\n*F\n+ 1 StudyGuideVideoViewModel.kt\ncom/mathsolvenow/panda/ui/detail/v9/media/StudyGuideVideoViewModel\n*L\n29#1:113\n29#1:103,9\n29#1:112\n29#1:114\n29#1:115\n*E\n"})
public final class StudyGuideVideoViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private Map<String, ? extends Object> context;

    @NotNull
    private final String durationKey = "ep_video:" + UUID.randomUUID();
    private boolean ended;

    @Nullable
    private Integer expectedSeconds;
    private boolean initialized;
    private boolean playing;
    private boolean started;

    @NotNull
    private final String uid;
    private long watchedMs;

    /* JADX INFO: compiled from: StudyGuideVideoViewModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/media/StudyGuideVideoViewModel$Companion;", "", "<init>", "()V", "isPlaybackPage", "", "url", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0064  */
        public final boolean isPlaybackPage(@NotNull String url) {
            Object obj;
            String host;
            Intrinsics.checkNotNullParameter(url, "url");
            try {
                Result.Companion companion = Result.Companion;
                URI uri = new URI(url);
                boolean z = true;
                if (!StringsKt.equals(uri.getScheme(), "https", true) || (host = uri.getHost()) == null || StringsKt.isBlank(host) || uri.getRawUserInfo() != null) {
                    z = false;
                } else {
                    Set of = SetsKt.setOf(new String[]{"mp4", "m3u8", "mov", "webm"});
                    String path = uri.getPath();
                    if (path == null) {
                        path = "";
                    }
                    String lowerCase = StringsKt.substringAfterLast$default(path, '.', (String) null, 2, (Object) null).toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (of.contains(lowerCase)) {
                        z = false;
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

        public Companion() {
        }
    }

    public StudyGuideVideoViewModel() {
        String strCurrentUid = AppWebSessions.INSTANCE.currentUid();
        this.uid = strCurrentUid == null ? "" : strCurrentUid;
        this.context = MapsKt.emptyMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void d(StudyGuideVideoViewModel studyGuideVideoViewModel, String str, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = MapsKt.emptyMap();
        }
        studyGuideVideoViewModel.c(str, map);
    }

    public static /* synthetic */ void finishSession$default(StudyGuideVideoViewModel studyGuideVideoViewModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "closed";
        }
        studyGuideVideoViewModel.finishSession(str);
    }

    public final void b() {
        if (this.playing) {
            this.watchedMs += ActiveDurationTracker.INSTANCE.stop(this.durationKey);
            this.playing = false;
        }
    }

    public final void c(String name, Map<String, ? extends Object> extra) {
        FirebaseLogger.INSTANCE.logEvent(name, MapsKt.plus(this.context, extra));
    }

    public final void e() {
        if (this.ended) {
            this.started = false;
            this.ended = false;
            this.watchedMs = 0L;
        }
        if (!this.started) {
            this.started = true;
            d(this, FirebaseEvent.video_start, null, 2, null);
        }
        if (this.playing) {
            return;
        }
        this.playing = true;
        ActiveDurationTracker.INSTANCE.start(this.durationKey);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void event(@NotNull String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.initialized && validSession()) {
            switch (event.hashCode()) {
                case -1888605810:
                    if (event.equals("playStart")) {
                        e();
                        break;
                    }
                    break;
                case -1802491905:
                    if (event.equals("playOrPause")) {
                        boolean z = this.playing;
                        String str = z ? CampaignEx.JSON_NATIVE_VIDEO_PAUSE : "play";
                        if (z) {
                            b();
                        } else {
                            e();
                        }
                        c(FirebaseEvent.video_pause_and_play, MapsKt.mapOf(TuplesKt.to("playback_action", str)));
                        break;
                    }
                    break;
                case -493598457:
                    if (event.equals("playEnd") && !this.ended) {
                        e();
                        finishSession("completed");
                    }
                    break;
                case 34977743:
                    if (event.equals("playSeekBackward")) {
                        d(this, FirebaseEvent.video_seek_backward, null, 2, null);
                        break;
                    }
                    break;
                case 1540720699:
                    if (event.equals("playReplay")) {
                        e();
                        d(this, FirebaseEvent.video_replay, null, 2, null);
                        break;
                    }
                    break;
                case 1749383513:
                    if (event.equals("playSeekForward")) {
                        d(this, FirebaseEvent.video_seek_forward, null, 2, null);
                        break;
                    }
                    break;
            }
        }
    }

    public final void finishSession(@NotNull String reason) {
        Map mapEmptyMap;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!this.started || this.ended) {
            return;
        }
        b();
        this.ended = true;
        int iMin = (int) (this.watchedMs / ((long) 1000));
        Integer num = this.expectedSeconds;
        if (num != null) {
            int iIntValue = num.intValue();
            iMin = Intrinsics.areEqual(reason, "completed") ? iIntValue : Math.min(iIntValue, iMin);
        }
        Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("end_reason", reason), TuplesKt.to("watched_duration", Integer.valueOf(iMin))});
        Integer num2 = this.expectedSeconds;
        if (num2 == null || (mapEmptyMap = MapsKt.mapOf(TuplesKt.to("video_duration", Integer.valueOf(num2.intValue())))) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        c(FirebaseEvent.video_end, MapsKt.plus(mapMapOf, mapEmptyMap));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0063  */
    /* JADX WARN: Code duplicated, block: B:47:0x00af  */
    public final boolean initialize(@NotNull String url, @NotNull String rawPayload) {
        Object obj;
        JsonObject asJsonObject;
        Object obj2;
        Pair pair;
        JsonElement jsonElement;
        String asString;
        String strTake;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(rawPayload, "rawPayload");
        if (this.initialized) {
            return validSession();
        }
        if (!INSTANCE.isPlaybackPage(url) || !validSession()) {
            return false;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(JsonParser.parseString(rawPayload).getAsJsonObject());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Integer num = null;
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        JsonObject jsonObject = (JsonObject) obj;
        if (jsonObject == null) {
            return false;
        }
        JsonElement jsonElement2 = jsonObject.get("analyticsParams");
        if (jsonElement2 == null) {
            asJsonObject = null;
        } else {
            if (!jsonElement2.isJsonObject()) {
                jsonElement2 = null;
            }
            if (jsonElement2 != null) {
                asJsonObject = jsonElement2.getAsJsonObject();
            } else {
                asJsonObject = null;
            }
        }
        List<String> listListOf = CollectionsKt.listOf(new String[]{"package_id", "plan_id", "topic_id"});
        ArrayList arrayList = new ArrayList();
        for (String str : listListOf) {
            if (asJsonObject == null || (jsonElement = asJsonObject.get(str)) == null) {
                pair = null;
            } else {
                if (!jsonElement.isJsonPrimitive()) {
                    jsonElement = null;
                }
                if (jsonElement == null || (asString = jsonElement.getAsString()) == null || (strTake = StringsKt.take(asString, 100)) == null) {
                    pair = null;
                } else {
                    pair = TuplesKt.to(str, strTake);
                }
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        this.context = MapsKt.plus(MapsKt.toMap(arrayList), TuplesKt.to("source", "study_guide"));
        try {
            Result.Companion companion3 = Result.Companion;
            obj2 = Result.constructor-impl(Integer.valueOf(jsonObject.get("durationSeconds").getAsInt()));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        Integer num2 = (Integer) obj2;
        if (num2 != null && num2.intValue() > 0) {
            num = num2;
        }
        this.expectedSeconds = num;
        this.initialized = true;
        return true;
    }

    public void onCleared() {
        ActiveDurationTracker.INSTANCE.cancel(this.durationKey);
        super.onCleared();
    }

    public final boolean validSession() {
        return AppWebSessions.INSTANCE.isCurrentUser(this.uid);
    }
}
