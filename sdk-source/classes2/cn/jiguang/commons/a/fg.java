package cn.jiguang.commons.a;

import android.os.Build;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class fg implements ex {
    final /* synthetic */ be a;
    final /* synthetic */ ff b;

    public fg(ff ffVar, be beVar) {
        this.b = ffVar;
        this.a = beVar;
    }

    @Override // cn.jiguang.commons.a.ex
    public final void a(g gVar) {
        try {
            if (this.a.d()) {
                return;
            }
            if (gVar == null) {
                di.d("JBluetooth", "ble info null");
                return;
            }
            JSONObject jSONObjectA = gVar.a();
            if (jSONObjectA.length() <= 0 || !jSONObjectA.has("pls") || jSONObjectA.getJSONArray("pls").length() <= 0) {
                di.a("JBluetooth", "ble no devices");
                return;
            }
            be.a().a(jSONObjectA, "ble_info");
            he.c(Build.MANUFACTURER + "_ble_info", jSONObjectA.toString());
            ff ffVar = this.b;
            a.a("JBluetooth");
            di.a("JBluetooth", "ble cl success");
        } catch (Throwable th) {
            di.d("JBluetooth", "ble report err:" + th.getMessage());
        }
    }

    @Override // cn.jiguang.commons.a.ex
    public final void a(String str) {
        di.d("JBluetooth", "ble scan err:" + str);
    }
}
