package com.mathsolvenow.libbaseimpl.network.response;

import com.mathsolvenow.libbase.network.BaseResponse;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ApiResponse.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0004H\u0016J\r\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000fJ\b\u0010\u0015\u001a\u00020\u0006H\u0016J\t\u0010\u0016\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\u000e\u0010\u0018\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u000fJ2\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0004HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006 "}, d2 = {"Lcom/mathsolvenow/libbaseimpl/network/response/ApiResponse;", "T", "Lcom/mathsolvenow/libbase/network/BaseResponse;", "statusCode", "", "message", "", DataSchemeDataSource.SCHEME_DATA, "<init>", "(ILjava/lang/String;Ljava/lang/Object;)V", "getStatusCode", "()I", "getMessage", "()Ljava/lang/String;", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "isSucces", "", "getResponseCode", "getResponseData", "getResponseMsg", "component1", "component2", "component3", "copy", "(ILjava/lang/String;Ljava/lang/Object;)Lcom/mathsolvenow/libbaseimpl/network/response/ApiResponse;", "equals", "other", "", "hashCode", "toString", "libbaseimpl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ApiResponse<T> extends BaseResponse<T> {
    private final T data;

    @NotNull
    private final String message;
    private final int statusCode;

    public ApiResponse(int i, @NotNull String str, T t) {
        Intrinsics.checkNotNullParameter(str, "message");
        this.statusCode = i;
        this.message = str;
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ApiResponse copy$default(ApiResponse apiResponse, int i, String str, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = apiResponse.statusCode;
        }
        if ((i2 & 2) != 0) {
            str = apiResponse.message;
        }
        if ((i2 & 4) != 0) {
            obj = apiResponse.data;
        }
        return apiResponse.copy(i, str, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatusCode() {
        return this.statusCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final T component3() {
        return this.data;
    }

    @NotNull
    public final ApiResponse<T> copy(int statusCode, @NotNull String message, T data) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new ApiResponse<>(statusCode, message, data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiResponse)) {
            return false;
        }
        ApiResponse apiResponse = (ApiResponse) other;
        return this.statusCode == apiResponse.statusCode && Intrinsics.areEqual(this.message, apiResponse.message) && Intrinsics.areEqual(this.data, apiResponse.data);
    }

    public final T getData() {
        return this.data;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @Override // com.mathsolvenow.libbase.network.BaseResponse
    public int getResponseCode() {
        return this.statusCode;
    }

    @Override // com.mathsolvenow.libbase.network.BaseResponse
    public T getResponseData() {
        return this.data;
    }

    @Override // com.mathsolvenow.libbase.network.BaseResponse
    @NotNull
    public String getResponseMsg() {
        return this.message;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.statusCode) * 31) + this.message.hashCode()) * 31;
        T t = this.data;
        return iHashCode + (t == null ? 0 : t.hashCode());
    }

    @Override // com.mathsolvenow.libbase.network.BaseResponse
    public boolean isSucces() {
        return this.statusCode == 200;
    }

    @NotNull
    public String toString() {
        return "ApiResponse(statusCode=" + this.statusCode + ", message=" + this.message + ", data=" + this.data + ")";
    }
}
