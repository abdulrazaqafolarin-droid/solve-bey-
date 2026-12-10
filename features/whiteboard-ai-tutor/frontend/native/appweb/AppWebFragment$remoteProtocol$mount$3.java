package com.mathsolvenow.panda.ui.appweb;

import com.mathsolvenow.web.bridge.BridgeRuntime;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppWebFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public /* synthetic */ class AppWebFragment$remoteProtocol$mount$3 extends FunctionReferenceImpl implements Function2<String, BridgeRuntime, Unit> {
    public AppWebFragment$remoteProtocol$mount$3(Object obj) {
        super(2, obj, AppWebFragment.class, "onBridgeMessage", "onBridgeMessage(Ljava/lang/String;Lcom/mathsolvenow/web/bridge/BridgeRuntime;)V", 0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(String str, BridgeRuntime bridgeRuntime) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(bridgeRuntime, "p1");
        ((AppWebFragment) ((CallableReference) this).receiver).u0(str, bridgeRuntime);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws NoWhenBranchMatchedException {
        a((String) obj, (BridgeRuntime) obj2);
        return Unit.INSTANCE;
    }
}
