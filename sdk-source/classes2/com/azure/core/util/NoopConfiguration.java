package com.azure.core.util;

import java.util.function.Function;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
class NoopConfiguration extends Configuration {
    @Override // com.azure.core.util.Configuration
    public boolean contains(String str) {
        return false;
    }

    @Override // com.azure.core.util.Configuration
    public <T> T get(String str, T t) {
        return t;
    }

    @Override // com.azure.core.util.Configuration
    @Deprecated
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public NoopConfiguration mo339clone() {
        return new NoopConfiguration();
    }

    @Override // com.azure.core.util.Configuration
    @Deprecated
    public String remove(String str) {
        return null;
    }

    @Override // com.azure.core.util.Configuration
    public <T> T get(String str, Function<String, T> function) {
        return null;
    }

    @Override // com.azure.core.util.Configuration
    public String get(String str) {
        return null;
    }

    @Override // com.azure.core.util.Configuration
    @Deprecated
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public NoopConfiguration put(String str, String str2) {
        return this;
    }
}
