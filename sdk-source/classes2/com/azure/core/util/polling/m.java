package com.azure.core.util.polling;

import com.azure.core.util.BinaryData;
import java.util.function.Function;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final /* synthetic */ class m implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return BinaryData.fromBytes((byte[]) obj);
    }
}
