package com.mathsolvenow.panda.ui.appweb;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.viewmodel.AppWebViewModel;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppWebFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.appweb.AppWebFragment$saveFile$2$failure$1", f = "AppWebFragment.kt", i = {}, l = {713}, m = "invokeSuspend", n = {}, s = {})
public final class AppWebFragment$saveFile$2$failure$1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
    final /* synthetic */ File $cacheDir;
    final /* synthetic */ AppWebViewModel.Command.SaveFile $command;
    final /* synthetic */ String $name;
    int label;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.appweb.AppWebFragment$saveFile$2$failure$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppWebFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.appweb.AppWebFragment$saveFile$2$failure$1$1", f = "AppWebFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nAppWebFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppWebFragment.kt\ncom/mathsolvenow/panda/ui/appweb/AppWebFragment$saveFile$2$failure$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1302:1\n1#2:1303\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ File $cacheDir;
        final /* synthetic */ AppWebViewModel.Command.SaveFile $command;
        final /* synthetic */ String $name;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AppWebViewModel.Command.SaveFile saveFile, File file, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$command = saveFile;
            this.$cacheDir = file;
            this.$name = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$command, this.$cacheDir, this.$name, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean z = false;
            try {
                byte[] bArrDecodeFile = AppWebBridge.INSTANCE.decodeFile(this.$command.getBase64());
                if (bArrDecodeFile != null) {
                    File file = this.$cacheDir;
                    String str = this.$name;
                    AppWebPendingSave.Companion companion = AppWebPendingSave.INSTANCE;
                    Intrinsics.checkNotNull(file);
                    if (AppWebPendingSave.Companion.writeStaged$default(companion, file, str, bArrDecodeFile, 0L, 8, null)) {
                        z = true;
                    }
                }
            } catch (Exception e) {
                LogUtils.INSTANCE.warnInfo("AppWebFragment", "stage document failed: " + e.getClass().getSimpleName());
            }
            return Boxing.boxBoolean(z);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppWebFragment$saveFile$2$failure$1(AppWebViewModel.Command.SaveFile saveFile, File file, String str, Continuation<? super AppWebFragment$saveFile$2$failure$1> continuation) {
        super(1, continuation);
        this.$command = saveFile;
        this.$cacheDir = file;
        this.$name = str;
    }

    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AppWebFragment$saveFile$2$failure$1(this.$command, this.$cacheDir, this.$name, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher io = AppWebPendingSave.INSTANCE.getIo();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$command, this.$cacheDir, this.$name, null);
            this.label = 1;
            obj = BuildersKt.withContext(io, anonymousClass1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }

    public final Object invoke(Continuation<? super Boolean> continuation) {
        return create(continuation).invokeSuspend(Unit.INSTANCE);
    }
}
