package com.didichuxing.doraemonkit.kit.test;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: DoKitTestManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\bJ\u0006\u0010\n\u001a\u00020\bJ\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0006¨\u0006\r"}, d2 = {"Lcom/didichuxing/doraemonkit/kit/test/DoKitTestManager;", "", "()V", "closeTest", "", "getTestMode", "Lcom/didichuxing/doraemonkit/kit/test/TestMode;", "isClientMode", "", "isClose", "isHostMode", "startTest", "testMode", "dokit-no-op_release"}, k = 1, mv = {1, 4, 2})
public final class DoKitTestManager {

    @NotNull
    public static final DoKitTestManager INSTANCE = new DoKitTestManager();

    @NotNull
    public final TestMode getTestMode() {
        return TestMode.UNKNOWN;
    }

    public final boolean isClientMode() {
        return false;
    }

    public final boolean isClose() {
        return true;
    }

    public final boolean isHostMode() {
        return false;
    }

    public final void startTest(@NotNull TestMode testMode) {
        Intrinsics.checkNotNullParameter(testMode, "testMode");
    }

    public final void closeTest() {
    }
}
