package com.bytedance.sdk.component.csi.bob.kq.kq;

import android.util.Log;
import com.blankj.utilcode.constant.MemoryConstants;
import com.bytedance.sdk.component.utils.nn;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq implements com.bytedance.sdk.component.csi.bob {
    private long kq;
    private kq oq;

    public oq(File file, long j, ExecutorService executorService) {
        this.kq = j;
        try {
            this.oq = kq.kq(file, 20210302, 1, j, executorService);
        } catch (IOException e) {
            Log.w("LruCountDiskCache", e.toString());
        }
    }

    @Override // com.bytedance.sdk.component.csi.kq
    /* JADX INFO: renamed from: bob, reason: merged with bridge method [inline-methods] */
    public boolean oq(String str) {
        try {
            try {
                kq.bob bobVarKq = this.oq.kq(str);
                boolean z2 = bobVarKq != null;
                nn.kq(bobVarKq);
                return z2;
            } catch (IOException e) {
                Log.w("LruCountDiskCache", e.getMessage());
                nn.kq(null);
                return false;
            }
        } catch (Throwable th) {
            nn.kq(null);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // com.bytedance.sdk.component.csi.kq
    /* JADX INFO: renamed from: oq, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public byte[] kq(String str) throws Throwable {
        ?? r7;
        ByteArrayOutputStream byteArrayOutputStream;
        kq kqVar = this.oq;
        ?? r1 = 0;
        if (kqVar != null) {
            try {
                if (str != 0) {
                    try {
                        kq.bob bobVarKq = kqVar.kq((String) str);
                        if (bobVarKq == null) {
                            nn.kq(null);
                            nn.kq(null);
                            return null;
                        }
                        str = bobVarKq.kq(0);
                        if (str != 0) {
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    byte[] bArr = new byte[MemoryConstants.KB];
                                    while (true) {
                                        int i = str.read(bArr);
                                        if (i == -1) {
                                            break;
                                        }
                                        byteArrayOutputStream.write(bArr, 0, i);
                                    }
                                } catch (IOException e) {
                                    e = e;
                                    r7 = str;
                                }
                            } catch (IOException e2) {
                                e = e2;
                                byteArrayOutputStream = null;
                                r7 = str;
                            } catch (Throwable th) {
                                th = th;
                                r1 = str;
                                nn.kq(r1);
                                nn.kq(0);
                                throw th;
                            }
                        } else {
                            byteArrayOutputStream = null;
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        nn.kq(str);
                        nn.kq(byteArrayOutputStream);
                        return byteArray;
                    } catch (IOException e3) {
                        e = e3;
                        r7 = 0;
                        byteArrayOutputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        nn.kq(r1);
                        nn.kq(0);
                        throw th;
                    }
                    Log.w("LruCountDiskCache", e.toString());
                    nn.kq(r7);
                    nn.kq(byteArrayOutputStream);
                    return null;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.sdk.component.csi.bob
    public InputStream kq(String str) {
        kq kqVar = this.oq;
        if (kqVar == null) {
            return null;
        }
        try {
            kq.bob bobVarKq = kqVar.kq(str);
            if (bobVarKq != null) {
                return bobVarKq.kq(0);
            }
        } catch (IOException e) {
            Log.w("LruCountDiskCache", e.getMessage());
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.csi.kq
    public boolean kq(String str, byte[] bArr) throws Throwable {
        kq kqVar = this.oq;
        if (kqVar == null || bArr == null || str == null) {
            return false;
        }
        Closeable closeable = null;
        kq.C0034kq c0034kq = null;
        try {
            try {
                kq.C0034kq c0034kqOq = kqVar.oq(str);
                try {
                    if (c0034kqOq == null) {
                        Log.w("LruCountDiskCache", "save " + str + " failed for edit null");
                        nn.kq(null);
                        return false;
                    }
                    OutputStream outputStreamKq = c0034kqOq.kq(0);
                    if (outputStreamKq == kq.bob) {
                        Log.w("LruCountDiskCache", "save " + str + " failed for null OutputStream");
                        nn.kq(outputStreamKq);
                        return false;
                    }
                    outputStreamKq.write(bArr);
                    c0034kqOq.kq();
                    this.oq.kq();
                    nn.kq(outputStreamKq);
                    return true;
                } catch (IOException e) {
                    e = e;
                    c0034kq = c0034kqOq;
                    try {
                        Log.w("LruCountDiskCache", e.toString());
                        if (c0034kq != null) {
                            try {
                                c0034kq.oq();
                            } catch (IOException unused) {
                            }
                        }
                        nn.kq(0);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        closeable = closeable;
                        nn.kq(closeable);
                        throw th;
                    }
                }
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
            nn.kq(closeable);
            throw th;
        }
    }
}
