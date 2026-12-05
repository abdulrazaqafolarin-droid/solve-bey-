package io.cloudx.sdk.internal;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.cloudx.sdk.CloudXLogLevel;
import io.cloudx.sdk.CloudXLogger;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CXLogger.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u00010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0003J+\u0010\u0016\u001a\u00020\u000e2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u0018\u001a\u00020\u000e2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0018\u0010\u0017J+\u0010\u0019\u001a\u00020\u000e2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0019\u0010\u0017J+\u0010\u001a\u001a\u00020\u000e2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u001a\u0010\u0017J+\u0010\u001b\u001a\u00020\u000e2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u001b\u0010\u0017J3\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b \u0010!R\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010#R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020&0*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u00061"}, d2 = {"Lio/cloudx/sdk/internal/CXLogger;", "", "<init>", "()V", "", "component", "Lio/cloudx/sdk/CloudXLogger;", "forComponent", "(Ljava/lang/String;)Lio/cloudx/sdk/CloudXLogger;", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "forAdUnit", "(Ljava/lang/String;Ljava/lang/String;)Lio/cloudx/sdk/CloudXLogger;", "Lio/cloudx/sdk/internal/CXLogHandler;", "handler", "", "addHandler", "(Lio/cloudx/sdk/internal/CXLogHandler;)V", "removeHandler", "resetHandlers", "message", "", "throwable", "v", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "d", "i", "w", "e", "Lio/cloudx/sdk/CloudXLogLevel;", "level", "a", "(Lio/cloudx/sdk/CloudXLogLevel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "DEFAULT_COMPONENT", "Ljava/lang/String;", "", "Ljava/util/List;", "handlers", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lio/cloudx/sdk/internal/CXLogger$LogEntry;", "b", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "_logFlow", "Lkotlinx/coroutines/flow/SharedFlow;", "c", "Lkotlinx/coroutines/flow/SharedFlow;", "getLogFlow", "()Lkotlinx/coroutines/flow/SharedFlow;", "logFlow", "LogEntry", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCXLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CXLogger.kt\nio/cloudx/sdk/internal/CXLogger\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,144:1\n1869#2,2:145\n*S KotlinDebug\n*F\n+ 1 CXLogger.kt\nio/cloudx/sdk/internal/CXLogger\n*L\n64#1:145,2\n*E\n"})
public final class CXLogger {

    @NotNull
    public static final String DEFAULT_COMPONENT = "SDK";

    @NotNull
    public static final CXLogger INSTANCE = new CXLogger();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static volatile List<? extends CXLogHandler> handlers = CollectionsKt.listOf(LogcatHandler.INSTANCE);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final MutableSharedFlow<LogEntry> _logFlow;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final SharedFlow<LogEntry> logFlow;

