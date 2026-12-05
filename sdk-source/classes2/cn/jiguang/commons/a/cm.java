package cn.jiguang.commons.a;

import android.content.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class cm {
    private String a = "";
    private Context b;

    public cm(Context context) {
        this.b = context;
    }

    public final String a() {
        String strA = ck.a(this.b).a();
        return strA == null ? "" : strA;
    }
}
