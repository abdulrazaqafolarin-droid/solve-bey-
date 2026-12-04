package com.mathsolvenow.panda.ui.appweb;

import com.google.gson.JsonObject;
import com.mathsolvenow.panda.viewmodel.AppWebViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: AppWebFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.appweb.AppWebFragment$saveImage$save$1$1", f = "AppWebFragment.kt", i = {}, l = {1071}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAppWebFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppWebFragment.kt\ncom/mathsolvenow/panda/ui/appweb/AppWebFragment$saveImage$save$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1302:1\n1#2:1303\n*E\n"})
public final class AppWebFragment$saveImage$save$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppWebViewModel.Command.SaveImage $command;
    final /* synthetic */ Function0<Boolean> $current;
    int label;
    final /* synthetic */ AppWebFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppWebFragment$saveImage$save$1$1(AppWebFragment appWebFragment, Function0<Boolean> function0, AppWebViewModel.Command.SaveImage saveImage, Continuation<? super AppWebFragment$saveImage$save$1$1> continuation) {
        super(2, continuation);
        this.this$0 = appWebFragment;
        this.$current = function0;
        this.$command = saveImage;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppWebFragment$saveImage$save$1$1(this.this$0, this.$current, this.$command, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        JsonObject jsonObject = null;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.imageSaveInFlight = true;
                CoroutineDispatcher io = Dispatchers.getIO();
                AppWebFragment$saveImage$save$1$1$error$1 appWebFragment$saveImage$save$1$1$error$1 = new AppWebFragment$saveImage$save$1$1$error$1(this.$command, null);
                this.label = 1;
                obj = BuildersKt.withContext(io, appWebFragment$saveImage$save$1$1$error$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            String str = (String) obj;
            if (((Boolean) this.$current.invoke()).booleanValue()) {
                AppWebFragment appWebFragment = this.this$0;
                String requestId = this.$command.getRequestId();
                if (str == null) {
                    jsonObject = new JsonObject();
                    jsonObject.addProperty("saved", Boxing.boxBoolean(true));
                    Unit unit = Unit.INSTANCE;
                }
                if (str == null) {
                    str = "image_save_failed";
                }
                appWebFragment.M0(requestId, jsonObject, str);
            }
            this.this$0.imageSaveInFlight = false;
            return Unit.INSTANCE;
        } catch (Throwable th) {
            this.this$0.imageSaveInFlight = false;
            throw th;
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