    static {
        MutableSharedFlow<LogEntry> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 64, BufferOverflow.DROP_OLDEST, 1, (Object) null);
        _logFlow = mutableSharedFlowMutableSharedFlow$default;
        logFlow = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
    }

    public static /* synthetic */ void d$default(CXLogger cXLogger, String str, String str2, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            str = DEFAULT_COMPONENT;
        }
        if ((i & 4) != 0) {
            th = null;
        }
        cXLogger.d(str, str2, th);
    }

    public static /* synthetic */ void e$default(CXLogger cXLogger, String str, String str2, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            str = DEFAULT_COMPONENT;
        }
        if ((i & 4) != 0) {
            th = null;
        }
        cXLogger.e(str, str2, th);
    }

    public static /* synthetic */ void i$default(CXLogger cXLogger, String str, String str2, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            str = DEFAULT_COMPONENT;
        }
        if ((i & 4) != 0) {
            th = null;
        }
        cXLogger.i(str, str2, th);
    }

    public static /* synthetic */ void v$default(CXLogger cXLogger, String str, String str2, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            str = DEFAULT_COMPONENT;
        }
        if ((i & 4) != 0) {
            th = null;
        }
        cXLogger.v(str, str2, th);
    }

    public static /* synthetic */ void w$default(CXLogger cXLogger, String str, String str2, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            str = DEFAULT_COMPONENT;
        }
        if ((i & 4) != 0) {
            th = null;
        }
        cXLogger.w(str, str2, th);
    }

    public final void a(CloudXLogLevel level, String component, String message, Throwable throwable) {
        LogEntry logEntry = new LogEntry(level, "CloudX", '[' + component + "] " + message, throwable, System.currentTimeMillis());
        _logFlow.tryEmit(logEntry);
        Iterator<? extends CXLogHandler> it = handlers.iterator();
        while (it.hasNext()) {
            it.next().log(logEntry);
        }
    }

    public final void addHandler(@NotNull CXLogHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        handlers = CollectionsKt.plus((Collection<? extends CXLogHandler>) handlers, handler);
        handler.onAdded();
    }

    public final void d(@NotNull String component, @NotNull String message, @Nullable Throwable throwable) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(message, "message");
        a(CloudXLogLevel.DEBUG, component, message, throwable);
    }

    public final void e(@NotNull String component, @NotNull String message, @Nullable Throwable throwable) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(message, "message");
        a(CloudXLogLevel.ERROR, component, message, throwable);
    }

    @NotNull
    public final CloudXLogger forAdUnit(@NotNull String component, @NotNull String adUnitId) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        return new ScopedLogger(component, adUnitId);
    }

    @NotNull
    public final CloudXLogger forComponent(@NotNull String component) {
        Intrinsics.checkNotNullParameter(component, "component");
        return new ScopedLogger(component, null, 2, null);
    }

    @NotNull
    public final SharedFlow<LogEntry> getLogFlow() {
        return logFlow;
    }

    public final void i(@NotNull String component, @NotNull String message, @Nullable Throwable throwable) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(message, "message");
        a(CloudXLogLevel.INFO, component, message, throwable);
    }

    public final void removeHandler(@NotNull CXLogHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        List<? extends CXLogHandler> list = handlers;
        handlers = CollectionsKt.minus(list, handler);
        if (list.contains(handler)) {
            handler.onRemoved();
        }
    }

    public final void resetHandlers() {
        List<? extends CXLogHandler> list = handlers;
        handlers = CollectionsKt.listOf(LogcatHandler.INSTANCE);
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((CXLogHandler) it.next()).onRemoved();
        }
    }

    public final void v(@NotNull String component, @NotNull String message, @Nullable Throwable throwable) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(message, "message");
        a(CloudXLogLevel.VERBOSE, component, message, throwable);
    }

    public final void w(@NotNull String component, @NotNull String message, @Nullable Throwable throwable) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(message, "message");
        a(CloudXLogLevel.WARN, component, message, throwable);
    }

    /* JADX INFO: compiled from: CXLogger.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JD\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0010J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b'\u0010\u0010R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u0013R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u0015¨\u0006."}, d2 = {"Lio/cloudx/sdk/internal/CXLogger$LogEntry;", "", "Lio/cloudx/sdk/CloudXLogLevel;", "level", "", "tag", "message", "", "throwable", "", "timestamp", "<init>", "(Lio/cloudx/sdk/CloudXLogLevel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;J)V", "component1", "()Lio/cloudx/sdk/CloudXLogLevel;", "component2", "()Ljava/lang/String;", "component3", "component4", "()Ljava/lang/Throwable;", "component5", "()J", "copy", "(Lio/cloudx/sdk/CloudXLogLevel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;J)Lio/cloudx/sdk/internal/CXLogger$LogEntry;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/cloudx/sdk/CloudXLogLevel;", "getLevel", "b", "Ljava/lang/String;", "getTag", "c", "getMessage", "d", "Ljava/lang/Throwable;", "getThrowable", "e", "J", "getTimestamp", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class LogEntry {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CloudXLogLevel level;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String tag;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String message;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @Nullable
        public final Throwable throwable;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final long timestamp;

        public LogEntry(@NotNull CloudXLogLevel level, @NotNull String tag, @NotNull String message, @Nullable Throwable th, long j) {
            Intrinsics.checkNotNullParameter(level, "level");
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            this.level = level;
            this.tag = tag;
            this.message = message;
            this.throwable = th;
            this.timestamp = j;
        }

        public static /* synthetic */ LogEntry copy$default(LogEntry logEntry, CloudXLogLevel cloudXLogLevel, String str, String str2, Throwable th, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                cloudXLogLevel = logEntry.level;
            }
            if ((i & 2) != 0) {
                str = logEntry.tag;
            }
            String str3 = str;
            if ((i & 4) != 0) {
                str2 = logEntry.message;
            }
            String str4 = str2;
            if ((i & 8) != 0) {
                th = logEntry.throwable;
            }
            Throwable th2 = th;
            if ((i & 16) != 0) {
                j = logEntry.timestamp;
            }
            return logEntry.copy(cloudXLogLevel, str3, str4, th2, j);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CloudXLogLevel getLevel() {
            return this.level;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getTimestamp() {
            return this.timestamp;
        }

        @NotNull
        public final LogEntry copy(@NotNull CloudXLogLevel level, @NotNull String tag, @NotNull String message, @Nullable Throwable throwable, long timestamp) {
            Intrinsics.checkNotNullParameter(level, "level");
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            return new LogEntry(level, tag, message, throwable, timestamp);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LogEntry)) {
                return false;
            }
            LogEntry logEntry = (LogEntry) other;
            return this.level == logEntry.level && Intrinsics.areEqual(this.tag, logEntry.tag) && Intrinsics.areEqual(this.message, logEntry.message) && Intrinsics.areEqual(this.throwable, logEntry.throwable) && this.timestamp == logEntry.timestamp;
        }

        @NotNull
        public final CloudXLogLevel getLevel() {
            return this.level;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final String getTag() {
            return this.tag;
        }

        @Nullable
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        public int hashCode() {
            int iHashCode = ((((this.level.hashCode() * 31) + this.tag.hashCode()) * 31) + this.message.hashCode()) * 31;
            Throwable th = this.throwable;
            return ((iHashCode + (th == null ? 0 : th.hashCode())) * 31) + Long.hashCode(this.timestamp);
        }

        @NotNull
        public String toString() {
            return "LogEntry(level=" + this.level + ", tag=" + this.tag + ", message=" + this.message + ", throwable=" + this.throwable + ", timestamp=" + this.timestamp + ')';
        }

        public /* synthetic */ LogEntry(CloudXLogLevel cloudXLogLevel, String str, String str2, Throwable th, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(cloudXLogLevel, str, str2, (i & 8) != 0 ? null : th, j);
        }
    }
}
