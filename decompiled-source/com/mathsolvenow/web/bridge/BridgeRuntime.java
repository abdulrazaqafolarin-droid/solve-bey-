package com.mathsolvenow.web.bridge;

import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BridgeRuntime.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001:\u0002PQB7\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0012J?\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0018\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u001a\u0010\u001bJK\u0010\u001e\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00040\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\r¢\u0006\u0004\b\u001e\u0010\u001fJ5\u0010#\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0004¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020\u00192\u0006\u0010*\u001a\u00020)2\u0006\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00192\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0004H\u0002¢\u0006\u0004\b/\u0010&J\u001f\u00101\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00032\u0006\u00100\u001a\u00020\u001cH\u0002¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u0003H\u0002¢\u0006\u0004\b4\u00105R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010;R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020)0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010=R0\u0010D\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020@0?j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020@`A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010F\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010ER\u0016\u0010H\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010GR$\u0010\u0010\u001a\u00020\r2\u0006\u0010I\u001a\u00020\r8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bJ\u0010E\u001a\u0004\bK\u0010\u000fR$\u0010O\u001a\u00020\u00152\u0006\u0010I\u001a\u00020\u00158\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b'\u0010L\u001a\u0004\bM\u0010N¨\u0006R"}, d2 = {"Lcom/mathsolvenow/web/bridge/BridgeRuntime;", "", "Lkotlin/Function1;", "", "", "transport", "Lcom/mathsolvenow/web/bridge/BridgeScheduler;", "scheduler", "", "maxQueuedMessages", "maxPendingRequests", "<init>", "(Lkotlin/jvm/functions/Function1;Lcom/mathsolvenow/web/bridge/BridgeScheduler;II)V", "", "beginDocument", "()J", "generation", "markBridgeReady", "(J)V", "markPageReady", "script", "Lcom/mathsolvenow/web/bridge/BridgeReadiness;", "requiredReadiness", "coalesceKey", "timeoutMs", "", "send", "(Ljava/lang/String;Lcom/mathsolvenow/web/bridge/BridgeReadiness;Ljava/lang/String;JJ)Z", "Lcom/mathsolvenow/web/bridge/BridgeResult;", "callback", "request", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/mathsolvenow/web/bridge/BridgeReadiness;J)Ljava/lang/String;", "id", "resultJson", "errorCode", "resolve", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z", "dispose", "()V", "j", "(J)Z", "Lcom/mathsolvenow/web/bridge/BridgeRuntime$QueuedMessage;", "message", "h", "(Lcom/mathsolvenow/web/bridge/BridgeRuntime$QueuedMessage;J)Z", "l", "(Lcom/mathsolvenow/web/bridge/BridgeRuntime$QueuedMessage;)Z", "g", "result", "e", "(Ljava/lang/String;Lcom/mathsolvenow/web/bridge/BridgeResult;)V", "code", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)V", "a", "Lkotlin/jvm/functions/Function1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/web/bridge/BridgeScheduler;", "c", "I", "", "Ljava/util/List;", "queue", "Ljava/util/LinkedHashMap;", "Lcom/mathsolvenow/web/bridge/BridgeRuntime$PendingRequest;", "Lkotlin/collections/LinkedHashMap;", "f", "Ljava/util/LinkedHashMap;", V9EventType.Command.PENDING, "J", "sequence", "Z", "disposed", "value", "i", "getGeneration", "Lcom/mathsolvenow/web/bridge/BridgeReadiness;", "getReadiness", "()Lcom/mathsolvenow/web/bridge/BridgeReadiness;", "readiness", "QueuedMessage", "PendingRequest", "web-bridge_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBridgeRuntime.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BridgeRuntime.kt\ncom/mathsolvenow/web/bridge/BridgeRuntime\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,180:1\n295#2,2:181\n774#2:184\n865#2,2:185\n1863#2,2:187\n1863#2,2:189\n1863#2,2:191\n1863#2,2:193\n1#3:183\n*S KotlinDebug\n*F\n+ 1 BridgeRuntime.kt\ncom/mathsolvenow/web/bridge/BridgeRuntime\n*L\n124#1:181,2\n153#1:184\n153#1:185,2\n154#1:187,2\n171#1:189,2\n175#1:191,2\n177#1:193,2\n*E\n"})
public final class BridgeRuntime {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Unit> transport;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final BridgeScheduler scheduler;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int maxQueuedMessages;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int maxPendingRequests;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final List<QueuedMessage> queue;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final LinkedHashMap<String, PendingRequest> pending;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public long sequence;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean disposed;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public long generation;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public BridgeReadiness readiness;

