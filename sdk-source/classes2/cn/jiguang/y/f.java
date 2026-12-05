package cn.jiguang.y;

import androidx.preference.Preference;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
class f {
    private static Integer[] a = new Integer[64];
    private String d;
    private int e;
    private String f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f298h;
    private HashMap b = new HashMap();
    private HashMap c = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f297g = Preference.DEFAULT_ORDER;

    static {
        int i2 = 0;
        while (true) {
            Integer[] numArr = a;
            if (i2 >= numArr.length) {
                return;
            }
            numArr[i2] = Integer.valueOf(i2);
            i2++;
        }
    }

    public f(String str, int i2) {
        this.d = str;
        this.e = i2;
    }

    private String a(String str) {
        int i2 = this.e;
        if (i2 == 2) {
            return str.toUpperCase();
        }
        return i2 == 3 ? str.toLowerCase() : str;
    }

    public static Integer b(int i2) {
        if (i2 >= 0) {
            Integer[] numArr = a;
            if (i2 < numArr.length) {
                return numArr[i2];
            }
        }
        return Integer.valueOf(i2);
    }

    public void c(int i2) {
        if (i2 < 0 || i2 > this.f297g) {
            throw new IllegalArgumentException(this.d + " " + i2 + "is out of range");
        }
    }

    public String d(int i2) {
        c(i2);
        String str = (String) this.c.get(b(i2));
        if (str != null) {
            return str;
        }
        String string = Integer.toString(i2);
        if (this.f == null) {
            return string;
        }
        return this.f + string;
    }

    public void a(int i2) {
        this.f297g = i2;
    }

    public void a(int i2, String str) {
        c(i2);
        Integer numB = b(i2);
        String strA = a(str);
        this.b.put(strA, numB);
        this.c.put(numB, strA);
    }

    public void a(boolean z) {
        this.f298h = z;
    }
}
