package com.mathsolvenow.panda.app.manager;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QonversionSyncManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.app.manager.QonversionSyncManager", f = "QonversionSyncManager.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {126, TsExtractor.TS_STREAM_TYPE_E_AC3, 167, 172}, m = "syncCurrentEntitlements", n = {"this", "uid", "reason", "qonversionIdProvider", "trace", "version", "reconcile", "this", "uid", "reason", "trace", "entitlements", "version", "reconcile", "this", "uid", "key", "bindingKey", "version"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "J$0"})
public final class QonversionSyncManager$syncCurrentEntitlements$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ QonversionSyncManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QonversionSyncManager$syncCurrentEntitlements$1(QonversionSyncManager qonversionSyncManager, Continuation<? super QonversionSyncManager$syncCurrentEntitlements$1> continuation) {
        super(continuation);
        this.this$0 = qonversionSyncManager;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.h(null, null, 0L, false, null, null, this);
    }
}
