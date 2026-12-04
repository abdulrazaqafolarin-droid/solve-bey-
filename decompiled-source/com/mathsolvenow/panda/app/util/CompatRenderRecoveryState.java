package com.mathsolvenow.panda.app.util;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CompatRenderRecoveryState.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001aR\u0018\u0010!\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001a¨\u0006$"}, d2 = {"Lcom/mathsolvenow/panda/app/util/CompatRenderRecoveryState;", "", "", "maxAutoRebuildCount", "<init>", "(I)V", "", "content", "", "monitorDispatch", "", "setPendingInit", "(Ljava/lang/String;Z)V", "setPendingUpdate", "Lcom/mathsolvenow/panda/app/util/CompatRenderRecoveryState$Payload;", "consumePendingInit", "()Lcom/mathsolvenow/panda/app/util/CompatRenderRecoveryState$Payload;", "consumePendingUpdate", "hasPendingReplayPayload", "()Z", "prepareReplayAfterRendererGone", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "rebuildCount", "c", "Lcom/mathsolvenow/panda/app/util/CompatRenderRecoveryState$Payload;", "pendingInit", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "pendingUpdate", "e", "lastDispatchedInit", "f", "lastDispatchedUpdate", "Companion", "Payload", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CompatRenderRecoveryState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int maxAutoRebuildCount;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int rebuildCount;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Payload pendingInit;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public Payload pendingUpdate;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Payload lastDispatchedInit;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public Payload lastDispatchedUpdate;

    /* JADX INFO: compiled from: CompatRenderRecoveryState.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/mathsolvenow/panda/app/util/CompatRenderRecoveryState$Payload;", "", "", "content", "", "monitorDispatch", "<init>", "(Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "copy", "(Ljava/lang/String;Z)Lcom/mathsolvenow/panda/app/util/CompatRenderRecoveryState$Payload;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getContent", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "getMonitorDispatch", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Payload {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String content;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean monitorDispatch;

        public Payload(@NotNull String str, boolean z) {
            Intrinsics.checkNotNullParameter(str, "content");
            this.content = str;
            this.monitorDispatch = z;
        }

        public static /* synthetic */ Payload copy$default(Payload payload, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = payload.content;
            }
            if ((i & 2) != 0) {
                z = payload.monitorDispatch;
            }
            return payload.copy(str, z);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getMonitorDispatch() {
            return this.monitorDispatch;
        }

        @NotNull
        public final Payload copy(@NotNull String content, boolean monitorDispatch) {
            Intrinsics.checkNotNullParameter(content, "content");
            return new Payload(content, monitorDispatch);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Payload)) {
                return false;
            }
            Payload payload = (Payload) other;
            return Intrinsics.areEqual(this.content, payload.content) && this.monitorDispatch == payload.monitorDispatch;
        }

        @NotNull
        public final String getContent() {
            return this.content;
        }

        public final boolean getMonitorDispatch() {
            return this.monitorDispatch;
        }

        public int hashCode() {
            return (this.content.hashCode() * 31) + Boolean.hashCode(this.monitorDispatch);
        }

        @NotNull
        public String toString() {
            return "Payload(content=" + this.content + ", monitorDispatch=" + this.monitorDispatch + ")";
        }
    }

    public CompatRenderRecoveryState() {
        this(0, 1, null);
    }

    @Nullable
    public final Payload consumePendingInit() {
        Payload payload = this.pendingInit;
        if (payload == null) {
            return null;
        }
        this.pendingInit = null;
        this.lastDispatchedInit = payload;
        return payload;
    }

    @Nullable
    public final Payload consumePendingUpdate() {
        Payload payload = this.pendingUpdate;
        if (payload == null) {
            return null;
        }
        this.pendingUpdate = null;
        this.lastDispatchedUpdate = payload;
        return payload;
    }

    public final boolean hasPendingReplayPayload() {
        return (this.pendingInit == null && this.pendingUpdate == null) ? false : true;
    }

    public final boolean prepareReplayAfterRendererGone() {
        int i = this.rebuildCount;
        if (i >= this.maxAutoRebuildCount) {
            this.pendingInit = null;
            this.pendingUpdate = null;
            return false;
        }
        this.rebuildCount = i + 1;
        Payload payload = this.pendingInit;
        if (payload == null) {
            payload = this.lastDispatchedInit;
        }
        this.pendingInit = payload;
        Payload payload2 = this.pendingUpdate;
        if (payload2 == null) {
            payload2 = this.lastDispatchedUpdate;
        }
        this.pendingUpdate = payload2;
        return true;
    }

    public final void setPendingInit(@NotNull String content, boolean monitorDispatch) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.pendingInit = new Payload(content, monitorDispatch);
    }

    public final void setPendingUpdate(@NotNull String content, boolean monitorDispatch) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.pendingUpdate = new Payload(content, monitorDispatch);
    }

    public CompatRenderRecoveryState(int i) {
        this.maxAutoRebuildCount = i;
    }

    public /* synthetic */ CompatRenderRecoveryState(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 3 : i);
    }
}
