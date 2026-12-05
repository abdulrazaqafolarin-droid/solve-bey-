package com.azure.core.implementation.util;

import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final /* synthetic */ class n implements BiConsumer {
    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        ((LinkedList) obj).add((ByteBuffer) obj2);
    }
}
