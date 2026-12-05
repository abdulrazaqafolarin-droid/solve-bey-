package com.bytedance.sdk.component.csi.bob.kq.kq;

import android.util.Log;
import com.bytedance.sdk.component.utils.nn;
import com.facebook.appevents.AppEventsConstants;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class kq implements Closeable {
    private final File csi;
    private long dgq;
    private final File fou;
    private final int nn;
    final ExecutorService oq;
    private final File rhi;
    private final File rjo;
    private int suf;
    private final int syt;
    private Writer vvw;
    static final Pattern kq = Pattern.compile("[a-z0-9_-]{1,120}");
    public static final OutputStream bob = new OutputStream() { // from class: com.bytedance.sdk.component.csi.bob.kq.kq.kq.2
        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
        }
    };
    private long ubx = 0;
    private final LinkedHashMap<String, oq> wki = new LinkedHashMap<>(0, 0.75f, true);
    private long nze = -1;
    private long mxq = 0;
    private final Callable<Void> sns = new Callable<Void>() { // from class: com.bytedance.sdk.component.csi.bob.kq.kq.kq.1
        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            synchronized (kq.this) {
                try {
                    if (kq.this.vvw == null) {
                        return null;
                    }
                    kq.this.syt();
                    if (kq.this.rhi()) {
                        kq.this.csi();
                        kq.this.suf = 0;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    public final class bob implements Closeable {
        private final long bob;
        private final long[] csi;
        private final InputStream[] fou;
        private final String oq;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (InputStream inputStream : this.fou) {
                nn.kq(inputStream);
            }
        }

        public InputStream kq(int i) {
            return this.fou[i];
        }

        private bob(String str, long j, InputStream[] inputStreamArr, long[] jArr) {
            this.oq = str;
            this.bob = j;
            this.fou = inputStreamArr;
            this.csi = jArr;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.csi.bob.kq.kq.kq$kq, reason: collision with other inner class name */
    public final class C0034kq {
        private final boolean[] bob;
        private boolean csi;
        private boolean fou;
        private final oq oq;

        /* JADX INFO: renamed from: com.bytedance.sdk.component.csi.bob.kq.kq.kq$kq$kq, reason: collision with other inner class name */
        public class C0035kq extends FilterOutputStream {
            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    C0034kq.this.fou = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    C0034kq.this.fou = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i) {
                try {
                    ((FilterOutputStream) this).out.write(i);
                } catch (IOException unused) {
                    C0034kq.this.fou = true;
                }
            }

            private C0035kq(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i, i2);
                } catch (IOException unused) {
                    C0034kq.this.fou = true;
                }
            }
        }

        private C0034kq(oq oqVar) {
            this.oq = oqVar;
            this.bob = oqVar.fou ? null : new boolean[kq.this.nn];
        }

        public void oq() throws IOException {
            kq.this.kq(this, false);
        }

        public OutputStream kq(int i) throws IOException {
            FileOutputStream fileOutputStream;
            C0035kq c0035kq;
            if (i < 0 || i >= kq.this.nn) {
                throw new IllegalArgumentException("Expected index " + i + " to be greater than 0 and less than the maximum value count of " + kq.this.nn);
            }
            synchronized (kq.this) {
                try {
                    if (this.oq.csi == this) {
                        if (!this.oq.fou) {
                            this.bob[i] = true;
                        }
                        File fileOq = this.oq.oq(i);
                        try {
                            fileOutputStream = new FileOutputStream(fileOq);
                        } catch (FileNotFoundException unused) {
                            kq.this.fou.mkdirs();
                            try {
                                fileOutputStream = new FileOutputStream(fileOq);
                            } catch (FileNotFoundException unused2) {
                                return kq.bob;
                            }
                        }
                        c0035kq = new C0035kq(fileOutputStream);
                    } else {
                        throw new IllegalStateException();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return c0035kq;
        }

        public void kq() throws IOException {
            if (this.fou) {
                kq.this.kq(this, false);
                kq.this.bob(this.oq.oq);
            } else {
                kq.this.kq(this, true);
            }
            this.csi = true;
        }
    }

    public final class oq {
        private final long[] bob;
        private C0034kq csi;
        private boolean fou;
        private final String oq;
        private long rhi;

        private oq(String str) {
            this.oq = str;
            this.bob = new long[kq.this.nn];
        }

        private IOException oq(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public File oq(int i) {
            return new File(kq.this.fou, this.oq + "." + i + ".tmp");
        }

        public String kq() throws IOException {
            StringBuilder sb = new StringBuilder();
            for (long j : this.bob) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void kq(String[] strArr) throws IOException {
            if (strArr.length == kq.this.nn) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        this.bob[i] = Long.parseLong(strArr[i]);
                    } catch (NumberFormatException unused) {
                        throw oq(strArr);
                    }
                }
                return;
            }
            throw oq(strArr);
        }

        public File kq(int i) {
            return new File(kq.this.fou, this.oq + "." + i);
        }
    }

    private kq(File file, int i, int i2, long j, ExecutorService executorService) {
        this.fou = file;
        this.syt = i;
        this.csi = new File(file, "journal");
        this.rhi = new File(file, "journal.tmp");
        this.rjo = new File(file, "journal.bkp");
        this.nn = i2;
        this.dgq = j;
        this.oq = executorService;
    }

    private void rjo() {
        if (this.vvw == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syt() throws IOException {
        long j = this.dgq;
        long j2 = this.nze;
        if (j2 >= 0) {
            j = j2;
        }
        while (this.ubx > j) {
            bob(this.wki.entrySet().iterator().next().getKey());
        }
        this.nze = -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        try {
            if (this.vvw == null) {
                return;
            }
            for (oq oqVar : new ArrayList(this.wki.values())) {
                if (oqVar.csi != null) {
                    oqVar.csi.oq();
                }
            }
            syt();
            this.vvw.close();
            this.vvw = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void bob() throws IOException {
        com.bytedance.sdk.component.csi.bob.kq.kq.bob bobVar = new com.bytedance.sdk.component.csi.bob.kq.kq.bob(new FileInputStream(this.csi), fou.kq);
        try {
            String strKq = bobVar.kq();
            String strKq2 = bobVar.kq();
            String strKq3 = bobVar.kq();
            String strKq4 = bobVar.kq();
            String strKq5 = bobVar.kq();
            if (!"libcore.io.DiskLruCache".equals(strKq) || !AppEventsConstants.EVENT_PARAM_VALUE_YES.equals(strKq2) || !Integer.toString(this.syt).equals(strKq3) || !Integer.toString(this.nn).equals(strKq4) || !"".equals(strKq5)) {
                throw new IOException("unexpected journal header: [" + strKq + ", " + strKq2 + ", " + strKq4 + ", " + strKq5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    fou(bobVar.kq());
                    i++;
                } catch (EOFException unused) {
                    this.suf = i - this.wki.size();
                    if (bobVar.oq()) {
                        csi();
                    } else {
                        this.vvw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.csi, true), fou.kq));
                    }
                    nn.kq(bobVar);
                    return;
                }
            }
        } catch (Throwable th) {
            nn.kq(bobVar);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void csi() throws IOException {
        try {
            Writer writer = this.vvw;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.rhi), fou.kq));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write(AppEventsConstants.EVENT_PARAM_VALUE_YES);
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.syt));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.nn));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (oq oqVar : this.wki.values()) {
                    if (oqVar.csi != null) {
                        bufferedWriter.write("DIRTY " + oqVar.oq + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + oqVar.oq + oqVar.kq() + '\n');
                    }
                }
                bufferedWriter.close();
                if (this.csi.exists()) {
                    kq(this.csi, this.rjo, true);
                }
                kq(this.rhi, this.csi, false);
                this.rjo.delete();
                this.vvw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.csi, true), fou.kq));
            } catch (Throwable th) {
                bufferedWriter.close();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private void fou(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.wki.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        oq oqVar = this.wki.get(strSubstring);
        if (oqVar == null) {
            oqVar = new oq(strSubstring);
            this.wki.put(strSubstring, oqVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            oqVar.fou = true;
            oqVar.csi = null;
            oqVar.kq(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            oqVar.csi = new C0034kq(oqVar);
        } else if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean rhi() {
        int i = this.suf;
        return i >= 2000 && i >= this.wki.size();
    }

    public C0034kq oq(String str) throws IOException {
        return kq(str, -1L);
    }

    public void oq() throws IOException {
        close();
        fou.kq(this.fou);
    }

    public static kq kq(File file, int i, int i2, long j, ExecutorService executorService) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i2 > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    kq(file2, file3, false);
                }
            }
            kq kqVar = new kq(file, i, i2, j, executorService);
            if (kqVar.csi.exists()) {
                try {
                    kqVar.bob();
                    kqVar.fou();
                    return kqVar;
                } catch (IOException e) {
                    Log.w("DiskLruCache ", file + " is corrupt: " + e.getMessage() + ", removing");
                    kqVar.oq();
                }
            }
            file.mkdirs();
            kq kqVar2 = new kq(file, i, i2, j, executorService);
            kqVar2.csi();
            return kqVar2;
        }
        throw new IllegalArgumentException("valueCount <= 0");
    }

    public synchronized boolean bob(String str) throws IOException {
        try {
            rjo();
            csi(str);
            oq oqVar = this.wki.get(str);
            if (oqVar != null && oqVar.csi == null) {
                for (int i = 0; i < this.nn; i++) {
                    File fileKq = oqVar.kq(i);
                    if (fileKq.exists() && !fileKq.delete()) {
                        throw new IOException("failed to delete ".concat(String.valueOf(fileKq)));
                    }
                    this.ubx -= oqVar.bob[i];
                    oqVar.bob[i] = 0;
                }
                this.suf++;
                this.vvw.append((CharSequence) ("REMOVE " + str + '\n'));
                this.wki.remove(str);
                if (rhi()) {
                    this.oq.submit(this.sns);
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void fou() throws IOException {
        kq(this.rhi);
        Iterator<oq> it = this.wki.values().iterator();
        while (it.hasNext()) {
            oq next = it.next();
            int i = 0;
            if (next.csi != null) {
                next.csi = null;
                while (i < this.nn) {
                    kq(next.kq(i));
                    kq(next.oq(i));
                    i++;
                }
                it.remove();
            } else {
                while (i < this.nn) {
                    this.ubx += next.bob[i];
                    i++;
                }
            }
        }
    }

    private static void kq(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private static void kq(File file, File file2, boolean z2) throws IOException {
        if (z2) {
            kq(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    private void csi(String str) {
        if (kq.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
    }

    public synchronized bob kq(String str) throws IOException {
        InputStream inputStream;
        rjo();
        csi(str);
        oq oqVar = this.wki.get(str);
        if (oqVar == null) {
            return null;
        }
        if (!oqVar.fou) {
            return null;
        }
        InputStream[] inputStreamArr = new InputStream[this.nn];
        for (int i = 0; i < this.nn; i++) {
            try {
                inputStreamArr[i] = new FileInputStream(oqVar.kq(i));
            } catch (FileNotFoundException unused) {
                for (int i2 = 0; i2 < this.nn && (inputStream = inputStreamArr[i2]) != null; i2++) {
                    nn.kq(inputStream);
                }
                return null;
            }
        }
        this.suf++;
        this.vvw.append((CharSequence) ("READ " + str + '\n'));
        if (rhi()) {
            this.oq.submit(this.sns);
        }
        return new bob(str, oqVar.rhi, inputStreamArr, oqVar.bob);
    }

    private synchronized C0034kq kq(String str, long j) throws IOException {
        rjo();
        csi(str);
        oq oqVar = this.wki.get(str);
        if (j != -1 && (oqVar == null || oqVar.rhi != j)) {
            return null;
        }
        if (oqVar != null) {
            if (oqVar.csi != null) {
                return null;
            }
        } else {
            oqVar = new oq(str);
            this.wki.put(str, oqVar);
        }
        C0034kq c0034kq = new C0034kq(oqVar);
        oqVar.csi = c0034kq;
        this.vvw.write("DIRTY " + str + '\n');
        this.vvw.flush();
        return c0034kq;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void kq(C0034kq c0034kq, boolean z2) throws IOException {
        oq oqVar = c0034kq.oq;
        if (oqVar.csi == c0034kq) {
            if (z2 && !oqVar.fou) {
                for (int i = 0; i < this.nn; i++) {
                    if (c0034kq.bob[i]) {
                        if (!oqVar.oq(i).exists()) {
                            c0034kq.oq();
                            return;
                        }
                    } else {
                        c0034kq.oq();
                        throw new IllegalStateException("Newly created entry didn't create value for index ".concat(String.valueOf(i)));
                    }
                }
            }
            for (int i2 = 0; i2 < this.nn; i2++) {
                File fileOq = oqVar.oq(i2);
                if (z2) {
                    if (fileOq.exists()) {
                        File fileKq = oqVar.kq(i2);
                        fileOq.renameTo(fileKq);
                        long j = oqVar.bob[i2];
                        long length = fileKq.length();
                        oqVar.bob[i2] = length;
                        this.ubx = (this.ubx - j) + length;
                    }
                } else {
                    kq(fileOq);
                }
            }
            this.suf++;
            oqVar.csi = null;
            if (!(oqVar.fou | z2)) {
                this.wki.remove(oqVar.oq);
                this.vvw.write("REMOVE " + oqVar.oq + '\n');
            } else {
                oqVar.fou = true;
                this.vvw.write("CLEAN " + oqVar.oq + oqVar.kq() + '\n');
                if (z2) {
                    long j2 = this.mxq;
                    this.mxq = 1 + j2;
                    oqVar.rhi = j2;
                }
            }
            this.vvw.flush();
            if (this.ubx > this.dgq || rhi()) {
                this.oq.submit(this.sns);
            }
            return;
        }
        throw new IllegalStateException();
    }

    public synchronized void kq() throws IOException {
        rjo();
        syt();
        this.vvw.flush();
    }
}
