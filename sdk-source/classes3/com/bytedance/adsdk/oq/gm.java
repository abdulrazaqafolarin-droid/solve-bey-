package com.bytedance.adsdk.oq;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public enum gm {
    AUTOMATIC,
    HARDWARE,
    SOFTWARE;

    /* JADX INFO: renamed from: com.bytedance.adsdk.oq.gm$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] kq;

        static {
            int[] iArr = new int[gm.values().length];
            kq = iArr;
            try {
                iArr[gm.HARDWARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                kq[gm.SOFTWARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                kq[gm.AUTOMATIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public boolean kq(int i, boolean z2, int i2) {
        int i3 = AnonymousClass1.kq[ordinal()];
        if (i3 == 1) {
            return false;
        }
        if (i3 != 2) {
            return (z2 && i < 28) || i2 > 4 || i <= 25;
        }
        return true;
    }
}
