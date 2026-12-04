package com.mathsolvenow.panda.app.manager;

import com.qonversion.android.sdk.Qonversion;
import com.qonversion.android.sdk.dto.QonversionError;
import com.qonversion.android.sdk.dto.entitlements.QEntitlement;
import com.qonversion.android.sdk.listeners.QonversionEntitlementsCallback;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: QonversionSyncManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "", "Lcom/qonversion/android/sdk/dto/entitlements/QEntitlement;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.app.manager.QonversionSyncManager$readEntitlements$2", f = "QonversionSyncManager.kt", i = {}, l = {285}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nQonversionSyncManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QonversionSyncManager.kt\ncom/mathsolvenow/panda/app/manager/QonversionSyncManager$readEntitlements$2\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,284:1\n426#2,11:285\n*S KotlinDebug\n*F\n+ 1 QonversionSyncManager.kt\ncom/mathsolvenow/panda/app/manager/QonversionSyncManager$readEntitlements$2\n*L\n268#1:285,11\n*E\n"})
public final class QonversionSyncManager$readEntitlements$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, ? extends QEntitlement>>, Object> {
    int label;

    public QonversionSyncManager$readEntitlements$2(Continuation<? super QonversionSyncManager$readEntitlements$2> continuation) {
        super(2, continuation);
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QonversionSyncManager$readEntitlements$2(continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            Qonversion.Companion.getSharedInstance().checkEntitlements(new QonversionEntitlementsCallback() { // from class: com.mathsolvenow.panda.app.manager.QonversionSyncManager$readEntitlements$2$1$1
                public void onError(QonversionError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    if (cancellableContinuationImpl.isActive()) {
                        cancellableContinuationImpl.resumeWith(Result.constructor-impl((Object) null));
                    }
                }

                public void onSuccess(Map<String, QEntitlement> entitlements) {
                    Intrinsics.checkNotNullParameter(entitlements, "entitlements");
                    if (cancellableContinuationImpl.isActive()) {
                        cancellableContinuationImpl.resumeWith(Result.constructor-impl(entitlements));
                    }
                }
            });
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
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

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<String, QEntitlement>> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
