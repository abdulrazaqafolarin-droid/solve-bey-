package cn.jpush.android.c;

import android.os.Bundle;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a {
    private String a;
    private int b;
    private Bundle c;

    public a(String str, int i2) {
        this.a = str;
        this.b = i2;
    }

    public int a() {
        return this.b;
    }

    public String toString() {
        return "CmdMessage{cmd='" + this.a + "', errorCode=" + this.b + ", extra=" + this.c + '}';
    }

    public void a(Bundle bundle) {
        this.c = bundle;
    }
}
