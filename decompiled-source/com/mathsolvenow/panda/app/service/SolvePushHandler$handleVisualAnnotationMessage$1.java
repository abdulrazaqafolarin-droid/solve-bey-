package com.mathsolvenow.panda.app.service;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolvePushHandler.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.app.service.SolvePushHandler", f = "SolvePushHandler.kt", i = {0}, l = {60}, m = "handleVisualAnnotationMessage", n = {"shouldSuppressBanner"}, s = {"Z$0"})
public final class SolvePushHandler$handleVisualAnnotationMessage$1 extends ContinuationImpl {
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SolvePushHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SolvePushHandler$handleVisualAnnotationMessage$1(SolvePushHandler solvePushHandler, Continuation<? super SolvePushHandler$handleVisualAnnotationMessage$1> continuation) {
        super(continuation);
        this.this$0 = solvePushHandler;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(null, false, this);
    }
}
