package io.cloudx.sdk.internal.ads;

import io.cloudx.sdk.CloudXError;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: LastErrorEvent.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/cloudx/sdk/internal/ads/LastErrorEvent;", "", "lastErrorEvent", "Lkotlinx/coroutines/flow/StateFlow;", "Lio/cloudx/sdk/CloudXError;", "getLastErrorEvent", "()Lkotlinx/coroutines/flow/StateFlow;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface LastErrorEvent {
    @NotNull
    StateFlow<CloudXError> getLastErrorEvent();
}
