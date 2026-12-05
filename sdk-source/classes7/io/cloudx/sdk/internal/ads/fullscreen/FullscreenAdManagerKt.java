package io.cloudx.sdk.internal.ads.fullscreen;

import kotlin.Metadata;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: FullscreenAdManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\"\u001a\u0010\u0004\u001a\u00020\u0001*\u0004\u0018\u00010\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lkotlinx/coroutines/Job;", "", "a", "(Lkotlinx/coroutines/Job;)Z", "isRunning", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class FullscreenAdManagerKt {
    public static final boolean a(Job job) {
        return job != null && job.isActive();
    }
}
