package com.bykv.vk.openvk.kq.kq.kq;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.oq.kq.ubx;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob {
    public static Context a = null;
    public static String b = null;
    public static boolean c = false;
    public static ubx d = null;
    public static int e = 1;
    public static boolean kq = false;

    public static boolean bob() {
        return c;
    }

    public static boolean csi() {
        return kq;
    }

    public static ubx fou() {
        if (d == null) {
            ubx.kq kqVar = new ubx.kq("v_config");
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            d = kqVar.kq(10000L, timeUnit).oq(10000L, timeUnit).bob(10000L, timeUnit).kq();
        }
        return d;
    }

    public static Context kq() {
        return a;
    }

    public static String oq() {
        if (TextUtils.isEmpty(b)) {
            try {
                File file = new File(kq().getFilesDir(), "ttad_dir");
                if (!file.exists()) {
                    file.mkdirs();
                }
                b = file.getAbsolutePath();
            } catch (Throwable unused) {
            }
        }
        return b;
    }

    public static int rhi() {
        return e;
    }

    public static void kq(Context context, String str) {
        a = context;
        b = str;
    }

    public static void kq(boolean z2) {
        c = z2;
    }

    public static void kq(ubx ubxVar) {
        d = ubxVar;
    }

    public static void kq(int i) {
        e = i;
    }
}
