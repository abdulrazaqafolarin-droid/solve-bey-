package com.bytedance.sdk.openadsdk.sns;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq {
    public static int bob = 1;
    public static int csi = 3;
    public static int fou = 2;
    public static int kq = -1;
    public static int oq;
    private int rhi = kq;
    private long rjo = 0;
    private long syt = 0;
    private final List<bob> dgq = new ArrayList();
    private long nn = 0;

    public void bob(long j) {
        int i;
        int i2 = this.rhi;
        if (i2 == kq || i2 == (i = fou) || i2 == csi) {
            return;
        }
        this.rhi = i;
        this.nn = j;
    }

    public void fou(long j) {
        int i = this.rhi;
        if (i == kq || i != fou) {
            return;
        }
        this.rhi = bob;
        this.dgq.add(new bob(this.nn, j));
        this.nn = 0L;
    }

    public void kq(long j) {
        this.rhi = oq;
        this.rjo = j;
    }

    public void oq(long j) {
        int i;
        int i2 = this.rhi;
        if (i2 == kq || i2 == (i = csi)) {
            return;
        }
        this.rhi = i;
        this.syt = j;
    }

    public long kq(long j, long j2) {
        long j3;
        long j4;
        long jOq;
        long j5 = this.syt;
        if (j5 != 0 && j > j5) {
            return 0L;
        }
        int i = 0;
        for (bob bobVar : this.dgq) {
            if (bobVar.oq() > j) {
                if (j < bobVar.kq()) {
                    j4 = i;
                    jOq = bobVar.oq() - bobVar.kq();
                } else {
                    j4 = i;
                    jOq = bobVar.oq() - j;
                }
                i = (int) (j4 + jOq);
            }
        }
        long j6 = this.rjo;
        if (j6 < j) {
            long j7 = this.nn;
            if (j7 == 0) {
                j7 = this.syt;
                if (j7 == 0) {
                    j3 = j2 - j;
                }
            } else if (j7 <= j) {
                return 0L;
            }
            return (j7 - j) - ((long) i);
        }
        long j8 = this.nn;
        if (j8 == 0) {
            j8 = this.syt;
            if (j8 == 0) {
                j3 = j2 - j6;
            }
        } else if (j8 <= j6) {
            return 0L;
        }
        return (j8 - j6) - ((long) i);
        return j3 - ((long) i);
    }

    public int kq() {
        return this.rhi;
    }
}
