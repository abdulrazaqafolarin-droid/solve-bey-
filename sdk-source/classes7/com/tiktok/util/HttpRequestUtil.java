package com.tiktok.util;

import androidx.annotation.Nullable;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.appevents.TTCrashHandler;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class HttpRequestUtil {
    public static final String a = "com.tiktok.util.HttpRequestUtil";
    public static final TTLogger b = new TTLogger(HttpRequestUtil.class.getCanonicalName(), TikTokBusinessSdk.getLogLevel());

    public static class HttpRequestOptions {
        public static int a = -1;
        public int connectTimeout;
        public int readTimeout;

        public HttpRequestOptions() {
            int i = a;
            this.connectTimeout = i;
            this.readTimeout = i;
        }

        public void configConnection(HttpURLConnection httpURLConnection) {
            int i = this.connectTimeout;
            if (i != a) {
                httpURLConnection.setConnectTimeout(i);
            }
            int i2 = this.readTimeout;
            if (i2 != a) {
                httpURLConnection.setReadTimeout(i2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.tiktok.util.TTLogger] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.tiktok.util.TTLogger] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.String] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static byte[] a(String str) throws Throwable {
        ?? string;
        ?? r0 = 0;
        gZIPOutputStream = null;
        GZIPOutputStream gZIPOutputStream = null;
        r0 = 0;
        if (str == null || str.length() == 0) {
            return null;
        }
        int i = 0;
        i = 0;
        i = 0;
        i = 0;
        i = 0;
        i = 0;
        byte[] byteArray = new byte[0];
        try {
            try {
                string = new ByteArrayOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(string);
                    try {
                        String str2 = "utf-8";
                        gZIPOutputStream2.write(str.getBytes("utf-8"));
                        try {
                            gZIPOutputStream2.close();
                            r0 = str2;
                        } catch (IOException e) {
                            TTLogger tTLogger = b;
                            tTLogger.error(e, e.toString(), new Object[0]);
                            r0 = tTLogger;
                        }
                        byteArray = string.toByteArray();
                        try {
                            string.close();
                        } catch (IOException e2) {
                            r0 = b;
                            string = e2.toString();
                            i = new Object[0];
                            r0.error(e2, string, i);
                        }
                    } catch (IOException e3) {
                        e = e3;
                        gZIPOutputStream = gZIPOutputStream2;
                        b.error(e, e.toString(), new Object[0]);
                        r0 = gZIPOutputStream;
                        if (gZIPOutputStream != null) {
                            try {
                                gZIPOutputStream.close();
                                r0 = gZIPOutputStream;
                            } catch (IOException e4) {
                                TTLogger tTLogger2 = b;
                                tTLogger2.error(e4, e4.toString(), new Object[0]);
                                r0 = tTLogger2;
                            }
                        }
                        if (string != 0) {
                            byteArray = string.toByteArray();
                            try {
                                string.close();
                            } catch (IOException e5) {
                                r0 = b;
                                string = e5.toString();
                                i = new Object[0];
                                r0.error(e5, string, i);
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        r0 = gZIPOutputStream2;
                        if (r0 != 0) {
                            try {
                                r0.close();
                            } catch (IOException e6) {
                                b.error(e6, e6.toString(), new Object[i]);
                            }
                        }
                        if (string == 0) {
                            throw th;
                        }
                        string.toByteArray();
                        try {
                            string.close();
                            throw th;
                        } catch (IOException e7) {
                            b.error(e7, e7.toString(), new Object[i]);
                            throw th;
                        }
                    }
                } catch (IOException e8) {
                    e = e8;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e9) {
            e = e9;
            string = 0;
        } catch (Throwable th3) {
            th = th3;
            string = 0;
        }
        return byteArray;
    }

    public static String b(InputStream inputStream) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        String strTrim = sb.toString().trim();
                        bufferedReader.close();
                        return strTrim;
                    }
                    sb.append(line);
                    TTCrashHandler.handleCrash(a, e, 1);
                    return null;
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        } catch (Exception e) {
            TTCrashHandler.handleCrash(a, e, 1);
            return null;
        }
    }

    public static HttpsURLConnection connect(String str, Map<String, String> map, HttpRequestOptions httpRequestOptions, String str2, String str3) {
        HttpsURLConnection httpsURLConnection = null;
        try {
            HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
            try {
                httpsURLConnection2.setRequestMethod(str2);
                httpRequestOptions.configConnection(httpsURLConnection2);
                httpsURLConnection2.setDoInput(true);
                httpsURLConnection2.setUseCaches(false);
                if (str2.equals("GET")) {
                    httpsURLConnection2.setDoOutput(false);
                } else if (str2.equals("POST")) {
                    httpsURLConnection2.setDoOutput(true);
                    httpsURLConnection2.setRequestProperty("Content-Length", str3);
                }
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    httpsURLConnection2.setRequestProperty(entry.getKey(), entry.getValue());
                }
                httpsURLConnection2.setRequestProperty("Content-Encoding", "gzip");
                httpsURLConnection2.connect();
                return httpsURLConnection2;
            } catch (Exception e) {
                e = e;
                httpsURLConnection = httpsURLConnection2;
                TTCrashHandler.handleCrash(a, e, 1);
                if (httpsURLConnection != null) {
                    try {
                        httpsURLConnection.disconnect();
                    } catch (Exception e2) {
                        TTCrashHandler.handleCrash(a, e2, 1);
                    }
                }
                return httpsURLConnection;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public static String doGet(String str, Map<String, String> map, HttpRequestOptions httpRequestOptions) {
        String message;
        String strB;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = "";
        try {
            message = "";
            str2 = new URL(str).getPath().split("/app_sdk/")[1];
        } catch (Throwable th) {
            message = th.getMessage();
        }
        HttpsURLConnection httpsURLConnectionConnect = connect(str, map, httpRequestOptions, "GET", null);
        if (httpsURLConnectionConnect == null) {
            return null;
        }
        int responseCode = 0;
        try {
            try {
                if (shouldRedirect(httpsURLConnectionConnect.getResponseCode())) {
                    String headerField = httpsURLConnectionConnect.getHeaderField("Location");
                    httpsURLConnectionConnect.disconnect();
                    httpsURLConnectionConnect = connect(headerField, map, httpRequestOptions, "GET", null);
                }
                responseCode = httpsURLConnectionConnect.getResponseCode();
                strB = responseCode == 200 ? b(httpsURLConnectionConnect.getInputStream()) : null;
                try {
                    httpsURLConnectionConnect.disconnect();
                } catch (Exception e) {
                    message = e.getMessage();
                    TTCrashHandler.handleCrash(a, e, 1);
                }
            } catch (Throwable th2) {
                if (httpsURLConnectionConnect != null) {
                    try {
                        httpsURLConnectionConnect.disconnect();
                    } catch (Exception e2) {
                        e2.getMessage();
                        TTCrashHandler.handleCrash(a, e2, 1);
                    }
                }
                throw th2;
            }
        } catch (Exception e3) {
            message = e3.getMessage();
            TTCrashHandler.handleCrash(a, e3, 1);
            if (httpsURLConnectionConnect != null) {
                try {
                    httpsURLConnectionConnect.disconnect();
                } catch (Exception e4) {
                    message = e4.getMessage();
                    TTCrashHandler.handleCrash(a, e4, 1);
                }
            }
            strB = null;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        try {
            int codeFromApi = getCodeFromApi(strB);
            if (codeFromApi != 0) {
                if (responseCode == 200) {
                    message = getMessageFromApi(strB);
                    responseCode = codeFromApi;
                }
                TikTokBusinessSdk.getAppEventLogger().monitorMetric("api_err", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis)).put("latency", jCurrentTimeMillis2 - jCurrentTimeMillis).put("api_type", str2).put("status_code", responseCode).put("message", message).put("log_id", getLogIDFromApi(strB)), null);
            }
        } catch (Exception unused) {
        }
        return strB;
    }

    public static String doPost(String str, Map<String, String> map, String str2, boolean z) {
        HttpRequestOptions httpRequestOptions = new HttpRequestOptions();
        httpRequestOptions.connectTimeout = 2000;
        httpRequestOptions.readTimeout = 5000;
        return doPost(str, map, str2, httpRequestOptions, z);
    }

    public static int getCodeFromApi(@Nullable String str) {
        if (str == null) {
            return -1;
        }
        try {
            return new JSONObject(str).getInt(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE);
        } catch (Exception unused) {
            return -2;
        }
    }

    public static String getLogIDFromApi(@Nullable String str) {
        if (str != null) {
            try {
                return new JSONObject(str).getString("request_id");
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static String getMessageFromApi(@Nullable String str) {
        if (str == null) {
            return "result is empty";
        }
        try {
            return new JSONObject(str).getString("message");
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    public static boolean shouldRedirect(int i) {
        if (i != 200) {
            return i == 302 || i == 301 || i == 303 || i == 307;
        }
        return false;
    }

    public static String doPost(String str, Map<String, String> map, String str2) {
        return doPost(str, map, str2, true);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0110 A[Catch: all -> 0x00e1, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00e1, blocks: (B:48:0x00dd, B:62:0x0110), top: B:90:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x011d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:69:0x0126 A[Catch: all -> 0x0162, TryCatch #2 {all -> 0x0162, blocks: (B:64:0x0117, B:67:0x011f, B:69:0x0126, B:71:0x012e), top: B:92:0x0117 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x00fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v8 */
    public static String doPost(String str, Map<String, String> map, String str2, HttpRequestOptions httpRequestOptions, boolean z) {
        String message;
        Object obj;
        HttpsURLConnection httpsURLConnectionConnect;
        OutputStream outputStream;
        int responseCode;
        long jCurrentTimeMillis;
        int codeFromApi;
        String strB;
        ?? r2 = map;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        String str3 = "";
        try {
            str3 = new URL(str).getPath().split("/app_sdk/")[1];
            message = "";
        } catch (Throwable th) {
            message = th.getMessage();
        }
        try {
            try {
                if (z) {
                    r2.put("X-TT-Signature", DecryptUtil.encryptWithHmac(str2));
                } else {
                    r2.remove("X-TT-Signature");
                }
                byte[] bArrA = a(str2);
                String strValueOf = String.valueOf(bArrA.length);
                httpsURLConnectionConnect = connect(str, r2, httpRequestOptions, "POST", strValueOf);
                if (httpsURLConnectionConnect == null) {
                    if (httpsURLConnectionConnect != null) {
                        try {
                            httpsURLConnectionConnect.disconnect();
                        } catch (Throwable th2) {
                            th2.getMessage();
                            TTCrashHandler.handleCrash(a, th2, 1);
                        }
                    }
                    return null;
                }
                try {
                    try {
                        outputStream = httpsURLConnectionConnect.getOutputStream();
                        try {
                            outputStream.write(bArrA);
                            outputStream.flush();
                            if (shouldRedirect(httpsURLConnectionConnect.getResponseCode())) {
                                String headerField = httpsURLConnectionConnect.getHeaderField("Location");
                                httpsURLConnectionConnect.disconnect();
                                httpsURLConnectionConnect = connect(headerField, r2, httpRequestOptions, "POST", strValueOf);
                                outputStream = httpsURLConnectionConnect.getOutputStream();
                                outputStream.write(bArrA);
                                outputStream.flush();
                            }
                            responseCode = httpsURLConnectionConnect.getResponseCode();
                            if (responseCode == 200) {
                                try {
                                    strB = b(httpsURLConnectionConnect.getInputStream());
                                } catch (Throwable th3) {
                                    th = th3;
                                    r2 = 0;
                                    try {
                                        String message2 = th.getMessage();
                                        TTCrashHandler.handleCrash(a, th, 1);
                                        if (outputStream != null) {
                                            try {
                                                outputStream.close();
                                            } catch (Throwable th4) {
                                                message = th4.getMessage();
                                                TTCrashHandler.handleCrash(a, th4, 1);
                                                if (httpsURLConnectionConnect != null) {
                                                    httpsURLConnectionConnect.disconnect();
                                                    r2 = r2;
                                                }
                                                jCurrentTimeMillis = System.currentTimeMillis();
                                                codeFromApi = getCodeFromApi(r2);
                                                if (codeFromApi != 0) {
                                                    message = getMessageFromApi(r2);
                                                    responseCode = codeFromApi;
                                                }
                                                if (codeFromApi != 0) {
                                                    TikTokBusinessSdk.getAppEventLogger().monitorMetric("api_err", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis2)).put("latency", jCurrentTimeMillis - jCurrentTimeMillis2).put("api_type", str3).put("status_code", responseCode).put("message", message).put("log_id", getLogIDFromApi(r2)), null);
                                                }
                                                return r2;
                                            }
                                        }
                                        message = message2;
                                        if (httpsURLConnectionConnect != null) {
                                            httpsURLConnectionConnect.disconnect();
                                            r2 = r2;
                                        }
                                        jCurrentTimeMillis = System.currentTimeMillis();
                                        codeFromApi = getCodeFromApi(r2);
                                        if (codeFromApi != 0) {
                                            message = getMessageFromApi(r2);
                                            responseCode = codeFromApi;
                                        }
                                        if (codeFromApi != 0) {
                                            TikTokBusinessSdk.getAppEventLogger().monitorMetric("api_err", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis2)).put("latency", jCurrentTimeMillis - jCurrentTimeMillis2).put("api_type", str3).put("status_code", responseCode).put("message", message).put("log_id", getLogIDFromApi(r2)), null);
                                        }
                                        return r2;
                                    } catch (Throwable th5) {
                                        if (outputStream != null) {
                                            try {
                                                outputStream.close();
                                            } catch (Throwable th6) {
                                                th6.getMessage();
                                                TTCrashHandler.handleCrash(a, th6, 1);
                                            }
                                        }
                                        if (httpsURLConnectionConnect != null) {
                                            try {
                                                httpsURLConnectionConnect.disconnect();
                                                throw th5;
                                            } catch (Throwable th7) {
                                                th7.getMessage();
                                                TTCrashHandler.handleCrash(a, th7, 1);
                                                throw th5;
                                            }
                                        }
                                        throw th5;
                                    }
                                }
                            } else {
                                strB = null;
                            }
                            try {
                                if (TikTokBusinessSdk.isInSdkDebugMode().booleanValue()) {
                                    TTLogger tTLogger = b;
                                    tTLogger.info("doPost request body: %s", str2);
                                    tTLogger.info("doPost result: %s", strB == null ? String.valueOf(responseCode) : strB);
                                }
                                try {
                                    outputStream.close();
                                } catch (Throwable th8) {
                                    message = th8.getMessage();
                                    TTCrashHandler.handleCrash(a, th8, 1);
                                }
                                httpsURLConnectionConnect.disconnect();
                                r2 = strB;
                            } catch (Throwable th9) {
                                th = th9;
                                r2 = strB;
                                String message3 = th.getMessage();
                                TTCrashHandler.handleCrash(a, th, 1);
                                if (outputStream != null) {
                                    outputStream.close();
                                }
                                message = message3;
                                if (httpsURLConnectionConnect != null) {
                                    httpsURLConnectionConnect.disconnect();
                                    r2 = r2;
                                }
                                jCurrentTimeMillis = System.currentTimeMillis();
                                codeFromApi = getCodeFromApi(r2);
                                if (codeFromApi != 0) {
                                    message = getMessageFromApi(r2);
                                    responseCode = codeFromApi;
                                }
                                if (codeFromApi != 0) {
                                    TikTokBusinessSdk.getAppEventLogger().monitorMetric("api_err", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis2)).put("latency", jCurrentTimeMillis - jCurrentTimeMillis2).put("api_type", str3).put("status_code", responseCode).put("message", message).put("log_id", getLogIDFromApi(r2)), null);
                                }
                                return r2;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            obj = null;
                            responseCode = 0;
                            r2 = obj;
                            String message4 = th.getMessage();
                            TTCrashHandler.handleCrash(a, th, 1);
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            message = message4;
                            if (httpsURLConnectionConnect != null) {
                                httpsURLConnectionConnect.disconnect();
                                r2 = r2;
                            }
                            jCurrentTimeMillis = System.currentTimeMillis();
                            codeFromApi = getCodeFromApi(r2);
                            if (codeFromApi != 0) {
                                message = getMessageFromApi(r2);
                                responseCode = codeFromApi;
                            }
                            if (codeFromApi != 0) {
                                TikTokBusinessSdk.getAppEventLogger().monitorMetric("api_err", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis2)).put("latency", jCurrentTimeMillis - jCurrentTimeMillis2).put("api_type", str3).put("status_code", responseCode).put("message", message).put("log_id", getLogIDFromApi(r2)), null);
                            }
                            return r2;
                        }
                    } catch (Throwable th11) {
                        th = th11;
                        obj = null;
                        outputStream = null;
                    }
                    codeFromApi = getCodeFromApi(r2);
                    if (codeFromApi != 0 && responseCode == 200) {
                        message = getMessageFromApi(r2);
                        responseCode = codeFromApi;
                    }
                    if (codeFromApi != 0 && !str.contains("monitor")) {
                        TikTokBusinessSdk.getAppEventLogger().monitorMetric("api_err", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis2)).put("latency", jCurrentTimeMillis - jCurrentTimeMillis2).put("api_type", str3).put("status_code", responseCode).put("message", message).put("log_id", getLogIDFromApi(r2)), null);
                    }
                } catch (Throwable unused) {
                }
                jCurrentTimeMillis = System.currentTimeMillis();
                return r2;
            } catch (Throwable th12) {
                message = th12.getMessage();
                TTCrashHandler.handleCrash(a, th12, 1);
            }
        } catch (Throwable th13) {
            th = th13;
            obj = null;
            httpsURLConnectionConnect = null;
            outputStream = null;
        }
    }
}
