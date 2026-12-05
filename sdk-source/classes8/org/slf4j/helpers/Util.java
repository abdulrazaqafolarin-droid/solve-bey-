package org.slf4j.helpers;

import java.io.PrintStream;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
public final class Util {
    public static ClassContextSecurityManager a = null;
    public static boolean b = false;

    public static final class ClassContextSecurityManager extends SecurityManager {
        public ClassContextSecurityManager() {
        }

        @Override // java.lang.SecurityManager
        public Class<?>[] getClassContext() {
            return super.getClassContext();
        }
    }

    public static ClassContextSecurityManager a() {
        ClassContextSecurityManager classContextSecurityManager = a;
        if (classContextSecurityManager != null) {
            return classContextSecurityManager;
        }
        if (b) {
            return null;
        }
        ClassContextSecurityManager classContextSecurityManagerB = b();
        a = classContextSecurityManagerB;
        b = true;
        return classContextSecurityManagerB;
    }

    public static ClassContextSecurityManager b() {
        try {
            return new ClassContextSecurityManager();
        } catch (SecurityException unused) {
            return null;
        }
    }

    public static Class<?> getCallingClass() {
        int i;
        ClassContextSecurityManager classContextSecurityManagerA = a();
        if (classContextSecurityManagerA == null) {
            return null;
        }
        Class<?>[] classContext = classContextSecurityManagerA.getClassContext();
        String name = Util.class.getName();
        int i2 = 0;
        while (i2 < classContext.length && !name.equals(classContext[i2].getName())) {
            i2++;
        }
        if (i2 >= classContext.length || (i = i2 + 2) >= classContext.length) {
            throw new IllegalStateException("Failed to find org.slf4j.helpers.Util or its caller in the stack; this should not happen");
        }
        return classContext[i];
    }

    public static final void report(String str, Throwable th) {
        PrintStream printStream = System.err;
        printStream.println(str);
        printStream.println("Reported exception:");
        th.printStackTrace();
    }

    public static boolean safeGetBooleanSystemProperty(String str) {
        String strSafeGetSystemProperty = safeGetSystemProperty(str);
        if (strSafeGetSystemProperty == null) {
            return false;
        }
        return strSafeGetSystemProperty.equalsIgnoreCase("true");
    }

    public static String safeGetSystemProperty(String str) {
        if (str == null) {
            throw new IllegalArgumentException("null input");
        }
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            return null;
        }
    }

    public static final void report(String str) {
        System.err.println("SLF4J: " + str);
    }
}
