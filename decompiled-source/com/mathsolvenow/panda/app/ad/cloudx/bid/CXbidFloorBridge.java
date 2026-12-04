package com.mathsolvenow.panda.app.ad.cloudx.bid;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.ad.AdPosition;
import com.mathsolvenow.panda.app.util.ABTest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CXbidFloorBridge.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/cloudx/bid/CXbidFloorBridge;", "", "<init>", "()V", "", "adPosition", "", "actualValueUsd", "source", "", "notifyPaidEvent", "(Ljava/lang/String;DLjava/lang/String;)V", "", "a", "()Z", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CXbidFloorBridge {

    @NotNull
    public static final CXbidFloorBridge INSTANCE = new CXbidFloorBridge();

    public final boolean a() {
        return ABTest.INSTANCE.isCloudXExperiment();
    }

    public final void notifyPaidEvent(@NotNull String adPosition, double actualValueUsd, @NotNull String source) {
        Intrinsics.checkNotNullParameter(adPosition, "adPosition");
        Intrinsics.checkNotNullParameter(source, "source");
        if (Intrinsics.areEqual(adPosition, AdPosition.Ocr.getValue()) && a() && actualValueUsd > 0.0d) {
            LogUtils.INSTANCE.debugInfo("广告服务-CXbid-FloorBridge", "onPaid 校准入口 rawValue=" + actualValueUsd + " source=" + source);
            OcrCXbidHelper.INSTANCE.updateFloorFromPaidEvent(actualValueUsd, source);
        }
    }
}
