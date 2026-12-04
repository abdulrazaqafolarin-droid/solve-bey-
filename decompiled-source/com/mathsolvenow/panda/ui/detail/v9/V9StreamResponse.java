package com.mathsolvenow.panda.ui.detail.v9;

import androidx.annotation.Keep;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveDetailV9Event.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\rJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/V9StreamResponse;", "", "statusCode", "", DataSchemeDataSource.SCHEME_DATA, "Lcom/mathsolvenow/panda/ui/detail/v9/V9StreamData;", "<init>", "(ILcom/mathsolvenow/panda/ui/detail/v9/V9StreamData;)V", "getStatusCode", "()I", "getData", "()Lcom/mathsolvenow/panda/ui/detail/v9/V9StreamData;", "isSuccess", "", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class V9StreamResponse {

    @Nullable
    private final V9StreamData data;
    private final int statusCode;

    public V9StreamResponse(int i, @Nullable V9StreamData v9StreamData) {
        this.statusCode = i;
        this.data = v9StreamData;
    }

    public static /* synthetic */ V9StreamResponse copy$default(V9StreamResponse v9StreamResponse, int i, V9StreamData v9StreamData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = v9StreamResponse.statusCode;
        }
        if ((i2 & 2) != 0) {
            v9StreamData = v9StreamResponse.data;
        }
        return v9StreamResponse.copy(i, v9StreamData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatusCode() {
        return this.statusCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final V9StreamData getData() {
        return this.data;
    }

    @NotNull
    public final V9StreamResponse copy(int statusCode, @Nullable V9StreamData data) {
        return new V9StreamResponse(statusCode, data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V9StreamResponse)) {
            return false;
        }
        V9StreamResponse v9StreamResponse = (V9StreamResponse) other;
        return this.statusCode == v9StreamResponse.statusCode && Intrinsics.areEqual(this.data, v9StreamResponse.data);
    }

    @Nullable
    public final V9StreamData getData() {
        return this.data;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.statusCode) * 31;
        V9StreamData v9StreamData = this.data;
        return iHashCode + (v9StreamData == null ? 0 : v9StreamData.hashCode());
    }

    public final boolean isSuccess() {
        return this.statusCode == 200;
    }

    @NotNull
    public String toString() {
        return "V9StreamResponse(statusCode=" + this.statusCode + ", data=" + this.data + ")";
    }
}
