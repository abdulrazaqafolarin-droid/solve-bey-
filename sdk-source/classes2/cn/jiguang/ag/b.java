package cn.jiguang.ag;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b {

    public enum a {
        LANDSCAPE,
        PORTRAIT
    }

    public static a a(int i2) {
        if (i2 == 1) {
            return a.PORTRAIT;
        }
        if (i2 != 2) {
            return null;
        }
        return a.LANDSCAPE;
    }
}
