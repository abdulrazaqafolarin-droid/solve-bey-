package com.azure.core.implementation.http.rest;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class MissingRequiredAnnotationException extends RuntimeException {
    public MissingRequiredAnnotationException(Class<? extends Annotation> cls, Class<?> cls2) {
        super("A " + a(cls) + " annotation must be defined on " + cls2.getName() + ".");
    }

    public static String a(Class<? extends Annotation> cls) {
        return cls.getSimpleName();
    }

    public static String c(Method method) {
        return method.getDeclaringClass().getName() + "." + method.getName() + "()";
    }

    public static String d(List<Class<? extends Annotation>> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (1 <= i2) {
                sb.append(", ");
            }
            if (i2 == size - 1) {
                sb.append("or ");
            }
            sb.append(a(list.get(i2)));
        }
        return sb.toString();
    }

    public MissingRequiredAnnotationException(List<Class<? extends Annotation>> list, Method method) {
        super("Either " + d(list) + " annotation must be defined on the method " + c(method) + ".");
    }
}
