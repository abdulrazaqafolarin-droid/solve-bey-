package com.bykv.vk.openvk.kq.kq.oq.kq.oq;

import android.content.Context;
import com.bytedance.sdk.component.oq.kq.nze;
import com.bytedance.sdk.component.oq.kq.suf;
import com.bytedance.sdk.component.oq.kq.ubx;
import com.bytedance.sdk.component.oq.kq.vvw;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq {
    public Context a;
    public com.bykv.vk.openvk.kq.kq.kq.bob.bob b;
    public File d;
    public File e;
    public volatile boolean c = false;
    public final List<com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq> f = new ArrayList();
    public volatile boolean g = false;

    public oq(Context context, com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar) {
        this.d = null;
        this.e = null;
        this.a = context;
        this.b = bobVar;
        this.d = com.bykv.vk.openvk.kq.kq.oq.fou.oq.oq(bobVar.csi(), bobVar.sns());
        this.e = com.bykv.vk.openvk.kq.kq.oq.fou.oq.bob(bobVar.csi(), bobVar.sns());
    }

    public final void a() {
        ubx.kq kqVarOq = com.bykv.vk.openvk.kq.kq.kq.bob.fou() != null ? com.bykv.vk.openvk.kq.kq.kq.bob.fou().oq() : new ubx.kq("v_preload");
        long jGm = this.b.gm();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        kqVarOq.kq(jGm, timeUnit).oq(this.b.fax(), timeUnit).bob(this.b.mq(), timeUnit);
        ubx ubxVarKq = kqVarOq.kq();
        vvw.kq kqVar = new vvw.kq();
        final long length = this.d.length();
        int iRhi = this.b.rhi();
        boolean zWki = this.b.wki();
        int iFou = this.b.fou();
        if (iFou > 0) {
            if (iFou >= this.b.vvw()) {
                zWki = true;
            } else {
                iRhi = iFou;
            }
        }
        kqVar.kq("videoPreload").kq(6);
        if (zWki) {
            kqVar.kq("RANGE", "bytes=" + length + "-").oq(this.b.mxq()).kq().oq();
        } else {
            kqVar.kq("RANGE", "bytes=" + length + "-" + iRhi).oq(this.b.mxq()).kq().oq();
        }
        ubxVarKq.kq(kqVar.oq()).kq(new com.bytedance.sdk.component.oq.kq.bob() { // from class: com.bykv.vk.openvk.kq.kq.oq.kq.oq.oq.1
            @Override // com.bytedance.sdk.component.oq.kq.bob
            public void kq(com.bytedance.sdk.component.oq.kq.oq oqVar, IOException iOException) {
                oq oqVar2 = oq.this;
                oqVar2.i(oqVar2.b, 601, iOException.getMessage());
                bob.kq(oq.this.b);
            }

            /* JADX WARN: Code duplicated, block: B:63:0x015e A[Catch: all -> 0x0163, TryCatch #2 {all -> 0x0163, blocks: (B:61:0x0151, B:63:0x015e, B:66:0x0165), top: B:73:0x0151 }] */
            @Override // com.bytedance.sdk.component.oq.kq.bob
            public void kq(com.bytedance.sdk.component.oq.kq.oq oqVar, suf sufVar) throws IOException {
                int iBob;
                InputStream inputStreamBob;
                RandomAccessFile randomAccessFile;
                nze nzeVarRhi;
                long jKq;
                long j = length;
                nze nzeVar = null;
                nzeVar = null;
                randomAccessFile = null;
                randomAccessFile = null;
                nzeVar = null;
                RandomAccessFile randomAccessFile2 = null;
                if (sufVar != null) {
                    try {
                        boolean zFou = sufVar.fou();
                        if (!zFou) {
                            oq oqVar2 = oq.this;
                            oqVar2.i(oqVar2.b, sufVar.bob(), sufVar.csi());
                            oq.this.m(null);
                            oq.this.m(null);
                            oq.this.m(nzeVar);
                        }
                        nzeVarRhi = sufVar.rhi();
                        try {
                            nzeVarRhi = sufVar.rhi();
                            if (!zFou || nzeVarRhi == null) {
                                inputStreamBob = null;
                                jKq = 0;
                            } else {
                                jKq = length + nzeVarRhi.kq();
                                inputStreamBob = nzeVarRhi.bob();
                            }
                            try {
                                if (inputStreamBob == null) {
                                    oq oqVar3 = oq.this;
                                    oqVar3.i(oqVar3.b, sufVar.bob(), sufVar.csi());
                                } else {
                                    randomAccessFile = new RandomAccessFile(oq.this.d, "rw");
                                    try {
                                        int iRjo = com.bykv.vk.openvk.kq.kq.oq.kq.rjo();
                                        byte[] bArr = new byte[iRjo];
                                        int i = 0;
                                        long j2 = 0;
                                        while (true) {
                                            int i2 = inputStreamBob.read(bArr, i, iRjo - i);
                                            if (i2 != -1) {
                                                if (oq.this.c) {
                                                    oq oqVar4 = oq.this;
                                                    oqVar4.o(oqVar4.b, sufVar.bob());
                                                    oq.this.m(randomAccessFile);
                                                } else {
                                                    i += i2;
                                                    j2 += (long) i2;
                                                    if (j2 % ((long) iRjo) == 0 || j2 == jKq - length) {
                                                        com.bykv.vk.openvk.kq.kq.oq.fou.oq.kq(randomAccessFile, bArr, Long.valueOf(j).intValue(), i, oq.this.b.sns());
                                                        j += (long) i;
                                                        i = 0;
                                                    }
                                                }
                                            } else {
                                                if (oq.this.b.wki() && jKq == oq.this.d.length()) {
                                                    oq.this.c();
                                                }
                                                oq oqVar5 = oq.this;
                                                oqVar5.h(oqVar5.b, sufVar.bob());
                                                randomAccessFile2 = randomAccessFile;
                                            }
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        nzeVar = nzeVarRhi;
                                        iBob = 601;
                                        try {
                                            oq.this.e();
                                            oq oqVar6 = oq.this;
                                            com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar = oqVar6.b;
                                            if (sufVar != null) {
                                                iBob = sufVar.bob();
                                            }
                                            oqVar6.i(bobVar, iBob, th.getMessage());
                                            oq.this.m(randomAccessFile);
                                            oq.this.m(inputStreamBob);
                                            oq.this.m(nzeVar);
                                        } finally {
                                            oq.this.m(randomAccessFile);
                                            oq.this.m(inputStreamBob);
                                            oq.this.m(nzeVar);
                                            oq.this.m(sufVar);
                                            oq.this.b.mxq();
                                            oq.this.b.rhi();
                                            bob.kq(oq.this.b);
                                        }
                                    }
                                }
                                oq.this.m(randomAccessFile2);
                            } catch (Throwable th2) {
                                th = th2;
                                randomAccessFile = randomAccessFile2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            inputStreamBob = null;
                            randomAccessFile = null;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        inputStreamBob = null;
                        randomAccessFile = null;
                    }
                } else {
                    try {
                        oq oqVar7 = oq.this;
                        iBob = 601;
                        try {
                            oqVar7.i(oqVar7.b, 601, "Network link failed.");
                            nzeVarRhi = null;
                            inputStreamBob = null;
                            oq.this.m(randomAccessFile2);
                        } catch (Throwable th5) {
                            th = th5;
                            inputStreamBob = null;
                            randomAccessFile = null;
                            oq.this.e();
                            oq oqVar8 = oq.this;
                            com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar2 = oqVar8.b;
                            if (sufVar != null) {
                                iBob = sufVar.bob();
                            }
                            oqVar8.i(bobVar2, iBob, th.getMessage());
                            oq.this.m(randomAccessFile);
                            oq.this.m(inputStreamBob);
                            oq.this.m(nzeVar);
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        iBob = 601;
                    }
                }
                oq.this.m(inputStreamBob);
                oq.this.m(nzeVarRhi);
            }
        });
    }

    public final void c() {
        try {
            if (this.d.renameTo(this.e)) {
                return;
            }
            throw new IOException("Error renaming file " + this.d + " to " + this.e + " for completion!");
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public final void e() {
        try {
            this.e.delete();
            this.d.delete();
        } catch (Throwable unused) {
        }
    }

    public final void h(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar, int i) {
        synchronized (com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq.class) {
            try {
                for (com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq interfaceC0004kq : this.f) {
                    if (interfaceC0004kq != null) {
                        interfaceC0004kq.kq(bobVar, i);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar, int i, String str) {
        synchronized (com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq.class) {
            try {
                for (com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq interfaceC0004kq : this.f) {
                    if (interfaceC0004kq != null) {
                        interfaceC0004kq.kq(bobVar, i, str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void kq(com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq interfaceC0004kq) {
        if (this.g) {
            synchronized (com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq.class) {
                this.f.add(interfaceC0004kq);
            }
            return;
        }
        this.f.add(interfaceC0004kq);
        if (q()) {
            this.b.syt(1);
            h(this.b, 200);
            bob.kq(this.b);
        } else {
            this.g = true;
            this.b.syt(0);
            a();
        }
    }

    public final void m(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public final void o(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar, int i) {
        synchronized (com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq.class) {
            try {
                for (com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq interfaceC0004kq : this.f) {
                    if (interfaceC0004kq != null) {
                        interfaceC0004kq.oq(bobVar, i);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean q() {
        if (this.e.exists()) {
            return true;
        }
        if (!this.b.wki()) {
            if (this.d.length() >= this.b.rhi()) {
                return true;
            }
            if (this.b.fou() > 0 && this.d.length() >= this.b.fou()) {
                return true;
            }
        }
        return false;
    }

    public com.bykv.vk.openvk.kq.kq.kq.bob.bob kq() {
        return this.b;
    }

    public void kq(boolean z2) {
        this.c = z2;
    }
}
