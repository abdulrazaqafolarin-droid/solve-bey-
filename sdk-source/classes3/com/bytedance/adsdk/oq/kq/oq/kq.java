package com.bytedance.adsdk.oq.kq.oq;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public abstract class kq<K, A> {
    protected com.bytedance.adsdk.oq.rjo.oq<A> bob;
    private final bob<K> csi;
    final List<InterfaceC0012kq> kq = new ArrayList(1);
    private boolean fou = false;
    protected float oq = 0.0f;
    private A rhi = null;
    private float rjo = -1.0f;
    private float syt = -1.0f;

    public interface bob<T> {
        float bob();

        float fou();

        boolean kq();

        boolean kq(float f);

        com.bytedance.adsdk.oq.rjo.kq<T> oq();

        boolean oq(float f);
    }

    public static final class csi<T> implements bob<T> {
        private final com.bytedance.adsdk.oq.rjo.kq<T> kq;
        private float oq = -1.0f;

        public csi(List<? extends com.bytedance.adsdk.oq.rjo.kq<T>> list) {
            this.kq = list.get(0);
        }

        @Override // com.bytedance.adsdk.oq.kq.oq.kq.bob
        public float bob() {
            return this.kq.bob();
        }

        @Override // com.bytedance.adsdk.oq.kq.oq.kq.bob
        public float fou() {
            return this.kq.fou();
        }

        @Override // com.bytedance.adsdk.oq.kq.oq.kq.bob
        public boolean kq() {
            return false;
        }

        @Override // com.bytedance.adsdk.oq.kq.oq.kq.bob
        public com.bytedance.adsdk.oq.rjo.kq<T> oq() {
            return this.kq;
        }

        @Override // com.bytedance.adsdk.oq.kq.oq.kq.bob
        public boolean kq(float f) {
            return !this.kq.csi();
        }

        @Override // com.bytedance.adsdk.oq.kq.oq.kq.bob
        public boolean oq(float f) {
            if (this.oq == f) {
                return true;
            }
            this.oq = f;
            return false;
        }
    }

    public static final class fou<T> implements bob<T> {
        private final List<? extends com.bytedance.adsdk.oq.rjo.kq<T>> kq;
        private com.bytedance.adsdk.oq.rjo.kq<T> bob = null;
        private float fou = -1.0f;
        private com.bytedance.adsdk.oq.rjo.kq<T> oq = bob(0.0f);

        public fou(List<? extends com.bytedance.adsdk.oq.rjo.kq<T>> list) {
            this.kq = list;
        }

        private com.bytedance.adsdk.oq.rjo.kq<T> bob(float f) {
            List<? extends com.bytedance.adsdk.oq.rjo.kq<T>> list = this.kq;
            com.bytedance.adsdk.oq.rjo.kq<T> kqVar = list.get(list.size() - 1);
            if (f >= kqVar.bob()) {
                return kqVar;
            }
            for (int size = this.kq.size() - 2; size > 0; size--) {
                com.bytedance.adsdk.oq.rjo.kq<T> kqVar2 = this.kq.get(size);
                if (this.oq != kqVar2 && kqVar2.kq(f)) {
                    return kqVar2;
                }
            }
            return this.kq.get(0);
        }

        @Override // com.bytedance.adsdk.oq.kq.oq.kq.bob
        public float fou() {
            List<? extends com.bytedance.adsdk.oq.rjo.kq<T>> list = this.kq;
            return list.get(list.size() - 1).fou();
        }

        @Override // com.bytedance.adsdk.oq.kq.oq.kq.bob
        public boolean kq() {
            return false;
        }

        @Override // com.bytedance.adsdk.oq.kq.oq.kq.bob
        public com.bytedance.adsdk.oq.rjo.kq<T> oq() {
            return this.oq;
        }

        @Override // com.bytedance.adsdk.oq.kq.oq.kq.bob
        public boolean kq(float f) {
            if (this.oq.kq(f)) {
                return !this.oq.csi();
            }
            this.oq = bob(f);
            return true;
        }

        @Override // com.bytedance.adsdk.oq.kq.oq.kq.bob
        public boolean oq(float f) {
            com.bytedance.adsdk.oq.rjo.kq<T> kqVar = this.bob;
            com.bytedance.adsdk.oq.rjo.kq<T> kqVar2 = this.oq;
            if (kqVar == kqVar2 && this.fou == f) {
                return true;
            }
            this.bob = kqVar2;
            this.fou = f;
            return false;
        }

        @Override // com.bytedance.adsdk.oq.kq.oq.kq.bob
        public float bob() {
            return this.kq.get(0).bob();
        }
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.oq.kq.oq.kq$kq, reason: collision with other inner class name */
    public interface InterfaceC0012kq {
        void kq();
    }

    public static final class oq<T> implements bob<T> {
        private oq() {
        }

        @Override // com.bytedance.adsdk.oq.kq.oq.kq.bob
        public float bob() {
            return 0.0f;
        }

        @Override // com.bytedance.adsdk.oq.kq.oq.kq.bob
        public float fou() {
            return 1.0f;
        }

        @Override // com.bytedance.adsdk.oq.kq.oq.kq.bob
        public boolean kq() {
            return true;
        }

        @Override // com.bytedance.adsdk.oq.kq.oq.kq.bob
        public com.bytedance.adsdk.oq.rjo.kq<T> oq() {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.bytedance.adsdk.oq.kq.oq.kq.bob
        public boolean kq(float f) {
            return false;
        }

        @Override // com.bytedance.adsdk.oq.kq.oq.kq.bob
        public boolean oq(float f) {
            throw new IllegalStateException("not implemented");
        }
    }

    public kq(List<? extends com.bytedance.adsdk.oq.rjo.kq<K>> list) {
        this.csi = kq(list);
    }

    private float dgq() {
        if (this.rjo == -1.0f) {
            this.rjo = this.csi.bob();
        }
        return this.rjo;
    }

    public com.bytedance.adsdk.oq.rjo.kq<K> bob() {
        com.bytedance.adsdk.oq.csi.kq("BaseKeyframeAnimation#getCurrentKeyframe");
        com.bytedance.adsdk.oq.rjo.kq<K> kqVarOq = this.csi.oq();
        com.bytedance.adsdk.oq.csi.oq("BaseKeyframeAnimation#getCurrentKeyframe");
        return kqVarOq;
    }

    public float csi() {
        com.bytedance.adsdk.oq.rjo.kq<K> kqVarBob = bob();
        if (kqVarBob == null || kqVarBob.csi()) {
            return 0.0f;
        }
        return kqVarBob.bob.getInterpolation(fou());
    }

    public float fou() {
        if (this.fou) {
            return 0.0f;
        }
        com.bytedance.adsdk.oq.rjo.kq<K> kqVarBob = bob();
        if (kqVarBob.csi()) {
            return 0.0f;
        }
        return (this.oq - kqVarBob.bob()) / (kqVarBob.fou() - kqVarBob.bob());
    }

    public abstract A kq(com.bytedance.adsdk.oq.rjo.kq<K> kqVar, float f);

    public void kq() {
        this.fou = true;
    }

    public void oq() {
        for (int i = 0; i < this.kq.size(); i++) {
            this.kq.get(i).kq();
        }
    }

    public float rhi() {
        if (this.syt == -1.0f) {
            this.syt = this.csi.fou();
        }
        return this.syt;
    }

    public A rjo() {
        float fFou = fou();
        if (this.bob == null && this.csi.oq(fFou)) {
            return this.rhi;
        }
        com.bytedance.adsdk.oq.rjo.kq<K> kqVarBob = bob();
        Interpolator interpolator = kqVarBob.fou;
        A aKq = (interpolator == null || kqVarBob.csi == null) ? kq(kqVarBob, csi()) : kq(kqVarBob, fFou, interpolator.getInterpolation(fFou), kqVarBob.csi.getInterpolation(fFou));
        this.rhi = aKq;
        return aKq;
    }

    public float syt() {
        return this.oq;
    }

    public void kq(InterfaceC0012kq interfaceC0012kq) {
        this.kq.add(interfaceC0012kq);
    }

    public void kq(float f) {
        if (this.csi.kq()) {
            return;
        }
        if (f < dgq()) {
            f = dgq();
        } else if (f > rhi()) {
            f = rhi();
        }
        if (f == this.oq) {
            return;
        }
        this.oq = f;
        if (this.csi.kq(f)) {
            oq();
        }
    }

    public A kq(com.bytedance.adsdk.oq.rjo.kq<K> kqVar, float f, float f2, float f3) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    private static <T> bob<T> kq(List<? extends com.bytedance.adsdk.oq.rjo.kq<T>> list) {
        if (list.isEmpty()) {
            return new oq();
        }
        if (list.size() == 1) {
            return new csi(list);
        }
        return new fou(list);
    }
}
