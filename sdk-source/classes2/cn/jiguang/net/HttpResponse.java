package cn.jiguang.net;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class HttpResponse {
    private String a;
    private String b;
    private Map<String, Object> c;
    private int d;
    private long e;
    private boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f244g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f245h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f246i;

    public HttpResponse() {
        this.f245h = -1;
        this.f246i = -1;
        this.c = new HashMap();
    }

    private int a() {
        int iIndexOf;
        try {
            String str = (String) this.c.get("cache-control");
            if (TextUtils.isEmpty(str) || (iIndexOf = str.indexOf("max-age=")) == -1) {
                return -1;
            }
            int iIndexOf2 = str.indexOf(",", iIndexOf);
            int i2 = iIndexOf + 8;
            return Integer.parseInt(iIndexOf2 != -1 ? str.substring(i2, iIndexOf2) : str.substring(i2));
        } catch (Exception unused) {
            return -1;
        }
    }

    private long b() {
        int iA = a();
        if (iA != -1) {
            return System.currentTimeMillis() + ((long) (iA * 1000));
        }
        if (TextUtils.isEmpty(getExpiresHeader())) {
            return -1L;
        }
        return HttpUtils.parseGmtTime(getExpiresHeader());
    }

    public long getExpiredTime() {
        if (this.f244g) {
            return this.e;
        }
        this.f244g = true;
        long jB = b();
        this.e = jB;
        return jB;
    }

    public String getExpiresHeader() {
        try {
            Map<String, Object> map = this.c;
            if (map == null) {
                return null;
            }
            return (String) map.get("expires");
        } catch (Exception unused) {
            return null;
        }
    }

    public String getResponseBody() {
        return this.b;
    }

    public int getResponseCode() {
        return this.f245h;
    }

    public Map<String, Object> getResponseHeaders() {
        return this.c;
    }

    public int getStatusCode() {
        return this.f246i;
    }

    public int getType() {
        return this.d;
    }

    public String getUrl() {
        return this.a;
    }

    public boolean isExpired() {
        return System.currentTimeMillis() > this.e;
    }

    public boolean isInCache() {
        return this.f;
    }

    public void setExpiredTime(long j2) {
        this.f244g = true;
        this.e = j2;
    }

    public HttpResponse setInCache(boolean z) {
        this.f = z;
        return this;
    }

    public void setResponseBody(String str) {
        this.b = str;
    }

    public void setResponseCode(int i2) {
        this.f245h = i2;
    }

    public void setResponseHeader(String str, String str2) {
        Map<String, Object> map = this.c;
        if (map != null) {
            map.put(str, str2);
        }
    }

    public void setResponseHeaders(Map<String, Object> map) {
        this.c = map;
    }

    public void setStatusCode(int i2) {
        this.f246i = i2;
    }

    public void setType(int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException("The type of HttpResponse cannot be smaller than 0.");
        }
        this.d = i2;
    }

    public void setUrl(String str) {
        this.a = str;
    }

    public String toString() {
        return "HttpResponse{responseBody='" + this.b + "', responseCode=" + this.f245h + '}';
    }

    public HttpResponse(String str) {
        this.f245h = -1;
        this.f246i = -1;
        this.a = str;
        this.d = 0;
        this.f = false;
        this.f244g = false;
        this.c = new HashMap();
    }
}
