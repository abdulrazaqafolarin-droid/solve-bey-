package cn.jiguang.al;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b extends k {
    private int a;
    private String b;
    private String c;
    private int d;

    public b(Context context, String str) {
        super(context, str);
        this.b = "";
        this.c = "";
        this.a = !cn.jiguang.v.b.b.get() ? 1 : 0;
    }

    public void b(int i2) {
        this.d = i2;
    }

    public void c(String str) {
        this.c = str;
    }

    @Override // cn.jiguang.al.k
    public JSONObject d() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_foreground", this.a);
        jSONObject.put("tcp_id", this.b);
        jSONObject.put("host", this.c);
        jSONObject.put("port", this.d);
        return jSONObject;
    }

    public void b(String str) {
        this.b = str;
    }
}
