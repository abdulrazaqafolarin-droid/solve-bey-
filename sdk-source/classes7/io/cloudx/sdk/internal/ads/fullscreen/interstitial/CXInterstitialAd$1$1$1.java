package io.cloudx.sdk.internal.ads.fullscreen.interstitial;

import io.cloudx.sdk.internal.ads.PubBidRequestExtras;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: CXInterstitialAd.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public /* synthetic */ class CXInterstitialAd$1$1$1 extends FunctionReferenceImpl implements Function0<Map<String, ? extends Object>> {
    public CXInterstitialAd$1$1$1(Object obj) {
        super(0, obj, PubBidRequestExtras.class, "snapshot", "snapshot()Ljava/util/Map;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final Map<String, Object> invoke() {
        return ((PubBidRequestExtras) this.receiver).snapshot();
    }
}
