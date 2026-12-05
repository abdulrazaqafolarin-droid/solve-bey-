package io.cloudx.sdk.internal.ads;

import com.tiktok.appevents.contents.TTContentsEventConstants;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.bid.PubBidRequestExtrasPayloadKt;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: compiled from: PubBidRequestExtras.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lio/cloudx/sdk/internal/ads/PubBidRequestExtras;", "", "<init>", "()V", "", "key", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "", "set", "(Ljava/lang/String;Ljava/lang/Object;)V", "", "snapshot", "()Ljava/util/Map;", "Lio/cloudx/sdk/CloudXLogger;", "a", "Lio/cloudx/sdk/CloudXLogger;", "logger", "Ljava/util/concurrent/ConcurrentHashMap;", "b", "Ljava/util/concurrent/ConcurrentHashMap;", "map", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PubBidRequestExtras {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger = CXLogger.INSTANCE.forComponent("PubBidRequestExtras");

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ConcurrentHashMap<String, Object> map = new ConcurrentHashMap<>();

    public final void set(@NotNull String key, @Nullable Object value) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        if (StringsKt.isBlank(key)) {
            CloudXLogger.DefaultImpls.w$default(this.logger, "Ignoring local extra parameter with empty key", null, 2, null);
            return;
        }
        if (value == null) {
            this.map.remove(key);
            return;
        }
        Object objCoercePubBidRequestExtra = PubBidRequestExtrasPayloadKt.coercePubBidRequestExtra(key, value, this.logger);
        if (objCoercePubBidRequestExtra == null) {
            return;
        }
        this.map.put(key, objCoercePubBidRequestExtra);
    }

    @NotNull
    public final Map<String, Object> snapshot() {
        return new HashMap(this.map);
    }
}
