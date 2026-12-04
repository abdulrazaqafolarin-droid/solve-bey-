package com.mathsolvenow.panda.app.util.abtest;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RemoteABTestConfig.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/mathsolvenow/panda/app/util/abtest/RemoteABTestConfig;", "Lcom/mathsolvenow/panda/app/util/abtest/ABTestConfig;", "version", "", "getVersion", "()I", "enableForceGroup", "", "getEnableForceGroup", "()Z", "forceGroupId", "getForceGroupId", "()Ljava/lang/Integer;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RemoteABTestConfig extends ABTestConfig {

    /* JADX INFO: compiled from: RemoteABTestConfig.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        @Nullable
        public static String getCurrentTypeName(@NotNull RemoteABTestConfig remoteABTestConfig) {
            return ABTestConfig.DefaultImpls.getCurrentTypeName(remoteABTestConfig);
        }
    }

    boolean getEnableForceGroup();

    @Nullable
    Integer getForceGroupId();

    int getVersion();
}
