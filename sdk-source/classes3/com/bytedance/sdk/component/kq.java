package com.bytedance.sdk.component;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.RequiresApi;
import com.facebook.GraphResponse;
import com.facebook.internal.security.CertificateUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    protected static InterfaceC0038kq kq = null;
    private static boolean oq = false;

    @GuardedBy("TTPropHelper.class")
    private static ArrayMap<String, File> vvw;
    private static ArrayMap<File, kq> wki;
    private final Object bob;

    @GuardedBy("mLoadLock")
    private Properties csi;

    @GuardedBy("mWriteLock")
    private long dgq;
    private final Object fou;
    private final File nn;
    private volatile boolean rhi;

    @GuardedBy("mLoadLock")
    private int rjo;

    @GuardedBy("this")
    private long syt;
    private final File ubx;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.kq$kq, reason: collision with other inner class name */
    public interface InterfaceC0038kq {
        HandlerThread kq(String str, int i);

        ExecutorService kq();
    }

    public static class oq {
        final CountDownLatch bob;
        boolean csi;

        @GuardedBy("mWritingToDiskLock")
        volatile boolean fou;
        final long kq;
        final Properties oq;

        public void kq(boolean z2, boolean z3) {
            this.csi = z2;
            this.fou = z3;
            this.bob.countDown();
        }

        private oq(long j, Properties properties) {
            this.bob = new CountDownLatch(1);
            this.fou = false;
            this.csi = false;
            this.kq = j;
            this.oq = properties;
        }
    }

    private kq(File file) {
        Object obj = new Object();
        this.bob = obj;
        this.fou = new Object();
        this.csi = new Properties();
        this.rhi = false;
        this.rjo = 0;
        this.nn = file;
        this.ubx = kq(file);
        synchronized (obj) {
            this.rhi = false;
        }
        InterfaceC0038kq interfaceC0038kq = kq;
        if (interfaceC0038kq == null || interfaceC0038kq.kq() == null) {
            new Thread("TTPropHelper") { // from class: com.bytedance.sdk.component.kq.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    kq.this.kq();
                }
            }.start();
        } else {
            kq.kq().execute(new Runnable() { // from class: com.bytedance.sdk.component.kq.2
                @Override // java.lang.Runnable
                public void run() {
                    kq.this.kq();
                }
            });
        }
    }

    public static /* synthetic */ int csi(kq kqVar) {
        int i = kqVar.rjo;
        kqVar.rjo = i + 1;
        return i;
    }

    public static /* synthetic */ int dgq(kq kqVar) {
        int i = kqVar.rjo;
        kqVar.rjo = i - 1;
        return i;
    }

    public static /* synthetic */ long rhi(kq kqVar) {
        long j = kqVar.syt;
        kqVar.syt = 1 + j;
        return j;
    }

    private void fou() {
        while (!this.rhi) {
            try {
                this.bob.wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public bob oq() {
        return new bob();
    }

    public class bob implements SharedPreferences.Editor {
        private final Object oq = new Object();

        @GuardedBy("mEditorLock")
        private final Map<String, Object> bob = new HashMap();

        @GuardedBy("mEditorLock")
        private boolean fou = false;

        public bob() {
        }

        private oq oq() {
            Properties properties;
            long j;
            Object obj;
            boolean z2;
            synchronized (kq.this.bob) {
                try {
                    if (kq.this.rjo > 0) {
                        Properties properties2 = new Properties();
                        properties2.putAll(kq.this.csi);
                        kq.this.csi = properties2;
                    }
                    properties = kq.this.csi;
                    kq.csi(kq.this);
                    synchronized (this.oq) {
                        try {
                            boolean z3 = false;
                            if (this.fou) {
                                if (properties.isEmpty()) {
                                    z2 = false;
                                } else {
                                    properties.clear();
                                    z2 = true;
                                }
                                this.fou = false;
                                z3 = z2;
                            }
                            for (Map.Entry<String, Object> entry : this.bob.entrySet()) {
                                String key = entry.getKey();
                                Object value = entry.getValue();
                                if (value == this || value == null) {
                                    if (properties.containsKey(key)) {
                                        properties.remove(key);
                                        z3 = true;
                                    }
                                } else if (!properties.containsKey(key) || (obj = properties.get(key)) == null || !obj.equals(String.valueOf(value))) {
                                    properties.put(key, String.valueOf(value));
                                    z3 = true;
                                }
                            }
                            this.bob.clear();
                            if (z3) {
                                kq.rhi(kq.this);
                            }
                            j = kq.this.syt;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return new oq(j, properties);
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            kq.this.kq(oq(), false);
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            long jCurrentTimeMillis = kq.oq ? System.currentTimeMillis() : 0L;
            oq oqVarOq = oq();
            kq.this.kq(oqVarOq, true);
            try {
                oqVarOq.bob.await();
                return oqVarOq.fou;
            } catch (InterruptedException unused) {
            } finally {
                if (kq.oq) {
                    Log.d("TTPropHelper", kq.this.nn.getName() + CertificateUtil.DELIMITER + oqVarOq.kq + " committed after " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                }
            }
        }

        public bob kq(String str, Set<String> set) {
            synchronized (this.oq) {
                this.bob.put(str, set == null ? null : new HashSet(set));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public /* synthetic */ SharedPreferences.Editor putStringSet(String str, Set set) {
            return kq(str, (Set<String>) set);
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
        public bob putInt(String str, int i) {
            synchronized (this.oq) {
                this.bob.put(str, Integer.valueOf(i));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
        public bob putLong(String str, long j) {
            synchronized (this.oq) {
                this.bob.put(str, Long.valueOf(j));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
        public bob putFloat(String str, float f) {
            synchronized (this.oq) {
                this.bob.put(str, Float.valueOf(f));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
        public bob putString(String str, String str2) {
            synchronized (this.oq) {
                this.bob.put(str, str2);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
        public bob putBoolean(String str, boolean z2) {
            synchronized (this.oq) {
                this.bob.put(str, Boolean.valueOf(z2));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
        public bob remove(String str) {
            synchronized (this.oq) {
                this.bob.put(str, this);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
        public bob clear() {
            synchronized (this.oq) {
                this.fou = true;
            }
            return this;
        }
    }

    public static void kq(@NotNull InterfaceC0038kq interfaceC0038kq) {
        kq = interfaceC0038kq;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:121:0x0116 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0128 A[Catch: all -> 0x012d, TryCatch #9 {all -> 0x012d, blocks: (B:39:0x0090, B:40:0x0092, B:80:0x0124, B:82:0x0128, B:86:0x0131, B:88:0x013a, B:90:0x0142, B:92:0x014e, B:101:0x019a, B:102:0x019b, B:79:0x0123, B:63:0x00f6, B:64:0x00fc, B:78:0x011c, B:100:0x0199, B:99:0x0190, B:59:0x00f0, B:74:0x0116, B:95:0x018a), top: B:123:0x0090, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x012f  */
    /* JADX WARN: Code duplicated, block: B:88:0x013a A[Catch: all -> 0x012d, TryCatch #9 {all -> 0x012d, blocks: (B:39:0x0090, B:40:0x0092, B:80:0x0124, B:82:0x0128, B:86:0x0131, B:88:0x013a, B:90:0x0142, B:92:0x014e, B:101:0x019a, B:102:0x019b, B:79:0x0123, B:63:0x00f6, B:64:0x00fc, B:78:0x011c, B:100:0x0199, B:99:0x0190, B:59:0x00f0, B:74:0x0116, B:95:0x018a), top: B:123:0x0090, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0140  */
    /* JADX WARN: Code duplicated, block: B:92:0x014e A[Catch: all -> 0x012d, TRY_LEAVE, TryCatch #9 {all -> 0x012d, blocks: (B:39:0x0090, B:40:0x0092, B:80:0x0124, B:82:0x0128, B:86:0x0131, B:88:0x013a, B:90:0x0142, B:92:0x014e, B:101:0x019a, B:102:0x019b, B:79:0x0123, B:63:0x00f6, B:64:0x00fc, B:78:0x011c, B:100:0x0199, B:99:0x0190, B:59:0x00f0, B:74:0x0116, B:95:0x018a), top: B:123:0x0090, inners: #0 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:92:0x014e, please report this as an issue */
    @GuardedBy("mWriteLock")
    public void oq(oq oqVar, boolean z2) {
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2;
        Throwable th;
        long jCurrentTimeMillis3;
        String str;
        String message;
        long jCurrentTimeMillis4;
        long jCurrentTimeMillis5;
        boolean z3;
        long jCurrentTimeMillis6 = oq ? System.currentTimeMillis() : 0L;
        boolean zExists = this.nn.exists();
        if (oq) {
            jCurrentTimeMillis = System.currentTimeMillis();
            jCurrentTimeMillis2 = jCurrentTimeMillis;
        } else {
            jCurrentTimeMillis = 0;
            jCurrentTimeMillis2 = 0;
        }
        if (zExists) {
            if (this.dgq >= oqVar.kq) {
                z3 = false;
            } else if (z2) {
                z3 = true;
            } else {
                synchronized (this.bob) {
                    z3 = this.syt == oqVar.kq;
                }
            }
            if (!z3) {
                oqVar.kq(false, true);
                return;
            }
            boolean zExists2 = this.ubx.exists();
            if (oq) {
                jCurrentTimeMillis2 = System.currentTimeMillis();
            }
            if (!zExists2) {
                if (!this.nn.renameTo(this.ubx)) {
                    Log.e("TTPropHelper", "Couldn't rename file " + this.nn + " to backup file " + this.ubx);
                    oqVar.kq(false, false);
                    return;
                }
            } else {
                this.nn.delete();
            }
        }
        try {
            synchronized (this.fou) {
                FileOutputStream fileOutputStream = null;
                try {
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(this.nn);
                        try {
                            try {
                                jCurrentTimeMillis3 = oq ? System.currentTimeMillis() : 0L;
                                try {
                                    oqVar.oq.store(fileOutputStream2, (String) null);
                                    if (oq) {
                                        Log.d("TTPropHelper", "save: " + oqVar.oq);
                                        Log.d("TTPropHelper", "saveToLocal: save to" + this.nn.getAbsolutePath() + GraphResponse.SUCCESS_KEY);
                                    }
                                    try {
                                        fileOutputStream2.close();
                                    } catch (Throwable th2) {
                                        str = "TTPropHelper";
                                        message = th2.getMessage();
                                        Log.w(str, message);
                                    }
                                } catch (Exception e) {
                                    e = e;
                                    fileOutputStream = fileOutputStream2;
                                    Log.e("TTPropHelper", "saveToLocal: ", e);
                                    oqVar.kq(false, false);
                                    if (fileOutputStream != null) {
                                        try {
                                            fileOutputStream.close();
                                        } catch (Throwable th3) {
                                            str = "TTPropHelper";
                                            message = th3.getMessage();
                                            Log.w(str, message);
                                        }
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                fileOutputStream = fileOutputStream2;
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                        throw th;
                                    } catch (Throwable th5) {
                                        Log.w("TTPropHelper", th5.getMessage());
                                        throw th;
                                    }
                                }
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            fileOutputStream = fileOutputStream2;
                            jCurrentTimeMillis3 = 0;
                            Log.e("TTPropHelper", "saveToLocal: ", e);
                            oqVar.kq(false, false);
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            if (oq) {
                                jCurrentTimeMillis4 = System.currentTimeMillis();
                            } else {
                                jCurrentTimeMillis4 = 0;
                            }
                            this.ubx.delete();
                            if (oq) {
                                jCurrentTimeMillis5 = System.currentTimeMillis();
                            } else {
                                jCurrentTimeMillis5 = 0;
                            }
                            this.dgq = oqVar.kq;
                            oqVar.kq(true, true);
                            if (oq) {
                                Log.d("TTPropHelper", "write: " + (jCurrentTimeMillis - jCurrentTimeMillis6) + "/" + (jCurrentTimeMillis2 - jCurrentTimeMillis6) + "/" + (jCurrentTimeMillis3 - jCurrentTimeMillis6) + "/" + (jCurrentTimeMillis4 - jCurrentTimeMillis6) + "/" + (jCurrentTimeMillis5 - jCurrentTimeMillis6));
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            }
            if (oq) {
                jCurrentTimeMillis4 = System.currentTimeMillis();
            } else {
                jCurrentTimeMillis4 = 0;
            }
            this.ubx.delete();
            if (oq) {
                jCurrentTimeMillis5 = System.currentTimeMillis();
            } else {
                jCurrentTimeMillis5 = 0;
            }
            this.dgq = oqVar.kq;
            oqVar.kq(true, true);
            if (oq) {
                Log.d("TTPropHelper", "write: " + (jCurrentTimeMillis - jCurrentTimeMillis6) + "/" + (jCurrentTimeMillis2 - jCurrentTimeMillis6) + "/" + (jCurrentTimeMillis3 - jCurrentTimeMillis6) + "/" + (jCurrentTimeMillis4 - jCurrentTimeMillis6) + "/" + (jCurrentTimeMillis5 - jCurrentTimeMillis6));
            }
        } catch (Throwable th7) {
            Log.w("TTPropHelper", "writeToFile: Got exception:", th7);
            if (this.nn.exists() && !this.nn.delete()) {
                Log.e("TTPropHelper", "Couldn't clean up partially-written file " + this.nn);
            }
            oqVar.kq(false, false);
        }
    }

    @RequiresApi(api = 19)
    public static kq kq(@NotNull Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            str = "tt_prop";
        }
        synchronized (kq.class) {
            try {
                if (vvw == null) {
                    vvw = new ArrayMap<>();
                }
                File file = vvw.get(str);
                if (file == null) {
                    file = new File(context.getFilesDir(), str);
                    vvw.put(str, file);
                }
                if (wki == null) {
                    wki = new ArrayMap<>();
                }
                kq kqVar = wki.get(file);
                if (kqVar != null) {
                    return kqVar;
                }
                kq kqVar2 = new kq(file);
                wki.put(file, kqVar2);
                return kqVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static File kq(File file) {
        return new File(file.getPath() + ".bak");
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00da A[Catch: all -> 0x00dd, TryCatch #5 {all -> 0x00dd, blocks: (B:50:0x00d4, B:52:0x00da, B:55:0x00df, B:56:0x00e7), top: B:71:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x00d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public void kq() {
        FileInputStream fileInputStream;
        Throwable th;
        synchronized (this.bob) {
            try {
                if (this.rhi) {
                    if (oq) {
                        Log.d("TTPropHelper", "reload: already loaded, ignore");
                    }
                    return;
                }
                if (this.ubx.exists()) {
                    this.nn.delete();
                    this.ubx.renameTo(this.nn);
                }
                if (oq) {
                    Log.d("TTPropHelper", "reload: " + this.nn.getAbsolutePath() + ", exist? " + this.nn.exists());
                }
                Properties properties = null;
                if (this.nn.exists()) {
                    Properties properties2 = new Properties();
                    try {
                        try {
                            fileInputStream = new FileInputStream(this.nn);
                            try {
                                properties2.load(fileInputStream);
                                if (oq) {
                                    Log.d("TTPropHelper", "reload: find " + properties2.size() + " ,items from " + this.nn.getAbsolutePath());
                                }
                                fileInputStream.close();
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    Log.e("TTPropHelper", "reload: ", th);
                                    if (fileInputStream != null) {
                                        fileInputStream.close();
                                    }
                                    properties = properties2;
                                    synchronized (this.bob) {
                                        if (properties != null) {
                                            try {
                                                if (!properties.isEmpty()) {
                                                    this.csi = properties;
                                                }
                                            } catch (Throwable th3) {
                                                throw th3;
                                            }
                                        }
                                        this.rhi = true;
                                        this.bob.notifyAll();
                                    }
                                } catch (Throwable th4) {
                                    if (fileInputStream != null) {
                                        try {
                                            fileInputStream.close();
                                        } catch (Throwable th5) {
                                            Log.w("TTPropHelper", th5.getMessage());
                                        }
                                    }
                                    throw th4;
                                }
                            }
                        } catch (Throwable th6) {
                            Log.w("TTPropHelper", th6.getMessage());
                        }
                    } catch (Throwable th7) {
                        fileInputStream = null;
                        th = th7;
                    }
                    properties = properties2;
                }
                synchronized (this.bob) {
                    if (properties != null) {
                        if (!properties.isEmpty()) {
                            this.csi = properties;
                        }
                    }
                    this.rhi = true;
                    this.bob.notifyAll();
                }
            } catch (Throwable th8) {
                throw th8;
            }
        }
    }

    public String kq(String str, String str2) {
        String property;
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        synchronized (this.bob) {
            fou();
            property = this.csi.getProperty(str, str2);
        }
        return property;
    }

    public int kq(String str, int i) {
        int i2;
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        synchronized (this.bob) {
            try {
                try {
                    fou();
                    i2 = Integer.parseInt(this.csi.getProperty(str, String.valueOf(i)));
                } catch (NumberFormatException e) {
                    Log.e("TTPropHelper", e.getMessage());
                    return i;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i2;
    }

    public long kq(String str, long j) {
        long j2;
        if (TextUtils.isEmpty(str)) {
            return j;
        }
        synchronized (this.bob) {
            try {
                try {
                    fou();
                    j2 = Long.parseLong(this.csi.getProperty(str, String.valueOf(j)));
                } catch (NumberFormatException e) {
                    Log.e("TTPropHelper", e.getMessage());
                    return j;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return j2;
    }

    public float kq(String str, float f) {
        float f2;
        if (TextUtils.isEmpty(str)) {
            return f;
        }
        synchronized (this.bob) {
            try {
                try {
                    fou();
                    f2 = Float.parseFloat(this.csi.getProperty(str, String.valueOf(f)));
                } catch (NumberFormatException e) {
                    Log.e("TTPropHelper", e.getMessage());
                    return f;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f2;
    }

    public boolean kq(String str, boolean z2) {
        boolean z3;
        if (TextUtils.isEmpty(str)) {
            return z2;
        }
        synchronized (this.bob) {
            try {
                try {
                    fou();
                    z3 = Boolean.parseBoolean(this.csi.getProperty(str, String.valueOf(z2)));
                } catch (NumberFormatException e) {
                    Log.e("TTPropHelper", e.getMessage());
                    return z2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z3;
    }

    public boolean kq(String str) {
        boolean zContainsKey;
        synchronized (this.bob) {
            try {
                try {
                    fou();
                    zContainsKey = this.csi.containsKey(str);
                } catch (NumberFormatException e) {
                    Log.e("TTPropHelper", e.getMessage());
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zContainsKey;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(final oq oqVar, final boolean z2) {
        boolean z3;
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.kq.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (kq.this.fou) {
                    try {
                        kq.this.oq(oqVar, z2);
                    } catch (OutOfMemoryError unused) {
                    }
                }
                synchronized (kq.this.bob) {
                    kq.dgq(kq.this);
                }
            }
        };
        if (z2) {
            synchronized (this.bob) {
                z3 = this.rjo == 1;
            }
            if (z3) {
                runnable.run();
                return;
            }
        }
        com.bytedance.sdk.component.oq.kq(runnable, true ^ z2);
    }
}
