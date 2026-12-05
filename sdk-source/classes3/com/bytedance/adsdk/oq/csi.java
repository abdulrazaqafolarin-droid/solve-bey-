package com.bytedance.adsdk.oq;

import android.content.Context;
import android.os.Trace;
import java.io.File;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class csi {
    private static boolean bob = true;
    private static String[] csi = null;
    private static com.bytedance.adsdk.oq.fou.rhi dgq = null;
    private static boolean fou = true;
    public static boolean kq = false;
    private static com.bytedance.adsdk.oq.fou.csi nn = null;
    private static boolean oq = false;
    private static long[] rhi;
    private static int rjo;
    private static int syt;
    private static volatile com.bytedance.adsdk.oq.fou.syt ubx;
    private static volatile com.bytedance.adsdk.oq.fou.rjo vvw;

    public static void kq(String str) {
        if (oq) {
            int i = rjo;
            if (i == 20) {
                syt++;
                return;
            }
            csi[i] = str;
            rhi[i] = System.nanoTime();
            Trace.beginSection(str);
            rjo++;
        }
    }

    public static float oq(String str) {
        int i = syt;
        if (i > 0) {
            syt = i - 1;
            return 0.0f;
        }
        if (!oq) {
            return 0.0f;
        }
        int i2 = rjo - 1;
        rjo = i2;
        if (i2 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(csi[i2])) {
            Trace.endSection();
            return (System.nanoTime() - rhi[rjo]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + csi[rjo] + ".");
    }

    public static com.bytedance.adsdk.oq.fou.syt kq(Context context) {
        com.bytedance.adsdk.oq.fou.syt sytVar;
        com.bytedance.adsdk.oq.fou.syt sytVar2 = ubx;
        if (sytVar2 != null) {
            return sytVar2;
        }
        synchronized (com.bytedance.adsdk.oq.fou.syt.class) {
            try {
                sytVar = ubx;
                if (sytVar == null) {
                    com.bytedance.adsdk.oq.fou.rjo rjoVarOq = oq(context);
                    com.bytedance.adsdk.oq.fou.rhi oqVar = dgq;
                    if (oqVar == null) {
                        oqVar = new com.bytedance.adsdk.oq.fou.oq();
                    }
                    sytVar = new com.bytedance.adsdk.oq.fou.syt(rjoVarOq, oqVar);
                    ubx = sytVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sytVar;
    }

    public static com.bytedance.adsdk.oq.fou.rjo oq(Context context) {
        com.bytedance.adsdk.oq.fou.rjo rjoVar;
        if (!bob) {
            return null;
        }
        final Context applicationContext = context.getApplicationContext();
        com.bytedance.adsdk.oq.fou.rjo rjoVar2 = vvw;
        if (rjoVar2 != null) {
            return rjoVar2;
        }
        synchronized (com.bytedance.adsdk.oq.fou.rjo.class) {
            try {
                rjoVar = vvw;
                if (rjoVar == null) {
                    com.bytedance.adsdk.oq.fou.csi csiVar = nn;
                    if (csiVar == null) {
                        csiVar = new com.bytedance.adsdk.oq.fou.csi() { // from class: com.bytedance.adsdk.oq.csi.1
                            @Override // com.bytedance.adsdk.oq.fou.csi
                            public File kq() {
                                return new File(applicationContext.getCacheDir(), "lottie_network_cache");
                            }
                        };
                    }
                    rjoVar = new com.bytedance.adsdk.oq.fou.rjo(csiVar);
                    vvw = rjoVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return rjoVar;
    }

    public static boolean kq() {
        return fou;
    }
}
