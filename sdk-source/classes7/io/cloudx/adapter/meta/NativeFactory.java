package io.cloudx.adapter.meta;

import androidx.annotation.Keep;
import io.cloudx.sdk.adapter.CloudXNativeAdAdapter;
import io.cloudx.sdk.adapter.CloudXNativeAdAdapterFactory;
import io.cloudx.sdk.adapter.CloudXNativeAdapterParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MetaNativeAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lio/cloudx/adapter/meta/NativeFactory;", "Lio/cloudx/sdk/adapter/CloudXNativeAdAdapterFactory;", "<init>", "()V", "create", "Lio/cloudx/sdk/adapter/CloudXNativeAdAdapter;", "params", "Lio/cloudx/sdk/adapter/CloudXNativeAdapterParams;", "adapter-meta_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NativeFactory implements CloudXNativeAdAdapterFactory {

    @NotNull
    public static final NativeFactory INSTANCE = new NativeFactory();

    private NativeFactory() {
    }

    @Override // io.cloudx.sdk.adapter.CloudXNativeAdAdapterFactory
    @NotNull
    public CloudXNativeAdAdapter create(@NotNull CloudXNativeAdapterParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new MetaNativeAdapter(params.getContext(), params.getServerExtras(), params.getLocalExtras(), params.getAdm(), params.getListener(), params.getLogger());
    }
}
