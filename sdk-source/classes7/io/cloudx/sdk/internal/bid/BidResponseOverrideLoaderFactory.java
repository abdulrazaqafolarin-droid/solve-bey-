package io.cloudx.sdk.internal.bid;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: BidResponseOverrideLoaderFactory.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lio/cloudx/sdk/internal/bid/BidResponseOverrideLoaderFactory;", "", "<init>", "()V", "create", "Lio/cloudx/sdk/internal/bid/BidResponseOverrideLoader;", "context", "Landroid/content/Context;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BidResponseOverrideLoaderFactory {

    @NotNull
    public static final BidResponseOverrideLoaderFactory INSTANCE = new BidResponseOverrideLoaderFactory();

    @NotNull
    public final BidResponseOverrideLoader create(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ConfigurableBidResponseOverrideLoader(context);
    }
}
