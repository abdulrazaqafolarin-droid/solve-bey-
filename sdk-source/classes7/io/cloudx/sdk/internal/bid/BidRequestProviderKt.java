package io.cloudx.sdk.internal.bid;

import android.content.Context;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.device.MimeTypes;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import com.vungle.ads.internal.Constants;
import com.vungle.ads.internal.ui.AdActivity;
import io.cloudx.sdk.CloudXAdFormat;
import io.cloudx.sdk.adapter.CloudXAdapterBidRequestExtrasProvider;
import io.cloudx.sdk.adapter.CloudXAdapterThreadRequirement;
import io.cloudx.sdk.internal.AdNetwork;
import io.cloudx.sdk.internal.AdNetworkKt;
import io.cloudx.sdk.internal.AdType;
import io.cloudx.sdk.internal.privacy.PrivacyService;
import io.cloudx.sdk.internal.tracker.SessionMetrics;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.ThreadUtilsKt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: BidRequestProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\b\u001aP\u0010\u000e\u001a\u00020\r*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0081@¢\u0006\u0004\b\u000e\u0010\u000f\u001aB\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00030\u00122\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u0017\u001a\u00020\r*\u00020\u00002\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001b\u0010\u001b\u001a\u00020\r*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a#\u0010!\u001a\u00020\r*\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"\u001a\u001b\u0010$\u001a\u00020\u0000*\u00020\u00002\u0006\u0010#\u001a\u00020\u0013H\u0002¢\u0006\u0004\b$\u0010%\u001a\u001b\u0010&\u001a\u00020\u001d*\u00020\u00002\u0006\u0010#\u001a\u00020\u0013H\u0002¢\u0006\u0004\b&\u0010'\u001a\u001b\u0010*\u001a\u00020\r*\u00020\u00002\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+\u001a\u0013\u0010,\u001a\u00020\r*\u00020\u0000H\u0002¢\u0006\u0004\b,\u0010-\u001a7\u00103\u001a\u00020\r*\u00020\u00002\u0006\u0010.\u001a\u00020\u001d2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002000/2\u0006\u00102\u001a\u000200H\u0002¢\u0006\u0004\b3\u00104\u001a7\u00105\u001a\u00020\r*\u00020\u00002\u0006\u0010.\u001a\u00020\u001d2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002000/2\u0006\u00102\u001a\u000200H\u0002¢\u0006\u0004\b5\u00104\u001a\u0015\u00108\u001a\u000207*\u0004\u0018\u000106H\u0002¢\u0006\u0004\b8\u00109\u001a\u0013\u0010;\u001a\u00020\u0013*\u00020:H\u0002¢\u0006\u0004\b;\u0010<\u001a\u0013\u0010>\u001a\u00020=*\u00020\u001fH\u0002¢\u0006\u0004\b>\u0010?\"\u0014\u0010A\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010@\"\u0014\u0010B\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010@\"\u0014\u0010C\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010@\"\u0014\u0010D\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010@¨\u0006E"}, d2 = {"Lorg/json/JSONObject;", "Landroid/content/Context;", "context", "", "Lio/cloudx/sdk/internal/AdNetwork;", "Lio/cloudx/sdk/adapter/CloudXAdapterBidRequestExtrasProvider;", "adapterBidRequestExtrasProviders", "Lio/cloudx/sdk/CloudXAdFormat;", "adFormat", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracking;", "metricsTracker", "Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;", "metricsTelemetryTracker", "", "putBidRequestAdapterExtras", "(Lorg/json/JSONObject;Landroid/content/Context;Ljava/util/Map;Lio/cloudx/sdk/CloudXAdFormat;Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracking;Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "provider", "network", "Lio/cloudx/sdk/internal/util/CXResult;", "", "b", "(Lio/cloudx/sdk/adapter/CloudXAdapterBidRequestExtrasProvider;Landroid/content/Context;Lio/cloudx/sdk/CloudXAdFormat;Lio/cloudx/sdk/internal/AdNetwork;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "providers", "f", "(Lorg/json/JSONObject;Ljava/util/Map;)V", "Lio/cloudx/sdk/internal/tracker/SessionMetrics;", "sessionMetrics", "i", "(Lorg/json/JSONObject;Lio/cloudx/sdk/internal/tracker/SessionMetrics;)V", "Lorg/json/JSONArray;", "type", "", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "a", "(Lorg/json/JSONArray;Ljava/lang/String;F)V", "key", "d", "(Lorg/json/JSONObject;Ljava/lang/String;)Lorg/json/JSONObject;", "c", "(Lorg/json/JSONObject;Ljava/lang/String;)Lorg/json/JSONArray;", "Lio/cloudx/sdk/internal/privacy/PrivacyService;", "privacyService", "h", "(Lorg/json/JSONObject;Lio/cloudx/sdk/internal/privacy/PrivacyService;)V", "g", "(Lorg/json/JSONObject;)V", "apis", "Lkotlin/Pair;", "", "adSizeDp", "pos", "e", "(Lorg/json/JSONObject;Lorg/json/JSONArray;Lkotlin/Pair;I)V", "j", "", "", "m", "(Ljava/lang/Boolean;)Ljava/lang/Object;", "Lio/cloudx/sdk/internal/AdType;", "l", "(Lio/cloudx/sdk/internal/AdType;)Ljava/lang/String;", "", "k", "(F)D", "Lorg/json/JSONArray;", "SupportedCompanionTypes", "SupportedMimeTypes", "SupportedOrtbProtocols", "SupportedOrtbAPIs", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBidRequestProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BidRequestProvider.kt\nio/cloudx/sdk/internal/bid/BidRequestProviderKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 measureTime.kt\nkotlin/time/MeasureTimeKt\n+ 4 CXResult.kt\nio/cloudx/sdk/internal/util/CXResult\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,697:1\n216#2:698\n216#2,2:705\n217#2:710\n216#2:711\n216#2,2:712\n217#2:714\n95#3:699\n135#3,3:700\n24#4,2:703\n26#4,3:707\n1#5:715\n1869#6,2:716\n*S KotlinDebug\n*F\n+ 1 BidRequestProvider.kt\nio/cloudx/sdk/internal/bid/BidRequestProviderKt\n*L\n330#1:698\n349#1:705,2\n330#1:710\n410#1:711\n413#1:712,2\n410#1:714\n331#1:699\n331#1:700,3\n336#1:703,2\n336#1:707,3\n478#1:716,2\n*E\n"})
public final class BidRequestProviderKt {

