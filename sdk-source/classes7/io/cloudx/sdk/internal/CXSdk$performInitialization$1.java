package io.cloudx.sdk.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.IntCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CXSdk.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.CXSdk", f = "CXSdk.kt", i = {0, 0}, l = {99}, m = "performInitialization", n = {"listener", "myGeneration"}, s = {"L$0", "J$0"})
public final class CXSdk$performInitialization$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CXSdk this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CXSdk$performInitialization$1(CXSdk cXSdk, Continuation<? super CXSdk$performInitialization$1> continuation) {
        super(continuation);
        this.this$0 = cXSdk;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= IntCompanionObject.MIN_VALUE;
        return this.this$0.c(null, null, null, this);
    }
}
