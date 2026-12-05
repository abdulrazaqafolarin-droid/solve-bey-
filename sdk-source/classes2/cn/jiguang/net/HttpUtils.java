package cn.jiguang.net;

import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import cn.jiguang.ah.c;
import cn.jiguang.ah.d;
import cn.jiguang.ar.k;
import cn.jiguang.ar.w;
import cn.jiguang.r.f;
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
import java.util.Iterator;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class HttpUtils {
    public static final String b;
    public static final String a = k.b(new byte[]{66, 93, 99});
    private static volatile SSLSocketFactory c = null;
    private static final Object d = new Object();

    public static abstract class HttpListener {
        public void a() {
        }

        public void a(HttpResponse httpResponse) {
        }
    }

    public static class a extends AsyncTask<HttpRequest, Void, HttpResponse> {
        private HttpListener a;
        private Context b;

        public a(Context context, HttpListener httpListener) {
            this.a = httpListener;
            this.b = context;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public HttpResponse doInBackground(HttpRequest... httpRequestArr) {
            if (httpRequestArr == null || httpRequestArr.length == 0) {
                return null;
            }
            return HttpUtils.httpGet(this.b, httpRequestArr[0]);
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            HttpListener httpListener = this.a;
            if (httpListener != null) {
                httpListener.a();
            }
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(HttpResponse httpResponse) {
            HttpListener httpListener = this.a;
            if (httpListener != null) {
                httpListener.a(httpResponse);
            }
        }
    }

    public static class b extends AsyncTask<String, Void, HttpResponse> {
        private HttpListener a;
        private Context b;

        public b(HttpListener httpListener, Context context) {
            this.a = httpListener;
            this.b = context;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public HttpResponse doInBackground(String... strArr) {
            if (strArr == null || strArr.length == 0) {
                return null;
            }
            return HttpUtils.httpGet(this.b, strArr[0]);
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            HttpListener httpListener = this.a;
            if (httpListener != null) {
                httpListener.a();
            }
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(HttpResponse httpResponse) {
            HttpListener httpListener = this.a;
            if (httpListener != null) {
                httpListener.a(httpResponse);
            }
        }
    }

    static {
        try {
            System.setProperty("http.keepAlive", "true");
            System.setProperty("http.maxConnections", "5");
            System.setProperty("http.keepAliveDuration", "60000");
            f.c("HttpUtils", "HTTP Keep-Alive enabled: duration=60s, maxConn=5");
        } catch (Throwable th) {
            f.i("HttpUtils", "Failed to set HTTP Keep-Alive properties: " + th.getMessage());
        }
        b = k.b(new byte[]{32, 0, 14, 41, 38, 38, Utf8.REPLACEMENT_BYTE, 1, 23, 43});
    }

    private static SSLSocketFactory a() {
        if (c == null) {
            synchronized (d) {
                try {
                    if (c == null) {
                        try {
                            SSLContext sSLContext = SSLContext.getInstance(a);
                            sSLContext.init(null, null, null);
                            c = sSLContext.getSocketFactory();
                            f.c("HttpUtils", "Created cached SSLSocketFactory");
                        } catch (Throwable th) {
                            f.i("HttpUtils", "Failed to create cached SSLSocketFactory: " + th.getMessage());
                            c = (SSLSocketFactory) SSLSocketFactory.getDefault();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return c;
    }

    public static String appendParaToUrl(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        if (str.contains("?")) {
            sb.append("&");
        } else {
            sb.append("?");
        }
        sb.append(str2);
        sb.append("=");
        sb.append(str3);
        return sb.toString();
    }

    public static HttpURLConnection getHttpURLConnectionWithProxy(String str) {
        try {
            return (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String getUrlWithParas(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        StringBuilder sb = new StringBuilder(str);
        String strJoinParas = joinParas(map);
        if (!TextUtils.isEmpty(strJoinParas)) {
            sb.append("?");
            sb.append(strJoinParas);
        }
        return sb.toString();
    }

    public static String getUrlWithValueEncodeParas(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        StringBuilder sb = new StringBuilder(str);
        String strJoinParasWithEncodedValue = joinParasWithEncodedValue(map);
        if (!TextUtils.isEmpty(strJoinParasWithEncodedValue)) {
            sb.append("?");
            sb.append(strJoinParasWithEncodedValue);
        }
        return sb.toString();
    }

    public static HttpResponse httpGet(Context context, HttpRequest httpRequest) {
        return httpResponse(context, httpRequest, false);
    }

    public static String httpGetString(Context context, HttpRequest httpRequest) {
        HttpResponse httpResponseHttpGet = httpGet(context, httpRequest);
        if (httpResponseHttpGet == null) {
            return null;
        }
        return httpResponseHttpGet.getResponseBody();
    }

    public static HttpResponse httpPost(Context context, HttpRequest httpRequest) {
        return httpResponse(context, httpRequest, true, false);
    }

    public static String httpPostString(Context context, String str) {
        HttpResponse httpResponseHttpPost = httpPost(context, new HttpRequest(str));
        if (httpResponseHttpPost == null) {
            return null;
        }
        return httpResponseHttpPost.getResponseBody();
    }

    public static HttpResponse httpResponse(Context context, HttpRequest httpRequest, boolean z) {
        return httpResponse(context, httpRequest, z, false);
    }

    public static String joinParas(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            sb.append(next.getKey());
            sb.append("=");
            sb.append(next.getValue());
            if (it.hasNext()) {
                sb.append("&");
            }
        }
        return sb.toString();
    }

    public static String joinParasWithEncodedValue(Map<String, String> map) {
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

    public static long parseGmtTime(String str) {
        try {
            return cn.jiguang.ar.f.a("EEE, d MMM yyyy HH:mm:ss z").parse(str).getTime();
        } catch (Exception unused) {
            return -1L;
        }
    }

    public static byte[] readInputStream(InputStream inputStream) {
        return w.a(inputStream);
    }

    public static void setURLConnection(Map<String, String> map, HttpURLConnection httpURLConnection) {
        if (map == null || map.size() == 0 || httpURLConnection == null) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (!TextUtils.isEmpty(entry.getKey())) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
    }

    private static void a(HttpRequest httpRequest, HttpURLConnection httpURLConnection) {
        if (httpRequest == null || httpURLConnection == null) {
            return;
        }
        httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
        setURLConnection(httpRequest.getRequestProperties(), httpURLConnection);
        if (httpRequest.getConnectTimeout() >= 0) {
            httpURLConnection.setConnectTimeout(httpRequest.getConnectTimeout());
        }
        if (httpRequest.getReadTimeout() >= 0) {
            httpURLConnection.setReadTimeout(httpRequest.getReadTimeout());
        }
    }

    public static HttpResponse httpGet(Context context, String str) {
        return httpGet(context, new HttpRequest(str));
    }

    public static String httpGetString(Context context, String str) {
        HttpResponse httpResponseHttpGet = httpGet(context, new HttpRequest(str));
        if (httpResponseHttpGet == null) {
            return null;
        }
        return httpResponseHttpGet.getResponseBody();
    }

    public static HttpResponse httpPost(Context context, String str) {
        return httpPost(context, new HttpRequest(str));
    }

    public static String httpPostString(Context context, String str, Map<String, String> map) {
        HttpResponse httpResponseHttpPost = httpPost(context, new HttpRequest(str, map));
        if (httpResponseHttpPost == null) {
            return null;
        }
        return httpResponseHttpPost.getResponseBody();
    }

    public static HttpResponse httpResponse(Context context, HttpRequest httpRequest, boolean z, boolean z2) {
        return httpResponse(context, getHttpURLConnectionWithProxy(httpRequest.getUrl()), httpRequest, z, z2);
    }

    public static byte[] readInputStream(InputStream inputStream, long j2) {
        return w.a(inputStream, j2);
    }

    private static void a(HttpURLConnection httpURLConnection, HttpResponse httpResponse) {
        if (httpResponse == null || httpURLConnection == null) {
            return;
        }
        httpResponse.setResponseCode(httpURLConnection.getResponseCode());
        httpResponse.setStatusCode(httpURLConnection.getResponseCode());
        httpResponse.setResponseHeader("expires", httpURLConnection.getHeaderField("Expires"));
        httpResponse.setResponseHeader("cache-control", httpURLConnection.getHeaderField("Cache-Control"));
    }

    public static void httpGet(Context context, HttpRequest httpRequest, HttpListener httpListener) {
        new a(context, httpListener).execute(httpRequest);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:117:0x020c  */
    /* JADX WARN: Code duplicated, block: B:119:0x020f A[Catch: all -> 0x01fb, IOException -> 0x0200, MalformedURLException -> 0x0206, TryCatch #23 {MalformedURLException -> 0x0206, IOException -> 0x0200, all -> 0x01fb, blocks: (B:110:0x01f6, B:119:0x020f, B:120:0x0219), top: B:178:0x01f6 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0225 A[PHI: r10
  0x0225: PHI (r10v10 java.net.HttpURLConnection) = 
  (r10v8 java.net.HttpURLConnection)
  (r10v9 java.net.HttpURLConnection)
  (r10v11 java.net.HttpURLConnection)
  (r10v12 java.net.HttpURLConnection)
 binds: [B:137:0x0279, B:154:0x02d4, B:158:0x0303, B:121:0x021c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:144:0x028e A[Catch: all -> 0x027c, TryCatch #12 {all -> 0x027c, blocks: (B:135:0x023f, B:142:0x0281, B:144:0x028e, B:145:0x0296, B:152:0x02b3, B:146:0x029a, B:148:0x029e, B:149:0x02a7, B:151:0x02ab, B:156:0x02d8), top: B:175:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x029a A[Catch: all -> 0x027c, TryCatch #12 {all -> 0x027c, blocks: (B:135:0x023f, B:142:0x0281, B:144:0x028e, B:145:0x0296, B:152:0x02b3, B:146:0x029a, B:148:0x029e, B:149:0x02a7, B:151:0x02ab, B:156:0x02d8), top: B:175:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x029e A[Catch: all -> 0x027c, TryCatch #12 {all -> 0x027c, blocks: (B:135:0x023f, B:142:0x0281, B:144:0x028e, B:145:0x0296, B:152:0x02b3, B:146:0x029a, B:148:0x029e, B:149:0x02a7, B:151:0x02ab, B:156:0x02d8), top: B:175:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x02a7 A[Catch: all -> 0x027c, TryCatch #12 {all -> 0x027c, blocks: (B:135:0x023f, B:142:0x0281, B:144:0x028e, B:145:0x0296, B:152:0x02b3, B:146:0x029a, B:148:0x029e, B:149:0x02a7, B:151:0x02ab, B:156:0x02d8), top: B:175:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x02ab A[Catch: all -> 0x027c, TryCatch #12 {all -> 0x027c, blocks: (B:135:0x023f, B:142:0x0281, B:144:0x028e, B:145:0x0296, B:152:0x02b3, B:146:0x029a, B:148:0x029e, B:149:0x02a7, B:151:0x02ab, B:156:0x02d8), top: B:175:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x02b3 A[Catch: all -> 0x027c, TRY_LEAVE, TryCatch #12 {all -> 0x027c, blocks: (B:135:0x023f, B:142:0x0281, B:144:0x028e, B:145:0x0296, B:152:0x02b3, B:146:0x029a, B:148:0x029e, B:149:0x02a7, B:151:0x02ab, B:156:0x02d8), top: B:175:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0127  */
    /* JADX WARN: Code duplicated, block: B:70:0x015d A[Catch: all -> 0x016b, TRY_LEAVE, TryCatch #4 {all -> 0x016b, blocks: (B:67:0x014b, B:68:0x0157, B:70:0x015d), top: B:167:0x014b }] */
    /* JADX WARN: Instruction removed from duplicated block: B:152:0x02b3, please report this as an issue */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x031f: IF  (r10 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:165:0x0324, block:B:163:0x031f */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x031c: INVOKE (r11 I:java.io.Closeable) STATIC call: cn.jiguang.ar.w.a(java.io.Closeable):void A[MD:(java.io.Closeable):void (m)], block:B:162:0x0316 */
    /* JADX WARN: Not initialized variable reg: 16, insn: 0x0319: INVOKE (r16 I:java.io.Closeable) STATIC call: cn.jiguang.ar.w.a(java.io.Closeable):void A[MD:(java.io.Closeable):void (m)], block:B:162:0x0316 */
    public static HttpResponse httpResponse(Context context, HttpURLConnection httpURLConnection, HttpRequest httpRequest, boolean z, boolean z2) throws IOException {
        Closeable closeableA;
        Closeable closeableA2;
        HttpURLConnection httpURLConnection2;
        HttpURLConnection httpURLConnectionWithProxy;
        OutputStream outputStream;
        InputStream inputStream;
        InputStream inputStream2;
        InputStream inputStream3;
        String str;
        InputStream inputStream4;
        byte[] inputStream5;
        InputStream errorStream;
        InputStream inputStream6 = null;
        if (httpRequest == null) {
            return null;
        }
        HttpResponse httpResponse = new HttpResponse(httpRequest.getUrl());
        if (!cn.jiguang.ar.b.a()) {
            httpResponse.setResponseCode(3006);
            httpResponse.setResponseBody("user not auth!!!");
            return httpResponse;
        }
        if (!z2 && !c.a().a(context)) {
            f.i("HttpUtils", " https sdk limit");
            httpResponse.setResponseCode(3006);
            httpResponse.setResponseBody("sdk limit");
            return httpResponse;
        }
        String strA = d.a().a(context, httpRequest, z);
        c.a().a(httpRequest, z);
        try {
            if (httpURLConnection == null) {
                try {
                    httpURLConnectionWithProxy = getHttpURLConnectionWithProxy(httpRequest.getUrl());
                } catch (MalformedURLException e) {
                    e = e;
                    httpURLConnectionWithProxy = httpURLConnection;
                    outputStream = null;
                    inputStream3 = null;
                    f.i("HttpUtils", "http post  error:" + e.getMessage());
                    httpResponse.setResponseCode(3004);
                    httpResponse.setResponseBody("MalformedURLException");
                    w.a((Closeable) inputStream6);
                    w.a((Closeable) inputStream3);
                    w.a(outputStream);
                    if (httpURLConnectionWithProxy != null) {
                        httpURLConnectionWithProxy.disconnect();
                    }
                    d.a().a(context, strA, httpResponse);
                    c.a().a(httpRequest, z, httpResponse);
                    return httpResponse;
                } catch (IOException e2) {
                    e = e2;
                    httpURLConnectionWithProxy = httpURLConnection;
                    outputStream = null;
                    inputStream2 = null;
                    httpResponse.setResponseCode(2998);
                    httpResponse.setResponseBody("网络错误");
                    if (e instanceof SocketTimeoutException) {
                        httpResponse.setResponseCode(3001);
                        str = "请求超时";
                    } else {
                        if (!(e instanceof UnknownHostException)) {
                            if (e instanceof SSLHandshakeException) {
                                httpResponse.setResponseCode(3005);
                                str = "SSL失败";
                            } else {
                                f.i("HttpUtils", "http post IOException error:" + e.getMessage());
                                w.a((Closeable) inputStream6);
                                w.a((Closeable) inputStream2);
                                w.a(outputStream);
                                if (httpURLConnectionWithProxy != null) {
                                    httpURLConnectionWithProxy.disconnect();
                                }
                            }
                            d.a().a(context, strA, httpResponse);
                            c.a().a(httpRequest, z, httpResponse);
                            return httpResponse;
                        }
                        httpResponse.setResponseCode(3003);
                        str = "域名无效";
                    }
                    httpResponse.setResponseBody(str);
                    f.i("HttpUtils", "http post IOException error:" + e.getMessage());
                    w.a((Closeable) inputStream6);
                    w.a((Closeable) inputStream2);
                    w.a(outputStream);
                    if (httpURLConnectionWithProxy != null) {
                        httpURLConnectionWithProxy.disconnect();
                    }
                    d.a().a(context, strA, httpResponse);
                    c.a().a(httpRequest, z, httpResponse);
                    return httpResponse;
                } catch (Throwable th) {
                    th = th;
                    httpURLConnectionWithProxy = httpURLConnection;
                    outputStream = null;
                    inputStream = null;
                    f.i("HttpUtils", "http post Exception error:" + th);
                    httpResponse.setResponseCode(3006);
                    httpResponse.setResponseBody("UNKnow execption" + th.getMessage());
                    w.a((Closeable) inputStream6);
                    w.a((Closeable) inputStream);
                    w.a(outputStream);
                    if (httpURLConnectionWithProxy != null) {
                        httpURLConnectionWithProxy.disconnect();
                    }
                    d.a().a(context, strA, httpResponse);
                    c.a().a(httpRequest, z, httpResponse);
                    return httpResponse;
                }
            } else {
                httpURLConnectionWithProxy = httpURLConnection;
            }
            try {
                URL url = httpURLConnectionWithProxy.getURL();
                int port = url.getPort();
                f.a("HttpUtils", "http url:" + httpRequest.getUrl());
                f.a("HttpUtils", "host:" + url.getHost() + ",port:" + port);
                a(httpRequest, httpURLConnectionWithProxy);
                if (httpURLConnectionWithProxy instanceof HttpsURLConnection) {
                    try {
                        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnectionWithProxy;
                        SSLSocketFactory sSLSocketFactoryA = a();
                        if (sSLSocketFactoryA != null) {
                            httpsURLConnection.setSSLSocketFactory(sSLSocketFactoryA);
                        }
                    } catch (Throwable th2) {
                        try {
                            f.j("HttpUtils", "set ssl config error:" + th2.getMessage());
                        } catch (MalformedURLException e3) {
                            e = e3;
                            outputStream = null;
                            inputStream3 = null;
                            f.i("HttpUtils", "http post  error:" + e.getMessage());
                            httpResponse.setResponseCode(3004);
                            httpResponse.setResponseBody("MalformedURLException");
                            w.a((Closeable) inputStream6);
                            w.a((Closeable) inputStream3);
                            w.a(outputStream);
                            if (httpURLConnectionWithProxy != null) {
                                httpURLConnectionWithProxy.disconnect();
                            }
                            d.a().a(context, strA, httpResponse);
                            c.a().a(httpRequest, z, httpResponse);
                            return httpResponse;
                        } catch (IOException e4) {
                            e = e4;
                            outputStream = null;
                            inputStream2 = null;
                            httpResponse.setResponseCode(2998);
                            httpResponse.setResponseBody("网络错误");
                            if (e instanceof SocketTimeoutException) {
                                httpResponse.setResponseCode(3001);
                                str = "请求超时";
                            } else {
                                if (!(e instanceof UnknownHostException)) {
                                    if (e instanceof SSLHandshakeException) {
                                        httpResponse.setResponseCode(3005);
                                        str = "SSL失败";
                                    } else {
                                        f.i("HttpUtils", "http post IOException error:" + e.getMessage());
                                        w.a((Closeable) inputStream6);
                                        w.a((Closeable) inputStream2);
                                        w.a(outputStream);
                                        if (httpURLConnectionWithProxy != null) {
                                            httpURLConnectionWithProxy.disconnect();
                                        }
                                    }
                                    d.a().a(context, strA, httpResponse);
                                    c.a().a(httpRequest, z, httpResponse);
                                    return httpResponse;
                                }
                                httpResponse.setResponseCode(3003);
                                str = "域名无效";
                            }
                            httpResponse.setResponseBody(str);
                            f.i("HttpUtils", "http post IOException error:" + e.getMessage());
                            w.a((Closeable) inputStream6);
                            w.a((Closeable) inputStream2);
                            w.a(outputStream);
                            if (httpURLConnectionWithProxy != null) {
                                httpURLConnectionWithProxy.disconnect();
                            }
                            d.a().a(context, strA, httpResponse);
                            c.a().a(httpRequest, z, httpResponse);
                            return httpResponse;
                        } catch (Throwable th3) {
                            th = th3;
                            outputStream = null;
                            inputStream = null;
                            f.i("HttpUtils", "http post Exception error:" + th);
                            httpResponse.setResponseCode(3006);
                            httpResponse.setResponseBody("UNKnow execption" + th.getMessage());
                            w.a((Closeable) inputStream6);
                            w.a((Closeable) inputStream);
                            w.a(outputStream);
                            if (httpURLConnectionWithProxy != null) {
                                httpURLConnectionWithProxy.disconnect();
                            }
                            d.a().a(context, strA, httpResponse);
                            c.a().a(httpRequest, z, httpResponse);
                            return httpResponse;
                        }
                    }
                }
                if (z || z2) {
                    httpURLConnectionWithProxy.setRequestMethod(z2 ? "PUT" : "POST");
                    httpURLConnectionWithProxy.setDoOutput(true);
                    httpURLConnectionWithProxy.setDoInput(true);
                    httpURLConnectionWithProxy.setUseCaches(httpRequest.isUseCaches());
                    byte[] paras = httpRequest.getParas();
                    if (paras != null) {
                        outputStream = httpURLConnectionWithProxy.getOutputStream();
                        try {
                            outputStream.write(paras);
                        } catch (MalformedURLException e5) {
                            e = e5;
                            inputStream3 = null;
                            f.i("HttpUtils", "http post  error:" + e.getMessage());
                            httpResponse.setResponseCode(3004);
                            httpResponse.setResponseBody("MalformedURLException");
                            w.a((Closeable) inputStream6);
                            w.a((Closeable) inputStream3);
                            w.a(outputStream);
                            if (httpURLConnectionWithProxy != null) {
                                httpURLConnectionWithProxy.disconnect();
                            }
                            d.a().a(context, strA, httpResponse);
                            c.a().a(httpRequest, z, httpResponse);
                            return httpResponse;
                        } catch (IOException e6) {
                            e = e6;
                            inputStream2 = null;
                            httpResponse.setResponseCode(2998);
                            httpResponse.setResponseBody("网络错误");
                            if (e instanceof SocketTimeoutException) {
                                httpResponse.setResponseCode(3001);
                                str = "请求超时";
                            } else {
                                if (!(e instanceof UnknownHostException)) {
                                    if (e instanceof SSLHandshakeException) {
                                        httpResponse.setResponseCode(3005);
                                        str = "SSL失败";
                                    } else {
                                        f.i("HttpUtils", "http post IOException error:" + e.getMessage());
                                        w.a((Closeable) inputStream6);
                                        w.a((Closeable) inputStream2);
                                        w.a(outputStream);
                                        if (httpURLConnectionWithProxy != null) {
                                            httpURLConnectionWithProxy.disconnect();
                                        }
                                    }
                                    d.a().a(context, strA, httpResponse);
                                    c.a().a(httpRequest, z, httpResponse);
                                    return httpResponse;
                                }
                                httpResponse.setResponseCode(3003);
                                str = "域名无效";
                            }
                            httpResponse.setResponseBody(str);
                            f.i("HttpUtils", "http post IOException error:" + e.getMessage());
                            w.a((Closeable) inputStream6);
                            w.a((Closeable) inputStream2);
                            w.a(outputStream);
                            if (httpURLConnectionWithProxy != null) {
                                httpURLConnectionWithProxy.disconnect();
                            }
                            d.a().a(context, strA, httpResponse);
                            c.a().a(httpRequest, z, httpResponse);
                            return httpResponse;
                        } catch (Throwable th4) {
                            th = th4;
                            inputStream = null;
                            f.i("HttpUtils", "http post Exception error:" + th);
                            httpResponse.setResponseCode(3006);
                            httpResponse.setResponseBody("UNKnow execption" + th.getMessage());
                            w.a((Closeable) inputStream6);
                            w.a((Closeable) inputStream);
                            w.a(outputStream);
                            if (httpURLConnectionWithProxy != null) {
                                httpURLConnectionWithProxy.disconnect();
                            }
                            d.a().a(context, strA, httpResponse);
                            c.a().a(httpRequest, z, httpResponse);
                            return httpResponse;
                        }
                    } else {
                        outputStream = null;
                    }
                    if (z2 && !c.a().a(context)) {
                        httpResponse.setResponseCode(3006);
                        httpResponse.setResponseBody("sdk limit");
                        w.a((Closeable) null);
                        w.a((Closeable) null);
                        w.a(outputStream);
                        httpURLConnectionWithProxy.disconnect();
                        return httpResponse;
                    }
                    try {
                        int responseCode = httpURLConnectionWithProxy.getResponseCode();
                        try {
                            for (String str2 : httpURLConnectionWithProxy.getHeaderFields().keySet()) {
                                httpResponse.setResponseHeader(str2, httpURLConnectionWithProxy.getHeaderField(str2));
                            }
                        } catch (Throwable unused) {
                        }
                        httpResponse.setResponseCode(responseCode);
                        try {
                            inputStream4 = httpURLConnectionWithProxy.getInputStream();
                        } catch (Throwable th5) {
                            f.c("HttpUtils", "code:" + responseCode + ",get input stream error:" + th5.getMessage());
                            inputStream4 = null;
                        }
                        try {
                            if (httpRequest.isHaveRspData() || inputStream4 == null) {
                                inputStream5 = null;
                            } else {
                                try {
                                    inputStream5 = readInputStream(inputStream4, 4194304L);
                                    if (inputStream5 != null) {
                                        try {
                                            if (httpRequest.isRspDatazip()) {
                                                inputStream5 = w.a(inputStream5, 4194304);
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            f.i("HttpUtils", "read response error:" + th.getMessage());
                                        }
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    inputStream5 = null;
                                }
                            }
                            if (inputStream5 == null || responseCode == 200 || !httpRequest.isNeedErrorInput()) {
                                errorStream = null;
                            } else {
                                errorStream = httpURLConnectionWithProxy.getErrorStream();
                                try {
                                    inputStream5 = readInputStream(errorStream, 4194304L);
                                } catch (MalformedURLException e7) {
                                    e = e7;
                                    inputStream3 = errorStream;
                                    inputStream6 = inputStream4;
                                    f.i("HttpUtils", "http post  error:" + e.getMessage());
                                    httpResponse.setResponseCode(3004);
                                    httpResponse.setResponseBody("MalformedURLException");
                                    w.a((Closeable) inputStream6);
                                    w.a((Closeable) inputStream3);
                                    w.a(outputStream);
                                    if (httpURLConnectionWithProxy != null) {
                                    }
                                    d.a().a(context, strA, httpResponse);
                                    c.a().a(httpRequest, z, httpResponse);
                                    return httpResponse;
                                } catch (IOException e8) {
                                    e = e8;
                                    inputStream2 = errorStream;
                                    inputStream6 = inputStream4;
                                    httpResponse.setResponseCode(2998);
                                    httpResponse.setResponseBody("网络错误");
                                    if (e instanceof SocketTimeoutException) {
                                        httpResponse.setResponseCode(3001);
                                        str = "请求超时";
                                    } else {
                                        if (!(e instanceof UnknownHostException)) {
                                            if (e instanceof SSLHandshakeException) {
                                                httpResponse.setResponseCode(3005);
                                                str = "SSL失败";
                                            } else {
                                                f.i("HttpUtils", "http post IOException error:" + e.getMessage());
                                                w.a((Closeable) inputStream6);
                                                w.a((Closeable) inputStream2);
                                                w.a(outputStream);
                                                if (httpURLConnectionWithProxy != null) {
                                                }
                                            }
                                            d.a().a(context, strA, httpResponse);
                                            c.a().a(httpRequest, z, httpResponse);
                                            return httpResponse;
                                        }
                                        httpResponse.setResponseCode(3003);
                                        str = "域名无效";
                                    }
                                    httpResponse.setResponseBody(str);
                                    f.i("HttpUtils", "http post IOException error:" + e.getMessage());
                                    w.a((Closeable) inputStream6);
                                    w.a((Closeable) inputStream2);
                                    w.a(outputStream);
                                    if (httpURLConnectionWithProxy != null) {
                                    }
                                    d.a().a(context, strA, httpResponse);
                                    c.a().a(httpRequest, z, httpResponse);
                                    return httpResponse;
                                } catch (Throwable th8) {
                                    th = th8;
                                    inputStream = errorStream;
                                    inputStream6 = inputStream4;
                                    f.i("HttpUtils", "http post Exception error:" + th);
                                    httpResponse.setResponseCode(3006);
                                    httpResponse.setResponseBody("UNKnow execption" + th.getMessage());
                                    w.a((Closeable) inputStream6);
                                    w.a((Closeable) inputStream);
                                    w.a(outputStream);
                                    if (httpURLConnectionWithProxy != null) {
                                    }
                                    d.a().a(context, strA, httpResponse);
                                    c.a().a(httpRequest, z, httpResponse);
                                    return httpResponse;
                                }
                            }
                            if (inputStream5 != null) {
                                httpResponse.setResponseBody(new String(inputStream5, "UTF-8"));
                            }
                            a(httpURLConnectionWithProxy, httpResponse);
                            w.a((Closeable) inputStream4);
                            w.a((Closeable) errorStream);
                            w.a(outputStream);
                        } catch (MalformedURLException e9) {
                            e = e9;
                            inputStream6 = inputStream4;
                            inputStream3 = null;
                            f.i("HttpUtils", "http post  error:" + e.getMessage());
                            httpResponse.setResponseCode(3004);
                            httpResponse.setResponseBody("MalformedURLException");
                            w.a((Closeable) inputStream6);
                            w.a((Closeable) inputStream3);
                            w.a(outputStream);
                            if (httpURLConnectionWithProxy != null) {
                                httpURLConnectionWithProxy.disconnect();
                            }
                            d.a().a(context, strA, httpResponse);
                            c.a().a(httpRequest, z, httpResponse);
                            return httpResponse;
                        } catch (IOException e10) {
                            e = e10;
                            inputStream6 = inputStream4;
                            inputStream2 = null;
                            httpResponse.setResponseCode(2998);
                            httpResponse.setResponseBody("网络错误");
                            if (e instanceof SocketTimeoutException) {
                                httpResponse.setResponseCode(3001);
                                str = "请求超时";
                            } else {
                                if (!(e instanceof UnknownHostException)) {
                                    if (e instanceof SSLHandshakeException) {
                                        httpResponse.setResponseCode(3005);
                                        str = "SSL失败";
                                    } else {
                                        f.i("HttpUtils", "http post IOException error:" + e.getMessage());
                                        w.a((Closeable) inputStream6);
                                        w.a((Closeable) inputStream2);
                                        w.a(outputStream);
                                        if (httpURLConnectionWithProxy != null) {
                                            httpURLConnectionWithProxy.disconnect();
                                        }
                                    }
                                    d.a().a(context, strA, httpResponse);
                                    c.a().a(httpRequest, z, httpResponse);
                                    return httpResponse;
                                }
                                httpResponse.setResponseCode(3003);
                                str = "域名无效";
                            }
                            httpResponse.setResponseBody(str);
                            f.i("HttpUtils", "http post IOException error:" + e.getMessage());
                            w.a((Closeable) inputStream6);
                            w.a((Closeable) inputStream2);
                            w.a(outputStream);
                            if (httpURLConnectionWithProxy != null) {
                                httpURLConnectionWithProxy.disconnect();
                            }
                            d.a().a(context, strA, httpResponse);
                            c.a().a(httpRequest, z, httpResponse);
                            return httpResponse;
                        } catch (Throwable th9) {
                            th = th9;
                            inputStream6 = inputStream4;
                            inputStream = null;
                            f.i("HttpUtils", "http post Exception error:" + th);
                            httpResponse.setResponseCode(3006);
                            httpResponse.setResponseBody("UNKnow execption" + th.getMessage());
                            w.a((Closeable) inputStream6);
                            w.a((Closeable) inputStream);
                            w.a(outputStream);
                            if (httpURLConnectionWithProxy != null) {
                                httpURLConnectionWithProxy.disconnect();
                            }
                            d.a().a(context, strA, httpResponse);
                            c.a().a(httpRequest, z, httpResponse);
                            return httpResponse;
                        }
                    } catch (MalformedURLException e11) {
                        e = e11;
                        inputStream6 = null;
                    } catch (IOException e12) {
                        e = e12;
                        inputStream6 = null;
                    } catch (Throwable th10) {
                        th = th10;
                        inputStream6 = null;
                    }
                    httpURLConnectionWithProxy.disconnect();
                } else {
                    outputStream = null;
                    if (z2) {
                    }
                    int responseCode2 = httpURLConnectionWithProxy.getResponseCode();
                    while (r0.hasNext()) {
                        httpResponse.setResponseHeader(str2, httpURLConnectionWithProxy.getHeaderField(str2));
                    }
                    httpResponse.setResponseCode(responseCode2);
                    inputStream4 = httpURLConnectionWithProxy.getInputStream();
                    if (httpRequest.isHaveRspData()) {
                        inputStream5 = null;
                    } else {
                        inputStream5 = null;
                    }
                    if (inputStream5 == null) {
                        errorStream = null;
                        if (inputStream5 != null) {
                            httpResponse.setResponseBody(new String(inputStream5, "UTF-8"));
                        }
                        a(httpURLConnectionWithProxy, httpResponse);
                        w.a((Closeable) inputStream4);
                        w.a((Closeable) errorStream);
                        w.a(outputStream);
                        httpURLConnectionWithProxy.disconnect();
                    } else {
                        errorStream = null;
                        if (inputStream5 != null) {
                            httpResponse.setResponseBody(new String(inputStream5, "UTF-8"));
                        }
                        a(httpURLConnectionWithProxy, httpResponse);
                        w.a((Closeable) inputStream4);
                        w.a((Closeable) errorStream);
                        w.a(outputStream);
                        httpURLConnectionWithProxy.disconnect();
                    }
                }
            } catch (MalformedURLException e13) {
                e = e13;
                inputStream6 = null;
                outputStream = null;
            } catch (IOException e14) {
                e = e14;
                inputStream6 = null;
                outputStream = null;
            } catch (Throwable th11) {
                th = th11;
                inputStream6 = null;
                outputStream = null;
            }
            d.a().a(context, strA, httpResponse);
            c.a().a(httpRequest, z, httpResponse);
            return httpResponse;
        } catch (Throwable th12) {
            w.a((Closeable) null);
            w.a(closeableA);
            w.a(closeableA2);
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            throw th12;
        }
    }

    public static void httpGet(Context context, String str, HttpListener httpListener) {
        new b(httpListener, context).execute(str);
    }
}
