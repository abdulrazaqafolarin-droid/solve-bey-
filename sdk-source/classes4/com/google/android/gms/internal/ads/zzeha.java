package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.util.IOUtils;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzeha implements zzfmu {
    protected final Context zza;
    protected final String zzb;

    @Nullable
    private final String zzc;

    public zzeha(Context context, String str, zzcac zzcacVar, int i, @Nullable String str2) {
        this.zza = context;
        this.zzb = str;
        this.zzc = str2;
    }

    @Override // com.google.android.gms.internal.ads.zzfmu
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final zzegz zza(zzegy zzegyVar) throws zzecr {
        return zzc(zzegyVar.zza, zzegyVar.zzb, zzegyVar.zzc, zzegyVar.zzd, zzegyVar.zze, com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime());
    }

    public final zzegz zzc(String str, int i, Map map, byte[] bArr, String str2, long j) throws MalformedURLException, zzecr {
        HttpURLConnection httpURLConnection;
        URL url;
        try {
            zzegz zzegzVar = new zzegz();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzcZ)).booleanValue() && com.google.android.gms.ads.internal.client.zzbb.zze()) {
                zzegzVar.zza = 410;
            } else {
                String str3 = this.zzb;
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 13);
                sb.append("SDK version: ");
                sb.append(str3);
                String string = sb.toString();
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzh(string);
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 39);
                sb2.append("AdRequestServiceImpl: Sending request: ");
                sb2.append(str);
                com.google.android.gms.ads.internal.util.client.zzo.zzd(sb2.toString());
                URL url2 = new URL(str);
                HashMap map2 = new HashMap();
                int i3 = 0;
                while (true) {
                    int i4 = zzfxs.zzb;
                    httpURLConnection = (HttpURLConnection) url2.openConnection();
                    String str4 = this.zzc;
                    if (str4 != null) {
                        httpURLConnection.setRequestMethod(str4);
                    }
                    try {
                        try {
                            com.google.android.gms.ads.internal.zzt.zzc().zzb(this.zza, str3, false, httpURLConnection, false, i);
                            for (Map.Entry entry : map.entrySet()) {
                                httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                            }
                            if (!TextUtils.isEmpty(str2)) {
                                httpURLConnection.setRequestProperty("Content-Type", str2);
                            }
                            Closeable closeable = null;
                            com.google.android.gms.ads.internal.util.client.zzl zzlVar = new com.google.android.gms.ads.internal.util.client.zzl(null);
                            try {
                                zzlVar.zza(httpURLConnection, bArr);
                            } catch (Throwable th) {
                                com.google.android.gms.ads.internal.util.client.zzo.zzg("Network request logging failed.", th);
                                com.google.android.gms.ads.internal.zzt.zzh().zzh(th, "HttpRequestFunction.logAdRequest");
                            }
                            int length = bArr.length;
                            if (length > 0) {
                                httpURLConnection.setDoOutput(true);
                                httpURLConnection.setFixedLengthStreamingMode(length);
                                try {
                                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                                    try {
                                        bufferedOutputStream.write(bArr);
                                        IOUtils.closeQuietly(bufferedOutputStream);
                                    } catch (Throwable th2) {
                                        th = th2;
                                        closeable = bufferedOutputStream;
                                        IOUtils.closeQuietly(closeable);
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            }
                            int responseCode = httpURLConnection.getResponseCode();
                            for (Map.Entry<String, List<String>> entry2 : httpURLConnection.getHeaderFields().entrySet()) {
                                String key = entry2.getKey();
                                List<String> value = entry2.getValue();
                                if (map2.containsKey(key)) {
                                    ((List) map2.get(key)).addAll(value);
                                } else {
                                    map2.put(key, new ArrayList(value));
                                }
                            }
                            zzlVar.zzc(httpURLConnection, responseCode);
                            zzegzVar.zza = responseCode;
                            zzegzVar.zzb = map2;
                            zzegzVar.zzc = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                            if (responseCode >= 200 && responseCode < 300) {
                                try {
                                    InputStreamReader inputStreamReader = new InputStreamReader(httpURLConnection.getInputStream());
                                    try {
                                        com.google.android.gms.ads.internal.zzt.zzc();
                                        StringBuilder sb3 = new StringBuilder(8192);
                                        char[] cArr = new char[2048];
                                        while (true) {
                                            int i5 = inputStreamReader.read(cArr);
                                            if (i5 == -1) {
                                                break;
                                            }
                                            sb3.append(cArr, 0, i5);
                                        }
                                        String string2 = sb3.toString();
                                        IOUtils.closeQuietly(inputStreamReader);
                                        zzlVar.zze(string2);
                                        zzegzVar.zzc = string2;
                                        if (TextUtils.isEmpty(string2)) {
                                            if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzgz)).booleanValue()) {
                                                throw new zzecr(3);
                                            }
                                        }
                                        zzegzVar.zzd = com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime() - j;
                                        break;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        closeable = inputStreamReader;
                                        IOUtils.closeQuietly(closeable);
                                        throw th;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            } else {
                                if (responseCode < 300 || responseCode >= 400) {
                                    StringBuilder sb4 = new StringBuilder(String.valueOf(responseCode).length() + 35);
                                    sb4.append("Received error HTTP response code: ");
                                    sb4.append(responseCode);
                                    com.google.android.gms.ads.internal.util.client.zzo.zzi(sb4.toString());
                                    StringBuilder sb5 = new StringBuilder(String.valueOf(responseCode).length() + 35);
                                    sb5.append("Received error HTTP response code: ");
                                    sb5.append(responseCode);
                                    throw new zzecr(1, sb5.toString());
                                }
                                String headerField = httpURLConnection.getHeaderField("Location");
                                if (TextUtils.isEmpty(headerField)) {
                                    com.google.android.gms.ads.internal.util.client.zzo.zzi("No location header to follow redirect.");
                                    throw new zzecr(1, "No location header to follow redirect");
                                }
                                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzja)).booleanValue()) {
                                    try {
                                        url = new URI(headerField).toURL();
                                    } catch (URISyntaxException e) {
                                        throw new zzecr(1, e.getMessage(), e);
                                    }
                                } else {
                                    url = new URL(headerField);
                                }
                                int i6 = i3 + 1;
                                if (i6 > ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzgi)).intValue()) {
                                    com.google.android.gms.ads.internal.util.client.zzo.zzi("Too many redirects.");
                                    throw new zzecr(1, "Too many redirects");
                                }
                                httpURLConnection.disconnect();
                                i3 = i6;
                                url2 = url;
                            }
                        } catch (zzecr e2) {
                            if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzjE)).booleanValue()) {
                                throw e2;
                            }
                            zzegzVar.zzd = com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime() - j;
                        }
                    } catch (Throwable th6) {
                        httpURLConnection.disconnect();
                        throw th6;
                    }
                }
                httpURLConnection.disconnect();
            }
            return zzegzVar;
        } catch (IOException e3) {
            String strValueOf = String.valueOf(e3.getMessage());
            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
            String strConcat = "Error while connecting to ad server: ".concat(strValueOf);
            com.google.android.gms.ads.internal.util.client.zzo.zzi(strConcat);
            throw new zzecr(1, strConcat, e3);
        }
    }
}
