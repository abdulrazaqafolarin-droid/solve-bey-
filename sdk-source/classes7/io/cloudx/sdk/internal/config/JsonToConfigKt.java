package io.cloudx.sdk.internal.config;

import android.os.Bundle;
import com.unity3d.ads.BuildConfig;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.services.UnityAdsConstants;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXLogLevel;
import io.cloudx.sdk.internal.AdNetwork;
import io.cloudx.sdk.internal.AdNetworkKt;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.CXReward;
import io.cloudx.sdk.internal.remotelog.RemoteLogConfig;
import io.cloudx.sdk.internal.telemetry.TelemetryEventsConfig;
import io.cloudx.sdk.internal.telemetry.TelemetryLogsConfig;
import io.cloudx.sdk.internal.telemetry.TelemetryMetricConfig;
import io.cloudx.sdk.internal.telemetry.TelemetryMetricsConfig;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.CXResultKt;
import io.cloudx.sdk.internal.util.JsonObjectKt;
import io.cloudx.sdk.internal.util.ThreadUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: JsonToConfig.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0080@¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\b\u001a\u00020\u0000*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b*\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001f\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00100\u000b*\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u000f\u001a\u0019\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00000\u0012*\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0012*\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0014\u001a\u001f\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u000b*\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0015\u0010\u001a\u001a\u00020\u0019*\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0015\u0010\u001d\u001a\u00020\u001c*\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0017\u0010 \u001a\u0004\u0018\u00010\u001f*\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b \u0010!\u001a\u0015\u0010#\u001a\u00020\"*\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b#\u0010$\u001a\u0015\u0010&\u001a\u00020%*\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b&\u0010'\u001a\u0015\u0010)\u001a\u00020(*\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b)\u0010*¨\u0006+"}, d2 = {"", "json", "Lio/cloudx/sdk/internal/util/CXResult;", "Lio/cloudx/sdk/internal/config/Config;", "jsonToConfig", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lorg/json/JSONObject;", "field", "toEndpointUrl", "(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;", "Lorg/json/JSONArray;", "", "Lio/cloudx/sdk/internal/AdNetwork;", "Lio/cloudx/sdk/internal/config/Config$Bidder;", "b", "(Lorg/json/JSONArray;)Ljava/util/Map;", "Lio/cloudx/sdk/internal/config/Config$AdUnit;", "a", "", "k", "(Lorg/json/JSONArray;)Ljava/util/List;", "Lio/cloudx/sdk/internal/config/Config$GeoHeader;", "d", "g", "(Lorg/json/JSONObject;)Ljava/util/Map;", "Lio/cloudx/sdk/internal/config/Config$MetricsConfig;", "e", "(Lorg/json/JSONArray;)Lio/cloudx/sdk/internal/config/Config$MetricsConfig;", "Lio/cloudx/sdk/internal/config/Config$DeviceConfig;", "c", "(Lorg/json/JSONObject;)Lio/cloudx/sdk/internal/config/Config$DeviceConfig;", "Lio/cloudx/sdk/internal/remotelog/RemoteLogConfig;", "f", "(Lorg/json/JSONObject;)Lio/cloudx/sdk/internal/remotelog/RemoteLogConfig;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetricsConfig;", "j", "(Lorg/json/JSONObject;)Lio/cloudx/sdk/internal/telemetry/TelemetryMetricsConfig;", "Lio/cloudx/sdk/internal/telemetry/TelemetryEventsConfig;", "h", "(Lorg/json/JSONObject;)Lio/cloudx/sdk/internal/telemetry/TelemetryEventsConfig;", "Lio/cloudx/sdk/internal/telemetry/TelemetryLogsConfig;", "i", "(Lorg/json/JSONObject;)Lio/cloudx/sdk/internal/telemetry/TelemetryLogsConfig;", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJsonToConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsonToConfig.kt\nio/cloudx/sdk/internal/config/JsonToConfigKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,375:1\n1#2:376\n1#2:387\n1#2:402\n1617#3,9:377\n1869#3:386\n1870#3:388\n1626#3:389\n1617#3,9:392\n1869#3:401\n1870#3:403\n1626#3:404\n32#4,2:390\n*S KotlinDebug\n*F\n+ 1 JsonToConfig.kt\nio/cloudx/sdk/internal/config/JsonToConfigKt\n*L\n310#1:387\n356#1:402\n310#1:377,9\n310#1:386\n310#1:388\n310#1:389\n356#1:392,9\n356#1:401\n356#1:403\n356#1:404\n335#1:390,2\n*E\n"})
public final class JsonToConfigKt {

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.config.JsonToConfigKt$jsonToConfig$2, reason: invalid class name */
    /* JADX INFO: compiled from: JsonToConfig.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lio/cloudx/sdk/internal/util/CXResult;", "Lio/cloudx/sdk/internal/config/Config;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.config.JsonToConfigKt$jsonToConfig$2", f = "JsonToConfig.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nJsonToConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsonToConfig.kt\nio/cloudx/sdk/internal/config/JsonToConfigKt$jsonToConfig$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,375:1\n1#2:376\n*E\n"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CXResult<? extends Config>>, Object> {
        final /* synthetic */ String $json;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$json = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$json, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super CXResult<? extends Config>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super CXResult<Config>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                JSONObject jSONObject = new JSONObject(this.$json);
                String string = jSONObject.getString("accountID");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = jSONObject.getString("organizationID");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = jSONObject.getString("accountName");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String strOptString = jSONObject.optString("configTelemetryPayload", "");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String string4 = jSONObject.getString("sessionID");
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                String string5 = jSONObject.getString("appID");
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                String endpointUrl = JsonToConfigKt.toEndpointUrl(jSONObject, "auctionEndpointURL");
                String string6 = jSONObject.getString("impressionTrackerURL");
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                String string7 = jSONObject.getString("winLossNotificationURL");
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                String strOptString2 = jSONObject.optString("ilrdEndpointURL");
                String str = StringsKt.isBlank(strOptString2) ? null : strOptString2;
                String strOptString3 = jSONObject.optString("sdkInitEndpointURL");
                String str2 = StringsKt.isBlank(strOptString3) ? null : strOptString3;
                String strOptString4 = jSONObject.optString("sdkBidReqEndpointURL");
                String str3 = StringsKt.isBlank(strOptString4) ? null : strOptString4;
                String strOptString5 = jSONObject.optString("sdkLoadSuccessEndpointURL");
                String str4 = StringsKt.isBlank(strOptString5) ? null : strOptString5;
                String strOptString6 = jSONObject.optString("sdkLossEndpointURL");
                String str5 = StringsKt.isBlank(strOptString6) ? null : strOptString6;
                String strOptString7 = jSONObject.optString("sdkImpressionEndpointURL");
                String str6 = StringsKt.isBlank(strOptString7) ? null : strOptString7;
                String strOptString8 = jSONObject.optString("sdkClickEndpointURL");
                String str7 = StringsKt.isBlank(strOptString8) ? null : strOptString8;
                String strOptString9 = jSONObject.optString("sdkRewardEndpointURL");
                String str8 = StringsKt.isBlank(strOptString9) ? null : strOptString9;
                String strOptString10 = jSONObject.optString("sdkErrorEndpointURL");
                String str9 = StringsKt.isBlank(strOptString10) ? null : strOptString10;
                String strOptString11 = jSONObject.optString("sdkMetricsEndpointURL");
                String str10 = StringsKt.isBlank(strOptString11) ? null : strOptString11;
                String strOptString12 = jSONObject.optString("sdkCrashEndpointURL");
                String str11 = StringsKt.isBlank(strOptString12) ? null : strOptString12;
                String strOptString13 = jSONObject.optString("sdkLogEndpointURL");
                String str12 = StringsKt.isBlank(strOptString13) ? null : strOptString13;
                String string8 = jSONObject.getString("geoDataEndpointURL");
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                JSONArray jSONArray = jSONObject.getJSONArray("bidders");
                Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
                Map mapB = JsonToConfigKt.b(jSONArray);
                JSONArray jSONArray2 = jSONObject.getJSONArray("adUnits");
                Intrinsics.checkNotNullExpressionValue(jSONArray2, "getJSONArray(...)");
                Map mapA = JsonToConfigKt.a(jSONArray2);
                JSONArray jSONArray3 = jSONObject.getJSONArray("tracking");
                Intrinsics.checkNotNullExpressionValue(jSONArray3, "getJSONArray(...)");
                List listK = JsonToConfigKt.k(jSONArray3);
                JSONArray jSONArray4 = jSONObject.getJSONArray("geoHeaders");
                Intrinsics.checkNotNullExpressionValue(jSONArray4, "getJSONArray(...)");
                List listD = JsonToConfigKt.d(jSONArray4);
                JSONObject jSONObject2 = jSONObject.getJSONObject("winLossNotificationPayloadConfig");
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
                Map mapG = JsonToConfigKt.g(jSONObject2);
                Config.MetricsConfig metricsConfigE = JsonToConfigKt.e(jSONObject.optJSONArray("metrics"));
                Config.DeviceConfig deviceConfigC = JsonToConfigKt.c(jSONObject.optJSONObject("deviceConfig"));
                boolean zOptBoolean = jSONObject.optBoolean("locationSharingEnabled", true);
                RemoteLogConfig remoteLogConfigF = JsonToConfigKt.f(jSONObject.optJSONObject("remoteLogConfig"));
                TelemetryMetricsConfig telemetryMetricsConfigJ = JsonToConfigKt.j(jSONObject.optJSONObject("telemetryMetricsConfig"));
                TelemetryEventsConfig telemetryEventsConfigH = JsonToConfigKt.h(jSONObject.optJSONObject("telemetryEventsConfig"));
                TelemetryLogsConfig telemetryLogsConfigI = JsonToConfigKt.i(jSONObject.optJSONObject("telemetryLogsConfig"));
                Long lBoxLong = Boxing.boxLong(jSONObject.optLong("serverTimeMs", 0L));
                return new CXResult.Success(new Config(string, string2, string4, string5, string3, strOptString, endpointUrl, string6, string7, string8, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, mapB, mapA, listK, listD, mapG, metricsConfigE, deviceConfigC, zOptBoolean, remoteLogConfigF, telemetryMetricsConfigJ, telemetryEventsConfigH, telemetryLogsConfigI, jSONObject, lBoxLong.longValue() > 0 ? lBoxLong : null));
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                CXLogger.INSTANCE.e("jsonToConfig", "Failed to parse config JSON", e2);
                return CXResultKt.toFailure$default(CloudXErrorCode.INSTANCE.getNETWORK_INVALID_RESPONSE(), null, e2, 1, null);
            }
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super CXResult<Config>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x00de  */
    /* JADX WARN: Code duplicated, block: B:30:0x00fe  */
    /* JADX WARN: Instruction removed from duplicated block: B:29:0x00de, please report this as an issue */
    public static final Map<String, Config.AdUnit> a(JSONArray jSONArray) throws JSONException {
        Object interstitial;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            String string = jSONObject.getString("id");
            String string2 = jSONObject.getString(MediationMetaData.KEY_NAME);
            int iOptInt = jSONObject.optInt("bidResponseTimeoutMs", UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS);
            int iOptInt2 = jSONObject.optInt("adLoadTimeoutMs", UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS);
            int iOptInt3 = jSONObject.optInt("bidRequestMaxRetries", 1);
            String string3 = jSONObject.getString("type");
            Intrinsics.checkNotNull(string3);
            String upperCase = string3.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            switch (upperCase) {
                case "NATIVE":
                    Intrinsics.checkNotNull(string);
                    interstitial = new Config.AdUnit.Native(string, string2, iOptInt, iOptInt2, iOptInt3);
                    break;
                case "INTERSTITIAL":
                    Intrinsics.checkNotNull(string);
                    interstitial = new Config.AdUnit.Interstitial(string, string2, iOptInt, iOptInt2, iOptInt3);
                    break;
                case "NATIVE_REEL":
                    Intrinsics.checkNotNull(string);
                    interstitial = new Config.AdUnit.Native(string, string2, iOptInt, iOptInt2, iOptInt3);
                    break;
                case "MREC":
                    Intrinsics.checkNotNull(string);
                    interstitial = new Config.AdUnit.Banner.MREC(string, string2, iOptInt, iOptInt2, iOptInt3, jSONObject.optInt("bannerRefreshRateMs", 30000));
                    break;
                case "REWARDED":
                    Intrinsics.checkNotNull(string);
                    int iOptInt4 = jSONObject.optInt("rewardAmount", 0);
                    String strOptString = jSONObject.optString("rewardCurrency", "");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    interstitial = new Config.AdUnit.Rewarded(string, string2, iOptInt, iOptInt2, iOptInt3, new CXReward(iOptInt4, strOptString));
                    break;
                case "BANNER":
                    Intrinsics.checkNotNull(string);
                    interstitial = new Config.AdUnit.Banner.Standard(string, string2, iOptInt, iOptInt2, iOptInt3, jSONObject.optInt("bannerRefreshRateMs", 30000));
                    break;
                default:
                    interstitial = null;
                    CXLogger.w$default(CXLogger.INSTANCE, "JSONArray.toAdUnits()", "unknown ad unit type: " + string3, null, 4, null);
                    break;
            }
            Object obj = interstitial;
            if (obj != null) {
                linkedHashMap.put(string, obj);
            }
        }
        return linkedHashMap;
    }

    public static final Map<AdNetwork, Config.Bidder> b(JSONArray jSONArray) throws JSONException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            String string = jSONObject.getString("networkName");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            AdNetwork adNetwork = AdNetworkKt.toAdNetwork(string);
            JSONObject jSONObject2 = jSONObject.getJSONObject("initData");
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
            Bundle bundle = JsonObjectKt.toBundle(jSONObject2);
            Long lValueOf = Long.valueOf(jSONObject.optLong("initTimeoutMs", 0L));
            if (lValueOf.longValue() <= 0) {
                lValueOf = null;
            }
            linkedHashMap.put(adNetwork, new Config.Bidder(bundle, lValueOf));
        }
        return linkedHashMap;
    }

    public static final Config.DeviceConfig c(JSONObject jSONObject) {
        return jSONObject == null ? new Config.DeviceConfig(0, false, 3, null) : new Config.DeviceConfig(jSONObject.optInt("test", 0), jSONObject.optBoolean("debug", false));
    }

    public static final List<Config.GeoHeader> d(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            String strOptString = jSONObject.optString("source");
            String strOptString2 = jSONObject.optString("target");
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() > 0) {
                Intrinsics.checkNotNull(strOptString2);
                if (strOptString2.length() > 0) {
                    arrayList.add(new Config.GeoHeader(strOptString, strOptString2));
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x015b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0174  */
    /* JADX WARN: Code duplicated, block: B:118:0x018d  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00de  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:78:0x0110  */
    /* JADX WARN: Code duplicated, block: B:86:0x0129  */
    /* JADX WARN: Code duplicated, block: B:94:0x0142  */
    public static final Config.MetricsConfig e(JSONArray jSONArray) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        Boolean boolValueOf6;
        Boolean boolValueOf7;
        Boolean boolValueOf8;
        Boolean boolValueOf9;
        if (jSONArray == null) {
            return new Config.MetricsConfig(0L, 0, 0.0d, null, null, null, null, null, null, null, null, null, null, 8191, null);
        }
        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(0);
        Boolean boolValueOf10 = null;
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("sdkAPICalls") : null;
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("networkCalls") : null;
        JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optJSONObject("bidReq") : null;
        JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optJSONObject("initSdkReq") : null;
        JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optJSONObject("geoReq") : null;
        JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optJSONObject("adapterInit") : null;
        JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optJSONObject("adapterLoad") : null;
        JSONObject jSONObjectOptJSONObject9 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optJSONObject("adapterError") : null;
        JSONObject jSONObjectOptJSONObject10 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optJSONObject("timeToFirstAd") : null;
        JSONObject jSONObjectOptJSONObject11 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optJSONObject("bidToken") : null;
        long jOptLong = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optLong("sendIntervalSeconds", 60L) : 60L;
        int iOptInt = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("maxQueueSize", 300) : 300;
        double dOptDouble = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optDouble("sampleRate", 1.0d) : 1.0d;
        if (jSONObjectOptJSONObject2 == null) {
            boolValueOf = null;
        } else {
            if (!jSONObjectOptJSONObject2.has("enabled")) {
                jSONObjectOptJSONObject2 = null;
            }
            if (jSONObjectOptJSONObject2 != null) {
                boolValueOf = Boolean.valueOf(jSONObjectOptJSONObject2.optBoolean("enabled"));
            } else {
                boolValueOf = null;
            }
        }
        if (jSONObjectOptJSONObject3 == null) {
            boolValueOf2 = null;
        } else {
            if (!jSONObjectOptJSONObject3.has("enabled")) {
                jSONObjectOptJSONObject3 = null;
            }
            if (jSONObjectOptJSONObject3 != null) {
                boolValueOf2 = Boolean.valueOf(jSONObjectOptJSONObject3.optBoolean("enabled"));
            } else {
                boolValueOf2 = null;
            }
        }
        if (jSONObjectOptJSONObject4 == null) {
            boolValueOf3 = null;
        } else {
            if (!jSONObjectOptJSONObject4.has("enabled")) {
                jSONObjectOptJSONObject4 = null;
            }
            if (jSONObjectOptJSONObject4 != null) {
                boolValueOf3 = Boolean.valueOf(jSONObjectOptJSONObject4.optBoolean("enabled"));
            } else {
                boolValueOf3 = null;
            }
        }
        if (jSONObjectOptJSONObject5 == null) {
            boolValueOf4 = null;
        } else {
            if (!jSONObjectOptJSONObject5.has("enabled")) {
                jSONObjectOptJSONObject5 = null;
            }
            if (jSONObjectOptJSONObject5 != null) {
                boolValueOf4 = Boolean.valueOf(jSONObjectOptJSONObject5.optBoolean("enabled"));
            } else {
                boolValueOf4 = null;
            }
        }
        if (jSONObjectOptJSONObject6 == null) {
            boolValueOf5 = null;
        } else {
            if (!jSONObjectOptJSONObject6.has("enabled")) {
                jSONObjectOptJSONObject6 = null;
            }
            if (jSONObjectOptJSONObject6 != null) {
                boolValueOf5 = Boolean.valueOf(jSONObjectOptJSONObject6.optBoolean("enabled"));
            } else {
                boolValueOf5 = null;
            }
        }
        if (jSONObjectOptJSONObject7 == null) {
            boolValueOf6 = null;
        } else {
            if (!jSONObjectOptJSONObject7.has("enabled")) {
                jSONObjectOptJSONObject7 = null;
            }
            if (jSONObjectOptJSONObject7 != null) {
                boolValueOf6 = Boolean.valueOf(jSONObjectOptJSONObject7.optBoolean("enabled"));
            } else {
                boolValueOf6 = null;
            }
        }
        if (jSONObjectOptJSONObject8 == null) {
            boolValueOf7 = null;
        } else {
            if (!jSONObjectOptJSONObject8.has("enabled")) {
                jSONObjectOptJSONObject8 = null;
            }
            if (jSONObjectOptJSONObject8 != null) {
                boolValueOf7 = Boolean.valueOf(jSONObjectOptJSONObject8.optBoolean("enabled"));
            } else {
                boolValueOf7 = null;
            }
        }
        if (jSONObjectOptJSONObject9 == null) {
            boolValueOf8 = null;
        } else {
            if (!jSONObjectOptJSONObject9.has("enabled")) {
                jSONObjectOptJSONObject9 = null;
            }
            if (jSONObjectOptJSONObject9 != null) {
                boolValueOf8 = Boolean.valueOf(jSONObjectOptJSONObject9.optBoolean("enabled"));
            } else {
                boolValueOf8 = null;
            }
        }
        if (jSONObjectOptJSONObject10 == null) {
            boolValueOf9 = null;
        } else {
            if (!jSONObjectOptJSONObject10.has("enabled")) {
                jSONObjectOptJSONObject10 = null;
            }
            if (jSONObjectOptJSONObject10 != null) {
                boolValueOf9 = Boolean.valueOf(jSONObjectOptJSONObject10.optBoolean("enabled"));
            } else {
                boolValueOf9 = null;
            }
        }
        if (jSONObjectOptJSONObject11 != null) {
            if (!jSONObjectOptJSONObject11.has("enabled")) {
                jSONObjectOptJSONObject11 = null;
            }
            if (jSONObjectOptJSONObject11 != null) {
                boolValueOf10 = Boolean.valueOf(jSONObjectOptJSONObject11.optBoolean("enabled"));
            }
        }
        return new Config.MetricsConfig(jOptLong, iOptInt, dOptDouble, boolValueOf, boolValueOf2, boolValueOf3, boolValueOf4, boolValueOf5, boolValueOf6, boolValueOf7, boolValueOf8, boolValueOf9, boolValueOf10);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:40:0x009f  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bf  */
    public static final RemoteLogConfig f(JSONObject jSONObject) {
        List listEmptyList;
        CloudXLogLevel cloudXLogLevel;
        Long lValueOf;
        Integer num = null;
        if (jSONObject == null || !jSONObject.optBoolean("enabled", false)) {
            return null;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("messageFilters");
        if (jSONArrayOptJSONArray != null) {
            IntRange intRangeUntil = RangesKt.until(0, jSONArrayOptJSONArray.length());
            listEmptyList = new ArrayList();
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                String strOptString = jSONArrayOptJSONArray.optString(((IntIterator) it).nextInt());
                if (StringsKt.isBlank(strOptString)) {
                    strOptString = null;
                }
                if (strOptString != null) {
                    listEmptyList.add(strOptString);
                }
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        String strOptString2 = jSONObject.optString("minLevel", "verbose");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String lowerCase = strOptString2.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase) {
            case "info":
                cloudXLogLevel = CloudXLogLevel.INFO;
                break;
            case "warn":
                cloudXLogLevel = CloudXLogLevel.WARN;
                break;
            case "debug":
                cloudXLogLevel = CloudXLogLevel.DEBUG;
                break;
            case "error":
                cloudXLogLevel = CloudXLogLevel.ERROR;
                break;
            case "verbose":
                cloudXLogLevel = CloudXLogLevel.VERBOSE;
                break;
            default:
                cloudXLogLevel = CloudXLogLevel.VERBOSE;
                break;
        }
        if (jSONObject.has("durationSeconds")) {
            lValueOf = Long.valueOf(jSONObject.optLong("durationSeconds"));
            if (lValueOf.longValue() <= 0) {
                lValueOf = null;
            }
        } else {
            lValueOf = null;
        }
        if (jSONObject.has("maxEntries")) {
            Integer numValueOf = Integer.valueOf(jSONObject.optInt("maxEntries"));
            if (numValueOf.intValue() > 0) {
                num = numValueOf;
            }
        }
        return new RemoteLogConfig(cloudXLogLevel, listEmptyList, lValueOf, num);
    }

    public static final Map<String, String> g(JSONObject jSONObject) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObject.optString(next);
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() > 0) {
                linkedHashMap.put(next, strOptString);
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0053  */
    public static final TelemetryEventsConfig h(JSONObject jSONObject) {
        Set setEmptySet;
        if (jSONObject == null) {
            return new TelemetryEventsConfig(0, 0.0d, 0L, null, 15, null);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("oncePerAuctionEvents");
        if (jSONArrayOptJSONArray != null) {
            IntRange intRangeUntil = RangesKt.until(0, jSONArrayOptJSONArray.length());
            ArrayList arrayList = new ArrayList();
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                String strOptString = jSONArrayOptJSONArray.optString(((IntIterator) it).nextInt());
                if (StringsKt.isBlank(strOptString)) {
                    strOptString = null;
                }
                if (strOptString != null) {
                    arrayList.add(strOptString);
                }
            }
            setEmptySet = CollectionsKt.toSet(arrayList);
            if (setEmptySet == null) {
                setEmptySet = SetsKt.emptySet();
            }
        } else {
            setEmptySet = SetsKt.emptySet();
        }
        return new TelemetryEventsConfig(RangesKt.coerceAtLeast(jSONObject.optInt("maxRetries", 3), 0), RangesKt.coerceAtLeast(jSONObject.optDouble("retryBaseDelaySeconds", 1.0d), 0.1d), RangesKt.coerceAtLeast(jSONObject.optLong("maxPendingStoreSizeBytes", 5242880L), 1024L), setEmptySet);
    }

    public static final TelemetryLogsConfig i(JSONObject jSONObject) {
        return jSONObject == null ? new TelemetryLogsConfig(0, 0L, 3, null) : new TelemetryLogsConfig(RangesKt.coerceAtLeast(jSONObject.optInt("maxBufferSize", 300), 1), RangesKt.coerceAtLeast(jSONObject.optLong("flushIntervalSeconds", 10L), 1L));
    }

    public static final TelemetryMetricsConfig j(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new TelemetryMetricsConfig(0L, 0, 0.0d, null, 15, null);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("metrics");
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next);
                if (jSONObjectOptJSONObject2 != null) {
                    linkedHashMap.put(next, new TelemetryMetricConfig(RangesKt.coerceIn(jSONObjectOptJSONObject2.optDouble("sampleRate", 1.0d), 0.0d, 1.0d)));
                }
            }
        }
        return new TelemetryMetricsConfig(RangesKt.coerceAtLeast(jSONObject.optLong("sendIntervalSeconds", 60L), 1L), RangesKt.coerceAtLeast(jSONObject.optInt("maxQueueSize", 300), 1), RangesKt.coerceIn(jSONObject.optDouble("sampleRate", 1.0d), 0.0d, 1.0d), linkedHashMap);
    }

    @Nullable
    public static final Object jsonToConfig(@NotNull String str, @NotNull Continuation<? super CXResult<Config>> continuation) {
        return ThreadUtilsKt.withIOContext(new AnonymousClass2(str, null), continuation);
    }

    public static final List<String> k(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String string = jSONArray.getString(i);
            Intrinsics.checkNotNull(string);
            arrayList.add(string);
        }
        return arrayList;
    }

    @NotNull
    public static final String toEndpointUrl(@NotNull JSONObject jSONObject, @NotNull String field) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(field, "field");
        Object obj = jSONObject.get(field);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof JSONObject) {
            String string = ((JSONObject) obj).getString(BuildConfig.FLAVOR);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        throw new JSONException("Field '" + field + "' must be either a String or JSONObject, but was " + obj.getClass().getSimpleName());
    }
}
