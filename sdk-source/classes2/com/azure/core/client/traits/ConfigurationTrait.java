package com.azure.core.client.traits;

import com.azure.core.client.traits.ConfigurationTrait;
import com.azure.core.util.Configuration;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public interface ConfigurationTrait<T extends ConfigurationTrait<T>> {
    T configuration(Configuration configuration);
}
