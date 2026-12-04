package com.mathsolvenow.panda.ui.detail;

import androidx.annotation.Keep;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveDetailEvent.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\rJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/StreamResponseDataV2;", "", "statusCode", "", DataSchemeDataSource.SCHEME_DATA, "Lcom/mathsolvenow/panda/ui/detail/StreamDataInfoV2;", "<init>", "(ILcom/mathsolvenow/panda/ui/detail/StreamDataInfoV2;)V", "getStatusCode", "()I", "getData", "()Lcom/mathsolvenow/panda/ui/detail/StreamDataInfoV2;", "isSuccess", "", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StreamResponseDataV2 {

    @NotNull
    private final StreamDataInfoV2 data;
    private final int statusCode;

    public StreamResponseDataV2(int i, @NotNull StreamDataInfoV2 streamDataInfoV2) {
        Intrinsics.checkNotNullParameter(streamDataInfoV2, DataSchemeDataSource.SCHEME_DATA);
        this.statusCode = i;
        this.data = streamDataInfoV2;
    }

    public static /* synthetic */ StreamResponseDataV2 copy$default(StreamResponseDataV2 streamResponseDataV2, int i, StreamDataInfoV2 streamDataInfoV2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = streamResponseDataV2.statusCode;
        }
        if ((i2 & 2) != 0) {
            streamDataInfoV2 = streamResponseDataV2.data;
        }
        return streamResponseDataV2.copy(i, streamDataInfoV2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatusCode() {
        return this.statusCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StreamDataInfoV2 getData() {
        return this.data;
    }

    @NotNull
    public final StreamResponseDataV2 copy(int statusCode, @NotNull StreamDataInfoV2 data) {
        Intrinsics.checkNotNullParameter(data, DataSchemeDataSource.SCHEME_DATA);
        return new StreamResponseDataV2(statusCode, data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StreamResponseDataV2)) {
            return false;
        }
        StreamResponseDataV2 streamResponseDataV2 = (StreamResponseDataV2) other;
        return this.statusCode == streamResponseDataV2.statusCode && Intrinsics.areEqual(this.data, streamResponseDataV2.data);
    }

    @NotNull
    public final StreamDataInfoV2 getData() {
        return this.data;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public int hashCode() {
        return (Integer.hashCode(this.statusCode) * 31) + this.data.hashCode();
    }

    public final boolean isSuccess() {
        return this.statusCode == 200;
    }

    @NotNull
    public String toString() {
        return "StreamResponseDataV2(statusCode=" + this.statusCode + ", data=" + this.data + ")";
    }
}
