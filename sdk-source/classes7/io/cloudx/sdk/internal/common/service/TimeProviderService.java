package io.cloudx.sdk.internal.common.service;

import kotlin.Metadata;

/* JADX INFO: compiled from: TimeProviderService.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, d2 = {"Lio/cloudx/sdk/internal/common/service/TimeProviderService;", "", "currentTime", "", "elapsedRealtime", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface TimeProviderService {
    long currentTime();

    long elapsedRealtime();
}
