package com.mathsolvenow.panda.ui.studyset;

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

/* JADX INFO: compiled from: StudySetActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "request", "Lokhttp3/Request;", "response", "Lcom/mathsolvenow/web/enhance/business/BusinessHttpResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetActivity$createPage$host$6", f = "StudySetActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class StudySetActivity$createPage$host$6 extends SuspendLambda implements Function3<Request, BusinessHttpResponse, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ StudySetActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StudySetActivity$createPage$host$6(StudySetActivity studySetActivity, Continuation<? super StudySetActivity$createPage$host$6> continuation) {
        super(3, continuation);
        this.this$0 = studySetActivity;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Request request, BusinessHttpResponse businessHttpResponse, Continuation<? super Unit> continuation) {
        StudySetActivity$createPage$host$6 studySetActivity$createPage$host$6 = new StudySetActivity$createPage$host$6(this.this$0, continuation);
        studySetActivity$createPage$host$6.L$0 = request;
        studySetActivity$createPage$host$6.L$1 = businessHttpResponse;
        return studySetActivity$createPage$host$6.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Request request = (Request) this.L$0;
        BusinessHttpResponse businessHttpResponse = (BusinessHttpResponse) this.L$1;
        StudySetNativeOperations studySetNativeOperations = this.this$0.native;
        if (studySetNativeOperations != null) {
            studySetNativeOperations.afterHttp(request, businessHttpResponse);
        }
        return Unit.INSTANCE;
    }
}
