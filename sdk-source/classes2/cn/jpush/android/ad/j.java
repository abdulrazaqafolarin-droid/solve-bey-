package cn.jpush.android.ad;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import cn.jpush.android.helper.Logger;
import java.io.FileInputStream;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class j {
    private static String a;

    private static String a() {
        if (Build.VERSION.SDK_INT >= 28) {
            return Application.getProcessName();
        }
        return null;
    }

    private static String b() {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            if (objInvoke instanceof String) {
                return (String) objInvoke;
            }
            return null;
        } catch (Throwable th) {
            Logger.w("ProcessUtil", "getCurrentProcessNameByActivityThread failed, " + th.getMessage());
            return null;
        }
    }

    private static String c() {
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream("/proc/self/cmdline");
                try {
                    byte[] bArr = new byte[256];
                    int i2 = 0;
                    while (true) {
                        int i3 = fileInputStream2.read();
                        if (i3 <= 0 || i2 >= 256) {
                            break;
                        }
                        bArr[i2] = (byte) i3;
                        i2++;
                    }
                    if (i2 > 0) {
                        String str = new String(bArr, 0, i2, "UTF-8");
                        try {
                            fileInputStream2.close();
                        } catch (Throwable unused) {
                        }
                        return str;
                    }
                    fileInputStream2.close();
                } catch (Throwable unused2) {
                    fileInputStream = fileInputStream2;
                    if (fileInputStream == null) {
                        return "";
                    }
                    fileInputStream.close();
                }
            } catch (Throwable unused3) {
            }
            return "";
        } catch (Throwable unused4) {
            return "";
        }
    }

    public static String a(Context context) {
        if (!TextUtils.isEmpty(a)) {
            return a;
        }
        String strA = a();
        a = strA;
        if (!TextUtils.isEmpty(strA)) {
            return a;
        }
        String strB = b();
        a = strB;
        if (!TextUtils.isEmpty(strB)) {
            return a;
        }
        String strC = c();
        a = strC;
        String str = !TextUtils.isEmpty(strC) ? a : "";
        a = str;
        return str;
    }
}
