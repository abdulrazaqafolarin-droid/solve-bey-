package com.mathsolvenow.panda.ui.appweb;

import android.net.Uri;
import com.google.gson.JsonArray;
import com.mathsolvenow.panda.viewmodel.AppWebViewModel;
import com.mathsolvenow.web.bridge.BridgeReadiness;
import com.mathsolvenow.web.page.RemotePageProtocol;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppWebFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.appweb.AppWebFragment$completeTutorImages$1", f = "AppWebFragment.kt", i = {}, l = {910}, m = "invokeSuspend", n = {}, s = {})
public final class AppWebFragment$completeTutorImages$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppWebFragment.TutorImageRequest $request;
    final /* synthetic */ List<Uri> $uris;
    int label;
    final /* synthetic */ AppWebFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AppWebFragment$completeTutorImages$1(AppWebFragment appWebFragment, List<? extends Uri> list, AppWebFragment.TutorImageRequest tutorImageRequest, Continuation<? super AppWebFragment$completeTutorImages$1> continuation) {
        super(2, continuation);
        this.this$0 = appWebFragment;
        this.$uris = list;
        this.$request = tutorImageRequest;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppWebFragment$completeTutorImages$1(this.this$0, this.$uris, this.$request, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String code;
        RemotePageProtocol remotePageProtocol;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        AppWebViewModel appWebViewModelB0 = this.this$0.b0();
                        List<? extends Uri> listTake = CollectionsKt.take(this.$uris, this.$request.getMaxCount());
                        int maxCount = this.$request.getMaxCount();
                        this.label = 1;
                        obj = appWebViewModelB0.prepareTutorImages$Solvely_v3_0_6_11_27_00_41_release(listTake, maxCount, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    JsonArray jsonArray = (JsonArray) obj;
                    if (this.this$0.m0(this.$request.getGeneration()) && !this.this$0.mainFrameFailed && (remotePageProtocol = this.this$0.com.mathsolvenow.panda.ui.appweb.AppWebPayload.PRESENTATION_PAGE java.lang.String) != null) {
                        Boxing.boxBoolean(RemotePageProtocol.send$default(remotePageProtocol, AppWebBridge.replyScript$default(AppWebBridge.INSTANCE, this.$request.getId(), jsonArray, null, null, 12, null), BridgeReadiness.BRIDGE, null, 4, null));
                    }
                    if (this.this$0.tutorImageRequest == this.$request) {
                        this.this$0.tutorImageRequest = null;
                    }
                } catch (Exception e) {
                    if (this.this$0.m0(this.$request.getGeneration()) && !this.this$0.mainFrameFailed) {
                        AppWebFragment appWebFragment = this.this$0;
                        String id = this.$request.getId();
                        TutorImageAttachments.Failure failure = e instanceof TutorImageAttachments.Failure ? (TutorImageAttachments.Failure) e : null;
                        if (failure == null || (code = failure.getCode()) == null) {
                            code = "attachment_encoding_failed";
                        }
                        appWebFragment.M0(id, null, code);
                    }
                    if (this.this$0.tutorImageRequest == this.$request) {
                    }
                }
                return Unit.INSTANCE;
            } catch (CancellationException e2) {
                throw e2;
            }
        } catch (Throwable th) {
            if (this.this$0.tutorImageRequest == this.$request) {
                this.this$0.tutorImageRequest = null;
            }
            throw th;
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
