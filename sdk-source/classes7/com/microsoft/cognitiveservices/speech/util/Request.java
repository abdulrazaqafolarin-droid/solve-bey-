package com.microsoft.cognitiveservices.speech.util;

import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Vector;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
class Request implements Runnable {
    public HttpURLConnection a;
    public byte[] b;
    public String c;
    public final HttpClient d;

    public Request(HttpClient httpClient, String str, String str2, byte[] bArr, String str3, int[] iArr, byte[] bArr2) throws IOException {
        this.d = httpClient;
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(httpClient.newUrl(str).openConnection()));
        this.a = httpURLConnection;
        httpURLConnection.setRequestMethod(str2);
        this.b = bArr;
        if (bArr.length > 0) {
            this.a.setFixedLengthStreamingMode(bArr.length);
            this.a.setDoOutput(true);
        }
        this.c = str3;
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = i + 1;
            if (i3 >= iArr.length) {
                return;
            }
            int i4 = iArr[i];
            Charset charset = StandardCharsets.UTF_8;
            String str4 = new String(bArr2, i2, i4, charset);
            int i5 = i2 + iArr[i];
            String str5 = new String(bArr2, i5, iArr[i3], charset);
            i2 = i5 + iArr[i3];
            this.a.setRequestProperty(str4, str5);
            i += 2;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int responseCode;
        String[] strArr;
        int i = 0;
        String[] strArr2 = new String[0];
        byte[] bArr = new byte[0];
        try {
            try {
                if (this.b.length > 0) {
                    this.a.getOutputStream().write(this.b);
                }
                responseCode = this.a.getResponseCode();
                try {
                    Map<String, List<String>> headerFields = this.a.getHeaderFields();
                    Vector vector = new Vector();
                    for (Map.Entry<String, List<String>> entry : headerFields.entrySet()) {
                        if (entry.getKey() != null) {
                            for (String str : entry.getValue()) {
                                vector.add(entry.getKey());
                                vector.add(str);
                            }
                        }
                    }
                    strArr = (String[]) vector.toArray(strArr2);
                    try {
                        BufferedInputStream bufferedInputStream = responseCode >= 300 ? new BufferedInputStream(this.a.getErrorStream()) : new BufferedInputStream(this.a.getInputStream());
                        byte[] bArr2 = new byte[1024];
                        Vector<byte[]> vector2 = new Vector();
                        int i2 = 0;
                        while (true) {
                            int i3 = bufferedInputStream.read(bArr2, 0, 1024);
                            if (i3 < 0) {
                                break;
                            } else if (i3 > 0) {
                                vector2.add(Arrays.copyOfRange(bArr2, 0, i3));
                                i2 += i3;
                            }
                        }
                        bArr = new byte[i2];
                        int i4 = 0;
                        for (byte[] bArr3 : vector2) {
                            for (byte b : bArr3) {
                                bArr[i4] = b;
                                i4++;
                            }
                        }
                        this.a.disconnect();
                    } catch (Exception unused) {
                        i = responseCode;
                        strArr2 = strArr;
                        this.a.disconnect();
                        responseCode = i;
                        strArr = strArr2;
                    }
                } catch (Exception unused2) {
                    i = responseCode;
                }
            } catch (Throwable th) {
                this.a.disconnect();
                throw th;
            }
        } catch (Exception unused3) {
        }
        this.d.dispatchCallback(this.c, responseCode, strArr, bArr);
    }
}
