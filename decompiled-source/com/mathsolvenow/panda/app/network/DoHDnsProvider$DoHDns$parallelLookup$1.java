package com.mathsolvenow.panda.app.network;

import java.net.InetAddress;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;

/* JADX INFO: compiled from: DoHDnsProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.app.network.DoHDnsProvider$DoHDns$parallelLookup$1", f = "DoHDnsProvider.kt", i = {0, 0, 1, 1, 2, 2}, l = {258, 259, 260}, m = "invokeSuspend", n = {"googleDeferred", "systemDeferred", "systemDeferred", "cloudflareResult", "cloudflareResult", "googleResult"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
public final class DoHDnsProvider$DoHDns$parallelLookup$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $hostname;
    final /* synthetic */ LinkedHashSet<String> $mergedIps;
    final /* synthetic */ Map<String, Integer> $providerStats;
    final /* synthetic */ List<InetAddress> $result;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DoHDnsProvider.DoHDns this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoHDnsProvider$DoHDns$parallelLookup$1(DoHDnsProvider.DoHDns doHDns, LinkedHashSet<String> linkedHashSet, List<InetAddress> list, Map<String, Integer> map, String str, Continuation<? super DoHDnsProvider$DoHDns$parallelLookup$1> continuation) {
        super(2, continuation);
        this.this$0 = doHDns;
        this.$mergedIps = linkedHashSet;
        this.$result = list;
        this.$providerStats = map;
        this.$hostname = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DoHDnsProvider$DoHDns$parallelLookup$1 doHDnsProvider$DoHDns$parallelLookup$1 = new DoHDnsProvider$DoHDns$parallelLookup$1(this.this$0, this.$mergedIps, this.$result, this.$providerStats, this.$hostname, continuation);
        doHDnsProvider$DoHDns$parallelLookup$1.L$0 = obj;
        return doHDnsProvider$DoHDns$parallelLookup$1;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x00ac  */
    public final Object invokeSuspend(Object obj) {
        Deferred deferred;
        Deferred deferred2;
        List list;
        Deferred deferred3;
        List list2;
        Object objAwait;
        List list3;
        List list4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                deferred2 = (Deferred) this.L$1;
                deferred = (Deferred) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                list = (List) this.L$1;
                deferred3 = (Deferred) this.L$0;
                ResultKt.throwOnFailure(obj);
                list2 = (List) obj;
                this.L$0 = list;
                this.L$1 = list2;
                this.label = 3;
                objAwait = deferred3.await(this);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list3 = list;
                list4 = list2;
                obj = objAwait;
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                List list5 = (List) this.L$1;
                List list6 = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
                list3 = list6;
                list4 = list5;
            }
            this.this$0.h(list3, "cloudflare", this.$mergedIps, this.$result, this.$providerStats);
            this.this$0.h(list4, "google", this.$mergedIps, this.$result, this.$providerStats);
            this.this$0.h((List) obj, "system", this.$mergedIps, this.$result, this.$providerStats);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Deferred deferredAsync$default = BuildersKt.async$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new DoHDnsProvider$DoHDns$parallelLookup$1$cloudflareDeferred$1(this.this$0, this.$hostname, null), 3, (Object) null);
        Deferred deferredAsync$default2 = BuildersKt.async$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new DoHDnsProvider$DoHDns$parallelLookup$1$googleDeferred$1(this.this$0, this.$hostname, null), 3, (Object) null);
        Deferred deferredAsync$default3 = BuildersKt.async$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new DoHDnsProvider$DoHDns$parallelLookup$1$systemDeferred$1(this.this$0, this.$hostname, null), 3, (Object) null);
        this.L$0 = deferredAsync$default2;
        this.L$1 = deferredAsync$default3;
        this.label = 1;
        Object objAwait2 = deferredAsync$default.await(this);
        if (objAwait2 == coroutine_suspended) {
            return coroutine_suspended;
        }
        deferred = deferredAsync$default2;
        deferred2 = deferredAsync$default3;
        obj = objAwait2;
        List list7 = (List) obj;
        this.L$0 = deferred2;
        this.L$1 = list7;
        this.label = 2;
        Object objAwait3 = deferred.await(this);
        if (objAwait3 == coroutine_suspended) {
            return coroutine_suspended;
        }
        Deferred deferred4 = deferred2;
        list = list7;
        obj = objAwait3;
        deferred3 = deferred4;
        list2 = (List) obj;
        this.L$0 = list;
        this.L$1 = list2;
        this.label = 3;
        objAwait = deferred3.await(this);
        if (objAwait == coroutine_suspended) {
            return coroutine_suspended;
        }
        list3 = list;
        list4 = list2;
        obj = objAwait;
        this.this$0.h(list3, "cloudflare", this.$mergedIps, this.$result, this.$providerStats);
        this.this$0.h(list4, "google", this.$mergedIps, this.$result, this.$providerStats);
        this.this$0.h((List) obj, "system", this.$mergedIps, this.$result, this.$providerStats);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
