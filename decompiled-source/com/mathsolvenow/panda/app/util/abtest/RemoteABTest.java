package com.mathsolvenow.panda.app.util.abtest;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RemoteABTest.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0003R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/mathsolvenow/panda/app/util/abtest/RemoteABTest;", "", "<init>", "()V", "", "testKey", "", "getCurrentGroup", "(Ljava/lang/String;)Ljava/lang/Integer;", "getCurrentGroupId", "(Ljava/lang/String;)I", "getTestStatus", "(Ljava/lang/String;)Ljava/lang/String;", "", "forceReassign", "(Ljava/lang/String;)V", "clearAllTests", "Lcom/mathsolvenow/panda/app/util/abtest/RemoteABTestManager;", "a", "Lcom/mathsolvenow/panda/app/util/abtest/RemoteABTestManager;", "manager", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

    @Nullable
    public final Integer getCurrentGroup(@NotNull String testKey) {
        Intrinsics.checkNotNullParameter(testKey, "testKey");
        return Integer.valueOf(manager.getCurrentGroup(testKey));
    }

    public final int getCurrentGroupId(@NotNull String testKey) {
        Intrinsics.checkNotNullParameter(testKey, "testKey");
        Integer currentGroup = getCurrentGroup(testKey);
        if (currentGroup != null) {
            return currentGroup.intValue();
        }
        return -1;
    }

    @NotNull
    public final String getTestStatus(@NotNull String testKey) {
        Intrinsics.checkNotNullParameter(testKey, "testKey");
        return manager.getTestStatus(testKey);
    }
}
