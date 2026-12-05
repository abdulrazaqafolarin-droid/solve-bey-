package com.bytedance.sdk.component.syt;

import android.os.SystemClock;
import com.bytedance.sdk.component.utils.nze;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class oq implements Comparable, Runnable {
    private long bob;
    private Thread fou = null;
    private syt kq;
    private kq oq;

    public oq(syt sytVar, kq kqVar) {
        this.bob = 0L;
        this.kq = sytVar;
        this.oq = kqVar;
        this.bob = SystemClock.uptimeMillis();
    }

    private void kq(String str, String str2, long j) {
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (obj instanceof oq) {
            return this.kq.compareTo(((oq) obj).kq());
        }
        return 0;
    }

    public boolean equals(Object obj) {
        syt sytVar;
        return (obj instanceof oq) && (sytVar = this.kq) != null && sytVar.equals(((oq) obj).kq());
    }

    public int hashCode() {
        return this.kq.hashCode();
    }

    @Override // java.lang.Runnable
    public void run() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.fou = Thread.currentThread();
        syt sytVar = this.kq;
        if (sytVar != null) {
            sytVar.run();
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        if (this.oq != null) {
            fou.kq();
        }
        if (nze.kq()) {
            kq kqVar = this.oq;
            if (kqVar != null) {
                kqVar.kq();
            }
            syt sytVar2 = this.kq;
            if (sytVar2 != null) {
                sytVar2.getName();
            }
            String strKq = this.oq.kq();
            strKq.hashCode();
            switch (strKq) {
                case "ad":
                case "init":
                    if (jUptimeMillis2 > 2000) {
                        kq kqVar2 = this.oq;
                        String strKq2 = kqVar2 != null ? kqVar2.kq() : "null";
                        syt sytVar3 = this.kq;
                        kq(strKq2, sytVar3 != null ? sytVar3.getName() : "null", jUptimeMillis2);
                        break;
                    }
                    break;
                case "io":
                    if (jUptimeMillis2 > 5000) {
                        kq kqVar3 = this.oq;
                        String strKq3 = kqVar3 != null ? kqVar3.kq() : "null";
                        syt sytVar4 = this.kq;
                        kq(strKq3, sytVar4 != null ? sytVar4.getName() : "null", jUptimeMillis2);
                        break;
                    }
                    break;
                case "log":
                    if (jUptimeMillis2 > 3000) {
                        kq kqVar4 = this.oq;
                        String strKq4 = kqVar4 != null ? kqVar4.kq() : "null";
                        syt sytVar5 = this.kq;
                        kq(strKq4, sytVar5 != null ? sytVar5.getName() : "null", jUptimeMillis2);
                        break;
                    }
                    break;
                case "computation":
                    if (jUptimeMillis2 > 1000) {
                        kq kqVar5 = this.oq;
                        String strKq5 = kqVar5 != null ? kqVar5.kq() : "null";
                        syt sytVar6 = this.kq;
                        kq(strKq5, sytVar6 != null ? sytVar6.getName() : "null", jUptimeMillis2);
                        break;
                    }
                    break;
            }
        }
    }

    public syt kq() {
        return this.kq;
    }
}
