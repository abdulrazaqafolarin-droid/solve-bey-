package com.qonversion.android.sdk.dto.properties;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: QUserPropertyKey.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0017B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0018"}, d2 = {"Lcom/qonversion/android/sdk/dto/properties/QUserPropertyKey;", "", "userPropertyCode", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getUserPropertyCode", "()Ljava/lang/String;", "Email", "Name", "KochavaDeviceId", "AppsFlyerUserId", "AdjustAdId", "CustomUserId", "FacebookAttribution", "FirebaseAppInstanceId", "AppSetId", "AdvertisingId", "AppMetricaDeviceId", "AppMetricaUserProfileId", "PushWooshHwId", "PushWooshUserId", "TenjinAnalyticsInstallationId", "Custom", "Companion", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum QUserPropertyKey {
    Email("_q_email"),
    Name("_q_name"),
    KochavaDeviceId("_q_kochava_device_id"),
    AppsFlyerUserId("_q_appsflyer_user_id"),
    AdjustAdId("_q_adjust_adid"),
    CustomUserId("_q_custom_user_id"),
    FacebookAttribution("_q_fb_attribution"),
    FirebaseAppInstanceId("_q_firebase_instance_id"),
    AppSetId("_q_app_set_id"),
    AdvertisingId("_q_advertising_id"),
    AppMetricaDeviceId("_q_appmetrica_device_id"),
    AppMetricaUserProfileId("_q_appmetrica_user_profile_id"),
    PushWooshHwId("_q_pushwoosh_hwid"),
    PushWooshUserId("_q_pushwoosh_user_id"),
    TenjinAnalyticsInstallationId("_q_tenjin_aiid"),
    Custom("");


    @NotNull
    private final String userPropertyCode;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: QUserPropertyKey.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/qonversion/android/sdk/dto/properties/QUserPropertyKey$Companion;", "", "()V", "fromString", "Lcom/qonversion/android/sdk/dto/properties/QUserPropertyKey;", "key", "", "fromString$sdk_release", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nQUserPropertyKey.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QUserPropertyKey.kt\ncom/qonversion/android/sdk/dto/properties/QUserPropertyKey$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,26:1\n1#2:27\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0020  */
        /* JADX WARN: Code duplicated, block: B:14:? A[RETURN, SYNTHETIC] */
        @NotNull
        public final QUserPropertyKey fromString$sdk_release(@NotNull String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            for (QUserPropertyKey qUserPropertyKey : QUserPropertyKey.values()) {
                if (Intrinsics.areEqual(qUserPropertyKey.getUserPropertyCode(), key)) {
                    if (qUserPropertyKey == null) {
                        return QUserPropertyKey.Custom;
                    }
                    return qUserPropertyKey;
                }
            }
            qUserPropertyKey = null;
            if (qUserPropertyKey == null) {
                return QUserPropertyKey.Custom;
            }
            return qUserPropertyKey;
        }

        private Companion() {
        }
    }

    QUserPropertyKey(String str) {
        this.userPropertyCode = str;
    }

    @NotNull
    public static EnumEntries<QUserPropertyKey> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getUserPropertyCode() {
        return this.userPropertyCode;
    }
}
