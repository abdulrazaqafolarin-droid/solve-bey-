package cn.jiguang.al;

import android.content.Context;
import com.azure.core.implementation.logging.LoggingKeys;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class i extends cn.jiguang.ai.a {
    private String a;
    private long b;
    private long c;
    private long d;
    private String e;

    public i(Context context) {
        super(context, "NET_DATA");
    }

    @Override // cn.jiguang.ai.a
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(LoggingKeys.URL_KEY, this.e);
            jSONObject.put("res", this.c);
            jSONObject.put("req", this.b);
            jSONObject.put("type", this.a);
            jSONObject.put("count", this.d);
        } catch (Throwable th) {
            cn.jiguang.r.f.i("NetDataLengthMonitor", "build getExtraJson data failed, " + th.getMessage());
        }
        return jSONObject;
    }

    public void b(long j2) {
        this.b = j2;
    }

    public void c(long j2) {
        this.d = j2;
    }

    public void a(long j2) {
        this.c = j2;
    }

    public void b(String str) {
        this.a = str;
    }

    public void a(String str) {
        this.e = str;
    }
}
