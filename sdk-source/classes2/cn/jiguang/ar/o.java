package cn.jiguang.ar;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class o {
    private static HashMap<String, HashMap<Integer, PackageInfo>> a;
    private static String b;
    private static final HashMap<Integer, PackageInfo> c;
    private static int d;

    static {
        HashMap<String, HashMap<Integer, PackageInfo>> map = new HashMap<>();
        a = map;
        map.put("com.huawei.hwid", null);
        b = "";
        c = new HashMap<>();
        d = 0;
    }

    public static PackageInfo a(Context context, int i2) {
        return a(context, a(context), i2);
    }

    public static PackageInfo a(Context context, String str, int i2) {
        return cn.jiguang.f.b.a(str, i2);
    }

    public static String a(Context context) {
        if (!TextUtils.isEmpty(b)) {
            return b;
        }
        String packageName = context.getPackageName();
        b = packageName;
        return packageName;
    }
}
