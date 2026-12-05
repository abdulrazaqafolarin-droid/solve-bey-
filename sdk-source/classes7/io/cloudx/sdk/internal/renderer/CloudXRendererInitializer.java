package io.cloudx.sdk.internal.renderer;

import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import io.cloudx.sdk.adapter.CloudXAdapterInitParams;
import io.cloudx.sdk.adapter.CloudXAdapterInitializer;
import io.cloudx.sdk.adapter.CloudXAdapterThreadRequirement;
import io.cloudx.sdk.internal.CXLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CloudXRendererFactories.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lio/cloudx/sdk/internal/renderer/CloudXRendererInitializer;", "Lio/cloudx/sdk/adapter/CloudXAdapterInitializer;", "<init>", "()V", "initThreadRequirement", "Lio/cloudx/sdk/adapter/CloudXAdapterThreadRequirement;", "getInitThreadRequirement", "()Lio/cloudx/sdk/adapter/CloudXAdapterThreadRequirement;", MobileAdsBridgeBase.initializeMethodName, "", "params", "Lio/cloudx/sdk/adapter/CloudXAdapterInitParams;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CloudXRendererInitializer implements CloudXAdapterInitializer {

    @NotNull
    public static final CloudXRendererInitializer INSTANCE = new CloudXRendererInitializer();

    @NotNull
    private static final CloudXAdapterThreadRequirement initThreadRequirement = CloudXAdapterThreadRequirement.INSTANCE.getANY();

    private CloudXRendererInitializer() {
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterInitializer
    @NotNull
    public CloudXAdapterThreadRequirement getInitThreadRequirement() {
        return initThreadRequirement;
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterInitializer
    public void initialize(@NotNull CloudXAdapterInitParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        CXLogger.i$default(CXLogger.INSTANCE, "CloudX-DSP Initializer", "initialized", null, 4, null);
        params.getListener().onInitialized();
    }
}
