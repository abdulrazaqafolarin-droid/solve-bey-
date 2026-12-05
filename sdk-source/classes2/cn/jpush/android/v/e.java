package cn.jpush.android.v;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public abstract class e extends SQLiteOpenHelper {
    private volatile int a;
    private volatile int b;
    private volatile SQLiteDatabase c;
    private volatile SQLiteDatabase d;
    private final Object e;
    private final Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f407g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f408h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f409i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final SQLiteDatabase.CursorFactory f410j;

    public e(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i2) {
        super(context, str, cursorFactory, i2);
        this.a = 0;
        this.b = 0;
        this.e = new Object();
        this.f = new Object();
        this.f407g = context;
        this.f408h = str;
        this.f409i = i2;
        this.f410j = cursorFactory;
    }

    public boolean a(boolean z) {
        try {
            if (z) {
                synchronized (this.e) {
                    getWritableDatabase();
                    this.b++;
                }
                return true;
            }
            synchronized (this.f) {
                getReadableDatabase();
                this.a++;
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0024 A[Catch: all -> 0x001c, TryCatch #1 {all -> 0x001c, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0013, B:19:0x002b, B:15:0x001e, B:17:0x0024, B:18:0x0029), top: B:44:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x004f A[Catch: all -> 0x0047, TryCatch #0 {all -> 0x0047, blocks: (B:25:0x0032, B:27:0x0036, B:29:0x003e, B:38:0x0056, B:34:0x0049, B:36:0x004f, B:37:0x0054), top: B:42:0x0032 }] */
    public void b(boolean z) {
        if (z) {
            synchronized (this.e) {
                try {
                    if (this.d == null || !this.d.isOpen()) {
                        this.b = 0;
                        if (this.d != null) {
                            this.d.close();
                        }
                        this.d = null;
                    } else {
                        int i2 = this.b - 1;
                        this.b = i2;
                        if (i2 <= 0) {
                            this.b = 0;
                            if (this.d != null) {
                                this.d.close();
                            }
                            this.d = null;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        synchronized (this.f) {
            try {
                if (this.c == null || !this.c.isOpen()) {
                    this.a = 0;
                    if (this.c != null) {
                        this.c.close();
                    }
                    this.c = null;
                } else {
                    int i3 = this.a - 1;
                    this.a = i3;
                    if (i3 <= 0) {
                        this.a = 0;
                        if (this.c != null) {
                            this.c.close();
                        }
                        this.c = null;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public SQLiteDatabase getReadableDatabase() {
        if (this.c == null || !this.c.isOpen()) {
            synchronized (this.f) {
                if (this.c == null || !this.c.isOpen()) {
                    try {
                        getWritableDatabase();
                    } catch (SQLiteException unused) {
                    }
                    String path = this.f407g.getDatabasePath(this.f408h).getPath();
                    this.c = SQLiteDatabase.openDatabase(path, this.f410j, 1);
                    if (this.c.getVersion() != this.f409i) {
                        throw new SQLiteException("Can't upgrade read-only database from version " + this.c.getVersion() + " to " + this.f409i + ": " + path);
                    }
                    this.a = 0;
                    onOpen(this.c);
                }
            }
        }
        return this.c;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public SQLiteDatabase getWritableDatabase() {
        if (this.d == null || !this.d.isOpen()) {
            synchronized (this.e) {
                try {
                    if (this.d == null || !this.d.isOpen()) {
                        this.b = 0;
                        this.d = super.getWritableDatabase();
                        this.d.enableWriteAheadLogging();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.d;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    @Deprecated
    public void close() {
    }
}
