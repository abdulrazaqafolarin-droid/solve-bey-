package com.mathsolvenow.panda.app.util.abtest.configs;

import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.app.util.ABTest;
import com.mathsolvenow.panda.app.util.abtest.BaseABTestConfig;
import com.mathsolvenow.panda.app.util.abtest.TestGroupImpl;
import com.mathsolvenow.panda.app.util.abtest.configs.OpenAdPaulConfig;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: OpenAdPaulConfig.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/mathsolvenow/panda/app/util/abtest/configs/OpenAdPaulConfig;", "Lcom/mathsolvenow/panda/app/util/abtest/BaseABTestConfig;", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "getTestKey", "()Ljava/lang/String;", "testKey", "e", "getTestName", "testName", "", "Lcom/mathsolvenow/panda/app/util/abtest/TestGroupImpl;", "f", "Ljava/util/List;", "getGroups", "()Ljava/util/List;", "groups", "", "isNewUser", "()Z", "Lkotlin/Function1;", "", "", "getOnGroupChanged", "()Lkotlin/jvm/functions/Function1;", "onGroupChanged", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OpenAdPaulConfig extends BaseABTestConfig {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String testKey = ABTest.KEY_OPEN_AD_PAUL_TEST;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String testName = "开屏paul实验分组";

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final List<TestGroupImpl> groups = CollectionsKt.listOf(new TestGroupImpl[]{new TestGroupImpl(0, "对照组", "l+g+兜底", 50, FirebaseEvent.Test_Android_HotStartPaulV2_TestA), new TestGroupImpl(1, "实验组A", "j+k+兜底", 50, FirebaseEvent.Test_Android_HotStartPaulV2_TestB)});

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b(int i) {
        return Unit.INSTANCE;
    }

    @Override // com.mathsolvenow.panda.app.util.abtest.ABTestConfig
    @NotNull
    public List<TestGroupImpl> getGroups() {
        return this.groups;
    }

    @Override // com.mathsolvenow.panda.app.util.abtest.BaseABTestConfig, com.mathsolvenow.panda.app.util.abtest.ABTestConfig
    @NotNull
    public Function1<Integer, Unit> getOnGroupChanged() {
        return new Function1() { // from class: a1.d
            public final Object invoke(Object obj) {
                return OpenAdPaulConfig.b(((Integer) obj).intValue());
            }
        };
    }

    @Override // com.mathsolvenow.panda.app.util.abtest.ABTestConfig
    @NotNull
    public String getTestKey() {
        return this.testKey;
    }

    @Override // com.mathsolvenow.panda.app.util.abtest.ABTestConfig
    @NotNull
    public String getTestName() {
        return this.testName;
    }

    @Override // com.mathsolvenow.panda.app.util.abtest.BaseABTestConfig, com.mathsolvenow.panda.app.util.abtest.ABTestConfig
    /* JADX INFO: renamed from: isNewUser */
    public boolean getIsNewUser() {
        return false;
    }
}
