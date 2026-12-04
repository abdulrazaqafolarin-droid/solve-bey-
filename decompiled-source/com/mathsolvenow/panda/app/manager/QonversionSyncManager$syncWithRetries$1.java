package com.mathsolvenow.panda.app.manager;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QonversionSyncManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.app.manager.QonversionSyncManager", f = "QonversionSyncManager.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2}, l = {206, 210, 222}, m = "syncWithRetries", n = {"uid", "request", "trace", "version", "index", "uid", "request", "trace", "version", "index", "startedAt", "uid", "request", "trace", "version"}, s = {"L$0", "L$1", "L$2", "J$0", "I$2", "L$0", "L$1", "L$2", "J$0", "I$2", "J$1", "L$0", "L$1", "L$2", "J$0"})
public final class QonversionSyncManager$syncWithRetries$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ QonversionSyncManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QonversionSyncManager$syncWithRetries$1(QonversionSyncManager qonversionSyncManager, Continuation<? super QonversionSyncManager$syncWithRetries$1> continuation) {
        super(continuation);
        this.this$0 = qonversionSyncManager;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.i(null, 0L, null, null, this);
    }
}