    /* JADX WARN: Multi-variable type inference failed */
    public BridgeRuntime(@NotNull Function1<? super String, Unit> function1, @NotNull BridgeScheduler bridgeScheduler, int i, int i2) {
        Intrinsics.checkNotNullParameter(function1, "transport");
        Intrinsics.checkNotNullParameter(bridgeScheduler, "scheduler");
        this.transport = function1;
        this.scheduler = bridgeScheduler;
        this.maxQueuedMessages = i;
        this.maxPendingRequests = i2;
        this.queue = new ArrayList();
        this.pending = new LinkedHashMap<>();
        if (i <= 0 || i2 <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.readiness = BridgeReadiness.NONE;
    }

    public static final boolean f(String str, QueuedMessage queuedMessage) {
        Intrinsics.checkNotNullParameter(queuedMessage, "it");
        return Intrinsics.areEqual(queuedMessage.getRequestId(), str);
    }

    public static final Unit i(BridgeRuntime bridgeRuntime, QueuedMessage queuedMessage) {
        bridgeRuntime.queue.remove(queuedMessage);
        return Unit.INSTANCE;
    }

    public static final Unit k(BridgeRuntime bridgeRuntime, String str) {
        bridgeRuntime.e(str, new BridgeResult.Failure("TIMEOUT"));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void markBridgeReady$default(BridgeRuntime bridgeRuntime, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = bridgeRuntime.generation;
        }
        bridgeRuntime.markBridgeReady(j);
    }

    public static /* synthetic */ void markPageReady$default(BridgeRuntime bridgeRuntime, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = bridgeRuntime.generation;
        }
        bridgeRuntime.markPageReady(j);
    }

