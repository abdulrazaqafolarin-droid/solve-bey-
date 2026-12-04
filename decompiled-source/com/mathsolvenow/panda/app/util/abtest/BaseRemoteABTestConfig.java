package com.mathsolvenow.panda.app.util.abtest;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RemoteABTestConfig.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000f\u001a\u00020\n8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\n8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0014\u0010\f\u001a\u0004\b\u0015\u0010\u000eR\u001a\u0010\u0018\u001a\u00020\n8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0017\u0010\f\u001a\u0004\b\u0018\u0010\u000eR(\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/mathsolvenow/panda/app/util/abtest/BaseRemoteABTestConfig;", "Lcom/mathsolvenow/panda/app/util/abtest/RemoteABTestConfig;", "<init>", "()V", "", "a", "I", "getVersion", "()I", "version", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "getEnableForceGroup", "()Z", "enableForceGroup", "c", "getForceGroupId", "()Ljava/lang/Integer;", "forceGroupId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getRequireRestart", "requireRestart", "e", "isNewUser", "Lkotlin/Function1;", "", "f", "Lkotlin/jvm/functions/Function1;", "getOnGroupChanged", "()Lkotlin/jvm/functions/Function1;", "onGroupChanged", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseRemoteABTestConfig implements RemoteABTestConfig {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean enableForceGroup;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int forceGroupId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final boolean requireRestart;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public final Function1<Integer, Unit> onGroupChanged;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int version = 1;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final boolean isNewUser = true;

    @Override // com.mathsolvenow.panda.app.util.abtest.ABTestConfig
    @Nullable
    public String getCurrentTypeName() {
        return RemoteABTestConfig.DefaultImpls.getCurrentTypeName(this);
    }

    @Override // com.mathsolvenow.panda.app.util.abtest.RemoteABTestConfig
    public boolean getEnableForceGroup() {
        return this.enableForceGroup;
    }

    @Override // com.mathsolvenow.panda.app.util.abtest.RemoteABTestConfig
    @NotNull
    public Integer getForceGroupId() {
        return Integer.valueOf(this.forceGroupId);
    }

    @Override // com.mathsolvenow.panda.app.util.abtest.ABTestConfig
    @Nullable
    public Function1<Integer, Unit> getOnGroupChanged() {
        return this.onGroupChanged;
    }

    @Override // com.mathsolvenow.panda.app.util.abtest.ABTestConfig
    public boolean getRequireRestart() {
        return this.requireRestart;
    }

    @Override // com.mathsolvenow.panda.app.util.abtest.RemoteABTestConfig
    public int getVersion() {
        return this.version;
    }

    @Override // com.mathsolvenow.panda.app.util.abtest.ABTestConfig
    /* JADX INFO: renamed from: isNewUser, reason: from getter */
    public boolean getIsNewUser() {
        return this.isNewUser;
    }
}
