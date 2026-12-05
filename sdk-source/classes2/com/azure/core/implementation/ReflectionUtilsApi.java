package com.azure.core.implementation;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
interface ReflectionUtilsApi {
    ReflectiveInvoker a(Class<?> cls, Method method, boolean z) throws Exception;

    ReflectiveInvoker b(Class<?> cls, Constructor<?> constructor, boolean z) throws Exception;

    boolean c();
}
