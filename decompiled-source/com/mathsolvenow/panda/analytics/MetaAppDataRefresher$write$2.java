package com.mathsolvenow.panda.analytics;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MetaAppDataRefresher.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.analytics.MetaAppDataRefresher$write$2", f = "MetaAppDataRefresher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nMetaAppDataRefresher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetaAppDataRefresher.kt\ncom/mathsolvenow/panda/analytics/MetaAppDataRefresher$write$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,87:1\n1788#2,4:88\n*S KotlinDebug\n*F\n+ 1 MetaAppDataRefresher.kt\ncom/mathsolvenow/panda/analytics/MetaAppDataRefresher$write$2\n*L\n83#1:88,4\n*E\n"})
public final class MetaAppDataRefresher$write$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, ? extends String>>, Object> {
    final /* synthetic */ long $generation;
    final /* synthetic */ Map<String, String> $previous;
    final /* synthetic */ Map<String, String> $values;
    int label;
    final /* synthetic */ MetaAppDataRefresher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetaAppDataRefresher$write$2(long j, MetaAppDataRefresher metaAppDataRefresher, Map<String, String> map, Map<String, String> map2, Continuation<? super MetaAppDataRefresher$write$2> continuation) {
        super(2, continuation);
        this.$generation = j;
        this.this$0 = metaAppDataRefresher;
        this.$previous = map;
        this.$values = map2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MetaAppDataRefresher$write$2(this.$generation, this.this$0, this.$previous, this.$values, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$generation < this.this$0.triggered.get()) {
            this.this$0.log.invoke("stale meta snapshot skipped");
            return this.$previous;
        }
        Map mutableMap = MapsKt.toMutableMap(this.$previous);
        try {
            for (Map.Entry<String, String> entry : this.$values.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (!Intrinsics.areEqual(this.$previous.get(key), value)) {
                    this.this$0.sink.invoke(key, value);
                    mutableMap.put(key, value);
                }
            }
        } catch (Exception unused) {
            this.this$0.log.invoke("Qonversion not ready, retry on next refresh");
        }
        Function1 function1 = this.this$0.log;
        Set<String> setKeySet = mutableMap.keySet();
        Map<String, String> map = this.$previous;
        int i = 0;
        if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
            for (String str : setKeySet) {
                if (!Intrinsics.areEqual(map.get(str), mutableMap.get(str)) && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        function1.invoke("meta properties updated:" + i);
        return mutableMap;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<String, String>> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
