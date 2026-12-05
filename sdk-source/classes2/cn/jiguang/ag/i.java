package cn.jiguang.ag;

import com.adjust.sdk.AdjustConfig;
import java.util.Date;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class i {
    private final Date a;
    private Date b;
    private final AtomicInteger c;
    private final UUID d;
    private Boolean e;
    private a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Long f41g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Double f42h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f43i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f44j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f45k;
    private final Object l;

    public enum a {
        Ok,
        Exited,
        Crashed
    }

    public i() {
        this(a.Ok, cn.jiguang.ar.f.c(), cn.jiguang.ar.f.c(), 0, UUID.randomUUID(), Boolean.TRUE, null, null, null, null, AdjustConfig.ENVIRONMENT_PRODUCTION);
    }

    private double b(Date date) {
        return Math.abs(date.getTime() - this.a.getTime()) / 1000.0d;
    }

    private long c(Date date) {
        long time = date.getTime();
        return time < 0 ? Math.abs(time) : time;
    }

    public Date a() {
        Date date = this.a;
        if (date == null) {
            return null;
        }
        return (Date) date.clone();
    }

    public int d() {
        return this.c.get();
    }

    public a e() {
        return this.f;
    }

    public Long f() {
        return this.f41g;
    }

    public Double g() {
        return this.f42h;
    }

    public Date h() {
        Date date = this.b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public void i() {
        a(cn.jiguang.ar.f.c());
    }

    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public i clone() {
        return new i(this.f, this.a, this.b, this.c.get(), this.d, this.e, this.f41g, this.f42h, this.f43i, this.f44j, this.f45k);
    }

    public i(a aVar, Date date, Date date2, int i2, UUID uuid, Boolean bool, Long l, Double d, String str, String str2, String str3) {
        this.l = new Object();
        this.f = aVar;
        this.a = date;
        this.b = date2;
        this.c = new AtomicInteger(i2);
        this.d = uuid;
        this.e = bool;
        this.f41g = l;
        this.f42h = d;
        this.f43i = str;
        this.f44j = str2;
        this.f45k = str3;
    }

    public void a(Date date) {
        synchronized (this.l) {
            try {
                this.e = null;
                if (this.f == a.Ok) {
                    this.f = a.Exited;
                }
                if (date == null) {
                    date = cn.jiguang.ar.f.c();
                }
                this.b = date;
                Date date2 = this.b;
                if (date2 != null) {
                    this.f42h = Double.valueOf(b(date2));
                    this.f41g = Long.valueOf(c(this.b));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public UUID b() {
        return this.d;
    }

    public Boolean c() {
        return this.e;
    }

    public boolean a(a aVar, String str, boolean z) {
        boolean z2;
        boolean z3;
        synchronized (this.l) {
            z2 = true;
            if (aVar != null) {
                try {
                    this.f = aVar;
                    z3 = true;
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                z3 = false;
            }
            if (str != null) {
                this.f44j = str;
                z3 = true;
            }
            if (z) {
                this.c.addAndGet(1);
            } else {
                z2 = z3;
            }
            if (z2) {
                this.e = null;
                Date dateC = cn.jiguang.ar.f.c();
                this.b = dateC;
                if (dateC != null) {
                    this.f41g = Long.valueOf(c(dateC));
                }
            }
        }
        return z2;
    }
}
