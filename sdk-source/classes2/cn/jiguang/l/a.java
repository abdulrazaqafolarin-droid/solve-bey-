package cn.jiguang.l;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.media3.extractor.ogg.OggPageHeader;
import cn.jiguang.d.b;
import cn.jiguang.internal.JConstants;
import cn.jiguang.r.f;
import cn.jiguang.t.g;
import com.adjust.sdk.Constants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a extends cn.jiguang.h.a {
    private Context a;
    private Bundle b;
    private String c = "";
    private int d = 0;
    private int e = 0;
    private int f = 0;

    /* JADX INFO: renamed from: cn.jiguang.l.a$a, reason: collision with other inner class name */
    public static class C0022a {
        public static int a(int i2, int i3, int i4) {
            return ((i2 & 15) << 6) | ((i3 & OggPageHeader.MAX_SEGMENT_COUNT) << 2) | (i4 & OggPageHeader.MAX_SEGMENT_COUNT);
        }
    }

    private JSONObject a(String str, int i2, int i3) {
        int i4;
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONArray.put(i2);
            jSONArray.put(i3);
            if (!"core".equals(str)) {
                if (Constants.PUSH.equals(str)) {
                    jSONArray.put(cn.jiguang.d.a.c());
                    i4 = this.f;
                } else {
                    "JAD".equals(str);
                }
                jSONObject2.put(str, jSONArray);
                jSONObject.put("type", "sdk_type");
                jSONObject.put("itime", b.b(this.a));
                jSONObject.put("sdk", jSONObject2);
                return jSONObject;
            }
            jSONArray.put(JConstants.SDK_VERSION_INT);
            i4 = this.f;
            jSONArray.put(i4);
            jSONObject2.put(str, jSONArray);
            jSONObject.put("type", "sdk_type");
            jSONObject.put("itime", b.b(this.a));
            jSONObject.put("sdk", jSONObject2);
            return jSONObject;
        } catch (JSONException e) {
            f.i("JType", "package json exception: " + e.getMessage());
            return null;
        }
    }

    public static int d() {
        return 1;
    }

    public static int e() {
        if (cn.jiguang.a.a.b()) {
            return 1;
        }
        return cn.jiguang.a.a.d != JConstants.SDK_VERSION_INT ? 2 : 0;
    }

    @Override // cn.jiguang.h.a
    public String b(Context context) {
        this.a = context;
        return "JType";
    }

    @Override // cn.jiguang.h.a
    public boolean c() {
        Bundle bundle = this.b;
        if (bundle == null) {
            return false;
        }
        this.c = bundle.getString("name");
        this.d = this.b.getInt("custom", 0);
        this.e = this.b.getInt("dynamic", 0);
        this.f = this.b.getInt("sdk_v", 0);
        f.c("JType", "parseBundle type:" + this.c + ",custom:" + this.d + ",dynamic:" + this.e + ",sdkVersion:" + this.f);
        boolean zA = a(this.a, this.c, this.d, this.e, this.f);
        if (zA) {
            String str = this.d + "," + this.e;
            cn.jiguang.h.b.b(this.a, this.c, this.f);
            cn.jiguang.h.b.a(this.a, this.c, str);
        } else {
            f.c("JType", "type [" + this.c + "] data not change");
        }
        return zA;
    }

    @Override // cn.jiguang.h.a
    public void a(String str, Bundle bundle) {
        this.b = bundle;
    }

    @Override // cn.jiguang.h.a
    public void d(Context context, String str) {
    }

    @Override // cn.jiguang.h.a
    public void e(Context context, String str) {
        JSONObject jSONObjectA = a(this.c, this.d, this.e);
        if (jSONObjectA == null) {
            f.i("JType", "there are no data to report");
            return;
        }
        g.a(context, jSONObjectA);
        cn.jiguang.h.b.f(context, "JType" + this.c);
    }

    private static boolean a(Context context, String str, int i2, int i3, int i4) {
        if (TextUtils.isEmpty(str) || i2 < 0 || i3 < 0) {
            return false;
        }
        int iM = cn.jiguang.h.b.m(context, str);
        f.c("JType", "[isTypeReportEnable],lastversion:" + iM + ",curversion:" + i4 + ",type:" + str);
        if (iM != i4) {
            return true;
        }
        if (Math.abs(System.currentTimeMillis() - cn.jiguang.h.b.g(context, "JType" + str)) > 15724800000L) {
            return true;
        }
        return !cn.jiguang.h.b.l(context, str).equals(i2 + "," + i3);
    }
}
