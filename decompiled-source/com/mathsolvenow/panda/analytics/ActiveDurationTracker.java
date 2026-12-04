package com.mathsolvenow.panda.analytics;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ActiveDurationTracker.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\b\u0005*\u0001$\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001'B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u0018R \u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00130\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001eR\u0014\u0010!\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010 R\u0016\u0010#\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\"R\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010%¨\u0006("}, d2 = {"Lcom/mathsolvenow/panda/analytics/ActiveDurationTracker;", "", "<init>", "()V", "", "key", "", "start", "(Ljava/lang/String;)V", "", "stop", "(Ljava/lang/String;)J", "activeDurationMs", "cancel", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "c", "a", "Lcom/mathsolvenow/panda/analytics/ActiveDurationTracker$TrackerState;", "state", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/mathsolvenow/panda/analytics/ActiveDurationTracker$TrackerState;)J", "f", "(Lcom/mathsolvenow/panda/analytics/ActiveDurationTracker$TrackerState;)V", "i", "e", "h", "g", "", "Ljava/util/Map;", "trackers", "Ljava/lang/Object;", "lock", "Z", "isProcessObserverRegistered", "com/mathsolvenow/panda/analytics/ActiveDurationTracker$processObserver$1", "Lcom/mathsolvenow/panda/analytics/ActiveDurationTracker$processObserver$1;", "processObserver", "TrackerState", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nActiveDurationTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActiveDurationTracker.kt\ncom/mathsolvenow/panda/analytics/ActiveDurationTracker\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,146:1\n384#2,7:147\n1869#3,2:154\n1869#3,2:156\n*S KotlinDebug\n*F\n+ 1 ActiveDurationTracker.kt\ncom/mathsolvenow/panda/analytics/ActiveDurationTracker\n*L\n48#1:147,7\n130#1:154,2\n136#1:156,2\n*E\n"})
public final class ActiveDurationTracker {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static boolean isProcessObserverRegistered;

    @NotNull
    public static final ActiveDurationTracker INSTANCE = new ActiveDurationTracker();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Map<String, TrackerState> trackers = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Object lock = new Object();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final ActiveDurationTracker$processObserver$1 processObserver = new DefaultLifecycleObserver() { // from class: com.mathsolvenow.panda.analytics.ActiveDurationTracker$processObserver$1
        public void onStart(LifecycleOwner owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            ActiveDurationTracker.INSTANCE.h();
        }

        public void onStop(LifecycleOwner owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            ActiveDurationTracker.INSTANCE.e();
        }
    };

