package cn.jiguang.z;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class e {
    int a = 0;
    public long b;
    public String c;
    int d;
    int e;
    long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    byte[] f305g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    long f306h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    long f307i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f308j;

    public e(long j2, String str, int i2, int i3, long j3, long j4, byte[] bArr) {
        this.b = j2;
        this.c = str;
        this.d = i2;
        this.e = i3;
        this.f = j3;
        this.f307i = j4;
        this.f305g = bArr;
        if (j4 > 0) {
            this.f308j = true;
        }
    }

    public void a() {
        this.a++;
    }

    public String toString() {
        return "InnerRequest{times=" + this.a + ", requestId=" + this.b + ", sdkType='" + this.c + "', command=" + this.d + ", ver=" + this.e + ", rid=" + this.f + ", reqeustTime=" + this.f306h + ", timeout=" + this.f307i + '}';
    }
}
