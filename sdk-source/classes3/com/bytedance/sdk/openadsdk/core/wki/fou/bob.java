package com.bytedance.sdk.openadsdk.core.wki.fou;

import com.bykv.vk.openvk.kq.kq.oq.bob.fou;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob extends fou {
    private final kq fou;
    private final List<oq> kq = Collections.synchronizedList(new ArrayList());
    private int oq = 1;
    private int bob = 1;

    public interface oq extends com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq {
        void kq(int i, int i2);
    }

    public bob() {
        kq kqVar = new kq();
        this.fou = kqVar;
        super.kq(kqVar);
        kq(500);
    }

    public static /* synthetic */ int kq(bob bobVar) {
        int i = bobVar.bob;
        bobVar.bob = i + 1;
        return i;
    }

    public int mq() {
        return this.bob;
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.fou
    public long sns() {
        return super.sns() * ((long) this.oq);
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.fou
    public long wcx() {
        long jWcx = super.wcx();
        return this.oq == 1 ? jWcx : jWcx + (((long) (this.bob - 1)) * super.sns());
    }

    public class kq implements com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq {
        private kq() {
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
        public void bob(com.bykv.vk.openvk.kq.kq.kq.kq kqVar) {
            Iterator it = bob.this.kq.iterator();
            while (it.hasNext()) {
                ((oq) it.next()).bob(kqVar);
            }
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
        public void csi(com.bykv.vk.openvk.kq.kq.kq.kq kqVar) {
            Iterator it = bob.this.kq.iterator();
            while (it.hasNext()) {
                ((oq) it.next()).csi(kqVar);
            }
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
        public void fou(com.bykv.vk.openvk.kq.kq.kq.kq kqVar) {
            Iterator it = bob.this.kq.iterator();
            while (it.hasNext()) {
                ((oq) it.next()).fou(kqVar);
            }
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
        public void kq(com.bykv.vk.openvk.kq.kq.kq.kq kqVar) {
            bob.kq(bob.this);
            if (bob.this.bob > bob.this.oq) {
                Iterator it = bob.this.kq.iterator();
                while (it.hasNext()) {
                    ((oq) it.next()).kq(kqVar);
                }
            } else {
                Iterator it2 = bob.this.kq.iterator();
                while (it2.hasNext()) {
                    ((oq) it2.next()).kq(bob.this.bob, bob.this.oq);
                }
                bob.this.dgq();
            }
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
        public void oq(com.bykv.vk.openvk.kq.kq.kq.kq kqVar) {
            Iterator it = bob.this.kq.iterator();
            while (it.hasNext()) {
                ((oq) it.next()).oq(kqVar);
            }
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
        public void oq(com.bykv.vk.openvk.kq.kq.kq.kq kqVar, int i) {
            Iterator it = bob.this.kq.iterator();
            while (it.hasNext()) {
                ((oq) it.next()).oq(kqVar, i);
            }
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
        public void kq(com.bykv.vk.openvk.kq.kq.kq.kq kqVar, long j) {
            Iterator it = bob.this.kq.iterator();
            while (it.hasNext()) {
                ((oq) it.next()).kq(kqVar, j);
            }
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
        public void kq(com.bykv.vk.openvk.kq.kq.kq.kq kqVar, com.bykv.vk.openvk.kq.kq.kq.bob.kq kqVar2) {
            Iterator it = bob.this.kq.iterator();
            while (it.hasNext()) {
                ((oq) it.next()).kq(kqVar, kqVar2);
            }
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
        public void kq(com.bykv.vk.openvk.kq.kq.kq.kq kqVar, boolean z2) {
            Iterator it = bob.this.kq.iterator();
            while (it.hasNext()) {
                ((oq) it.next()).kq(kqVar, z2);
            }
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
        public void kq(com.bykv.vk.openvk.kq.kq.kq.kq kqVar, int i, int i2) {
            Iterator it = bob.this.kq.iterator();
            while (it.hasNext()) {
                ((oq) it.next()).kq(kqVar, i, i2);
            }
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
        public void kq(com.bykv.vk.openvk.kq.kq.kq.kq kqVar, int i, int i2, int i3) {
            Iterator it = bob.this.kq.iterator();
            while (it.hasNext()) {
                ((oq) it.next()).kq(kqVar, i, i2, i3);
            }
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
        public void kq(com.bykv.vk.openvk.kq.kq.kq.kq kqVar, int i) {
            Iterator it = bob.this.kq.iterator();
            while (it.hasNext()) {
                ((oq) it.next()).kq(kqVar, i);
            }
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
        public void kq(com.bykv.vk.openvk.kq.kq.kq.kq kqVar, long j, long j2) {
            Iterator it = bob.this.kq.iterator();
            while (it.hasNext()) {
                ((oq) it.next()).kq(kqVar, j, j2);
            }
        }
    }

    public void bob(int i) {
        this.oq = Math.max(1, i);
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.fou
    public void kq(com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq interfaceC0006kq) {
        if (!(interfaceC0006kq instanceof oq)) {
            super.kq(interfaceC0006kq);
        } else {
            if (this.kq.contains(interfaceC0006kq)) {
                return;
            }
            this.kq.add((oq) interfaceC0006kq);
        }
    }
}
