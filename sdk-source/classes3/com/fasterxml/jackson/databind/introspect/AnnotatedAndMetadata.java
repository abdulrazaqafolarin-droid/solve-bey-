package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.introspect.Annotated;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class AnnotatedAndMetadata<A extends Annotated, M> {
    public final A annotated;
    public final M metadata;

    public AnnotatedAndMetadata(A a, M m2) {
        this.annotated = a;
        this.metadata = m2;
    }

    public static <A extends Annotated, M> AnnotatedAndMetadata<A, M> of(A a, M m2) {
        return new AnnotatedAndMetadata<>(a, m2);
    }
}
