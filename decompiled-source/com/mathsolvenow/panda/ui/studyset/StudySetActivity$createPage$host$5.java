package com.mathsolvenow.panda.ui.studyset;

import com.mathsolvenow.web.enhance.business.BusinessHttpResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okhttp3.Request;

/* JADX INFO: compiled from: StudySetActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/web/enhance/business/BusinessHttpResponse;", "it", "Lokhttp3/Request;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetActivity$createPage$host$5", f = "StudySetActivity.kt", i = {}, l = {145}, m = "invokeSuspend", n = {}, s = {})
public final class StudySetActivity$createPage$host$5 extends SuspendLambda implements Function2<Request, Continuation<? super BusinessHttpResponse>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ StudySetActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StudySetActivity$createPage$host$5(StudySetActivity studySetActivity, Continuation<? super StudySetActivity$createPage$host$5> continuation) {
        super(2, continuation);
        this.this$0 = studySetActivity;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Request request, Continuation<? super BusinessHttpResponse> continuation) {
        return create(request, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        StudySetActivity$createPage$host$5 studySetActivity$createPage$host$5 = new StudySetActivity$createPage$host$5(this.this$0, continuation);
        studySetActivity$createPage$host$5.L$0 = obj;
        return studySetActivity$createPage$host$5;
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Request request = (Request) this.L$0;
            StudySetNativeOperations studySetNativeOperations = this.this$0.native;
            if (studySetNativeOperations == null) {
                return null;
            }
            this.label = 1;
            obj = studySetNativeOperations.beforeHttp(request, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return (BusinessHttpResponse) obj;
    }
}
