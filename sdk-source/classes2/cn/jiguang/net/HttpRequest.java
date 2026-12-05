package cn.jiguang.net;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class HttpRequest {
    private String a;
    private String b;
    private Map<String, String> e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Object f239g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f240h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f241i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f242j;
    private boolean n;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f243k = true;
    private boolean l = false;
    private boolean m = false;
    private int c = 10000;
    private int d = 30000;
    private Map<String, String> f = new HashMap();

    public HttpRequest(String str) {
        this.a = str;
    }

    public Object getBody() {
        return this.f239g;
    }

    public int getConnectTimeout() {
        return this.c;
    }

    public byte[] getParas() {
        Object obj = this.f239g;
        if (obj != null) {
            if (obj instanceof String) {
                if (!TextUtils.isEmpty((CharSequence) obj)) {
                    return ((String) this.f239g).getBytes();
                }
            } else if (obj instanceof byte[]) {
                return (byte[]) obj;
            }
        }
        String strJoinParasWithEncodedValue = HttpUtils.joinParasWithEncodedValue(this.e);
        if (TextUtils.isEmpty(strJoinParasWithEncodedValue)) {
            return null;
        }
        return strJoinParasWithEncodedValue.getBytes();
    }

    public Map<String, String> getParasMap() {
        return this.e;
    }

    public int getReadTimeout() {
        return this.d;
    }

    public Map<String, String> getRequestProperties() {
        return this.f;
    }

    public String getRequestProperty(String str) {
        return this.f.get(str);
    }

    public String getType() {
        return this.b;
    }

    public String getUrl() {
        return this.a;
    }

    public boolean isDoInPut() {
        return this.f241i;
    }

    public boolean isDoOutPut() {
        return this.f240h;
    }

    public boolean isHaveRspData() {
        return this.f243k;
    }

    public boolean isNeedErrorInput() {
        return this.m;
    }

    public boolean isNeedRetryIfHttpsFailed() {
        return this.n;
    }

    public boolean isRspDatazip() {
        return this.l;
    }

    public boolean isUseCaches() {
        return this.f242j;
    }

    public void setBody(Object obj) {
        this.f239g = obj;
    }

    public void setConnectTimeout(int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException("timeout can not be negative");
        }
        this.c = i2;
    }

    public void setDoInPut(boolean z) {
        this.f241i = z;
    }

    public void setDoOutPut(boolean z) {
        this.f240h = z;
    }

    public void setHaveRspData(boolean z) {
        this.f243k = z;
    }

    public void setNeedErrorInput(boolean z) {
        this.m = z;
    }

    public void setNeedRetryIfHttpsFailed(boolean z) {
        this.n = z;
    }

    public void setParasMap(Map<String, String> map) {
        this.e = map;
    }

    public void setReadTimeout(int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException("timeout can not be negative");
        }
        this.d = i2;
    }

    public void setRequestProperties(Map<String, String> map) {
        this.f = map;
    }

    public void setRequestProperty(String str, String str2) {
        this.f.put(str, str2);
    }

    public void setRspDatazip(boolean z) {
        this.l = z;
    }

    public void setType(String str) {
        this.b = str;
    }

    public void setUrl(String str) {
        this.a = str;
    }

    public void setUseCaches(boolean z) {
        this.f242j = z;
    }

    public void setUserAgent(String str) {
        this.f.put("User-Agent", str);
    }

    public HttpRequest(String str, Map<String, String> map) {
        this.a = str;
        this.e = map;
    }
}
