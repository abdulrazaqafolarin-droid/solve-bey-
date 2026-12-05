package com.didichuxing.doraemonkit.kit.performance;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: PerformanceValueListener.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\b"}, d2 = {"Lcom/didichuxing/doraemonkit/kit/performance/PerformanceValueListener;", "", "onGetCPU", "", SDKConstants.PARAM_VALUE, "", "onGetFPS", "onGetMemory", "dokit-no-op_release"}, k = 1, mv = {1, 4, 2})
public interface PerformanceValueListener {
    void onGetCPU(float value);

    void onGetFPS(float value);

    void onGetMemory(float value);
}
