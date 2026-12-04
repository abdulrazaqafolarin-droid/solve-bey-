package com.mathsolvenow.libbaseimpl.state;

import androidx.lifecycle.MutableLiveData;
import com.mathsolvenow.libbase.network.AppException;
import com.mathsolvenow.libbase.network.BaseResponse;
import com.mathsolvenow.libbase.network.ExceptionHandle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ResultState.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\u001a*\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0006\u001a)\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u0002H\u0002¢\u0006\u0002\u0010\u0007\u001a$\u0010\b\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00040\u00032\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"paresResult", "", "T", "Landroidx/lifecycle/MutableLiveData;", "Lcom/mathsolvenow/libbaseimpl/state/ResultState;", "result", "Lcom/mathsolvenow/libbase/network/BaseResponse;", "(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V", "paresException", "e", "", "libbaseimpl_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ResultStateKt {
    public static final <T> void paresException(@NotNull MutableLiveData<ResultState<T>> mutableLiveData, @NotNull Throwable th) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        Intrinsics.checkNotNullParameter(th, "e");
        mutableLiveData.setValue(ResultState.INSTANCE.onError(ExceptionHandle.INSTANCE.handleException(th)));
    }

    public static final <T> void paresResult(@NotNull MutableLiveData<ResultState<T>> mutableLiveData, @NotNull BaseResponse<T> baseResponse) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        Intrinsics.checkNotNullParameter(baseResponse, "result");
        mutableLiveData.setValue(baseResponse.isSucces() ? ResultState.INSTANCE.onSuccess(baseResponse.getResponseData()) : ResultState.INSTANCE.onError(new AppException(baseResponse.getResponseCode(), baseResponse.getResponseMsg(), null, null, 12, null)));
    }

    public static final <T> void paresResult(@NotNull MutableLiveData<ResultState<T>> mutableLiveData, T t) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        mutableLiveData.setValue(ResultState.INSTANCE.onSuccess(t));
    }
}
