package cn.jpush.android.d;

import cn.jpush.android.api.JThirdPlatFormInterface;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a implements Serializable {
    private static final long serialVersionUID = -942487107643335186L;
    public String a;
    public String b;
    public int c;

    public a() {
        this.c = -1;
    }

    public static a a(JSONObject jSONObject) {
        return new a(jSONObject.optString(JThirdPlatFormInterface.KEY_MSG_ID), jSONObject.optString("override_msg_id"), jSONObject.optInt("msg_type", -1));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (!a(this.a, aVar.a)) {
            return false;
        }
        int i2 = this.c;
        return (i2 == -1 || i2 == aVar.c) && a(this.b, aVar.b);
    }

    public String toString() {
        return "EntityKey{msg_id='" + this.a + "', override_msg_id='" + this.b + "', msgType=" + this.c + '}';
    }

    public a(d dVar) {
        this.c = -1;
        this.a = dVar.d;
        this.b = dVar.f355h;
        this.c = dVar.a;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(JThirdPlatFormInterface.KEY_MSG_ID, this.a);
            jSONObject.put("override_msg_id", this.b);
            jSONObject.put("msg_type", this.c);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public a(String str, String str2, int i2) {
        this.a = str;
        this.b = str2;
        this.c = i2;
    }

    private static boolean a(String str, String str2) {
        return (str == null && str2 == null) || (str != null && str.equals(str2));
    }
}
