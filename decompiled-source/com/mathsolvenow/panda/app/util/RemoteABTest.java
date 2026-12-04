package com.mathsolvenow.panda.app.util;

import com.mathsolvenow.panda.app.util.abtest.RemoteABTestManager;
import com.mathsolvenow.panda.app.util.abtest.RemoteTestItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RemoteABTest.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0003R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/app/util/RemoteABTest;", "", "<init>", "()V", "", "testKey", "", "getCurrentGroup", "(Ljava/lang/String;)I", "Lcom/mathsolvenow/panda/app/util/abtest/RemoteTestItem;", "getTestConfig", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/app/util/abtest/RemoteTestItem;", "getTestStatus", "(Ljava/lang/String;)Ljava/lang/String;", "", "forceReassign", "(Ljava/lang/String;)V", "clearAllTests", "Lcom/mathsolvenow/panda/app/util/abtest/RemoteABTestManager;", "a", "Lcom/mathsolvenow/panda/app/util/abtest/RemoteABTestManager;", "manager", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RemoteABTest {

    @NotNull
    public static final RemoteABTest INSTANCE = new RemoteABTest();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final RemoteABTestManager manager = RemoteABTestManager.INSTANCE.getInstance();

    public final void clearAllTests() {
        manager.clearAllTests();
    }

    public final void forceReassign(@NotNull String testKey) {
        Intrinsics.checkNotNullParameter(testKey, "testKey");
        manager.forceReassign(testKey);
    }

    public final int getCurrentGroup(@NotNull String testKey) {
        Intrinsics.checkNotNullParameter(testKey, "testKey");
        return manager.getCurrentGroup(testKey);
    }

    @Nullable
    public final RemoteTestItem getTestConfig(@NotNull String testKey) {
        Intrinsics.checkNotNullParameter(testKey, "testKey");
        return manager.getTestConfig(testKey);
    }

    @NotNull
    public final String getTestStatus(@NotNull String testKey) {
        Intrinsics.checkNotNullParameter(testKey, "testKey");
        return manager.getTestStatus(testKey);
    }
}
