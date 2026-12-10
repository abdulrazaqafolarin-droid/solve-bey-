package com.mathsolvenow.web.enhance.business;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ServiceAuthenticationInterceptor.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/web/enhance/business/BusinessHttpAuthException;", "Ljava/io/IOException;", "code", "", "<init>", "(Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "web-enhance-business_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BusinessHttpAuthException extends IOException {

    @NotNull
    private final String code;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BusinessHttpAuthException(@NotNull String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "code");
        this.code = str;
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }
}
