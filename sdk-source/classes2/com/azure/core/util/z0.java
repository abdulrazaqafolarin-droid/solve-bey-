package com.azure.core.util;

import com.azure.core.implementation.ByteBufferCollector;
import java.nio.ByteBuffer;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final /* synthetic */ class z0 implements BiConsumer {
    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        ((ByteBufferCollector) obj).write((ByteBuffer) obj2);
    }
}
