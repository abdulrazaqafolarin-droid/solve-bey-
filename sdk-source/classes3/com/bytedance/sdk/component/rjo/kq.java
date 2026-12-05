package com.bytedance.sdk.component.rjo;

import android.os.Bundle;
import com.bytedance.sdk.component.oq.kq.kq.kq.csi;
import com.bytedance.sdk.component.oq.kq.syt;
import com.bytedance.sdk.component.oq.kq.ubx;
import com.bytedance.sdk.component.rjo.bob.bob;
import com.bytedance.sdk.component.rjo.oq.fou;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    private static csi kq;
    private ubx oq;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.rjo.kq$kq, reason: collision with other inner class name */
    public static final class C0045kq {
        private Set<String> csi;
        private Bundle rhi;
        final List<syt> fou = new ArrayList();
        int kq = 10000;
        int oq = 10000;
        int bob = 10000;

        public C0045kq bob(long j, TimeUnit timeUnit) {
            this.bob = kq("timeout", j, timeUnit);
            return this;
        }

        public C0045kq kq(boolean z2) {
            return this;
        }

        public C0045kq oq(long j, TimeUnit timeUnit) {
            this.oq = kq("timeout", j, timeUnit);
            return this;
        }

        public C0045kq kq(long j, TimeUnit timeUnit) {
            this.kq = kq("timeout", j, timeUnit);
            return this;
        }

        public C0045kq kq(syt sytVar) {
            this.fou.add(sytVar);
            return this;
        }

        private static int kq(String str, long j, TimeUnit timeUnit) {
            if (j < 0) {
                throw new IllegalArgumentException(str + " < 0");
            }
            if (timeUnit != null) {
                long millis = timeUnit.toMillis(j);
                if (millis > 2147483647L) {
                    throw new IllegalArgumentException(str + " too large.");
                }
                if (millis != 0 || j <= 0) {
                    return (int) millis;
                }
                throw new IllegalArgumentException(str + " too small.");
            }
            throw new NullPointerException("unit == null");
        }

        public kq kq() {
            return new kq(this);
        }
    }

    public static boolean csi() {
        csi csiVar = kq;
        if (csiVar == null) {
            return false;
        }
        return csiVar.kq();
    }

    public static void kq() {
        bob.kq(bob.kq.DEBUG);
    }

    public com.bytedance.sdk.component.rjo.oq.oq bob() {
        return new com.bytedance.sdk.component.rjo.oq.oq(this.oq);
    }

    public com.bytedance.sdk.component.rjo.oq.kq fou() {
        return new com.bytedance.sdk.component.rjo.oq.kq(this.oq);
    }

    public fou oq() {
        return new fou(this.oq);
    }

    public ubx rhi() {
        return this.oq;
    }

    private kq(C0045kq c0045kq) {
        ubx.kq kqVar = new ubx.kq();
        long j = c0045kq.kq;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ubx.kq kqVarOq = kqVar.kq(j, timeUnit).bob(c0045kq.bob, timeUnit).oq(c0045kq.oq, timeUnit);
        List<syt> list = c0045kq.fou;
        if (list != null && list.size() > 0) {
            Iterator<syt> it = c0045kq.fou.iterator();
            while (it.hasNext()) {
                kqVarOq.kq(it.next());
            }
        }
        if (c0045kq.rhi != null) {
            Bundle unused = c0045kq.rhi;
        }
        Set unused2 = c0045kq.csi;
        this.oq = kqVarOq.kq();
    }

    public static void kq(csi csiVar) {
        kq = csiVar;
    }
}
