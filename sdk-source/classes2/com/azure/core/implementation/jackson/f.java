package com.azure.core.implementation.jackson;

import com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition;
import java.util.function.Function;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final /* synthetic */ class f implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return ((BeanPropertyDefinition) obj).getField();
    }
}
