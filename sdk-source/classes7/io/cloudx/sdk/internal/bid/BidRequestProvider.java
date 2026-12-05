package io.cloudx.sdk.internal.bid;

import android.content.Context;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.ads.gmascar.utils.ScarConstants;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import com.vungle.ads.internal.protos.Sdk;
import io.cloudx.sdk.CloudXAdFormat;
import io.cloudx.sdk.adapter.CloudXAdViewSize;
import io.cloudx.sdk.adapter.CloudXAdapterBidRequestExtrasProvider;
import io.cloudx.sdk.internal.AdNetwork;
import io.cloudx.sdk.internal.AdType;
import io.cloudx.sdk.internal.AdTypeKt;
import io.cloudx.sdk.internal.advertisingid.AdvertisingIdData;
import io.cloudx.sdk.internal.advertisingid.AdvertisingIdProvider;
import io.cloudx.sdk.internal.appinfo.AppInfo;
import io.cloudx.sdk.internal.appinfo.AppInfoProvider;
import io.cloudx.sdk.internal.connectioninfo.ConnectionInfo;
import io.cloudx.sdk.internal.connectioninfo.ConnectionInfoKt;
import io.cloudx.sdk.internal.connectioninfo.ConnectionInfoProvider;
import io.cloudx.sdk.internal.connectioninfo.ConnectionType;
import io.cloudx.sdk.internal.deviceinfo.AndroidIdProvider;
import io.cloudx.sdk.internal.deviceinfo.DeviceInfo;
import io.cloudx.sdk.internal.deviceinfo.DeviceInfoKt;
import io.cloudx.sdk.internal.deviceinfo.DeviceInfoProvider;
import io.cloudx.sdk.internal.geo.GeoInfo;
import io.cloudx.sdk.internal.httpclient.UserAgentProvider;
import io.cloudx.sdk.internal.privacy.LocationSharingState;
import io.cloudx.sdk.internal.privacy.PrivacyService;
import io.cloudx.sdk.internal.screen.ScreenInfo;
import io.cloudx.sdk.internal.screen.ScreenInfoProvider;
import io.cloudx.sdk.internal.state.InstallIdProvider;
import io.cloudx.sdk.internal.state.SdkKeyValueState;
import io.cloudx.sdk.internal.telemetry.MetricsTelemetryTracker;
import io.cloudx.sdk.internal.tracker.SessionMetrics;
import io.cloudx.sdk.internal.tracker.SessionMetricsTracker;
import io.cloudx.sdk.internal.tracker.metrics.MetricsTracking;
import io.cloudx.sdk.internal.util.UtilsKt;
import java.util.Date;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: BidRequestProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b(\b\u0000\u0018\u00002\u00020\u0001:\u0001TBË\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e\u0012\b\b\u0002\u0010!\u001a\u00020 \u0012\b\b\u0002\u0010#\u001a\u00020\"\u0012\b\b\u0002\u0010%\u001a\u00020$\u0012\b\b\u0002\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J \u0010.\u001a\u00020-2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\u0014\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010;R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010;R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010S¨\u0006U"}, d2 = {"Lio/cloudx/sdk/internal/bid/BidRequestProvider;", "", "Landroid/content/Context;", "context", "Lio/cloudx/sdk/internal/tracker/SessionMetricsTracker;", "sessionMetricsTracker", "", "Lio/cloudx/sdk/internal/AdNetwork;", "Lio/cloudx/sdk/adapter/CloudXAdapterBidRequestExtrasProvider;", "adapterBidRequestExtrasProviders", "Lio/cloudx/sdk/internal/geo/GeoInfo;", "geoInfo", "Lio/cloudx/sdk/internal/privacy/PrivacyService;", "privacyService", "", JsonStorageKeyNames.SESSION_ID_KEY, "Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracking;", "metricsTracker", "Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;", "metricsTelemetryTracker", "sdkVersion", "pluginVersion", "", "testMode", "Lio/cloudx/sdk/internal/appinfo/AppInfoProvider;", "appInfoProvider", "Lio/cloudx/sdk/internal/deviceinfo/DeviceInfoProvider;", "deviceInfoProvider", "Lio/cloudx/sdk/internal/screen/ScreenInfoProvider;", "screenInfoProvider", "Lio/cloudx/sdk/internal/connectioninfo/ConnectionInfoProvider;", "connectionInfoProvider", "Lio/cloudx/sdk/internal/httpclient/UserAgentProvider;", "userAgentProvider", "Lio/cloudx/sdk/internal/advertisingid/AdvertisingIdProvider;", "advertisingIdProvider", "Lio/cloudx/sdk/internal/state/InstallIdProvider;", "installIdProvider", "Lio/cloudx/sdk/internal/deviceinfo/AndroidIdProvider;", "androidIdProvider", "<init>", "(Landroid/content/Context;Lio/cloudx/sdk/internal/tracker/SessionMetricsTracker;Ljava/util/Map;Lio/cloudx/sdk/internal/geo/GeoInfo;Lio/cloudx/sdk/internal/privacy/PrivacyService;Ljava/lang/String;Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracking;Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;Ljava/lang/String;Ljava/lang/String;ILio/cloudx/sdk/internal/appinfo/AppInfoProvider;Lio/cloudx/sdk/internal/deviceinfo/DeviceInfoProvider;Lio/cloudx/sdk/internal/screen/ScreenInfoProvider;Lio/cloudx/sdk/internal/connectioninfo/ConnectionInfoProvider;Lio/cloudx/sdk/internal/httpclient/UserAgentProvider;Lio/cloudx/sdk/internal/advertisingid/AdvertisingIdProvider;Lio/cloudx/sdk/internal/state/InstallIdProvider;Lio/cloudx/sdk/internal/deviceinfo/AndroidIdProvider;)V", "Lio/cloudx/sdk/internal/bid/BidRequestProvider$Params;", "params", "auctionId", "Lorg/json/JSONObject;", "createBidRequest", "(Lio/cloudx/sdk/internal/bid/BidRequestProvider$Params;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroid/content/Context;", "b", "Lio/cloudx/sdk/internal/tracker/SessionMetricsTracker;", "c", "Ljava/util/Map;", "d", "Lio/cloudx/sdk/internal/geo/GeoInfo;", "e", "Lio/cloudx/sdk/internal/privacy/PrivacyService;", "f", "Ljava/lang/String;", "g", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracking;", "h", "Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;", "i", "j", "k", "I", "l", "Lio/cloudx/sdk/internal/appinfo/AppInfoProvider;", "m", "Lio/cloudx/sdk/internal/deviceinfo/DeviceInfoProvider;", "n", "Lio/cloudx/sdk/internal/screen/ScreenInfoProvider;", "o", "Lio/cloudx/sdk/internal/connectioninfo/ConnectionInfoProvider;", "p", "Lio/cloudx/sdk/internal/httpclient/UserAgentProvider;", "q", "Lio/cloudx/sdk/internal/advertisingid/AdvertisingIdProvider;", "r", "Lio/cloudx/sdk/internal/state/InstallIdProvider;", "s", "Lio/cloudx/sdk/internal/deviceinfo/AndroidIdProvider;", "Params", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BidRequestProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final SessionMetricsTracker sessionMetricsTracker;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Map<AdNetwork, CloudXAdapterBidRequestExtrasProvider> adapterBidRequestExtrasProviders;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final GeoInfo geoInfo;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final PrivacyService privacyService;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String sessionId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public final MetricsTracking metricsTracker;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public final MetricsTelemetryTracker metricsTelemetryTracker;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String sdkVersion;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public final String pluginVersion;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final int testMode;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final AppInfoProvider appInfoProvider;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final DeviceInfoProvider deviceInfoProvider;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final ScreenInfoProvider screenInfoProvider;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final ConnectionInfoProvider connectionInfoProvider;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final UserAgentProvider userAgentProvider;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final AdvertisingIdProvider advertisingIdProvider;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final InstallIdProvider installIdProvider;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final AndroidIdProvider androidIdProvider;

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.bid.BidRequestProvider$createBidRequest$2, reason: invalid class name */
    /* JADX INFO: compiled from: BidRequestProvider.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lorg/json/JSONObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.bid.BidRequestProvider$createBidRequest$2", f = "BidRequestProvider.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 3, 3, 3}, l = {112, Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE, 254, 288}, m = "invokeSuspend", n = {"sessionMetrics", "pubBidRequestExtrasJson", "$this$invokeSuspend_u24lambda_u2425", "deviceInfo", "$this$invokeSuspend_u24lambda_u2425_u24lambda_u248", "piiRemove", "sessionMetrics", "pubBidRequestExtrasJson", "$this$invokeSuspend_u24lambda_u2425", "deviceInfo", "piiRemove", "piiRemove", "requestJson", "hashedUserId", "$this$invokeSuspend_u24lambda_u2432"}, s = {"L$0", "L$1", "L$5", "L$6", "L$8", "Z$0", "L$0", "L$1", "L$5", "L$6", "Z$0", "Z$0", "L$0", "L$1", "L$3"})
    @SourceDebugExtension({"SMAP\nBidRequestProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BidRequestProvider.kt\nio/cloudx/sdk/internal/bid/BidRequestProvider$createBidRequest$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,697:1\n1#2:698\n216#3,2:699\n216#3,2:701\n216#3,2:703\n*S KotlinDebug\n*F\n+ 1 BidRequestProvider.kt\nio/cloudx/sdk/internal/bid/BidRequestProvider$createBidRequest$2\n*L\n172#1:699,2\n269#1:701,2\n278#1:703,2\n*E\n"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JSONObject>, Object> {
        final /* synthetic */ String $auctionId;
        final /* synthetic */ Params $params;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Params params, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$params = params;
            this.$auctionId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BidRequestProvider.this.new AnonymousClass2(this.$params, this.$auctionId, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x05f2  */
        /* JADX WARN: Code duplicated, block: B:103:0x0614 A[LOOP:1: B:101:0x060e->B:103:0x0614, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:106:0x0631 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:112:0x066c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:113:0x066d  */
        /* JADX WARN: Code duplicated, block: B:27:0x02a7  */
        /* JADX WARN: Code duplicated, block: B:28:0x02ae  */
        /* JADX WARN: Code duplicated, block: B:31:0x0339  */
        /* JADX WARN: Code duplicated, block: B:32:0x033c  */
        /* JADX WARN: Code duplicated, block: B:41:0x0369  */
        /* JADX WARN: Code duplicated, block: B:51:0x03cb A[LOOP:2: B:49:0x03c5->B:51:0x03cb, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:61:0x0454  */
        /* JADX WARN: Code duplicated, block: B:64:0x0461  */
        /* JADX WARN: Code duplicated, block: B:66:0x0469  */
        /* JADX WARN: Code duplicated, block: B:67:0x048a  */
        /* JADX WARN: Code duplicated, block: B:74:0x04ad  */
        /* JADX WARN: Code duplicated, block: B:76:0x04b3 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:77:0x04b5  */
        /* JADX WARN: Code duplicated, block: B:78:0x04b9  */
        /* JADX WARN: Code duplicated, block: B:81:0x04f8  */
        /* JADX WARN: Code duplicated, block: B:84:0x0544  */
        /* JADX WARN: Code duplicated, block: B:87:0x0585 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:88:0x0586  */
        /* JADX WARN: Code duplicated, block: B:91:0x05b0  */
        /* JADX WARN: Code duplicated, block: B:96:0x05d1 A[LOOP:0: B:94:0x05cb->B:96:0x05d1, LOOP_END] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.Object, org.json.JSONArray] */
        /* JADX WARN: Type inference failed for: r10v1 */
        /* JADX WARN: Type inference failed for: r10v12 */
        /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Object, org.json.JSONObject] */
        /* JADX WARN: Type inference failed for: r10v8 */
        /* JADX WARN: Type inference failed for: r10v9 */
        /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r11v11 */
        /* JADX WARN: Type inference failed for: r11v17 */
        /* JADX WARN: Type inference failed for: r11v18 */
        /* JADX WARN: Type inference failed for: r11v19 */
        /* JADX WARN: Type inference failed for: r11v20 */
        /* JADX WARN: Type inference failed for: r11v21 */
        /* JADX WARN: Type inference failed for: r11v7 */
        /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.Object, org.json.JSONObject] */
        /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.Object, org.json.JSONObject] */
        /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, org.json.JSONObject] */
        /* JADX WARN: Type inference failed for: r2v42 */
        /* JADX WARN: Type inference failed for: r2v49 */
        /* JADX WARN: Type inference failed for: r2v8, types: [org.json.JSONObject] */
        /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object, org.json.JSONObject] */
        /* JADX WARN: Type inference failed for: r4v4 */
        /* JADX WARN: Type inference failed for: r4v42 */
        /* JADX WARN: Type inference failed for: r4v43 */
        /* JADX WARN: Type inference failed for: r4v5, types: [org.json.JSONObject] */
        /* JADX WARN: Type inference failed for: r5v13 */
        /* JADX WARN: Type inference failed for: r5v14, types: [org.json.JSONObject] */
        /* JADX WARN: Type inference failed for: r5v29 */
        /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, org.json.JSONObject] */
        /* JADX WARN: Type inference failed for: r6v13 */
        /* JADX WARN: Type inference failed for: r6v18 */
        /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            BidRequestProvider bidRequestProvider;
            Object appInfo;
            Object obj2;
            DeviceInfo deviceInfo;
            JSONObject jSONObject;
            String str;
            Params params;
            boolean z;
            JSONObject jSONObject2;
            SessionMetrics sessionMetrics;
            ?? r10;
            ?? r6;
            ?? r4;
            ?? r2;
            Params params2;
            DeviceInfo deviceInfo2;
            Object advertisingId;
            boolean z2;
            ?? r11;
            JSONObject jSONObject3;
            ?? r12;
            AdvertisingIdData advertisingIdData;
            ScreenInfo screenInfo;
            JSONObject jSONObject4;
            ConnectionInfo connectionInfo;
            ConnectionType type;
            String advertisingId2;
            JSONObject jSONObject5;
            ?? jSONObject6;
            AdType adType;
            boolean z3;
            boolean z4;
            boolean z5;
            int i;
            int i2;
            Pair pair;
            int i3;
            JSONArray jSONArray;
            JSONObject jSONObject7;
            JSONObject jSONObject8;
            JSONObject jSONObject9;
            String str2;
            AnonymousClass2 anonymousClass2;
            boolean z6;
            String str3;
            Object objPutBidRequestAdapterExtras;
            Object obj3;
            String str4;
            JSONObject jSONObject10;
            JSONObject jSONObject11;
            ?? r5;
            boolean z7;
            String str5;
            ?? r13;
            Map map;
            Map map2;
            String hashedUserId;
            JSONArray jSONArrayC;
            JSONObject jSONObject12;
            String str6;
            Object appInfo2;
            JSONObject jSONObject13;
            String str7;
            String str8;
            JSONObject jSONObject14;
            JSONObject jSONObject15;
            JSONObject jSONObject16;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i4 = this.label;
            String str9 = "prebid";
            String str10 = "app";
            String str11 = "source";
            if (i4 != 0) {
                if (i4 == 1) {
                    boolean z8 = this.Z$0;
                    JSONObject jSONObject17 = (JSONObject) this.L$10;
                    str = (String) this.L$9;
                    JSONObject jSONObject18 = (JSONObject) this.L$8;
                    JSONObject jSONObject19 = (JSONObject) this.L$7;
                    DeviceInfo deviceInfo3 = (DeviceInfo) this.L$6;
                    JSONObject jSONObject20 = (JSONObject) this.L$5;
                    Params params3 = (Params) this.L$4;
                    BidRequestProvider bidRequestProvider2 = (BidRequestProvider) this.L$3;
                    JSONObject jSONObject21 = (JSONObject) this.L$2;
                    JSONObject jSONObject22 = (JSONObject) this.L$1;
                    sessionMetrics = (SessionMetrics) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    appInfo = obj;
                    params = params3;
                    r2 = jSONObject18;
                    r6 = jSONObject21;
                    deviceInfo = deviceInfo3;
                    bidRequestProvider = bidRequestProvider2;
                    jSONObject = jSONObject22;
                    r10 = jSONObject20;
                    jSONObject2 = jSONObject19;
                    obj2 = coroutine_suspended;
                    z = z8;
                    r4 = jSONObject17;
                } else {
                    if (i4 == 2) {
                        boolean z9 = this.Z$0;
                        DeviceInfo deviceInfo4 = (DeviceInfo) this.L$6;
                        JSONObject jSONObject23 = (JSONObject) this.L$5;
                        Params params4 = (Params) this.L$4;
                        BidRequestProvider bidRequestProvider3 = (BidRequestProvider) this.L$3;
                        JSONObject jSONObject24 = (JSONObject) this.L$2;
                        jSONObject3 = (JSONObject) this.L$1;
                        sessionMetrics = (SessionMetrics) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        String str12 = "language";
                        str11 = "source";
                        r12 = jSONObject23;
                        String str13 = "id";
                        deviceInfo2 = deviceInfo4;
                        z2 = z9;
                        advertisingId = obj;
                        r11 = jSONObject24;
                        params2 = params4;
                        bidRequestProvider = bidRequestProvider3;
                        advertisingIdData = (AdvertisingIdData) advertisingId;
                        int i5 = UtilsKt.toInt(advertisingIdData.isLimitAdTrackingEnabled());
                        screenInfo = bidRequestProvider.screenInfoProvider.getScreenInfo();
                        jSONObject4 = new JSONObject();
                        Object obj4 = coroutine_suspended;
                        jSONObject4.put("carrier", deviceInfo2.getMobileCarrier());
                        connectionInfo = bidRequestProvider.connectionInfoProvider.getConnectionInfo();
                        if (connectionInfo != null) {
                            type = connectionInfo.getType();
                        } else {
                            type = null;
                        }
                        jSONObject4.put("connectiontype", ConnectionInfoKt.toOrtbConnectionType(type));
                        jSONObject4.put("devicetype", DeviceInfoKt.toOrtbDeviceType(deviceInfo2));
                        jSONObject4.put("dnt", i5);
                        jSONObject4.put("lmt", i5);
                        jSONObject4.put("h", screenInfo.getHeightPx());
                        jSONObject4.put("w", screenInfo.getWidthPx());
                        jSONObject4.put("pxratio", Boxing.boxFloat(screenInfo.getDensity()));
                        jSONObject4.put("ppi", screenInfo.getDensityDpi());
                        jSONObject4.put("make", deviceInfo2.getManufacturer());
                        jSONObject4.put("os", deviceInfo2.getOs());
                        jSONObject4.put("osv", deviceInfo2.getOsVersion());
                        jSONObject4.put("model", deviceInfo2.getModel());
                        jSONObject4.put("hwv", deviceInfo2.getHwVersion());
                        jSONObject4.put("ua", bidRequestProvider.userAgentProvider.getUserAgent());
                        jSONObject4.put(str12, deviceInfo2.getLanguage());
                        if (z2) {
                            advertisingId2 = "";
                        } else {
                            advertisingId2 = advertisingIdData.getAdvertisingId();
                        }
                        jSONObject4.put("ifa", advertisingId2);
                        jSONObject5 = new JSONObject();
                        if (z2 && LocationSharingState.INSTANCE.isEnabled()) {
                            Float lat = bidRequestProvider.geoInfo.getLat();
                            Float lon = bidRequestProvider.geoInfo.getLon();
                            if (lat == null && lon == null) {
                                sessionMetrics = sessionMetrics;
                                str9 = str9;
                            } else {
                                if (lat != null) {
                                    jSONObject5.put("lat", BidRequestProviderKt.k(lat.floatValue()));
                                }
                                if (lon != null) {
                                    jSONObject5.put("lon", BidRequestProviderKt.k(lon.floatValue()));
                                }
                                jSONObject5.put("type", 2);
                            }
                        } else {
                            sessionMetrics = sessionMetrics;
                            str9 = str9;
                        }
                        jSONObject5.put("utcoffset", TimeZone.getDefault().getOffset(new Date().getTime()) / 60000);
                        for (Map.Entry<String, String> entry : bidRequestProvider.geoInfo.getProcessedGeoInfo().entrySet()) {
                            jSONObject5.put(entry.getKey(), entry.getValue());
                        }
                        Unit unit = Unit.INSTANCE;
                        jSONObject4.put("geo", jSONObject5);
                        if (!z2 && i5 == 0) {
                            JSONObject jSONObject25 = new JSONObject();
                            jSONObject25.put("ifv", bidRequestProvider.androidIdProvider.getAndroidId());
                            jSONObject4.put("ext", jSONObject25);
                        }
                        r12.put("device", jSONObject4);
                        ?? jSONArray2 = new JSONArray();
                        jSONObject6 = new JSONObject();
                        String str14 = str13;
                        jSONObject6.put(str14, UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                        jSONObject6.put("tagid", params2.getAdUnitId());
                        jSONObject6.put("secure", 1);
                        jSONObject6.put("displaymanager", "cloudx");
                        jSONObject6.put("displaymanagerver", bidRequestProvider.sdkVersion);
                        jSONObject6.put("bidfloorcur", "USD");
                        adType = params2.getAdType();
                        z3 = adType instanceof AdType.Banner;
                        z4 = adType instanceof AdType.Rewarded;
                        z5 = adType instanceof AdType.Native;
                        i = 0;
                        if (!z3 || z5) {
                            i2 = 0;
                        } else {
                            i2 = 1;
                        }
                        jSONObject6.put("instl", i2);
                        if (z4) {
                            jSONObject6.put("rwdd", 1);
                        }
                        if (z3) {
                            Intrinsics.checkNotNull(adType, "null cannot be cast to non-null type io.cloudx.sdk.internal.AdType.Banner");
                            CloudXAdViewSize size = ((AdType.Banner) adType).getSize();
                            pair = TuplesKt.to(Boxing.boxInt(size.getW()), Boxing.boxInt(size.getH()));
                        } else {
                            pair = TuplesKt.to(Boxing.boxInt(screenInfo.getWidthDp()), Boxing.boxInt(screenInfo.getHeightDp()));
                        }
                        if (!z3 && !z5) {
                            i = 7;
                        }
                        i3 = i;
                        jSONArray = BidRequestProviderKt.d;
                        if (z5) {
                            BidRequestProviderKt.g(jSONObject6);
                        } else if (z4) {
                            BidRequestProviderKt.j(jSONObject6, jSONArray, pair, i3);
                        } else {
                            BidRequestProviderKt.e(jSONObject6, jSONArray, pair, i3);
                        }
                        SessionMetrics sessionMetrics2 = sessionMetrics;
                        BidRequestProviderKt.i(jSONObject6, sessionMetrics2);
                        JSONObject jSONObject26 = new JSONObject();
                        jSONObject7 = new JSONObject();
                        jSONObject7.put("format", BidRequestProviderKt.l(adType));
                        jSONObject7.put("ad_unit_id", params2.getAdUnitId());
                        jSONObject7.put("sess_id", bidRequestProvider.sessionId);
                        jSONObject7.put("sess_time", Boxing.boxFloat(sessionMetrics2.getDurationSeconds() * 1000));
                        if (jSONObject3 != null) {
                            jSONObject7.put("local_extra_parameters", jSONObject3);
                        }
                        jSONObject26.put("cx", jSONObject7);
                        BidRequestProviderKt.f(jSONObject26, bidRequestProvider.adapterBidRequestExtrasProviders);
                        jSONObject6.put("ext", jSONObject26);
                        jSONArray2.put(jSONObject6);
                        r12.put("imp", jSONArray2);
                        BidRequestProviderKt.h(r12, bidRequestProvider.privacyService);
                        jSONObject8 = new JSONObject();
                        JSONObject jSONObject27 = new JSONObject();
                        jSONObject27.put("returnallbidstatus", true);
                        jSONObject8.put(str9, jSONObject27);
                        jSONObject9 = new JSONObject();
                        jSONObject9.put("sdkReleaseVersion", bidRequestProvider.sdkVersion);
                        str2 = bidRequestProvider.pluginVersion;
                        if (str2 != null) {
                            jSONObject9.put("pluginVersion", str2);
                        }
                        Context context = bidRequestProvider.context;
                        Map map3 = bidRequestProvider.adapterBidRequestExtrasProviders;
                        CloudXAdFormat cloudXAdFormat = AdTypeKt.toCloudXAdFormat(params2.getAdType());
                        MetricsTracking metricsTracking = bidRequestProvider.metricsTracker;
                        MetricsTelemetryTracker metricsTelemetryTracker = bidRequestProvider.metricsTelemetryTracker;
                        anonymousClass2 = this;
                        anonymousClass2.L$0 = r11;
                        anonymousClass2.L$1 = "ext";
                        anonymousClass2.L$2 = r12;
                        anonymousClass2.L$3 = jSONObject8;
                        anonymousClass2.L$4 = jSONObject9;
                        anonymousClass2.L$5 = "cloudx";
                        anonymousClass2.L$6 = jSONObject8;
                        z6 = z2;
                        anonymousClass2.Z$0 = z6;
                        anonymousClass2.label = 3;
                        str3 = str14;
                        objPutBidRequestAdapterExtras = BidRequestProviderKt.putBidRequestAdapterExtras(jSONObject9, context, map3, cloudXAdFormat, metricsTracking, metricsTelemetryTracker, this);
                        obj3 = obj4;
                        if (objPutBidRequestAdapterExtras == obj3) {
                            return obj3;
                        }
                        str4 = "cloudx";
                        jSONObject10 = jSONObject8;
                        jSONObject11 = jSONObject9;
                        r5 = r12;
                        z7 = z6;
                        str5 = "ext";
                        r13 = r11;
                        Unit unit2 = Unit.INSTANCE;
                        jSONObject8.put(str4, jSONObject11);
                        r5.put(str5, jSONObject10);
                        SdkKeyValueState sdkKeyValueState = SdkKeyValueState.INSTANCE;
                        map = MapsKt.toMap(sdkKeyValueState.getUserKeyValues());
                        map2 = MapsKt.toMap(sdkKeyValueState.getAppKeyValues());
                        hashedUserId = sdkKeyValueState.getHashedUserId();
                        if (!z7) {
                            JSONObject jSONObjectD = BidRequestProviderKt.d(BidRequestProviderKt.d(r13, "user"), "ext");
                            jSONObject16 = new JSONObject();
                            for (Map.Entry entry2 : map.entrySet()) {
                                jSONObject16.put((String) entry2.getKey(), (String) entry2.getValue());
                            }
                            Unit unit3 = Unit.INSTANCE;
                            jSONObjectD.put(JsonStorageKeyNames.DATA_KEY, jSONObject16);
                        }
                        if (!map2.isEmpty()) {
                            JSONObject jSONObject28 = r13.getJSONObject(str10);
                            Intrinsics.checkNotNullExpressionValue(jSONObject28, "getJSONObject(...)");
                            JSONObject jSONObjectD2 = BidRequestProviderKt.d(jSONObject28, "ext");
                            jSONObject15 = new JSONObject();
                            for (Map.Entry entry3 : map2.entrySet()) {
                                jSONObject15.put((String) entry3.getKey(), (String) entry3.getValue());
                            }
                            Unit unit4 = Unit.INSTANCE;
                            jSONObjectD2.put(JsonStorageKeyNames.DATA_KEY, jSONObject15);
                        }
                        if (!z7) {
                            jSONArrayC = BidRequestProviderKt.c(BidRequestProviderKt.d(BidRequestProviderKt.d(r13, "user"), "ext"), "eids");
                            jSONObject12 = new JSONObject();
                            AppInfoProvider appInfoProvider = BidRequestProvider.this.appInfoProvider;
                            anonymousClass2.L$0 = r13;
                            anonymousClass2.L$1 = hashedUserId;
                            anonymousClass2.L$2 = jSONObject12;
                            anonymousClass2.L$3 = jSONObject12;
                            str6 = str11;
                            anonymousClass2.L$4 = str6;
                            anonymousClass2.L$5 = jSONObject12;
                            anonymousClass2.L$6 = jSONArrayC;
                            anonymousClass2.label = 4;
                            appInfo2 = appInfoProvider.getAppInfo(anonymousClass2);
                            if (appInfo2 == obj3) {
                                return obj3;
                            }
                            jSONObject13 = jSONObject12;
                            str7 = str6;
                            str8 = hashedUserId;
                            jSONObject14 = jSONObject13;
                            r13 = r13;
                        }
                        return r13;
                    }
                    if (i4 == 3) {
                        z7 = this.Z$0;
                        JSONObject jSONObject29 = (JSONObject) this.L$6;
                        str4 = (String) this.L$5;
                        jSONObject11 = (JSONObject) this.L$4;
                        jSONObject10 = (JSONObject) this.L$3;
                        JSONObject jSONObject30 = (JSONObject) this.L$2;
                        str5 = (String) this.L$1;
                        JSONObject jSONObject31 = (JSONObject) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        anonymousClass2 = this;
                        str10 = "app";
                        str11 = "source";
                        r13 = jSONObject31;
                        str3 = "id";
                        jSONObject8 = jSONObject29;
                        obj3 = coroutine_suspended;
                        r5 = jSONObject30;
                        Unit unit5 = Unit.INSTANCE;
                        jSONObject8.put(str4, jSONObject11);
                        r5.put(str5, jSONObject10);
                        SdkKeyValueState sdkKeyValueState2 = SdkKeyValueState.INSTANCE;
                        map = MapsKt.toMap(sdkKeyValueState2.getUserKeyValues());
                        map2 = MapsKt.toMap(sdkKeyValueState2.getAppKeyValues());
                        hashedUserId = sdkKeyValueState2.getHashedUserId();
                        if (!z7 && !map.isEmpty()) {
                            JSONObject jSONObjectD3 = BidRequestProviderKt.d(BidRequestProviderKt.d(r13, "user"), "ext");
                            jSONObject16 = new JSONObject();
                            while (r3.hasNext()) {
                                jSONObject16.put((String) entry2.getKey(), (String) entry2.getValue());
                            }
                            Unit unit6 = Unit.INSTANCE;
                            jSONObjectD3.put(JsonStorageKeyNames.DATA_KEY, jSONObject16);
                        }
                        if (!map2.isEmpty()) {
                            JSONObject jSONObject210 = r13.getJSONObject(str10);
                            Intrinsics.checkNotNullExpressionValue(jSONObject210, "getJSONObject(...)");
                            JSONObject jSONObjectD4 = BidRequestProviderKt.d(jSONObject210, "ext");
                            jSONObject15 = new JSONObject();
                            while (r4.hasNext()) {
                                jSONObject15.put((String) entry3.getKey(), (String) entry3.getValue());
                            }
                            Unit unit7 = Unit.INSTANCE;
                            jSONObjectD4.put(JsonStorageKeyNames.DATA_KEY, jSONObject15);
                        }
                        if (!z7 && hashedUserId != null && hashedUserId.length() != 0) {
                            jSONArrayC = BidRequestProviderKt.c(BidRequestProviderKt.d(BidRequestProviderKt.d(r13, "user"), "ext"), "eids");
                            jSONObject12 = new JSONObject();
                            AppInfoProvider appInfoProvider2 = BidRequestProvider.this.appInfoProvider;
                            anonymousClass2.L$0 = r13;
                            anonymousClass2.L$1 = hashedUserId;
                            anonymousClass2.L$2 = jSONObject12;
                            anonymousClass2.L$3 = jSONObject12;
                            str6 = str11;
                            anonymousClass2.L$4 = str6;
                            anonymousClass2.L$5 = jSONObject12;
                            anonymousClass2.L$6 = jSONArrayC;
                            anonymousClass2.label = 4;
                            appInfo2 = appInfoProvider2.getAppInfo(anonymousClass2);
                            if (appInfo2 == obj3) {
                                return obj3;
                            }
                            jSONObject13 = jSONObject12;
                            str7 = str6;
                            str8 = hashedUserId;
                            jSONObject14 = jSONObject13;
                            r13 = r13;
                        }
                        return r13;
                    }
                    if (i4 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    jSONArrayC = (JSONArray) this.L$6;
                    jSONObject13 = (JSONObject) this.L$5;
                    str7 = (String) this.L$4;
                    jSONObject14 = (JSONObject) this.L$3;
                    jSONObject12 = (JSONObject) this.L$2;
                    String str15 = (String) this.L$1;
                    JSONObject jSONObject32 = (JSONObject) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    r13 = jSONObject32;
                    str3 = "id";
                    str8 = str15;
                    appInfo2 = obj;
                }
                jSONObject13.put(str7, ((AppInfo) appInfo2).getPackageName());
                JSONArray jSONArray3 = new JSONArray();
                JSONObject jSONObject33 = new JSONObject();
                jSONObject33.put(str3, str8);
                jSONObject33.put("atype", 3);
                jSONArray3.put(jSONObject33);
                Unit unit8 = Unit.INSTANCE;
                jSONObject14.put("uids", jSONArray3);
                jSONArrayC.put(jSONObject12);
                return r13;
            }
            ResultKt.throwOnFailure(obj);
            boolean zShouldClearPersonalData = BidRequestProvider.this.privacyService.shouldClearPersonalData();
            SessionMetrics metrics = BidRequestProvider.this.sessionMetricsTracker.getMetrics();
            JSONObject pubBidRequestExtrasJson = PubBidRequestExtrasPayloadKt.toPubBidRequestExtrasJson(this.$params.getPubBidRequestExtrasProvider().invoke());
            ?? jSONObject34 = new JSONObject();
            String str16 = this.$auctionId;
            bidRequestProvider = BidRequestProvider.this;
            Params params5 = this.$params;
            jSONObject34.put("id", str16);
            jSONObject34.put("test", bidRequestProvider.testMode);
            jSONObject34.put("at", 1);
            Integer tmaxMs = params5.getTmaxMs();
            if (tmaxMs != null) {
                jSONObject34.put("tmax", tmaxMs.intValue());
            }
            ?? jSONObject35 = new JSONObject();
            jSONObject35.put("fd", 1);
            jSONObject35.put(ScarConstants.TOKEN_ID_KEY, str16);
            JSONObject jSONObject36 = new JSONObject();
            JSONObject jSONObject37 = new JSONObject();
            jSONObject37.put("install_id", bidRequestProvider.installIdProvider.getInstallId());
            Unit unit9 = Unit.INSTANCE;
            jSONObject36.put("cx", jSONObject37);
            jSONObject35.put("ext", jSONObject36);
            jSONObject34.put("source", jSONObject35);
            DeviceInfo deviceInfo5 = bidRequestProvider.deviceInfoProvider.getDeviceInfo();
            JSONObject jSONObject38 = new JSONObject();
            AppInfoProvider appInfoProvider3 = bidRequestProvider.appInfoProvider;
            this.L$0 = metrics;
            this.L$1 = pubBidRequestExtrasJson;
            this.L$2 = jSONObject34;
            this.L$3 = bidRequestProvider;
            this.L$4 = params5;
            this.L$5 = jSONObject34;
            this.L$6 = deviceInfo5;
            this.L$7 = jSONObject38;
            this.L$8 = jSONObject38;
            this.L$9 = "app";
            this.L$10 = jSONObject34;
            this.Z$0 = zShouldClearPersonalData;
            this.label = 1;
            appInfo = appInfoProvider3.getAppInfo(this);
            obj2 = coroutine_suspended;
            if (appInfo == obj2) {
                return obj2;
            }
            deviceInfo = deviceInfo5;
            jSONObject = pubBidRequestExtrasJson;
            str = "app";
            params = params5;
            z = zShouldClearPersonalData;
            jSONObject2 = jSONObject38;
            sessionMetrics = metrics;
            ?? r7 = jSONObject34;
            r10 = r7;
            r2 = jSONObject38;
            r4 = r7;
            r6 = jSONObject34;
            AppInfo appInfo3 = (AppInfo) appInfo;
            r2.put("id", params.getAppId());
            r2.put("bundle", appInfo3.getPackageName());
            r2.put("ver", appInfo3.getAppVersion());
            JSONObject jSONObject39 = new JSONObject();
            jSONObject39.put("language", deviceInfo.getLanguage());
            Unit unit10 = Unit.INSTANCE;
            r2.put(HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT, jSONObject39);
            ?? jSONObject40 = new JSONObject();
            JSONObject jSONObject41 = new JSONObject();
            JSONObject jSONObject42 = new JSONObject();
            boolean z10 = z;
            jSONObject42.put("parentAccount", params.getAccountId());
            str9 = "prebid";
            jSONObject41.put(str9, jSONObject42);
            jSONObject40.put("ext", jSONObject41);
            r2.put("publisher", jSONObject40);
            r4.put(str, jSONObject2);
            AdvertisingIdProvider advertisingIdProvider = bidRequestProvider.advertisingIdProvider;
            this.L$0 = sessionMetrics;
            this.L$1 = jSONObject;
            this.L$2 = r6;
            this.L$3 = bidRequestProvider;
            params2 = params;
            this.L$4 = params2;
            this.L$5 = r10;
            deviceInfo2 = deviceInfo;
            this.L$6 = deviceInfo2;
            this.L$7 = null;
            this.L$8 = null;
            this.L$9 = null;
            this.L$10 = null;
            this.Z$0 = z10;
            this.label = 2;
            advertisingId = advertisingIdProvider.getAdvertisingId(this);
            coroutine_suspended = obj2;
            if (advertisingId == coroutine_suspended) {
                return coroutine_suspended;
            }
            z2 = z10;
            r11 = r6;
            jSONObject3 = jSONObject;
            r12 = r10;
            advertisingIdData = (AdvertisingIdData) advertisingId;
            int i6 = UtilsKt.toInt(advertisingIdData.isLimitAdTrackingEnabled());
            screenInfo = bidRequestProvider.screenInfoProvider.getScreenInfo();
            jSONObject4 = new JSONObject();
            Object obj5 = coroutine_suspended;
            jSONObject4.put("carrier", deviceInfo2.getMobileCarrier());
            connectionInfo = bidRequestProvider.connectionInfoProvider.getConnectionInfo();
            if (connectionInfo != null) {
                type = connectionInfo.getType();
            } else {
                type = null;
            }
            jSONObject4.put("connectiontype", ConnectionInfoKt.toOrtbConnectionType(type));
            jSONObject4.put("devicetype", DeviceInfoKt.toOrtbDeviceType(deviceInfo2));
            jSONObject4.put("dnt", i6);
            jSONObject4.put("lmt", i6);
            jSONObject4.put("h", screenInfo.getHeightPx());
            jSONObject4.put("w", screenInfo.getWidthPx());
            jSONObject4.put("pxratio", Boxing.boxFloat(screenInfo.getDensity()));
            jSONObject4.put("ppi", screenInfo.getDensityDpi());
            jSONObject4.put("make", deviceInfo2.getManufacturer());
            jSONObject4.put("os", deviceInfo2.getOs());
            jSONObject4.put("osv", deviceInfo2.getOsVersion());
            jSONObject4.put("model", deviceInfo2.getModel());
            jSONObject4.put("hwv", deviceInfo2.getHwVersion());
            jSONObject4.put("ua", bidRequestProvider.userAgentProvider.getUserAgent());
            jSONObject4.put(str12, deviceInfo2.getLanguage());
            if (z2) {
                advertisingId2 = "";
            } else {
                advertisingId2 = advertisingIdData.getAdvertisingId();
            }
            jSONObject4.put("ifa", advertisingId2);
            jSONObject5 = new JSONObject();
            if (z2) {
                sessionMetrics = sessionMetrics;
                str9 = str9;
            } else {
                sessionMetrics = sessionMetrics;
                str9 = str9;
            }
            jSONObject5.put("utcoffset", TimeZone.getDefault().getOffset(new Date().getTime()) / 60000);
            while (r0.hasNext()) {
                jSONObject5.put(entry.getKey(), entry.getValue());
            }
            Unit unit11 = Unit.INSTANCE;
            jSONObject4.put("geo", jSONObject5);
            if (!z2) {
                JSONObject jSONObject211 = new JSONObject();
                jSONObject211.put("ifv", bidRequestProvider.androidIdProvider.getAndroidId());
                jSONObject4.put("ext", jSONObject211);
            }
            r12.put("device", jSONObject4);
            ?? jSONArray4 = new JSONArray();
            jSONObject6 = new JSONObject();
            String str17 = str13;
            jSONObject6.put(str17, UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
            jSONObject6.put("tagid", params2.getAdUnitId());
            jSONObject6.put("secure", 1);
            jSONObject6.put("displaymanager", "cloudx");
            jSONObject6.put("displaymanagerver", bidRequestProvider.sdkVersion);
            jSONObject6.put("bidfloorcur", "USD");
            adType = params2.getAdType();
            z3 = adType instanceof AdType.Banner;
            z4 = adType instanceof AdType.Rewarded;
            z5 = adType instanceof AdType.Native;
            i = 0;
            if (z3) {
                i2 = 0;
            } else {
                i2 = 0;
            }
            jSONObject6.put("instl", i2);
            if (z4) {
                jSONObject6.put("rwdd", 1);
            }
            if (z3) {
                Intrinsics.checkNotNull(adType, "null cannot be cast to non-null type io.cloudx.sdk.internal.AdType.Banner");
                CloudXAdViewSize size2 = ((AdType.Banner) adType).getSize();
                pair = TuplesKt.to(Boxing.boxInt(size2.getW()), Boxing.boxInt(size2.getH()));
            } else {
                pair = TuplesKt.to(Boxing.boxInt(screenInfo.getWidthDp()), Boxing.boxInt(screenInfo.getHeightDp()));
            }
            if (!z3) {
                i = 7;
            }
            i3 = i;
            jSONArray = BidRequestProviderKt.d;
            if (z5) {
                BidRequestProviderKt.g(jSONObject6);
            } else if (z4) {
                BidRequestProviderKt.j(jSONObject6, jSONArray, pair, i3);
            } else {
                BidRequestProviderKt.e(jSONObject6, jSONArray, pair, i3);
            }
            SessionMetrics sessionMetrics3 = sessionMetrics;
            BidRequestProviderKt.i(jSONObject6, sessionMetrics3);
            JSONObject jSONObject212 = new JSONObject();
            jSONObject7 = new JSONObject();
            jSONObject7.put("format", BidRequestProviderKt.l(adType));
            jSONObject7.put("ad_unit_id", params2.getAdUnitId());
            jSONObject7.put("sess_id", bidRequestProvider.sessionId);
            jSONObject7.put("sess_time", Boxing.boxFloat(sessionMetrics3.getDurationSeconds() * 1000));
            if (jSONObject3 != null) {
                jSONObject7.put("local_extra_parameters", jSONObject3);
            }
            jSONObject212.put("cx", jSONObject7);
            BidRequestProviderKt.f(jSONObject212, bidRequestProvider.adapterBidRequestExtrasProviders);
            jSONObject6.put("ext", jSONObject212);
            jSONArray4.put(jSONObject6);
            r12.put("imp", jSONArray4);
            BidRequestProviderKt.h(r12, bidRequestProvider.privacyService);
            jSONObject8 = new JSONObject();
            JSONObject jSONObject213 = new JSONObject();
            jSONObject213.put("returnallbidstatus", true);
            jSONObject8.put(str9, jSONObject213);
            jSONObject9 = new JSONObject();
            jSONObject9.put("sdkReleaseVersion", bidRequestProvider.sdkVersion);
            str2 = bidRequestProvider.pluginVersion;
            if (str2 != null) {
                jSONObject9.put("pluginVersion", str2);
            }
            Context context2 = bidRequestProvider.context;
            Map map4 = bidRequestProvider.adapterBidRequestExtrasProviders;
            CloudXAdFormat cloudXAdFormat2 = AdTypeKt.toCloudXAdFormat(params2.getAdType());
            MetricsTracking metricsTracking2 = bidRequestProvider.metricsTracker;
            MetricsTelemetryTracker metricsTelemetryTracker2 = bidRequestProvider.metricsTelemetryTracker;
            anonymousClass2 = this;
            anonymousClass2.L$0 = r11;
            anonymousClass2.L$1 = "ext";
            anonymousClass2.L$2 = r12;
            anonymousClass2.L$3 = jSONObject8;
            anonymousClass2.L$4 = jSONObject9;
            anonymousClass2.L$5 = "cloudx";
            anonymousClass2.L$6 = jSONObject8;
            z6 = z2;
            anonymousClass2.Z$0 = z6;
            anonymousClass2.label = 3;
            str3 = str17;
            objPutBidRequestAdapterExtras = BidRequestProviderKt.putBidRequestAdapterExtras(jSONObject9, context2, map4, cloudXAdFormat2, metricsTracking2, metricsTelemetryTracker2, this);
            obj3 = obj5;
            if (objPutBidRequestAdapterExtras == obj3) {
                return obj3;
            }
            str4 = "cloudx";
            jSONObject10 = jSONObject8;
            jSONObject11 = jSONObject9;
            r5 = r12;
            z7 = z6;
            str5 = "ext";
            r13 = r11;
            Unit unit12 = Unit.INSTANCE;
            jSONObject8.put(str4, jSONObject11);
            r5.put(str5, jSONObject10);
            SdkKeyValueState sdkKeyValueState3 = SdkKeyValueState.INSTANCE;
            map = MapsKt.toMap(sdkKeyValueState3.getUserKeyValues());
            map2 = MapsKt.toMap(sdkKeyValueState3.getAppKeyValues());
            hashedUserId = sdkKeyValueState3.getHashedUserId();
            if (!z7) {
                JSONObject jSONObjectD5 = BidRequestProviderKt.d(BidRequestProviderKt.d(r13, "user"), "ext");
                jSONObject16 = new JSONObject();
                while (r3.hasNext()) {
                    jSONObject16.put((String) entry2.getKey(), (String) entry2.getValue());
                }
                Unit unit13 = Unit.INSTANCE;
                jSONObjectD5.put(JsonStorageKeyNames.DATA_KEY, jSONObject16);
            }
            if (!map2.isEmpty()) {
                JSONObject jSONObject214 = r13.getJSONObject(str10);
                Intrinsics.checkNotNullExpressionValue(jSONObject214, "getJSONObject(...)");
                JSONObject jSONObjectD6 = BidRequestProviderKt.d(jSONObject214, "ext");
                jSONObject15 = new JSONObject();
                while (r4.hasNext()) {
                    jSONObject15.put((String) entry3.getKey(), (String) entry3.getValue());
                }
                Unit unit14 = Unit.INSTANCE;
                jSONObjectD6.put(JsonStorageKeyNames.DATA_KEY, jSONObject15);
            }
            if (!z7) {
                jSONArrayC = BidRequestProviderKt.c(BidRequestProviderKt.d(BidRequestProviderKt.d(r13, "user"), "ext"), "eids");
                jSONObject12 = new JSONObject();
                AppInfoProvider appInfoProvider4 = BidRequestProvider.this.appInfoProvider;
                anonymousClass2.L$0 = r13;
                anonymousClass2.L$1 = hashedUserId;
                anonymousClass2.L$2 = jSONObject12;
                anonymousClass2.L$3 = jSONObject12;
                str6 = str11;
                anonymousClass2.L$4 = str6;
                anonymousClass2.L$5 = jSONObject12;
                anonymousClass2.L$6 = jSONArrayC;
                anonymousClass2.label = 4;
                appInfo2 = appInfoProvider4.getAppInfo(anonymousClass2);
                if (appInfo2 == obj3) {
                    return obj3;
                }
                jSONObject13 = jSONObject12;
                str7 = str6;
                str8 = hashedUserId;
                jSONObject14 = jSONObject13;
                r13 = r13;
                jSONObject13.put(str7, ((AppInfo) appInfo2).getPackageName());
                JSONArray jSONArray5 = new JSONArray();
                JSONObject jSONObject310 = new JSONObject();
                jSONObject310.put(str3, str8);
                jSONObject310.put("atype", 3);
                jSONArray5.put(jSONObject310);
                Unit unit15 = Unit.INSTANCE;
                jSONObject14.put("uids", jSONArray5);
                jSONArrayC.put(jSONObject12);
            }
            return r13;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JSONObject> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BidRequestProvider(@NotNull Context context, @NotNull SessionMetricsTracker sessionMetricsTracker, @NotNull Map<AdNetwork, ? extends CloudXAdapterBidRequestExtrasProvider> adapterBidRequestExtrasProviders, @NotNull GeoInfo geoInfo, @NotNull PrivacyService privacyService, @NotNull String sessionId, @Nullable MetricsTracking metricsTracking, @Nullable MetricsTelemetryTracker metricsTelemetryTracker, @NotNull String sdkVersion, @Nullable String str, int i, @NotNull AppInfoProvider appInfoProvider, @NotNull DeviceInfoProvider deviceInfoProvider, @NotNull ScreenInfoProvider screenInfoProvider, @NotNull ConnectionInfoProvider connectionInfoProvider, @NotNull UserAgentProvider userAgentProvider, @NotNull AdvertisingIdProvider advertisingIdProvider, @NotNull InstallIdProvider installIdProvider, @NotNull AndroidIdProvider androidIdProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionMetricsTracker, "sessionMetricsTracker");
        Intrinsics.checkNotNullParameter(adapterBidRequestExtrasProviders, "adapterBidRequestExtrasProviders");
        Intrinsics.checkNotNullParameter(geoInfo, "geoInfo");
        Intrinsics.checkNotNullParameter(privacyService, "privacyService");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(appInfoProvider, "appInfoProvider");
        Intrinsics.checkNotNullParameter(deviceInfoProvider, "deviceInfoProvider");
        Intrinsics.checkNotNullParameter(screenInfoProvider, "screenInfoProvider");
        Intrinsics.checkNotNullParameter(connectionInfoProvider, "connectionInfoProvider");
        Intrinsics.checkNotNullParameter(userAgentProvider, "userAgentProvider");
        Intrinsics.checkNotNullParameter(advertisingIdProvider, "advertisingIdProvider");
        Intrinsics.checkNotNullParameter(installIdProvider, "installIdProvider");
        Intrinsics.checkNotNullParameter(androidIdProvider, "androidIdProvider");
        this.context = context;
        this.sessionMetricsTracker = sessionMetricsTracker;
        this.adapterBidRequestExtrasProviders = adapterBidRequestExtrasProviders;
        this.geoInfo = geoInfo;
        this.privacyService = privacyService;
        this.sessionId = sessionId;
        this.metricsTracker = metricsTracking;
        this.metricsTelemetryTracker = metricsTelemetryTracker;
        this.sdkVersion = sdkVersion;
        this.pluginVersion = str;
        this.testMode = i;
        this.appInfoProvider = appInfoProvider;
        this.deviceInfoProvider = deviceInfoProvider;
        this.screenInfoProvider = screenInfoProvider;
        this.connectionInfoProvider = connectionInfoProvider;
        this.userAgentProvider = userAgentProvider;
        this.advertisingIdProvider = advertisingIdProvider;
        this.installIdProvider = installIdProvider;
        this.androidIdProvider = androidIdProvider;
    }

    @Nullable
    public final Object createBidRequest(@NotNull Params params, @NotNull String str, @NotNull Continuation<? super JSONObject> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(params, str, null), continuation);
    }

    /* JADX INFO: compiled from: BidRequestProvider.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0011J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\"\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\f0\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJj\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\f0\u000bHÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0011J\u0010\u0010\u001e\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010%\u001a\u0004\b-\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010%\u001a\u0004\b/\u0010\u0011R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u0010\u0018R)\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\f0\u000b8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u0010\u001a¨\u00066"}, d2 = {"Lio/cloudx/sdk/internal/bid/BidRequestProvider$Params;", "", "", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "Lio/cloudx/sdk/internal/AdType;", "adType", "accountId", "appKey", "appId", "", "tmaxMs", "Lkotlin/Function0;", "", "pubBidRequestExtrasProvider", "<init>", "(Ljava/lang/String;Lio/cloudx/sdk/internal/AdType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;)V", "component1", "()Ljava/lang/String;", "component2", "()Lio/cloudx/sdk/internal/AdType;", "component3", "component4", "component5", "component6", "()Ljava/lang/Integer;", "component7", "()Lkotlin/jvm/functions/Function0;", "copy", "(Ljava/lang/String;Lio/cloudx/sdk/internal/AdType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;)Lio/cloudx/sdk/internal/bid/BidRequestProvider$Params;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getAdUnitId", "b", "Lio/cloudx/sdk/internal/AdType;", "getAdType", "c", "getAccountId", "d", "getAppKey", "e", "getAppId", "f", "Ljava/lang/Integer;", "getTmaxMs", "g", "Lkotlin/jvm/functions/Function0;", "getPubBidRequestExtrasProvider", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Params {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String adUnitId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AdType adType;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String accountId;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String appKey;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String appId;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        @Nullable
        public final Integer tmaxMs;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function0<Map<String, Object>> pubBidRequestExtrasProvider;

        /* JADX WARN: Multi-variable type inference failed */
        public Params(@NotNull String adUnitId, @NotNull AdType adType, @NotNull String accountId, @NotNull String appKey, @NotNull String appId, @Nullable Integer num, @NotNull Function0<? extends Map<String, ? extends Object>> pubBidRequestExtrasProvider) {
            Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
            Intrinsics.checkNotNullParameter(adType, "adType");
            Intrinsics.checkNotNullParameter(accountId, "accountId");
            Intrinsics.checkNotNullParameter(appKey, "appKey");
            Intrinsics.checkNotNullParameter(appId, "appId");
            Intrinsics.checkNotNullParameter(pubBidRequestExtrasProvider, "pubBidRequestExtrasProvider");
            this.adUnitId = adUnitId;
            this.adType = adType;
            this.accountId = accountId;
            this.appKey = appKey;
            this.appId = appId;
            this.tmaxMs = num;
            this.pubBidRequestExtrasProvider = pubBidRequestExtrasProvider;
        }

        public static final Map b() {
            return MapsKt.emptyMap();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Params copy$default(Params params, String str, AdType adType, String str2, String str3, String str4, Integer num, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                str = params.adUnitId;
            }
            if ((i & 2) != 0) {
                adType = params.adType;
            }
            AdType adType2 = adType;
            if ((i & 4) != 0) {
                str2 = params.accountId;
            }
            String str5 = str2;
            if ((i & 8) != 0) {
                str3 = params.appKey;
            }
            String str6 = str3;
            if ((i & 16) != 0) {
                str4 = params.appId;
            }
            String str7 = str4;
            if ((i & 32) != 0) {
                num = params.tmaxMs;
            }
            Integer num2 = num;
            if ((i & 64) != 0) {
                function0 = params.pubBidRequestExtrasProvider;
            }
            return params.copy(str, adType2, str5, str6, str7, num2, function0);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAdUnitId() {
            return this.adUnitId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final AdType getAdType() {
            return this.adType;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAccountId() {
            return this.accountId;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getAppKey() {
            return this.appKey;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getAppId() {
            return this.appId;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Integer getTmaxMs() {
            return this.tmaxMs;
        }

        @NotNull
        public final Function0<Map<String, Object>> component7() {
            return this.pubBidRequestExtrasProvider;
        }

        @NotNull
        public final Params copy(@NotNull String adUnitId, @NotNull AdType adType, @NotNull String accountId, @NotNull String appKey, @NotNull String appId, @Nullable Integer tmaxMs, @NotNull Function0<? extends Map<String, ? extends Object>> pubBidRequestExtrasProvider) {
            Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
            Intrinsics.checkNotNullParameter(adType, "adType");
            Intrinsics.checkNotNullParameter(accountId, "accountId");
            Intrinsics.checkNotNullParameter(appKey, "appKey");
            Intrinsics.checkNotNullParameter(appId, "appId");
            Intrinsics.checkNotNullParameter(pubBidRequestExtrasProvider, "pubBidRequestExtrasProvider");
            return new Params(adUnitId, adType, accountId, appKey, appId, tmaxMs, pubBidRequestExtrasProvider);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Params)) {
                return false;
            }
            Params params = (Params) other;
            return Intrinsics.areEqual(this.adUnitId, params.adUnitId) && Intrinsics.areEqual(this.adType, params.adType) && Intrinsics.areEqual(this.accountId, params.accountId) && Intrinsics.areEqual(this.appKey, params.appKey) && Intrinsics.areEqual(this.appId, params.appId) && Intrinsics.areEqual(this.tmaxMs, params.tmaxMs) && Intrinsics.areEqual(this.pubBidRequestExtrasProvider, params.pubBidRequestExtrasProvider);
        }

        @NotNull
        public final String getAccountId() {
            return this.accountId;
        }

        @NotNull
        public final AdType getAdType() {
            return this.adType;
        }

        @NotNull
        public final String getAdUnitId() {
            return this.adUnitId;
        }

        @NotNull
        public final String getAppId() {
            return this.appId;
        }

        @NotNull
        public final String getAppKey() {
            return this.appKey;
        }

        @NotNull
        public final Function0<Map<String, Object>> getPubBidRequestExtrasProvider() {
            return this.pubBidRequestExtrasProvider;
        }

        @Nullable
        public final Integer getTmaxMs() {
            return this.tmaxMs;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.adUnitId.hashCode() * 31) + this.adType.hashCode()) * 31) + this.accountId.hashCode()) * 31) + this.appKey.hashCode()) * 31) + this.appId.hashCode()) * 31;
            Integer num = this.tmaxMs;
            return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.pubBidRequestExtrasProvider.hashCode();
        }

        @NotNull
        public String toString() {
            return "Params(adUnitId=" + this.adUnitId + ", adType=" + this.adType + ", accountId=" + this.accountId + ", appKey=" + this.appKey + ", appId=" + this.appId + ", tmaxMs=" + this.tmaxMs + ", pubBidRequestExtrasProvider=" + this.pubBidRequestExtrasProvider + ')';
        }

        public /* synthetic */ Params(String str, AdType adType, String str2, String str3, String str4, Integer num, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, adType, str2, str3, str4, (i & 32) != 0 ? null : num, (i & 64) != 0 ? new Function0() { // from class: io.cloudx.sdk.internal.bid.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BidRequestProvider.Params.b();
                }
            } : function0);
        }
    }

    public /* synthetic */ BidRequestProvider(Context context, SessionMetricsTracker sessionMetricsTracker, Map map, GeoInfo geoInfo, PrivacyService privacyService, String str, MetricsTracking metricsTracking, MetricsTelemetryTracker metricsTelemetryTracker, String str2, String str3, int i, AppInfoProvider appInfoProvider, DeviceInfoProvider deviceInfoProvider, ScreenInfoProvider screenInfoProvider, ConnectionInfoProvider connectionInfoProvider, UserAgentProvider userAgentProvider, AdvertisingIdProvider advertisingIdProvider, InstallIdProvider installIdProvider, AndroidIdProvider androidIdProvider, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, sessionMetricsTracker, map, geoInfo, privacyService, str, (i2 & 64) != 0 ? null : metricsTracking, (i2 & Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE) != 0 ? null : metricsTelemetryTracker, (i2 & 256) != 0 ? "3.2.0" : str2, (i2 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str3, (i2 & 1024) != 0 ? 0 : i, (i2 & 2048) != 0 ? AppInfoProvider.INSTANCE.instance(context) : appInfoProvider, (i2 & ConstantsKt.DEFAULT_BLOCK_SIZE) != 0 ? DeviceInfoProvider.INSTANCE.instance(context) : deviceInfoProvider, (i2 & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0 ? ScreenInfoProvider.INSTANCE.instance(context) : screenInfoProvider, (i2 & 16384) != 0 ? ConnectionInfoProvider.INSTANCE.instance(context) : connectionInfoProvider, (32768 & i2) != 0 ? UserAgentProvider.INSTANCE.instance(context) : userAgentProvider, (65536 & i2) != 0 ? AdvertisingIdProvider.INSTANCE.instance(context) : advertisingIdProvider, (131072 & i2) != 0 ? InstallIdProvider.INSTANCE.instance(context) : installIdProvider, (i2 & 262144) != 0 ? AndroidIdProvider.INSTANCE.instance(context) : androidIdProvider);
    }
}
