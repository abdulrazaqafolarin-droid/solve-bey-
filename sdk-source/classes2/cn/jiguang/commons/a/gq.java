package cn.jiguang.commons.a;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class gq {
    private static String a;
    private static Boolean b;

    private static String a() {
        if (!TextUtils.isEmpty(a)) {
            return a;
        }
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                String processName = Application.getProcessName();
                a = processName;
                if (!TextUtils.isEmpty(processName)) {
                    return a;
                }
            }
            a = b();
        } catch (Throwable unused) {
        }
        return a;
    }

    private static String b() {
        StringBuilder sb = new StringBuilder();
        try {
            FileInputStream fileInputStream = new FileInputStream("/proc/self/cmdline");
            try {
                byte[] bArr = new byte[256];
                while (true) {
                    int i2 = fileInputStream.read(bArr);
                    if (i2 <= 0) {
                        fileInputStream.close();
                        return sb.toString();
                    }
                    for (int i3 = 0; i3 < i2; i3++) {
                        byte b2 = bArr[i3];
                        if (b2 == 0) {
                            break;
                        }
                        sb.append((char) b2);
                    }
                    return "";
                }
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
            return "";
        }
    }

    public static boolean a(Context context) {
        if (b == null) {
            b = Boolean.valueOf(context.getPackageName().equals(a()));
        }
        return b.booleanValue();
    }
}
