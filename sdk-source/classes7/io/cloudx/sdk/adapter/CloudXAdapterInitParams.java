package io.cloudx.sdk.adapter;

import android.os.Bundle;
import androidx.annotation.RestrictTo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CloudXAdapterInitParams.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lio/cloudx/sdk/adapter/CloudXAdapterInitParams;", "Lio/cloudx/sdk/adapter/CloudXAdapterParams;", "serverExtras", "Landroid/os/Bundle;", "getServerExtras", "()Landroid/os/Bundle;", "testMode", "", "getTestMode", "()Z", "listener", "Lio/cloudx/sdk/adapter/CloudXAdapterInitListener;", "getListener", "()Lio/cloudx/sdk/adapter/CloudXAdapterInitListener;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface CloudXAdapterInitParams extends CloudXAdapterParams {
    @NotNull
    CloudXAdapterInitListener getListener();

    @NotNull
    Bundle getServerExtras();

    boolean getTestMode();
}
