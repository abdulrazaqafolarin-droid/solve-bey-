package cn.jpush.android.thirdpush.fcm.a;

import androidx.media3.exoplayer.ExoPlayer;
import cn.jpush.android.helper.Logger;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public abstract class c {
    public static byte[] a(String str, int i2, long j2, int i3, int i4) throws Throwable {
        byte[] bArrA = null;
        for (int i5 = 0; i5 < i3; i5++) {
            bArrA = a(str, i2, j2, i4);
            if (bArrA != null) {
                break;
            }
        }
        return bArrA;
    }

    public static byte[] b(InputStream inputStream) {
        return a(inputStream);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:129:0x0130 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x01c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0132 A[Catch: Exception -> 0x0138, TRY_ENTER, TryCatch #5 {Exception -> 0x0138, blocks: (B:74:0x0132, B:78:0x013a, B:80:0x013d), top: B:129:0x0130 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x013a A[Catch: Exception -> 0x0138, TryCatch #5 {Exception -> 0x0138, blocks: (B:74:0x0132, B:78:0x013a, B:80:0x013d), top: B:129:0x0130 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x013d A[Catch: Exception -> 0x0138, TRY_LEAVE, TryCatch #5 {Exception -> 0x0138, blocks: (B:74:0x0132, B:78:0x013a, B:80:0x013d), top: B:129:0x0130 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0143 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x015d  */
    /* JADX WARN: Code duplicated, block: B:87:0x0161  */
    /* JADX WARN: Code duplicated, block: B:89:0x0177  */
    /* JADX WARN: Code duplicated, block: B:91:0x017b  */
    /* JADX WARN: Code duplicated, block: B:93:0x0190  */
    /* JADX WARN: Instruction removed from duplicated block: B:87:0x0161, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:91:0x017b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:93:0x0190, please report this as an issue */
    public static byte[] a(String str, int i2, long j2, int i3) throws Throwable {
        HttpURLConnection httpURLConnection;
        Exception e;
        if (i2 < 1 || i2 > 10) {
            i2 = 1;
        }
        if (j2 < 200 || j2 > 60000) {
            j2 = ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
        }
        Logger.d("HttpManager", "action:httpGet - " + str);
        int i4 = 0;
        InputStream inputStream = null;
        byte[] bArrB = null;
        HttpURLConnection httpURLConnection2 = null;
        int responseCode = -1;
        int contentLength = 0;
        while (true) {
            try {
                try {
                    httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
                    try {
                        try {
                            httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
                            httpURLConnection.addRequestProperty("Connection", "Close");
                            responseCode = httpURLConnection.getResponseCode();
                            Logger.v("HttpManager", "statusCode:" + responseCode);
                            if (responseCode == 200) {
                                contentLength = httpURLConnection.getContentLength();
                                InputStream inputStream2 = httpURLConnection.getInputStream();
                                if (inputStream2 != null) {
                                    bArrB = b(inputStream2);
                                }
                                if (bArrB != null && contentLength != 0) {
                                    if (contentLength <= i3) {
                                        if (bArrB.length >= contentLength) {
                                            if (inputStream2 == null) {
                                                break;
                                            }
                                            try {
                                                inputStream2.close();
                                                break;
                                            } catch (IOException unused) {
                                                break;
                                            }
                                        }
                                        Logger.d("HttpManager", "httpGet - Download bytes failed. Got bytes len < header content length.");
                                        if (inputStream2 != null) {
                                            try {
                                                inputStream2.close();
                                            } catch (IOException unused2) {
                                            }
                                        }
                                        httpURLConnection.disconnect();
                                        return null;
                                    }
                                    Logger.d("HttpManager", "httpGet - Unexpected:icon  size too big,max size is" + i3);
                                    if (inputStream2 != null) {
                                        try {
                                            inputStream2.close();
                                        } catch (IOException unused3) {
                                        }
                                    }
                                    httpURLConnection.disconnect();
                                    return null;
                                }
                                Logger.d("HttpManager", "httpGet - Unexpected: downloaded bytes content length is 0");
                                if (inputStream2 != null) {
                                    try {
                                        inputStream2.close();
                                    } catch (IOException unused4) {
                                    }
                                }
                                httpURLConnection.disconnect();
                                return null;
                            }
                            if (0 != 0) {
                                try {
                                    inputStream.close();
                                } catch (IOException unused5) {
                                }
                            }
                            httpURLConnection.disconnect();
                            httpURLConnection2 = httpURLConnection;
                            if (i4 >= i2) {
                                return null;
                            }
                            i4++;
                            try {
                                Thread.sleep(((long) i4) * j2);
                            } catch (InterruptedException unused6) {
                            }
                        } catch (Throwable th) {
                            th = th;
                            httpURLConnection2 = httpURLConnection;
                            if (0 != 0) {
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
                    } catch (SSLHandshakeException e2) {
                        e = e2;
                        httpURLConnection2 = httpURLConnection;
                        Logger.dd("HttpManager", "Catch SSLHandshakeException, http client execute error!" + e.getMessage());
                        if (0 != 0) {
                            try {
                                inputStream.close();
                            } catch (IOException unused8) {
                            }
                        }
                        if (httpURLConnection2 != null) {
                            httpURLConnection = httpURLConnection2;
                        }
                        if (200 == responseCode) {
                            try {
                                if (contentLength == 0) {
                                    Logger.d("HttpManager", "Unexpected: downloaded bytes content length is 0");
                                    return null;
                                }
                                if (bArrB.length < contentLength) {
                                    return bArrB;
                                }
                                Logger.d("HttpManager", "Download bytes failed. Got bytes len < header content length.");
                                return null;
                            } catch (Exception e3) {
                                Logger.d("HttpManager", "parse response error:" + e3.getMessage());
                                return null;
                            }
                        }
                        if (400 == responseCode) {
                            Logger.d("HttpManager", "server response failure - " + str);
                            return null;
                        }
                        if (404 == responseCode) {
                            Logger.d("HttpManager", "Request path does not exist: 404 - " + str);
                            return null;
                        }
                        Logger.d("HttpManager", "Other wrong response status - " + responseCode + ", url:" + str);
                        return null;
                    } catch (SSLPeerUnverifiedException unused9) {
                        httpURLConnection2 = httpURLConnection;
                        Logger.ee("HttpManager", "Catch SSLPeerUnverifiedException, http client execute error!");
                        if (0 != 0) {
                            try {
                                inputStream.close();
                            } catch (IOException unused10) {
                            }
                        }
                        if (httpURLConnection2 != null) {
                            httpURLConnection = httpURLConnection2;
                        }
                        if (i4 >= i2) {
                            return null;
                        }
                        i4++;
                        Thread.sleep(((long) i4) * j2);
                    } catch (Exception e4) {
                        e = e4;
                        Logger.d("HttpManager", "http client execute error:" + e.getMessage());
                        if (0 != 0) {
                            try {
                                inputStream.close();
                            } catch (IOException unused11) {
                            }
                        }
                        if (httpURLConnection != null) {
                        }
                        httpURLConnection2 = httpURLConnection;
                        if (i4 >= i2) {
                            return null;
                        }
                        i4++;
                        Thread.sleep(((long) i4) * j2);
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (SSLHandshakeException e5) {
                e = e5;
            } catch (SSLPeerUnverifiedException unused12) {
            } catch (Exception e6) {
                httpURLConnection = httpURLConnection2;
                e = e6;
            }
        }
        httpURLConnection.disconnect();
        if (200 == responseCode) {
            if (contentLength == 0) {
                Logger.d("HttpManager", "Unexpected: downloaded bytes content length is 0");
                return null;
            }
            if (bArrB.length < contentLength) {
                return bArrB;
            }
            Logger.d("HttpManager", "Download bytes failed. Got bytes len < header content length.");
            return null;
        }
        if (400 == responseCode) {
            Logger.d("HttpManager", "server response failure - " + str);
            return null;
        }
        if (404 == responseCode) {
            Logger.d("HttpManager", "Request path does not exist: 404 - " + str);
            return null;
        }
        Logger.d("HttpManager", "Other wrong response status - " + responseCode + ", url:" + str);
        return null;
    }

    private static byte[] a(InputStream inputStream) throws Throwable {
        if (inputStream != null) {
            ByteArrayOutputStream byteArrayOutputStream = null;
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i2 = inputStream.read(bArr);
                        if (i2 != -1) {
                            byteArrayOutputStream2.write(bArr, 0, i2);
                        } else {
                            byte[] byteArray = byteArrayOutputStream2.toByteArray();
                            b.a(byteArrayOutputStream2);
                            return byteArray;
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    b.a(byteArrayOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            throw new IOException("InputStream is null");
        }
    }
}
