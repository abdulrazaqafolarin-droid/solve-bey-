package cn.jiguang.t;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.ar.s;
import cn.jiguang.ar.u;
import cn.jiguang.ar.w;
import cn.jiguang.net.HttpRequest;
import cn.jiguang.net.HttpResponse;
import cn.jiguang.net.HttpUtils;
import com.azure.core.util.AuthorizationChallengeHandler;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class c {
    public static h a(Context context, String str, g.a aVar, int i2, Set<String> set) {
        try {
            HttpRequest httpRequest = new HttpRequest(str);
            httpRequest.setType(set.toString());
            a(httpRequest, context, aVar);
            while (i2 > 0) {
                i2--;
                HttpResponse httpResponseHttpPost = HttpUtils.httpPost(context, httpRequest);
                int responseCode = httpResponseHttpPost.getResponseCode();
                cn.jiguang.r.f.d("HttpHelper", "status code:" + responseCode + " retry left:" + i2);
                if (responseCode == 200) {
                    return new h(0, httpResponseHttpPost.getResponseBody());
                }
                if (responseCode == 401) {
                    return new h(-3, httpResponseHttpPost.getResponseBody());
                }
                if (responseCode == 404 || responseCode == 410 || responseCode == 429) {
                    return new h(-1, httpResponseHttpPost.getResponseBody());
                }
                if (responseCode == 503) {
                    return new h(-2, httpResponseHttpPost.getResponseBody());
                }
                if (responseCode != 3005) {
                    return responseCode >= 500 ? new h(-1, httpResponseHttpPost.getResponseBody()) : new h(-2, httpResponseHttpPost.getResponseBody());
                }
            }
            return new h(-2, "Failed - retry enough");
        } catch (AssertionError e) {
            return new h(-2, "Catch AssertionError to avoid http close crash - " + e.getMessage());
        } catch (Exception e2) {
            return new h(-2, "Exception - " + e2.getMessage());
        } catch (Throwable th) {
            return new h(-2, "Exception - " + th.getMessage());
        }
    }

    public static h a(String str, String str2, Context context, boolean z, int i2, int i3) {
        try {
            try {
                byte[] bytes = str2.getBytes("UTF-8");
                if (z) {
                    try {
                        bytes = w.a(bytes);
                    } catch (IOException e) {
                        return new h(-2, "zip err:" + e.getMessage());
                    }
                }
                HttpRequest httpRequest = new HttpRequest(str);
                a(httpRequest, context, bytes, i3);
                while (i2 > 0) {
                    i2--;
                    HttpResponse httpResponseHttpPost = HttpUtils.httpPost(context, httpRequest);
                    int responseCode = httpResponseHttpPost.getResponseCode();
                    cn.jiguang.r.f.d("HttpHelper", "status code:" + responseCode + " retry left:" + i2);
                    if (responseCode == 200) {
                        return new h(0, httpResponseHttpPost.getResponseBody());
                    }
                    if (responseCode == 401) {
                        return new h(-3, httpResponseHttpPost.getResponseBody());
                    }
                    if (responseCode == 404 || responseCode == 410 || responseCode == 429) {
                        return new h(-1, httpResponseHttpPost.getResponseBody());
                    }
                    if (responseCode == 503) {
                        return new h(-2, httpResponseHttpPost.getResponseBody());
                    }
                    if (responseCode != 3005) {
                        if (responseCode != 3006) {
                            return responseCode >= 500 ? new h(-1, httpResponseHttpPost.getResponseBody()) : new h(-2, httpResponseHttpPost.getResponseBody());
                        }
                        return new h(3006, httpResponseHttpPost.getResponseBody());
                    }
                }
                return new h(-2, "Failed - retry enough");
            } catch (UnsupportedEncodingException e2) {
                return new h(-2, "Exception - " + e2.getMessage());
            }
        } catch (AssertionError e3) {
            return new h(-2, "Catch AssertionError to avoid http close crash - " + e3.getMessage());
        } catch (Exception e4) {
            return new h(-2, "Exception - " + e4.getMessage());
        } catch (Throwable th) {
            return new h(-2, "Exception - " + th.getMessage());
        }
    }

    public static void a(HttpRequest httpRequest, Context context) {
        if (httpRequest == null) {
            return;
        }
        try {
            long jF = cn.jiguang.d.a.f(context);
            if (jF <= 0) {
                return;
            }
            String strEncodeToString = Base64.encodeToString(String.valueOf(jF).getBytes("UTF-8"), 2);
            if (TextUtils.isEmpty(strEncodeToString)) {
                return;
            }
            httpRequest.setRequestProperty("X-UDD", strEncodeToString);
        } catch (Throwable th) {
            cn.jiguang.r.f.i("HttpHelper", "config uid header failed:" + th.getMessage());
        }
    }

    private static void a(HttpRequest httpRequest, Context context, g.a aVar) {
        httpRequest.setConnectTimeout(30000);
        httpRequest.setReadTimeout(30000);
        httpRequest.setDoOutPut(true);
        httpRequest.setDoInPut(true);
        httpRequest.setUseCaches(false);
        byte[] bArrD = aVar.d();
        httpRequest.setBody(bArrD);
        httpRequest.setRequestProperty("Content-Length", String.valueOf(bArrD.length));
        httpRequest.setNeedRetryIfHttpsFailed(true);
        httpRequest.setRequestProperty("Accept", "application/jason");
        httpRequest.setRequestProperty("Accept-Encoding", "gzip");
        httpRequest.setRequestProperty("X-App-Key", cn.jiguang.d.a.e(context));
        a(httpRequest, context);
        httpRequest.setRequestProperty("Charset", "UTF-8");
        String url = httpRequest.getUrl();
        String host = url.contains("ipv6") ? g.f : g.e;
        if (JCoreManager.isTestEnv()) {
            host = Uri.parse(url).getHost();
        }
        httpRequest.setRequestProperty("Host", host);
        httpRequest.setHaveRspData(true);
        httpRequest.setRspDatazip(false);
        httpRequest.setNeedErrorInput(true);
        b bVar = new b(context, aVar);
        bVar.a();
        httpRequest.setRequestProperty(AuthorizationChallengeHandler.AUTHORIZATION, bVar.b());
        httpRequest.setRequestProperty("x-jg-version", bVar.f());
        httpRequest.setRequestProperty("x-jg-sign", bVar.d());
        httpRequest.setRequestProperty("x-jg-timestamp", bVar.e());
        httpRequest.setRequestProperty("x-jg-token", bVar.c());
    }

    private static void a(HttpRequest httpRequest, Context context, byte[] bArr, int i2) {
        String strB;
        httpRequest.setConnectTimeout(30000);
        httpRequest.setReadTimeout(30000);
        httpRequest.setDoOutPut(true);
        httpRequest.setDoInPut(true);
        httpRequest.setUseCaches(false);
        String strA = s.a(s.a());
        byte[] bArrA = s.a(bArr, strA, (i2 == 2 || i2 == 3) ? g.a : g.b, true);
        httpRequest.setBody(bArrA);
        httpRequest.setRequestProperty("Content-Length", String.valueOf(bArrA.length));
        httpRequest.setNeedRetryIfHttpsFailed(true);
        httpRequest.setRequestProperty("Accept", "application/jason");
        httpRequest.setRequestProperty("Accept-Encoding", "gzip");
        httpRequest.setRequestProperty("X-App-Key", cn.jiguang.d.a.e(context));
        a(httpRequest, context);
        if (i2 == 2 || i2 == 3) {
            httpRequest.setHaveRspData(true);
            httpRequest.setRspDatazip(true);
            httpRequest.setNeedErrorInput(true);
            httpRequest.setRequestProperty("FillType", "1");
            if (i2 == 3) {
                httpRequest.setRequestProperty("X-Real-IP", "jcore");
                strB = g.c(strA);
            } else {
                strB = g.b(strA);
            }
        } else {
            boolean z = i2 == 4;
            httpRequest.setHaveRspData(z);
            httpRequest.setRspDatazip(z);
            strB = "Basic " + g.a(context, u.c(bArrA), strA, z);
        }
        httpRequest.setRequestProperty(AuthorizationChallengeHandler.AUTHORIZATION, strB);
        httpRequest.setRequestProperty("Charset", "UTF-8");
    }
}
