package cn.jiguang.commons.a;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ia {
    private static final byte[] a = {90, 65, 111, 105, 56, 125, 81, 78, 126, 38, 68, 100, 94, 84, 112, 101, 115};
    private static final byte[] b = {118, 85, 84, 75, 125, 120, 101, 89, 77, 124};
    private static final byte[] c = {116, 72, 69, 122};
    private static final byte[] d = {39, 101, 104, 67, 84, 124, 101, 57, 115, 89, 78, 54, 123, 126};
    private static final byte[] e = {102, 124, 16, 76, 112, 123, 98, 49, 64, 65, 122, 99, 119, 118, 85};

    private static Process a(Object[] objArr) {
        try {
            Class<?> cls = Class.forName(hf.a(a));
            Method declaredMethod = cls.getDeclaredMethod(hf.a(b), null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            Method declaredMethod2 = cls.getDeclaredMethod(hf.a(c), String.class);
            declaredMethod2.setAccessible(true);
            return (Process) declaredMethod2.invoke(objInvoke, objArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x005b A[EXC_TOP_SPLITTER, PHI: r2
  0x005b: PHI (r2v3 java.lang.Process) = (r2v0 java.lang.Process), (r2v0 java.lang.Process), (r2v4 java.lang.Process) binds: [B:36:0x00a6, B:32:0x0084, B:26:0x0059] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public static List<String> a(String[] strArr, int i2) {
        Process processA;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                processA = a(strArr);
            } catch (Throwable th) {
                if (processA != null) {
                    try {
                        processA.exitValue();
                    } catch (IllegalThreadStateException unused) {
                        processA.destroy();
                    }
                }
                throw th;
            }
        } catch (Throwable unused2) {
            processA = null;
            try {
                try {
                    int length = strArr.length;
                    String[] strArr2 = new String[4];
                    System.arraycopy(new String[]{hf.a(d), "-c"}, 0, strArr2, 0, 2);
                    System.arraycopy(strArr, 0, strArr2, 2, strArr.length);
                    processA = a(strArr2);
                } catch (Throwable th2) {
                    di.d("ShellUtils", "executeCommand " + Arrays.toString(strArr) + " throwable: " + th2.getMessage());
                    if (0 != 0) {
                        try {
                            processA.exitValue();
                        } catch (IllegalThreadStateException unused3) {
                            processA.destroy();
                        }
                    }
                }
            } catch (IOException e2) {
                di.d("ShellUtils", "executeCommand " + Arrays.toString(strArr) + " exception: " + e2.getMessage());
                if (0 != 0) {
                    processA.exitValue();
                }
            }
        }
        if (processA != null) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processA.getInputStream()));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    arrayList.add(line);
                } catch (Throwable th3) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            }
            bufferedReader.close();
        }
        if (processA != null) {
            processA.exitValue();
        }
        return arrayList;
    }
}
