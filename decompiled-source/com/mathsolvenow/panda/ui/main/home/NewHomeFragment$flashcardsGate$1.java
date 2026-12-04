package com.mathsolvenow.panda.ui.main.home;

import com.mathsolvenow.panda.app.gate.DenyReason;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NewHomeFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public /* synthetic */ class NewHomeFragment$flashcardsGate$1 extends FunctionReferenceImpl implements Function1<DenyReason, Unit> {
    public NewHomeFragment$flashcardsGate$1(Object obj) {
        super(1, obj, NewHomeFragment.class, "showGateError", "showGateError(Lcom/mathsolvenow/panda/app/gate/DenyReason;)V", 0);
    }

    public final void a(DenyReason denyReason) {
        Intrinsics.checkNotNullParameter(denyReason, "p0");
        ((NewHomeFragment) ((CallableReference) this).receiver).o0(denyReason);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((DenyReason) obj);
        return Unit.INSTANCE;
    }
}
