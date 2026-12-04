package com.mathsolvenow.panda.app.ad.cloudx.bid;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.preference.Preferences;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SessionFloorStore.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u0003J'\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/cloudx/bid/SessionFloorStore;", "", "<init>", "()V", "", "getFloor", "()Ljava/lang/Double;", "floor", "", "source", "", "updateFloor", "(DLjava/lang/String;)V", "reset", "before", "after", "a", "(DDLjava/lang/String;)V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SessionFloorStore {

    @NotNull
    public static final SessionFloorStore INSTANCE = new SessionFloorStore();

    public static /* synthetic */ void updateFloor$default(SessionFloorStore sessionFloorStore, double d, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        sessionFloorStore.updateFloor(d, str);
    }

    public final void a(double before, double after, String source) {
        FirebaseLogger.INSTANCE.logEvent("ads_session_floor_updated", BidSession.INSTANCE.decoratedParams(TuplesKt.to("floor_before", Double.valueOf(before)), TuplesKt.to("floor_after", Double.valueOf(after)), TuplesKt.to("delta", Double.valueOf(after - before)), TuplesKt.to("source", source)));
    }

    @Nullable
    public final Double getFloor() {
        double d = Preferences.INSTANCE.getGlobal().getDouble("cxbid_ocr_session_floor", -1.0d);
        if (d > 0.0d) {
            return Double.valueOf(d);
        }
        return null;
    }

    public final void reset() {
        Double floor = getFloor();
        double dDoubleValue = floor != null ? floor.doubleValue() : 0.0d;
        Preferences.INSTANCE.getGlobal().remove("cxbid_ocr_session_floor");
        LogUtils.INSTANCE.debugInfo("广告服务-CXbid-FloorStore", "session_floor 已重置");
        a(dDoubleValue, 0.0d, "reset_no_winner");
    }

    public final void updateFloor(double floor, @NotNull String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (floor <= 0.0d) {
            return;
        }
        Double floor2 = getFloor();
        double dDoubleValue = floor2 != null ? floor2.doubleValue() : 0.0d;
        Preferences.INSTANCE.getGlobal().putDouble("cxbid_ocr_session_floor", floor);
        LogUtils.INSTANCE.debugInfo("广告服务-CXbid-FloorStore", "session_floor 更新 floor(eCPM)=" + floor + " source=" + source);
        a(dDoubleValue, floor, source);
    }
}
