package com.mathsolvenow.panda.ui.examprep;

import com.mathsolvenow.panda.ui.main.home.NewHomeViewModel;
import com.mathsolvenow.web.enhance.business.BusinessHttpResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okhttp3.Request;

/* JADX INFO: compiled from: ExamPrepFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "request", "Lokhttp3/Request;", "response", "Lcom/mathsolvenow/web/enhance/business/BusinessHttpResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.examprep.ExamPrepFragment$createPage$host$4", f = "ExamPrepFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class ExamPrepFragment$createPage$host$4 extends SuspendLambda implements Function3<Request, BusinessHttpResponse, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ ExamPrepFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExamPrepFragment$createPage$host$4(ExamPrepFragment examPrepFragment, Continuation<? super ExamPrepFragment$createPage$host$4> continuation) {
        super(3, continuation);
        this.this$0 = examPrepFragment;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Request request, BusinessHttpResponse businessHttpResponse, Continuation<? super Unit> continuation) {
        ExamPrepFragment$createPage$host$4 examPrepFragment$createPage$host$4 = new ExamPrepFragment$createPage$host$4(this.this$0, continuation);
        examPrepFragment$createPage$host$4.L$0 = request;
        examPrepFragment$createPage$host$4.L$1 = businessHttpResponse;
        return examPrepFragment$createPage$host$4.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.this$0.G().afterHttp$Solvely_v3_0_6_11_27_00_41_release((Request) this.L$0, (BusinessHttpResponse) this.L$1)) {
            NewHomeViewModel.invalidate$default(this.this$0.D(), false, false, 3, null);
        }
        return Unit.INSTANCE;
    }
}
