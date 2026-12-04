package com.mathsolvenow.panda.app.auth;

import com.mbridge.msdk.mbbid.out.BidResponsed;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IAuthCallback.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&J/\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&¢\u0006\u0002\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\u000f"}, d2 = {"Lcom/mathsolvenow/panda/app/auth/IAuthCallback;", "", "onSuccess", "", "startTime", "", "authType", "", BidResponsed.KEY_TOKEN, "onFailed", "errorMsg", "errorCode", "", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "onCancel", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IAuthCallback {
    void onCancel(long startTime, @NotNull String authType);

    void onFailed(long startTime, @NotNull String authType, @NotNull String errorMsg, @Nullable Integer errorCode);

    void onSuccess(long startTime, @NotNull String authType, @NotNull String token);
}
