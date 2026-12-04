package com.mathsolvenow.panda.ui.login.qr;

import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QrLoginFlow.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.login.qr.QrLoginFlow", f = "QrLoginFlow.kt", i = {0, 0, 0}, l = {115}, m = "sameAccount", n = {"this", DataSchemeDataSource.SCHEME_DATA, "request"}, s = {"L$0", "L$1", "I$0"})
public final class QrLoginFlow$sameAccount$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ QrLoginFlow this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QrLoginFlow$sameAccount$1(QrLoginFlow qrLoginFlow, Continuation<? super QrLoginFlow$sameAccount$1> continuation) {
        super(continuation);
        this.this$0 = qrLoginFlow;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.e(null, null, this);
    }
}
