package com.tiktok.appevents;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class ReferrerInfo {
    public String a;
    public long b;
    public long c;

    public ReferrerInfo(String str, long j, long j2) {
        this.a = str;
        this.b = j;
        this.c = j2;
    }

    public String getGoogleInstallReferrer() {
        return this.a;
    }

    public long getGpReferrerClickTs() {
        return this.c;
    }

    public long getGpReferrerInstallTs() {
        return this.b;
    }

    public void setGoogleInstallReferrer(String str) {
        this.a = str;
    }

    public void setGpReferrerClickTs(long j) {
        this.c = j;
    }

    public void setGpReferrerInstallTs(long j) {
        this.b = j;
    }
}
