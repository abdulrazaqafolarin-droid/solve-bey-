package cn.jiguang.r;

import cn.jiguang.internal.JConstants;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class f {
    private static Map<Integer, Set<String>> a = new HashMap();
    private static long b = 0;
    private static String c = "[key-step]";

    public static void a(String str, String str2) {
        c.a(JConstants.SDK_TYPE, str, true, 2, str2, null);
    }

    public static void b(String str, String str2) {
        c.a(JConstants.SDK_TYPE, str, false, 2, str2, null);
    }

    public static void c(String str, String str2) {
        c.a(JConstants.SDK_TYPE, str, true, 3, str2, null);
    }

    public static void d(String str, String str2) {
        c.a(JConstants.SDK_TYPE, str, false, 3, str2, null);
    }

    public static void e(String str, String str2) {
        c.a(JConstants.SDK_TYPE, str, false, 3, c + str2, null);
    }

    public static void f(String str, String str2) {
        c.a(JConstants.SDK_TYPE, str, true, 4, str2, null);
    }

    public static void g(String str, String str2) {
        c.a(JConstants.SDK_TYPE, str, false, 4, str2, null);
    }

    public static void h(String str, String str2) {
        c.a(JConstants.SDK_TYPE, str, false, 4, c + str2, null);
    }

    public static void i(String str, String str2) {
        c.a(JConstants.SDK_TYPE, str, true, 5, str2, null);
    }

    public static void j(String str, String str2) {
        c.a(JConstants.SDK_TYPE, str, false, 5, str2, null);
    }

    public static void k(String str, String str2) {
        c.a(JConstants.SDK_TYPE, str, false, 5, c + str2, null);
    }

    public static void l(String str, String str2) {
        c.a(JConstants.SDK_TYPE, str, true, 6, str2, null);
    }

    public static void m(String str, String str2) {
        c.a(JConstants.SDK_TYPE, str, false, 6, str2, null);
    }

    public static void n(String str, String str2) {
        c.a(JConstants.SDK_TYPE, str, false, 6, c + str2, null);
    }

    public static void a(String str, String str2, Throwable th) {
        c.a(JConstants.SDK_TYPE, str, false, 3, str2, th);
    }

    public static void b(String str, String str2, Throwable th) {
        c.a(JConstants.SDK_TYPE, str, true, 5, str2, th);
    }

    public static void c(String str, String str2, Throwable th) {
        c.a(JConstants.SDK_TYPE, str, false, 5, str2, th);
    }

    public static void d(String str, String str2, Throwable th) {
        c.a(JConstants.SDK_TYPE, str, true, 6, str2, th);
    }

    public static void e(String str, String str2, Throwable th) {
        c.a(JConstants.SDK_TYPE, str, false, 6, str2, th);
    }

    public static void f(String str, String str2, Throwable th) {
        e(str, str2, th);
    }
}
