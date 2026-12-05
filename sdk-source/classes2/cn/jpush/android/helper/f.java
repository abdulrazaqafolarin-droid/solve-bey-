package cn.jpush.android.helper;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class f {
    private static long a = 1;

    public static long a() {
        long j2 = a + 1;
        a = j2;
        if (j2 >= 2147483647L) {
            a = 1L;
        }
        return a;
    }
}
