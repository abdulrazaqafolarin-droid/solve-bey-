package com.mathsolvenow.panda.ui.main;

import com.mathsolvenow.panda.app.gate.DenyReason;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public /* synthetic */ class MainActivity$writingHumanizerGate$1 extends FunctionReferenceImpl implements Function1<DenyReason, Unit> {
    public MainActivity$writingHumanizerGate$1(Object obj) {
        super(1, obj, MainActivity.class, "showHomeGateError", "showHomeGateError(Lcom/mathsolvenow/panda/app/gate/DenyReason;)V", 0);
    }

    public final void a(DenyReason denyReason) {
        Intrinsics.checkNotNullParameter(denyReason, "p0");
        ((MainActivity) ((CallableReference) this).receiver).G0(denyReason);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((DenyReason) obj);
        return Unit.INSTANCE;
    }
}
