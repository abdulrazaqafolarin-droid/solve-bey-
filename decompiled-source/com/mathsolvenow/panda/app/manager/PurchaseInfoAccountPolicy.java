package com.mathsolvenow.panda.app.manager;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PurchaseInfoAccountPolicy.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u0005¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/app/manager/PurchaseInfoAccountPolicy;", "", "<init>", "()V", "canWrite", "", "requestUid", "", "currentUid", "isRealLoggedIn", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PurchaseInfoAccountPolicy {

    @NotNull
    public static final PurchaseInfoAccountPolicy INSTANCE = new PurchaseInfoAccountPolicy();

    public final boolean canWrite(@NotNull String requestUid, @Nullable String currentUid, boolean isRealLoggedIn) {
        Intrinsics.checkNotNullParameter(requestUid, "requestUid");
        return !StringsKt.isBlank(requestUid) && isRealLoggedIn && Intrinsics.areEqual(requestUid, currentUid);
    }
}
