package cn.jiguang.n;

import android.content.Intent;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class c {
    public String a;
    public String b;
    public int c;
    public String d;
    public Intent e;
    public Intent f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f230h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f231i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f232j;
    public String l;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f229g = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f233k = 0;

    public c() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        String str = this.a;
        String str2 = ((c) obj).a;
        if (str != null) {
            return str.equals(str2);
        }
        return str2 == null;
    }

    public String toString() {
        return "JWakeTargetInfo{packageName='" + this.a + "', serviceName='" + this.b + "', targetVersion=" + this.c + ", providerAuthority='" + this.d + "', activityIntent=" + this.e + ", activityIntentBackup=" + this.f + ", wakeType=" + this.f229g + ", authenType=" + this.f230h + ", instrumentationName=" + this.f231i + ", cmd=" + this.f232j + ", delaySecTime=" + this.f233k + ", uExtra=" + this.l + '}';
    }

    public c(String str, String str2, int i2) {
        this.a = str;
        this.b = str2;
        this.c = i2;
    }
}
