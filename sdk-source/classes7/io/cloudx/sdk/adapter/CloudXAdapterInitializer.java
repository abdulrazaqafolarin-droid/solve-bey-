package io.cloudx.sdk.adapter;

import androidx.annotation.RestrictTo;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CloudXAdapterInitializer.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\n"}, d2 = {"Lio/cloudx/sdk/adapter/CloudXAdapterInitializer;", "", "initThreadRequirement", "Lio/cloudx/sdk/adapter/CloudXAdapterThreadRequirement;", "getInitThreadRequirement", "()Lio/cloudx/sdk/adapter/CloudXAdapterThreadRequirement;", MobileAdsBridgeBase.initializeMethodName, "", "params", "Lio/cloudx/sdk/adapter/CloudXAdapterInitParams;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface CloudXAdapterInitializer {

    /* JADX INFO: compiled from: CloudXAdapterInitializer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        @NotNull
        public static CloudXAdapterThreadRequirement getInitThreadRequirement(@NotNull CloudXAdapterInitializer cloudXAdapterInitializer) {
            return CloudXAdapterThreadRequirement.INSTANCE.getMAIN();
        }
    }

    @NotNull
    CloudXAdapterThreadRequirement getInitThreadRequirement();

    void initialize(@NotNull CloudXAdapterInitParams params);
}
