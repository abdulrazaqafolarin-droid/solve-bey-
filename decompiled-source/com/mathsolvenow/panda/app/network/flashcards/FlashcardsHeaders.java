package com.mathsolvenow.panda.app.network.flashcards;

import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: FlashcardsHeaders.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005J\"\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005J\u0006\u0010\u0011\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mathsolvenow/panda/app/network/flashcards/FlashcardsHeaders;", "", "<init>", "()V", "AUTHORIZATION", "", "PLATFORM", "APP_VERSION", "ACCEPT_LANGUAGE", "TIMEZONE", "PLATFORM_ANDROID", "bearer", "idToken", "common", "", FlashcardsHeaders.APP_VERSION, "language", "timezoneId", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FlashcardsHeaders {

    @NotNull
    public static final String ACCEPT_LANGUAGE = "Accept-Language";

    @NotNull
    public static final String APP_VERSION = "appVersion";

    @NotNull
    public static final String AUTHORIZATION = "Authorization";

    @NotNull
    public static final FlashcardsHeaders INSTANCE = new FlashcardsHeaders();

    @NotNull
    public static final String PLATFORM = "solvely-platform";

    @NotNull
    public static final String PLATFORM_ANDROID = "android";

    @NotNull
    public static final String TIMEZONE = "Solvely-Timezone";

    @NotNull
    public final String bearer(@NotNull String idToken) {
        Intrinsics.checkNotNullParameter(idToken, "idToken");
        return "Bearer " + idToken;
    }

    @NotNull
    public final Map<String, String> common(@NotNull String appVersion, @NotNull String language) {
        Intrinsics.checkNotNullParameter(appVersion, APP_VERSION);
        Intrinsics.checkNotNullParameter(language, "language");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put(PLATFORM, "android");
        if (!StringsKt.isBlank(appVersion)) {
            mapCreateMapBuilder.put(APP_VERSION, appVersion);
        }
        if (!StringsKt.isBlank(language)) {
            mapCreateMapBuilder.put(ACCEPT_LANGUAGE, language);
        }
        return MapsKt.build(mapCreateMapBuilder);
    }

    @NotNull
    public final String timezoneId() {
        String id = TimeZone.getDefault().getID();
        Intrinsics.checkNotNullExpressionValue(id, "getID(...)");
        return id;
    }
}
