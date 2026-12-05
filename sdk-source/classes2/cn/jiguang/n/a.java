package cn.jiguang.n;

import cn.jiguang.internal.JConstants;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<String, d> f228k;
    public List<String> o;
    public List<String> p;
    public List<String> z;
    public boolean a = true;
    public boolean b = true;
    public boolean c = true;
    public boolean d = true;
    public boolean e = false;
    public int f = 5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f224g = 1800000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f225h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f226i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f227j = 0;
    public long l = JConstants.HOUR;
    public long m = JConstants.HOUR;
    public String n = "disable";
    public long q = 1800000;
    public long r = 1800000;
    public long s = 7200000;
    public long t = 1800000;
    public long u = 1800000;
    public long v = 21600000;
    public boolean w = false;
    public boolean x = false;
    public int y = 0;

    public String toString() {
        return "JWakeConfigInfo{wakeEnableByAppKey=" + this.a + ", beWakeEnableByAppKey=" + this.b + ", wakeEnableByUId=" + this.c + ", beWakeEnableByUId=" + this.d + ", ignorLocal=" + this.e + ", maxWakeCount=" + this.f + ", wakeInterval=" + this.f224g + ", wakeTimeEnable=" + this.f225h + ", noWakeTimeConfig=" + this.f226i + ", apiType=" + this.f227j + ", wakeTypeInfoMap=" + this.f228k + ", wakeConfigInterval=" + this.l + ", wakeReportInterval=" + this.m + ", config='" + this.n + "', pkgList=" + this.o + ", blackPackageList=" + this.p + ", accountWakeInterval=" + this.q + ", dactivityWakeInterval=" + this.r + ", activityWakeInterval=" + this.s + ", wakeReportEnable=" + this.w + ", beWakeReportEnable=" + this.x + ", appUnsupportedWakeupType=" + this.y + ", blacklistThirdPackage=" + this.z + '}';
    }
}
