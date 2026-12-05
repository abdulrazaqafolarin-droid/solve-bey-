package io.cloudx.sdk.internal.config;

import android.os.Bundle;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import com.vungle.ads.internal.protos.Sdk;
import io.cloudx.sdk.CloudXReward;
import io.cloudx.sdk.internal.AdNetwork;
import io.cloudx.sdk.internal.remotelog.RemoteLogConfig;
import io.cloudx.sdk.internal.telemetry.TelemetryEventsConfig;
import io.cloudx.sdk.internal.telemetry.TelemetryLogsConfig;
import io.cloudx.sdk.internal.telemetry.TelemetryMetricsConfig;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: Config.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\\\n\u0002\u0010\b\n\u0002\b\u0007\b\u0080\b\u0018\u00002\u00020\u0001:\n\u0094\u0001\u0095\u0001\u0096\u0001\u0097\u0001\u0098\u0001B\u0097\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a\u0012\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001e0\u001a\u0012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030 \u0012\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0 \u0012\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001a\u0012\u0006\u0010$\u001a\u00020%\u0012\b\b\u0002\u0010&\u001a\u00020'\u0012\b\b\u0002\u0010(\u001a\u00020)\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+\u0012\b\b\u0002\u0010,\u001a\u00020-\u0012\b\b\u0002\u0010.\u001a\u00020/\u0012\b\b\u0002\u00100\u001a\u000201\u0012\u0006\u00102\u001a\u000203\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u000105¢\u0006\u0004\b6\u00107J\t\u0010i\u001a\u00020\u0003HÆ\u0003J\t\u0010j\u001a\u00020\u0003HÆ\u0003J\t\u0010k\u001a\u00020\u0003HÆ\u0003J\t\u0010l\u001a\u00020\u0003HÆ\u0003J\t\u0010m\u001a\u00020\u0003HÆ\u0003J\t\u0010n\u001a\u00020\u0003HÆ\u0003J\t\u0010o\u001a\u00020\u0003HÆ\u0003J\t\u0010p\u001a\u00020\u0003HÆ\u0003J\t\u0010q\u001a\u00020\u0003HÆ\u0003J\t\u0010r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010x\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010|\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010~\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u007f\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001aHÆ\u0003J\u0016\u0010\u0080\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001e0\u001aHÆ\u0003J\u0010\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030 HÆ\u0003J\u0010\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\"0 HÆ\u0003J\u0016\u0010\u0083\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001aHÆ\u0003J\n\u0010\u0084\u0001\u001a\u00020%HÆ\u0003J\n\u0010\u0085\u0001\u001a\u00020'HÆ\u0003J\n\u0010\u0086\u0001\u001a\u00020)HÆ\u0003J\f\u0010\u0087\u0001\u001a\u0004\u0018\u00010+HÆ\u0003J\n\u0010\u0088\u0001\u001a\u00020-HÆ\u0003J\n\u0010\u0089\u0001\u001a\u00020/HÆ\u0003J\n\u0010\u008a\u0001\u001a\u000201HÆ\u0003J\n\u0010\u008b\u0001\u001a\u000203HÆ\u0003J\u0011\u0010\u008c\u0001\u001a\u0004\u0018\u000105HÆ\u0003¢\u0006\u0002\u0010gJÄ\u0003\u0010\u008d\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a2\u0014\b\u0002\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001e0\u001a2\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030 2\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0 2\u0014\b\u0002\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001a2\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020)2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+2\b\b\u0002\u0010,\u001a\u00020-2\b\b\u0002\u0010.\u001a\u00020/2\b\b\u0002\u00100\u001a\u0002012\b\b\u0002\u00102\u001a\u0002032\n\b\u0002\u00104\u001a\u0004\u0018\u000105HÆ\u0001¢\u0006\u0003\u0010\u008e\u0001J\u0015\u0010\u008f\u0001\u001a\u00020)2\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u000b\u0010\u0091\u0001\u001a\u00030\u0092\u0001HÖ\u0001J\n\u0010\u0093\u0001\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u00109R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u00109R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u00109R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u00109R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u00109R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u00109R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u00109R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u00109R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u00109R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u00109R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bD\u00109R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bE\u00109R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bF\u00109R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bG\u00109R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u00109R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bI\u00109R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bJ\u00109R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bK\u00109R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bL\u00109R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bM\u00109R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bN\u00109R\u001d\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a¢\u0006\b\n\u0000\u001a\u0004\bO\u0010PR\u001d\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001e0\u001a¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010PR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030 ¢\u0006\b\n\u0000\u001a\u0004\bR\u0010SR\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0 ¢\u0006\b\n\u0000\u001a\u0004\bT\u0010SR\u001d\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001a¢\u0006\b\n\u0000\u001a\u0004\bU\u0010PR\u0011\u0010$\u001a\u00020%¢\u0006\b\n\u0000\u001a\u0004\bV\u0010WR\u0011\u0010&\u001a\u00020'¢\u0006\b\n\u0000\u001a\u0004\bX\u0010YR\u0011\u0010(\u001a\u00020)¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010[R\u0013\u0010*\u001a\u0004\u0018\u00010+¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010]R\u0011\u0010,\u001a\u00020-¢\u0006\b\n\u0000\u001a\u0004\b^\u0010_R\u0011\u0010.\u001a\u00020/¢\u0006\b\n\u0000\u001a\u0004\b`\u0010aR\u0011\u00100\u001a\u000201¢\u0006\b\n\u0000\u001a\u0004\bb\u0010cR\u0011\u00102\u001a\u000203¢\u0006\b\n\u0000\u001a\u0004\bd\u0010eR\u0015\u00104\u001a\u0004\u0018\u000105¢\u0006\n\n\u0002\u0010h\u001a\u0004\bf\u0010g¨\u0006\u0099\u0001"}, d2 = {"Lio/cloudx/sdk/internal/config/Config;", "", "accountId", "", "organizationId", JsonStorageKeyNames.SESSION_ID_KEY, "appId", "accountName", "configTelemetryPayload", "auctionEndpointUrl", "trackingEndpointUrl", "winLossEndpointUrl", "geoEndpointUrl", "ilrdEndpointUrl", "sdkInitEndpointUrl", "sdkBidReqEndpointUrl", "sdkLoadSuccessEndpointUrl", "sdkLossEndpointUrl", "sdkImpressionEndpointUrl", "sdkClickEndpointUrl", "sdkRewardEndpointUrl", "sdkErrorEndpointUrl", "sdkMetricsEndpointUrl", "sdkCrashEndpointUrl", "sdkLogEndpointUrl", "bidders", "", "Lio/cloudx/sdk/internal/AdNetwork;", "Lio/cloudx/sdk/internal/config/Config$Bidder;", "adUnits", "Lio/cloudx/sdk/internal/config/Config$AdUnit;", "trackers", "", "geoHeaders", "Lio/cloudx/sdk/internal/config/Config$GeoHeader;", "winLossNotificationPayloadConfig", "metrics", "Lio/cloudx/sdk/internal/config/Config$MetricsConfig;", "deviceConfig", "Lio/cloudx/sdk/internal/config/Config$DeviceConfig;", "locationSharingEnabled", "", "remoteLogConfig", "Lio/cloudx/sdk/internal/remotelog/RemoteLogConfig;", "telemetryMetricsConfig", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetricsConfig;", "telemetryEventsConfig", "Lio/cloudx/sdk/internal/telemetry/TelemetryEventsConfig;", "telemetryLogsConfig", "Lio/cloudx/sdk/internal/telemetry/TelemetryLogsConfig;", "rawJson", "Lorg/json/JSONObject;", "serverTimeMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Lio/cloudx/sdk/internal/config/Config$MetricsConfig;Lio/cloudx/sdk/internal/config/Config$DeviceConfig;ZLio/cloudx/sdk/internal/remotelog/RemoteLogConfig;Lio/cloudx/sdk/internal/telemetry/TelemetryMetricsConfig;Lio/cloudx/sdk/internal/telemetry/TelemetryEventsConfig;Lio/cloudx/sdk/internal/telemetry/TelemetryLogsConfig;Lorg/json/JSONObject;Ljava/lang/Long;)V", "getAccountId", "()Ljava/lang/String;", "getOrganizationId", "getSessionId", "getAppId", "getAccountName", "getConfigTelemetryPayload", "getAuctionEndpointUrl", "getTrackingEndpointUrl", "getWinLossEndpointUrl", "getGeoEndpointUrl", "getIlrdEndpointUrl", "getSdkInitEndpointUrl", "getSdkBidReqEndpointUrl", "getSdkLoadSuccessEndpointUrl", "getSdkLossEndpointUrl", "getSdkImpressionEndpointUrl", "getSdkClickEndpointUrl", "getSdkRewardEndpointUrl", "getSdkErrorEndpointUrl", "getSdkMetricsEndpointUrl", "getSdkCrashEndpointUrl", "getSdkLogEndpointUrl", "getBidders", "()Ljava/util/Map;", "getAdUnits", "getTrackers", "()Ljava/util/List;", "getGeoHeaders", "getWinLossNotificationPayloadConfig", "getMetrics", "()Lio/cloudx/sdk/internal/config/Config$MetricsConfig;", "getDeviceConfig", "()Lio/cloudx/sdk/internal/config/Config$DeviceConfig;", "getLocationSharingEnabled", "()Z", "getRemoteLogConfig", "()Lio/cloudx/sdk/internal/remotelog/RemoteLogConfig;", "getTelemetryMetricsConfig", "()Lio/cloudx/sdk/internal/telemetry/TelemetryMetricsConfig;", "getTelemetryEventsConfig", "()Lio/cloudx/sdk/internal/telemetry/TelemetryEventsConfig;", "getTelemetryLogsConfig", "()Lio/cloudx/sdk/internal/telemetry/TelemetryLogsConfig;", "getRawJson", "()Lorg/json/JSONObject;", "getServerTimeMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Lio/cloudx/sdk/internal/config/Config$MetricsConfig;Lio/cloudx/sdk/internal/config/Config$DeviceConfig;ZLio/cloudx/sdk/internal/remotelog/RemoteLogConfig;Lio/cloudx/sdk/internal/telemetry/TelemetryMetricsConfig;Lio/cloudx/sdk/internal/telemetry/TelemetryEventsConfig;Lio/cloudx/sdk/internal/telemetry/TelemetryLogsConfig;Lorg/json/JSONObject;Ljava/lang/Long;)Lio/cloudx/sdk/internal/config/Config;", "equals", "other", "hashCode", "", "toString", "Bidder", "AdUnit", "GeoHeader", "MetricsConfig", "DeviceConfig", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Config {

    @NotNull
    private final String accountId;

    @NotNull
    private final String accountName;

    @NotNull
    private final Map<String, AdUnit> adUnits;

    @NotNull
    private final String appId;

    @NotNull
    private final String auctionEndpointUrl;

    @NotNull
    private final Map<AdNetwork, Bidder> bidders;

    @NotNull
    private final String configTelemetryPayload;

    @NotNull
    private final DeviceConfig deviceConfig;

    @NotNull
    private final String geoEndpointUrl;

    @NotNull
    private final List<GeoHeader> geoHeaders;

    @Nullable
    private final String ilrdEndpointUrl;
    private final boolean locationSharingEnabled;

    @NotNull
    private final MetricsConfig metrics;

    @NotNull
    private final String organizationId;

    @NotNull
    private final JSONObject rawJson;

    @Nullable
    private final RemoteLogConfig remoteLogConfig;

    @Nullable
    private final String sdkBidReqEndpointUrl;

    @Nullable
    private final String sdkClickEndpointUrl;

    @Nullable
    private final String sdkCrashEndpointUrl;

    @Nullable
    private final String sdkErrorEndpointUrl;

    @Nullable
    private final String sdkImpressionEndpointUrl;

    @Nullable
    private final String sdkInitEndpointUrl;

    @Nullable
    private final String sdkLoadSuccessEndpointUrl;

    @Nullable
    private final String sdkLogEndpointUrl;

    @Nullable
    private final String sdkLossEndpointUrl;

    @Nullable
    private final String sdkMetricsEndpointUrl;

    @Nullable
    private final String sdkRewardEndpointUrl;

    @Nullable
    private final Long serverTimeMs;

    @NotNull
    private final String sessionId;

    @NotNull
    private final TelemetryEventsConfig telemetryEventsConfig;

    @NotNull
    private final TelemetryLogsConfig telemetryLogsConfig;

    @NotNull
    private final TelemetryMetricsConfig telemetryMetricsConfig;

    @NotNull
    private final List<String> trackers;

    @NotNull
    private final String trackingEndpointUrl;

    @NotNull
    private final String winLossEndpointUrl;

    @NotNull
    private final Map<String, String> winLossNotificationPayloadConfig;

    /* JADX INFO: compiled from: Config.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0019\u001a\u001b\u001cB5\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014\u0082\u0001\u0004\u001d\u001e\u001f ¨\u0006!"}, d2 = {"Lio/cloudx/sdk/internal/config/Config$AdUnit;", "", "", "id", MediationMetaData.KEY_NAME, "", "bidResponseTimeoutMillis", "adapterLoadTimeoutMillis", "bidRequestMaxRetries", "<init>", "(Ljava/lang/String;Ljava/lang/String;III)V", "a", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "b", "getName", "c", "I", "getBidResponseTimeoutMillis", "()I", "d", "getAdapterLoadTimeoutMillis", "e", "getBidRequestMaxRetries", "Banner", "Interstitial", "Rewarded", "Native", "Lio/cloudx/sdk/internal/config/Config$AdUnit$Banner;", "Lio/cloudx/sdk/internal/config/Config$AdUnit$Interstitial;", "Lio/cloudx/sdk/internal/config/Config$AdUnit$Native;", "Lio/cloudx/sdk/internal/config/Config$AdUnit$Rewarded;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class AdUnit {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        public final String name;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final int bidResponseTimeoutMillis;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final int adapterLoadTimeoutMillis;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final int bidRequestMaxRetries;

        /* JADX INFO: compiled from: Config.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0010\u0011B=\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\u0082\u0001\u0002\u0012\u0013¨\u0006\u0014"}, d2 = {"Lio/cloudx/sdk/internal/config/Config$AdUnit$Banner;", "Lio/cloudx/sdk/internal/config/Config$AdUnit;", "", "id", MediationMetaData.KEY_NAME, "", "bidResponseTimeoutMillis", "adapterLoadTimeoutMillis", "bidRequestMaxRetries", "refreshRateMillis", "<init>", "(Ljava/lang/String;Ljava/lang/String;IIII)V", "f", "I", "getRefreshRateMillis", "()I", "Standard", "MREC", "Lio/cloudx/sdk/internal/config/Config$AdUnit$Banner$MREC;", "Lio/cloudx/sdk/internal/config/Config$AdUnit$Banner$Standard;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static abstract class Banner extends AdUnit {

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            public final int refreshRateMillis;

            /* JADX INFO: compiled from: Config.kt */
            @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lio/cloudx/sdk/internal/config/Config$AdUnit$Banner$MREC;", "Lio/cloudx/sdk/internal/config/Config$AdUnit$Banner;", "id", "", MediationMetaData.KEY_NAME, "bidResponseTimeoutMillis", "", "adapterLoadTimeoutMillis", "bidRequestMaxRetries", "refreshRateMillis", "<init>", "(Ljava/lang/String;Ljava/lang/String;IIII)V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class MREC extends Banner {
                public /* synthetic */ MREC(String str, String str2, int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, (i5 & 2) != 0 ? null : str2, i, i2, i3, i4);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public MREC(@NotNull String id, @Nullable String str, int i, int i2, int i3, int i4) {
                    super(id, str, i, i2, i3, i4, null);
                    Intrinsics.checkNotNullParameter(id, "id");
                }
            }

            /* JADX INFO: compiled from: Config.kt */
            @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lio/cloudx/sdk/internal/config/Config$AdUnit$Banner$Standard;", "Lio/cloudx/sdk/internal/config/Config$AdUnit$Banner;", "id", "", MediationMetaData.KEY_NAME, "bidResponseTimeoutMillis", "", "adapterLoadTimeoutMillis", "bidRequestMaxRetries", "refreshRateMillis", "<init>", "(Ljava/lang/String;Ljava/lang/String;IIII)V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class Standard extends Banner {
                public /* synthetic */ Standard(String str, String str2, int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, (i5 & 2) != 0 ? null : str2, i, i2, i3, i4);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Standard(@NotNull String id, @Nullable String str, int i, int i2, int i3, int i4) {
                    super(id, str, i, i2, i3, i4, null);
                    Intrinsics.checkNotNullParameter(id, "id");
                }
            }

            public /* synthetic */ Banner(String str, String str2, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, i, i2, i3, i4);
            }

            public final int getRefreshRateMillis() {
                return this.refreshRateMillis;
            }

            public /* synthetic */ Banner(String str, String str2, int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i5 & 2) != 0 ? null : str2, i, i2, i3, i4, null);
            }

            public Banner(String str, String str2, int i, int i2, int i3, int i4) {
                super(str, str2, i, i2, i3, null);
                this.refreshRateMillis = i4;
            }
        }

        /* JADX INFO: compiled from: Config.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lio/cloudx/sdk/internal/config/Config$AdUnit$Interstitial;", "Lio/cloudx/sdk/internal/config/Config$AdUnit;", "id", "", MediationMetaData.KEY_NAME, "bidResponseTimeoutMillis", "", "adapterLoadTimeoutMillis", "bidRequestMaxRetries", "<init>", "(Ljava/lang/String;Ljava/lang/String;III)V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Interstitial extends AdUnit {
            public /* synthetic */ Interstitial(String str, String str2, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i4 & 2) != 0 ? null : str2, i, i2, i3);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Interstitial(@NotNull String id, @Nullable String str, int i, int i2, int i3) {
                super(id, str, i, i2, i3, null);
                Intrinsics.checkNotNullParameter(id, "id");
            }
        }

        /* JADX INFO: compiled from: Config.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lio/cloudx/sdk/internal/config/Config$AdUnit$Native;", "Lio/cloudx/sdk/internal/config/Config$AdUnit;", "id", "", MediationMetaData.KEY_NAME, "bidResponseTimeoutMillis", "", "adapterLoadTimeoutMillis", "bidRequestMaxRetries", "<init>", "(Ljava/lang/String;Ljava/lang/String;III)V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Native extends AdUnit {
            public /* synthetic */ Native(String str, String str2, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i4 & 2) != 0 ? null : str2, i, i2, i3);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Native(@NotNull String id, @Nullable String str, int i, int i2, int i3) {
                super(id, str, i, i2, i3, null);
                Intrinsics.checkNotNullParameter(id, "id");
            }
        }

        /* JADX INFO: compiled from: Config.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lio/cloudx/sdk/internal/config/Config$AdUnit$Rewarded;", "Lio/cloudx/sdk/internal/config/Config$AdUnit;", "", "id", MediationMetaData.KEY_NAME, "", "bidResponseTimeoutMillis", "adapterLoadTimeoutMillis", "bidRequestMaxRetries", "Lio/cloudx/sdk/CloudXReward;", "reward", "<init>", "(Ljava/lang/String;Ljava/lang/String;IIILio/cloudx/sdk/CloudXReward;)V", "f", "Lio/cloudx/sdk/CloudXReward;", "getReward", "()Lio/cloudx/sdk/CloudXReward;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Rewarded extends AdUnit {

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            @NotNull
            public final CloudXReward reward;

            public /* synthetic */ Rewarded(String str, String str2, int i, int i2, int i3, CloudXReward cloudXReward, int i4, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i4 & 2) != 0 ? null : str2, i, i2, i3, cloudXReward);
            }

            @NotNull
            public final CloudXReward getReward() {
                return this.reward;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Rewarded(@NotNull String id, @Nullable String str, int i, int i2, int i3, @NotNull CloudXReward reward) {
                super(id, str, i, i2, i3, null);
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(reward, "reward");
                this.reward = reward;
            }
        }

        public /* synthetic */ AdUnit(String str, String str2, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, i, i2, i3);
        }

        public final int getAdapterLoadTimeoutMillis() {
            return this.adapterLoadTimeoutMillis;
        }

        public final int getBidRequestMaxRetries() {
            return this.bidRequestMaxRetries;
        }

        public final int getBidResponseTimeoutMillis() {
            return this.bidResponseTimeoutMillis;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @Nullable
        public final String getName() {
            return this.name;
        }

        public AdUnit(String str, String str2, int i, int i2, int i3) {
            this.id = str;
            this.name = str2;
            this.bidResponseTimeoutMillis = i;
            this.adapterLoadTimeoutMillis = i2;
            this.bidRequestMaxRetries = i3;
        }

        public /* synthetic */ AdUnit(String str, String str2, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i4 & 2) != 0 ? null : str2, i, i2, i3, null);
        }
    }

    /* JADX INFO: compiled from: Config.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\tJ\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, d2 = {"Lio/cloudx/sdk/internal/config/Config$DeviceConfig;", "", "", "test", "", "debug", "<init>", "(IZ)V", "component1", "()I", "component2", "()Z", "copy", "(IZ)Lio/cloudx/sdk/internal/config/Config$DeviceConfig;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getTest", "b", "Z", "getDebug", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DeviceConfig {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int test;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean debug;

        /* JADX WARN: Multi-variable type inference failed */
        public DeviceConfig() {
            this(0, 0 == true ? 1 : 0, 3, null);
        }

        public static /* synthetic */ DeviceConfig copy$default(DeviceConfig deviceConfig, int i, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = deviceConfig.test;
            }
            if ((i2 & 2) != 0) {
                z = deviceConfig.debug;
            }
            return deviceConfig.copy(i, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTest() {
            return this.test;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getDebug() {
            return this.debug;
        }

        @NotNull
        public final DeviceConfig copy(int test, boolean debug) {
            return new DeviceConfig(test, debug);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeviceConfig)) {
                return false;
            }
            DeviceConfig deviceConfig = (DeviceConfig) other;
            return this.test == deviceConfig.test && this.debug == deviceConfig.debug;
        }

        public final boolean getDebug() {
            return this.debug;
        }

        public final int getTest() {
            return this.test;
        }

        public int hashCode() {
            return (Integer.hashCode(this.test) * 31) + Boolean.hashCode(this.debug);
        }

        @NotNull
        public String toString() {
            return "DeviceConfig(test=" + this.test + ", debug=" + this.debug + ')';
        }

        public DeviceConfig(int i, boolean z) {
            this.test = i;
            this.debug = z;
        }

        public /* synthetic */ DeviceConfig(int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? false : z);
        }
    }

    /* JADX INFO: compiled from: Config.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\b¨\u0006\u0019"}, d2 = {"Lio/cloudx/sdk/internal/config/Config$GeoHeader;", "", "", "source", "target", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lio/cloudx/sdk/internal/config/Config$GeoHeader;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getSource", "b", "getTarget", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class GeoHeader {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String source;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String target;

        public GeoHeader(@NotNull String source, @NotNull String target) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(target, "target");
            this.source = source;
            this.target = target;
        }

        public static /* synthetic */ GeoHeader copy$default(GeoHeader geoHeader, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = geoHeader.source;
            }
            if ((i & 2) != 0) {
                str2 = geoHeader.target;
            }
            return geoHeader.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTarget() {
            return this.target;
        }

        @NotNull
        public final GeoHeader copy(@NotNull String source, @NotNull String target) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(target, "target");
            return new GeoHeader(source, target);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GeoHeader)) {
                return false;
            }
            GeoHeader geoHeader = (GeoHeader) other;
            return Intrinsics.areEqual(this.source, geoHeader.source) && Intrinsics.areEqual(this.target, geoHeader.target);
        }

        @NotNull
        public final String getSource() {
            return this.source;
        }

        @NotNull
        public final String getTarget() {
            return this.target;
        }

        public int hashCode() {
            return (this.source.hashCode() * 31) + this.target.hashCode();
        }

        @NotNull
        public String toString() {
            return "GeoHeader(source=" + this.source + ", target=" + this.target + ')';
        }
    }

    /* JADX INFO: compiled from: Config.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\u000e\n\u0002\b%\b\u0086\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001cJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001cJ\u0012\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b \u0010\u001cJ\u0012\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b!\u0010\u001cJ\u0012\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\"\u0010\u001cJ\u0012\u0010#\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b#\u0010\u001cJ\u0012\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b$\u0010\u001cJ\u0012\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b%\u0010\u001cJ¦\u0001\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b+\u0010\u0018J\u001a\u0010-\u001a\u00020\b2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u0010\u001aR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010\u001cR\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b;\u00109\u001a\u0004\b<\u0010\u001cR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b=\u00109\u001a\u0004\b>\u0010\u001cR\u0019\u0010\f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b?\u00109\u001a\u0004\b@\u0010\u001cR\u0019\u0010\r\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bA\u00109\u001a\u0004\bB\u0010\u001cR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bC\u00109\u001a\u0004\bD\u0010\u001cR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bE\u00109\u001a\u0004\bF\u0010\u001cR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bG\u00109\u001a\u0004\bH\u0010\u001cR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bI\u00109\u001a\u0004\bJ\u0010\u001cR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bK\u00109\u001a\u0004\bL\u0010\u001c¨\u0006M"}, d2 = {"Lio/cloudx/sdk/internal/config/Config$MetricsConfig;", "", "", "sendIntervalSeconds", "", "maxQueueSize", "", "sampleRate", "", "sdkApiCallsEnabled", "networkCallsEnabled", "networkCallsBidReqEnabled", "networkCallsInitSdkReqEnabled", "networkCallsGeoReqEnabled", "networkCallsAdapterInitEnabled", "networkCallsAdapterLoadEnabled", "networkCallsAdapterErrorEnabled", "networkCallsTimeToFirstAdEnabled", "networkCallsBidTokenEnabled", "<init>", "(JIDLjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "component1", "()J", "component2", "()I", "component3", "()D", "component4", "()Ljava/lang/Boolean;", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(JIDLjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lio/cloudx/sdk/internal/config/Config$MetricsConfig;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getSendIntervalSeconds", "b", "I", "getMaxQueueSize", "c", "D", "getSampleRate", "d", "Ljava/lang/Boolean;", "getSdkApiCallsEnabled", "e", "getNetworkCallsEnabled", "f", "getNetworkCallsBidReqEnabled", "g", "getNetworkCallsInitSdkReqEnabled", "h", "getNetworkCallsGeoReqEnabled", "i", "getNetworkCallsAdapterInitEnabled", "j", "getNetworkCallsAdapterLoadEnabled", "k", "getNetworkCallsAdapterErrorEnabled", "l", "getNetworkCallsTimeToFirstAdEnabled", "m", "getNetworkCallsBidTokenEnabled", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class MetricsConfig {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long sendIntervalSeconds;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int maxQueueSize;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final double sampleRate;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @Nullable
        public final Boolean sdkApiCallsEnabled;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @Nullable
        public final Boolean networkCallsEnabled;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        @Nullable
        public final Boolean networkCallsBidReqEnabled;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @Nullable
        public final Boolean networkCallsInitSdkReqEnabled;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        @Nullable
        public final Boolean networkCallsGeoReqEnabled;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        @Nullable
        public final Boolean networkCallsAdapterInitEnabled;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        @Nullable
        public final Boolean networkCallsAdapterLoadEnabled;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        @Nullable
        public final Boolean networkCallsAdapterErrorEnabled;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        @Nullable
        public final Boolean networkCallsTimeToFirstAdEnabled;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        @Nullable
        public final Boolean networkCallsBidTokenEnabled;

        public MetricsConfig() {
            this(0L, 0, 0.0d, null, null, null, null, null, null, null, null, null, null, 8191, null);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getSendIntervalSeconds() {
            return this.sendIntervalSeconds;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final Boolean getNetworkCallsAdapterLoadEnabled() {
            return this.networkCallsAdapterLoadEnabled;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final Boolean getNetworkCallsAdapterErrorEnabled() {
            return this.networkCallsAdapterErrorEnabled;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final Boolean getNetworkCallsTimeToFirstAdEnabled() {
            return this.networkCallsTimeToFirstAdEnabled;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final Boolean getNetworkCallsBidTokenEnabled() {
            return this.networkCallsBidTokenEnabled;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getMaxQueueSize() {
            return this.maxQueueSize;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final double getSampleRate() {
            return this.sampleRate;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Boolean getSdkApiCallsEnabled() {
            return this.sdkApiCallsEnabled;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Boolean getNetworkCallsEnabled() {
            return this.networkCallsEnabled;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Boolean getNetworkCallsBidReqEnabled() {
            return this.networkCallsBidReqEnabled;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Boolean getNetworkCallsInitSdkReqEnabled() {
            return this.networkCallsInitSdkReqEnabled;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Boolean getNetworkCallsGeoReqEnabled() {
            return this.networkCallsGeoReqEnabled;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final Boolean getNetworkCallsAdapterInitEnabled() {
            return this.networkCallsAdapterInitEnabled;
        }

        @NotNull
        public final MetricsConfig copy(long sendIntervalSeconds, int maxQueueSize, double sampleRate, @Nullable Boolean sdkApiCallsEnabled, @Nullable Boolean networkCallsEnabled, @Nullable Boolean networkCallsBidReqEnabled, @Nullable Boolean networkCallsInitSdkReqEnabled, @Nullable Boolean networkCallsGeoReqEnabled, @Nullable Boolean networkCallsAdapterInitEnabled, @Nullable Boolean networkCallsAdapterLoadEnabled, @Nullable Boolean networkCallsAdapterErrorEnabled, @Nullable Boolean networkCallsTimeToFirstAdEnabled, @Nullable Boolean networkCallsBidTokenEnabled) {
            return new MetricsConfig(sendIntervalSeconds, maxQueueSize, sampleRate, sdkApiCallsEnabled, networkCallsEnabled, networkCallsBidReqEnabled, networkCallsInitSdkReqEnabled, networkCallsGeoReqEnabled, networkCallsAdapterInitEnabled, networkCallsAdapterLoadEnabled, networkCallsAdapterErrorEnabled, networkCallsTimeToFirstAdEnabled, networkCallsBidTokenEnabled);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MetricsConfig)) {
                return false;
            }
            MetricsConfig metricsConfig = (MetricsConfig) other;
            return this.sendIntervalSeconds == metricsConfig.sendIntervalSeconds && this.maxQueueSize == metricsConfig.maxQueueSize && Double.compare(this.sampleRate, metricsConfig.sampleRate) == 0 && Intrinsics.areEqual(this.sdkApiCallsEnabled, metricsConfig.sdkApiCallsEnabled) && Intrinsics.areEqual(this.networkCallsEnabled, metricsConfig.networkCallsEnabled) && Intrinsics.areEqual(this.networkCallsBidReqEnabled, metricsConfig.networkCallsBidReqEnabled) && Intrinsics.areEqual(this.networkCallsInitSdkReqEnabled, metricsConfig.networkCallsInitSdkReqEnabled) && Intrinsics.areEqual(this.networkCallsGeoReqEnabled, metricsConfig.networkCallsGeoReqEnabled) && Intrinsics.areEqual(this.networkCallsAdapterInitEnabled, metricsConfig.networkCallsAdapterInitEnabled) && Intrinsics.areEqual(this.networkCallsAdapterLoadEnabled, metricsConfig.networkCallsAdapterLoadEnabled) && Intrinsics.areEqual(this.networkCallsAdapterErrorEnabled, metricsConfig.networkCallsAdapterErrorEnabled) && Intrinsics.areEqual(this.networkCallsTimeToFirstAdEnabled, metricsConfig.networkCallsTimeToFirstAdEnabled) && Intrinsics.areEqual(this.networkCallsBidTokenEnabled, metricsConfig.networkCallsBidTokenEnabled);
        }

        public final int getMaxQueueSize() {
            return this.maxQueueSize;
        }

        @Nullable
        public final Boolean getNetworkCallsAdapterErrorEnabled() {
            return this.networkCallsAdapterErrorEnabled;
        }

        @Nullable
        public final Boolean getNetworkCallsAdapterInitEnabled() {
            return this.networkCallsAdapterInitEnabled;
        }

        @Nullable
        public final Boolean getNetworkCallsAdapterLoadEnabled() {
            return this.networkCallsAdapterLoadEnabled;
        }

        @Nullable
        public final Boolean getNetworkCallsBidReqEnabled() {
            return this.networkCallsBidReqEnabled;
        }

        @Nullable
        public final Boolean getNetworkCallsBidTokenEnabled() {
            return this.networkCallsBidTokenEnabled;
        }

        @Nullable
        public final Boolean getNetworkCallsEnabled() {
            return this.networkCallsEnabled;
        }

        @Nullable
        public final Boolean getNetworkCallsGeoReqEnabled() {
            return this.networkCallsGeoReqEnabled;
        }

        @Nullable
        public final Boolean getNetworkCallsInitSdkReqEnabled() {
            return this.networkCallsInitSdkReqEnabled;
        }

        @Nullable
        public final Boolean getNetworkCallsTimeToFirstAdEnabled() {
            return this.networkCallsTimeToFirstAdEnabled;
        }

        public final double getSampleRate() {
            return this.sampleRate;
        }

        @Nullable
        public final Boolean getSdkApiCallsEnabled() {
            return this.sdkApiCallsEnabled;
        }

        public final long getSendIntervalSeconds() {
            return this.sendIntervalSeconds;
        }

        public int hashCode() {
            int iHashCode = ((((Long.hashCode(this.sendIntervalSeconds) * 31) + Integer.hashCode(this.maxQueueSize)) * 31) + Double.hashCode(this.sampleRate)) * 31;
            Boolean bool = this.sdkApiCallsEnabled;
            int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
            Boolean bool2 = this.networkCallsEnabled;
            int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            Boolean bool3 = this.networkCallsBidReqEnabled;
            int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
            Boolean bool4 = this.networkCallsInitSdkReqEnabled;
            int iHashCode5 = (iHashCode4 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
            Boolean bool5 = this.networkCallsGeoReqEnabled;
            int iHashCode6 = (iHashCode5 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
            Boolean bool6 = this.networkCallsAdapterInitEnabled;
            int iHashCode7 = (iHashCode6 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
            Boolean bool7 = this.networkCallsAdapterLoadEnabled;
            int iHashCode8 = (iHashCode7 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
            Boolean bool8 = this.networkCallsAdapterErrorEnabled;
            int iHashCode9 = (iHashCode8 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
            Boolean bool9 = this.networkCallsTimeToFirstAdEnabled;
            int iHashCode10 = (iHashCode9 + (bool9 == null ? 0 : bool9.hashCode())) * 31;
            Boolean bool10 = this.networkCallsBidTokenEnabled;
            return iHashCode10 + (bool10 != null ? bool10.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MetricsConfig(sendIntervalSeconds=" + this.sendIntervalSeconds + ", maxQueueSize=" + this.maxQueueSize + ", sampleRate=" + this.sampleRate + ", sdkApiCallsEnabled=" + this.sdkApiCallsEnabled + ", networkCallsEnabled=" + this.networkCallsEnabled + ", networkCallsBidReqEnabled=" + this.networkCallsBidReqEnabled + ", networkCallsInitSdkReqEnabled=" + this.networkCallsInitSdkReqEnabled + ", networkCallsGeoReqEnabled=" + this.networkCallsGeoReqEnabled + ", networkCallsAdapterInitEnabled=" + this.networkCallsAdapterInitEnabled + ", networkCallsAdapterLoadEnabled=" + this.networkCallsAdapterLoadEnabled + ", networkCallsAdapterErrorEnabled=" + this.networkCallsAdapterErrorEnabled + ", networkCallsTimeToFirstAdEnabled=" + this.networkCallsTimeToFirstAdEnabled + ", networkCallsBidTokenEnabled=" + this.networkCallsBidTokenEnabled + ')';
        }

        public MetricsConfig(long j, int i, double d, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable Boolean bool5, @Nullable Boolean bool6, @Nullable Boolean bool7, @Nullable Boolean bool8, @Nullable Boolean bool9, @Nullable Boolean bool10) {
            this.sendIntervalSeconds = j;
            this.maxQueueSize = i;
            this.sampleRate = d;
            this.sdkApiCallsEnabled = bool;
            this.networkCallsEnabled = bool2;
            this.networkCallsBidReqEnabled = bool3;
            this.networkCallsInitSdkReqEnabled = bool4;
            this.networkCallsGeoReqEnabled = bool5;
            this.networkCallsAdapterInitEnabled = bool6;
            this.networkCallsAdapterLoadEnabled = bool7;
            this.networkCallsAdapterErrorEnabled = bool8;
            this.networkCallsTimeToFirstAdEnabled = bool9;
            this.networkCallsBidTokenEnabled = bool10;
        }

        public /* synthetic */ MetricsConfig(long j, int i, double d, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 60L : j, (i2 & 2) != 0 ? 300 : i, (i2 & 4) != 0 ? 1.0d : d, (i2 & 8) != 0 ? null : bool, (i2 & 16) != 0 ? null : bool2, (i2 & 32) != 0 ? null : bool3, (i2 & 64) != 0 ? null : bool4, (i2 & Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE) != 0 ? null : bool5, (i2 & 256) != 0 ? null : bool6, (i2 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : bool7, (i2 & 1024) != 0 ? null : bool8, (i2 & 2048) != 0 ? null : bool9, (i2 & ConstantsKt.DEFAULT_BLOCK_SIZE) == 0 ? bool10 : null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Config(@NotNull String accountId, @NotNull String organizationId, @NotNull String sessionId, @NotNull String appId, @NotNull String accountName, @NotNull String configTelemetryPayload, @NotNull String auctionEndpointUrl, @NotNull String trackingEndpointUrl, @NotNull String winLossEndpointUrl, @NotNull String geoEndpointUrl, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @NotNull Map<AdNetwork, Bidder> bidders, @NotNull Map<String, ? extends AdUnit> adUnits, @NotNull List<String> trackers, @NotNull List<GeoHeader> geoHeaders, @NotNull Map<String, String> winLossNotificationPayloadConfig, @NotNull MetricsConfig metrics, @NotNull DeviceConfig deviceConfig, boolean z, @Nullable RemoteLogConfig remoteLogConfig, @NotNull TelemetryMetricsConfig telemetryMetricsConfig, @NotNull TelemetryEventsConfig telemetryEventsConfig, @NotNull TelemetryLogsConfig telemetryLogsConfig, @NotNull JSONObject rawJson, @Nullable Long l) {
        Intrinsics.checkNotNullParameter(accountId, "accountId");
        Intrinsics.checkNotNullParameter(organizationId, "organizationId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(accountName, "accountName");
        Intrinsics.checkNotNullParameter(configTelemetryPayload, "configTelemetryPayload");
        Intrinsics.checkNotNullParameter(auctionEndpointUrl, "auctionEndpointUrl");
        Intrinsics.checkNotNullParameter(trackingEndpointUrl, "trackingEndpointUrl");
        Intrinsics.checkNotNullParameter(winLossEndpointUrl, "winLossEndpointUrl");
        Intrinsics.checkNotNullParameter(geoEndpointUrl, "geoEndpointUrl");
        Intrinsics.checkNotNullParameter(bidders, "bidders");
        Intrinsics.checkNotNullParameter(adUnits, "adUnits");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(geoHeaders, "geoHeaders");
        Intrinsics.checkNotNullParameter(winLossNotificationPayloadConfig, "winLossNotificationPayloadConfig");
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        Intrinsics.checkNotNullParameter(deviceConfig, "deviceConfig");
        Intrinsics.checkNotNullParameter(telemetryMetricsConfig, "telemetryMetricsConfig");
        Intrinsics.checkNotNullParameter(telemetryEventsConfig, "telemetryEventsConfig");
        Intrinsics.checkNotNullParameter(telemetryLogsConfig, "telemetryLogsConfig");
        Intrinsics.checkNotNullParameter(rawJson, "rawJson");
        this.accountId = accountId;
        this.organizationId = organizationId;
        this.sessionId = sessionId;
        this.appId = appId;
        this.accountName = accountName;
        this.configTelemetryPayload = configTelemetryPayload;
        this.auctionEndpointUrl = auctionEndpointUrl;
        this.trackingEndpointUrl = trackingEndpointUrl;
        this.winLossEndpointUrl = winLossEndpointUrl;
        this.geoEndpointUrl = geoEndpointUrl;
        this.ilrdEndpointUrl = str;
        this.sdkInitEndpointUrl = str2;
        this.sdkBidReqEndpointUrl = str3;
        this.sdkLoadSuccessEndpointUrl = str4;
        this.sdkLossEndpointUrl = str5;
        this.sdkImpressionEndpointUrl = str6;
        this.sdkClickEndpointUrl = str7;
        this.sdkRewardEndpointUrl = str8;
        this.sdkErrorEndpointUrl = str9;
        this.sdkMetricsEndpointUrl = str10;
        this.sdkCrashEndpointUrl = str11;
        this.sdkLogEndpointUrl = str12;
        this.bidders = bidders;
        this.adUnits = adUnits;
        this.trackers = trackers;
        this.geoHeaders = geoHeaders;
        this.winLossNotificationPayloadConfig = winLossNotificationPayloadConfig;
        this.metrics = metrics;
        this.deviceConfig = deviceConfig;
        this.locationSharingEnabled = z;
        this.remoteLogConfig = remoteLogConfig;
        this.telemetryMetricsConfig = telemetryMetricsConfig;
        this.telemetryEventsConfig = telemetryEventsConfig;
        this.telemetryLogsConfig = telemetryLogsConfig;
        this.rawJson = rawJson;
        this.serverTimeMs = l;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccountId() {
        return this.accountId;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getGeoEndpointUrl() {
        return this.geoEndpointUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getIlrdEndpointUrl() {
        return this.ilrdEndpointUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getSdkInitEndpointUrl() {
        return this.sdkInitEndpointUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getSdkBidReqEndpointUrl() {
        return this.sdkBidReqEndpointUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getSdkLoadSuccessEndpointUrl() {
        return this.sdkLoadSuccessEndpointUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getSdkLossEndpointUrl() {
        return this.sdkLossEndpointUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getSdkImpressionEndpointUrl() {
        return this.sdkImpressionEndpointUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getSdkClickEndpointUrl() {
        return this.sdkClickEndpointUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getSdkRewardEndpointUrl() {
        return this.sdkRewardEndpointUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getSdkErrorEndpointUrl() {
        return this.sdkErrorEndpointUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrganizationId() {
        return this.organizationId;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getSdkMetricsEndpointUrl() {
        return this.sdkMetricsEndpointUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getSdkCrashEndpointUrl() {
        return this.sdkCrashEndpointUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getSdkLogEndpointUrl() {
        return this.sdkLogEndpointUrl;
    }

    @NotNull
    public final Map<AdNetwork, Bidder> component23() {
        return this.bidders;
    }

    @NotNull
    public final Map<String, AdUnit> component24() {
        return this.adUnits;
    }

    @NotNull
    public final List<String> component25() {
        return this.trackers;
    }

    @NotNull
    public final List<GeoHeader> component26() {
        return this.geoHeaders;
    }

    @NotNull
    public final Map<String, String> component27() {
        return this.winLossNotificationPayloadConfig;
    }

    @NotNull
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final MetricsConfig getMetrics() {
        return this.metrics;
    }

    @NotNull
    /* JADX INFO: renamed from: component29, reason: from getter */
    public final DeviceConfig getDeviceConfig() {
        return this.deviceConfig;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final boolean getLocationSharingEnabled() {
        return this.locationSharingEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component31, reason: from getter */
    public final RemoteLogConfig getRemoteLogConfig() {
        return this.remoteLogConfig;
    }

    @NotNull
    /* JADX INFO: renamed from: component32, reason: from getter */
    public final TelemetryMetricsConfig getTelemetryMetricsConfig() {
        return this.telemetryMetricsConfig;
    }

    @NotNull
    /* JADX INFO: renamed from: component33, reason: from getter */
    public final TelemetryEventsConfig getTelemetryEventsConfig() {
        return this.telemetryEventsConfig;
    }

    @NotNull
    /* JADX INFO: renamed from: component34, reason: from getter */
    public final TelemetryLogsConfig getTelemetryLogsConfig() {
        return this.telemetryLogsConfig;
    }

    @NotNull
    /* JADX INFO: renamed from: component35, reason: from getter */
    public final JSONObject getRawJson() {
        return this.rawJson;
    }

    @Nullable
    /* JADX INFO: renamed from: component36, reason: from getter */
    public final Long getServerTimeMs() {
        return this.serverTimeMs;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAccountName() {
        return this.accountName;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getConfigTelemetryPayload() {
        return this.configTelemetryPayload;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAuctionEndpointUrl() {
        return this.auctionEndpointUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTrackingEndpointUrl() {
        return this.trackingEndpointUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getWinLossEndpointUrl() {
        return this.winLossEndpointUrl;
    }

    @NotNull
    public final Config copy(@NotNull String accountId, @NotNull String organizationId, @NotNull String sessionId, @NotNull String appId, @NotNull String accountName, @NotNull String configTelemetryPayload, @NotNull String auctionEndpointUrl, @NotNull String trackingEndpointUrl, @NotNull String winLossEndpointUrl, @NotNull String geoEndpointUrl, @Nullable String ilrdEndpointUrl, @Nullable String sdkInitEndpointUrl, @Nullable String sdkBidReqEndpointUrl, @Nullable String sdkLoadSuccessEndpointUrl, @Nullable String sdkLossEndpointUrl, @Nullable String sdkImpressionEndpointUrl, @Nullable String sdkClickEndpointUrl, @Nullable String sdkRewardEndpointUrl, @Nullable String sdkErrorEndpointUrl, @Nullable String sdkMetricsEndpointUrl, @Nullable String sdkCrashEndpointUrl, @Nullable String sdkLogEndpointUrl, @NotNull Map<AdNetwork, Bidder> bidders, @NotNull Map<String, ? extends AdUnit> adUnits, @NotNull List<String> trackers, @NotNull List<GeoHeader> geoHeaders, @NotNull Map<String, String> winLossNotificationPayloadConfig, @NotNull MetricsConfig metrics, @NotNull DeviceConfig deviceConfig, boolean locationSharingEnabled, @Nullable RemoteLogConfig remoteLogConfig, @NotNull TelemetryMetricsConfig telemetryMetricsConfig, @NotNull TelemetryEventsConfig telemetryEventsConfig, @NotNull TelemetryLogsConfig telemetryLogsConfig, @NotNull JSONObject rawJson, @Nullable Long serverTimeMs) {
        Intrinsics.checkNotNullParameter(accountId, "accountId");
        Intrinsics.checkNotNullParameter(organizationId, "organizationId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(accountName, "accountName");
        Intrinsics.checkNotNullParameter(configTelemetryPayload, "configTelemetryPayload");
        Intrinsics.checkNotNullParameter(auctionEndpointUrl, "auctionEndpointUrl");
        Intrinsics.checkNotNullParameter(trackingEndpointUrl, "trackingEndpointUrl");
        Intrinsics.checkNotNullParameter(winLossEndpointUrl, "winLossEndpointUrl");
        Intrinsics.checkNotNullParameter(geoEndpointUrl, "geoEndpointUrl");
        Intrinsics.checkNotNullParameter(bidders, "bidders");
        Intrinsics.checkNotNullParameter(adUnits, "adUnits");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(geoHeaders, "geoHeaders");
        Intrinsics.checkNotNullParameter(winLossNotificationPayloadConfig, "winLossNotificationPayloadConfig");
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        Intrinsics.checkNotNullParameter(deviceConfig, "deviceConfig");
        Intrinsics.checkNotNullParameter(telemetryMetricsConfig, "telemetryMetricsConfig");
        Intrinsics.checkNotNullParameter(telemetryEventsConfig, "telemetryEventsConfig");
        Intrinsics.checkNotNullParameter(telemetryLogsConfig, "telemetryLogsConfig");
        Intrinsics.checkNotNullParameter(rawJson, "rawJson");
        return new Config(accountId, organizationId, sessionId, appId, accountName, configTelemetryPayload, auctionEndpointUrl, trackingEndpointUrl, winLossEndpointUrl, geoEndpointUrl, ilrdEndpointUrl, sdkInitEndpointUrl, sdkBidReqEndpointUrl, sdkLoadSuccessEndpointUrl, sdkLossEndpointUrl, sdkImpressionEndpointUrl, sdkClickEndpointUrl, sdkRewardEndpointUrl, sdkErrorEndpointUrl, sdkMetricsEndpointUrl, sdkCrashEndpointUrl, sdkLogEndpointUrl, bidders, adUnits, trackers, geoHeaders, winLossNotificationPayloadConfig, metrics, deviceConfig, locationSharingEnabled, remoteLogConfig, telemetryMetricsConfig, telemetryEventsConfig, telemetryLogsConfig, rawJson, serverTimeMs);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Config)) {
            return false;
        }
        Config config = (Config) other;
        return Intrinsics.areEqual(this.accountId, config.accountId) && Intrinsics.areEqual(this.organizationId, config.organizationId) && Intrinsics.areEqual(this.sessionId, config.sessionId) && Intrinsics.areEqual(this.appId, config.appId) && Intrinsics.areEqual(this.accountName, config.accountName) && Intrinsics.areEqual(this.configTelemetryPayload, config.configTelemetryPayload) && Intrinsics.areEqual(this.auctionEndpointUrl, config.auctionEndpointUrl) && Intrinsics.areEqual(this.trackingEndpointUrl, config.trackingEndpointUrl) && Intrinsics.areEqual(this.winLossEndpointUrl, config.winLossEndpointUrl) && Intrinsics.areEqual(this.geoEndpointUrl, config.geoEndpointUrl) && Intrinsics.areEqual(this.ilrdEndpointUrl, config.ilrdEndpointUrl) && Intrinsics.areEqual(this.sdkInitEndpointUrl, config.sdkInitEndpointUrl) && Intrinsics.areEqual(this.sdkBidReqEndpointUrl, config.sdkBidReqEndpointUrl) && Intrinsics.areEqual(this.sdkLoadSuccessEndpointUrl, config.sdkLoadSuccessEndpointUrl) && Intrinsics.areEqual(this.sdkLossEndpointUrl, config.sdkLossEndpointUrl) && Intrinsics.areEqual(this.sdkImpressionEndpointUrl, config.sdkImpressionEndpointUrl) && Intrinsics.areEqual(this.sdkClickEndpointUrl, config.sdkClickEndpointUrl) && Intrinsics.areEqual(this.sdkRewardEndpointUrl, config.sdkRewardEndpointUrl) && Intrinsics.areEqual(this.sdkErrorEndpointUrl, config.sdkErrorEndpointUrl) && Intrinsics.areEqual(this.sdkMetricsEndpointUrl, config.sdkMetricsEndpointUrl) && Intrinsics.areEqual(this.sdkCrashEndpointUrl, config.sdkCrashEndpointUrl) && Intrinsics.areEqual(this.sdkLogEndpointUrl, config.sdkLogEndpointUrl) && Intrinsics.areEqual(this.bidders, config.bidders) && Intrinsics.areEqual(this.adUnits, config.adUnits) && Intrinsics.areEqual(this.trackers, config.trackers) && Intrinsics.areEqual(this.geoHeaders, config.geoHeaders) && Intrinsics.areEqual(this.winLossNotificationPayloadConfig, config.winLossNotificationPayloadConfig) && Intrinsics.areEqual(this.metrics, config.metrics) && Intrinsics.areEqual(this.deviceConfig, config.deviceConfig) && this.locationSharingEnabled == config.locationSharingEnabled && Intrinsics.areEqual(this.remoteLogConfig, config.remoteLogConfig) && Intrinsics.areEqual(this.telemetryMetricsConfig, config.telemetryMetricsConfig) && Intrinsics.areEqual(this.telemetryEventsConfig, config.telemetryEventsConfig) && Intrinsics.areEqual(this.telemetryLogsConfig, config.telemetryLogsConfig) && Intrinsics.areEqual(this.rawJson, config.rawJson) && Intrinsics.areEqual(this.serverTimeMs, config.serverTimeMs);
    }

    @NotNull
    public final String getAccountId() {
        return this.accountId;
    }

    @NotNull
    public final String getAccountName() {
        return this.accountName;
    }

    @NotNull
    public final Map<String, AdUnit> getAdUnits() {
        return this.adUnits;
    }

    @NotNull
    public final String getAppId() {
        return this.appId;
    }

    @NotNull
    public final String getAuctionEndpointUrl() {
        return this.auctionEndpointUrl;
    }

    @NotNull
    public final Map<AdNetwork, Bidder> getBidders() {
        return this.bidders;
    }

    @NotNull
    public final String getConfigTelemetryPayload() {
        return this.configTelemetryPayload;
    }

    @NotNull
    public final DeviceConfig getDeviceConfig() {
        return this.deviceConfig;
    }

    @NotNull
    public final String getGeoEndpointUrl() {
        return this.geoEndpointUrl;
    }

    @NotNull
    public final List<GeoHeader> getGeoHeaders() {
        return this.geoHeaders;
    }

    @Nullable
    public final String getIlrdEndpointUrl() {
        return this.ilrdEndpointUrl;
    }

    public final boolean getLocationSharingEnabled() {
        return this.locationSharingEnabled;
    }

    @NotNull
    public final MetricsConfig getMetrics() {
        return this.metrics;
    }

    @NotNull
    public final String getOrganizationId() {
        return this.organizationId;
    }

    @NotNull
    public final JSONObject getRawJson() {
        return this.rawJson;
    }

    @Nullable
    public final RemoteLogConfig getRemoteLogConfig() {
        return this.remoteLogConfig;
    }

    @Nullable
    public final String getSdkBidReqEndpointUrl() {
        return this.sdkBidReqEndpointUrl;
    }

    @Nullable
    public final String getSdkClickEndpointUrl() {
        return this.sdkClickEndpointUrl;
    }

    @Nullable
    public final String getSdkCrashEndpointUrl() {
        return this.sdkCrashEndpointUrl;
    }

    @Nullable
    public final String getSdkErrorEndpointUrl() {
        return this.sdkErrorEndpointUrl;
    }

    @Nullable
    public final String getSdkImpressionEndpointUrl() {
        return this.sdkImpressionEndpointUrl;
    }

    @Nullable
    public final String getSdkInitEndpointUrl() {
        return this.sdkInitEndpointUrl;
    }

    @Nullable
    public final String getSdkLoadSuccessEndpointUrl() {
        return this.sdkLoadSuccessEndpointUrl;
    }

    @Nullable
    public final String getSdkLogEndpointUrl() {
        return this.sdkLogEndpointUrl;
    }

    @Nullable
    public final String getSdkLossEndpointUrl() {
        return this.sdkLossEndpointUrl;
    }

    @Nullable
    public final String getSdkMetricsEndpointUrl() {
        return this.sdkMetricsEndpointUrl;
    }

    @Nullable
    public final String getSdkRewardEndpointUrl() {
        return this.sdkRewardEndpointUrl;
    }

    @Nullable
    public final Long getServerTimeMs() {
        return this.serverTimeMs;
    }

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    public final TelemetryEventsConfig getTelemetryEventsConfig() {
        return this.telemetryEventsConfig;
    }

    @NotNull
    public final TelemetryLogsConfig getTelemetryLogsConfig() {
        return this.telemetryLogsConfig;
    }

    @NotNull
    public final TelemetryMetricsConfig getTelemetryMetricsConfig() {
        return this.telemetryMetricsConfig;
    }

    @NotNull
    public final List<String> getTrackers() {
        return this.trackers;
    }

    @NotNull
    public final String getTrackingEndpointUrl() {
        return this.trackingEndpointUrl;
    }

    @NotNull
    public final String getWinLossEndpointUrl() {
        return this.winLossEndpointUrl;
    }

    @NotNull
    public final Map<String, String> getWinLossNotificationPayloadConfig() {
        return this.winLossNotificationPayloadConfig;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((this.accountId.hashCode() * 31) + this.organizationId.hashCode()) * 31) + this.sessionId.hashCode()) * 31) + this.appId.hashCode()) * 31) + this.accountName.hashCode()) * 31) + this.configTelemetryPayload.hashCode()) * 31) + this.auctionEndpointUrl.hashCode()) * 31) + this.trackingEndpointUrl.hashCode()) * 31) + this.winLossEndpointUrl.hashCode()) * 31) + this.geoEndpointUrl.hashCode()) * 31;
        String str = this.ilrdEndpointUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.sdkInitEndpointUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sdkBidReqEndpointUrl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.sdkLoadSuccessEndpointUrl;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.sdkLossEndpointUrl;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.sdkImpressionEndpointUrl;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.sdkClickEndpointUrl;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.sdkRewardEndpointUrl;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.sdkErrorEndpointUrl;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.sdkMetricsEndpointUrl;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.sdkCrashEndpointUrl;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.sdkLogEndpointUrl;
        int iHashCode13 = (((((((((((((((((iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31) + this.bidders.hashCode()) * 31) + this.adUnits.hashCode()) * 31) + this.trackers.hashCode()) * 31) + this.geoHeaders.hashCode()) * 31) + this.winLossNotificationPayloadConfig.hashCode()) * 31) + this.metrics.hashCode()) * 31) + this.deviceConfig.hashCode()) * 31) + Boolean.hashCode(this.locationSharingEnabled)) * 31;
        RemoteLogConfig remoteLogConfig = this.remoteLogConfig;
        int iHashCode14 = (((((((((iHashCode13 + (remoteLogConfig == null ? 0 : remoteLogConfig.hashCode())) * 31) + this.telemetryMetricsConfig.hashCode()) * 31) + this.telemetryEventsConfig.hashCode()) * 31) + this.telemetryLogsConfig.hashCode()) * 31) + this.rawJson.hashCode()) * 31;
        Long l = this.serverTimeMs;
        return iHashCode14 + (l != null ? l.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Config(accountId=" + this.accountId + ", organizationId=" + this.organizationId + ", sessionId=" + this.sessionId + ", appId=" + this.appId + ", accountName=" + this.accountName + ", configTelemetryPayload=" + this.configTelemetryPayload + ", auctionEndpointUrl=" + this.auctionEndpointUrl + ", trackingEndpointUrl=" + this.trackingEndpointUrl + ", winLossEndpointUrl=" + this.winLossEndpointUrl + ", geoEndpointUrl=" + this.geoEndpointUrl + ", ilrdEndpointUrl=" + this.ilrdEndpointUrl + ", sdkInitEndpointUrl=" + this.sdkInitEndpointUrl + ", sdkBidReqEndpointUrl=" + this.sdkBidReqEndpointUrl + ", sdkLoadSuccessEndpointUrl=" + this.sdkLoadSuccessEndpointUrl + ", sdkLossEndpointUrl=" + this.sdkLossEndpointUrl + ", sdkImpressionEndpointUrl=" + this.sdkImpressionEndpointUrl + ", sdkClickEndpointUrl=" + this.sdkClickEndpointUrl + ", sdkRewardEndpointUrl=" + this.sdkRewardEndpointUrl + ", sdkErrorEndpointUrl=" + this.sdkErrorEndpointUrl + ", sdkMetricsEndpointUrl=" + this.sdkMetricsEndpointUrl + ", sdkCrashEndpointUrl=" + this.sdkCrashEndpointUrl + ", sdkLogEndpointUrl=" + this.sdkLogEndpointUrl + ", bidders=" + this.bidders + ", adUnits=" + this.adUnits + ", trackers=" + this.trackers + ", geoHeaders=" + this.geoHeaders + ", winLossNotificationPayloadConfig=" + this.winLossNotificationPayloadConfig + ", metrics=" + this.metrics + ", deviceConfig=" + this.deviceConfig + ", locationSharingEnabled=" + this.locationSharingEnabled + ", remoteLogConfig=" + this.remoteLogConfig + ", telemetryMetricsConfig=" + this.telemetryMetricsConfig + ", telemetryEventsConfig=" + this.telemetryEventsConfig + ", telemetryLogsConfig=" + this.telemetryLogsConfig + ", rawJson=" + this.rawJson + ", serverTimeMs=" + this.serverTimeMs + ')';
    }

    /* JADX INFO: compiled from: Config.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000b¨\u0006\u001e"}, d2 = {"Lio/cloudx/sdk/internal/config/Config$Bidder;", "", "Landroid/os/Bundle;", "initData", "", "initTimeoutMs", "<init>", "(Landroid/os/Bundle;Ljava/lang/Long;)V", "component1", "()Landroid/os/Bundle;", "component2", "()Ljava/lang/Long;", "copy", "(Landroid/os/Bundle;Ljava/lang/Long;)Lio/cloudx/sdk/internal/config/Config$Bidder;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/os/Bundle;", "getInitData", "b", "Ljava/lang/Long;", "getInitTimeoutMs", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Bidder {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Bundle initData;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final Long initTimeoutMs;

        public Bidder(@NotNull Bundle initData, @Nullable Long l) {
            Intrinsics.checkNotNullParameter(initData, "initData");
            this.initData = initData;
            this.initTimeoutMs = l;
        }

        public static /* synthetic */ Bidder copy$default(Bidder bidder, Bundle bundle, Long l, int i, Object obj) {
            if ((i & 1) != 0) {
                bundle = bidder.initData;
            }
            if ((i & 2) != 0) {
                l = bidder.initTimeoutMs;
            }
            return bidder.copy(bundle, l);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Bundle getInitData() {
            return this.initData;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Long getInitTimeoutMs() {
            return this.initTimeoutMs;
        }

        @NotNull
        public final Bidder copy(@NotNull Bundle initData, @Nullable Long initTimeoutMs) {
            Intrinsics.checkNotNullParameter(initData, "initData");
            return new Bidder(initData, initTimeoutMs);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Bidder)) {
                return false;
            }
            Bidder bidder = (Bidder) other;
            return Intrinsics.areEqual(this.initData, bidder.initData) && Intrinsics.areEqual(this.initTimeoutMs, bidder.initTimeoutMs);
        }

        @NotNull
        public final Bundle getInitData() {
            return this.initData;
        }

        @Nullable
        public final Long getInitTimeoutMs() {
            return this.initTimeoutMs;
        }

        public int hashCode() {
            int iHashCode = this.initData.hashCode() * 31;
            Long l = this.initTimeoutMs;
            return iHashCode + (l == null ? 0 : l.hashCode());
        }

        @NotNull
        public String toString() {
            return "Bidder(initData=" + this.initData + ", initTimeoutMs=" + this.initTimeoutMs + ')';
        }

        public /* synthetic */ Bidder(Bundle bundle, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(bundle, (i & 2) != 0 ? null : l);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ Config(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, Map map, Map map2, List list, List list2, Map map3, MetricsConfig metricsConfig, DeviceConfig deviceConfig, boolean z, RemoteLogConfig remoteLogConfig, TelemetryMetricsConfig telemetryMetricsConfig, TelemetryEventsConfig telemetryEventsConfig, TelemetryLogsConfig telemetryLogsConfig, JSONObject jSONObject, Long l, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        DeviceConfig deviceConfig2;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        String str23 = (i & 2048) != 0 ? null : str12;
        String str24 = (i & ConstantsKt.DEFAULT_BLOCK_SIZE) != 0 ? null : str13;
        String str25 = (i & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0 ? null : str14;
        String str26 = (i & 16384) != 0 ? null : str15;
        String str27 = (32768 & i) != 0 ? null : str16;
        String str28 = (65536 & i) != 0 ? null : str17;
        String str29 = (131072 & i) != 0 ? null : str18;
        String str30 = (262144 & i) != 0 ? null : str19;
        String str31 = (524288 & i) != 0 ? null : str20;
        String str32 = (1048576 & i) != 0 ? null : str21;
        String str33 = (2097152 & i) != 0 ? null : str22;
        if ((268435456 & i) != 0) {
            deviceConfig2 = new DeviceConfig(0, 0 == true ? 1 : 0, 3, defaultConstructorMarker2);
        } else {
            deviceConfig2 = deviceConfig;
        }
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, map, map2, list, list2, map3, metricsConfig, deviceConfig2, (536870912 & i) != 0 ? true : z, (1073741824 & i) != 0 ? null : remoteLogConfig, (i & IntCompanionObject.MIN_VALUE) != 0 ? new TelemetryMetricsConfig(0L, 0, 0.0d, null, 15, null) : telemetryMetricsConfig, (i2 & 1) != 0 ? new TelemetryEventsConfig(0, 0.0d, 0L, null, 15, null) : telemetryEventsConfig, (i2 & 2) != 0 ? new TelemetryLogsConfig(0, 0L, 3, null) : telemetryLogsConfig, jSONObject, (i2 & 8) != 0 ? null : l);
    }
}
