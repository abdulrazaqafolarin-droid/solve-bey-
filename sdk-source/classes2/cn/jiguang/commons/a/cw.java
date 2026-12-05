package cn.jiguang.commons.a;

import android.content.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class cw {
    private String a = "";
    private Context b;

    public cw(Context context) {
        this.b = context;
    }

    public final String a() {
        String strA = cu.a(this.b).a();
        return strA == null ? "" : strA;
    }

    public final void a(String str) {
        this.a = str;
    }
}
