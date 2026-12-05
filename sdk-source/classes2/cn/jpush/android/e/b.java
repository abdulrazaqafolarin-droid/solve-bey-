package cn.jpush.android.e;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b {
    public int a;
    public String b;
    public String c;

    public b(int i2, String str, String str2) {
        this.a = i2;
        this.b = str;
        this.c = str2;
    }

    public int a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public String toString() {
        return "TokenResult{code=" + this.a + ", token='" + this.b + "', msg='" + this.c + "'}";
    }
}
