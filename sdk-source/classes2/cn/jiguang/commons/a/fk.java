package cn.jiguang.commons.a;

import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class fk extends a {
    private fk() {
    }

    public static fk b() {
        return fl.a;
    }

    @Override // cn.jiguang.commons.a.a
    public final String a() {
        return "JBattery";
    }

    public /* synthetic */ fk(byte b) {
        this();
    }

    @Override // cn.jiguang.commons.a.a
    public final void a(boolean z) {
        try {
            o oVar = (o) ay.a().a(o.class, 1200, z);
            if (oVar == null) {
                di.a("JBattery", "battery info null, skip report");
                return;
            }
            JSONObject jSONObjectA = oVar.a();
            di.a("JBattery", "battery info collected");
            be.a().a(jSONObjectA, "battery");
            a.a("JBattery");
        } catch (Throwable th) {
            di.d("JBattery", "battery err:" + th.getMessage());
        }
    }
}
