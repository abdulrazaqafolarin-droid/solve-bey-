package com.mathsolvenow.panda.ui.calculator.backend;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: mathmodel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0003J\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0003J\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0003R\u0016\u0010\u0014\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/mathsolvenow/panda/ui/calculator/backend/FunctionModel;", "", "<init>", "()V", "", "exp", "", "updateExpression", "(Ljava/lang/String;)V", "", "input", "calc", "(Ljava/lang/Number;)Ljava/lang/Number;", "solve", "()Ljava/lang/Number;", "integral", "derivative", "plot", "a", "Ljava/lang/String;", "_expressionString", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Object;", "_expression", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FunctionModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public String _expressionString = "";

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public Object _expression;

    @NotNull
    public final Number calc(@NotNull Number input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return 0;
    }

    @NotNull
    public final Number solve() {
        return calc(1);
    }

    public final void updateExpression(@NotNull String exp) {
        Intrinsics.checkNotNullParameter(exp, "exp");
        this._expressionString = exp;
        this._expression = new LaTexParser(exp, false, 2, null).parse();
    }

    public final void derivative() {
    }

    public final void integral() {
    }

    public final void plot() {
    }
}
