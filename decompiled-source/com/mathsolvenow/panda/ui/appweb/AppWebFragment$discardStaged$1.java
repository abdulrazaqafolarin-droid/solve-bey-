package com.mathsolvenow.panda.ui.appweb;

import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppWebFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.appweb.AppWebFragment$discardStaged$1", f = "AppWebFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAppWebFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppWebFragment.kt\ncom/mathsolvenow/panda/ui/appweb/AppWebFragment$discardStaged$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1302:1\n1#2:1303\n*E\n"})
public final class AppWebFragment$discardStaged$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ File $cacheDir;
    final /* synthetic */ AppWebPendingSave $save;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppWebFragment$discardStaged$1(File file, AppWebPendingSave appWebPendingSave, Continuation<? super AppWebFragment$discardStaged$1> continuation) {
        super(2, continuation);
        this.$cacheDir = file;
        this.$save = appWebPendingSave;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AppWebFragment$discardStaged$1 appWebFragment$discardStaged$1 = new AppWebFragment$discardStaged$1(this.$cacheDir, this.$save, continuation);
        appWebFragment$discardStaged$1.L$0 = obj;
        return appWebFragment$discardStaged$1;
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        File file = this.$cacheDir;
        AppWebPendingSave appWebPendingSave = this.$save;
        try {
            Result.Companion companion = Result.Companion;
            File fileStagedFile = AppWebPendingSave.INSTANCE.stagedFile(file, appWebPendingSave.getStagedName());
            Result.constructor-impl(fileStagedFile != null ? Boxing.boxBoolean(fileStagedFile.delete()) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
