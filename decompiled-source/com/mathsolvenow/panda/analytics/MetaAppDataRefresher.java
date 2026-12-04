package com.mathsolvenow.panda.analytics;

import com.adjust.sdk.AdjustAttribution;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MetaAppDataRefresher.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001By\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0006\u00126\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\n\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00100\u0006¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u000b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0017\u0010\u0018JL\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u001b2\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u001b2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u001bH\u0082@¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\"\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$RD\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00100\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010$R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00102\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\"\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00066"}, d2 = {"Lcom/mathsolvenow/panda/analytics/MetaAppDataRefresher;", "", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlin/coroutines/CoroutineContext;", "writeContext", "Lkotlin/Function1;", "Lcom/adjust/sdk/AdjustAttribution;", "Lcom/mathsolvenow/panda/analytics/MetaAppDataContract$Signals;", "signals", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", RewardPlus.NAME, "key", "value", "", "sink", "log", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "reason", "attribution", ToolBar.REFRESH, "(Ljava/lang/String;Lcom/adjust/sdk/AdjustAttribution;)V", "", "generation", "", "values", "previous", "a", "(JLjava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/CoroutineScope;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/coroutines/CoroutineContext;", "c", "Lkotlin/jvm/functions/Function1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function2;", "e", "Lkotlinx/coroutines/sync/Mutex;", "f", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Ljava/util/concurrent/atomic/AtomicLong;", "g", "Ljava/util/concurrent/atomic/AtomicLong;", "triggered", "h", "J", "appliedGeneration", "i", "Ljava/util/Map;", "written", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MetaAppDataRefresher {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CoroutineContext writeContext;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function1<AdjustAttribution, MetaAppDataContract.Signals> signals;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function2<String, String, Unit> sink;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Unit> log;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Mutex mutex;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final AtomicLong triggered;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public long appliedGeneration;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public Map<String, String> written;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.analytics.MetaAppDataRefresher$refresh$1, reason: invalid class name */
    /* JADX INFO: compiled from: MetaAppDataRefresher.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.analytics.MetaAppDataRefresher$refresh$1", f = "MetaAppDataRefresher.kt", i = {0, 1}, l = {93, 52}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nMetaAppDataRefresher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetaAppDataRefresher.kt\ncom/mathsolvenow/panda/analytics/MetaAppDataRefresher$refresh$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,87:1\n116#2,11:88\n*S KotlinDebug\n*F\n+ 1 MetaAppDataRefresher.kt\ncom/mathsolvenow/panda/analytics/MetaAppDataRefresher$refresh$1\n*L\n48#1:88,11\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AdjustAttribution $attribution;
        final /* synthetic */ long $generation;
        final /* synthetic */ String $reason;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, long j, AdjustAttribution adjustAttribution, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$reason = str;
            this.$generation = j;
            this.$attribution = adjustAttribution;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MetaAppDataRefresher.this.new AnonymousClass1(this.$reason, this.$generation, this.$attribution, continuation);
        }

        public final Object invokeSuspend(Object obj) throws Throwable {
            Mutex mutex;
            MetaAppDataRefresher metaAppDataRefresher;
            AdjustAttribution adjustAttribution;
            long j;
            Mutex mutex2;
            Object objA;
            MetaAppDataRefresher metaAppDataRefresher2;
            MetaAppDataRefresher metaAppDataRefresher3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Mutex mutex3 = MetaAppDataRefresher.this.mutex;
                        long j2 = this.$generation;
                        MetaAppDataRefresher metaAppDataRefresher4 = MetaAppDataRefresher.this;
                        AdjustAttribution adjustAttribution2 = this.$attribution;
                        this.L$0 = mutex3;
                        this.L$1 = metaAppDataRefresher4;
                        this.L$2 = adjustAttribution2;
                        this.J$0 = j2;
                        this.label = 1;
                        if (mutex3.lock((Object) null, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutex = mutex3;
                        metaAppDataRefresher = metaAppDataRefresher4;
                        adjustAttribution = adjustAttribution2;
                        j = j2;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            long j3 = this.J$0;
                            metaAppDataRefresher2 = (MetaAppDataRefresher) this.L$2;
                            metaAppDataRefresher3 = (MetaAppDataRefresher) this.L$1;
                            mutex2 = (Mutex) this.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                j = j3;
                                objA = obj;
                                metaAppDataRefresher2.written = (Map) objA;
                                metaAppDataRefresher3.appliedGeneration = j;
                                Unit unit = Unit.INSTANCE;
                                mutex2.unlock((Object) null);
                                return Unit.INSTANCE;
                            } catch (Throwable th) {
                                th = th;
                                mutex2.unlock((Object) null);
                                throw th;
                            }
                        }
                        long j4 = this.J$0;
                        adjustAttribution = (AdjustAttribution) this.L$2;
                        MetaAppDataRefresher metaAppDataRefresher5 = (MetaAppDataRefresher) this.L$1;
                        Mutex mutex4 = (Mutex) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        j = j4;
                        metaAppDataRefresher = metaAppDataRefresher5;
                        mutex = mutex4;
                    }
                    if (j >= metaAppDataRefresher.appliedGeneration) {
                        Map<String, String> mapProperties = MetaAppDataContract.INSTANCE.properties((MetaAppDataContract.Signals) metaAppDataRefresher.signals.invoke(adjustAttribution));
                        Map map = metaAppDataRefresher.written;
                        this.L$0 = mutex;
                        this.L$1 = metaAppDataRefresher;
                        this.L$2 = metaAppDataRefresher;
                        this.J$0 = j;
                        this.label = 2;
                        objA = metaAppDataRefresher.a(j, mapProperties, map, this);
                        if (objA == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        metaAppDataRefresher2 = metaAppDataRefresher;
                        metaAppDataRefresher3 = metaAppDataRefresher2;
                        mutex2 = mutex;
                        metaAppDataRefresher2.written = (Map) objA;
                        metaAppDataRefresher3.appliedGeneration = j;
                    } else {
                        mutex2 = mutex;
                    }
                    Unit unit2 = Unit.INSTANCE;
                    mutex2.unlock((Object) null);
                } catch (Throwable th2) {
                    th = th2;
                    mutex2 = mutex;
                    mutex2.unlock((Object) null);
                    throw th;
                }
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                MetaAppDataRefresher.this.log.invoke("refresh failed, reason:" + this.$reason + ", error:" + e2.getClass().getSimpleName());
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MetaAppDataRefresher(@NotNull CoroutineScope coroutineScope, @NotNull CoroutineContext coroutineContext, @NotNull Function1<? super AdjustAttribution, MetaAppDataContract.Signals> function1, @NotNull Function2<? super String, ? super String, Unit> function2, @NotNull Function1<? super String, Unit> function3) {
        Intrinsics.checkNotNullParameter(coroutineScope, "scope");
        Intrinsics.checkNotNullParameter(coroutineContext, "writeContext");
        Intrinsics.checkNotNullParameter(function1, "signals");
        Intrinsics.checkNotNullParameter(function2, "sink");
        Intrinsics.checkNotNullParameter(function3, "log");
        this.scope = coroutineScope;
        this.writeContext = coroutineContext;
        this.signals = function1;
        this.sink = function2;
        this.log = function3;
        this.mutex = MutexKt.Mutex$default(false, 1, (Object) null);
        this.triggered = new AtomicLong();
        this.written = MapsKt.emptyMap();
    }

    public static /* synthetic */ void refresh$default(MetaAppDataRefresher metaAppDataRefresher, String str, AdjustAttribution adjustAttribution, int i, Object obj) {
        if ((i & 2) != 0) {
            adjustAttribution = null;
        }
        metaAppDataRefresher.refresh(str, adjustAttribution);
    }

    public final Object a(long j, Map<String, String> map, Map<String, String> map2, Continuation<? super Map<String, String>> continuation) {
        return BuildersKt.withContext(this.writeContext, new MetaAppDataRefresher$write$2(j, this, map2, map, null), continuation);
    }

    public final void refresh(@NotNull String reason, @Nullable AdjustAttribution attribution) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(reason, this.triggered.incrementAndGet(), attribution, null), 3, (Object) null);
    }
}