    @NotNull
    public static final JSONArray a;

    @NotNull
    public static final JSONArray b;

    @NotNull
    public static final JSONArray c;

    @NotNull
    public static final JSONArray d;

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.bid.BidRequestProviderKt$putBidRequestAdapterExtras$1, reason: invalid class name */
    /* JADX INFO: compiled from: BidRequestProvider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.bid.BidRequestProviderKt", f = "BidRequestProvider.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {332}, m = "putBidRequestAdapterExtras", n = {"context", "adFormat", "metricsTracker", "metricsTelemetryTracker", "$this$putBidRequestAdapterExtras_u24lambda_u246", "network", "mark$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$7", "J$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return BidRequestProviderKt.putBidRequestAdapterExtras(null, null, null, null, null, null, this);
        }
    }

    static {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(1);
        jSONArray.put(2);
        a = jSONArray;
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put("video/mp4");
        jSONArray2.put("video/3gpp");
        jSONArray2.put("video/3gpp2");
        jSONArray2.put("video/x-m4v");
        jSONArray2.put("video/quicktime");
        b = jSONArray2;
        JSONArray jSONArray3 = new JSONArray();
        jSONArray3.put(2);
        jSONArray3.put(3);
        jSONArray3.put(4);
        jSONArray3.put(5);
        jSONArray3.put(6);
        jSONArray3.put(7);
        c = jSONArray3;
        JSONArray jSONArray4 = new JSONArray();
        jSONArray4.put(3);
        jSONArray4.put(5);
        jSONArray4.put(6);
        jSONArray4.put(7);
        d = jSONArray4;
    }

    public static final void a(JSONArray jSONArray, String str, float f) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", str);
        jSONObject.put(TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, f);
        jSONObject.put("vendor", "EXCHANGE");
        jSONArray.put(jSONObject);
    }

    public static final Object b(CloudXAdapterBidRequestExtrasProvider cloudXAdapterBidRequestExtrasProvider, Context context, CloudXAdFormat cloudXAdFormat, AdNetwork adNetwork, Continuation<? super CXResult<? extends Map<String, String>>> continuation) {
        BidRequestProviderKt$awaitBidExtras$block$1 bidRequestProviderKt$awaitBidExtras$block$1 = new BidRequestProviderKt$awaitBidExtras$block$1(context, cloudXAdFormat, adNetwork, cloudXAdapterBidRequestExtrasProvider, null);
        CloudXAdapterThreadRequirement extrasThreadRequirement = cloudXAdapterBidRequestExtrasProvider.getExtrasThreadRequirement();
        CloudXAdapterThreadRequirement.Companion companion = CloudXAdapterThreadRequirement.INSTANCE;
        if (Intrinsics.areEqual(extrasThreadRequirement, companion.getMAIN())) {
            return ThreadUtilsKt.withMainContext(new BidRequestProviderKt$awaitBidExtras$2(bidRequestProviderKt$awaitBidExtras$block$1, null), continuation);
        }
        return Intrinsics.areEqual(extrasThreadRequirement, companion.getBACKGROUND()) ? ThreadUtilsKt.withIOContext(new BidRequestProviderKt$awaitBidExtras$3(bidRequestProviderKt$awaitBidExtras$block$1, null), continuation) : bidRequestProviderKt$awaitBidExtras$block$1.invoke(continuation);
    }

    public static final JSONArray c(JSONObject jSONObject, String str) throws JSONException {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray != null) {
            return jSONArrayOptJSONArray;
        }
        JSONArray jSONArray = new JSONArray();
        jSONObject.put(str, jSONArray);
        return jSONArray;
    }

    public static final JSONObject d(JSONObject jSONObject, String str) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        if (jSONObjectOptJSONObject != null) {
            return jSONObjectOptJSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put(str, jSONObject2);
        return jSONObject2;
    }

    public static final void e(JSONObject jSONObject, JSONArray jSONArray, Pair<Integer, Integer> pair, int i) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray2 = new JSONArray();
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("w", pair.getFirst().intValue());
        jSONObject3.put("h", pair.getSecond().intValue());
        jSONArray2.put(jSONObject3);
        Unit unit = Unit.INSTANCE;
        jSONObject2.put("format", jSONArray2);
        jSONObject2.put("w", pair.getFirst().intValue());
        jSONObject2.put("h", pair.getSecond().intValue());
        jSONObject2.put("id", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
        jSONObject2.put("pos", i);
        jSONObject2.put("topframe", 1);
        jSONObject2.put("api", jSONArray);
        jSONObject.put("banner", jSONObject2);
    }

    public static final void f(JSONObject jSONObject, Map<AdNetwork, ? extends CloudXAdapterBidRequestExtrasProvider> map) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry<AdNetwork, ? extends CloudXAdapterBidRequestExtrasProvider> entry : map.entrySet()) {
            AdNetwork key = entry.getKey();
            Map<String, Object> mapProvideBidderParams = entry.getValue().provideBidderParams();
            if (mapProvideBidderParams != null) {
                String bidRequestString = AdNetworkKt.toBidRequestString(key);
                JSONObject jSONObject3 = new JSONObject();
                for (Map.Entry<String, Object> entry2 : mapProvideBidderParams.entrySet()) {
                    jSONObject3.put(entry2.getKey(), entry2.getValue());
                }
                Unit unit = Unit.INSTANCE;
                jSONObject2.put(bidRequestString, jSONObject3);
            }
        }
        if (jSONObject2.length() > 0) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("bidder", jSONObject2);
            Unit unit2 = Unit.INSTANCE;
            jSONObject.put("prebid", jSONObject4);
        }
    }

    public static final void g(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("ver", "1.2");
        jSONObject3.put("context", 1);
        jSONObject3.put("plcmttype", 4);
        jSONObject3.put("privacy", 1);
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("id", 2);
        jSONObject4.put("required", 1);
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("type", 1);
        jSONObject5.put("wmin", 1);
        jSONObject5.put("hmin", 1);
        Unit unit = Unit.INSTANCE;
        jSONObject4.put("img", jSONObject5);
        jSONArray.put(jSONObject4);
        JSONObject jSONObject6 = new JSONObject();
        jSONObject6.put("id", 7);
        jSONObject6.put("required", 1);
        JSONObject jSONObject7 = new JSONObject();
        jSONObject7.put("len", 140);
        jSONObject6.put("title", jSONObject7);
        jSONArray.put(jSONObject6);
        JSONObject jSONObject8 = new JSONObject();
        jSONObject8.put("id", 4);
        jSONObject8.put("required", 0);
        JSONObject jSONObject9 = new JSONObject();
        jSONObject9.put("type", 1);
        jSONObject9.put("len", 30);
        jSONObject8.put(JsonStorageKeyNames.DATA_KEY, jSONObject9);
        jSONArray.put(jSONObject8);
        JSONObject jSONObject10 = new JSONObject();
        jSONObject10.put("id", 5);
        jSONObject10.put("required", 0);
        JSONObject jSONObject11 = new JSONObject();
        jSONObject11.put("type", 2);
        jSONObject11.put("len", 90);
        jSONObject10.put(JsonStorageKeyNames.DATA_KEY, jSONObject11);
        jSONArray.put(jSONObject10);
        JSONObject jSONObject12 = new JSONObject();
        jSONObject12.put("id", 6);
        jSONObject12.put("required", 1);
        JSONObject jSONObject13 = new JSONObject();
        jSONObject13.put("type", 3);
        jSONObject13.put("len", 10);
        jSONObject12.put(JsonStorageKeyNames.DATA_KEY, jSONObject13);
        jSONArray.put(jSONObject12);
        JSONObject jSONObject14 = new JSONObject();
        jSONObject14.put("id", 3);
        jSONObject14.put("required", 1);
        JSONObject jSONObject15 = new JSONObject();
        jSONObject15.put("type", 12);
        jSONObject15.put("len", 15);
        jSONObject14.put(JsonStorageKeyNames.DATA_KEY, jSONObject15);
        jSONArray.put(jSONObject14);
        JSONObject jSONObject16 = new JSONObject();
        jSONObject16.put("id", 1);
        jSONObject16.put("required", 1);
        JSONObject jSONObject17 = new JSONObject();
        jSONObject17.put("type", 3);
        jSONObject17.put("wmin", 1);
        jSONObject17.put("hmin", 1);
        jSONObject16.put("img", jSONObject17);
        jSONArray.put(jSONObject16);
        JSONObject jSONObject18 = new JSONObject();
        jSONObject18.put("id", 8);
        jSONObject18.put("required", 0);
        JSONObject jSONObject19 = new JSONObject();
        jSONObject19.put("mimes", b);
        jSONObject19.put("protocols", c);
        jSONObject19.put("minduration", 1);
        jSONObject19.put("maxduration", 30);
        jSONObject18.put(MimeTypes.BASE_TYPE_VIDEO, jSONObject19);
        jSONArray.put(jSONObject18);
        jSONObject3.put("assets", jSONArray);
        JSONArray jSONArray2 = new JSONArray();
        JSONObject jSONObject20 = new JSONObject();
        jSONObject20.put("event", 1);
        jSONObject20.put("methods", new JSONArray().put(1));
        jSONArray2.put(jSONObject20);
        JSONObject jSONObject21 = new JSONObject();
        jSONObject21.put("event", 2);
        jSONObject21.put("methods", new JSONArray().put(1));
        jSONArray2.put(jSONObject21);
        JSONObject jSONObject22 = new JSONObject();
        jSONObject22.put("event", 3);
        jSONObject22.put("methods", new JSONArray().put(1));
        jSONArray2.put(jSONObject22);
        JSONObject jSONObject23 = new JSONObject();
        jSONObject23.put("event", 4);
        jSONObject23.put("methods", new JSONArray().put(1));
        jSONArray2.put(jSONObject23);
        jSONObject3.put("eventtrackers", jSONArray2);
        jSONObject2.put(AdActivity.REQUEST_KEY_EXTRA, jSONObject3.toString());
        jSONObject2.put("ver", "1.2");
        jSONObject.put("native", jSONObject2);
    }

    public static final void h(JSONObject jSONObject, PrivacyService privacyService) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        boolean zResolveGdprApplies = privacyService.resolveGdprApplies();
        jSONObject2.put("gdpr", m(Boolean.valueOf(zResolveGdprApplies)));
        JSONObject jSONObject3 = new JSONObject();
        String strExtractTcStringFromGpp = privacyService.extractTcStringFromGpp();
        if (strExtractTcStringFromGpp == null) {
            strExtractTcStringFromGpp = privacyService.tcString();
        }
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("gdpr_tcfv2_gdpr_applies", m(Boolean.valueOf(zResolveGdprApplies)));
        if (strExtractTcStringFromGpp != null && !StringsKt.isBlank(strExtractTcStringFromGpp)) {
            jSONObject4.put("gdpr_tcfv2_tc_string", strExtractTcStringFromGpp);
        }
        String strResolveUsPrivacyString = privacyService.resolveUsPrivacyString();
        if (strResolveUsPrivacyString != null) {
            jSONObject4.put("ccpa_us_privacy_string", strResolveUsPrivacyString);
        }
        if (jSONObject4.length() > 0) {
            jSONObject3.put("iab", jSONObject4);
        }
        String strResolveGppString = privacyService.resolveGppString();
        if (strResolveGppString != null) {
            jSONObject3.put("gpp", strResolveGppString);
        }
        List<Integer> listResolveGppSid = privacyService.resolveGppSid();
        if (listResolveGppSid != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator<T> it = listResolveGppSid.iterator();
            while (it.hasNext()) {
                jSONArray.put(((Number) it.next()).intValue());
            }
            jSONObject3.put("gpp_sid", jSONArray);
        }
        Unit unit = Unit.INSTANCE;
        jSONObject2.put("ext", jSONObject3);
        jSONObject.put("regs", jSONObject2);
    }

    public static final void i(JSONObject jSONObject, SessionMetrics sessionMetrics) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        a(jSONArray, "session_depth", sessionMetrics.getTotalImpressionCount());
        a(jSONArray, "session_depth_banner", sessionMetrics.getBannerImpressionCount());
        a(jSONArray, "session_depth_medium_rectangle", sessionMetrics.getMrecImpressionCount());
        a(jSONArray, "session_depth_full", sessionMetrics.getInterstitialImpressionCount());
        a(jSONArray, "session_depth_rewarded", sessionMetrics.getRewardedImpressionCount());
        a(jSONArray, "session_depth_native", sessionMetrics.getNativeImpressionCount());
        a(jSONArray, "session_duration", sessionMetrics.getDurationSeconds());
        Unit unit = Unit.INSTANCE;
        jSONObject.put("metric", jSONArray);
    }

    public static final void j(JSONObject jSONObject, JSONArray jSONArray, Pair<Integer, Integer> pair, int i) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("api", jSONArray);
        jSONObject2.put("companiontype", a);
        jSONObject2.put("mimes", b);
        jSONObject2.put("protocols", c);
        jSONObject2.put("placement", 5);
        jSONObject2.put("plcmt", 3);
        jSONObject2.put("linearity", 1);
        jSONObject2.put("w", pair.getFirst().intValue());
        jSONObject2.put("h", pair.getSecond().intValue());
        jSONObject2.put("pos", i);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("videotype", Constants.PLACEMENT_TYPE_REWARDED);
        Unit unit = Unit.INSTANCE;
        jSONObject2.put("ext", jSONObject3);
        jSONObject.put(MimeTypes.BASE_TYPE_VIDEO, jSONObject2);
    }

    public static final double k(float f) {
        return ((double) MathKt.roundToInt(((double) f) * 100.0d)) / 100.0d;
    }

    public static final String l(AdType adType) {
        if (adType instanceof AdType.Banner.Standard) {
            return "banner";
        }
        if (adType instanceof AdType.Banner.MREC) {
            return "mrec";
        }
        if (adType instanceof AdType.Interstitial) {
            return Constants.PLACEMENT_TYPE_INTERSTITIAL;
        }
        if (adType instanceof AdType.Rewarded) {
            return Constants.PLACEMENT_TYPE_REWARDED;
        }
        if (adType instanceof AdType.Native) {
            return "native";
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final Object m(Boolean bool) {
        Object obj;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            obj = 1;
        } else if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            obj = 0;
        } else {
            if (bool != null) {
                throw new NoWhenBranchMatchedException();
            }
            obj = JSONObject.NULL;
        }
        Intrinsics.checkNotNull(obj);
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0093  */
    /* JADX WARN: Code duplicated, block: B:19:0x00c9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:23:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:25:0x0105  */
    /* JADX WARN: Code duplicated, block: B:27:0x0119  */
    /* JADX WARN: Code duplicated, block: B:31:0x0146 A[LOOP:0: B:29:0x0140->B:31:0x0146, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:33:0x0162  */
    /* JADX WARN: Code duplicated, block: B:35:0x0166  */
    /* JADX WARN: Code duplicated, block: B:37:0x016e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0186  */
    /* JADX WARN: Code duplicated, block: B:41:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00ca -> B:21:0x00db). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.VisibleForTesting
    @org.jetbrains.annotations.Nullable
    public static final java.lang.Object putBidRequestAdapterExtras(@org.jetbrains.annotations.NotNull org.json.JSONObject r25, @org.jetbrains.annotations.NotNull android.content.Context r26, @org.jetbrains.annotations.NotNull java.util.Map<io.cloudx.sdk.internal.AdNetwork, ? extends io.cloudx.sdk.adapter.CloudXAdapterBidRequestExtrasProvider> r27, @org.jetbrains.annotations.NotNull io.cloudx.sdk.CloudXAdFormat r28, @org.jetbrains.annotations.Nullable io.cloudx.sdk.internal.tracker.metrics.MetricsTracking r29, @org.jetbrains.annotations.Nullable io.cloudx.sdk.internal.telemetry.MetricsTelemetryTracker r30, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r31) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 433
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.cloudx.sdk.internal.bid.BidRequestProviderKt.putBidRequestAdapterExtras(org.json.JSONObject, android.content.Context, java.util.Map, io.cloudx.sdk.CloudXAdFormat, io.cloudx.sdk.internal.tracker.metrics.MetricsTracking, io.cloudx.sdk.internal.telemetry.MetricsTelemetryTracker, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
