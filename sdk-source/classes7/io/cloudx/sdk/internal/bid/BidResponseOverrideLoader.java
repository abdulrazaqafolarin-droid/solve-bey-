package io.cloudx.sdk.internal.bid;

import io.cloudx.sdk.internal.util.CXResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BidResponseOverrideLoader.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bà\u0080\u0001\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/cloudx/sdk/internal/bid/BidResponseOverrideLoader;", "", "loadBidResponseOverride", "Lio/cloudx/sdk/internal/util/CXResult;", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface BidResponseOverrideLoader {
    @Nullable
    Object loadBidResponseOverride(@NotNull Continuation<? super CXResult<String>> continuation);
}
