package com.azure.core.credential;

import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@FunctionalInterface
public interface TokenCredential {
    Mono<AccessToken> getToken(TokenRequestContext tokenRequestContext);

    default AccessToken getTokenSync(TokenRequestContext tokenRequestContext) {
        return (AccessToken) getToken(tokenRequestContext).block();
    }
}
