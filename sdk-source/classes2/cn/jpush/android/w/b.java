package cn.jpush.android.w;

import android.content.Context;
import androidx.media3.exoplayer.DefaultLoadControl;
import androidx.media3.exoplayer.ExoPlayer;
import cn.jpush.android.ad.n;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import com.applovin.shadow.okio.Utf8;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b {
    public static final String a = cn.jpush.android.ad.e.b(new byte[]{32, 0, 14, 41, 38, 38, Utf8.REPLACEMENT_BYTE, 1, 23, 43});
    private static final String b = cn.jpush.android.ad.e.b(new byte[]{62, 82, 38, 113, 19, 93, 73, 85, 84, 2, 23, 92, 58, 34, 40, 115, 19, 47, 78, 84, 32, 3, 19, 40, 57, 83, 32, 114, 23, 93, 49, 82});
    private static HashMap<String, String> c = new HashMap<>();

    /* JADX WARN: Code duplicated, block: B:103:0x0158 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0159  */
    public static String a(Context context, String str, String str2, int i2, long j2) {
        HttpURLConnection httpURLConnection;
        int responseCode;
        HttpURLConnection httpURLConnection2;
        InputStream inputStream;
        Logger.d("HttpManager", "action:httpSimpleGet - " + str);
        boolean zIsContinueBusiness = JCoreHelper.isContinueBusiness(context);
        Logger.w("HttpManager", " https sdk continueBusiness=" + zIsContinueBusiness);
        HttpURLConnection httpURLConnection3 = null;
        if (!zIsContinueBusiness) {
            Logger.w("HttpManager", " https sdk limit");
            return null;
        }
        int i3 = (i2 < 1 || i2 > 10) ? 1 : i2;
        long j3 = (j2 < 200 || j2 > 60000) ? 2000L : j2;
        int i4 = -1;
        int i5 = 0;
        String str3 = null;
        while (true) {
            try {
                HttpURLConnection httpURLConnection4 = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
                try {
                    httpURLConnection4.setRequestProperty("Connection", "Close");
                    httpURLConnection4.setRequestProperty("Accept-Encoding", "identity");
                    responseCode = httpURLConnection4.getResponseCode();
                    try {
                        Logger.v("HttpManager", "statusCode:" + responseCode);
                        if (responseCode == 200) {
                            try {
                                inputStream = httpURLConnection4.getInputStream();
                                try {
                                    byte[] bArrA = a(inputStream);
                                    try {
                                        JCoreHelper.netMonitor(context, str, str2, 0L, bArrA.length);
                                        String str4 = new String(bArrA, "UTF-8");
                                        try {
                                            httpURLConnection4.disconnect();
                                        } catch (Throwable unused) {
                                        }
                                        try {
                                            n.a((Closeable) inputStream);
                                            return str4;
                                        } catch (AssertionError e) {
                                            e = e;
                                            str3 = str4;
                                            httpURLConnection = null;
                                            Logger.e("HttpManager", "Catch AssertionError to avoid http close crash - " + e.toString());
                                            i4 = responseCode;
                                            if (i5 >= i3) {
                                                return str3;
                                            }
                                            i5++;
                                            try {
                                                Thread.sleep(j3);
                                            } catch (InterruptedException unused2) {
                                            }
                                            httpURLConnection3 = httpURLConnection;
                                        } catch (Exception e2) {
                                            e = e2;
                                            str3 = str4;
                                            httpURLConnection = null;
                                            Logger.d("HttpManager", "http client execute error:" + e.getMessage());
                                            i4 = responseCode;
                                            if (i5 >= i3) {
                                                return str3;
                                            }
                                            i5++;
                                            Thread.sleep(j3);
                                            httpURLConnection3 = httpURLConnection;
                                        }
                                    } catch (Throwable unused3) {
                                        httpURLConnection2 = httpURLConnection4;
                                        httpURLConnection = null;
                                        try {
                                            Logger.d("HttpManager", "httpSimpleGet failed,retriedCount:" + i5 + ",statusCode:" + responseCode);
                                            if (httpURLConnection2 != null) {
                                                try {
                                                    httpURLConnection2.disconnect();
                                                } catch (Throwable unused4) {
                                                }
                                            }
                                            try {
                                                n.a((Closeable) inputStream);
                                            } catch (AssertionError e3) {
                                                e = e3;
                                                Logger.e("HttpManager", "Catch AssertionError to avoid http close crash - " + e.toString());
                                            } catch (Exception e4) {
                                                e = e4;
                                                Logger.d("HttpManager", "http client execute error:" + e.getMessage());
                                            }
                                            i4 = responseCode;
                                            if (i5 >= i3) {
                                                return str3;
                                            }
                                            i5++;
                                            Thread.sleep(j3);
                                            httpURLConnection3 = httpURLConnection;
                                        } catch (Throwable th) {
                                            if (httpURLConnection2 != null) {
                                                try {
                                                    httpURLConnection2.disconnect();
                                                } catch (Throwable unused5) {
                                                }
                                            }
                                            n.a((Closeable) inputStream);
                                            throw th;
                                        }
                                    }
                                } catch (Throwable unused6) {
                                    httpURLConnection2 = httpURLConnection4;
                                    httpURLConnection = httpURLConnection3;
                                }
                            } catch (Throwable unused7) {
                                httpURLConnection2 = httpURLConnection4;
                                httpURLConnection = null;
                                inputStream = null;
                            }
                        } else {
                            try {
                                httpURLConnection4.disconnect();
                            } catch (Throwable unused8) {
                            }
                            httpURLConnection = null;
                            n.a((Closeable) null);
                            i4 = responseCode;
                            if (i5 >= i3) {
                                return str3;
                            }
                            i5++;
                            Thread.sleep(j3);
                            httpURLConnection3 = httpURLConnection;
                        }
                    } catch (Throwable unused9) {
                        httpURLConnection = httpURLConnection3;
                        httpURLConnection2 = httpURLConnection4;
                        inputStream = httpURLConnection;
                    }
                } catch (Throwable unused10) {
                    httpURLConnection = httpURLConnection3;
                    responseCode = i4;
                    inputStream = httpURLConnection;
                    httpURLConnection2 = httpURLConnection4;
                }
            } catch (Throwable unused11) {
                httpURLConnection = httpURLConnection3;
                responseCode = i4;
                httpURLConnection2 = httpURLConnection;
                inputStream = httpURLConnection2;
            }
        }
    }

    public static void b(String str) {
        try {
            HashMap<String, String> map = c;
            if (map != null) {
                map.remove(str);
            }
        } catch (Throwable unused) {
        }
    }

    public static String a(String str) {
        HashMap<String, String> map = c;
        if (map == null || map.size() <= 0 || !c.containsKey(str)) {
            return null;
        }
        return c.get(str);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00f3 A[PHI: r5 r6 r11 r12
  0x00f3: PHI (r5v3 int) = (r5v2 int), (r5v4 int) binds: [B:51:0x00f1, B:89:0x01b5] A[DONT_GENERATE, DONT_INLINE]
  0x00f3: PHI (r6v5 java.io.InputStream) = (r6v4 java.io.InputStream), (r6v6 java.io.InputStream) binds: [B:51:0x00f1, B:89:0x01b5] A[DONT_GENERATE, DONT_INLINE]
  0x00f3: PHI (r11v5 java.net.HttpURLConnection) = (r11v4 java.net.HttpURLConnection), (r11v6 java.net.HttpURLConnection) binds: [B:51:0x00f1, B:89:0x01b5] A[DONT_GENERATE, DONT_INLINE]
  0x00f3: PHI (r12v3 int) = (r12v2 int), (r12v4 int) binds: [B:51:0x00f1, B:89:0x01b5] A[DONT_GENERATE, DONT_INLINE]] */
    public static byte[] b(Context context, String str, String str2, int i2, long j2) throws Throwable {
        int i3;
        byte[] bArrA;
        HttpURLConnection httpURLConnection;
        boolean zIsContinueBusiness = JCoreHelper.isContinueBusiness(context);
        Logger.w("HttpManager", " https sdk continueBusiness=" + zIsContinueBusiness);
        if (!zIsContinueBusiness) {
            Logger.w("HttpManager", " https sdk limit");
            return null;
        }
        int i4 = 1;
        if (i2 >= 1 && i2 <= 10) {
            i4 = i2;
        }
        long j3 = (j2 < 200 || j2 > 60000) ? ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS : j2;
        Logger.d("HttpManager", "action:httpGet - " + str);
        int responseCode = -1;
        int i5 = 0;
        int contentLength = 0;
        InputStream inputStream = null;
        HttpURLConnection httpURLConnection2 = null;
        while (true) {
            try {
                try {
                    httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
                    try {
                        httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
                        httpURLConnection.addRequestProperty("Connection", "Close");
                        responseCode = httpURLConnection.getResponseCode();
                        Logger.v("HttpManager", "statusCode:" + responseCode);
                        if (responseCode == 200) {
                            contentLength = httpURLConnection.getContentLength();
                            inputStream = httpURLConnection.getInputStream();
                            if (inputStream == null) {
                                bArrA = null;
                                break;
                            }
                            bArrA = a(inputStream);
                            break;
                        }
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        httpURLConnection.disconnect();
                        httpURLConnection2 = httpURLConnection;
                        if (i5 >= i4) {
                            return null;
                        }
                        i5++;
                        try {
                            Thread.sleep(((long) i5) * j3);
                        } catch (InterruptedException unused2) {
                        }
                    } catch (SSLHandshakeException e) {
                        e = e;
                        httpURLConnection2 = httpURLConnection;
                        Logger.dd("HttpManager", "Catch SSLHandshakeException, http client execute error!" + e.getMessage());
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException unused3) {
                            }
                        }
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        i3 = responseCode;
                        bArrA = null;
                    } catch (SSLPeerUnverifiedException unused4) {
                        httpURLConnection2 = httpURLConnection;
                        Logger.ee("HttpManager", "Catch SSLPeerUnverifiedException, http client execute error!");
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException unused5) {
                            }
                        }
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                    } catch (Exception e2) {
                        e = e2;
                        httpURLConnection2 = httpURLConnection;
                        Logger.d("HttpManager", "http client execute error:" + e.getMessage());
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException unused6) {
                            }
                        }
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                    } catch (Throwable th) {
                        th = th;
                        httpURLConnection2 = httpURLConnection;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException unused7) {
                            }
                        }
                        if (httpURLConnection2 == null) {
                            throw th;
                        }
                        httpURLConnection2.disconnect();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (SSLHandshakeException e3) {
                e = e3;
            } catch (SSLPeerUnverifiedException unused8) {
            } catch (Exception e4) {
                e = e4;
            }
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused9) {
            }
        }
        httpURLConnection.disconnect();
        i3 = responseCode;
        JCoreHelper.netMonitor(context, str, str2, 0L, bArrA != null ? bArrA.length : 0);
        if (200 == i3) {
            try {
                if (contentLength == 0) {
                    Logger.d("HttpManager", "Unexpected: downloaded bytes content length is 0");
                    return null;
                }
                if (bArrA.length >= contentLength) {
                    return bArrA;
                }
                Logger.d("HttpManager", "Download bytes failed. Got bytes len < header content length.");
                return null;
            } catch (Exception e5) {
                Logger.d("HttpManager", "parse response error:" + e5.getMessage());
                return null;
            }
        }
        if (400 == i3) {
            Logger.d("HttpManager", "server response failure - " + str);
            return null;
        }
        if (404 == i3) {
            Logger.d("HttpManager", "Request path does not exist: 404 - " + str);
            return null;
        }
        Logger.d("HttpManager", "Other wrong response status - " + i3 + ", url:" + str);
        return null;
    }

    public static byte[] a(Context context, String str, String str2, int i2, int i3) {
        return a(context, str, str2, i2, i3, false);
    }

    public static byte[] a(Context context, String str, String str2, int i2, int i3, boolean z) {
        byte[] bArrA = null;
        for (int i4 = 0; i4 < i2; i4++) {
            bArrA = a(context, str, str2, i3, z);
            if (bArrA != null) {
                break;
            }
        }
        return bArrA;
    }

    public static byte[] a(Context context, String str, String str2, int i2, long j2, int i3) {
        byte[] bArrB = null;
        for (int i4 = 0; i4 < i3; i4++) {
            bArrB = b(context, str, str2, i2, j2);
            if (bArrB != null) {
                break;
            }
        }
        return bArrB;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0156 A[Catch: all -> 0x017e, TRY_ENTER, TryCatch #12 {all -> 0x017e, blocks: (B:60:0x012e, B:61:0x0131, B:83:0x0178, B:70:0x015b, B:68:0x0156), top: B:103:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x015b A[Catch: all -> 0x017e, PHI: r8 r13
  0x015b: PHI (r8v2 java.net.HttpURLConnection) = (r8v1 java.net.HttpURLConnection), (r8v3 java.net.HttpURLConnection) binds: [B:84:0x017b, B:69:0x0159] A[DONT_GENERATE, DONT_INLINE]
  0x015b: PHI (r13v3 byte[]) = (r13v2 byte[]), (r13v4 byte[]) binds: [B:84:0x017b, B:69:0x0159] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #12 {all -> 0x017e, blocks: (B:60:0x012e, B:61:0x0131, B:83:0x0178, B:70:0x015b, B:68:0x0156), top: B:103:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0163 A[Catch: all -> 0x015f, TRY_ENTER, TRY_LEAVE, TryCatch #13 {all -> 0x015f, blocks: (B:75:0x0163, B:66:0x013c), top: B:103:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0172 A[Catch: all -> 0x0175, TRY_LEAVE, TryCatch #6 {all -> 0x0175, blocks: (B:78:0x016d, B:80:0x0172), top: B:98:0x016d }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0178 A[Catch: all -> 0x017e, TRY_ENTER, TRY_LEAVE, TryCatch #12 {all -> 0x017e, blocks: (B:60:0x012e, B:61:0x0131, B:83:0x0178, B:70:0x015b, B:68:0x0156), top: B:103:0x0041 }] */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x016b: IF  (r12 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:79:0x0170, block:B:77:0x016b */
    private static byte[] a(Context context, String str, String str2, int i2, boolean z) {
        InputStream inputStream;
        byte[] bArrA;
        InputStream inputStream2;
        String str3;
        Logger.d("HttpManager", "action:httpGetIconBytes-" + str);
        boolean zIsContinueBusiness = JCoreHelper.isContinueBusiness(context);
        Logger.w("HttpManager", " https sdk continueBusiness=" + zIsContinueBusiness);
        HttpURLConnection httpURLConnection = null;
        InputStream inputStream3 = null;
        httpURLConnection = null;
        if (!zIsContinueBusiness) {
            Logger.w("HttpManager", " https sdk limit");
            return null;
        }
        int i3 = i2 > 30720 ? i2 : 30720;
        try {
            try {
                try {
                    HttpURLConnection httpURLConnection2 = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
                    try {
                        try {
                            httpURLConnection2.setRequestProperty("Accept-Encoding", "identity");
                            httpURLConnection2.addRequestProperty("Connection", "Close");
                            httpURLConnection2.setConnectTimeout(30000);
                            httpURLConnection2.setReadTimeout(DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS);
                            int responseCode = httpURLConnection2.getResponseCode();
                            if (responseCode == 200) {
                                int contentLength = httpURLConnection2.getContentLength();
                                inputStream = httpURLConnection2.getInputStream();
                                if (inputStream != null) {
                                    try {
                                        bArrA = a(inputStream);
                                    } catch (SocketTimeoutException | ConnectTimeoutException unused) {
                                        bArrA = null;
                                        httpURLConnection = httpURLConnection2;
                                        if (z) {
                                            c.put(str, "1000");
                                        }
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        if (httpURLConnection != null) {
                                            httpURLConnection.disconnect();
                                        }
                                        return bArrA;
                                    } catch (Throwable th) {
                                        th = th;
                                        bArrA = null;
                                        httpURLConnection = httpURLConnection2;
                                        Logger.w("HttpManager", "httpGetIconBytes failed:" + th.getMessage());
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        if (httpURLConnection != null) {
                                            httpURLConnection.disconnect();
                                        }
                                        return bArrA;
                                    }
                                } else {
                                    bArrA = null;
                                }
                                try {
                                    try {
                                        JCoreHelper.netMonitor(context, str, str2, 0L, bArrA.length);
                                        if (contentLength == 0) {
                                            Logger.d("HttpManager", "httpGetIconBytes - Unexpected: downloaded bytes content length is 0");
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (Throwable unused2) {
                                                }
                                            }
                                            httpURLConnection2.disconnect();
                                            return null;
                                        }
                                        if (contentLength > i3) {
                                            Logger.d("HttpManager", "httpGetIconBytes - Unexpected:icon  size too big,max size is" + i3);
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (Throwable unused3) {
                                                }
                                            }
                                            httpURLConnection2.disconnect();
                                            return null;
                                        }
                                        if (bArrA.length < contentLength) {
                                            Logger.d("HttpManager", "httpGetIconBytes - Download bytes failed. Got bytes len < header content length.");
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (Throwable unused4) {
                                                }
                                            }
                                            httpURLConnection2.disconnect();
                                            return null;
                                        }
                                        inputStream3 = inputStream;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        httpURLConnection = httpURLConnection2;
                                        Logger.w("HttpManager", "httpGetIconBytes failed:" + th.getMessage());
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        if (httpURLConnection != null) {
                                            httpURLConnection.disconnect();
                                        }
                                    }
                                } catch (SocketTimeoutException | ConnectTimeoutException unused5) {
                                    httpURLConnection = httpURLConnection2;
                                    if (z) {
                                        c.put(str, "1000");
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                }
                            } else {
                                if (400 == responseCode) {
                                    str3 = "httpGetIconBytes - server response failure - " + str;
                                } else if (404 == responseCode) {
                                    str3 = "httpGetIconBytes - Request path does not exist: 404 - " + str;
                                } else {
                                    str3 = "httpGetIconBytes - Other wrong response status - " + responseCode + ", url:" + str;
                                }
                                Logger.d("HttpManager", str3);
                                bArrA = null;
                            }
                            if (inputStream3 != null) {
                                inputStream3.close();
                            }
                            httpURLConnection2.disconnect();
                        } catch (Throwable th3) {
                            th = th3;
                            inputStream = null;
                            bArrA = null;
                        }
                    } catch (SocketTimeoutException | ConnectTimeoutException unused6) {
                        inputStream = null;
                        bArrA = null;
                    }
                } catch (Throwable unused7) {
                }
            } catch (Throwable th4) {
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                        if (0 != 0) {
                            httpURLConnection.disconnect();
                        }
                    } catch (Throwable unused8) {
                        throw th4;
                    }
                } else if (0 != 0) {
                    httpURLConnection.disconnect();
                }
                throw th4;
            }
        } catch (SocketTimeoutException | ConnectTimeoutException unused9) {
            inputStream = null;
            bArrA = null;
        } catch (Throwable th5) {
            th = th5;
            inputStream = null;
            bArrA = null;
        }
        return bArrA;
    }

    public static byte[] a(InputStream inputStream) {
        return n.b(inputStream);
    }
}
