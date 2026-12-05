package cn.jpush.android.x;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class f {
    private static Queue<Integer> a = new ConcurrentLinkedQueue();

    public static int a() {
        if (a.size() > 0) {
            return a.poll().intValue();
        }
        return 0;
    }

    public static int b() {
        return a.size();
    }

    public static boolean a(int i2) {
        return a.offer(Integer.valueOf(i2));
    }

    public static boolean b(int i2) {
        return a.contains(Integer.valueOf(i2));
    }
}
