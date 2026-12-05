package com.bytedance.sdk.component.rjo.oq;

import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.oq.kq.rhi;
import com.bytedance.sdk.component.oq.kq.suf;
import com.bytedance.sdk.component.oq.kq.ubx;
import com.bytedance.sdk.component.oq.kq.vvw;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq extends bob {
    public File kq;
    private volatile boolean nn;
    public File oq;

    public kq(ubx ubxVar) {
        super(ubxVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean csi(Map<String, String> map) {
        if (TextUtils.equals(map.get("Accept-Ranges"), "bytes") || TextUtils.equals(map.get("accept-ranges"), "bytes")) {
            return true;
        }
        String str = map.get("Content-Range");
        if (TextUtils.isEmpty(str)) {
            str = map.get("content-range");
        }
        return str != null && str.startsWith("bytes");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long rhi(Map<String, String> map) {
        String str;
        if (map.containsKey("content-length")) {
            str = map.get("content-length");
        } else {
            str = map.containsKey("Content-Length") ? map.get("Content-Length") : null;
        }
        if (TextUtils.isEmpty(str) || str == null) {
            return 0L;
        }
        try {
            return Long.valueOf(str).longValue();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean rjo(Map<String, String> map) {
        return TextUtils.equals(map.get("Content-Encoding"), "gzip");
    }

    public void kq(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        this.kq = new File(str, str2);
        this.oq = new File(str, str2 + ".temp");
    }

    @Override // com.bytedance.sdk.component.rjo.oq.bob
    public void oq() {
        this.nn = true;
        super.oq();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void csi() {
        try {
            this.kq.delete();
        } catch (Throwable unused) {
        }
        try {
            this.oq.delete();
        } catch (Throwable unused2) {
        }
    }

    public void kq(final com.bytedance.sdk.component.rjo.kq.kq kqVar) {
        File file = this.kq;
        if (file == null || this.oq == null) {
            if (kqVar != null) {
                kqVar.kq(this, new IOException("File info is null, please exec setFileInfo(String dir, String fileName)"));
                return;
            }
            return;
        }
        if (file.exists() && this.kq.length() != 0 && kqVar != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.bytedance.sdk.component.rjo.oq oqVar = new com.bytedance.sdk.component.rjo.oq(true, 200, "Success", null, null, jCurrentTimeMillis, jCurrentTimeMillis);
            oqVar.kq(this.kq);
            kqVar.kq(this, oqVar);
            return;
        }
        long length = this.oq.length();
        final long j = length >= 0 ? length : 0L;
        vvw.kq kqVar2 = new vvw.kq();
        kqVar2.kq((Object) bob());
        oq("Range", "bytes=" + j + "-");
        if (TextUtils.isEmpty(this.syt)) {
            kqVar.kq(this, new IOException("Url is Empty"));
            return;
        }
        try {
            kqVar2.oq(this.syt);
            if (!TextUtils.isEmpty(this.csi)) {
                kqVar2.kq(this.csi);
            }
            int i = this.rhi;
            if (i > 0) {
                kqVar2.kq(i);
            }
            kq(kqVar2);
            com.bytedance.sdk.component.oq.kq.oq oqVarKq = this.bob.kq(kqVar2.kq().oq());
            if (oqVarKq == null) {
                kqVar.kq(this, new IOException("new call error"));
            } else {
                oqVarKq.kq(new com.bytedance.sdk.component.oq.kq.bob() { // from class: com.bytedance.sdk.component.rjo.oq.kq.1
                    @Override // com.bytedance.sdk.component.oq.kq.bob
                    public void kq(com.bytedance.sdk.component.oq.kq.oq oqVar2, IOException iOException) {
                        com.bytedance.sdk.component.rjo.kq.kq kqVar3 = kqVar;
                        if (kqVar3 != null) {
                            kqVar3.kq(kq.this, iOException);
                        }
                        kq.this.csi();
                    }

                    @Override // com.bytedance.sdk.component.oq.kq.bob
                    public void kq(com.bytedance.sdk.component.oq.kq.oq oqVar2, suf sufVar) throws IOException {
                        RandomAccessFile randomAccessFile;
                        long j2;
                        byte[] bArr;
                        long j3;
                        int i2;
                        boolean z2;
                        if (kqVar == null) {
                            return;
                        }
                        HashMap map = new HashMap();
                        if (sufVar == null) {
                            return;
                        }
                        rhi rhiVarRjo = sufVar.rjo();
                        if (rhiVarRjo != null) {
                            for (int i3 = 0; i3 < rhiVarRjo.kq(); i3++) {
                                map.put(rhiVarRjo.kq(i3), rhiVarRjo.oq(i3));
                            }
                        }
                        com.bytedance.sdk.component.rjo.oq oqVar3 = new com.bytedance.sdk.component.rjo.oq(sufVar.fou(), sufVar.bob(), sufVar.csi(), map, null, sufVar.oq(), sufVar.kq());
                        if (sufVar.fou()) {
                            long jKq = sufVar.rhi().kq();
                            if (jKq <= 0) {
                                jKq = kq.rhi(map);
                            }
                            boolean zCsi = kq.csi(map);
                            int i4 = -1;
                            if (zCsi) {
                                jKq += j;
                                String str = (String) map.get("Content-Range");
                                if (!TextUtils.isEmpty(str)) {
                                    String str2 = "bytes " + j + "-" + (jKq - 1);
                                    if (TextUtils.indexOf(str, str2) == -1) {
                                        kq.this.csi();
                                        kqVar.kq(kq.this, new IOException("The Content-Range Header is invalid Assume[" + str2 + "] vs Real[" + str + "], please remove the temporary file [" + kq.this.oq + "]."));
                                        return;
                                    }
                                }
                            }
                            if (jKq > 0 && kq.this.oq.exists() && kq.this.oq.length() == jKq) {
                                kq kqVar3 = kq.this;
                                if (!kqVar3.oq.renameTo(kqVar3.kq)) {
                                    kqVar.kq(kq.this, new IOException("Rename fail"));
                                    return;
                                } else {
                                    oqVar3.kq(kq.this.kq);
                                    kqVar.kq(kq.this, oqVar3);
                                    return;
                                }
                            }
                            InputStream inputStreamBob = null;
                            try {
                                try {
                                    try {
                                        randomAccessFile = new RandomAccessFile(kq.this.oq, "rw");
                                        try {
                                            if (zCsi) {
                                                randomAccessFile.seek(j);
                                                j2 = j;
                                            } else {
                                                randomAccessFile.setLength(0L);
                                                j2 = 0;
                                            }
                                            while (true) {
                                                int i5 = inputStreamBob.read(bArr, i2, 16384 - i2);
                                                if (i5 != i4) {
                                                    i2 += i5;
                                                    InputStream inputStream = inputStreamBob;
                                                    j3 += (long) i5;
                                                    try {
                                                        if (j3 % 16384 == 0 || j3 == jKq - j) {
                                                            randomAccessFile.seek(j2);
                                                            randomAccessFile.write(bArr, 0, i2);
                                                            j2 += (long) i2;
                                                            i2 = 0;
                                                        }
                                                        if (kq.this.nn) {
                                                            throw new IOException("net is cancel");
                                                        }
                                                        inputStreamBob = inputStream;
                                                        i4 = -1;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        inputStreamBob = inputStream;
                                                        try {
                                                            kqVar.kq(kq.this, new IOException(th.getMessage()));
                                                            if (!zCsi) {
                                                                kq.this.csi();
                                                            }
                                                            try {
                                                                return;
                                                            } catch (Throwable unused) {
                                                                return;
                                                            }
                                                        } finally {
                                                            if (inputStreamBob != null) {
                                                                try {
                                                                    inputStreamBob.close();
                                                                } catch (Throwable unused2) {
                                                                }
                                                            }
                                                            try {
                                                                randomAccessFile.close();
                                                            } catch (Throwable unused3) {
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    InputStream inputStream2 = inputStreamBob;
                                                    if (i2 != 0) {
                                                        randomAccessFile.seek(j2);
                                                        z2 = false;
                                                        randomAccessFile.write(bArr, 0, i2);
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    if (!zCsi) {
                                                        jKq = kq.this.oq.length();
                                                    }
                                                    if (jKq > 0 && kq.this.oq.exists() && kq.this.oq.length() == jKq) {
                                                        kq kqVar4 = kq.this;
                                                        if (!kqVar4.oq.renameTo(kqVar4.kq)) {
                                                            kqVar.kq(kq.this, new IOException("Rename fail"));
                                                        } else {
                                                            oqVar3.kq(kq.this.kq);
                                                            kqVar.kq(kq.this, oqVar3);
                                                        }
                                                    } else {
                                                        com.bytedance.sdk.component.rjo.kq.kq kqVar5 = kqVar;
                                                        kq kqVar6 = kq.this;
                                                        StringBuilder sb = new StringBuilder(" tempFile.length() == fileSize is");
                                                        sb.append(kq.this.oq.length() == jKq ? true : z2);
                                                        kqVar5.kq(kqVar6, new IOException(sb.toString()));
                                                    }
                                                    try {
                                                        inputStream2.close();
                                                    } catch (Throwable unused4) {
                                                    }
                                                    try {
                                                        randomAccessFile.close();
                                                        return;
                                                    } catch (Throwable unused5) {
                                                        return;
                                                    }
                                                }
                                            }
                                        } catch (Throwable unused6) {
                                        }
                                    } catch (Throwable unused7) {
                                        randomAccessFile = null;
                                    }
                                    bArr = new byte[16384];
                                    j3 = 0;
                                    i2 = 0;
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                                inputStreamBob = sufVar.rhi().bob();
                                if (kq.rjo(map) && !(inputStreamBob instanceof GZIPInputStream)) {
                                    inputStreamBob = new GZIPInputStream(inputStreamBob);
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            kqVar.kq(kq.this, oqVar3);
                        }
                    }
                });
            }
        } catch (IllegalArgumentException unused) {
            kqVar.kq(this, new IOException("Url is not a valid HTTP or HTTPS URL"));
        }
    }

    public com.bytedance.sdk.component.rjo.oq kq() {
        suf sufVarOq;
        RandomAccessFile randomAccessFile;
        long j;
        InputStream inputStream;
        InputStream inputStreamBob;
        byte[] bArr;
        int i;
        long j2;
        File file = this.kq;
        if (file != null && this.oq != null) {
            long j3 = 0;
            if (file.exists() && this.kq.length() != 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                com.bytedance.sdk.component.rjo.oq oqVar = new com.bytedance.sdk.component.rjo.oq(true, 200, "Success", null, null, jCurrentTimeMillis, jCurrentTimeMillis);
                oqVar.kq(this.kq);
                return oqVar;
            }
            long length = this.oq.length();
            if (length < 0) {
                length = 0;
            }
            vvw.kq kqVar = new vvw.kq();
            kqVar.kq((Object) bob());
            oq("Range", "bytes=" + length + "-");
            if (TextUtils.isEmpty(this.syt)) {
                Log.e("DownloadExecutor", "execute: Url is Empty");
                return null;
            }
            try {
                kqVar.oq(this.syt);
                kq(kqVar);
                try {
                    com.bytedance.sdk.component.oq.kq.oq oqVarKq = this.bob.kq(kqVar.kq().oq());
                    if (oqVarKq == null || (sufVarOq = oqVarKq.oq()) == null || !sufVarOq.fou()) {
                        return null;
                    }
                    HashMap map = new HashMap();
                    rhi rhiVarRjo = sufVarOq.rjo();
                    if (rhiVarRjo != null) {
                        for (int i2 = 0; i2 < rhiVarRjo.kq(); i2++) {
                            map.put(rhiVarRjo.kq(i2), rhiVarRjo.oq(i2));
                        }
                    }
                    com.bytedance.sdk.component.rjo.oq oqVar2 = new com.bytedance.sdk.component.rjo.oq(sufVarOq.fou(), sufVarOq.bob(), sufVarOq.csi(), map, null, sufVarOq.oq(), sufVarOq.kq());
                    long jKq = sufVarOq.rhi().kq();
                    if (jKq <= 0) {
                        jKq = rhi(map);
                    }
                    long length2 = this.oq.length();
                    boolean zCsi = csi(map);
                    int i3 = -1;
                    if (zCsi) {
                        jKq += length2;
                        String str = (String) map.get("Content-Range");
                        if (!TextUtils.isEmpty(str)) {
                            if (TextUtils.indexOf(str, "bytes " + length2 + "-" + (jKq - 1)) == -1) {
                                Objects.toString(this.oq);
                                csi();
                                return null;
                            }
                        }
                        j3 = 0;
                    }
                    if (jKq > j3 && this.oq.exists() && this.oq.length() == jKq) {
                        if (!this.oq.renameTo(this.kq)) {
                            return null;
                        }
                        oqVar2.kq(this.kq);
                        return oqVar2;
                    }
                    com.bytedance.sdk.component.rjo.oq oqVar3 = oqVar2;
                    try {
                        try {
                            try {
                                randomAccessFile = new RandomAccessFile(this.oq, "rw");
                                try {
                                    if (zCsi) {
                                        randomAccessFile.seek(length);
                                        j = length;
                                    } else {
                                        randomAccessFile.setLength(0L);
                                        j = 0;
                                    }
                                    while (true) {
                                        int i4 = inputStreamBob.read(bArr, i, 16384 - i);
                                        if (i4 != i3) {
                                            i += i4;
                                            com.bytedance.sdk.component.rjo.oq oqVar4 = oqVar3;
                                            j2 += (long) i4;
                                            if (j2 % 16384 == 0 || j2 == jKq - length) {
                                                randomAccessFile.seek(j);
                                                randomAccessFile.write(bArr, 0, i);
                                                j += (long) i;
                                                i = 0;
                                            }
                                            if (this.nn) {
                                                throw new IOException("net is cancel");
                                            }
                                            oqVar3 = oqVar4;
                                            i3 = -1;
                                        } else {
                                            com.bytedance.sdk.component.rjo.oq oqVar5 = oqVar3;
                                            if (i4 != 0) {
                                                randomAccessFile.seek(j);
                                                randomAccessFile.write(bArr, 0, i);
                                            }
                                            if (!zCsi || length == 0) {
                                                jKq = this.oq.length();
                                            }
                                            if (jKq > 0 && this.oq.exists() && this.oq.length() == jKq) {
                                                if (this.oq.renameTo(this.kq)) {
                                                    oqVar5.kq(this.kq);
                                                    try {
                                                        inputStreamBob.close();
                                                    } catch (Throwable unused) {
                                                    }
                                                    try {
                                                        randomAccessFile.close();
                                                    } catch (Throwable unused2) {
                                                    }
                                                    return oqVar5;
                                                }
                                                try {
                                                    inputStreamBob.close();
                                                } catch (Throwable unused3) {
                                                }
                                                try {
                                                    randomAccessFile.close();
                                                    return null;
                                                } catch (Throwable unused4) {
                                                    return null;
                                                }
                                            }
                                            this.oq.length();
                                            try {
                                                inputStreamBob.close();
                                            } catch (Throwable unused5) {
                                            }
                                            try {
                                                randomAccessFile.close();
                                                return null;
                                            } catch (Throwable unused6) {
                                                return null;
                                            }
                                        }
                                    }
                                } catch (Throwable unused7) {
                                }
                            } catch (Throwable unused8) {
                                randomAccessFile = null;
                            }
                            if (rjo(map) && !(inputStreamBob instanceof GZIPInputStream)) {
                                inputStreamBob = new GZIPInputStream(inputStreamBob);
                            }
                            bArr = new byte[16384];
                            i = 0;
                            j2 = 0;
                        } catch (Throwable unused9) {
                            inputStream = inputStreamBob;
                            if (!zCsi) {
                                try {
                                    csi();
                                } finally {
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Throwable unused10) {
                                        }
                                    }
                                    try {
                                        randomAccessFile.close();
                                    } catch (Throwable unused11) {
                                    }
                                }
                            }
                            try {
                                return null;
                            } catch (Throwable unused12) {
                                return null;
                            }
                        }
                        inputStreamBob = sufVarOq.rhi().bob();
                    } catch (Throwable unused13) {
                        inputStream = null;
                    }
                } catch (IOException unused14) {
                    csi();
                    return null;
                }
            } catch (IllegalArgumentException unused15) {
                Log.e("DownloadExecutor", "execute: Url is not a valid HTTP or HTTPS URL");
            }
        }
        return null;
    }
}
