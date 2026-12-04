package com.mathsolvenow.panda.viewmodel;

import com.mathsolvenow.panda.app.manager.PurchaseInfoRefreshResult;
import com.mathsolvenow.panda.app.manager.QonversionSyncManager;
import com.mathsolvenow.panda.app.manager.RemotePurchaseInfoManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: QSViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.QSViewModel$refreshRemotePurchaseInfo$1", f = "QSViewModel.kt", i = {}, l = {472, 474}, m = "invokeSuspend", n = {}, s = {})
public final class QSViewModel$refreshRemotePurchaseInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $reason;
    final /* synthetic */ long $sessionVersion;
    int label;
    final /* synthetic */ QSViewModel this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.viewmodel.QSViewModel$refreshRemotePurchaseInfo$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: QSViewModel.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.QSViewModel$refreshRemotePurchaseInfo$1$1", f = "QSViewModel.kt", i = {}, l = {476}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
        int label;
        final /* synthetic */ QSViewModel this$0;

        /* JADX INFO: renamed from: com.mathsolvenow.panda.viewmodel.QSViewModel$refreshRemotePurchaseInfo$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: QSViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.QSViewModel$refreshRemotePurchaseInfo$1$1$1", f = "QSViewModel.kt", i = {}, l = {480}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00581 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
            int label;
            final /* synthetic */ QSViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00581(QSViewModel qSViewModel, Continuation<? super C00581> continuation) {
                super(2, continuation);
                this.this$0 = qSViewModel;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00581(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default((Job) null, 1, (Object) null);
                    this.this$0.l(completableDeferredCompletableDeferred$default);
                    this.label = 1;
                    obj = completableDeferredCompletableDeferred$default.await(this);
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

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(QSViewModel qSViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.this$0 = qSViewModel;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C00581 c00581 = new C00581(this.this$0, null);
                this.label = 1;
                obj = BuildersKt.withContext(main, c00581, this);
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

        public final Object invoke(Continuation<? super String> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSViewModel$refreshRemotePurchaseInfo$1(String str, long j, QSViewModel qSViewModel, Continuation<? super QSViewModel$refreshRemotePurchaseInfo$1> continuation) {
        super(2, continuation);
        this.$reason = str;
        this.$sessionVersion = j;
        this.this$0 = qSViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QSViewModel$refreshRemotePurchaseInfo$1(this.$reason, this.$sessionVersion, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        RemotePurchaseInfoManager remotePurchaseInfoManager = RemotePurchaseInfoManager.INSTANCE;
        String str = this.$reason;
        this.label = 1;
        obj = remotePurchaseInfoManager.refreshPurchaseInfoResult(str, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        PurchaseInfoRefreshResult purchaseInfoRefreshResult = (PurchaseInfoRefreshResult) obj;
        QonversionSyncManager qonversionSyncManager = QonversionSyncManager.INSTANCE;
        String str2 = this.$reason;
        long j = this.$sessionVersion;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
        this.label = 2;
        if (qonversionSyncManager.syncIfNeeded(purchaseInfoRefreshResult, str2, j, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
