package cn.jiguang.push.asus;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jpush.android.f.c;
import cn.jpush.android.f.f;
import cn.jpush.android.i.b;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public abstract class PushMessageReceiver extends BroadcastReceiver {
    private static ExecutorService a;

    public void a(Context context, long j2, String str, String str2) {
        JSONObject jSONObject;
        b.a("PushMessageReceiver", "receive cmd:" + str + ",rid:" + j2 + ",content:" + str2);
        if (TextUtils.isEmpty(str2)) {
            jSONObject = null;
        } else {
            try {
                jSONObject = new JSONObject(str2);
            } catch (JSONException e) {
                e.printStackTrace();
                jSONObject = null;
            }
        }
        JSONObject jSONObject2 = jSONObject;
        if (jSONObject2 == null) {
            b.g("PushMessageReceiver", "handle json null");
            return;
        }
        try {
            a(context, str, j2, jSONObject2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public abstract void a(Context context, cn.jpush.android.c.a aVar);

    public abstract void a(Context context, String str);

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (a == null) {
            a = Executors.newSingleThreadExecutor();
        }
        a.execute(new a(this, context, intent));
    }

    public final void a(Context context, Intent intent) {
        if ("com.ups.push.PUSH_RESPONSE".equals(intent.getAction())) {
            a(context, intent.getLongExtra("message_rid", -1L), intent.getStringExtra("message_cmd"), intent.getStringExtra("message_content"));
        }
    }

    private void a(Context context, String str, long j2, JSONObject jSONObject) {
        cn.jpush.android.c.a aVar;
        int iOptInt;
        JSONObject jSONObject2;
        JSONObject jSONObject3 = jSONObject;
        char c = 5;
        if (jSONObject3.has("cmd_msg_result")) {
            iOptInt = jSONObject3.optInt("cmd_msg_result");
            if (iOptInt != 0) {
                b.c("PushMessageReceiver", "errorCode:" + iOptInt);
                if (iOptInt == 2) {
                    iOptInt = f.d;
                } else if (iOptInt == 5) {
                    iOptInt = f.c;
                } else if (iOptInt == 1) {
                    iOptInt = f.f370g;
                }
            }
            aVar = new cn.jpush.android.c.a(str, iOptInt);
        } else {
            aVar = null;
            iOptInt = 3;
        }
        if (jSONObject3.has("cmd_msg_result_content")) {
            try {
                jSONObject2 = new JSONObject(jSONObject3.getString("cmd_msg_result_content"));
            } catch (Throwable unused) {
                jSONObject2 = null;
            }
            if (jSONObject2 != null) {
                jSONObject3 = jSONObject2;
            }
        }
        if (TextUtils.isEmpty(str)) {
            a(context, aVar);
            return;
        }
        str.hashCode();
        byte b = -1;
        switch (str.hashCode()) {
            case -530269543:
                if (str.equals("ups.register")) {
                    b = 0;
                }
                break;
            case -129063684:
                if (str.equals("ups.turnOff")) {
                    b = 1;
                }
                break;
            case -76940622:
                if (str.equals("ups.unregister")) {
                    b = 2;
                }
                break;
            case 685741602:
                if (str.equals("ups.pushStatus")) {
                    b = 3;
                }
                break;
            case 1306253107:
                if (str.equals("ups.login")) {
                    c = 4;
                    b = c;
                }
                break;
            case 2074046642:
                if (str.equals("ups.turnOn")) {
                    b = c;
                }
                break;
        }
        switch (b) {
            case 0:
                String strOptString = jSONObject3.optString("registrationId", "");
                cn.jpush.android.f.b bVar = new cn.jpush.android.f.b(str, j2);
                cn.jpush.android.e.a aVarA = cn.jpush.android.f.a.a(bVar);
                if (aVarA != null) {
                    cn.jpush.android.f.a.b(bVar);
                }
                if (!TextUtils.isEmpty(strOptString)) {
                    b.b("PushMessageReceiver", "register succ.");
                    if (aVarA != null) {
                        aVarA.a(new cn.jpush.android.e.b(0, strOptString, "successs"));
                    }
                    a(context, strOptString);
                    cn.jpush.android.a.b.a(strOptString);
                    return;
                }
                if (iOptInt != 1) {
                    a(context, aVar);
                    if (aVarA != null) {
                        aVarA.a(new cn.jpush.android.e.b(aVar.a(), "", "failed"));
                        return;
                    }
                    return;
                }
                return;
            case 1:
            case 5:
                break;
            case 2:
                if (iOptInt == 0) {
                    cn.jpush.android.a.b.a("");
                }
                cn.jpush.android.f.b bVar2 = new cn.jpush.android.f.b(str, j2);
                cn.jpush.android.e.a aVarA2 = cn.jpush.android.f.a.a(bVar2);
                if (aVarA2 != null) {
                    cn.jpush.android.f.a.b(bVar2);
                    aVarA2.a(new cn.jpush.android.e.b(iOptInt, "", iOptInt == 0 ? "success" : "failed"));
                    return;
                }
                return;
            case 3:
                Bundle bundle = new Bundle();
                bundle.putBoolean("isPushStopped", jSONObject3.optBoolean("isPushStopped", false));
                if (aVar != null) {
                    aVar.a(bundle);
                }
                break;
            case 4:
                b.b("PushMessageReceiver", "logined");
                if (TextUtils.isEmpty(c.b) || !TextUtils.isEmpty(cn.jpush.android.a.b.b(context))) {
                    return;
                }
                cn.jpush.android.h.a.a(context, c.b, null);
                return;
            default:
                b.d("PushMessageReceiver", "unkown cmd:" + str);
                return;
        }
        a(context, aVar);
    }
}
