package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeBindings;
import com.fasterxml.jackson.databind.type.TypeFactory;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public interface TypeResolutionContext {

    public static class Basic implements TypeResolutionContext {
        public final TypeFactory a;
        public final TypeBindings b;

        public Basic(TypeFactory typeFactory, TypeBindings typeBindings) {
            this.a = typeFactory;
            this.b = typeBindings;
        }

        @Override // com.fasterxml.jackson.databind.introspect.TypeResolutionContext
        public JavaType resolveType(Type type) {
            return this.a.resolveMemberType(type, this.b);
        }
    }

    public static class Empty implements TypeResolutionContext {
        public final TypeFactory a;

        public Empty(TypeFactory typeFactory) {
            this.a = typeFactory;
        }

        @Override // com.fasterxml.jackson.databind.introspect.TypeResolutionContext
        public JavaType resolveType(Type type) {
            return this.a.constructType(type);
        }
    }

    JavaType resolveType(Type type);
}
