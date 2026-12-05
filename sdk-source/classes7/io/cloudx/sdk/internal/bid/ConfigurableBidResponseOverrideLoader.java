package io.cloudx.sdk.internal.bid;

import android.content.Context;
import io.cloudx.sdk.internal.util.CXResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ConfigurableBidResponseOverrideLoader.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0096@¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lio/cloudx/sdk/internal/bid/ConfigurableBidResponseOverrideLoader;", "Lio/cloudx/sdk/internal/bid/BidResponseOverrideLoader;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "loadBidResponseOverride", "Lio/cloudx/sdk/internal/util/CXResult;", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConfigurableBidResponseOverrideLoader implements BidResponseOverrideLoader {
    public ConfigurableBidResponseOverrideLoader(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // io.cloudx.sdk.internal.bid.BidResponseOverrideLoader
    @Nullable
    public Object loadBidResponseOverride(@NotNull Continuation<? super CXResult<String>> continuation) {
        return null;
    }
}
