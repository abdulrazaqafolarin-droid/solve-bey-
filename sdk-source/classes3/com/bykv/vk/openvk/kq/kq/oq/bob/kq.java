package com.bykv.vk.openvk.kq.kq.oq.bob;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public abstract class kq implements bob {
    public bob.csi a;
    public bob.oq b;
    public bob.kq c;
    public bob.rhi d;
    public bob.rjo e;
    public bob.InterfaceC0007bob f;
    public bob.fou g;
    protected boolean kq = false;

    public final void bob() {
        try {
            bob.oq oqVar = this.b;
            if (oqVar != null) {
                oqVar.kq(this);
            }
        } catch (Throwable unused) {
        }
    }

    public final void fou() {
        try {
            bob.rhi rhiVar = this.d;
            if (rhiVar != null) {
                rhiVar.bob(this);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob
    public final void kq(bob.csi csiVar) {
        this.a = csiVar;
    }

    public final void oq() {
        try {
            bob.csi csiVar = this.a;
            if (csiVar != null) {
                csiVar.oq(this);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob
    public final void kq(bob.oq oqVar) {
        this.b = oqVar;
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob
    public final void kq(bob.kq kqVar) {
        this.c = kqVar;
    }

    public final boolean oq(int i, int i2) {
        try {
            bob.fou fouVar = this.g;
            return fouVar != null && fouVar.oq(this, i, i2);
        } catch (Throwable unused) {
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob
    public final void kq(bob.rhi rhiVar) {
        this.d = rhiVar;
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob
    public final void kq(bob.InterfaceC0007bob interfaceC0007bob) {
        this.f = interfaceC0007bob;
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob
    public final void kq(bob.fou fouVar) {
        this.g = fouVar;
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob
    public final void kq(bob.rjo rjoVar) {
        this.e = rjoVar;
    }

    public void kq() {
        this.a = null;
        this.c = null;
        this.b = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
    }

    public final void kq(int i) {
        try {
            bob.kq kqVar = this.c;
            if (kqVar != null) {
                kqVar.kq(this, i);
            }
        } catch (Throwable unused) {
        }
    }

    public final void kq(int i, int i2, int i3, int i4) {
        try {
            bob.rjo rjoVar = this.e;
            if (rjoVar != null) {
                rjoVar.kq(this, i, i2, i3, i4);
            }
        } catch (Throwable unused) {
        }
    }

    public final boolean kq(int i, int i2) {
        try {
            bob.InterfaceC0007bob interfaceC0007bob = this.f;
            return interfaceC0007bob != null && interfaceC0007bob.kq(this, i, i2);
        } catch (Throwable unused) {
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob
    public void kq(boolean z2) {
        this.kq = z2;
    }
}
