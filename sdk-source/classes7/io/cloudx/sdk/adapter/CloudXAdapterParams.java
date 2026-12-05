package io.cloudx.sdk.adapter;

import android.content.Context;
import androidx.annotation.RestrictTo;
import io.cloudx.sdk.CloudXLogger;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CloudXAdapterParams.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lio/cloudx/sdk/adapter/CloudXAdapterParams;", "", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "logger", "Lio/cloudx/sdk/CloudXLogger;", "getLogger", "()Lio/cloudx/sdk/CloudXLogger;", "sdkVersion", "", "getSdkVersion", "()Ljava/lang/String;", "sdkVersionCode", "", "getSdkVersionCode", "()I", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface CloudXAdapterParams {
    @NotNull
    Context getContext();

    @NotNull
    CloudXLogger getLogger();

    @NotNull
    String getSdkVersion();

    int getSdkVersionCode();
}
