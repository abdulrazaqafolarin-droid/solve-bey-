package com.azure.core.util.serializer;

import java.util.Iterator;
import java.util.ServiceLoader;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class MemberNameConverterProviders {
    public static MemberNameConverterProvider a;
    public static boolean b;

    public static synchronized void a() {
        boolean z = b;
        if (!z || a == null) {
            if (z) {
                throw new IllegalStateException("Cannot find any member name converter provider on the classpath.");
            }
            b = true;
            Iterator it = ServiceLoader.load(MemberNameConverterProvider.class, MemberNameConverterProviders.class.getClassLoader()).iterator();
            if (!it.hasNext()) {
                throw new IllegalStateException("Cannot find any member name converter provider on the classpath.");
            }
            a = (MemberNameConverterProvider) it.next();
        }
    }

    public static MemberNameConverter createInstance() {
        if (a == null) {
            a();
        }
        return a.createInstance();
    }
}
