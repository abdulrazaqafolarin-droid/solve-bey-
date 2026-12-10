package com.mathsolvenow.panda.ui.appweb;

import com.mathsolvenow.panda.viewmodel.AppWebViewModel;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppWebFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.appweb.AppWebFragment$saveFile$2", f = "AppWebFragment.kt", i = {}, l = {711}, m = "invokeSuspend", n = {}, s = {})
public final class AppWebFragment$saveFile$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ File $cacheDir;
    final /* synthetic */ AppWebViewModel.Command.SaveFile $command;
    final /* synthetic */ String $name;
    final /* synthetic */ String $owner;
    final /* synthetic */ AppWebFragment.PendingSave $request;
    int label;
    final /* synthetic */ AppWebFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppWebFragment$saveFile$2(AppWebFragment appWebFragment, AppWebFragment.PendingSave pendingSave, String str, String str2, AppWebViewModel.Command.SaveFile saveFile, File file, Continuation<? super AppWebFragment$saveFile$2> continuation) {
        super(2, continuation);
        this.this$0 = appWebFragment;
        this.$request = pendingSave;
        this.$owner = str;
        this.$name = str2;
        this.$command = saveFile;
        this.$cacheDir = file;
    }

    public static final boolean d(AppWebFragment appWebFragment, AppWebFragment.PendingSave pendingSave, String str) {
        return appWebFragment.pendingSave == pendingSave && appWebFragment.m0(pendingSave.getGeneration()) && appWebFragment.n0() && Intrinsics.areEqual(appWebFragment.b0().getSessionUid(), str);
    }

    public static final Unit e(AppWebFragment appWebFragment, String str, String str2, AppWebFragment.PendingSave pendingSave) {
        appWebFragment.stagedSave = new AppWebPendingSave(str, str2);
        appWebFragment.o0(pendingSave);
        return Unit.INSTANCE;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppWebFragment$saveFile$2(this.this$0, this.$request, this.$owner, this.$name, this.$command, this.$cacheDir, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AppWebPendingSave.Companion companion = AppWebPendingSave.INSTANCE;
            AppWebFragment$saveFile$2$failure$1 appWebFragment$saveFile$2$failure$1 = new AppWebFragment$saveFile$2$failure$1(this.$command, this.$cacheDir, this.$name, null);
            final AppWebFragment appWebFragment = this.this$0;
            final AppWebFragment.PendingSave pendingSave = this.$request;
            final String str = this.$owner;
            Function0<Boolean> function0 = new Function0() { // from class: com.mathsolvenow.panda.ui.appweb.m1
                public final Object invoke() {
                    return Boolean.valueOf(AppWebFragment$saveFile$2.d(appWebFragment, pendingSave, str));
                }
            };
            final AppWebFragment appWebFragment2 = this.this$0;
            final String str2 = this.$owner;
            final String str3 = this.$name;
            final AppWebFragment.PendingSave pendingSave2 = this.$request;
            Function0<Unit> function1 = new Function0() { // from class: com.mathsolvenow.panda.ui.appweb.n1
                public final Object invoke() {
                    return AppWebFragment$saveFile$2.e(appWebFragment2, str2, str3, pendingSave2);
                }
            };
            this.label = 1;
            obj = companion.stageThenLaunch(appWebFragment$saveFile$2$failure$1, function0, function1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String str4 = (String) obj;
        if (str4 != null) {
            if (this.this$0.pendingSave == this.$request) {
                this.this$0.pendingSave = null;
            }
            this.this$0.saveFileInFlight = false;
            AppWebFragment.U(this.this$0, new AppWebPendingSave(this.$owner, this.$name), null, 2, null);
            this.this$0.L0(this.$request, str4);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
