package io.cloudx.sdk.internal.tracker.metrics;

import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.internal.AdNetwork;
import io.cloudx.sdk.internal.AdType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: compiled from: MetricsData.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0006J\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\tJ\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\tJ\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0006J\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\fJ\u000e\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0006J\u000e\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!J\u0016\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u0001J\u0006\u0010%\u001a\u00020&J\u0006\u0010'\u001a\u00020\u0006J\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010)R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lio/cloudx/sdk/internal/tracker/metrics/MetricsData;", "", "<init>", "()V", "map", "", "", "durationMs", "ms", "", "httpCode", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, "", "errorMessage", "msg", "requestSize", "bytes", "responseSize", "adNetwork", "network", "Lio/cloudx/sdk/internal/AdNetwork;", "adFormat", "adType", "Lio/cloudx/sdk/internal/AdType;", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "id", "bidRank", "rank", "bidId", MRAIDPresenter.ERROR, "Lio/cloudx/sdk/CloudXError;", "cause", "throwable", "", "put", "key", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "toJsonObject", "Lorg/json/JSONObject;", "toJson", "toMap", "", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMetricsData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetricsData.kt\nio/cloudx/sdk/internal/tracker/metrics/MetricsData\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,43:1\n1#2:44\n*E\n"})
public final class MetricsData {

    @NotNull
    private final Map<String, Object> map = new LinkedHashMap();

    @NotNull
    public final MetricsData adFormat(@NotNull AdType adType) {
        Intrinsics.checkNotNullParameter(adType, "adType");
        this.map.put("adFormat", adType.getCom.unity3d.ads.metadata.MediationMetaData.KEY_NAME java.lang.String());
        return this;
    }

    @NotNull
    public final MetricsData adNetwork(@NotNull AdNetwork network) {
        Intrinsics.checkNotNullParameter(network, "network");
        this.map.put("adNetwork", network.getNetworkName());
        return this;
    }

    @NotNull
    public final MetricsData adUnitId(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.map.put(HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, id);
        return this;
    }

    @NotNull
    public final MetricsData bidId(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.map.put("bidId", id);
        return this;
    }

    @NotNull
    public final MetricsData bidRank(int rank) {
        this.map.put("bidRank", Integer.valueOf(rank));
        return this;
    }

    @NotNull
    public final MetricsData cause(@NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.map.put("errorCause", throwable.toString());
        return this;
    }

    @NotNull
    public final MetricsData durationMs(long ms) {
        this.map.put("duration", Long.valueOf(ms));
        return this;
    }

    @NotNull
    public final MetricsData error(@NotNull CloudXError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.map.put("errorCode", Integer.valueOf(error.getCode().getCode()));
        errorMessage(error.getMessage());
        Throwable cause = error.getCause();
        if (cause != null) {
            cause(cause);
        }
        return this;
    }

    @NotNull
    public final MetricsData errorMessage(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.map.put("errorMessage", msg);
        return this;
    }

    @NotNull
    public final MetricsData httpCode(int code) {
        this.map.put("httpCode", Integer.valueOf(code));
        return this;
    }

    @NotNull
    public final MetricsData put(@NotNull String key, @NotNull Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.map.put(key, value);
        return this;
    }

    @NotNull
    public final MetricsData requestSize(long bytes) {
        this.map.put("requestSize", Long.valueOf(bytes));
        return this;
    }

    @NotNull
    public final MetricsData responseSize(long bytes) {
        this.map.put("responseSize", Long.valueOf(bytes));
        return this;
    }

    @NotNull
    public final String toJson() {
        String string = toJsonObject().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    public final JSONObject toJsonObject() {
        return new JSONObject(this.map);
    }

    @NotNull
    public final Map<String, Object> toMap() {
        return MapsKt.toMap(this.map);
    }
}
