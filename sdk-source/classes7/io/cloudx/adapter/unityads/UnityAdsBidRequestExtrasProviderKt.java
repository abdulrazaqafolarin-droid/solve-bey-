package io.cloudx.adapter.unityads;

import com.unity3d.ads.AdFormat;
import io.cloudx.sdk.CloudXAdFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UnityAdsBidRequestExtrasProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/CloudXAdFormat;", "Lcom/unity3d/ads/AdFormat;", "a", "(Lio/cloudx/sdk/CloudXAdFormat;)Lcom/unity3d/ads/AdFormat;", "adapter-unityads_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UnityAdsBidRequestExtrasProviderKt {
    public static final AdFormat a(CloudXAdFormat cloudXAdFormat) {
        String name = cloudXAdFormat.getName();
        CloudXAdFormat.Companion companion = CloudXAdFormat.INSTANCE;
        if (Intrinsics.areEqual(name, companion.getBANNER().getName()) || Intrinsics.areEqual(name, companion.getMREC().getName())) {
            return AdFormat.BANNER;
        }
        if (Intrinsics.areEqual(name, companion.getINTERSTITIAL().getName())) {
            return AdFormat.INTERSTITIAL;
        }
        return Intrinsics.areEqual(name, companion.getREWARDED().getName()) ? AdFormat.REWARDED : AdFormat.UNSPECIFIED;
    }
}
