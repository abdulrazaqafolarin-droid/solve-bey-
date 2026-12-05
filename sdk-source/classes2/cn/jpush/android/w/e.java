package cn.jpush.android.w;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.ad.n;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import com.applovin.shadow.okio.Utf8;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.TrustManager;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class e {
    public static final String a = cn.jpush.android.ad.e.b(new byte[]{32, 0, 14, 41, 38, 38, Utf8.REPLACEMENT_BYTE, 1, 23, 43});

    public static d a(Context context, c cVar) {
        return a(context, cVar, true, false);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0243 A[Catch: all -> 0x024f, TryCatch #12 {all -> 0x024f, blocks: (B:105:0x0236, B:107:0x0243, B:108:0x024b, B:117:0x026d, B:111:0x0254, B:113:0x0258, B:114:0x0261, B:116:0x0265), top: B:140:0x0236 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0254 A[Catch: all -> 0x024f, TryCatch #12 {all -> 0x024f, blocks: (B:105:0x0236, B:107:0x0243, B:108:0x024b, B:117:0x026d, B:111:0x0254, B:113:0x0258, B:114:0x0261, B:116:0x0265), top: B:140:0x0236 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0258 A[Catch: all -> 0x024f, TryCatch #12 {all -> 0x024f, blocks: (B:105:0x0236, B:107:0x0243, B:108:0x024b, B:117:0x026d, B:111:0x0254, B:113:0x0258, B:114:0x0261, B:116:0x0265), top: B:140:0x0236 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0261 A[Catch: all -> 0x024f, TryCatch #12 {all -> 0x024f, blocks: (B:105:0x0236, B:107:0x0243, B:108:0x024b, B:117:0x026d, B:111:0x0254, B:113:0x0258, B:114:0x0261, B:116:0x0265), top: B:140:0x0236 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0265 A[Catch: all -> 0x024f, TryCatch #12 {all -> 0x024f, blocks: (B:105:0x0236, B:107:0x0243, B:108:0x024b, B:117:0x026d, B:111:0x0254, B:113:0x0258, B:114:0x0261, B:116:0x0265), top: B:140:0x0236 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x026d A[Catch: all -> 0x024f, TRY_LEAVE, TryCatch #12 {all -> 0x024f, blocks: (B:105:0x0236, B:107:0x0243, B:108:0x024b, B:117:0x026d, B:111:0x0254, B:113:0x0258, B:114:0x0261, B:116:0x0265), top: B:140:0x0236 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0290  */
    /* JADX WARN: Code duplicated, block: B:51:0x013c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0182  */
    /* JADX WARN: Code duplicated, block: B:82:0x01aa A[Catch: all -> 0x0198, IOException -> 0x019e, MalformedURLException -> 0x01a2, TryCatch #13 {MalformedURLException -> 0x01a2, IOException -> 0x019e, all -> 0x0198, blocks: (B:59:0x0169, B:72:0x0189, B:74:0x018f, B:82:0x01aa, B:83:0x01b5), top: B:151:0x0169 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01d0 A[PHI: r1 r4 r15 r16
  0x01d0: PHI (r1v10 ??) = (r1v24 ??), (r1v25 ??), (r1v26 ??) binds: [B:100:0x022e, B:123:0x02bf, B:84:0x01c7] A[DONT_GENERATE, DONT_INLINE]
  0x01d0: PHI (r4v8 java.io.InputStream) = (r4v3 java.io.InputStream), (r4v6 java.io.InputStream), (r4v15 java.io.InputStream) binds: [B:100:0x022e, B:123:0x02bf, B:84:0x01c7] A[DONT_GENERATE, DONT_INLINE]
  0x01d0: PHI (r15v8 java.net.HttpURLConnection) = (r15v4 java.net.HttpURLConnection), (r15v6 java.net.HttpURLConnection), (r15v9 java.net.HttpURLConnection) binds: [B:100:0x022e, B:123:0x02bf, B:84:0x01c7] A[DONT_GENERATE, DONT_INLINE]
  0x01d0: PHI (r16v9 java.io.OutputStream) = (r16v5 java.io.OutputStream), (r16v7 java.io.OutputStream), (r16v18 java.io.OutputStream) binds: [B:100:0x022e, B:123:0x02bf, B:84:0x01c7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Instruction removed from duplicated block: B:117:0x026d, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [cn.jpush.android.w.c] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v9 */
    public static d a(Context context, c cVar, boolean z, boolean z2) throws Throwable {
        OutputStream outputStream;
        HttpURLConnection httpURLConnectionA;
        InputStream inputStream;
        InputStream inputStream2;
        InputStream inputStream3;
        String str;
        ?? r1;
        InputStream inputStream4;
        HttpsURLConnection httpsURLConnection;
        HostnameVerifier aVar;
        int length;
        byte[] bArrA;
        String str2;
        ?? r2 = cVar;
        int length2 = 0;
        InputStream errorStream = null;
        errorStream = null;
        errorStream = null;
        errorStream = null;
        errorStream = null;
        errorStream = null;
        errorStream = null;
        errorStream = null;
        errorStream = null;
        errorStream = null;
        errorStream = null;
        errorStream = null;
        errorStream = null;
        errorStream = null;
        HttpURLConnection httpURLConnection = null;
        errorStream = null;
        if (r2 == 0) {
            return null;
        }
        d dVar = new d(cVar.a());
        if (JCoreHelper.isAuth(context)) {
            boolean zIsContinueBusiness = JCoreHelper.isContinueBusiness(context);
            Logger.w("HttpUtils", " https sdk continueBusiness=" + zIsContinueBusiness);
            try {
                if (zIsContinueBusiness) {
                    try {
                        httpURLConnectionA = a(context, cVar.a());
                        try {
                            URL url = httpURLConnectionA.getURL();
                            Logger.v("HttpUtils", "host:" + url.getHost() + ",port:" + url.getPort());
                            a((c) r2, httpURLConnectionA);
                            if (httpURLConnectionA instanceof HttpsURLConnection) {
                                try {
                                    if (cVar.f() != null) {
                                        SSLContext sSLContext = SSLContext.getInstance("TLS");
                                        sSLContext.init(null, new TrustManager[]{cVar.f()}, new SecureRandom());
                                        ((HttpsURLConnection) httpURLConnectionA).setSSLSocketFactory(sSLContext.getSocketFactory());
                                    }
                                    if (cVar.g() != null) {
                                        httpsURLConnection = (HttpsURLConnection) httpURLConnectionA;
                                        aVar = cVar.g();
                                    } else {
                                        httpsURLConnection = (HttpsURLConnection) httpURLConnectionA;
                                        aVar = new a(httpURLConnectionA.getURL().getHost());
                                    }
                                    httpsURLConnection.setHostnameVerifier(aVar);
                                } catch (Throwable th) {
                                    Logger.ww("HttpUtils", "set ssl config error:" + th.getMessage());
                                }
                            }
                            if (z || z2) {
                                httpURLConnectionA.setRequestMethod(z2 ? "PUT" : "POST");
                                httpURLConnectionA.setDoOutput(true);
                                httpURLConnectionA.setDoInput(true);
                                httpURLConnectionA.setUseCaches(cVar.d());
                                byte[] bArrH = cVar.h();
                                if (bArrH != null) {
                                    length = bArrH.length;
                                    OutputStream outputStream2 = httpURLConnectionA.getOutputStream();
                                    try {
                                        outputStream2.write(bArrH);
                                        outputStream = outputStream2;
                                    } catch (MalformedURLException e) {
                                        e = e;
                                        inputStream3 = null;
                                        outputStream = outputStream2;
                                        Logger.w("HttpUtils", "http post  error:" + e.getMessage());
                                        dVar.a(3004);
                                        dVar.a("MalformedURLException");
                                        n.a((Closeable) errorStream);
                                        n.a((Closeable) inputStream3);
                                        n.a(outputStream);
                                        r1 = inputStream3;
                                        r2 = inputStream3;
                                        if (httpURLConnectionA != null) {
                                            httpURLConnectionA.disconnect();
                                            r2 = r1;
                                        }
                                        return dVar;
                                    } catch (IOException e2) {
                                        e = e2;
                                        inputStream4 = null;
                                        inputStream2 = null;
                                        outputStream = outputStream2;
                                        httpURLConnection = httpURLConnectionA;
                                        r2 = inputStream4;
                                        try {
                                            dVar.a(2998);
                                            dVar.a("网络错误");
                                            if (e instanceof SocketTimeoutException) {
                                                dVar.a(3001);
                                                str = "请求超时";
                                            } else {
                                                if (!(e instanceof UnknownHostException)) {
                                                    if (e instanceof SSLHandshakeException) {
                                                        dVar.a(3005);
                                                        str = "SSL失败";
                                                    } else {
                                                        Logger.w("HttpUtils", "http post IOException error:" + e.getMessage());
                                                        n.a((Closeable) inputStream2);
                                                        n.a((Closeable) r2);
                                                        n.a(outputStream);
                                                        if (httpURLConnection != null) {
                                                            httpURLConnection.disconnect();
                                                        }
                                                    }
                                                    return dVar;
                                                }
                                                dVar.a(3003);
                                                str = "域名无效";
                                            }
                                            dVar.a(str);
                                            Logger.w("HttpUtils", "http post IOException error:" + e.getMessage());
                                            n.a((Closeable) inputStream2);
                                            n.a((Closeable) r2);
                                            n.a(outputStream);
                                            if (httpURLConnection != null) {
                                                httpURLConnection.disconnect();
                                            }
                                            return dVar;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            httpURLConnectionA = httpURLConnection;
                                            errorStream = inputStream2;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        inputStream = null;
                                        outputStream = outputStream2;
                                        Logger.w("HttpUtils", "http post Exception error:" + th);
                                        dVar.a(3006);
                                        dVar.a("UNKnow execption" + th.getMessage());
                                        n.a((Closeable) errorStream);
                                        n.a((Closeable) inputStream);
                                        n.a(outputStream);
                                        r1 = inputStream;
                                        r2 = inputStream;
                                        if (httpURLConnectionA != null) {
                                            httpURLConnectionA.disconnect();
                                            r2 = r1;
                                        }
                                        return dVar;
                                    }
                                } else {
                                    length = 0;
                                    outputStream = null;
                                }
                                try {
                                    int responseCode = httpURLConnectionA.getResponseCode();
                                    dVar.a(responseCode);
                                    try {
                                        inputStream2 = httpURLConnectionA.getInputStream();
                                    } catch (Throwable th4) {
                                        Logger.d("HttpUtils", "get input stream error:" + th4.getMessage());
                                        inputStream2 = null;
                                    }
                                    try {
                                        if (cVar.j() || inputStream2 == null) {
                                            bArrA = null;
                                        } else {
                                            try {
                                                bArrA = a(inputStream2);
                                                if (bArrA != null) {
                                                    try {
                                                        if (cVar.k()) {
                                                            bArrA = n.a(bArrA);
                                                        }
                                                    } catch (Throwable unused) {
                                                    }
                                                }
                                            } catch (Throwable unused2) {
                                                bArrA = null;
                                            }
                                        }
                                        if (bArrA == null && responseCode != 200 && cVar.e()) {
                                            errorStream = httpURLConnectionA.getErrorStream();
                                            bArrA = a(errorStream);
                                        }
                                        if (bArrA != null) {
                                            length2 = bArrA.length;
                                            dVar.a(new String(bArrA, "UTF-8"));
                                        }
                                        JCoreHelper.netMonitor(context, cVar.a(), cVar.l(), length, length2);
                                        a(httpURLConnectionA, dVar);
                                        n.a((Closeable) inputStream2);
                                        n.a((Closeable) errorStream);
                                        n.a(outputStream);
                                        r1 = r2;
                                    } catch (MalformedURLException e3) {
                                        e = e3;
                                        inputStream3 = errorStream;
                                        errorStream = inputStream2;
                                        Logger.w("HttpUtils", "http post  error:" + e.getMessage());
                                        dVar.a(3004);
                                        dVar.a("MalformedURLException");
                                        n.a((Closeable) errorStream);
                                        n.a((Closeable) inputStream3);
                                        n.a(outputStream);
                                        r1 = inputStream3;
                                        r2 = inputStream3;
                                        if (httpURLConnectionA != null) {
                                        }
                                        return dVar;
                                    } catch (IOException e4) {
                                        e = e4;
                                        inputStream4 = errorStream;
                                        httpURLConnection = httpURLConnectionA;
                                        r2 = inputStream4;
                                        dVar.a(2998);
                                        dVar.a("网络错误");
                                        if (e instanceof SocketTimeoutException) {
                                            dVar.a(3001);
                                            str = "请求超时";
                                        } else {
                                            if (!(e instanceof UnknownHostException)) {
                                                if (e instanceof SSLHandshakeException) {
                                                    dVar.a(3005);
                                                    str = "SSL失败";
                                                } else {
                                                    Logger.w("HttpUtils", "http post IOException error:" + e.getMessage());
                                                    n.a((Closeable) inputStream2);
                                                    n.a((Closeable) r2);
                                                    n.a(outputStream);
                                                    if (httpURLConnection != null) {
                                                        httpURLConnection.disconnect();
                                                    }
                                                }
                                                return dVar;
                                            }
                                            dVar.a(3003);
                                            str = "域名无效";
                                        }
                                        dVar.a(str);
                                        Logger.w("HttpUtils", "http post IOException error:" + e.getMessage());
                                        n.a((Closeable) inputStream2);
                                        n.a((Closeable) r2);
                                        n.a(outputStream);
                                        if (httpURLConnection != null) {
                                            httpURLConnection.disconnect();
                                        }
                                        return dVar;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        inputStream = errorStream;
                                        errorStream = inputStream2;
                                        Logger.w("HttpUtils", "http post Exception error:" + th);
                                        dVar.a(3006);
                                        dVar.a("UNKnow execption" + th.getMessage());
                                        n.a((Closeable) errorStream);
                                        n.a((Closeable) inputStream);
                                        n.a(outputStream);
                                        r1 = inputStream;
                                        r2 = inputStream;
                                        if (httpURLConnectionA != null) {
                                        }
                                        return dVar;
                                    }
                                } catch (MalformedURLException e5) {
                                    e = e5;
                                    inputStream3 = null;
                                    Logger.w("HttpUtils", "http post  error:" + e.getMessage());
                                    dVar.a(3004);
                                    dVar.a("MalformedURLException");
                                    n.a((Closeable) errorStream);
                                    n.a((Closeable) inputStream3);
                                    n.a(outputStream);
                                    r1 = inputStream3;
                                    r2 = inputStream3;
                                    if (httpURLConnectionA != null) {
                                        httpURLConnectionA.disconnect();
                                        r2 = r1;
                                    }
                                    return dVar;
                                } catch (IOException e6) {
                                    e = e6;
                                    inputStream4 = null;
                                    inputStream2 = null;
                                    httpURLConnection = httpURLConnectionA;
                                    r2 = inputStream4;
                                    dVar.a(2998);
                                    dVar.a("网络错误");
                                    if (e instanceof SocketTimeoutException) {
                                        dVar.a(3001);
                                        str = "请求超时";
                                    } else {
                                        if (!(e instanceof UnknownHostException)) {
                                            if (e instanceof SSLHandshakeException) {
                                                dVar.a(3005);
                                                str = "SSL失败";
                                            } else {
                                                Logger.w("HttpUtils", "http post IOException error:" + e.getMessage());
                                                n.a((Closeable) inputStream2);
                                                n.a((Closeable) r2);
                                                n.a(outputStream);
                                                if (httpURLConnection != null) {
                                                    httpURLConnection.disconnect();
                                                }
                                            }
                                            return dVar;
                                        }
                                        dVar.a(3003);
                                        str = "域名无效";
                                    }
                                    dVar.a(str);
                                    Logger.w("HttpUtils", "http post IOException error:" + e.getMessage());
                                    n.a((Closeable) inputStream2);
                                    n.a((Closeable) r2);
                                    n.a(outputStream);
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                    return dVar;
                                } catch (Throwable th6) {
                                    th = th6;
                                    inputStream = null;
                                    Logger.w("HttpUtils", "http post Exception error:" + th);
                                    dVar.a(3006);
                                    dVar.a("UNKnow execption" + th.getMessage());
                                    n.a((Closeable) errorStream);
                                    n.a((Closeable) inputStream);
                                    n.a(outputStream);
                                    r1 = inputStream;
                                    r2 = inputStream;
                                    if (httpURLConnectionA != null) {
                                        httpURLConnectionA.disconnect();
                                        r2 = r1;
                                    }
                                    return dVar;
                                }
                                httpURLConnectionA.disconnect();
                                r2 = r1;
                            } else {
                                length = 0;
                                outputStream = null;
                                int responseCode2 = httpURLConnectionA.getResponseCode();
                                dVar.a(responseCode2);
                                inputStream2 = httpURLConnectionA.getInputStream();
                                if (cVar.j()) {
                                    bArrA = null;
                                } else {
                                    bArrA = null;
                                }
                                if (bArrA == null) {
                                    errorStream = httpURLConnectionA.getErrorStream();
                                    bArrA = a(errorStream);
                                }
                                if (bArrA != null) {
                                    length2 = bArrA.length;
                                    dVar.a(new String(bArrA, "UTF-8"));
                                }
                                JCoreHelper.netMonitor(context, cVar.a(), cVar.l(), length, length2);
                                a(httpURLConnectionA, dVar);
                                n.a((Closeable) inputStream2);
                                n.a((Closeable) errorStream);
                                n.a(outputStream);
                                r1 = r2;
                                httpURLConnectionA.disconnect();
                                r2 = r1;
                            }
                        } catch (MalformedURLException e7) {
                            e = e7;
                            inputStream3 = null;
                            outputStream = null;
                        } catch (IOException e8) {
                            e = e8;
                            inputStream4 = null;
                            outputStream = null;
                            inputStream2 = null;
                        } catch (Throwable th7) {
                            th = th7;
                            inputStream = null;
                            outputStream = null;
                        }
                    } catch (MalformedURLException e9) {
                        e = e9;
                        inputStream3 = null;
                        httpURLConnectionA = null;
                        outputStream = null;
                    } catch (IOException e10) {
                        e = e10;
                        r2 = 0;
                        outputStream = null;
                        inputStream2 = null;
                    } catch (Throwable th8) {
                        th = th8;
                        inputStream = null;
                        httpURLConnectionA = null;
                        outputStream = null;
                    }
                    return dVar;
                }
                Logger.w("HttpUtils", " https sdk limit");
                dVar.a(3006);
                str2 = "https sdk limit";
            } catch (Throwable th9) {
                th = th9;
            }
            n.a((Closeable) errorStream);
            n.a((Closeable) r2);
            n.a(outputStream);
            if (httpURLConnectionA != null) {
                httpURLConnectionA.disconnect();
            }
            throw th;
        }
        dVar.a(3006);
        str2 = "user not auth!!!";
        dVar.a(str2);
        return dVar;
    }

    public static String a(Map<String, String> map) {
        StringBuilder sb = new StringBuilder("");
        if (map != null && map.size() > 0) {
            Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                try {
                    Map.Entry<String, String> next = it.next();
                    sb.append(next.getKey());
                    sb.append("=");
                    sb.append(URLEncoder.encode(next.getValue(), "UTF-8"));
                    if (it.hasNext()) {
                        sb.append("&");
                    }
                } catch (Exception unused) {
                }
            }
        }
        return sb.toString();
    }

    public static HttpURLConnection a(Context context, String str) {
        return (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
    }

    private static void a(c cVar, HttpURLConnection httpURLConnection) {
        if (cVar == null || httpURLConnection == null) {
            return;
        }
        a(cVar.i(), httpURLConnection);
        if (cVar.b() >= 0) {
            httpURLConnection.setConnectTimeout(cVar.b());
        }
        if (cVar.c() >= 0) {
            httpURLConnection.setReadTimeout(cVar.c());
        }
    }

    private static void a(HttpURLConnection httpURLConnection, d dVar) {
        if (dVar == null || httpURLConnection == null) {
            return;
        }
        dVar.a(httpURLConnection.getResponseCode());
        dVar.b(httpURLConnection.getResponseCode());
        dVar.a("expires", httpURLConnection.getHeaderField("Expires"));
        dVar.a("cache-control", httpURLConnection.getHeaderField("Cache-Control"));
    }

    public static void a(Map<String, String> map, HttpURLConnection httpURLConnection) {
        if (map == null || map.size() == 0 || httpURLConnection == null) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (!TextUtils.isEmpty(entry.getKey())) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
    }

    public static byte[] a(InputStream inputStream) {
        return n.b(inputStream);
    }
}
