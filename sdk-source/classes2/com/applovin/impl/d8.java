package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class d8 {
    private final int a;
    private final int b;
    private final int c;
    private final int d;
    private final boolean e;
    private final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f774g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f775h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f776i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f777j;

    public d8(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        kVar.O();
        if (com.applovin.impl.sdk.o.a()) {
            kVar.O().d("VideoButtonProperties", "Updating video button properties with JSON = " + JsonUtils.maybeConvertToIndentedString(jSONObject));
        }
        this.a = JsonUtils.getInt(jSONObject, "width", 64);
        this.b = JsonUtils.getInt(jSONObject, "height", 7);
        this.c = JsonUtils.getInt(jSONObject, "margin", 20);
        this.d = JsonUtils.getInt(jSONObject, "gravity", 85);
        this.e = JsonUtils.getBoolean(jSONObject, "tap_to_fade", Boolean.FALSE).booleanValue();
        this.f = JsonUtils.getInt(jSONObject, "tap_to_fade_duration_milliseconds", 500);
        this.f774g = JsonUtils.getInt(jSONObject, "fade_in_duration_milliseconds", 500);
        this.f775h = JsonUtils.getInt(jSONObject, "fade_out_duration_milliseconds", 500);
        this.f776i = JsonUtils.getFloat(jSONObject, "fade_in_delay_seconds", 1.0f);
        this.f777j = JsonUtils.getFloat(jSONObject, "fade_out_delay_seconds", 6.0f);
    }

    public float a() {
        return this.f776i;
    }

    public long b() {
        return this.f774g;
    }

    public float c() {
        return this.f777j;
    }

    public long d() {
        return this.f775h;
    }

    public int e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d8 d8Var = (d8) obj;
        return this.a == d8Var.a && this.b == d8Var.b && this.c == d8Var.c && this.d == d8Var.d && this.e == d8Var.e && this.f == d8Var.f && this.f774g == d8Var.f774g && this.f775h == d8Var.f775h && Float.compare(d8Var.f776i, this.f776i) == 0 && Float.compare(d8Var.f777j, this.f777j) == 0;
    }

    public int f() {
        return this.b;
    }

    public int g() {
        return this.c;
    }

    public long h() {
        return this.f;
    }

    public int hashCode() {
        int i2 = ((((((((((((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + (this.e ? 1 : 0)) * 31) + this.f) * 31) + this.f774g) * 31) + this.f775h) * 31;
        float f = this.f776i;
        int iFloatToIntBits = (i2 + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31;
        float f2 = this.f777j;
        return iFloatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0);
    }

    public int i() {
        return this.a;
    }

    public boolean j() {
        return this.e;
    }

    public String toString() {
        return "VideoButtonProperties{widthPercentOfScreen=" + this.a + ", heightPercentOfScreen=" + this.b + ", margin=" + this.c + ", gravity=" + this.d + ", tapToFade=" + this.e + ", tapToFadeDurationMillis=" + this.f + ", fadeInDurationMillis=" + this.f774g + ", fadeOutDurationMillis=" + this.f775h + ", fadeInDelay=" + this.f776i + ", fadeOutDelay=" + this.f777j + '}';
    }
}
