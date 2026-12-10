package com.mathsolvenow.panda.ui.appweb;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppWebPendingSave.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.appweb.AppWebPendingSave$Companion", f = "AppWebPendingSave.kt", i = {0, 0}, l = {71}, m = "stageThenLaunch", n = {"valid", "launch"}, s = {"L$0", "L$1"})
public final class AppWebPendingSave$Companion$stageThenLaunch$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AppWebPendingSave.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppWebPendingSave$Companion$stageThenLaunch$1(AppWebPendingSave.Companion companion, Continuation<? super AppWebPendingSave$Companion$stageThenLaunch$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.stageThenLaunch(null, null, null, this);
    }
}
