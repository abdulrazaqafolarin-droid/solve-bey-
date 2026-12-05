package com.bykv.vk.openvk.kq.kq.oq.kq.kq;

import com.bytedance.sdk.component.oq.kq.nze;
import com.bytedance.sdk.component.oq.kq.suf;
import com.bytedance.sdk.component.oq.kq.ubx;
import com.bytedance.sdk.component.oq.kq.vvw;
import com.bytedance.sdk.component.utils.fax;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.SocketTimeoutException;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq implements bob {
    public boolean a;
    public File d;
    public File e;
    public long f;
    public RandomAccessFile k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.bykv.vk.openvk.kq.kq.kq.bob.bob f166l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile long f167m;
    public volatile long b = -2147483648L;
    public final Object c = new Object();
    public volatile long g = -1;
    public volatile int h = -100;
    public volatile boolean i = false;
    public volatile boolean j = false;

    public oq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar) {
        this.f = 0L;
        this.k = null;
        this.f166l = bobVar;
        try {
            String strCsi = bobVar.csi();
            String strSns = bobVar.sns();
            this.d = com.bykv.vk.openvk.kq.kq.oq.fou.oq.oq(strCsi, strSns);
            this.e = com.bykv.vk.openvk.kq.kq.oq.fou.oq.bob(strCsi, strSns);
            if (f()) {
                this.k = new RandomAccessFile(this.e, "r");
            } else {
                this.k = new RandomAccessFile(this.d, "rw");
            }
            if (!f()) {
                this.f = this.d.length();
                kq();
            }
            this.a = com.bykv.vk.openvk.kq.kq.oq.kq.rhi() == 2;
        } catch (Throwable unused) {
            bobVar.mxq();
        }
    }

    public final long b() {
        return f() ? this.e.length() : this.d.length();
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.kq.kq.bob
    public long bob() throws IOException {
        if (f()) {
            this.b = this.e.length();
        } else {
            synchronized (this.c) {
                int i = 0;
                while (this.b == -2147483648L && !this.i) {
                    try {
                        i += 15;
                        try {
                            this.c.wait(5L);
                            if (i > 20000) {
                                return -1L;
                            }
                        } catch (InterruptedException unused) {
                            throw new IOException("total length InterruptException");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        return this.b;
    }

    public final boolean f() {
        return this.e.exists();
    }

    public final void h(int i, String str) {
        JSONObject jSONObjectBob;
        this.j = false;
        this.h = i;
        this.b = this.g;
        fax.oq("CSJ_MediaDLPlay", "handleFailResponse: ", Integer.valueOf(i), " ", str);
        com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar = this.f166l;
        if (bobVar == null || !bobVar.kq() || (jSONObjectBob = this.f166l.bob()) == null) {
            return;
        }
        try {
            jSONObjectBob.put("error_real_code", i);
            jSONObjectBob.put("error_real_msg", str);
        } catch (Throwable th) {
            fax.kq("CSJ_MediaDLPlay", "handleFailResponse: ", th);
        }
    }

    public void kq() {
        ubx.kq kqVarOq = com.bykv.vk.openvk.kq.kq.kq.bob.fou() != null ? com.bykv.vk.openvk.kq.kq.kq.bob.fou().oq() : new ubx.kq("v_cache");
        long jGm = this.f166l.gm();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        kqVarOq.kq(jGm, timeUnit).oq(this.f166l.fax(), timeUnit).bob(this.f166l.mq(), timeUnit);
        ubx ubxVarKq = kqVarOq.kq();
        this.f166l.sns();
        ubxVarKq.kq(new vvw.kq().kq("RANGE", "bytes=" + this.f + "-").oq(this.f166l.mxq()).kq().kq("videoLoadWhenPlaying").kq(9).oq()).kq(new com.bytedance.sdk.component.oq.kq.bob() { // from class: com.bykv.vk.openvk.kq.kq.oq.kq.kq.oq.1
            @Override // com.bytedance.sdk.component.oq.kq.bob
            public void kq(com.bytedance.sdk.component.oq.kq.oq oqVar, IOException iOException) {
                oq.this.h(30000, iOException.getMessage());
            }

            /* JADX WARN: Code duplicated, block: B:85:0x01d0 A[Catch: all -> 0x01f7, TryCatch #1 {all -> 0x01f7, blocks: (B:83:0x01cb, B:85:0x01d0, B:86:0x01d3, B:88:0x01de, B:90:0x01f2), top: B:100:0x01cb }] */
            @Override // com.bytedance.sdk.component.oq.kq.bob
            public void kq(com.bytedance.sdk.component.oq.kq.oq oqVar, suf sufVar) throws IOException {
                nze nzeVarRhi;
                long length;
                long j;
                if (sufVar == null) {
                    oq.this.h(30002, "response is empty");
                    return;
                }
                InputStream inputStreamBob = null;
                try {
                    oq.this.j = sufVar.fou();
                    if (oq.this.j) {
                        nzeVarRhi = sufVar.rhi();
                        try {
                            if (oq.this.j && nzeVarRhi != null) {
                                oq.this.b = nzeVarRhi.kq() + oq.this.f;
                                inputStreamBob = nzeVarRhi.bob();
                            }
                            if (inputStreamBob == null) {
                                oq.this.h(30003, "input_stream is empty");
                                if (inputStreamBob != null) {
                                    try {
                                        inputStreamBob.close();
                                    } catch (Throwable unused) {
                                        return;
                                    }
                                }
                                if (nzeVarRhi != null) {
                                    nzeVarRhi.close();
                                }
                                sufVar.close();
                                if (oq.this.j && oq.this.d.length() == oq.this.b) {
                                    oq.this.o();
                                    return;
                                }
                                return;
                            }
                            int iRjo = com.bykv.vk.openvk.kq.kq.oq.kq.rjo();
                            byte[] bArr = new byte[iRjo];
                            long j2 = oq.this.f;
                            long unused2 = oq.this.b;
                            long unused3 = oq.this.f;
                            oq.this.f166l.mxq();
                            long j3 = 0;
                            long j4 = 0;
                            int i = 0;
                            while (true) {
                                int i2 = inputStreamBob.read(bArr, i, iRjo - i);
                                if (i2 == -1) {
                                    break;
                                }
                                i += i2;
                                j4 += (long) i2;
                                boolean z2 = j4 % ((long) iRjo) == j3 || j4 == oq.this.b - oq.this.f;
                                long unused4 = oq.this.b;
                                StringBuilder sb = new StringBuilder();
                                sb.append(j4);
                                sb.append(", waitingAtPost=");
                                long unused5 = oq.this.f167m;
                                if (z2) {
                                    synchronized (oq.this.c) {
                                        try {
                                            com.bykv.vk.openvk.kq.kq.oq.fou.oq.kq(oq.this.k, bArr, Long.valueOf(j2).intValue(), i, oq.this.f166l.sns());
                                            if (oq.this.a && oq.this.f167m > -1 && oq.this.f + j4 >= oq.this.f167m) {
                                                oq.this.c.notify();
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                    j2 += (long) i;
                                    i = 0;
                                }
                                j3 = 0;
                            }
                            long unused6 = oq.this.f;
                            long unused7 = oq.this.b;
                            long unused8 = oq.this.b;
                            long unused9 = oq.this.f;
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                oq.this.h(30001, th.getMessage());
                                if (inputStreamBob != null) {
                                    try {
                                        inputStreamBob.close();
                                    } catch (Throwable unused10) {
                                        return;
                                    }
                                }
                                if (nzeVarRhi != null) {
                                    nzeVarRhi.close();
                                }
                                sufVar.close();
                                if (oq.this.j) {
                                    if (length == j) {
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            } finally {
                                if (inputStreamBob != null) {
                                    try {
                                        inputStreamBob.close();
                                        if (nzeVarRhi != null) {
                                            nzeVarRhi.close();
                                        }
                                        sufVar.close();
                                        if (oq.this.j && oq.this.d.length() == oq.this.b) {
                                            oq.this.o();
                                        }
                                    } catch (Throwable unused11) {
                                    }
                                } else {
                                    if (nzeVarRhi != null) {
                                        nzeVarRhi.close();
                                    }
                                    sufVar.close();
                                    if (oq.this.j) {
                                        oq.this.o();
                                    }
                                }
                            }
                        }
                    } else {
                        oq.this.h(sufVar.bob(), sufVar.csi());
                        nzeVarRhi = null;
                    }
                    if (inputStreamBob != null) {
                        try {
                            inputStreamBob.close();
                        } catch (Throwable unused12) {
                            return;
                        }
                    }
                    if (nzeVarRhi != null) {
                        nzeVarRhi.close();
                    }
                    sufVar.close();
                    if (oq.this.j && oq.this.d.length() == oq.this.b) {
                        oq.this.o();
                    }
                } catch (Throwable th3) {
                    th = th3;
                    nzeVarRhi = null;
                }
            }
        });
    }

    public final void o() throws IOException {
        synchronized (this.c) {
            if (f()) {
                this.f166l.mxq();
                this.f166l.sns();
                return;
            }
            try {
                if (!this.d.renameTo(this.e)) {
                    throw new IOException("Error renaming file " + this.d + " to " + this.e + " for completion!");
                }
                RandomAccessFile randomAccessFile = this.k;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.k = new RandomAccessFile(this.e, "rw");
                this.f166l.sns();
                this.f166l.mxq();
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.kq.kq.bob
    public void oq() {
        try {
            if (!this.i) {
                this.k.close();
            }
            File file = this.d;
            if (file != null) {
                file.setLastModified(System.currentTimeMillis());
            }
            File file2 = this.e;
            if (file2 != null) {
                file2.setLastModified(System.currentTimeMillis());
            }
        } catch (Throwable unused) {
        }
        this.i = true;
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.kq.kq.bob
    public int kq(long j, byte[] bArr, int i, int i2) throws IOException {
        try {
            if (j == this.b) {
                return -1;
            }
            int i3 = 0;
            int i4 = 0;
            while (!this.i) {
                synchronized (this.c) {
                    try {
                        if (j < b()) {
                            this.k.seek(j);
                            i4 = this.k.read(bArr, i, i2);
                        } else {
                            i3 += 33;
                            this.f167m = j;
                            this.c.wait(33L);
                            this.f167m = -1L;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i4 > 0) {
                    return i4;
                }
                com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar = this.f166l;
                if (bobVar != null && bobVar.kq() && this.h != -100 && (!this.j || this.b == this.g)) {
                    throw new IOException();
                }
                if (i3 >= 20000) {
                    throw new SocketTimeoutException();
                }
            }
            return -1;
        } catch (Throwable th2) {
            if (th2 instanceof IOException) {
                throw th2;
            }
            throw new IOException();
        }
    }
}
