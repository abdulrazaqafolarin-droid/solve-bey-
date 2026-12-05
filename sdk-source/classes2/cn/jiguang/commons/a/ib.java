package cn.jiguang.commons.a;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ib {
    private SharedPreferences a;
    private final ReentrantReadWriteLock b;
    private final ReentrantReadWriteLock.ReadLock c;
    private final ReentrantReadWriteLock.WriteLock d;

    private ib() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.b = reentrantReadWriteLock;
        this.c = reentrantReadWriteLock.readLock();
        this.d = reentrantReadWriteLock.writeLock();
        this.a = gy.a().getSharedPreferences("app_prefs", 0);
    }

    public static ib a() {
        return ic.a;
    }

    public final int b(String str, int i2) {
        this.c.lock();
        try {
            return this.a.getInt(id.a(str), i2);
        } finally {
            this.c.unlock();
        }
    }

    public final String c(String str, String str2) {
        this.c.lock();
        try {
            String string = this.a.getString(id.a(str), str2);
            if (!TextUtils.equals(string, str2)) {
                string = id.a(string);
            }
            return string;
        } finally {
            this.c.unlock();
        }
    }

    public /* synthetic */ ib(byte b) {
        this();
    }

    public final void a(String str) {
        this.d.lock();
        try {
            this.a.edit().remove(id.a(str)).apply();
        } finally {
            this.d.unlock();
        }
    }

    public final long b(String str, long j2) {
        this.c.lock();
        try {
            return this.a.getLong(id.a(str), j2);
        } finally {
            this.c.unlock();
        }
    }

    public final void a(String str, int i2) {
        this.d.lock();
        try {
            this.a.edit().putInt(id.a(str), i2).apply();
        } finally {
            this.d.unlock();
        }
    }

    public final void b(String str, String str2) {
        this.d.lock();
        try {
            this.a.edit().putString(id.a(str), id.a(str2)).commit();
        } finally {
            this.d.unlock();
        }
    }

    public final void a(String str, long j2) {
        this.d.lock();
        try {
            this.a.edit().putLong(id.a(str), j2).apply();
        } finally {
            this.d.unlock();
        }
    }

    public final boolean b(String str) {
        this.c.lock();
        try {
            return this.a.contains(id.a(str));
        } finally {
            this.c.unlock();
        }
    }

    public final void a(String str, String str2) {
        this.d.lock();
        try {
            this.a.edit().putString(id.a(str), id.a(str2)).apply();
        } finally {
            this.d.unlock();
        }
    }

    public final boolean b(String str, boolean z) {
        this.c.lock();
        try {
            return this.a.getBoolean(id.a(str), z);
        } finally {
            this.c.unlock();
        }
    }

    public final void a(String str, boolean z) {
        this.d.lock();
        try {
            this.a.edit().putBoolean(id.a(str), z).apply();
        } finally {
            this.d.unlock();
        }
    }
}
