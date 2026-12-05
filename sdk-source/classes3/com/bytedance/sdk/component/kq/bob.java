package com.bytedance.sdk.component.kq;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public abstract class bob<P, R> extends com.bytedance.sdk.component.kq.oq<P, R> {
    private csi bob;
    private boolean kq = true;
    private kq oq;

    public interface kq {
        void kq(Object obj);

        void kq(Throwable th);
    }

    public interface oq {
        bob kq();
    }

    private boolean rhi() {
        if (this.kq) {
            return true;
        }
        syt.kq(new IllegalStateException("Jsb async call already finished: " + kq() + ", hashcode: " + hashCode()));
        return false;
    }

    public final void bob() {
        kq((Throwable) null);
    }

    public void csi() {
        fou();
    }

    public void fou() {
        this.kq = false;
        this.bob = null;
    }

    @Override // com.bytedance.sdk.component.kq.oq
    public /* bridge */ /* synthetic */ String kq() {
        return super.kq();
    }

    public abstract void kq(P p2, csi csiVar) throws Exception;

    public final void kq(R r2) {
        if (rhi()) {
            this.oq.kq(r2);
            fou();
        }
    }

    public final void kq(Throwable th) {
        if (rhi()) {
            this.oq.kq(th);
            fou();
        }
    }

    public void kq(P p2, csi csiVar, kq kqVar) throws Exception {
        this.bob = csiVar;
        this.oq = kqVar;
        kq(p2, csiVar);
    }
}
