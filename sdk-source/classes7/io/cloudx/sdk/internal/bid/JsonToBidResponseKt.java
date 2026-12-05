package io.cloudx.sdk.internal.bid;

import android.os.Bundle;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.AdNetwork;
import io.cloudx.sdk.internal.AdNetworkKt;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.renderer.CreativeType;
import io.cloudx.sdk.internal.telemetry.EventTelemetryTracker;
import io.cloudx.sdk.internal.tracker.EventTracker;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.CXResultKt;
import io.cloudx.sdk.internal.util.JsonObjectKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: JsonToBidResponse.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a.\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0080@¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\u0007*\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r*\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a-\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014*\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a-\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0014*\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0017\u001a\u0013\u0010\u001b\u001a\u00020\u001a*\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001e\u001a\u00020\u001d*\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0013\u0010 \u001a\u00020\u000e*\u00020\nH\u0002¢\u0006\u0004\b \u0010!\u001a\u0013\u0010\"\u001a\u00020\u0000*\u00020\nH\u0002¢\u0006\u0004\b\"\u0010#\u001a\u0013\u0010%\u001a\u00020$*\u00020\nH\u0002¢\u0006\u0004\b%\u0010&\u001a\u0015\u0010(\u001a\u0004\u0018\u00010'*\u00020\nH\u0002¢\u0006\u0004\b(\u0010)\u001a\u0013\u0010+\u001a\u00020**\u00020\nH\u0002¢\u0006\u0004\b+\u0010,\u001a\u0019\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u0014*\u00020\u0012H\u0002¢\u0006\u0004\b.\u0010/\u001a\u0019\u00101\u001a\b\u0012\u0004\u0012\u0002000\u0014*\u00020\u0012H\u0002¢\u0006\u0004\b1\u0010/\u001a\u001d\u00103\u001a\u0004\u0018\u00010\u0000*\u00020\n2\u0006\u00102\u001a\u00020\u0000H\u0002¢\u0006\u0004\b3\u00104\"\u0014\u00107\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00106¨\u00068"}, d2 = {"", "json", "Lio/cloudx/sdk/internal/tracker/EventTracker;", "eventTracker", "Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;", "eventTelemetryTracker", "Lio/cloudx/sdk/internal/util/CXResult;", "Lio/cloudx/sdk/internal/bid/BidResponse;", "jsonToBidResponse", "(Ljava/lang/String;Lio/cloudx/sdk/internal/tracker/EventTracker;Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lorg/json/JSONObject;", "j", "(Lorg/json/JSONObject;)Lio/cloudx/sdk/internal/bid/BidResponse;", "", "", "Lio/cloudx/sdk/internal/bid/Participant;", "i", "(Lorg/json/JSONObject;)Ljava/util/Map;", "Lorg/json/JSONArray;", "participants", "", "Lio/cloudx/sdk/internal/bid/SeatBid;", "m", "(Lorg/json/JSONArray;Ljava/util/Map;)Ljava/util/List;", "Lio/cloudx/sdk/internal/bid/Bid;", "k", "Lio/cloudx/sdk/internal/AdNetwork;", "a", "(Lorg/json/JSONObject;)Lio/cloudx/sdk/internal/AdNetwork;", "", "f", "(Lorg/json/JSONObject;)D", "e", "(Lorg/json/JSONObject;)I", "c", "(Lorg/json/JSONObject;)Ljava/lang/String;", "Landroid/os/Bundle;", "b", "(Lorg/json/JSONObject;)Landroid/os/Bundle;", "Lio/cloudx/sdk/internal/renderer/CreativeType;", "d", "(Lorg/json/JSONObject;)Lio/cloudx/sdk/internal/renderer/CreativeType;", "Lio/cloudx/sdk/internal/bid/NonBidInfo;", "h", "(Lorg/json/JSONObject;)Lio/cloudx/sdk/internal/bid/NonBidInfo;", "Lio/cloudx/sdk/internal/bid/SeatNonBid;", "n", "(Lorg/json/JSONArray;)Ljava/util/List;", "Lio/cloudx/sdk/internal/bid/NonBid;", "l", "key", "g", "(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;", "Lio/cloudx/sdk/CloudXLogger;", "Lio/cloudx/sdk/CloudXLogger;", "logger", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJsonToBidResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsonToBidResponse.kt\nio/cloudx/sdk/internal/bid/JsonToBidResponseKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,249:1\n1#2:250\n*E\n"})
public final class JsonToBidResponseKt {

    @NotNull
    public static final CloudXLogger a = CXLogger.INSTANCE.forComponent("jsonToBidResponse");

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.bid.JsonToBidResponseKt$jsonToBidResponse$2, reason: invalid class name */
    /* JADX INFO: compiled from: JsonToBidResponse.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lio/cloudx/sdk/internal/util/CXResult;", "Lio/cloudx/sdk/internal/bid/BidResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.bid.JsonToBidResponseKt$jsonToBidResponse$2", f = "JsonToBidResponse.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CXResult<? extends BidResponse>>, Object> {
        final /* synthetic */ EventTelemetryTracker $eventTelemetryTracker;
        final /* synthetic */ EventTracker $eventTracker;
        final /* synthetic */ String $json;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, EventTracker eventTracker, EventTelemetryTracker eventTelemetryTracker, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$json = str;
            this.$eventTracker = eventTracker;
            this.$eventTelemetryTracker = eventTelemetryTracker;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$json, this.$eventTracker, this.$eventTelemetryTracker, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super CXResult<? extends BidResponse>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super CXResult<BidResponse>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            JSONObject jSONObjectOptJSONObject;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                JSONObject jSONObject = new JSONObject(this.$json);
                if (jSONObject.has("seatbid")) {
                    return new CXResult.Success(JsonToBidResponseKt.j(jSONObject));
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("ext");
                String string = (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("errors")) == null) ? null : jSONObjectOptJSONObject.toString();
                CloudXLogger.DefaultImpls.d$default(JsonToBidResponseKt.a, "No seatbid — interpreting as no-bid. Ext errors: " + string, null, 2, null);
                NonBidInfo nonBidInfoH = JsonToBidResponseKt.h(jSONObject);
                String strNonBidSummary = NonBidSummaryKt.nonBidSummary(nonBidInfoH.getNbr(), nonBidInfoH.b());
                if (strNonBidSummary != null) {
                    str = "No bids in auction response. " + strNonBidSummary;
                } else {
                    str = null;
                }
                return CXResultKt.toFailure$default(CloudXErrorCode.INSTANCE.getNO_FILL(), str, null, 2, null);
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                JsonToBidResponseKt.a.e("Failed to parse bid response", e2);
                this.$eventTracker.trackError("Bid response JSON parsing failed: " + e2.getMessage(), ExceptionsKt.stackTraceToString(e2));
                this.$eventTelemetryTracker.trackError("Bid response JSON parsing failed: " + e2.getMessage(), ExceptionsKt.stackTraceToString(e2));
                return CXResultKt.toFailure$default(CloudXErrorCode.INSTANCE.getNETWORK_INVALID_RESPONSE(), null, e2, 1, null);
            }
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super CXResult<BidResponse>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final AdNetwork a(JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getJSONObject("ext").getJSONObject("cloudx").getString("adaptercode");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return AdNetworkKt.toAdNetwork(string);
    }

    public static final Bundle b(JSONObject jSONObject) throws JSONException {
        Bundle bundle;
        JSONObject jSONObject2 = jSONObject.getJSONObject("ext").getJSONObject("cloudx");
        JSONObject jSONObject3 = jSONObject2.has("adapter_extras") ? jSONObject2.getJSONObject("adapter_extras") : null;
        if (jSONObject3 != null && (bundle = JsonObjectKt.toBundle(jSONObject3)) != null) {
            return bundle;
        }
        Bundle EMPTY = Bundle.EMPTY;
        Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        return EMPTY;
    }

    public static final String c(JSONObject jSONObject) {
        String strOptString = jSONObject.getJSONObject("ext").getJSONObject("cloudx").optString("bidTelemetryPayload", "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        return strOptString;
    }

    public static final CreativeType d(JSONObject jSONObject) {
        String strOptString;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ext");
        if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("crtype")) == null) {
            return null;
        }
        if (StringsKt.isBlank(strOptString)) {
            strOptString = null;
        }
        if (strOptString != null) {
            return CreativeType.INSTANCE.from(strOptString);
        }
        return null;
    }

    public static final int e(JSONObject jSONObject) {
        return jSONObject.getJSONObject("ext").getJSONObject("cloudx").getInt("rank");
    }

    public static final double f(JSONObject jSONObject) {
        return jSONObject.getJSONObject("ext").getJSONObject("cloudx").getDouble("revenue");
    }

    public static final String g(JSONObject jSONObject, String str) {
        Object objOpt = jSONObject.opt(str);
        if (objOpt == null || Intrinsics.areEqual(objOpt, JSONObject.NULL)) {
            return null;
        }
        return objOpt.toString();
    }

    public static final NonBidInfo h(JSONObject jSONObject) {
        List<SeatNonBid> listEmptyList;
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        Integer num = null;
        if (jSONObject.has("nbr") && !jSONObject.isNull("nbr")) {
            Integer numValueOf = Integer.valueOf(jSONObject.optInt("nbr"));
            if (jSONObject.opt("nbr") instanceof Number) {
                num = numValueOf;
            }
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("ext");
        if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("prebid")) == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("seatnonbid")) == null || (listEmptyList = n(jSONArrayOptJSONArray)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return new NonBidInfo(num, listEmptyList);
    }

    public static final Map<Integer, Participant> i(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray;
        int iOptInt;
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("ext");
        if (jSONObjectOptJSONObject3 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("cloudx")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("auction")) == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("participants")) == null) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject4 != null && (iOptInt = jSONObjectOptJSONObject4.optInt("rank", -1)) >= 0) {
                Integer numValueOf = Integer.valueOf(iOptInt);
                String strOptString = jSONObjectOptJSONObject4.optString("round");
                if (StringsKt.isBlank(strOptString)) {
                    strOptString = null;
                }
                String strOptString2 = jSONObjectOptJSONObject4.optString("lineItemId");
                linkedHashMap.put(numValueOf, new Participant(strOptString, StringsKt.isBlank(strOptString2) ? null : strOptString2));
            }
        }
        return linkedHashMap;
    }

    public static final BidResponse j(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        String string = jSONObject.getString("id");
        NonBidInfo nonBidInfoH = h(jSONObject);
        Map<Integer, Participant> mapI = i(jSONObject);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("ext");
        String str = "";
        if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("cloudx")) != null && (strOptString = jSONObjectOptJSONObject.optString("auctionTelemetryPayload", "")) != null) {
            str = strOptString;
        }
        Intrinsics.checkNotNull(string);
        JSONArray jSONArray = jSONObject.getJSONArray("seatbid");
        Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
        return new BidResponse(string, m(jSONArray, mapI), str, nonBidInfoH.getNbr(), nonBidInfoH.b());
    }

    @Nullable
    public static final Object jsonToBidResponse(@NotNull String str, @NotNull EventTracker eventTracker, @NotNull EventTelemetryTracker eventTelemetryTracker, @NotNull Continuation<? super CXResult<BidResponse>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, eventTracker, eventTelemetryTracker, null), continuation);
    }

    public static final List<Bid> k(JSONArray jSONArray, Map<Integer, Participant> map) throws JSONException {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (int length = jSONArray.length(); i < length; length = length) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            Intrinsics.checkNotNull(jSONObject);
            AdNetwork adNetworkA = a(jSONObject);
            CreativeType creativeTypeD = d(jSONObject);
            if (Intrinsics.areEqual(adNetworkA, AdNetwork.CloudX.INSTANCE) && creativeTypeD == null) {
                CloudXLogger.DefaultImpls.e$default(a, "CloudX bid missing required ext.crtype -- skipping bid", null, 2, null);
            } else {
                int iE = e(jSONObject);
                Participant participant = map.get(Integer.valueOf(iE));
                String string = jSONObject.getString("id");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = jSONObject.getString("adm");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                double dF = f(jSONObject);
                Bundle bundleB = b(jSONObject);
                String strOptString = jSONObject.optString("dealid");
                String str = StringsKt.isBlank(strOptString) ? null : strOptString;
                String strOptString2 = jSONObject.optString("crid");
                arrayList.add(new Bid(string, string2, dF, adNetworkA, iE, bundleB, jSONObject, creativeTypeD, str, StringsKt.isBlank(strOptString2) ? null : strOptString2, participant != null ? participant.getRoundId() : null, participant != null ? participant.getLineItemId() : null, c(jSONObject)));
            }
            i++;
        }
        return arrayList;
    }

    public static final List<NonBid> l(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(new NonBid(g(jSONObjectOptJSONObject, "impid"), jSONObjectOptJSONObject.optInt("statuscode", 0)));
            }
        }
        return arrayList;
    }

    public static final List<SeatBid> m(JSONArray jSONArray, Map<Integer, Participant> map) throws JSONException {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONArray jSONArray2 = jSONArray.getJSONObject(i).getJSONArray("bid");
            Intrinsics.checkNotNullExpressionValue(jSONArray2, "getJSONArray(...)");
            arrayList.add(new SeatBid(k(jSONArray2, map)));
        }
        return arrayList;
    }

    public static final List<SeatNonBid> n(JSONArray jSONArray) {
        List<NonBid> listEmptyList;
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("nonbid");
                if (jSONArrayOptJSONArray == null || (listEmptyList = l(jSONArrayOptJSONArray)) == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                arrayList.add(new SeatNonBid(g(jSONObjectOptJSONObject, "seat"), listEmptyList));
            }
        }
        return arrayList;
    }
}
