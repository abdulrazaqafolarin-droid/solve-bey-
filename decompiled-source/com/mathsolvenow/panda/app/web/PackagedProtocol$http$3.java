package com.mathsolvenow.panda.app.web;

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

/* JADX INFO: compiled from: PackagedH5Page.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "request", "Lokhttp3/Request;", "response", "Lcom/mathsolvenow/web/enhance/business/BusinessHttpResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.app.web.PackagedProtocol$http$3", f = "PackagedH5Page.kt", i = {}, l = {53}, m = "invokeSuspend", n = {}, s = {})
public final class PackagedProtocol$http$3 extends SuspendLambda implements Function3<Request, BusinessHttpResponse, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ PackagedProtocol this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackagedProtocol$http$3(PackagedProtocol packagedProtocol, Continuation<? super PackagedProtocol$http$3> continuation) {
        super(3, continuation);
        this.this$0 = packagedProtocol;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Request request, BusinessHttpResponse businessHttpResponse, Continuation<? super Unit> continuation) {
        PackagedProtocol$http$3 packagedProtocol$http$3 = new PackagedProtocol$http$3(this.this$0, continuation);
        packagedProtocol$http$3.L$0 = request;
        packagedProtocol$http$3.L$1 = businessHttpResponse;
        return packagedProtocol$http$3.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Request request = (Request) this.L$0;
            BusinessHttpResponse businessHttpResponse = (BusinessHttpResponse) this.L$1;
            Function3 function3 = this.this$0.httpAfter;
            this.L$0 = null;
            this.label = 1;
            if (function3.invoke(request, businessHttpResponse, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
