package io.cloudx.sdk.internal.buildinfo;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: BuildInfoProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0000¨\u0006\u0002"}, d2 = {"BuildInfoProvider", "Lio/cloudx/sdk/internal/buildinfo/BuildInfoProvider;", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BuildInfoProviderKt {
    @NotNull
    public static final BuildInfoProvider BuildInfoProvider() {
        return new BuildInfoProviderImpl();
    }
}
