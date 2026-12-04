package com.mathsolvenow.panda.ui.detail.v9;

import android.content.Context;
import com.mathsolvenow.panda.ui.detail.v9.media.IllustrationVideoHelper;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$startIllustrationDownload$1", f = "AnswerAttemptFragmentV9.kt", i = {}, l = {2091}, m = "invokeSuspend", n = {}, s = {})
public final class AnswerAttemptFragmentV9$startIllustrationDownload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ Map<String, Object> $reportParams;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ AnswerAttemptFragmentV9 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnswerAttemptFragmentV9$startIllustrationDownload$1(Context context, String str, AnswerAttemptFragmentV9 answerAttemptFragmentV9, Map<String, ? extends Object> map, Continuation<? super AnswerAttemptFragmentV9$startIllustrationDownload$1> continuation) {
        super(2, continuation);
        this.$ctx = context;
        this.$url = str;
        this.this$0 = answerAttemptFragmentV9;
        this.$reportParams = map;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnswerAttemptFragmentV9$startIllustrationDownload$1(this.$ctx, this.$url, this.this$0, this.$reportParams, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            IllustrationVideoHelper illustrationVideoHelper = IllustrationVideoHelper.INSTANCE;
            Context context = this.$ctx;
            String str = this.$url;
            this.label = 1;
            obj = illustrationVideoHelper.downloadToAlbum(context, str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        IllustrationVideoHelper.DownloadResult downloadResult = (IllustrationVideoHelper.DownloadResult) obj;
        if (!downloadResult.getSuccess()) {
            this.this$0.t1(this.$url, downloadResult.getReason(), this.$reportParams);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
