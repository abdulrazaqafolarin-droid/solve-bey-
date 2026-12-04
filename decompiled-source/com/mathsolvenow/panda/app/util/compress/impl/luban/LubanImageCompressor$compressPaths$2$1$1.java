package com.mathsolvenow.panda.app.util.compress.impl.luban;

import android.content.Context;
import com.mathsolvenow.panda.app.util.compress.CompressOptions;
import com.mathsolvenow.panda.app.util.compress.io.BitmapIO;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Semaphore;

/* JADX INFO: compiled from: LubanImageCompressor.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.app.util.compress.impl.luban.LubanImageCompressor$compressPaths$2$1$1", f = "LubanImageCompressor.kt", i = {0, 0, 1}, l = {387, 187}, m = "invokeSuspend", n = {"$this$async", "$this$withPermit$iv", "$this$withPermit$iv"}, s = {"L$0", "L$1", "L$0"})
@SourceDebugExtension({"SMAP\nLubanImageCompressor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LubanImageCompressor.kt\ncom/mathsolvenow/panda/app/util/compress/impl/luban/LubanImageCompressor$compressPaths$2$1$1\n+ 2 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreKt\n*L\n1#1,386:1\n81#2,6:387\n*S KotlinDebug\n*F\n+ 1 LubanImageCompressor.kt\ncom/mathsolvenow/panda/app/util/compress/impl/luban/LubanImageCompressor$compressPaths$2$1$1\n*L\n181#1:387,6\n*E\n"})
public final class LubanImageCompressor$compressPaths$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super File>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ CompressOptions $options;
    final /* synthetic */ Semaphore $sem;
    final /* synthetic */ File $srcFile;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ LubanImageCompressor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LubanImageCompressor$compressPaths$2$1$1(Semaphore semaphore, File file, CompressOptions compressOptions, LubanImageCompressor lubanImageCompressor, Context context, Continuation<? super LubanImageCompressor$compressPaths$2$1$1> continuation) {
        super(2, continuation);
        this.$sem = semaphore;
        this.$srcFile = file;
        this.$options = compressOptions;
        this.this$0 = lubanImageCompressor;
        this.$context = context;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LubanImageCompressor$compressPaths$2$1$1 lubanImageCompressor$compressPaths$2$1$1 = new LubanImageCompressor$compressPaths$2$1$1(this.$sem, this.$srcFile, this.$options, this.this$0, this.$context, continuation);
        lubanImageCompressor$compressPaths$2$1$1.L$0 = obj;
        return lubanImageCompressor$compressPaths$2$1$1;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c3 A[Catch: all -> 0x00cf, TryCatch #2 {all -> 0x00cf, blocks: (B:32:0x00bc, B:36:0x00c9, B:35:0x00c3, B:31:0x00b2, B:18:0x0078), top: B:46:0x0078 }] */
    public final Object invokeSuspend(Object obj) {
        LubanImageCompressor lubanImageCompressor;
        Semaphore semaphore;
        Context context;
        File file;
        CompressOptions compressOptions;
        Context context2;
        CompressOptions compressOptions2;
        File file2;
        Object objCompressFallback;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Semaphore semaphore2 = this.$sem;
                File file3 = this.$srcFile;
                CompressOptions compressOptions3 = this.$options;
                lubanImageCompressor = this.this$0;
                Context context3 = this.$context;
                this.L$0 = coroutineScope;
                this.L$1 = semaphore2;
                this.L$2 = file3;
                this.L$3 = compressOptions3;
                this.L$4 = lubanImageCompressor;
                this.L$5 = context3;
                this.label = 1;
                if (semaphore2.acquire(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                semaphore = semaphore2;
                context = context3;
                file = file3;
                compressOptions = compressOptions3;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    context2 = (Context) this.L$3;
                    compressOptions2 = (CompressOptions) this.L$2;
                    file2 = (File) this.L$1;
                    semaphore = (Semaphore) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        objCompressFallback = Result.constructor-impl((File) obj);
                    } catch (Throwable th) {
                        th = th;
                        Result.Companion companion = Result.Companion;
                        objCompressFallback = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    if (Result.exceptionOrNull-impl(objCompressFallback) == null) {
                        objCompressFallback = BitmapIO.INSTANCE.compressFallback(context2, file2, compressOptions2);
                    }
                    File file4 = (File) objCompressFallback;
                    semaphore.release();
                    return file4;
                }
                context = (Context) this.L$5;
                LubanImageCompressor lubanImageCompressor2 = (LubanImageCompressor) this.L$4;
                compressOptions = (CompressOptions) this.L$3;
                file = (File) this.L$2;
                Semaphore semaphore3 = (Semaphore) this.L$1;
                ResultKt.throwOnFailure(obj);
                lubanImageCompressor = lubanImageCompressor2;
                semaphore = semaphore3;
            }
            if (file.length() < compressOptions.getIgnoreBelowBytes()) {
                semaphore.release();
                return file;
            }
            try {
                Result.Companion companion2 = Result.Companion;
                String targetDir = compressOptions.getTargetDir();
                this.L$0 = semaphore;
                this.L$1 = file;
                this.L$2 = compressOptions;
                this.L$3 = context;
                this.L$4 = null;
                this.L$5 = null;
                this.label = 2;
                obj = lubanImageCompressor.c(context, file, targetDir, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                context2 = context;
                compressOptions2 = compressOptions;
                file2 = file;
                objCompressFallback = Result.constructor-impl((File) obj);
                if (Result.exceptionOrNull-impl(objCompressFallback) == null) {
                    objCompressFallback = BitmapIO.INSTANCE.compressFallback(context2, file2, compressOptions2);
                }
                File file5 = (File) objCompressFallback;
                semaphore.release();
                return file5;
            } catch (Throwable th2) {
                th = th2;
                context2 = context;
                compressOptions2 = compressOptions;
                file2 = file;
                Result.Companion companion3 = Result.Companion;
                objCompressFallback = Result.constructor-impl(ResultKt.createFailure(th));
            }
        } catch (Throwable th3) {
            semaphore.release();
            throw th3;
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super File> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
