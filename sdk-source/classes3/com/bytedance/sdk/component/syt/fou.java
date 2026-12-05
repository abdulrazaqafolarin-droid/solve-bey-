package com.bytedance.sdk.component.syt;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.utils.nze;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou {
    private static AtomicInteger bob = new AtomicInteger(0);
    public static final String[] kq = {"com.bytedance.sdk", "com.bykv.vk", "com.ss", "tt_pangle"};
    public static final String[] oq = {"tt_pangle", "bd_tracker"};
    private static int fou = 0;
    private static int csi = 0;

    public static class kq {
        public String bob;
        public String fou;
        public int kq;
        public String oq;

        public kq(String str, int i, String str2, String str3) {
            this.bob = str;
            this.kq = i;
            this.fou = str2;
            this.oq = str3;
        }

        public void kq(int i) {
            this.kq = i;
        }

        public String toString() {
            return "ThreadModel{times=" + this.kq + ", name='" + this.oq + "', lastStackStack='" + this.bob + "'}";
        }

        public int kq() {
            return this.kq;
        }
    }

    public static void kq() {
        try {
            oq();
        } catch (Throwable unused) {
        }
    }

    private static void oq() {
        int i;
        bob bobVarRjo = rhi.rjo();
        if (bobVarRjo == null) {
            return;
        }
        int i2 = 1;
        int iAddAndGet = bob.addAndGet(1);
        int i3 = rhi.bob;
        if (i3 < 0 || iAddAndGet % i3 != 0 || Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
        HashMap map = new HashMap();
        if (allStackTraces == null) {
            return;
        }
        boolean zKq = nze.kq();
        int size = allStackTraces.size();
        if (size > csi) {
            csi = size;
        }
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it = allStackTraces.entrySet().iterator();
        int i4 = 0;
        int i5 = 0;
        while (it.hasNext()) {
            Map.Entry<Thread, StackTraceElement[]> next = it.next();
            i5 += i2;
            Thread key = next.getKey();
            StackTraceElement[] value = next.getValue();
            StringBuilder sb = new StringBuilder("\n");
            if (zKq) {
                sb.append("Thread Name is : " + key.getName());
                sb.append("\n");
            }
            int length = value.length;
            String str = null;
            int i6 = 0;
            while (i6 < length) {
                String string = value[i6].toString();
                Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = it;
                if (zKq) {
                    sb.append(string + "\n");
                }
                if (TextUtils.isEmpty(str) && (kq(string, kq) || kq(key.getName(), oq))) {
                    i4++;
                    str = string;
                }
                i6++;
                it = it2;
            }
            Iterator<Map.Entry<Thread, StackTraceElement[]>> it3 = it;
            if (zKq) {
                if (TextUtils.isEmpty(str)) {
                    i = 1;
                } else {
                    String str2 = str + "&" + key.getName();
                    kq kqVar = (kq) map.get(str2);
                    if (kqVar != null) {
                        i = 1;
                        kqVar.kq(kqVar.kq() + 1);
                    } else {
                        i = 1;
                        kqVar = new kq(str2, 1, sb.toString(), key.getName());
                    }
                    map.put(str2, kqVar);
                }
                if (!TextUtils.isEmpty(sb.toString())) {
                    Log.e("PoolTaskStatistics", "Thread index = " + i5 + "   &&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
                    Log.w("PoolTaskStatistics", sb.toString());
                }
            } else {
                i = 1;
            }
            i2 = i;
            it = it3;
        }
        if (i4 > fou) {
            fou = i4;
        }
        if (zKq) {
            Log.e("PoolTaskStatistics", "SDK current threads=" + i4 + ", SDK Max threads=" + fou + ", Application threads = " + size + ", Application max threads = " + csi);
            Iterator it4 = map.entrySet().iterator();
            while (it4.hasNext()) {
                Log.i("PoolTaskStatistics", ((kq) ((Map.Entry) it4.next()).getValue()).toString());
            }
        }
        bobVarRjo.kq(new com.bytedance.sdk.component.syt.oq.kq(i4, fou, size, csi));
    }

    private static boolean kq(String str, String[] strArr) {
        if (!TextUtils.isEmpty(str) && strArr != null) {
            for (String str2 : strArr) {
                if (str.contains(str2)) {
                    return true;
                }
            }
        }
        return false;
    }
}
