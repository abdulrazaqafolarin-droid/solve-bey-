package com.mathsolvenow.panda.data.repository.request;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: HttpRequestManger.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u001b\u0010\u0005\u001a\u00020\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/mathsolvenow/panda/data/repository/request/HttpRequestManger;", "a", "Lkotlin/Lazy;", "getHttpRequestCoroutine", "()Lcom/mathsolvenow/panda/data/repository/request/HttpRequestManger;", "HttpRequestCoroutine", "Solvely-v3.0.6-11.27.00.41_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HttpRequestMangerKt {

    @NotNull
    public static final Lazy a = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0() { // from class: com.mathsolvenow.panda.data.repository.request.a
        public final Object invoke() {
            return HttpRequestMangerKt.b();
        }
    });

    public static final HttpRequestManger b() {
        return new HttpRequestManger();
    }

    @NotNull
    public static final HttpRequestManger getHttpRequestCoroutine() {
        return (HttpRequestManger) a.getValue();
    }
}
