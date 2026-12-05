package cn.jpush.android.i;

import android.util.Log;
import cn.jpush.android.f.c;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class a {
    public static void a(String str, String str2, boolean z, int i2, String str3) {
        try {
            if (c.d || i2 >= 5) {
                if ((!z || i2 >= 6) && i2 >= 3) {
                    if (i2 == 2) {
                        Log.v("JIGUANG-" + str, "[" + str2 + "] " + str3);
                        return;
                    }
                    if (i2 == 3) {
                        Log.d("JIGUANG-" + str, "[" + str2 + "] " + str3);
                        return;
                    }
                    if (i2 == 4) {
                        Log.i("JIGUANG-" + str, "[" + str2 + "] " + str3);
                        return;
                    }
                    if (i2 == 5) {
                        Log.w("JIGUANG-" + str, "[" + str2 + "] " + str3);
                        return;
                    }
                    if (i2 != 6) {
                        return;
                    }
                    Log.e("JIGUANG-" + str, "[" + str2 + "] " + str3);
                }
            }
        } catch (Throwable unused) {
        }
    }
}
