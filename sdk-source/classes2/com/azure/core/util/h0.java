package com.azure.core.util;

import com.azure.core.implementation.ByteBufferCollector;
import java.util.function.Function;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final /* synthetic */ class h0 implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return ((ByteBufferCollector) obj).toByteArray();
    }
}
