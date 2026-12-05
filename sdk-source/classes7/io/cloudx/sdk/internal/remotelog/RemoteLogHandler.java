package io.cloudx.sdk.internal.remotelog;

import io.cloudx.sdk.CloudXLogLevel;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXLogHandler;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.telemetry.RemoteLogTelemetryTracker;
import io.cloudx.sdk.internal.util.ThreadUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: compiled from: RemoteLogHandler.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\fJ\r\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\fJ\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lio/cloudx/sdk/internal/remotelog/RemoteLogHandler;", "Lio/cloudx/sdk/internal/CXLogHandler;", "Lio/cloudx/sdk/internal/remotelog/RemoteLogConfig;", "config", "Lio/cloudx/sdk/internal/telemetry/RemoteLogTelemetryTracker;", "remoteLogTracker", "Lkotlinx/coroutines/CoroutineScope;", "scope", "<init>", "(Lio/cloudx/sdk/internal/remotelog/RemoteLogConfig;Lio/cloudx/sdk/internal/telemetry/RemoteLogTelemetryTracker;Lkotlinx/coroutines/CoroutineScope;)V", "", "onAdded", "()V", "Lio/cloudx/sdk/internal/CXLogger$LogEntry;", "entry", "log", "(Lio/cloudx/sdk/internal/CXLogger$LogEntry;)V", "onRemoved", "stop", "Lio/cloudx/sdk/CloudXLogLevel;", "", "b", "(Lio/cloudx/sdk/CloudXLogLevel;)Ljava/lang/String;", "", "a", "(Lio/cloudx/sdk/internal/CXLogger$LogEntry;)Z", "Lio/cloudx/sdk/internal/remotelog/RemoteLogConfig;", "Lio/cloudx/sdk/internal/telemetry/RemoteLogTelemetryTracker;", "c", "Lkotlinx/coroutines/CoroutineScope;", "Lio/cloudx/sdk/CloudXLogger;", "d", "Lio/cloudx/sdk/CloudXLogger;", "logger", "Ljava/util/concurrent/atomic/AtomicInteger;", "e", "Ljava/util/concurrent/atomic/AtomicInteger;", "entryCount", "Lkotlinx/coroutines/Job;", "f", "Lkotlinx/coroutines/Job;", "durationJob", "g", "Z", "stopped", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRemoteLogHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteLogHandler.kt\nio/cloudx/sdk/internal/remotelog/RemoteLogHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,116:1\n1761#2,3:117\n*S KotlinDebug\n*F\n+ 1 RemoteLogHandler.kt\nio/cloudx/sdk/internal/remotelog/RemoteLogHandler\n*L\n111#1:117,3\n*E\n"})
public final class RemoteLogHandler implements CXLogHandler {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final RemoteLogConfig config;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final RemoteLogTelemetryTracker remoteLogTracker;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AtomicInteger entryCount;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public volatile Job durationJob;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public volatile boolean stopped;

    /* JADX INFO: compiled from: RemoteLogHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CloudXLogLevel.values().length];
            try {
                iArr[CloudXLogLevel.VERBOSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CloudXLogLevel.DEBUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CloudXLogLevel.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CloudXLogLevel.WARN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CloudXLogLevel.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CloudXLogLevel.NONE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public RemoteLogHandler(@NotNull RemoteLogConfig config, @NotNull RemoteLogTelemetryTracker remoteLogTracker, @NotNull CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(remoteLogTracker, "remoteLogTracker");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.config = config;
        this.remoteLogTracker = remoteLogTracker;
        this.scope = scope;
        CloudXLogger cloudXLoggerForComponent = CXLogger.INSTANCE.forComponent("RemoteLogHandler");
        this.logger = cloudXLoggerForComponent;
        this.entryCount = new AtomicInteger(0);
        CloudXLogger.DefaultImpls.i$default(cloudXLoggerForComponent, "Created: minLevel=" + config.getMinLevel() + ", filters=" + config.getMessageFilters() + ", durationSeconds=" + config.getDurationSeconds() + ", maxEntries=" + config.getMaxEntries(), null, 2, null);
    }

    public final boolean a(CXLogger.LogEntry entry) {
        if (entry.getLevel() == CloudXLogLevel.NONE || entry.getLevel().getPriority() < this.config.getMinLevel().getPriority() || StringsKt.startsWith$default(entry.getMessage(), "[RemoteLogTelemetryTracker]", false, 2, (Object) null)) {
            return false;
        }
        if (this.config.getMessageFilters().isEmpty()) {
            return true;
        }
        List<String> messageFilters = this.config.getMessageFilters();
        if ((messageFilters instanceof Collection) && messageFilters.isEmpty()) {
            return false;
        }
        Iterator<T> it = messageFilters.iterator();
        while (it.hasNext()) {
            if (StringsKt.contains(entry.getMessage(), (String) it.next(), true)) {
                return true;
            }
        }
        return false;
    }

    public final String b(CloudXLogLevel cloudXLogLevel) {
        switch (WhenMappings.$EnumSwitchMapping$0[cloudXLogLevel.ordinal()]) {
            case 1:
            case 2:
            case 6:
                return "DEBUG";
            case 3:
                return "INFO";
            case 4:
                return "WARNING";
            case 5:
                return "ERROR";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // io.cloudx.sdk.internal.CXLogHandler
    public void log(@NotNull CXLogger.LogEntry entry) throws JSONException {
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (!this.stopped && a(entry)) {
            Integer maxEntries = this.config.getMaxEntries();
            if (maxEntries != null) {
                if (this.entryCount.incrementAndGet() > maxEntries.intValue()) {
                    this.stopped = true;
                    return;
                }
            }
            RemoteLogTelemetryTracker remoteLogTelemetryTracker = this.remoteLogTracker;
            String strB = b(entry.getLevel());
            String message = entry.getMessage();
            long timestamp = entry.getTimestamp();
            Throwable throwable = entry.getThrowable();
            remoteLogTelemetryTracker.trackLogEntry(strB, message, timestamp, throwable != null ? throwable.toString() : null);
        }
    }

    @Override // io.cloudx.sdk.internal.CXLogHandler
    public void onAdded() {
        this.remoteLogTracker.start();
        Long durationSeconds = this.config.getDurationSeconds();
        if (durationSeconds != null) {
            this.durationJob = BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new RemoteLogHandler$onAdded$1$1(durationSeconds.longValue(), this, null), 3, (Object) null);
        }
    }

    @Override // io.cloudx.sdk.internal.CXLogHandler
    public void onRemoved() {
        stop();
    }

    public final void stop() {
        this.stopped = true;
        Job job = this.durationJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.durationJob = null;
        this.remoteLogTracker.stop();
    }

    public /* synthetic */ RemoteLogHandler(RemoteLogConfig remoteLogConfig, RemoteLogTelemetryTracker remoteLogTelemetryTracker, CoroutineScope coroutineScope, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(remoteLogConfig, remoteLogTelemetryTracker, (i & 4) != 0 ? ThreadUtils.INSTANCE.createIOScope("RemoteLogHandler") : coroutineScope);
    }
}
