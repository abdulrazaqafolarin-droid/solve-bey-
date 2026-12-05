package io.cloudx.sdk.internal.tracker.crash;

import android.content.Context;
import android.content.SharedPreferences;
import io.cloudx.sdk.internal.tracker.EventTracker;
import io.cloudx.sdk.internal.tracker.EventType;
import io.cloudx.sdk.internal.tracker.PayloadBuilder;
import io.cloudx.sdk.internal.tracker.XorEncryption;
import io.cloudx.sdk.internal.util.UtilsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CrashTracker.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003J\u0006\u0010\u0010\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lio/cloudx/sdk/internal/tracker/crash/CrashTracker;", "", "accountId", "", "eventTracker", "Lio/cloudx/sdk/internal/tracker/EventTracker;", "payloadBuilder", "Lio/cloudx/sdk/internal/tracker/PayloadBuilder;", "prefs", "Landroid/content/SharedPreferences;", "<init>", "(Ljava/lang/String;Lio/cloudx/sdk/internal/tracker/EventTracker;Lio/cloudx/sdk/internal/tracker/PayloadBuilder;Landroid/content/SharedPreferences;)V", "cacheCrash", "", "errorMessage", "stackTrace", "sendPendingCrash", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CrashTracker {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String KEY_PENDING_CRASH = "pending_crash_v2";

    @NotNull
    private static final String PREFS_NAME = "cloudx_crash_store";

    @NotNull
    private final String accountId;

    @NotNull
    private final EventTracker eventTracker;

    @NotNull
    private final PayloadBuilder payloadBuilder;

    @NotNull
    private final SharedPreferences prefs;

    /* JADX INFO: compiled from: CrashTracker.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lio/cloudx/sdk/internal/tracker/crash/CrashTracker$Companion;", "", "<init>", "()V", "PREFS_NAME", "", "KEY_PENDING_CRASH", "create", "Lio/cloudx/sdk/internal/tracker/crash/CrashTracker;", "context", "Landroid/content/Context;", "accountId", "eventTracker", "Lio/cloudx/sdk/internal/tracker/EventTracker;", "payloadBuilder", "Lio/cloudx/sdk/internal/tracker/PayloadBuilder;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CrashTracker create(@NotNull Context context, @NotNull String accountId, @NotNull EventTracker eventTracker, @NotNull PayloadBuilder payloadBuilder) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(accountId, "accountId");
            Intrinsics.checkNotNullParameter(eventTracker, "eventTracker");
            Intrinsics.checkNotNullParameter(payloadBuilder, "payloadBuilder");
            SharedPreferences sharedPreferences = context.getSharedPreferences(CrashTracker.PREFS_NAME, 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            return new CrashTracker(accountId, eventTracker, payloadBuilder, sharedPreferences);
        }

        private Companion() {
        }
    }

    public CrashTracker(@NotNull String accountId, @NotNull EventTracker eventTracker, @NotNull PayloadBuilder payloadBuilder, @NotNull SharedPreferences prefs) {
        Intrinsics.checkNotNullParameter(accountId, "accountId");
        Intrinsics.checkNotNullParameter(eventTracker, "eventTracker");
        Intrinsics.checkNotNullParameter(payloadBuilder, "payloadBuilder");
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        this.accountId = accountId;
        this.eventTracker = eventTracker;
        this.payloadBuilder = payloadBuilder;
        this.prefs = prefs;
    }

    public final void cacheCrash(@NotNull String errorMessage, @NotNull String stackTrace) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(stackTrace, "stackTrace");
        this.prefs.edit().putString(KEY_PENDING_CRASH, this.payloadBuilder.buildCrashPayload(UtilsKt.randomUUID(), errorMessage, stackTrace)).commit();
    }

    public final void sendPendingCrash() {
        String string = this.prefs.getString(KEY_PENDING_CRASH, null);
        if (string == null) {
            return;
        }
        this.prefs.edit().remove(KEY_PENDING_CRASH).apply();
        XorEncryption xorEncryption = XorEncryption.INSTANCE;
        byte[] bArrGenerateXorSecret = xorEncryption.generateXorSecret(this.accountId);
        String strGenerateCampaignIdBase64 = xorEncryption.generateCampaignIdBase64(this.accountId);
        this.eventTracker.trackEventAsync(xorEncryption.encrypt(string, bArrGenerateXorSecret), strGenerateCampaignIdBase64, EventType.SDK_CRASH);
    }
}
