package cn.jiguang.commons.a;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final /* synthetic */ class ej {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ep.values().length];
        a = iArr;
        try {
            iArr[ep.LIGHT_TASK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[ep.APP_COLLECTION.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[ep.NETWORK.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[ep.DEVICE_INFO.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
