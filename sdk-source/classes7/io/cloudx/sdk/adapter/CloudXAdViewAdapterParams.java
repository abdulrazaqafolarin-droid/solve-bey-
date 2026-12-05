package io.cloudx.sdk.adapter;

import androidx.annotation.RestrictTo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CloudXAdViewAdapterParams.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lio/cloudx/sdk/adapter/CloudXAdViewAdapterParams;", "Lio/cloudx/sdk/adapter/CloudXAdapterFactoryParams;", "adViewSize", "Lio/cloudx/sdk/adapter/CloudXAdViewSize;", "getAdViewSize", "()Lio/cloudx/sdk/adapter/CloudXAdViewSize;", "listener", "Lio/cloudx/sdk/adapter/CloudXAdViewAdapterListener;", "getListener", "()Lio/cloudx/sdk/adapter/CloudXAdViewAdapterListener;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface CloudXAdViewAdapterParams extends CloudXAdapterFactoryParams {
    @NotNull
    CloudXAdViewSize getAdViewSize();

    @NotNull
    CloudXAdViewAdapterListener getListener();
}
