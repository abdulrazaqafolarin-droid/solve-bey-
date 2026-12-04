package com.mathsolvenow.panda.data.model.bean;

import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FlashcardsResponse.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u0000 $*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001$BA\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00018\u0000\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0017\u001a\u00020\u0018J\t\u0010\u0019\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003JN\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00018\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\u00182\b\u0010!\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\"\u001a\u00020\u0004HÖ\u0001J\t\u0010#\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006%"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/FlashcardsResponse;", "T", "", "code", "", "message", "", DataSchemeDataSource.SCHEME_DATA, "timestamp", "pagination", "Lcom/mathsolvenow/panda/data/model/bean/FlashcardsPagination;", "<init>", "(ILjava/lang/String;Ljava/lang/Object;Ljava/lang/String;Lcom/mathsolvenow/panda/data/model/bean/FlashcardsPagination;)V", "getCode", "()I", "getMessage", "()Ljava/lang/String;", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getTimestamp", "getPagination", "()Lcom/mathsolvenow/panda/data/model/bean/FlashcardsPagination;", "isSuccess", "", "component1", "component2", "component3", "component4", "component5", "copy", "(ILjava/lang/String;Ljava/lang/Object;Ljava/lang/String;Lcom/mathsolvenow/panda/data/model/bean/FlashcardsPagination;)Lcom/mathsolvenow/panda/data/model/bean/FlashcardsResponse;", "equals", "other", "hashCode", "toString", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FlashcardsResponse<T> {
    public static final int SUCCESS_CODE = 0;
    private final int code;

    @Nullable
    private final T data;

    @Nullable
    private final String message;

    @Nullable
    private final FlashcardsPagination pagination;

    @Nullable
    private final String timestamp;

    public FlashcardsResponse() {
        this(0, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FlashcardsResponse copy$default(FlashcardsResponse flashcardsResponse, int i, String str, Object obj, String str2, FlashcardsPagination flashcardsPagination, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = flashcardsResponse.code;
        }
        if ((i2 & 2) != 0) {
            str = flashcardsResponse.message;
        }
        String str3 = str;
        if ((i2 & 4) != 0) {
            obj = flashcardsResponse.data;
        }
        Object obj3 = obj;
        if ((i2 & 8) != 0) {
            str2 = flashcardsResponse.timestamp;
        }
        String str4 = str2;
        if ((i2 & 16) != 0) {
            flashcardsPagination = flashcardsResponse.pagination;
        }
        return flashcardsResponse.copy(i, str3, obj3, str4, flashcardsPagination);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final T component3() {
        return this.data;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTimestamp() {
        return this.timestamp;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final FlashcardsPagination getPagination() {
        return this.pagination;
    }

    @NotNull
    public final FlashcardsResponse<T> copy(int code, @Nullable String message, @Nullable T data, @Nullable String timestamp, @Nullable FlashcardsPagination pagination) {
        return new FlashcardsResponse<>(code, message, data, timestamp, pagination);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlashcardsResponse)) {
            return false;
        }
        FlashcardsResponse flashcardsResponse = (FlashcardsResponse) other;
        return this.code == flashcardsResponse.code && Intrinsics.areEqual(this.message, flashcardsResponse.message) && Intrinsics.areEqual(this.data, flashcardsResponse.data) && Intrinsics.areEqual(this.timestamp, flashcardsResponse.timestamp) && Intrinsics.areEqual(this.pagination, flashcardsResponse.pagination);
    }

    public final int getCode() {
        return this.code;
    }

    @Nullable
    public final T getData() {
        return this.data;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final FlashcardsPagination getPagination() {
        return this.pagination;
    }

    @Nullable
    public final String getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.code) * 31;
        String str = this.message;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        T t = this.data;
        int iHashCode3 = (iHashCode2 + (t == null ? 0 : t.hashCode())) * 31;
        String str2 = this.timestamp;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        FlashcardsPagination flashcardsPagination = this.pagination;
        return iHashCode4 + (flashcardsPagination != null ? flashcardsPagination.hashCode() : 0);
    }

    public final boolean isSuccess() {
        return this.code == 0;
    }

    @NotNull
    public String toString() {
        return "FlashcardsResponse(code=" + this.code + ", message=" + this.message + ", data=" + this.data + ", timestamp=" + this.timestamp + ", pagination=" + this.pagination + ")";
    }

    public FlashcardsResponse(int i, @Nullable String str, @Nullable T t, @Nullable String str2, @Nullable FlashcardsPagination flashcardsPagination) {
        this.code = i;
        this.message = str;
        this.data = t;
        this.timestamp = str2;
        this.pagination = flashcardsPagination;
    }

    public /* synthetic */ FlashcardsResponse(int i, String str, Object obj, String str2, FlashcardsPagination flashcardsPagination, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? -1 : i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : obj, (i2 & 8) != 0 ? null : str2, (i2 & 16) == 0 ? flashcardsPagination : null);
    }
}
