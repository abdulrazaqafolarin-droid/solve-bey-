package com.azure.core.util;

import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@FunctionalInterface
public interface ConfigurationSource {
    Map<String, String> getProperties(String str);
}
