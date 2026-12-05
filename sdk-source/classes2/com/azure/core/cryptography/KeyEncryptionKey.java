package com.azure.core.cryptography;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public interface KeyEncryptionKey {
    String getKeyId();

    byte[] unwrapKey(String str, byte[] bArr);

    byte[] wrapKey(String str, byte[] bArr);
}
