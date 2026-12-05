package com.unity3d.scar.adapter.common.scarads;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class ScarAdMetadata {
    public String a;
    public String b;
    public String c;
    public String d;
    public Integer e;

    public ScarAdMetadata(String str, String str2) {
        this(str, str2, null, null, null);
    }

    public String getAdString() {
        return this.d;
    }

    public String getAdUnitId() {
        return this.c;
    }

    public String getPlacementId() {
        return this.a;
    }

    public String getQueryId() {
        return this.b;
    }

    public Integer getVideoLengthMs() {
        return this.e;
    }

    public ScarAdMetadata(String str, String str2, String str3, String str4, Integer num) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = num;
    }
}
