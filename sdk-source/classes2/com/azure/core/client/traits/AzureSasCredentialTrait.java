package com.azure.core.client.traits;

import com.azure.core.client.traits.AzureSasCredentialTrait;
import com.azure.core.credential.AzureSasCredential;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public interface AzureSasCredentialTrait<T extends AzureSasCredentialTrait<T>> {
    T credential(AzureSasCredential azureSasCredential);
}
