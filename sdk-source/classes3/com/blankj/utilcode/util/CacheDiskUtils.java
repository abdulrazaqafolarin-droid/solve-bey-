package com.blankj.utilcode.util;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import com.blankj.utilcode.constant.CacheConstants;
import java.io.File;
import java.io.FilenameFilter;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class CacheDiskUtils implements CacheConstants {
    public static final Map<String, CacheDiskUtils> f = new HashMap();
    public final String a;
    public final File b;
    public final long c;
    public final int d;
    public DiskCacheManager e;

    public static final class DiskCacheHelper {
        public static byte[] d(byte[] bArr, int i, int i2) {
            int i3 = i2 - i;
            if (i3 >= 0) {
                byte[] bArr2 = new byte[i3];
                System.arraycopy(bArr, i, bArr2, 0, Math.min(bArr.length - i, i3));
                return bArr2;
            }
            throw new IllegalArgumentException(i + " > " + i2);
        }

        public static String e(int i) {
            return String.format(Locale.getDefault(), "_$%010d$_", Long.valueOf((System.currentTimeMillis() / 1000) + ((long) i)));
        }

        public static byte[] f(byte[] bArr) {
            return h(bArr) ? d(bArr, 14, bArr.length) : bArr;
        }

        public static long g(byte[] bArr) {
            if (h(bArr)) {
                try {
                    return Long.parseLong(new String(d(bArr, 2, 12))) * 1000;
                } catch (NumberFormatException unused) {
                }
            }
            return -1L;
        }

        public static boolean h(byte[] bArr) {
            return bArr != null && bArr.length >= 14 && bArr[0] == 95 && bArr[1] == 36 && bArr[12] == 36 && bArr[13] == 95;
        }

        public static boolean i(byte[] bArr) {
            long jG = g(bArr);
            return jG != -1 && System.currentTimeMillis() > jG;
        }

        public static byte[] j(int i, byte[] bArr) {
            byte[] bytes = e(i).getBytes();
            byte[] bArr2 = new byte[bytes.length + bArr.length];
            System.arraycopy(bytes, 0, bArr2, 0, bytes.length);
            System.arraycopy(bArr, 0, bArr2, bytes.length, bArr.length);
            return bArr2;
        }
    }

    public static final class DiskCacheManager {
        public final AtomicLong a;
        public final AtomicInteger b;
        public final long c;
        public final int d;
        public final Map<File, Long> e;
        public final File f;
        public final Thread g;

        public final boolean l() {
            File[] fileArrListFiles = this.f.listFiles(new FilenameFilter() { // from class: com.blankj.utilcode.util.CacheDiskUtils.DiskCacheManager.2
                @Override // java.io.FilenameFilter
                public boolean accept(File file, String str) {
                    return str.startsWith("cdu_");
                }
            });
            boolean z2 = true;
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                for (File file : fileArrListFiles) {
                    if (file.delete()) {
                        this.a.addAndGet(-file.length());
                        this.b.addAndGet(-1);
                        this.e.remove(file);
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    this.e.clear();
                    this.a.set(0L);
                    this.b.set(0);
                }
            }
            return z2;
        }

        public final int m() {
            v();
            return this.b.get();
        }

        public final String n(String str) {
            return "cdu_" + str.substring(0, 3) + str.substring(3).hashCode();
        }

        public final long o() {
            v();
            return this.a.get();
        }

        public final File p(String str) {
            v();
            File file = new File(this.f, n(str));
            if (file.exists()) {
                this.b.addAndGet(-1);
                this.a.addAndGet(-file.length());
            }
            return file;
        }

        public final File q(String str) {
            File file = new File(this.f, n(str));
            if (file.exists()) {
                return file;
            }
            return null;
        }

        public final void r(File file) {
            this.b.addAndGet(1);
            this.a.addAndGet(file.length());
            while (true) {
                if (this.b.get() <= this.d && this.a.get() <= this.c) {
                    return;
                }
                this.a.addAndGet(-t());
                this.b.addAndGet(-1);
            }
        }

        public final boolean s(String str) {
            File fileQ = q(str);
            if (fileQ == null) {
                return true;
            }
            if (!fileQ.delete()) {
                return false;
            }
            this.a.addAndGet(-fileQ.length());
            this.b.addAndGet(-1);
            this.e.remove(fileQ);
            return true;
        }

        public final long t() {
            File key;
            if (this.e.isEmpty()) {
                return 0L;
            }
            Long l2 = Long.MAX_VALUE;
            Set<Map.Entry<File, Long>> setEntrySet = this.e.entrySet();
            synchronized (this.e) {
                try {
                    key = null;
                    for (Map.Entry<File, Long> entry : setEntrySet) {
                        Long value = entry.getValue();
                        if (value.longValue() < l2.longValue()) {
                            key = entry.getKey();
                            l2 = value;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (key == null) {
                return 0L;
            }
            long length = key.length();
            if (!key.delete()) {
                return 0L;
            }
            this.e.remove(key);
            return length;
        }

        public final void u(File file) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long lValueOf = Long.valueOf(jCurrentTimeMillis);
            file.setLastModified(jCurrentTimeMillis);
            this.e.put(file, lValueOf);
        }

        public final void v() {
            try {
                this.g.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        public DiskCacheManager(final File file, long j, int i) {
            this.e = Collections.synchronizedMap(new HashMap());
            this.f = file;
            this.c = j;
            this.d = i;
            this.a = new AtomicLong();
            this.b = new AtomicInteger();
            Thread thread = new Thread(new Runnable() { // from class: com.blankj.utilcode.util.CacheDiskUtils.DiskCacheManager.1
                @Override // java.lang.Runnable
                public void run() {
                    File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: com.blankj.utilcode.util.CacheDiskUtils.DiskCacheManager.1.1
                        @Override // java.io.FilenameFilter
                        public boolean accept(File file2, String str) {
                            return str.startsWith("cdu_");
                        }
                    });
                    if (fileArrListFiles != null) {
                        int length = 0;
                        int i2 = 0;
                        for (File file2 : fileArrListFiles) {
                            length = (int) (((long) length) + file2.length());
                            i2++;
                            DiskCacheManager.this.e.put(file2, Long.valueOf(file2.lastModified()));
                        }
                        DiskCacheManager.this.a.getAndAdd(length);
                        DiskCacheManager.this.b.getAndAdd(i2);
                    }
                }
            });
            this.g = thread;
            thread.start();
        }
    }

    public CacheDiskUtils(String str, File file, long j, int i) {
        this.a = str;
        this.b = file;
        this.c = j;
        this.d = i;
    }

    public static CacheDiskUtils getInstance() {
        return getInstance("", Long.MAX_VALUE, Integer.MAX_VALUE);
    }

    public final DiskCacheManager a() {
        if (this.b.exists()) {
            if (this.e == null) {
                this.e = new DiskCacheManager(this.b, this.c, this.d);
            }
        } else if (this.b.mkdirs()) {
            this.e = new DiskCacheManager(this.b, this.c, this.d);
        } else {
            Log.e("CacheDiskUtils", "can't make dirs in " + this.b.getAbsolutePath());
        }
        return this.e;
    }

    public final byte[] b(@NonNull String str) {
        return c(str, null);
    }

    public final byte[] c(@NonNull String str, byte[] bArr) {
        File fileQ;
        DiskCacheManager diskCacheManagerA = a();
        if (diskCacheManagerA == null || (fileQ = diskCacheManagerA.q(str)) == null) {
            return bArr;
        }
        byte[] bArrO0 = UtilsBridge.O0(fileQ);
        if (DiskCacheHelper.i(bArrO0)) {
            diskCacheManagerA.s(str);
            return bArr;
        }
        diskCacheManagerA.u(fileQ);
        return DiskCacheHelper.f(bArrO0);
    }

    public boolean clear() {
        DiskCacheManager diskCacheManagerA = a();
        if (diskCacheManagerA == null) {
            return true;
        }
        return diskCacheManagerA.l();
    }

    public final void d(String str, byte[] bArr, int i) {
        DiskCacheManager diskCacheManagerA;
        if (bArr == null || (diskCacheManagerA = a()) == null) {
            return;
        }
        if (i >= 0) {
            bArr = DiskCacheHelper.j(i, bArr);
        }
        File fileP = diskCacheManagerA.p(str);
        UtilsBridge.g1(fileP, bArr);
        diskCacheManagerA.u(fileP);
        diskCacheManagerA.r(fileP);
    }

    public Bitmap getBitmap(@NonNull String str) {
        return getBitmap(str, null);
    }

    public byte[] getBytes(@NonNull String str) {
        return getBytes(str, null);
    }

    public int getCacheCount() {
        DiskCacheManager diskCacheManagerA = a();
        if (diskCacheManagerA == null) {
            return 0;
        }
        return diskCacheManagerA.m();
    }

    public long getCacheSize() {
        DiskCacheManager diskCacheManagerA = a();
        if (diskCacheManagerA == null) {
            return 0L;
        }
        return diskCacheManagerA.o();
    }

    public Drawable getDrawable(@NonNull String str) {
        return getDrawable(str, null);
    }

    public JSONArray getJSONArray(@NonNull String str) {
        return getJSONArray(str, null);
    }

    public JSONObject getJSONObject(@NonNull String str) {
        return getJSONObject(str, null);
    }

    public <T> T getParcelable(@NonNull String str, @NonNull Parcelable.Creator<T> creator) {
        return (T) getParcelable(str, creator, null);
    }

    public Object getSerializable(@NonNull String str) {
        return getSerializable(str, null);
    }

    public String getString(@NonNull String str) {
        return getString(str, null);
    }

    public void put(@NonNull String str, byte[] bArr) {
        put(str, bArr, -1);
    }

    public boolean remove(@NonNull String str) {
        DiskCacheManager diskCacheManagerA = a();
        if (diskCacheManagerA == null) {
            return true;
        }
        if (diskCacheManagerA.s("by_" + str)) {
            if (diskCacheManagerA.s("st_" + str)) {
                if (diskCacheManagerA.s("jo_" + str)) {
                    if (diskCacheManagerA.s("ja_" + str)) {
                        if (diskCacheManagerA.s("bi_" + str)) {
                            if (diskCacheManagerA.s("dr_" + str)) {
                                if (diskCacheManagerA.s("pa_" + str)) {
                                    if (diskCacheManagerA.s("se_" + str)) {
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public String toString() {
        return this.a + "@" + Integer.toHexString(hashCode());
    }

    public static CacheDiskUtils getInstance(String str) {
        return getInstance(str, Long.MAX_VALUE, Integer.MAX_VALUE);
    }

    public Bitmap getBitmap(@NonNull String str, Bitmap bitmap) {
        byte[] bArrB = b("bi_" + str);
        return bArrB == null ? bitmap : UtilsBridge.j(bArrB);
    }

    public byte[] getBytes(@NonNull String str, byte[] bArr) {
        return c("by_" + str, bArr);
    }

    public Drawable getDrawable(@NonNull String str, Drawable drawable) {
        byte[] bArrB = b("dr_" + str);
        return bArrB == null ? drawable : UtilsBridge.k(bArrB);
    }

    public JSONArray getJSONArray(@NonNull String str, JSONArray jSONArray) {
        byte[] bArrB = b("ja_" + str);
        return bArrB == null ? jSONArray : UtilsBridge.m(bArrB);
    }

    public JSONObject getJSONObject(@NonNull String str, JSONObject jSONObject) {
        byte[] bArrB = b("jo_" + str);
        return bArrB == null ? jSONObject : UtilsBridge.n(bArrB);
    }

    public <T> T getParcelable(@NonNull String str, @NonNull Parcelable.Creator<T> creator, T t2) {
        byte[] bArrB = b("pa_" + str);
        return bArrB == null ? t2 : (T) UtilsBridge.p(bArrB, creator);
    }

    public Object getSerializable(@NonNull String str, Object obj) {
        byte[] bArrB = b("se_" + str);
        return bArrB == null ? obj : UtilsBridge.o(bArrB);
    }

    public String getString(@NonNull String str, String str2) {
        byte[] bArrB = b("st_" + str);
        return bArrB == null ? str2 : UtilsBridge.q(bArrB);
    }

    public void put(@NonNull String str, byte[] bArr, int i) {
        d("by_" + str, bArr, i);
    }

    public static CacheDiskUtils getInstance(long j, int i) {
        return getInstance("", j, i);
    }

    public void put(@NonNull String str, String str2) {
        put(str, str2, -1);
    }

    public static CacheDiskUtils getInstance(String str, long j, int i) {
        if (UtilsBridge.C0(str)) {
            str = "cacheUtils";
        }
        return getInstance(new File(Utils.getApp().getCacheDir(), str), j, i);
    }

    public void put(@NonNull String str, String str2, int i) {
        d("st_" + str, UtilsBridge.Z0(str2), i);
    }

    public void put(@NonNull String str, JSONObject jSONObject) {
        put(str, jSONObject, -1);
    }

    public void put(@NonNull String str, JSONObject jSONObject, int i) {
        d("jo_" + str, UtilsBridge.F0(jSONObject), i);
    }

    public static CacheDiskUtils getInstance(@NonNull File file) {
        return getInstance(file, Long.MAX_VALUE, Integer.MAX_VALUE);
    }

    public void put(@NonNull String str, JSONArray jSONArray) {
        put(str, jSONArray, -1);
    }

    public static CacheDiskUtils getInstance(@NonNull File file, long j, int i) {
        String str = file.getAbsoluteFile() + "_" + j + "_" + i;
        Map<String, CacheDiskUtils> map = f;
        CacheDiskUtils cacheDiskUtils = map.get(str);
        if (cacheDiskUtils == null) {
            synchronized (CacheDiskUtils.class) {
                try {
                    cacheDiskUtils = map.get(str);
                    if (cacheDiskUtils == null) {
                        CacheDiskUtils cacheDiskUtils2 = new CacheDiskUtils(str, file, j, i);
                        map.put(str, cacheDiskUtils2);
                        cacheDiskUtils = cacheDiskUtils2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return cacheDiskUtils;
    }

    public void put(@NonNull String str, JSONArray jSONArray, int i) {
        d("ja_" + str, UtilsBridge.E0(jSONArray), i);
    }

    public void put(@NonNull String str, Bitmap bitmap) {
        put(str, bitmap, -1);
    }

    public void put(@NonNull String str, Bitmap bitmap, int i) {
        d("bi_" + str, UtilsBridge.f(bitmap), i);
    }

    public void put(@NonNull String str, Drawable drawable) {
        put(str, drawable, -1);
    }

    public void put(@NonNull String str, Drawable drawable, int i) {
        d("dr_" + str, UtilsBridge.y(drawable), i);
    }

    public void put(@NonNull String str, Parcelable parcelable) {
        put(str, parcelable, -1);
    }

    public void put(@NonNull String str, Parcelable parcelable, int i) {
        d("pa_" + str, UtilsBridge.J0(parcelable), i);
    }

    public void put(@NonNull String str, Serializable serializable) {
        put(str, serializable, -1);
    }

    public void put(@NonNull String str, Serializable serializable, int i) {
        d("se_" + str, UtilsBridge.W0(serializable), i);
    }
}
