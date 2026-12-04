package com.mathsolvenow.panda.app.util.abtest;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ABTestConfig.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR(\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/mathsolvenow/panda/app/util/abtest/BaseABTestConfig;", "Lcom/mathsolvenow/panda/app/util/abtest/ABTestConfig;", "<init>", "()V", "", "a", "Z", "getRequireRestart", "()Z", "requireRestart", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "isNewUser", "Lkotlin/Function1;", "", "", "c", "Lkotlin/jvm/functions/Function1;", "getOnGroupChanged", "()Lkotlin/jvm/functions/Function1;", "onGroupChanged", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseABTestConfig implements ABTestConfig {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean requireRestart = true;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean isNewUser = true;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final Function1<Integer, Unit> onGroupChanged;

    @Override // com.mathsolvenow.panda.app.util.abtest.ABTestConfig
    @Nullable
    public String getCurrentTypeName() {
        return ABTestConfig.DefaultImpls.getCurrentTypeName(this);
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

    @Override // com.mathsolvenow.panda.app.util.abtest.ABTestConfig
    /* JADX INFO: renamed from: isNewUser, reason: from getter */
    public boolean getIsNewUser() {
        return this.isNewUser;
    }
}
