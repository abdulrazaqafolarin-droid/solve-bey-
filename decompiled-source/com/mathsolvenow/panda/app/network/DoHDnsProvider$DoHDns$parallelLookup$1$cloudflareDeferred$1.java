package com.mathsolvenow.panda.app.network;

import java.net.InetAddress;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DoHDnsProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Ljava/net/InetAddress;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.app.network.DoHDnsProvider$DoHDns$parallelLookup$1$cloudflareDeferred$1", f = "DoHDnsProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class DoHDnsProvider$DoHDns$parallelLookup$1$cloudflareDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends InetAddress>>, Object> {
    final /* synthetic */ String $hostname;
    int label;
    final /* synthetic */ DoHDnsProvider.DoHDns this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoHDnsProvider$DoHDns$parallelLookup$1$cloudflareDeferred$1(DoHDnsProvider.DoHDns doHDns, String str, Continuation<? super DoHDnsProvider$DoHDns$parallelLookup$1$cloudflareDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = doHDns;
        this.$hostname = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DoHDnsProvider$DoHDns$parallelLookup$1$cloudflareDeferred$1(this.this$0, this.$hostname, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.p("https://1.1.1.1/dns-query", this.$hostname);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends InetAddress>> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
