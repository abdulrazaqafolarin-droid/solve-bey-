package cn.jiguang.al;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.ar.n;
import cn.jiguang.ar.v;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public abstract class k extends cn.jiguang.ai.a {
    private String a;
    private String b;
    private int c;
    private long d;
    private int e;
    private int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f51g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f52h;

    public k(Context context, String str) {
        super(context, str);
        this.a = "unkown";
        this.b = "unkown";
        this.a = n.a(context);
        String strA = v.a(context, false);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        this.b = strA;
    }

    @Override // cn.jiguang.ai.a
    public JSONObject a() {
        try {
            this.d = this.f52h - this.f51g;
            JSONObject jSONObjectD = d();
            jSONObjectD.put("network_type", this.a);
            jSONObjectD.put("operate_type", this.b);
            jSONObjectD.put("signal_strength", this.c);
            jSONObjectD.put("cost_time", this.d);
            jSONObjectD.put("error_code", this.e);
            jSONObjectD.put("status_code", this.f);
            jSONObjectD.put("status_code", this.f);
            return jSONObjectD;
        } catch (JSONException e) {
            cn.jiguang.r.f.c("NetMoniter", "build netmoniter data error" + e.getMessage());
            return null;
        }
    }

    public void c(int i2) {
        this.e = i2;
    }

    public abstract JSONObject d();

    public void d(int i2) {
        this.f = i2;
    }

    public void e() {
        this.f51g = System.currentTimeMillis();
    }

    public void f() {
        this.f52h = System.currentTimeMillis();
    }
}
