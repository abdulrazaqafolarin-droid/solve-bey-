package com.applovin.impl;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.util.Consumer;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.webkit.ProxyConfig;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinErrorCodes;
import com.applovin.sdk.AppLovinEventParameters;
import com.azure.core.implementation.logging.LoggingKeys;
import java.net.MalformedURLException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class q0 {
    private static final List e = Arrays.asList("5.0/i", "4.0/ad", "1.0/mediate");
    private final com.applovin.impl.sdk.k a;
    private final com.applovin.impl.sdk.o b;
    private final b4 c;
    private d d;

    public static class b {
        private long a;
        private long b;

        public long a() {
            return this.a;
        }

        public long b() {
            return this.b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(long j2) {
            this.a = j2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(long j2) {
            this.b = j2;
        }
    }

    public class c implements Consumer {
        private final String a;
        private final com.applovin.impl.sdk.network.a b;
        private final String c;
        private final Object d;
        private final boolean e;
        private final b f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final e f991g;

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(b4.d dVar) {
            int i2;
            long jE = dVar.e();
            Object objA = null;
            try {
                try {
                    int iC = dVar.c();
                    try {
                        if (iC <= 0) {
                            q0.this.a(this.c, this.a, iC, jE, (Throwable) null);
                            this.f991g.a(this.a, iC, null, null);
                            return;
                        }
                        if (iC < 200 || iC >= 400) {
                            this.f991g.a(this.a, iC, null, null);
                            return;
                        }
                        b bVar = this.f;
                        if (bVar != null) {
                            bVar.a(jE);
                        }
                        q0.this.a(this.c, this.a, iC, jE);
                        byte[] bArrD = dVar.d();
                        if (n7.h(com.applovin.impl.sdk.k.o()) && (!this.e || u4.b(bArrD) != u4.a.V2)) {
                            q0.this.a.t().a(bArrD != null ? new String(dVar.d(), Charset.forName("UTF-8")) : "", this.a, this.b.b() != null ? this.b.b().toString() : "");
                        }
                        if (bArrD == null) {
                            this.f991g.a(this.a, this.d, iC);
                            return;
                        }
                        String str = new String(dVar.d(), Charset.forName("UTF-8"));
                        b bVar2 = this.f;
                        if (bVar2 != null) {
                            bVar2.b(bArrD.length);
                            if (this.b.r()) {
                                q0.this.d = new d(this.b.f(), bArrD.length, jE);
                            }
                        }
                        if (this.e) {
                            String strB = u4.b(bArrD, q0.this.a.i0(), q0.this.a);
                            if (strB == null) {
                                HashMap map = new HashMap(2);
                                map.put("request", StringUtils.getHostAndPath(this.a));
                                map.put("response", str);
                                q0.this.a.F().trackEvent("rdf", map);
                            }
                            str = strB;
                        }
                        try {
                            this.f991g.a(this.a, q0.this.a(str, this.d), iC);
                        } catch (Throwable th) {
                            String str2 = "Unable to parse response from " + StringUtils.getHostAndPath(this.a) + " because of " + th.getClass().getName() + " : " + th.getMessage();
                            com.applovin.impl.sdk.o unused = q0.this.b;
                            if (com.applovin.impl.sdk.o.a()) {
                                q0.this.b.a("ConnectionManager", str2, th);
                            }
                            q0.this.a.D().a("ConnectionManager", "failedToParseResponse", th, CollectionUtils.hashMap(LoggingKeys.URL_KEY, StringUtils.getHostAndPath(this.a)));
                            this.f991g.a(this.a, AppLovinErrorCodes.INVALID_RESPONSE, str2, null);
                        }
                    } catch (MalformedURLException e) {
                        e = e;
                        i2 = iC;
                        if (this.d != null) {
                            q0.this.a(this.c, this.a, i2, jE, e);
                            this.f991g.a(this.a, -901, e.getMessage(), null);
                        } else {
                            q0.this.a(this.c, this.a, i2, jE);
                            this.f991g.a(this.a, this.d, -901);
                        }
                    }
                } catch (MalformedURLException e2) {
                    e = e2;
                    i2 = 0;
                }
            } catch (Throwable th2) {
                int iB = dVar.b();
                try {
                    byte[] bArrF = dVar.f();
                    String str3 = new String(bArrF);
                    if (bArrF != null) {
                        if (this.e) {
                            str3 = u4.b(bArrF, q0.this.a.i0(), q0.this.a);
                        }
                        objA = q0.this.a(str3, this.d);
                    }
                } catch (Throwable unused2) {
                }
                q0.this.a(this.c, this.a, iB, jE, th2);
                this.f991g.a(this.a, iB, th2.getMessage(), objA);
            }
        }

        private c(String str, com.applovin.impl.sdk.network.a aVar, String str2, Object obj, boolean z, b bVar, e eVar) {
            this.a = str;
            this.b = aVar;
            this.c = str2;
            this.d = obj;
            this.e = z;
            this.f = bVar;
            this.f991g = eVar;
        }
    }

    public static class d {
        private final long a = System.currentTimeMillis();
        private final String b;
        private final long c;
        private final long d;

        public d(String str, long j2, long j3) {
            this.b = str;
            this.c = j2;
            this.d = j3;
        }

        public boolean a(Object obj) {
            return obj instanceof d;
        }

        public long b() {
            return this.c;
        }

        public long c() {
            return this.a;
        }

        public String d() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (!dVar.a(this) || c() != dVar.c() || b() != dVar.b() || a() != dVar.a()) {
                return false;
            }
            String strD = d();
            String strD2 = dVar.d();
            return strD != null ? strD.equals(strD2) : strD2 == null;
        }

        public int hashCode() {
            long jC = c();
            long jB = b();
            int i2 = ((((int) (jC ^ (jC >>> 32))) + 59) * 59) + ((int) (jB ^ (jB >>> 32)));
            long jA = a();
            String strD = d();
            return (((i2 * 59) + ((int) ((jA >>> 32) ^ jA))) * 59) + (strD == null ? 43 : strD.hashCode());
        }

        public String toString() {
            return "ConnectionManager.RequestMeasurement(timestampMillis=" + c() + ", urlHostAndPathString=" + d() + ", responseSizeBytes=" + b() + ", connectionTimeMillis=" + a() + ")";
        }

        public long a() {
            return this.d;
        }
    }

    public interface e {
        void a(String str, int i2, String str2, Object obj);

        void a(String str, Object obj, int i2);
    }

    public q0(com.applovin.impl.sdk.k kVar) {
        this.a = kVar;
        this.b = kVar.O();
        b4 b4Var = new b4(kVar);
        this.c = b4Var;
        b4Var.a();
    }

    /* JADX WARN: Code duplicated, block: B:77:0x021f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0221 A[Catch: all -> 0x0146, TryCatch #1 {all -> 0x0146, blocks: (B:37:0x00fa, B:39:0x010a, B:43:0x0136, B:42:0x0132, B:46:0x014b, B:49:0x0170, B:51:0x018c, B:57:0x01ae, B:73:0x0207, B:76:0x0216, B:78:0x0221, B:59:0x01b2, B:62:0x01ba, B:68:0x01d2, B:70:0x01d8, B:71:0x01f2, B:53:0x019b, B:79:0x0224, B:81:0x022a, B:82:0x0240, B:64:0x01cb), top: B:99:0x00fa, inners: #0 }] */
    public void a(com.applovin.impl.sdk.network.a aVar, b bVar, e eVar) {
        byte[] bytes;
        byte[] bArrA;
        if (aVar != null) {
            String strF = aVar.f();
            String strH = aVar.h();
            if (strF == null) {
                throw new IllegalArgumentException("No endpoint specified");
            }
            if (strH == null) {
                throw new IllegalArgumentException("No method specified");
            }
            if (eVar != null) {
                if (!strF.toLowerCase().startsWith(ProxyConfig.MATCH_HTTP)) {
                    String str = "Requested postback submission to non HTTP endpoint " + strF + "; skipping...";
                    com.applovin.impl.sdk.o.h("ConnectionManager", str);
                    eVar.a(strF, AppLovinErrorCodes.INVALID_URL, str, null);
                    return;
                }
                String httpsString = StringUtils.toHttpsString(strF);
                HashMap map = new HashMap(2);
                boolean zM = aVar.m();
                u4.a aVarA = ((Boolean) this.a.a(x4.o5)).booleanValue() ? u4.a.a(((Integer) this.a.a(x4.l5)).intValue()) : aVar.e();
                long jA = n7.a(this.a);
                if ((aVar.i() != null && !aVar.i().isEmpty()) || aVar.c() > 0) {
                    Map mapI = aVar.i();
                    Boolean bool = (Boolean) this.a.a(x4.i3);
                    if (mapI != null && aVar.c() > 0) {
                        mapI.put("current_retry_attempt", String.valueOf(aVar.c()));
                    }
                    if (zM) {
                        String strA = n7.a(mapI, bool.booleanValue());
                        String strB = u4.b(strA, jA, aVarA, this.a.i0(), this.a);
                        if (StringUtils.isValidString(strA) && TextUtils.isEmpty(strB)) {
                            map.put(AppLovinEventParameters.SEARCH_QUERY, strA);
                        }
                        httpsString = StringUtils.appendQueryParameter(httpsString, TtmlNode.TAG_P, strB);
                    } else {
                        httpsString = StringUtils.appendQueryParameters(httpsString, mapI, bool.booleanValue());
                    }
                }
                String str2 = httpsString;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    Boolean boolEndsWith = StringUtils.endsWith(StringUtils.getHostAndPath(str2), e);
                    if (com.applovin.impl.sdk.o.a()) {
                        com.applovin.impl.sdk.o oVar = this.b;
                        StringBuilder sb = new StringBuilder();
                        sb.append("Sending ");
                        sb.append(strH);
                        sb.append(" request to id=#");
                        sb.append(str2.hashCode());
                        sb.append(" \"");
                        sb.append(boolEndsWith.booleanValue() ? str2 : StringUtils.getHostAndPath(str2));
                        sb.append("\"...");
                        oVar.d("ConnectionManager", sb.toString());
                    }
                    b4.c.a aVarA2 = new b4.c.a().a(str2).b(strH).a(aVar.g()).a(aVar.l());
                    if (aVar.b() != null) {
                        if (zM) {
                            bytes = u4.a(aVar.b().toString(), jA, aVarA, this.a.i0(), this.a);
                            if (bytes == null) {
                                map.put("body", aVar.b().toString());
                            }
                        } else {
                            bytes = aVar.b().toString().getBytes("UTF-8");
                        }
                        byte[] bArr = bytes;
                        if ((!zM || aVarA != u4.a.V2) && aVar.o() && bArr != null && bArr.length > ((Integer) this.a.a(x4.J5)).intValue()) {
                            try {
                                bArrA = n7.a(bArr);
                            } catch (Throwable th) {
                                if (com.applovin.impl.sdk.o.a()) {
                                    this.b.a("ConnectionManager", "Failed to gzip POST body for request " + a(str2), th);
                                }
                                this.a.D().a("ConnectionManager", "gzip", th, CollectionUtils.hashMap(LoggingKeys.URL_KEY, StringUtils.getHostAndPath(str2)));
                                bArrA = null;
                            }
                            aVarA2.a("Content-Type", "application/json; charset=utf-8");
                            if (!aVar.o() && bArrA != null) {
                                aVarA2.a("Content-Encoding", "gzip");
                                aVarA2.a(bArrA);
                            } else if (bArr != null) {
                                aVarA2.a(bArr);
                            }
                        } else {
                            bArrA = null;
                            aVarA2.a("Content-Type", "application/json; charset=utf-8");
                            if (!aVar.o()) {
                                if (bArr != null) {
                                    aVarA2.a(bArr);
                                }
                            } else if (bArr != null) {
                                aVarA2.a(bArr);
                            }
                        }
                        a(strH, str2, 0, SystemClock.elapsedRealtime() - jElapsedRealtime, th);
                        eVar.a(str2, 0, th.getMessage(), null);
                        return;
                    }
                    if (!map.isEmpty()) {
                        map.put("request", StringUtils.getHostAndPath(str2));
                        this.a.F().trackEvent("ref", map);
                    }
                    try {
                        this.c.a(aVarA2.a(new c(str2, aVar, strH, aVar.d(), zM, bVar, eVar)).a(this.a.q0().c()).a());
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } else {
                throw new IllegalArgumentException("No callback specified");
            }
        } else {
            throw new IllegalArgumentException("No request specified");
        }
    }

    public d a() {
        return this.d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object a(String str, Object obj) {
        if (obj == null) {
            return str;
        }
        if (str != null && str.length() >= 3) {
            if (obj instanceof JSONObject) {
                return new JSONObject(str);
            }
            if (obj instanceof p8) {
                return q8.a(str, this.a);
            }
            if (obj instanceof String) {
                return str;
            }
            if (com.applovin.impl.sdk.o.a()) {
                this.b.b("ConnectionManager", "Failed to process response of type '" + obj.getClass().getName() + "'");
            }
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, int i2, long j2) {
        if (com.applovin.impl.sdk.o.a()) {
            this.b.d("ConnectionManager", "Successful " + str + " returned " + i2 + " in " + (j2 / 1000.0f) + " s over " + r0.g(this.a) + " to " + a(str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, int i2, long j2, Throwable th) {
        if (com.applovin.impl.sdk.o.a()) {
            this.b.a("ConnectionManager", "Failed " + str + " returned " + i2 + " in " + (j2 / 1000.0f) + " s over " + r0.g(this.a) + " to " + a(str2), th);
        }
    }

    private String a(String str) {
        return "#" + str.hashCode() + " \"" + StringUtils.getHostAndPath(str) + "\"";
    }
}
