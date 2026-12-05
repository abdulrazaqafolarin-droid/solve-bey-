package io.cloudx.adapter.inmobi;

import androidx.annotation.Keep;
import io.cloudx.sdk.adapter.CloudXRewardedAdapter;
import io.cloudx.sdk.adapter.CloudXRewardedAdapterFactory;
import io.cloudx.sdk.adapter.CloudXRewardedAdapterParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: InMobiRewardedAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lio/cloudx/adapter/inmobi/RewardedFactory;", "Lio/cloudx/sdk/adapter/CloudXRewardedAdapterFactory;", "<init>", "()V", "create", "Lio/cloudx/sdk/adapter/CloudXRewardedAdapter;", "params", "Lio/cloudx/sdk/adapter/CloudXRewardedAdapterParams;", "adapter-inmobi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RewardedFactory implements CloudXRewardedAdapterFactory {

    @NotNull
    public static final RewardedFactory INSTANCE = new RewardedFactory();

    private RewardedFactory() {
    }

    @Override // io.cloudx.sdk.adapter.CloudXRewardedAdapterFactory
    @NotNull
    public CloudXRewardedAdapter create(@NotNull CloudXRewardedAdapterParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new InMobiRewardedAdapter(params.getContext(), params.getServerExtras(), params.getAdm(), params.getReward(), params.getListener(), params.getLogger(), params.getSdkVersion());
    }
}
