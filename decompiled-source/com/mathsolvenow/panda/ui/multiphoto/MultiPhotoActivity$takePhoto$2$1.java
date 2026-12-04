package com.mathsolvenow.panda.ui.multiphoto;

import com.mathsolvenow.panda.ui.main.scan.PhotoProcessor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: MultiPhotoActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.multiphoto.MultiPhotoActivity$takePhoto$2$1", f = "MultiPhotoActivity.kt", i = {}, l = {424}, m = "invokeSuspend", n = {}, s = {})
public final class MultiPhotoActivity$takePhoto$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $path;
    int label;
    final /* synthetic */ MultiPhotoActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiPhotoActivity$takePhoto$2$1(MultiPhotoActivity multiPhotoActivity, String str, Continuation<? super MultiPhotoActivity$takePhoto$2$1> continuation) {
        super(2, continuation);
        this.this$0 = multiPhotoActivity;
        this.$path = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MultiPhotoActivity$takePhoto$2$1(this.this$0, this.$path, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PhotoProcessor photoProcessor = new PhotoProcessor(this.this$0);
            CoroutineDispatcher io = Dispatchers.getIO();
            MultiPhotoActivity$takePhoto$2$1$processed$1 multiPhotoActivity$takePhoto$2$1$processed$1 = new MultiPhotoActivity$takePhoto$2$1$processed$1(photoProcessor, this.$path, null);
            this.label = 1;
            obj = BuildersKt.withContext(io, multiPhotoActivity$takePhoto$2$1$processed$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ((MultiPhotoViewModel) this.this$0.getMViewModel()).addPhoto((String) obj);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
