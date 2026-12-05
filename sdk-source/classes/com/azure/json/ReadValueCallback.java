package com.azure.json;

import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes.dex */
@FunctionalInterface
public interface ReadValueCallback<T, R> {
    R read(T t) throws IOException;
}
