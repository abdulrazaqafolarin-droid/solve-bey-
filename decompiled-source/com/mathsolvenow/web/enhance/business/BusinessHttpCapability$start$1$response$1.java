package com.mathsolvenow.web.enhance.business;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: BusinessHttpCapability.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "part", "Lcom/mathsolvenow/web/enhance/business/BusinessHttpResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.web.enhance.business.BusinessHttpCapability$start$1$response$1", f = "BusinessHttpCapability.kt", i = {}, l = {47}, m = "invokeSuspend", n = {}, s = {})
public final class BusinessHttpCapability$start$1$response$1 extends SuspendLambda implements Function2<BusinessHttpResponse, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $id;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BusinessHttpCapability this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.web.enhance.business.BusinessHttpCapability$start$1$response$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: BusinessHttpCapability.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.web.enhance.business.BusinessHttpCapability$start$1$response$1$1", f = "BusinessHttpCapability.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ BusinessHttpResponse $part;
        int label;
        final /* synthetic */ BusinessHttpCapability this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BusinessHttpCapability businessHttpCapability, String str, BusinessHttpResponse businessHttpResponse, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = businessHttpCapability;
            this.$id = str;
            this.$part = businessHttpResponse;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$id, this.$part, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BusinessHttpCapability businessHttpCapability = this.this$0;
            businessHttpCapability.e(this.$id, businessHttpCapability.h(this.$part), true);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BusinessHttpCapability$start$1$response$1(BusinessHttpCapability businessHttpCapability, String str, Continuation<? super BusinessHttpCapability$start$1$response$1> continuation) {
        super(2, continuation);
        this.this$0 = businessHttpCapability;
        this.$id = str;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(BusinessHttpResponse businessHttpResponse, Continuation<? super Unit> continuation) {
        return create(businessHttpResponse, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BusinessHttpCapability$start$1$response$1 businessHttpCapability$start$1$response$1 = new BusinessHttpCapability$start$1$response$1(this.this$0, this.$id, continuation);
        businessHttpCapability$start$1$response$1.L$0 = obj;
        return businessHttpCapability$start$1$response$1;
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            BusinessHttpResponse businessHttpResponse = (BusinessHttpResponse) this.L$0;
            MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$id, businessHttpResponse, null);
            this.label = 1;
            if (BuildersKt.withContext(immediate, anonymousClass1, this) == coroutine_suspended) {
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
