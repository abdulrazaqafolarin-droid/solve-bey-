package com.mathsolvenow.libbase.network;

import com.google.gson.JsonParseException;
import com.google.gson.stream.MalformedJsonException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.text.ParseException;
import javax.net.ssl.SSLException;
import kotlin.Metadata;
import org.apache.http.conn.ConnectTimeoutException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import retrofit2.HttpException;

/* JADX INFO: compiled from: ExceptionHandle.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/libbase/network/ExceptionHandle;", "", "<init>", "()V", "handleException", "Lcom/mathsolvenow/libbase/network/AppException;", "e", "", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExceptionHandle {

    @NotNull
    public static final ExceptionHandle INSTANCE = new ExceptionHandle();

    private ExceptionHandle() {
    }

    @NotNull
    public final AppException handleException(@Nullable Throwable e) {
        if (e == null) {
            return new AppException(Error.UNKNOWN, e);
        }
        if (e instanceof HttpException) {
            return new AppException(Error.NETWORK_ERROR, e);
        }
        if ((e instanceof JsonParseException) || (e instanceof JSONException) || (e instanceof ParseException) || (e instanceof MalformedJsonException)) {
            return new AppException(Error.PARSE_ERROR, e);
        }
        if (e instanceof ConnectException) {
            return new AppException(Error.NETWORK_ERROR, e);
        }
        if (e instanceof SSLException) {
            return new AppException(Error.SSL_ERROR, e);
        }
        if (e instanceof ConnectTimeoutException) {
            return new AppException(Error.TIMEOUT_ERROR, e);
        }
        if (e instanceof SocketTimeoutException) {
            return new AppException(Error.TIMEOUT_ERROR, e);
        }
        if (e instanceof UnknownHostException) {
            return new AppException(Error.TIMEOUT_ERROR, e);
        }
        return e instanceof AppException ? (AppException) e : new AppException(Error.UNKNOWN, e);
    }
}
