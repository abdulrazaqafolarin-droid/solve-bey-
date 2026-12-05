package com.applovin.impl;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.applovin.impl.sdk.utils.StringUtils;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class z6 implements SharedPreferences.OnSharedPreferenceChangeListener {
    private final com.applovin.impl.sdk.k a;
    private final SharedPreferences b;
    private Integer c;
    private Integer d;
    private Integer e;
    private String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f1153g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f1154h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f1155i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f1156j;

    public z6(com.applovin.impl.sdk.k kVar) {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(com.applovin.impl.sdk.k.o());
        this.b = defaultSharedPreferences;
        this.a = kVar;
        defaultSharedPreferences.registerOnSharedPreferenceChangeListener(this);
        this.c = a(z4.u.a());
        this.d = a(z4.v.a());
        this.e = h();
        this.f = (String) a5.a(z4.x, (Object) null, defaultSharedPreferences, false);
        this.f1153g = (String) a5.a(z4.y, (Object) null, defaultSharedPreferences, false);
        this.f1154h = (String) a5.a(z4.z, (Object) null, defaultSharedPreferences, false);
        this.f1155i = (String) a5.a(z4.B, (Object) null, defaultSharedPreferences, false);
        this.f1156j = (String) a5.a(z4.D, (Object) null, defaultSharedPreferences, false);
        b(this.f1153g);
    }

    private Integer h() {
        String strA = z4.w.a();
        if (this.b.contains(strA)) {
            Integer num = (Integer) a5.a(strA, null, Integer.class, this.b, false);
            if (num != null) {
                if (num.intValue() == 1 || num.intValue() == 0) {
                    return num;
                }
                this.a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.a.O().b("TcfManager", "Integer value (" + num + ") for " + strA + " is invalid - setting GDPR Applies to null");
                }
                return null;
            }
            Long l = (Long) a5.a(strA, null, Long.class, this.b, false);
            if (l != null) {
                if (l.longValue() == 1 || l.longValue() == 0) {
                    return Integer.valueOf(l.intValue());
                }
                this.a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.a.O().b("TcfManager", "Long value (" + l + ") for " + strA + " is invalid - setting GDPR Applies to null");
                }
                return null;
            }
            Boolean bool = (Boolean) a5.a(strA, null, Boolean.class, this.b, false);
            if (bool != null) {
                return Integer.valueOf(bool.booleanValue() ? 1 : 0);
            }
            String str = (String) a5.a(strA, null, String.class, this.b, false);
            if (str != null) {
                if ("1".equals(str) || "true".equals(str)) {
                    return 1;
                }
                if ("0".equals(str) || "false".equals(str)) {
                    return 0;
                }
                this.a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.a.O().b("TcfManager", "String value (" + str + ") for " + strA + " is invalid - setting GDPR Applies to null");
                }
                return null;
            }
        }
        return null;
    }

    public Boolean a(int i2) {
        return c7.a(i2, this.f1153g);
    }

    public boolean b() {
        return c7.a(this.f1153g);
    }

    public String c() {
        return this.f1153g;
    }

    public String d() {
        return x6.a(this.c);
    }

    public Integer e() {
        return this.c;
    }

    public Integer f() {
        return this.d;
    }

    public Integer g() {
        return this.e;
    }

    public String i() {
        return a("CMP Name", d()) + a("CMP SDK ID", this.c) + a("CMP SDK Version", this.d) + a(z4.w.a(), this.e) + a(z4.x.a(), this.f) + a(z4.y.a(), this.f1153g);
    }

    public String j() {
        return this.f;
    }

    public String k() {
        return this.f1154h;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (str == null) {
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("TcfManager", "SharedPreferences are cleared - setting all stored TC data to null");
            }
            a();
            return;
        }
        if (str.equals(z4.u.a())) {
            this.c = a(str);
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.c);
            }
            this.a.Q0();
            return;
        }
        if (str.equals(z4.v.a())) {
            this.d = a(str);
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.d);
                return;
            }
            return;
        }
        if (str.equals(z4.w.a())) {
            this.e = h();
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.e);
                return;
            }
            return;
        }
        if (str.equals(z4.x.a())) {
            this.f = (String) a5.a(str, (Object) null, String.class, sharedPreferences);
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.f);
            }
            this.a.Q0();
            return;
        }
        if (str.equals(z4.y.a())) {
            this.f1153g = (String) a5.a(str, (Object) null, String.class, sharedPreferences);
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.f1153g);
            }
            b(this.f1153g);
            return;
        }
        if (str.equals(z4.z.a())) {
            this.f1154h = (String) a5.a(str, (Object) null, String.class, sharedPreferences);
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.f1154h);
                return;
            }
            return;
        }
        if (str.equals(z4.A.a())) {
            String str2 = (String) a5.a(str, (Object) null, String.class, sharedPreferences);
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + str2);
                return;
            }
            return;
        }
        if (str.equals(z4.B.a())) {
            this.f1155i = (String) a5.a(str, (Object) null, String.class, sharedPreferences);
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.f1155i);
                return;
            }
            return;
        }
        if (str.equals(z4.C.a())) {
            String str3 = (String) a5.a(str, (Object) null, String.class, sharedPreferences);
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + str3);
                return;
            }
            return;
        }
        if (str.equals(z4.D.a())) {
            this.f1156j = (String) a5.a(str, (Object) null, String.class, sharedPreferences);
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.f1156j);
                return;
            }
            return;
        }
        if (str.contains("IABTCF_PublisherRestrictions")) {
            String str4 = (String) a5.a(str, (Object) null, String.class, sharedPreferences);
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + str4);
            }
        }
    }

    private Integer a(String str) {
        if (this.b.contains(str)) {
            Integer num = (Integer) a5.a(str, null, Integer.class, this.b, false);
            if (num != null) {
                return num;
            }
            Long l = (Long) a5.a(str, null, Long.class, this.b, false);
            if (l != null && l.longValue() >= -2147483648L && l.longValue() <= 2147483647L) {
                return Integer.valueOf(l.intValue());
            }
            String str2 = (String) a5.a(str, null, String.class, this.b, false);
            if (str2 != null) {
                if (StringUtils.isNumeric(str2)) {
                    return Integer.valueOf(Integer.parseInt(str2));
                }
                this.a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.a.O().b("TcfManager", "String value (" + str2 + ") for " + str + " is not numeric - storing value as null");
                }
            }
        }
        return null;
    }

    public Boolean b(int i2) {
        String str = this.f1155i;
        if (str == null) {
            return null;
        }
        return Boolean.valueOf(c7.a(str, i2 - 1));
    }

    public Boolean c(int i2) {
        String str = this.f1156j;
        if (str == null) {
            return null;
        }
        return Boolean.valueOf(c7.a(str, i2 - 1));
    }

    public Boolean d(int i2) {
        String str = this.f1154h;
        if (str == null) {
            return null;
        }
        return Boolean.valueOf(c7.a(str, i2 - 1));
    }

    private void b(String str) {
        this.a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.a.O().a("TcfManager", "Attempting to update consent from Additional Consent string: " + str);
        }
        Boolean boolA = c7.a(1301, str);
        if (boolA != null) {
            if (boolA.booleanValue()) {
                this.a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.a.O().a("TcfManager", "Found AppLovin ID in the list of consented ATP IDs - setting user consent to true");
                }
                p0.b(true, com.applovin.impl.sdk.k.o());
            } else {
                this.a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.a.O().a("TcfManager", "Could not find AppLovin ID in the list of consented ATP IDs - setting user consent to false");
                }
                p0.b(false, com.applovin.impl.sdk.k.o());
            }
            this.a.Q0();
            return;
        }
        this.a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.a.O().a("TcfManager", "AC string is not valid or AppLovin was not listed on the CMP flow - no consent update");
        }
    }

    private void a() {
        this.c = null;
        this.e = null;
        this.f = null;
        this.f1153g = null;
        this.f1154h = null;
    }

    private String a(String str, Object obj) {
        StringBuilder sb = new StringBuilder();
        sb.append("\n");
        sb.append(str);
        sb.append(" - ");
        sb.append(obj != null ? obj.toString() : "No value set");
        return sb.toString();
    }
}
