package cn.jpush.android.data;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class JPushConfig implements Serializable {
    private static final long serialVersionUID = -3135447319267244288L;
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f359g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f360h;

    public String getMzAppId() {
        return this.e;
    }

    public String getMzAppKey() {
        return this.f;
    }

    public String getOppoAppId() {
        return this.c;
    }

    public String getOppoAppKey() {
        return this.b;
    }

    public String getOppoAppSecret() {
        return this.d;
    }

    public String getXmAppId() {
        return this.f359g;
    }

    public String getXmAppKey() {
        return this.f360h;
    }

    public String getjAppKey() {
        return this.a;
    }

    public void setMzAppId(String str) {
        this.e = str;
    }

    public void setMzAppKey(String str) {
        this.f = str;
    }

    public void setOppoAppId(String str) {
        this.c = str;
    }

    public void setOppoAppKey(String str) {
        this.b = str;
    }

    public void setOppoAppSecret(String str) {
        this.d = str;
    }

    public void setXmAppId(String str) {
        this.f359g = str;
    }

    public void setXmAppKey(String str) {
        this.f360h = str;
    }

    public void setjAppKey(String str) {
        this.a = str;
    }
}
