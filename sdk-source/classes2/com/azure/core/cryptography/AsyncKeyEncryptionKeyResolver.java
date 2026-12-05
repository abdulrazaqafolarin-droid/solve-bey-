package com.azure.core.cryptography;

import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public interface AsyncKeyEncryptionKeyResolver {
    Mono<? extends AsyncKeyEncryptionKey> buildAsyncKeyEncryptionKey(String str);
}
