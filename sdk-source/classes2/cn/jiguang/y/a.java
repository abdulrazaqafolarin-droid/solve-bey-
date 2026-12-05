package cn.jiguang.y;

import androidx.preference.Preference;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a {
    private C0026a[] a = new C0026a[17];

    /* JADX INFO: renamed from: cn.jiguang.y.a$a, reason: collision with other inner class name */
    public static class C0026a {
        g a;
        int b;
        C0026a c;

        private C0026a() {
        }
    }

    public int a(g gVar) {
        int i2 = -1;
        for (C0026a c0026a = this.a[(gVar.hashCode() & Preference.DEFAULT_ORDER) % 17]; c0026a != null; c0026a = c0026a.c) {
            if (c0026a.a.equals(gVar)) {
                i2 = c0026a.b;
            }
        }
        return i2;
    }

    public void a(int i2, g gVar) {
        if (i2 > 16383) {
            return;
        }
        int iHashCode = (gVar.hashCode() & Preference.DEFAULT_ORDER) % 17;
        C0026a c0026a = new C0026a();
        c0026a.a = gVar;
        c0026a.b = i2;
        C0026a[] c0026aArr = this.a;
        c0026a.c = c0026aArr[iHashCode];
        c0026aArr[iHashCode] = c0026a;
    }
}
