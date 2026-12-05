package com.azure.core.implementation.jackson;

import com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition;
import java.util.function.Predicate;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final /* synthetic */ class e implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return ((BeanPropertyDefinition) obj).hasField();
    }
}
