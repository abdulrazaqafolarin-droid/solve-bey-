package com.applovin.impl;

import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import cn.jpush.android.api.InAppSlotParams;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class y7 implements q4 {
    private String a;
    private String b;
    private String c;
    private boolean d;
    private long e = -1;
    private int f = -1;

    private y7() {
    }

    public static y7 a(p8 p8Var, s7 s7Var, com.applovin.impl.sdk.k kVar) {
        List<String> listExplode;
        int size;
        long seconds;
        if (p8Var == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        try {
            String strD = p8Var.d();
            if (TextUtils.isEmpty(strD)) {
                kVar.O();
                if (com.applovin.impl.sdk.o.a()) {
                    kVar.O().b("VastTracker", "Unable to create tracker. Could not find URL.");
                }
                return null;
            }
            y7 y7Var = new y7();
            y7Var.c = strD;
            y7Var.a = (String) p8Var.a().get(TtmlNode.ATTR_ID);
            y7Var.b = (String) p8Var.a().get(InAppSlotParams.SLOT_KEY.EVENT);
            y7Var.d = ((Boolean) kVar.a(x4.j5)).booleanValue();
            if (s7Var != null) {
                y7Var.d = JsonUtils.getBoolean(s7Var.b(), "vast_fire_trackers_from_webview", Boolean.valueOf(y7Var.d)).booleanValue();
            }
            y7Var.f = a(y7Var.b(), s7Var);
            String str = (String) p8Var.a().get("offset");
            if (StringUtils.isValidString(str)) {
                String strTrim = str.trim();
                if (strTrim.contains("%")) {
                    y7Var.f = StringUtils.parseInt(strTrim.substring(0, strTrim.length() - 1));
                } else if (strTrim.contains(":") && (size = (listExplode = CollectionUtils.explode(strTrim, ":")).size()) > 0) {
                    int i2 = size - 1;
                    long j2 = 0;
                    for (int i3 = i2; i3 >= 0; i3--) {
                        String str2 = listExplode.get(i3);
                        if (StringUtils.isNumeric(str2)) {
                            int i4 = Integer.parseInt(str2);
                            if (i3 == i2) {
                                seconds = i4;
                            } else if (i3 == size - 2) {
                                seconds = TimeUnit.MINUTES.toSeconds(i4);
                            } else if (i3 == size - 3) {
                                seconds = TimeUnit.HOURS.toSeconds(i4);
                            }
                            j2 += seconds;
                        }
                    }
                    y7Var.e = j2;
                    y7Var.f = -1;
                }
            }
            return y7Var;
        } catch (Throwable th) {
            kVar.O();
            if (com.applovin.impl.sdk.o.a()) {
                kVar.O().a("VastTracker", "Error occurred while initializing", th);
            }
            kVar.D().a("VastTracker", th);
            return null;
        }
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y7)) {
            return false;
        }
        y7 y7Var = (y7) obj;
        if (this.e != y7Var.e || this.f != y7Var.f) {
            return false;
        }
        String str = this.a;
        if (str == null ? y7Var.a != null : !str.equals(y7Var.a)) {
            return false;
        }
        String str2 = this.b;
        if (str2 == null ? y7Var.b == null : str2.equals(y7Var.b)) {
            return this.c.equals(y7Var.c);
        }
        return false;
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        int iHashCode2 = (((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.c.hashCode()) * 31;
        long j2 = this.e;
        return ((iHashCode2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.f;
    }

    public String toString() {
        return "VastTracker{identifier='" + this.a + "', event='" + this.b + "', uriString='" + this.c + "', offsetSeconds=" + this.e + ", offsetPercent=" + this.f + '}';
    }

    public boolean a(long j2, int i2) {
        long j3 = this.e;
        boolean z = j3 >= 0;
        boolean z2 = j2 >= j3;
        int i3 = this.f;
        return (z && z2) || ((i3 >= 0) && (i2 >= i3));
    }

    private static int a(String str, s7 s7Var) {
        if (TtmlNode.START.equalsIgnoreCase(str)) {
            return 0;
        }
        if ("firstQuartile".equalsIgnoreCase(str)) {
            return 25;
        }
        if ("midpoint".equalsIgnoreCase(str)) {
            return 50;
        }
        if ("thirdQuartile".equalsIgnoreCase(str)) {
            return 75;
        }
        if (!"complete".equalsIgnoreCase(str)) {
            return -1;
        }
        if (s7Var != null) {
            return s7Var.g();
        }
        return 95;
    }

    public static y7 a(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        if (jSONObject == null) {
            return null;
        }
        y7 y7Var = new y7();
        String string = JsonUtils.getString(jSONObject, "uri_string", "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        y7Var.c = string;
        y7Var.a = JsonUtils.getString(jSONObject, "identifier", "");
        y7Var.b = JsonUtils.getString(jSONObject, InAppSlotParams.SLOT_KEY.EVENT, "");
        y7Var.e = JsonUtils.getLong(jSONObject, "offset_seconds", -1L);
        y7Var.f = JsonUtils.getInt(jSONObject, "offset_percent", -1);
        return y7Var;
    }

    @Override // com.applovin.impl.q4
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "identifier", this.a);
        JsonUtils.putString(jSONObject, InAppSlotParams.SLOT_KEY.EVENT, this.b);
        JsonUtils.putString(jSONObject, "uri_string", this.c);
        JsonUtils.putLong(jSONObject, "offset_seconds", this.e);
        JsonUtils.putInt(jSONObject, "offset_percent", this.f);
        return jSONObject;
    }
}
