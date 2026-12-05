package cn.jiguang.commons.a;

import android.net.Network;
import android.text.TextUtils;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.work.WorkRequest;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.security.SecureRandom;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class dn {
    private static final ThreadLocal<WeakReference<SecureRandom>> a = new Cdo();

    private static int a(HttpURLConnection httpURLConnection) {
        if (httpURLConnection == null) {
            return -1;
        }
        try {
            return httpURLConnection.getResponseCode();
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static dm b(dl dlVar) {
        dm dmVar;
        String str;
        if (dlVar == null) {
            dmVar = new dm("");
            dmVar.a(-1);
            str = "request is null";
        } else {
            String strA = dlVar.a();
            if (TextUtils.isEmpty(strA)) {
                dmVar = new dm("");
                dmVar.a(-1);
                str = "url is null or empty";
            } else {
                if (be.a().d()) {
                    return a(strA);
                }
                if (!be.a().c()) {
                    dmVar = new dm(strA);
                    dmVar.a(-1);
                    str = "no auth";
                } else {
                    if (gx.a()) {
                        return c(dlVar);
                    }
                    dmVar = new dm(strA);
                    dmVar.a(-1);
                    str = "no network connection";
                }
            }
        }
        dmVar.a(str);
        return dmVar;
    }

    private static dm c(dl dlVar) throws Throwable {
        Object obj;
        dm dmVarD;
        String[] strArr;
        String str;
        String strA = dlVar.a();
        String strH = dlVar.h() != null ? dlVar.h() : "POST";
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i2 = 1;
        while (true) {
            if (i2 > 3) {
                di.d("JHttpUtils", String.format("all retry attempts failed after %dms total time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
                dm dmVar = new dm(strA);
                dmVar.a(-1);
                dmVar.a("all retry attempts failed");
                dlVar.a((Object) null);
                return dmVar;
            }
            try {
                if (be.a().d()) {
                    dm dmVarA = a(strA);
                    dlVar.a((Object) null);
                    return dmVarA;
                }
                di.a("JHttpUtils", String.format("http request attempt %d/%d, method:%s, url:%s", Integer.valueOf(i2), 3, "POST".equalsIgnoreCase(strH) ? "POST" : "other", strA));
                dmVarD = d(dlVar);
                if (dmVarD != null) {
                    try {
                        if (dmVarD.c() == 200) {
                            di.a("JHttpUtils", String.format("http request successful on attempt %d, total time:%dms", Integer.valueOf(i2), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
                            dlVar.a((Object) null);
                            return dmVarD;
                        }
                    } catch (Throwable th) {
                        th = th;
                        obj = null;
                    }
                }
                if (be.a().d()) {
                    dm dmVarA2 = a(strA);
                    dlVar.a((Object) null);
                    return dmVarA2;
                }
                if (i2 >= 3) {
                    break;
                }
                if (dmVarD != null) {
                    int iC = dmVarD.c();
                    if ((iC >= 200 && iC < 300) || ((iC >= 300 && iC < 400) || (iC >= 400 && iC < 500))) {
                        break;
                    }
                    if (iC < 500 || iC >= 600) {
                        if (iC < 0) {
                            String strA2 = dmVarD.a();
                            if (strA2 != null) {
                                String lowerCase = strA2.toLowerCase();
                                if (lowerCase.contains("malformed url") || lowerCase.contains("invalid method") || lowerCase.contains("unable to resolve host") || lowerCase.contains("unknown host") || (lowerCase.contains("failed to create connection") && i2 > 1)) {
                                    break;
                                }
                            }
                        } else {
                            break;
                        }
                    } else if (iC == 504 || i2 >= 2) {
                        break;
                    }
                }
                if (i2 < 3) {
                    long jMin = Math.min((long) (Math.pow(2.0d, i2 - 1) * 1000.0d), WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
                    long jMax = Math.max(jMin + ((long) (jMin * 0.1d * (Math.random() - 0.5d))), 100L);
                    String strA3 = dmVarD.a();
                    Long lValueOf = Long.valueOf(jMax);
                    if (strA3 != null) {
                        str = ", error:" + strA3;
                    } else {
                        str = "";
                    }
                    di.a("JHttpUtils", String.format("request failed, retrying in %dms%s", lValueOf, str));
                    try {
                        Thread.sleep(jMax);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
                i2++;
            } catch (Throwable th2) {
                th = th2;
                obj = null;
            }
            dlVar.a(obj);
            throw th;
        }
        int iC2 = dmVarD.c();
        String strA4 = dmVarD.a();
        if (b(strA4)) {
            if (b(strA4)) {
                String[] strArrSplit = strA4.split("\\|", 3);
                strArr = strArrSplit.length < 3 ? null : new String[]{strArrSplit[1], strArrSplit[2].replace("||", "|")};
            }
            if (strArr != null && strArr.length >= 2) {
                strA4 = strArr[1];
            }
        }
        di.d("JHttpUtils", String.format("not retrying on attempt %d, response code:%d, error:%s", Integer.valueOf(i2), Integer.valueOf(iC2), strA4));
        dlVar.a((Object) null);
        return dmVarD;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x022a A[Catch: all -> 0x022e, TRY_LEAVE, TryCatch #9 {all -> 0x022e, blocks: (B:116:0x0212, B:118:0x0218, B:120:0x021b, B:121:0x022a), top: B:151:0x0212, outer: #10 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f4 A[Catch: all -> 0x00d2, TryCatch #0 {all -> 0x00d2, blocks: (B:39:0x00b7, B:41:0x00cb, B:46:0x00d8, B:48:0x00e8, B:50:0x00f4, B:51:0x00f8), top: B:134:0x00b7, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00f8 A[Catch: all -> 0x00d2, TRY_LEAVE, TryCatch #0 {all -> 0x00d2, blocks: (B:39:0x00b7, B:41:0x00cb, B:46:0x00d8, B:48:0x00e8, B:50:0x00f4, B:51:0x00f8), top: B:134:0x00b7, outer: #4 }] */
    private static dm d(dl dlVar) {
        int iA;
        String string;
        SecureRandom secureRandom;
        String strA = dlVar.a();
        String strH = dlVar.h() != null ? dlVar.h() : "GET";
        byte[] bArrF = dlVar.f();
        Map<String, String> mapG = dlVar.g();
        HttpURLConnection httpURLConnection = null;
        OutputStream outputStream = null;
        try {
            Object objJ = dlVar.j();
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) (objJ != null ? ((Network) objJ).openConnection(new URL(strA)) : (URLConnection) FirebasePerfUrlConnection.instrument(new URL(strA).openConnection()));
            try {
                httpURLConnection2.setRequestMethod(strH);
                httpURLConnection2.setConnectTimeout(dlVar.b() >= 0 ? dlVar.b() : 30000);
                httpURLConnection2.setReadTimeout(dlVar.c() >= 0 ? dlVar.c() : 30000);
                httpURLConnection2.setUseCaches(false);
                httpURLConnection2.setInstanceFollowRedirects(dlVar.i());
                if (mapG != null && !mapG.isEmpty()) {
                    for (Map.Entry<String, String> entry : mapG.entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        if (key != null && value != null) {
                            httpURLConnection2.setRequestProperty(key, value);
                        }
                    }
                }
                if (httpURLConnection2 instanceof HttpsURLConnection) {
                    HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection2;
                    X509TrustManager x509TrustManagerD = dlVar.d();
                    HostnameVerifier hostnameVerifierE = dlVar.e();
                    if (x509TrustManagerD != null) {
                        try {
                            SSLContext sSLContext = SSLContext.getInstance("TLS");
                            TrustManager[] trustManagerArr = {x509TrustManagerD};
                            ThreadLocal<WeakReference<SecureRandom>> threadLocal = a;
                            WeakReference<SecureRandom> weakReference = threadLocal.get();
                            SecureRandom secureRandom2 = weakReference != null ? weakReference.get() : null;
                            if (secureRandom2 == null) {
                                secureRandom = new SecureRandom();
                                threadLocal.set(new WeakReference<>(secureRandom));
                            } else {
                                secureRandom = secureRandom2;
                            }
                            sSLContext.init(null, trustManagerArr, secureRandom);
                            httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
                            if (hostnameVerifierE != null) {
                                httpsURLConnection.setHostnameVerifier(hostnameVerifierE);
                            } else {
                                httpsURLConnection.setHostnameVerifier(new dk(httpsURLConnection.getURL().getHost()));
                            }
                        } catch (Throwable th) {
                            di.d("JHttpUtils", "set ssl config error:" + th.getMessage());
                        }
                    } else if (hostnameVerifierE != null) {
                        httpsURLConnection.setHostnameVerifier(hostnameVerifierE);
                    } else {
                        httpsURLConnection.setHostnameVerifier(new dk(httpsURLConnection.getURL().getHost()));
                    }
                    try {
                        di.d("JHttpUtils", "execute request error: " + th.getMessage());
                        dm dmVar = new dm(strA);
                        if (iA == -1) {
                            iA = a(httpURLConnection);
                        }
                        if (th instanceof dp) {
                            a(dmVar, th);
                            if (httpURLConnection != null) {
                                try {
                                    httpURLConnection.disconnect();
                                } catch (Throwable unused) {
                                }
                            }
                            return dmVar;
                        }
                        if (httpURLConnection != null) {
                            try {
                                byte[] bArrA = a(httpURLConnection, iA, 10485760L);
                                if (bArrA == null || bArrA.length <= 0) {
                                    a(dmVar, th);
                                } else {
                                    dmVar.a(iA);
                                    dmVar.a(bArrA);
                                    dmVar.a(new String(bArrA, "UTF-8"));
                                }
                            } catch (Throwable unused2) {
                                a(dmVar, th);
                            }
                        } else {
                            a(dmVar, th);
                        }
                        if (httpURLConnection != null) {
                            try {
                                httpURLConnection.disconnect();
                            } catch (Throwable unused3) {
                            }
                        }
                        return dmVar;
                    } catch (Throwable th2) {
                        if (httpURLConnection != null) {
                            try {
                                httpURLConnection.disconnect();
                            } catch (Throwable unused4) {
                            }
                        }
                        throw th2;
                    }
                }
                if (bArrF != null && bArrF.length > 0) {
                    httpURLConnection2.setDoOutput(true);
                    try {
                        outputStream = httpURLConnection2.getOutputStream();
                        outputStream.write(bArrF);
                        outputStream.flush();
                        hj.a(outputStream);
                    } catch (Throwable th3) {
                        hj.a(outputStream);
                        throw th3;
                    }
                }
                iA = httpURLConnection2.getResponseCode();
                try {
                    dm dmVar2 = new dm(strA);
                    dmVar2.a(iA);
                    Map<String, List<String>> headerFields = httpURLConnection2.getHeaderFields();
                    String str = "";
                    if (headerFields != null) {
                        for (Map.Entry<String, List<String>> entry2 : headerFields.entrySet()) {
                            if (entry2.getKey() != null) {
                                String key2 = entry2.getKey();
                                List<String> value2 = entry2.getValue();
                                if (value2 == null || value2.isEmpty()) {
                                    string = "";
                                } else if (value2.size() == 1) {
                                    string = value2.get(0);
                                } else {
                                    StringBuilder sb = new StringBuilder(value2.size() * 25);
                                    for (int i2 = 0; i2 < value2.size(); i2++) {
                                        if (i2 > 0) {
                                            sb.append(", ");
                                        }
                                        sb.append(value2.get(i2));
                                    }
                                    string = sb.toString();
                                }
                                dmVar2.a(key2, string);
                            }
                        }
                    }
                    byte[] bArrA2 = a(httpURLConnection2, iA, 10485760L);
                    dmVar2.a(bArrA2 != null ? bArrA2 : new byte[0]);
                    if (bArrA2 != null && bArrA2.length > 0) {
                        str = new String(bArrA2, "UTF-8");
                    }
                    dmVar2.a(str);
                    try {
                        httpURLConnection2.disconnect();
                    } catch (Throwable unused5) {
                    }
                    return dmVar2;
                } catch (Throwable th4) {
                    th = th4;
                    httpURLConnection = httpURLConnection2;
                }
            } catch (Throwable th5) {
                th = th5;
                httpURLConnection = httpURLConnection2;
                iA = -1;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    public static dm a(dl dlVar) {
        if (dlVar == null) {
            return null;
        }
        dlVar.b("POST");
        return b(dlVar);
    }

    private static boolean b(String str) {
        return str != null && str.startsWith("CLIENT_EXCEPTION|");
    }

    private static dm a(String str) {
        dm dmVar = new dm(str);
        dmVar.a(-1);
        dmVar.a("push had stop");
        return dmVar;
    }

    private static String a(Throwable th) {
        if (th == null) {
            return "CLIENT_EXCEPTION|Unknown|null exception";
        }
        String name = th.getClass().getName();
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        return "CLIENT_EXCEPTION|" + name + "|" + message.replace("|", "||");
    }

    private static void a(dm dmVar, Throwable th) {
        dmVar.a(-1);
        try {
            String strA = a(th);
            dmVar.a(strA.getBytes("UTF-8"));
            dmVar.a(strA);
        } catch (Throwable unused) {
            dmVar.a(new byte[0]);
            dmVar.a("");
        }
    }

    private static byte[] a(URLConnection uRLConnection, int i2, long j2) {
        InputStream errorStream;
        InputStream inputStream;
        if (uRLConnection == null) {
            return new byte[0];
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
        if (i2 == -1 || i2 >= 400) {
            try {
                errorStream = httpURLConnection.getErrorStream();
            } catch (Throwable unused) {
                errorStream = null;
            }
            if (errorStream == null) {
                try {
                    inputStream = uRLConnection.getInputStream();
                } catch (Throwable unused2) {
                    inputStream = errorStream;
                }
            } else {
                inputStream = errorStream;
            }
        } else {
            try {
                inputStream = uRLConnection.getInputStream();
            } catch (Throwable unused3) {
                inputStream = null;
            }
            if (inputStream == null) {
                try {
                    inputStream = httpURLConnection.getErrorStream();
                } catch (Throwable unused4) {
                }
            }
        }
        if (inputStream == null) {
            return new byte[0];
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.min(ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES, DecoderReuseEvaluation.DISCARD_REASON_AUDIO_BYPASS_POSSIBLE));
            byte[] bArr = new byte[4096];
            long j3 = 0;
            while (true) {
                int i3 = inputStream.read(bArr);
                if (i3 == -1) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    hj.a(inputStream);
                    return byteArray;
                }
                j3 += (long) i3;
                if (j3 > 10485760) {
                    throw new dp(j3, 10485760L);
                }
                byteArrayOutputStream.write(bArr, 0, i3);
            }
        } catch (Throwable unused5) {
            hj.a(inputStream);
            return null;
        }
    }
}
