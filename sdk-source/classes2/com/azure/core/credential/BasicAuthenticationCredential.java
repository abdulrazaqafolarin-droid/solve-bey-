package com.azure.core.credential;

import com.azure.core.util.Base64Util;
import java.nio.charset.StandardCharsets;
import java.time.OffsetDateTime;
import java.util.concurrent.Callable;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class BasicAuthenticationCredential implements TokenCredential {
    public final String a;

    public BasicAuthenticationCredential(String str, String str2) {
        this.a = Base64Util.encodeToString((str + ":" + str2).getBytes(StandardCharsets.UTF_8));
    }

    public final /* synthetic */ AccessToken b() throws Exception {
        return new AccessToken(this.a, OffsetDateTime.MAX);
    }

    @Override // com.azure.core.credential.TokenCredential
    public Mono<AccessToken> getToken(TokenRequestContext tokenRequestContext) {
        return Mono.fromCallable(new Callable() { // from class: i.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.b();
            }
        });
    }
}