    /* JADX INFO: compiled from: ActiveDurationTracker.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/mathsolvenow/panda/analytics/ActiveDurationTracker$TrackerState;", "", "", "accumulatedMs", "runningSinceMs", "", "isTracking", "<init>", "(JLjava/lang/Long;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(J)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Long;", "()Ljava/lang/Long;", "e", "(Ljava/lang/Long;)V", "c", "Z", "()Z", "f", "(Z)V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TrackerState {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public long accumulatedMs;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public Long runningSinceMs;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public boolean isTracking;

        public TrackerState() {
            this(0L, null, false, 7, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getAccumulatedMs() {
            return this.accumulatedMs;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final Long getRunningSinceMs() {
            return this.runningSinceMs;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getIsTracking() {
            return this.isTracking;
        }

        public final void d(long j) {
            this.accumulatedMs = j;
        }

        public final void e(@Nullable Long l) {
            this.runningSinceMs = l;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackerState)) {
                return false;
            }
            TrackerState trackerState = (TrackerState) other;
            return this.accumulatedMs == trackerState.accumulatedMs && Intrinsics.areEqual(this.runningSinceMs, trackerState.runningSinceMs) && this.isTracking == trackerState.isTracking;
        }

        public final void f(boolean z) {
            this.isTracking = z;
        }

        public int hashCode() {
            int iHashCode = Long.hashCode(this.accumulatedMs) * 31;
            Long l = this.runningSinceMs;
            return ((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + Boolean.hashCode(this.isTracking);
        }

        @NotNull
        public String toString() {
            return "TrackerState(accumulatedMs=" + this.accumulatedMs + ", runningSinceMs=" + this.runningSinceMs + ", isTracking=" + this.isTracking + ")";
        }

        public TrackerState(long j, @Nullable Long l, boolean z) {
            this.accumulatedMs = j;
            this.runningSinceMs = l;
            this.isTracking = z;
        }

        public /* synthetic */ TrackerState(long j, Long l, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? null : l, (i & 4) != 0 ? false : z);
        }
    }

    public final void a() {
        if (trackers.isEmpty() && isProcessObserverRegistered) {
            ProcessLifecycleOwner.Companion.get().getLifecycle().removeObserver(processObserver);
            isProcessObserverRegistered = false;
        }
    }

    public final long activeDurationMs(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (StringsKt.isBlank(key)) {
            return 0L;
        }
        synchronized (lock) {
            TrackerState trackerState = trackers.get(key);
            if (trackerState == null) {
                return 0L;
            }
            return INSTANCE.b(trackerState);
        }
    }

    public final long b(TrackerState state) {
        long accumulatedMs = state.getAccumulatedMs();
        Long runningSinceMs = state.getRunningSinceMs();
        if (runningSinceMs == null) {
            return accumulatedMs;
        }
        return accumulatedMs + RangesKt.coerceAtLeast(System.currentTimeMillis() - runningSinceMs.longValue(), 0L);
    }

    public final void c() {
        if (isProcessObserverRegistered) {
            return;
        }
        ProcessLifecycleOwner.Companion.get().getLifecycle().addObserver(processObserver);
        isProcessObserverRegistered = true;
    }

    public final void cancel(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (StringsKt.isBlank(key)) {
            return;
        }
        synchronized (lock) {
            if (trackers.remove(key) == null) {
                return;
            }
            INSTANCE.a();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final boolean d() {
        return ProcessLifecycleOwner.Companion.get().getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED);
    }

    public final void e() {
        synchronized (lock) {
            try {
                Iterator<T> it = trackers.values().iterator();
                while (it.hasNext()) {
                    INSTANCE.f((TrackerState) it.next());
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(TrackerState state) {
        Long runningSinceMs = state.getRunningSinceMs();
        if (runningSinceMs != null) {
            state.d(state.getAccumulatedMs() + RangesKt.coerceAtLeast(System.currentTimeMillis() - runningSinceMs.longValue(), 0L));
            state.e(null);
        }
    }

    public final void g(TrackerState state) {
        state.f(false);
        state.d(0L);
        state.e(null);
    }

    public final void h() {
        synchronized (lock) {
            try {
                Iterator<T> it = trackers.values().iterator();
                while (it.hasNext()) {
                    INSTANCE.i((TrackerState) it.next());
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(TrackerState state) {
        if (state.getIsTracking() && state.getRunningSinceMs() == null && d()) {
            state.e(Long.valueOf(System.currentTimeMillis()));
        }
    }

    public final void start(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (StringsKt.isBlank(key)) {
            return;
        }
        synchronized (lock) {
            try {
                Map<String, TrackerState> map = trackers;
                TrackerState trackerState = map.get(key);
                if (trackerState == null) {
                    trackerState = new TrackerState(0L, null, false, 7, null);
                    map.put(key, trackerState);
                }
                TrackerState trackerState2 = trackerState;
                if (trackerState2.getIsTracking()) {
                    return;
                }
                trackerState2.f(true);
                ActiveDurationTracker activeDurationTracker = INSTANCE;
                activeDurationTracker.c();
                if (activeDurationTracker.d()) {
                    activeDurationTracker.i(trackerState2);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final long stop(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (StringsKt.isBlank(key)) {
            return 0L;
        }
        synchronized (lock) {
            TrackerState trackerStateRemove = trackers.remove(key);
            if (trackerStateRemove == null) {
                return 0L;
            }
            ActiveDurationTracker activeDurationTracker = INSTANCE;
            long jB = activeDurationTracker.b(trackerStateRemove);
            activeDurationTracker.g(trackerStateRemove);
            activeDurationTracker.a();
            return jB;
        }
    }
}
