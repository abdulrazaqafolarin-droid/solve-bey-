package cn.jiguang.commons.a;

import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class n {
    public String a;
    public String b;
    public String c;
    public int d;
    public int e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f178h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f179i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f180j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f181k;
    public String[] l;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n.class == obj.getClass()) {
            n nVar = (n) obj;
            if (this.d != nVar.d) {
                return false;
            }
            String str = this.b;
            String str2 = nVar.b;
            if (str != null) {
                return str.equals(str2);
            }
            if (str2 == null) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return "JAppInfo{appName='" + this.a + "', packageName='" + this.b + "', versionName='" + this.c + "', versionCode=" + this.d + ", installType=" + this.e + ", thirdSdkType=" + this.f + ", signMd5='" + this.f177g + "', signSha1='" + this.f178h + "', signSha256='" + this.f179i + "', firstInstallTime=" + this.f180j + ", lastUpdateTime=" + this.f181k + ", requestedPermissions=" + Arrays.toString(this.l) + '}';
    }
}
