package com.mathsolvenow.panda.app.web;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: PackagedH5Page.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public /* synthetic */ class PackagedProtocol$insets$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public PackagedProtocol$insets$1(Object obj) {
        super(1, obj, PackagedProtocol.class, "updateSafeArea", "updateSafeArea(I)V", 0);
    }

    public final void a(int i) {
        ((PackagedProtocol) ((CallableReference) this).receiver).C(i);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a(((Number) obj).intValue());
        return Unit.INSTANCE;
    }
}
