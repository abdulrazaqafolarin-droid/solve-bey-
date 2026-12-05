package io.cloudx.sdk.internal.tracker.winloss;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import com.unity3d.services.core.di.ServiceProvider;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.internal.bid.Bid;
import io.cloudx.sdk.internal.tracker.TrackingFieldResolver;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: WinLossFieldResolver.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJB\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012JH\u0010\u0013\u001a\u0004\u0018\u00010\u00012\u0006\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lio/cloudx/sdk/internal/tracker/winloss/WinLossFieldResolver;", "", "payloadMap", "", "", "trackingFieldResolver", "Lio/cloudx/sdk/internal/tracker/TrackingFieldResolver;", "<init>", "(Ljava/util/Map;Lio/cloudx/sdk/internal/tracker/TrackingFieldResolver;)V", "buildWinLossPayload", "auctionId", "bid", "Lio/cloudx/sdk/internal/bid/Bid;", "lossReason", "Lio/cloudx/sdk/internal/tracker/winloss/LossReason;", "bidLifecycleEvent", "Lio/cloudx/sdk/internal/tracker/winloss/BidLifecycleEvent;", MRAIDPresenter.ERROR, "Lio/cloudx/sdk/CloudXError;", "resolveWinLossField", "payloadKey", "fieldPath", "serializeError", "Lorg/json/JSONObject;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWinLossFieldResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WinLossFieldResolver.kt\nio/cloudx/sdk/internal/tracker/winloss/WinLossFieldResolver\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,63:1\n216#2,2:64\n1#3:66\n*S KotlinDebug\n*F\n+ 1 WinLossFieldResolver.kt\nio/cloudx/sdk/internal/tracker/winloss/WinLossFieldResolver\n*L\n20#1:64,2\n*E\n"})
public final class WinLossFieldResolver {

    @NotNull
    private final Map<String, String> payloadMap;

    @NotNull
    private final TrackingFieldResolver trackingFieldResolver;

    public WinLossFieldResolver(@NotNull Map<String, String> payloadMap, @NotNull TrackingFieldResolver trackingFieldResolver) {
        Intrinsics.checkNotNullParameter(payloadMap, "payloadMap");
        Intrinsics.checkNotNullParameter(trackingFieldResolver, "trackingFieldResolver");
        this.payloadMap = payloadMap;
        this.trackingFieldResolver = trackingFieldResolver;
    }

    public static /* synthetic */ Map buildWinLossPayload$default(WinLossFieldResolver winLossFieldResolver, String str, Bid bid, LossReason lossReason, BidLifecycleEvent bidLifecycleEvent, CloudXError cloudXError, int i, Object obj) {
        if ((i & 16) != 0) {
            cloudXError = null;
        }
        return winLossFieldResolver.buildWinLossPayload(str, bid, lossReason, bidLifecycleEvent, cloudXError);
    }

    private final Object resolveWinLossField(String auctionId, Bid bid, LossReason lossReason, String payloadKey, String fieldPath, BidLifecycleEvent bidLifecycleEvent, CloudXError error) {
        if (Intrinsics.areEqual(payloadKey, "notificationType")) {
            if (bidLifecycleEvent != null) {
                return bidLifecycleEvent.getNotificationType();
            }
            return null;
        }
        if (Intrinsics.areEqual(payloadKey, "bid")) {
            if (bid != null) {
                return bid.getRawJson();
            }
            return null;
        }
        if (Intrinsics.areEqual(fieldPath, "sdk.sdk")) {
            return ServiceProvider.NAMED_SDK;
        }
        if (Intrinsics.areEqual(fieldPath, "sdk.error")) {
            if (error != null) {
                return serializeError(error);
            }
            return null;
        }
        if (Intrinsics.areEqual(fieldPath, "sdk.lossReasonCode")) {
            return Integer.valueOf(lossReason.getCode());
        }
        return this.trackingFieldResolver.resolveField(auctionId, fieldPath, bid != null ? bid.getId() : null);
    }

    private final JSONObject serializeError(CloudXError error) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, error.getCode().getName());
        jSONObject.put("message", error.getMessage());
        return jSONObject;
    }

    @NotNull
    public final Map<String, Object> buildWinLossPayload(@NotNull String auctionId, @Nullable Bid bid, @NotNull LossReason lossReason, @Nullable BidLifecycleEvent bidLifecycleEvent, @Nullable CloudXError error) {
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        Intrinsics.checkNotNullParameter(lossReason, "lossReason");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : this.payloadMap.entrySet()) {
            String key = entry.getKey();
            Object objResolveWinLossField = resolveWinLossField(auctionId, bid, lossReason, key, entry.getValue(), bidLifecycleEvent, error);
            if (objResolveWinLossField != null) {
                linkedHashMap.put(key, objResolveWinLossField);
            }
        }
        return linkedHashMap;
    }
}
