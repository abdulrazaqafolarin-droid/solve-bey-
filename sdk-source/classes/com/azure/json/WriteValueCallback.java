package com.azure.json;

import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes.dex */
@FunctionalInterface
public interface WriteValueCallback<T, U> {
    void write(T t, U u) throws IOException;
}
