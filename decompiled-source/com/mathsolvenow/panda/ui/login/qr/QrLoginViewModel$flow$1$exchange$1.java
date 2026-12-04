package com.mathsolvenow.panda.ui.login.qr;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: QrLoginViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.login.qr.QrLoginViewModel$flow$1", f = "QrLoginViewModel.kt", i = {0, 0}, l = {34, 38}, m = "exchange", n = {"this", "id"}, s = {"L$0", "L$1"})
public final class QrLoginViewModel$flow$1$exchange$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ QrLoginViewModel$flow$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QrLoginViewModel$flow$1$exchange$1(QrLoginViewModel$flow$1 qrLoginViewModel$flow$1, Continuation<? super QrLoginViewModel$flow$1$exchange$1> continuation) {
        super(continuation);
        this.this$0 = qrLoginViewModel$flow$1;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.exchange(null, this);
    }
}
