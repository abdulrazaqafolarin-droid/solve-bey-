package com.mathsolvenow.panda.ui.appweb;

import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TutorVoiceViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.appweb.TutorVoiceViewModel$stop$2$1$bytes$1", f = "TutorVoiceViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class TutorVoiceViewModel$stop$2$1$bytes$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {
    final /* synthetic */ File $recording;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TutorVoiceViewModel$stop$2$1$bytes$1(File file, Continuation<? super TutorVoiceViewModel$stop$2$1$bytes$1> continuation) {
        super(2, continuation);
        this.$recording = file;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TutorVoiceViewModel$stop$2$1$bytes$1(this.$recording, continuation);
    }

    public final Object invokeSuspend(Object obj) throws TutorVoiceFailure {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        long length = this.$recording.length();
        if (45 > length || length >= 4000001) {
            throw new TutorVoiceFailure("recording_invalid_size", "capture");
        }
        try {
            return FilesKt.readBytes(this.$recording);
        } catch (IOException unused) {
            throw new TutorVoiceFailure("recording_read_failed", "capture");
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
