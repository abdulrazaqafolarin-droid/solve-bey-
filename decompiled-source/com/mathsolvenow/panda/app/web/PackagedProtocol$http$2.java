package com.mathsolvenow.panda.app.web;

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

/* JADX INFO: compiled from: PackagedH5Page.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/web/enhance/business/BusinessHttpResponse;", "it", "Lokhttp3/Request;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.app.web.PackagedProtocol$http$2", f = "PackagedH5Page.kt", i = {}, l = {53}, m = "invokeSuspend", n = {}, s = {})
public final class PackagedProtocol$http$2 extends SuspendLambda implements Function2<Request, Continuation<? super BusinessHttpResponse>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PackagedProtocol this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackagedProtocol$http$2(PackagedProtocol packagedProtocol, Continuation<? super PackagedProtocol$http$2> continuation) {
        super(2, continuation);
        this.this$0 = packagedProtocol;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Request request, Continuation<? super BusinessHttpResponse> continuation) {
        return create(request, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PackagedProtocol$http$2 packagedProtocol$http$2 = new PackagedProtocol$http$2(this.this$0, continuation);
        packagedProtocol$http$2.L$0 = obj;
        return packagedProtocol$http$2;
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Request request = (Request) this.L$0;
            Function2 function2 = this.this$0.httpBefore;
            this.label = 1;
            obj = function2.invoke(request, this);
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
}
