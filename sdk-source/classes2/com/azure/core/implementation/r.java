package com.azure.core.implementation;

import java.util.function.Function;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final /* synthetic */ class r implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return ((AccessibleByteArrayOutputStream) obj).toByteBuffer();
    }
}
