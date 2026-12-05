package cn.jiguang.z;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class f extends Exception {
    public final int a;

    public f(int i2, String str) {
        super(str);
        this.a = i2;
    }

    public int a() {
        return this.a;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "JException(" + this.a + "):" + getLocalizedMessage();
    }
}
