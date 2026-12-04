package com.mathsolvenow.panda.viewmodel;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QSViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.QSViewModel", f = "QSViewModel.kt", i = {}, l = {367}, m = "awaitAvailableProducts-IoAF18A", n = {}, s = {})
public final class QSViewModel$awaitAvailableProducts$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ QSViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSViewModel$awaitAvailableProducts$1(QSViewModel qSViewModel, Continuation<? super QSViewModel$awaitAvailableProducts$1> continuation) {
        super(continuation);
        this.this$0 = qSViewModel;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM225awaitAvailableProductsIoAF18A = this.this$0.m225awaitAvailableProductsIoAF18A(this);
        return objM225awaitAvailableProductsIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM225awaitAvailableProductsIoAF18A : Result.box-impl(objM225awaitAvailableProductsIoAF18A);
    }
}
