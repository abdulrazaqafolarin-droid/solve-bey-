package cn.jiguang.aj;

import android.content.Context;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a extends cn.jiguang.ai.a {
    private int a;

    public a(Context context) {
        super(context, "COLD_BOOT_APP");
    }

    @Override // cn.jiguang.ai.a
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("count", this.a);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public void a(int i2) {
        this.a = i2;
    }
}
