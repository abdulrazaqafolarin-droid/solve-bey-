package io.cloudx.sdk.internal.tracker;

import android.content.Context;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import io.cloudx.sdk.internal.AdType;
import io.cloudx.sdk.internal.bid.BidRequestProvider;
import io.cloudx.sdk.internal.geo.GeoInfo;
import io.cloudx.sdk.internal.privacy.PrivacyService;
import io.cloudx.sdk.internal.util.UtilsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: PayloadBuilder.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003J\u001e\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003J\u001e\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003J\u001e\u0010\f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lio/cloudx/sdk/internal/tracker/PayloadBuilder;", "", "basePayload", "", "<init>", "(Ljava/lang/String;)V", "buildSdkInitPayload", "eventId", "buildErrorPayload", "errorMessage", "errorDetails", "buildCrashPayload", "buildMetricPayload", "metricName", "metricData", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PayloadBuilder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String PLACEHOLDER_EVENT_ID = "{eventId}";

    @NotNull
    private final String basePayload;

    /* JADX INFO: compiled from: PayloadBuilder.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jb\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0002\u0010\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lio/cloudx/sdk/internal/tracker/PayloadBuilder$Companion;", "", "<init>", "()V", "PLACEHOLDER_EVENT_ID", "", "create", "Lio/cloudx/sdk/internal/tracker/PayloadBuilder;", "context", "Landroid/content/Context;", "accountId", "appId", "appKey", JsonStorageKeyNames.SESSION_ID_KEY, "sessionMetricsTracker", "Lio/cloudx/sdk/internal/tracker/SessionMetricsTracker;", "trackingFieldResolver", "Lio/cloudx/sdk/internal/tracker/TrackingFieldResolver;", "geoInfo", "Lio/cloudx/sdk/internal/geo/GeoInfo;", "privacyService", "Lio/cloudx/sdk/internal/privacy/PrivacyService;", "pluginVersion", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/cloudx/sdk/internal/tracker/SessionMetricsTracker;Lio/cloudx/sdk/internal/tracker/TrackingFieldResolver;Lio/cloudx/sdk/internal/geo/GeoInfo;Lio/cloudx/sdk/internal/privacy/PrivacyService;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0017  */
        @Nullable
        public final Object create(@NotNull Context context, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull SessionMetricsTracker sessionMetricsTracker, @NotNull TrackingFieldResolver trackingFieldResolver, @NotNull GeoInfo geoInfo, @NotNull PrivacyService privacyService, @Nullable String str5, @NotNull Continuation<? super PayloadBuilder> continuation) {
            PayloadBuilder$Companion$create$1 payloadBuilder$Companion$create$1;
            TrackingFieldResolver trackingFieldResolver2;
            if (continuation instanceof PayloadBuilder$Companion$create$1) {
                payloadBuilder$Companion$create$1 = (PayloadBuilder$Companion$create$1) continuation;
                int i = payloadBuilder$Companion$create$1.label;
                if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                    payloadBuilder$Companion$create$1.label = i - IntCompanionObject.MIN_VALUE;
                } else {
                    payloadBuilder$Companion$create$1 = new PayloadBuilder$Companion$create$1(this, continuation);
                }
            } else {
                payloadBuilder$Companion$create$1 = new PayloadBuilder$Companion$create$1(this, continuation);
            }
            Object objCreateBidRequest = payloadBuilder$Companion$create$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = payloadBuilder$Companion$create$1.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(objCreateBidRequest);
                BidRequestProvider.Params params = new BidRequestProvider.Params("", AdType.Banner.Standard.INSTANCE, str, str3, str2, null, null, 96, null);
                BidRequestProvider bidRequestProvider = new BidRequestProvider(context, sessionMetricsTracker, MapsKt.emptyMap(), geoInfo, privacyService, str4, null, null, null, str5, 0, null, null, null, null, null, null, null, null, 523712, null);
                trackingFieldResolver2 = trackingFieldResolver;
                payloadBuilder$Companion$create$1.L$0 = trackingFieldResolver2;
                payloadBuilder$Companion$create$1.label = 1;
                objCreateBidRequest = bidRequestProvider.createBidRequest(params, PayloadBuilder.PLACEHOLDER_EVENT_ID, payloadBuilder$Companion$create$1);
                if (objCreateBidRequest == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                TrackingFieldResolver trackingFieldResolver3 = (TrackingFieldResolver) payloadBuilder$Companion$create$1.L$0;
                ResultKt.throwOnFailure(objCreateBidRequest);
                trackingFieldResolver2 = trackingFieldResolver3;
            }
            trackingFieldResolver2.setRequestData(PayloadBuilder.PLACEHOLDER_EVENT_ID, (JSONObject) objCreateBidRequest);
            return new PayloadBuilder(TrackingFieldResolver.buildPayload$default(trackingFieldResolver2, PayloadBuilder.PLACEHOLDER_EVENT_ID, null, 2, null), null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ PayloadBuilder(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    public final String buildCrashPayload(@NotNull String eventId, @NotNull String errorMessage, @NotNull String errorDetails) {
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(errorDetails, "errorDetails");
        return buildErrorPayload(eventId, errorMessage, errorDetails);
    }

    @NotNull
    public final String buildErrorPayload(@NotNull String eventId, @NotNull String errorMessage, @NotNull String errorDetails) {
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(errorDetails, "errorDetails");
        return StringsKt.replace$default(this.basePayload, PLACEHOLDER_EVENT_ID, eventId, false, 4, (Object) null) + ";" + UtilsKt.escapeSemicolons(errorMessage) + ";" + UtilsKt.escapeSemicolons(errorDetails);
    }

    @NotNull
    public final String buildMetricPayload(@NotNull String eventId, @NotNull String metricName, @NotNull String metricData) {
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        Intrinsics.checkNotNullParameter(metricData, "metricData");
        return StringsKt.replace$default(this.basePayload, PLACEHOLDER_EVENT_ID, eventId, false, 4, (Object) null) + ";" + UtilsKt.escapeSemicolons(metricName) + ";" + UtilsKt.escapeSemicolons(metricData);
    }

    @NotNull
    public final String buildSdkInitPayload(@NotNull String eventId) {
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        return StringsKt.replace$default(this.basePayload, PLACEHOLDER_EVENT_ID, eventId, false, 4, (Object) null);
    }

    private PayloadBuilder(String str) {
        this.basePayload = str;
    }
}
