package io.cloudx.sdk.internal.common.service;

import android.os.SystemClock;
import kotlin.Metadata;

/* JADX INFO: compiled from: TimeProviderService.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"Lio/cloudx/sdk/internal/common/service/TimeProviderServiceImpl;", "Lio/cloudx/sdk/internal/common/service/TimeProviderService;", "<init>", "()V", "currentTime", "", "elapsedRealtime", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class TimeProviderServiceImpl implements TimeProviderService {
    @Override // io.cloudx.sdk.internal.common.service.TimeProviderService
    public long currentTime() {
        return System.currentTimeMillis();
    }

    @Override // io.cloudx.sdk.internal.common.service.TimeProviderService
    public long elapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }
}
