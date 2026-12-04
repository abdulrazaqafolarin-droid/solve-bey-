package com.mathsolvenow.panda.ui.appweb;

import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.viewmodel.AppWebViewModel;
import com.mathsolvenow.web.engine.WebEngine;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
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
@DebugMetadata(c = "com.mathsolvenow.panda.ui.appweb.AppWebFragment$refreshMembership$1", f = "AppWebFragment.kt", i = {}, l = {459}, m = "invokeSuspend", n = {}, s = {})
public final class AppWebFragment$refreshMembership$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ WebEngine $current;
    final /* synthetic */ boolean $force;
    final /* synthetic */ long $generation;
    int label;
    final /* synthetic */ AppWebFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppWebFragment$refreshMembership$1(AppWebFragment appWebFragment, WebEngine webEngine, boolean z, long j, Continuation<? super AppWebFragment$refreshMembership$1> continuation) {
        super(2, continuation);
        this.this$0 = appWebFragment;
        this.$current = webEngine;
        this.$force = z;
        this.$generation = j;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppWebFragment$refreshMembership$1(this.this$0, this.$current, this.$force, this.$generation, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AppWebViewModel appWebViewModelB0 = this.this$0.b0();
                boolean zIsPlusUser = CacheUtil.INSTANCE.isPlusUser();
                String url = this.$current.getUrl();
                boolean z = this.$force;
                this.label = 1;
                obj = appWebViewModelB0.onMembershipChanged(zIsPlusUser, url, z, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            String str = (String) obj;
            if (str == null) {
                Unit unit = Unit.INSTANCE;
                if (this.this$0.refreshMembershipAfterCurrent) {
                    this.this$0.refreshMembershipAfterCurrent = false;
                    this.this$0.membershipRefresh = null;
                    this.this$0.G0(true);
                }
                return unit;
            }
            if (this.this$0.d0() == this.$current && this.this$0.m0(this.$generation)) {
                if (this.this$0.n0()) {
                    this.this$0.p0(str);
                } else {
                    this.this$0.pendingMembership = TuplesKt.to(Boxing.boxLong(this.$generation), str);
                }
                if (this.this$0.refreshMembershipAfterCurrent) {
                    this.this$0.refreshMembershipAfterCurrent = false;
                    this.this$0.membershipRefresh = null;
                    this.this$0.G0(true);
                }
                return Unit.INSTANCE;
            }
            Unit unit2 = Unit.INSTANCE;
            if (this.this$0.refreshMembershipAfterCurrent) {
                this.this$0.refreshMembershipAfterCurrent = false;
                this.this$0.membershipRefresh = null;
                this.this$0.G0(true);
            }
            return unit2;
        } catch (Throwable th) {
            if (this.this$0.refreshMembershipAfterCurrent) {
                this.this$0.refreshMembershipAfterCurrent = false;
                this.this$0.membershipRefresh = null;
                this.this$0.G0(true);
            }
            throw th;
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
