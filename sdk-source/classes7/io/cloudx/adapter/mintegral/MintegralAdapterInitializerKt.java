package io.cloudx.adapter.mintegral;

import kotlin.Metadata;

/* JADX INFO: compiled from: MintegralAdapterInitializer.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0000¨\u0006\u0002"}, d2 = {"isMintegralSdkInitialized", "", "adapter-mintegral_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MintegralAdapterInitializerKt {
    public static final boolean isMintegralSdkInitialized() {
        return Initializer.INSTANCE.getInitialized$adapter_mintegral_release().get();
    }
}