    public static /* synthetic */ String request$default(BridgeRuntime bridgeRuntime, Function1 function1, Function1 function2, BridgeReadiness bridgeReadiness, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            bridgeReadiness = BridgeReadiness.PAGE;
        }
        BridgeReadiness bridgeReadiness2 = bridgeReadiness;
        if ((i & 8) != 0) {
            j = 10000;
        }
        return bridgeRuntime.request(function1, function2, bridgeReadiness2, j);
    }

    public final long beginDocument() {
        if (this.disposed) {
            return this.generation;
        }
        this.generation++;
        this.readiness = BridgeReadiness.NONE;
        d("DOCUMENT_CHANGED");
        return this.generation;
    }

    public final void d(String code) {
        Iterator<T> it = this.queue.iterator();
        while (it.hasNext()) {
            BridgeCancellation expiry = ((QueuedMessage) it.next()).getExpiry();
            if (expiry != null) {
                expiry.cancel();
            }
        }
        this.queue.clear();
        Collection<PendingRequest> collectionValues = this.pending.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        List list = CollectionsKt.toList(collectionValues);
        this.pending.clear();
        List<PendingRequest> list2 = list;
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            BridgeCancellation timeout = ((PendingRequest) it2.next()).getTimeout();
            if (timeout != null) {
                timeout.cancel();
            }
        }
        for (PendingRequest pendingRequest : list2) {
            try {
                Result.Companion companion = Result.Companion;
                pendingRequest.a().invoke(new BridgeResult.Failure(code));
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
    }

    public final void dispose() {
        if (this.disposed) {
            return;
        }
        this.disposed = true;
        this.readiness = BridgeReadiness.NONE;
        d("DISPOSED");
    }

    public final void e(final String id, BridgeResult result) {
        PendingRequest pendingRequestRemove = this.pending.remove(id);
        if (pendingRequestRemove == null) {
            return;
        }
        BridgeCancellation timeout = pendingRequestRemove.getTimeout();
        if (timeout != null) {
            timeout.cancel();
        }
        CollectionsKt.removeAll(this.queue, new Function1() { // from class: com.mathsolvenow.web.bridge.a
            public final Object invoke(Object obj) {
                return Boolean.valueOf(BridgeRuntime.f(id, (BridgeRuntime.QueuedMessage) obj));
            }
        });
        pendingRequestRemove.a().invoke(result);
    }

    public final void g() {
        List<QueuedMessage> list = this.queue;
        ArrayList<QueuedMessage> arrayList = new ArrayList();
        for (Object obj : list) {
            if (((QueuedMessage) obj).getReadiness().compareTo(this.readiness) <= 0) {
                arrayList.add(obj);
            }
        }
        for (QueuedMessage queuedMessage : arrayList) {
            if (this.queue.remove(queuedMessage)) {
                BridgeCancellation expiry = queuedMessage.getExpiry();
                if (expiry != null) {
                    expiry.cancel();
                }
                l(queuedMessage);
            }
        }
    }

    public final long getGeneration() {
        return this.generation;
    }

    @NotNull
    public final BridgeReadiness getReadiness() {
        return this.readiness;
    }

    public final boolean h(final QueuedMessage message, long timeoutMs) {
        Object next;
        if (message.getReadiness().compareTo(this.readiness) <= 0) {
            return l(message);
        }
        if (message.getCoalesceKey() != null) {
            Iterator<T> it = this.queue.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((QueuedMessage) next).getCoalesceKey(), message.getCoalesceKey()));
            QueuedMessage queuedMessage = (QueuedMessage) next;
            if (queuedMessage != null) {
                BridgeCancellation expiry = queuedMessage.getExpiry();
                if (expiry != null) {
                    expiry.cancel();
                }
                this.queue.remove(queuedMessage);
            }
        }
        if (this.queue.size() >= this.maxQueuedMessages) {
            return false;
        }
        this.queue.add(message);
        if (message.getRequestId() != null) {
            return true;
        }
        message.g(this.scheduler.schedule(timeoutMs, new Function0() { // from class: com.mathsolvenow.web.bridge.c
            public final Object invoke() {
                return BridgeRuntime.i(this.a, message);
            }
        }));
        return true;
    }

    public final boolean j(long generation) {
        return !this.disposed && generation == this.generation;
    }

    public final boolean l(QueuedMessage message) {
        if (!j(message.getGeneration())) {
            return false;
        }
        String requestId = message.getRequestId();
        if (requestId != null) {
            PendingRequest pendingRequest = this.pending.get(requestId);
            if (pendingRequest == null) {
                return false;
            }
            pendingRequest.e(true);
        }
        try {
            this.transport.invoke(message.getScript());
            return true;
        } catch (Exception unused) {
            String requestId2 = message.getRequestId();
            if (requestId2 == null) {
                return false;
            }
            e(requestId2, new BridgeResult.Failure("TRANSPORT_ERROR"));
            return false;
        }
    }

    public final void markBridgeReady(long generation) {
        if (j(generation)) {
            if (this.readiness == BridgeReadiness.NONE) {
                this.readiness = BridgeReadiness.BRIDGE;
            }
            g();
        }
    }

    public final void markPageReady(long generation) {
        if (!j(generation) || this.readiness == BridgeReadiness.NONE) {
            return;
        }
        this.readiness = BridgeReadiness.PAGE;
        g();
    }

    @Nullable
    public final String request(@NotNull Function1<? super String, String> script, @NotNull Function1<? super BridgeResult, Unit> callback, @NotNull BridgeReadiness requiredReadiness, long timeoutMs) {
        String str;
        Intrinsics.checkNotNullParameter(script, "script");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(requiredReadiness, "requiredReadiness");
        if (this.disposed) {
            str = "DISPOSED";
        } else if (timeoutMs <= 0) {
            str = "TIMEOUT";
        } else {
            str = this.pending.size() >= this.maxPendingRequests ? "QUEUE_FULL" : null;
        }
        if (str != null) {
            callback.invoke(new BridgeResult.Failure(str));
            return null;
        }
        long j = this.generation;
        long j2 = this.sequence + 1;
        this.sequence = j2;
        final String str2 = "native:" + j + ":" + j2;
        try {
            String str3 = (String) script.invoke(str2);
            PendingRequest pendingRequest = new PendingRequest(this.generation, callback, null, false, 12, null);
            this.pending.put(str2, pendingRequest);
            pendingRequest.f(this.scheduler.schedule(timeoutMs, new Function0() { // from class: com.mathsolvenow.web.bridge.b
                public final Object invoke() {
                    return BridgeRuntime.k(this.a, str2);
                }
            }));
            if (h(new QueuedMessage(this.generation, str3, requiredReadiness, null, str2, null, 32, null), timeoutMs)) {
                return str2;
            }
            e(str2, new BridgeResult.Failure("QUEUE_FULL"));
            return null;
        } catch (Exception unused) {
            callback.invoke(new BridgeResult.Failure("INVALID_REQUEST"));
            return null;
        }
    }

    public final boolean resolve(long generation, @NotNull String id, @Nullable String resultJson, @Nullable String errorCode) {
        PendingRequest pendingRequest;
        Intrinsics.checkNotNullParameter(id, "id");
        if (!j(generation) || (pendingRequest = this.pending.get(id)) == null || pendingRequest.getGeneration() != generation || !pendingRequest.getDispatched()) {
            return false;
        }
        e(id, errorCode == null ? new BridgeResult.Success(resultJson) : new BridgeResult.Failure(errorCode));
        return true;
    }

    public final boolean send(@NotNull String script, @NotNull BridgeReadiness requiredReadiness, @Nullable String coalesceKey, long timeoutMs, long generation) {
        Intrinsics.checkNotNullParameter(script, "script");
        Intrinsics.checkNotNullParameter(requiredReadiness, "requiredReadiness");
        if (!j(generation) || timeoutMs <= 0) {
            return false;
        }
        return h(new QueuedMessage(generation, script, requiredReadiness, coalesceKey, null, null, 48, null), timeoutMs);
    }

    /* JADX INFO: compiled from: BridgeRuntime.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\b\u0082\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u001dR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010#\u001a\u0004\b\u001b\u0010$\"\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/mathsolvenow/web/bridge/BridgeRuntime$PendingRequest;", "", "", "generation", "Lkotlin/Function1;", "Lcom/mathsolvenow/web/bridge/BridgeResult;", "", "callback", "Lcom/mathsolvenow/web/bridge/BridgeCancellation;", "timeout", "", "dispatched", "<init>", "(JLkotlin/jvm/functions/Function1;Lcom/mathsolvenow/web/bridge/BridgeCancellation;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "c", "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "Lcom/mathsolvenow/web/bridge/BridgeCancellation;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/mathsolvenow/web/bridge/BridgeCancellation;", "f", "(Lcom/mathsolvenow/web/bridge/BridgeCancellation;)V", "Z", "()Z", "e", "(Z)V", "web-bridge_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PendingRequest {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long generation;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function1<BridgeResult, Unit> callback;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public BridgeCancellation timeout;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public boolean dispatched;

        /* JADX WARN: Multi-variable type inference failed */
        public PendingRequest(long j, @NotNull Function1<? super BridgeResult, Unit> function1, @Nullable BridgeCancellation bridgeCancellation, boolean z) {
            Intrinsics.checkNotNullParameter(function1, "callback");
            this.generation = j;
            this.callback = function1;
            this.timeout = bridgeCancellation;
            this.dispatched = z;
        }

        @NotNull
        public final Function1<BridgeResult, Unit> a() {
            return this.callback;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getDispatched() {
            return this.dispatched;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getGeneration() {
            return this.generation;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final BridgeCancellation getTimeout() {
            return this.timeout;
        }

        public final void e(boolean z) {
            this.dispatched = z;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PendingRequest)) {
                return false;
            }
            PendingRequest pendingRequest = (PendingRequest) other;
            return this.generation == pendingRequest.generation && Intrinsics.areEqual(this.callback, pendingRequest.callback) && Intrinsics.areEqual(this.timeout, pendingRequest.timeout) && this.dispatched == pendingRequest.dispatched;
        }

        public final void f(@Nullable BridgeCancellation bridgeCancellation) {
            this.timeout = bridgeCancellation;
        }

        public int hashCode() {
            int iHashCode = ((Long.hashCode(this.generation) * 31) + this.callback.hashCode()) * 31;
            BridgeCancellation bridgeCancellation = this.timeout;
            return ((iHashCode + (bridgeCancellation == null ? 0 : bridgeCancellation.hashCode())) * 31) + Boolean.hashCode(this.dispatched);
        }

        @NotNull
        public String toString() {
            return "PendingRequest(generation=" + this.generation + ", callback=" + this.callback + ", timeout=" + this.timeout + ", dispatched=" + this.dispatched + ")";
        }

        public /* synthetic */ PendingRequest(long j, Function1 function1, BridgeCancellation bridgeCancellation, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, function1, (i & 4) != 0 ? null : bridgeCancellation, (i & 8) != 0 ? false : z);
        }
    }

    /* JADX INFO: compiled from: BridgeRuntime.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0082\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b\u0017\u0010\u000fR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b!\u0010\u000fR$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\"\u001a\u0004\b\u001b\u0010#\"\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/mathsolvenow/web/bridge/BridgeRuntime$QueuedMessage;", "", "", "generation", "", "script", "Lcom/mathsolvenow/web/bridge/BridgeReadiness;", "readiness", "coalesceKey", "requestId", "Lcom/mathsolvenow/web/bridge/BridgeCancellation;", "expiry", "<init>", "(JLjava/lang/String;Lcom/mathsolvenow/web/bridge/BridgeReadiness;Ljava/lang/String;Ljava/lang/String;Lcom/mathsolvenow/web/bridge/BridgeCancellation;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "c", "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "f", "Lcom/mathsolvenow/web/bridge/BridgeReadiness;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/mathsolvenow/web/bridge/BridgeReadiness;", "e", "Lcom/mathsolvenow/web/bridge/BridgeCancellation;", "()Lcom/mathsolvenow/web/bridge/BridgeCancellation;", "g", "(Lcom/mathsolvenow/web/bridge/BridgeCancellation;)V", "web-bridge_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class QueuedMessage {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long generation;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String script;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final BridgeReadiness readiness;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @Nullable
        public final String coalesceKey;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @Nullable
        public final String requestId;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        @Nullable
        public BridgeCancellation expiry;

        public QueuedMessage(long j, @NotNull String str, @NotNull BridgeReadiness bridgeReadiness, @Nullable String str2, @Nullable String str3, @Nullable BridgeCancellation bridgeCancellation) {
            Intrinsics.checkNotNullParameter(str, "script");
            Intrinsics.checkNotNullParameter(bridgeReadiness, "readiness");
            this.generation = j;
            this.script = str;
            this.readiness = bridgeReadiness;
            this.coalesceKey = str2;
            this.requestId = str3;
            this.expiry = bridgeCancellation;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCoalesceKey() {
            return this.coalesceKey;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final BridgeCancellation getExpiry() {
            return this.expiry;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getGeneration() {
            return this.generation;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final BridgeReadiness getReadiness() {
            return this.readiness;
        }

        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getRequestId() {
            return this.requestId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QueuedMessage)) {
                return false;
            }
            QueuedMessage queuedMessage = (QueuedMessage) other;
            return this.generation == queuedMessage.generation && Intrinsics.areEqual(this.script, queuedMessage.script) && this.readiness == queuedMessage.readiness && Intrinsics.areEqual(this.coalesceKey, queuedMessage.coalesceKey) && Intrinsics.areEqual(this.requestId, queuedMessage.requestId) && Intrinsics.areEqual(this.expiry, queuedMessage.expiry);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getScript() {
            return this.script;
        }

        public final void g(@Nullable BridgeCancellation bridgeCancellation) {
            this.expiry = bridgeCancellation;
        }

        public int hashCode() {
            int iHashCode = ((((Long.hashCode(this.generation) * 31) + this.script.hashCode()) * 31) + this.readiness.hashCode()) * 31;
            String str = this.coalesceKey;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.requestId;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            BridgeCancellation bridgeCancellation = this.expiry;
            return iHashCode3 + (bridgeCancellation != null ? bridgeCancellation.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "QueuedMessage(generation=" + this.generation + ", script=" + this.script + ", readiness=" + this.readiness + ", coalesceKey=" + this.coalesceKey + ", requestId=" + this.requestId + ", expiry=" + this.expiry + ")";
        }

        public /* synthetic */ QueuedMessage(long j, String str, BridgeReadiness bridgeReadiness, String str2, String str3, BridgeCancellation bridgeCancellation, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, str, bridgeReadiness, str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : bridgeCancellation);
        }
    }

    public /* synthetic */ BridgeRuntime(Function1 function1, BridgeScheduler bridgeScheduler, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, bridgeScheduler, (i3 & 4) != 0 ? 64 : i, (i3 & 8) != 0 ? 64 : i2);
    }
}
