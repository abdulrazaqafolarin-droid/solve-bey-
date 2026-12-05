package com.fasterxml.jackson.annotation;

import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public interface JacksonAnnotationValue<A extends Annotation> {
    Class<A> valueFor();
}
