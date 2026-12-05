package io.cloudx.sdk.adapter;

import android.os.Bundle;
import androidx.annotation.RestrictTo;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CloudXAdapterFactoryParams.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lio/cloudx/sdk/adapter/CloudXAdapterFactoryParams;", "Lio/cloudx/sdk/adapter/CloudXAdapterParams;", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "", "getAdUnitId", "()Ljava/lang/String;", "adm", "getAdm", "serverExtras", "Landroid/os/Bundle;", "getServerExtras", "()Landroid/os/Bundle;", "localExtras", "", "", "getLocalExtras", "()Ljava/util/Map;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface CloudXAdapterFactoryParams extends CloudXAdapterParams {
    @NotNull
    String getAdUnitId();

    @NotNull
    String getAdm();

    @NotNull
    Map<String, Object> getLocalExtras();

    @NotNull
    Bundle getServerExtras();
}
