package com.mathsolvenow.panda.app.ad.helper;

import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.panda.app.ad.AdLocal;
import com.mathsolvenow.panda.app.ad.AdPosition;
import com.mathsolvenow.panda.app.ad.AdType;
import com.mathsolvenow.panda.app.ad.helper.NativeHistoryAdHelper;
import com.mathsolvenow.panda.app.ad.manager.AdUnitIds;
import com.mathsolvenow.panda.app.ad.manager.NativeAdManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: NativeHistoryAdHelper.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u001b\u0010\t\u001a\u00020\u00028TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/helper/NativeHistoryAdHelper;", "Lcom/mathsolvenow/panda/app/ad/helper/BaseAdHelper;", "Lcom/mathsolvenow/panda/app/ad/manager/NativeAdManager;", "<init>", "()V", "f", "Lkotlin/Lazy;", "getAdManager", "()Lcom/mathsolvenow/panda/app/ad/manager/NativeAdManager;", "adManager", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NativeHistoryAdHelper extends BaseAdHelper<NativeAdManager> {

    @NotNull
    public static final NativeHistoryAdHelper INSTANCE = new NativeHistoryAdHelper();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Lazy adManager = LazyKt.lazy(new Function0() { // from class: w0.o
        public final Object invoke() {
            return NativeHistoryAdHelper.n();
        }
    });

    public NativeHistoryAdHelper() {
        super(AdType.NATIVE_AD);
    }

    public static final NativeAdManager n() {
        return new NativeAdManager(KtxKt.getAppContext(), AdUnitIds.INSTANCE.getNATIVE_HISTORY_AD_ID(), AdLocal.History, AdPosition.History);
    }

    @Override // com.mathsolvenow.panda.app.ad.helper.BaseAdHelper
    @NotNull
    public NativeAdManager getAdManager() {
        return (NativeAdManager) adManager.getValue();
    }
}
