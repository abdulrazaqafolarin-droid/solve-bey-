package com.azure.core.client.traits;

import com.azure.core.client.traits.AzureKeyCredentialTrait;
import com.azure.core.credential.AzureKeyCredential;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public interface AzureKeyCredentialTrait<T extends AzureKeyCredentialTrait<T>> {
    T credential(AzureKeyCredential azureKeyCredential);
}
