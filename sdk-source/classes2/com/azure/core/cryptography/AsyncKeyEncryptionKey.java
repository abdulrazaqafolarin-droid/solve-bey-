package com.azure.core.cryptography;

import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public interface AsyncKeyEncryptionKey {
    Mono<String> getKeyId();

    Mono<byte[]> unwrapKey(String str, byte[] bArr);

    Mono<byte[]> wrapKey(String str, byte[] bArr);
}
