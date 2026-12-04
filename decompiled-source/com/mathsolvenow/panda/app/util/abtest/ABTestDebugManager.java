package com.mathsolvenow.panda.app.util.abtest;

import com.mathsolvenow.panda.app.util.ABTest;
import com.mathsolvenow.panda.preference.Preferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ABTestDebugManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\u000b"}, d2 = {"Lcom/mathsolvenow/panda/app/util/abtest/ABTestDebugManager;", "", "<init>", "()V", "updateTestValue", "", "testKey", "", "value", "", "getTestValue", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ABTestDebugManager {
    public final int getTestValue(@NotNull String testKey) {
        Intrinsics.checkNotNullParameter(testKey, "testKey");
        return Preferences.INSTANCE.getGlobal().getInt(ABTest.DO_KIT_AB_CUR + testKey, -2);
    }

    public final void updateTestValue(@NotNull String testKey, int value) {
        Intrinsics.checkNotNullParameter(testKey, "testKey");
        Preferences.INSTANCE.getGlobal().putInt(ABTest.DO_KIT_AB_CUR + testKey, value);
    }
}
