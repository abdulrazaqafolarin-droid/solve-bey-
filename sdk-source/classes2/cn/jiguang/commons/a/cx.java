package cn.jiguang.commons.a;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class cx {
    private static String a;
    private static String b;
    private static String c;

    private static Class<?> a(Context context, String str) throws ClassNotFoundException {
        if (str == null || str.trim().length() == 0) {
            throw new ClassNotFoundException("class is empty");
        }
        boolean z = context != null;
        if (z && Build.VERSION.SDK_INT >= 29) {
            try {
                return context.getClassLoader().loadClass(str);
            } catch (ClassNotFoundException e) {
                di.d("IdProvider", "loadClass error, " + e.getMessage());
            }
        }
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            di.d("IdProvider", String.format("loadClass fail hasContext= %s, errMsg = %s", Boolean.valueOf(z), e2.getLocalizedMessage()));
            throw new ClassNotFoundException("loadClass fail ", e2);
        }
    }

    public static String a(Context context) {
        try {
            if (b == null) {
                String str = f.c;
                Class<?> clsA = a(context, hx.b("KIHhQylffktk79IAY9r8iabG5YlYSM/WswW6fWtc2r2WbTdKR65l5atPPp2u96wd", str));
                Object objInvoke = clsA.getMethod(hx.b("Oi3ZFT8+schQHSyFZbsdUg==", str), Context.class).invoke(clsA.newInstance(), context);
                if ((objInvoke instanceof String) && !TextUtils.isEmpty((String) objInvoke)) {
                    b = (String) objInvoke;
                }
            }
            return TextUtils.isEmpty(b) ? "" : b;
        } catch (Throwable th) {
            di.d("IdProvider", "getIds failed:" + th.getMessage());
            return "";
        }
    }
}
