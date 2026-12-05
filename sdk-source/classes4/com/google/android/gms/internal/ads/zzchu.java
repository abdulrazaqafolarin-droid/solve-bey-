package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.text.DecimalFormat;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzchu extends zzchr {
    public static final /* synthetic */ int zzd = 0;
    private static final Set zze = Collections.synchronizedSet(new HashSet());
    private static final DecimalFormat zzf = new DecimalFormat("#,###");
    private File zzg;
    private boolean zzh;

    public zzchu(zzcge zzcgeVar) {
        super(zzcgeVar);
        File cacheDir = this.zza.getCacheDir();
        if (cacheDir == null) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Context.getCacheDir() returned null");
            return;
        }
        File file = new File(zzfxl.zza().zza(cacheDir, "admobVideoStreams"));
        this.zzg = file;
        if (!file.isDirectory() && !this.zzg.mkdirs()) {
            String strValueOf = String.valueOf(this.zzg.getAbsolutePath());
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Could not create preload cache directory at ".concat(strValueOf));
            this.zzg = null;
            return;
        }
        if (this.zzg.setReadable(true, false) && this.zzg.setExecutable(true, false)) {
            return;
        }
        String strValueOf2 = String.valueOf(this.zzg.getAbsolutePath());
        int i3 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi("Could not set cache file permissions at ".concat(strValueOf2));
        this.zzg = null;
    }

    private final File zza(File file) {
        return new File(zzfxl.zza().zza(this.zzg, String.valueOf(file.getName()).concat(".done")));
    }

    /* JADX WARN: Code duplicated, block: B:174:0x0487  */
    /* JADX WARN: Code duplicated, block: B:178:0x0499  */
    /* JADX WARN: Code duplicated, block: B:179:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:182:0x04e6  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzchr
    public final boolean zze(final String str) {
        int i;
        int i2;
        String str2;
        String str3;
        String string;
        String str4;
        FileOutputStream fileOutputStream;
        String str5;
        Object obj;
        String str6;
        int i3;
        int responseCode;
        boolean zDelete;
        String str7 = " sec";
        if (this.zzg == null) {
            zzq(str, null, "noCacheDir", null);
            return false;
        }
        while (true) {
            File file = this.zzg;
            if (file == null) {
                i = 0;
            } else {
                File[] fileArrListFiles = file.listFiles();
                int length = fileArrListFiles.length;
                int i4 = 0;
                int i5 = 0;
                while (i4 < length) {
                    int i6 = length;
                    File[] fileArr = fileArrListFiles;
                    if (fileArrListFiles[i4].getName().endsWith(".done")) {
                        i2 = 1;
                    } else {
                        i2 = 1;
                        i5++;
                    }
                    i4 += i2;
                    fileArrListFiles = fileArr;
                    length = i6;
                }
                i = i5;
            }
            if (i > ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzu)).intValue()) {
                File file2 = this.zzg;
                if (file2 != null) {
                    File[] fileArrListFiles2 = file2.listFiles();
                    int length2 = fileArrListFiles2.length;
                    long j = Long.MAX_VALUE;
                    int i7 = 0;
                    String str8 = str7;
                    File file3 = null;
                    while (i7 < length2) {
                        File file4 = fileArrListFiles2[i7];
                        File[] fileArr2 = fileArrListFiles2;
                        int i8 = length2;
                        if (!file4.getName().endsWith(".done")) {
                            long jLastModified = file4.lastModified();
                            if (jLastModified < j) {
                                file3 = file4;
                                j = jLastModified;
                            }
                        }
                        i7++;
                        fileArrListFiles2 = fileArr2;
                        length2 = i8;
                    }
                    if (file3 != null) {
                        zDelete = file3.delete();
                        File fileZza = zza(file3);
                        if (fileZza.isFile()) {
                            zDelete &= fileZza.delete();
                        }
                    } else {
                        zDelete = false;
                    }
                    if (zDelete) {
                        str7 = str8;
                    }
                }
                int i9 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("Unable to expire stream cache");
                zzq(str, null, "expireFailed", null);
                return false;
            }
            String str9 = str7;
            File file5 = new File(zzfxl.zza().zza(this.zzg, com.google.android.gms.ads.internal.util.client.zzf.zzf(str)));
            File fileZza2 = zza(file5);
            if (file5.isFile() && fileZza2.isFile()) {
                int length3 = (int) file5.length();
                String strValueOf = String.valueOf(str);
                int i10 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzd("Stream cache hit at ".concat(strValueOf));
                zzo(str, file5.getAbsolutePath(), length3);
                return true;
            }
            String strValueOf2 = String.valueOf(this.zzg.getAbsolutePath());
            String strValueOf3 = String.valueOf(str);
            Set set = zze;
            String strConcat = strValueOf2.concat(strValueOf3);
            synchronized (set) {
                try {
                    if (set.contains(strConcat)) {
                        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 36);
                        sb.append("Stream cache already in progress at ");
                        sb.append(str);
                        String string2 = sb.toString();
                        int i11 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzi(string2);
                        zzq(str, file5.getAbsolutePath(), "inProgress", null);
                        return false;
                    }
                    set.add(strConcat);
                    try {
                        str2 = "error";
                        try {
                            HttpURLConnection httpURLConnectionZzh = zzfxx.zza().zzh(new zzfxz() { // from class: com.google.android.gms.internal.ads.zzcht
                                @Override // com.google.android.gms.internal.ads.zzfxz
                                public final /* synthetic */ URLConnection zza() throws IOException {
                                    int i12 = zzchu.zzd;
                                    com.google.android.gms.ads.internal.zzt.zzq();
                                    int iIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzaj)).intValue();
                                    URL url = new URL(str);
                                    int i13 = 0;
                                    while (true) {
                                        i13++;
                                        if (i13 > 20) {
                                            throw new IOException("Too many redirects (20)");
                                        }
                                        int i14 = zzfxs.zzb;
                                        URLConnection uRLConnectionOpenConnection = url.openConnection();
                                        uRLConnectionOpenConnection.setConnectTimeout(iIntValue);
                                        uRLConnectionOpenConnection.setReadTimeout(iIntValue);
                                        if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                                            throw new IOException("Invalid protocol.");
                                        }
                                        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                                        com.google.android.gms.ads.internal.util.client.zzl zzlVar = new com.google.android.gms.ads.internal.util.client.zzl(null);
                                        zzlVar.zza(httpURLConnection, null);
                                        httpURLConnection.setInstanceFollowRedirects(false);
                                        int responseCode2 = httpURLConnection.getResponseCode();
                                        zzlVar.zzc(httpURLConnection, responseCode2);
                                        if (responseCode2 / 100 != 3) {
                                            return httpURLConnection;
                                        }
                                        String headerField = httpURLConnection.getHeaderField("Location");
                                        if (headerField == null) {
                                            throw new IOException("Missing Location header in redirect");
                                        }
                                        URL url2 = new URL(url, headerField);
                                        String protocol = url2.getProtocol();
                                        if (protocol == null) {
                                            throw new IOException("Protocol is null");
                                        }
                                        if (!protocol.equals("http") && !protocol.equals("https")) {
                                            throw new IOException("Unsupported scheme: ".concat(protocol));
                                        }
                                        String strConcat2 = "Redirecting to ".concat(headerField);
                                        int i15 = com.google.android.gms.ads.internal.util.zze.zza;
                                        com.google.android.gms.ads.internal.util.client.zzo.zzd(strConcat2);
                                        httpURLConnection.disconnect();
                                        url = url2;
                                    }
                                }
                            }, 265, -1);
                            if (httpURLConnectionZzh != null && (responseCode = httpURLConnectionZzh.getResponseCode()) >= 400) {
                                String str10 = "badUrl";
                                try {
                                    String string3 = Integer.toString(responseCode);
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(string3).length() + 27);
                                    sb2.append("HTTP request failed. Code: ");
                                    sb2.append(string3);
                                    string = sb2.toString();
                                    try {
                                        StringBuilder sb3 = new StringBuilder(String.valueOf(responseCode).length() + 21 + String.valueOf(str).length());
                                        sb3.append("HTTP status code ");
                                        sb3.append(responseCode);
                                        sb3.append(" at ");
                                        sb3.append(str);
                                        throw new IOException(sb3.toString());
                                    } catch (IOException | RuntimeException e) {
                                        e = e;
                                        strConcat = strConcat;
                                        str5 = str10;
                                        fileOutputStream = null;
                                        str4 = str5;
                                        if (e instanceof RuntimeException) {
                                            com.google.android.gms.ads.internal.zzt.zzh().zzg(e, "VideoStreamFullFileCache.preload");
                                        }
                                        try {
                                            fileOutputStream.close();
                                        } catch (IOException | NullPointerException unused) {
                                        }
                                        if (this.zzh) {
                                            StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 26);
                                            sb4.append("Preload aborted for URL \"");
                                            sb4.append(str);
                                            sb4.append("\"");
                                            String string4 = sb4.toString();
                                            int i12 = com.google.android.gms.ads.internal.util.zze.zza;
                                            com.google.android.gms.ads.internal.util.client.zzo.zzh(string4);
                                        } else {
                                            StringBuilder sb5 = new StringBuilder(String.valueOf(str).length() + 25);
                                            sb5.append("Preload failed for URL \"");
                                            sb5.append(str);
                                            sb5.append("\"");
                                            String string5 = sb5.toString();
                                            int i13 = com.google.android.gms.ads.internal.util.zze.zza;
                                            com.google.android.gms.ads.internal.util.client.zzo.zzj(string5, e);
                                        }
                                        if (file5.exists()) {
                                            com.google.android.gms.ads.internal.util.client.zzo.zzi("Could not delete partial cache file at ".concat(String.valueOf(file5.getAbsolutePath())));
                                        }
                                        zzq(str, file5.getAbsolutePath(), str4, string);
                                        zze.remove(strConcat);
                                        return false;
                                    }
                                } catch (IOException | RuntimeException e2) {
                                    e = e2;
                                    strConcat = strConcat;
                                    str3 = str10;
                                    string = null;
                                    str5 = str3;
                                    fileOutputStream = null;
                                    str4 = str5;
                                    if (e instanceof RuntimeException) {
                                        com.google.android.gms.ads.internal.zzt.zzh().zzg(e, "VideoStreamFullFileCache.preload");
                                    }
                                    fileOutputStream.close();
                                    if (this.zzh) {
                                        StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 26);
                                        sb6.append("Preload aborted for URL \"");
                                        sb6.append(str);
                                        sb6.append("\"");
                                        String string6 = sb6.toString();
                                        int i14 = com.google.android.gms.ads.internal.util.zze.zza;
                                        com.google.android.gms.ads.internal.util.client.zzo.zzh(string6);
                                    } else {
                                        StringBuilder sb7 = new StringBuilder(String.valueOf(str).length() + 25);
                                        sb7.append("Preload failed for URL \"");
                                        sb7.append(str);
                                        sb7.append("\"");
                                        String string7 = sb7.toString();
                                        int i15 = com.google.android.gms.ads.internal.util.zze.zza;
                                        com.google.android.gms.ads.internal.util.client.zzo.zzj(string7, e);
                                    }
                                    if (file5.exists()) {
                                        com.google.android.gms.ads.internal.util.client.zzo.zzi("Could not delete partial cache file at ".concat(String.valueOf(file5.getAbsolutePath())));
                                    }
                                    zzq(str, file5.getAbsolutePath(), str4, string);
                                    zze.remove(strConcat);
                                    return false;
                                }
                            }
                            int contentLength = httpURLConnectionZzh.getContentLength();
                            if (contentLength < 0) {
                                StringBuilder sb8 = new StringBuilder(String.valueOf(str).length() + 55);
                                sb8.append("Stream cache aborted, missing content-length header at ");
                                sb8.append(str);
                                String string8 = sb8.toString();
                                int i16 = com.google.android.gms.ads.internal.util.zze.zza;
                                com.google.android.gms.ads.internal.util.client.zzo.zzi(string8);
                                zzq(str, file5.getAbsolutePath(), "contentLengthMissing", null);
                                set.remove(strConcat);
                                return false;
                            }
                            DecimalFormat decimalFormat = zzf;
                            String str11 = decimalFormat.format(contentLength);
                            int iIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzv)).intValue();
                            String str12 = "File too big for full file cache. Size: ";
                            if (contentLength > iIntValue) {
                                StringBuilder sb9 = new StringBuilder(String.valueOf(str11).length() + 33 + String.valueOf(str).length());
                                sb9.append("Content length ");
                                sb9.append(str11);
                                sb9.append(" exceeds limit at ");
                                sb9.append(str);
                                String string9 = sb9.toString();
                                int i17 = com.google.android.gms.ads.internal.util.zze.zza;
                                com.google.android.gms.ads.internal.util.client.zzo.zzi(string9);
                                StringBuilder sb10 = new StringBuilder(String.valueOf(str11).length() + 40);
                                sb10.append("File too big for full file cache. Size: ");
                                sb10.append(str11);
                                zzq(str, file5.getAbsolutePath(), "sizeExceeded", sb10.toString());
                                set.remove(strConcat);
                                return false;
                            }
                            StringBuilder sb11 = new StringBuilder(String.valueOf(str11).length() + 20 + String.valueOf(str).length());
                            sb11.append("Caching ");
                            sb11.append(str11);
                            sb11.append(" bytes from ");
                            sb11.append(str);
                            String string10 = sb11.toString();
                            int i18 = com.google.android.gms.ads.internal.util.zze.zza;
                            com.google.android.gms.ads.internal.util.client.zzo.zzd(string10);
                            ReadableByteChannel readableByteChannelNewChannel = Channels.newChannel(httpURLConnectionZzh.getInputStream());
                            fileOutputStream = new FileOutputStream(file5);
                            try {
                                FileChannel channel = fileOutputStream.getChannel();
                                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1048576);
                                Clock clockZzk = com.google.android.gms.ads.internal.zzt.zzk();
                                long jCurrentTimeMillis = clockZzk.currentTimeMillis();
                                com.google.android.gms.ads.internal.util.zzbu zzbuVar = new com.google.android.gms.ads.internal.util.zzbu(((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzai)).longValue());
                                long jLongValue = ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzah)).longValue();
                                int i19 = 0;
                                while (true) {
                                    int i20 = readableByteChannelNewChannel.read(byteBufferAllocate);
                                    if (i20 < 0) {
                                        str6 = strConcat;
                                        fileOutputStream.close();
                                        if (com.google.android.gms.ads.internal.util.client.zzo.zzm(3)) {
                                            String str13 = decimalFormat.format(i19);
                                            StringBuilder sb12 = new StringBuilder(String.valueOf(str13).length() + 22 + String.valueOf(str).length());
                                            sb12.append("Preloaded ");
                                            sb12.append(str13);
                                            sb12.append(" bytes from ");
                                            sb12.append(str);
                                            com.google.android.gms.ads.internal.util.client.zzo.zzd(sb12.toString());
                                        }
                                        file5.setReadable(true, false);
                                        if (fileZza2.isFile()) {
                                            fileZza2.setLastModified(System.currentTimeMillis());
                                        } else {
                                            try {
                                                fileZza2.createNewFile();
                                            } catch (IOException unused2) {
                                            }
                                        }
                                        zzo(str, file5.getAbsolutePath(), i19);
                                        strConcat = str6;
                                        try {
                                            zze.remove(strConcat);
                                            return true;
                                        } catch (IOException e3) {
                                            e = e3;
                                            obj = str2;
                                            string = null;
                                            str4 = obj;
                                            if (e instanceof RuntimeException) {
                                                com.google.android.gms.ads.internal.zzt.zzh().zzg(e, "VideoStreamFullFileCache.preload");
                                            }
                                            fileOutputStream.close();
                                            if (this.zzh) {
                                                StringBuilder sb13 = new StringBuilder(String.valueOf(str).length() + 26);
                                                sb13.append("Preload aborted for URL \"");
                                                sb13.append(str);
                                                sb13.append("\"");
                                                String string11 = sb13.toString();
                                                int i110 = com.google.android.gms.ads.internal.util.zze.zza;
                                                com.google.android.gms.ads.internal.util.client.zzo.zzh(string11);
                                            } else {
                                                StringBuilder sb14 = new StringBuilder(String.valueOf(str).length() + 25);
                                                sb14.append("Preload failed for URL \"");
                                                sb14.append(str);
                                                sb14.append("\"");
                                                String string12 = sb14.toString();
                                                int i111 = com.google.android.gms.ads.internal.util.zze.zza;
                                                com.google.android.gms.ads.internal.util.client.zzo.zzj(string12, e);
                                            }
                                            if (file5.exists()) {
                                                com.google.android.gms.ads.internal.util.client.zzo.zzi("Could not delete partial cache file at ".concat(String.valueOf(file5.getAbsolutePath())));
                                            }
                                            zzq(str, file5.getAbsolutePath(), str4, string);
                                            zze.remove(strConcat);
                                            return false;
                                        } catch (RuntimeException e4) {
                                            e = e4;
                                            obj = str2;
                                            string = null;
                                            str4 = obj;
                                            if (e instanceof RuntimeException) {
                                                com.google.android.gms.ads.internal.zzt.zzh().zzg(e, "VideoStreamFullFileCache.preload");
                                            }
                                            fileOutputStream.close();
                                            if (this.zzh) {
                                                StringBuilder sb15 = new StringBuilder(String.valueOf(str).length() + 26);
                                                sb15.append("Preload aborted for URL \"");
                                                sb15.append(str);
                                                sb15.append("\"");
                                                String string13 = sb15.toString();
                                                int i112 = com.google.android.gms.ads.internal.util.zze.zza;
                                                com.google.android.gms.ads.internal.util.client.zzo.zzh(string13);
                                            } else {
                                                StringBuilder sb16 = new StringBuilder(String.valueOf(str).length() + 25);
                                                sb16.append("Preload failed for URL \"");
                                                sb16.append(str);
                                                sb16.append("\"");
                                                String string14 = sb16.toString();
                                                int i113 = com.google.android.gms.ads.internal.util.zze.zza;
                                                com.google.android.gms.ads.internal.util.client.zzo.zzj(string14, e);
                                            }
                                            if (file5.exists()) {
                                                com.google.android.gms.ads.internal.util.client.zzo.zzi("Could not delete partial cache file at ".concat(String.valueOf(file5.getAbsolutePath())));
                                            }
                                            zzq(str, file5.getAbsolutePath(), str4, string);
                                            zze.remove(strConcat);
                                            return false;
                                        }
                                    }
                                    int i21 = i20 + i19;
                                    try {
                                        try {
                                            if (i21 > iIntValue) {
                                                String str14 = str12;
                                                String string15 = Integer.toString(i21);
                                                StringBuilder sb17 = new StringBuilder(String.valueOf(string15).length() + 40);
                                                sb17.append(str14);
                                                sb17.append(string15);
                                                sb17.toString();
                                                throw new IOException("stream cache file size limit exceeded");
                                            }
                                            try {
                                                byteBufferAllocate.flip();
                                                while (channel.write(byteBufferAllocate) > 0) {
                                                }
                                                byteBufferAllocate.clear();
                                                if (clockZzk.currentTimeMillis() - jCurrentTimeMillis > 1000 * jLongValue) {
                                                    String string16 = Long.toString(jLongValue);
                                                    StringBuilder sb18 = new StringBuilder(String.valueOf(string16).length() + 29);
                                                    sb18.append("Timeout exceeded. Limit: ");
                                                    sb18.append(string16);
                                                    sb18.append(str9);
                                                    sb18.toString();
                                                    throw new IOException("stream cache time limit exceeded");
                                                }
                                                if (this.zzh) {
                                                    throw new IOException("abort requested");
                                                }
                                                if (zzbuVar.zza()) {
                                                    i3 = i21;
                                                    str6 = strConcat;
                                                    try {
                                                        try {
                                                            com.google.android.gms.ads.internal.util.client.zzf.zza.post(new zzchl(this, str, file5.getAbsolutePath(), i3, contentLength, false));
                                                        } catch (IOException e5) {
                                                            e = e5;
                                                            strConcat = str6;
                                                            obj = str2;
                                                            string = null;
                                                            str4 = obj;
                                                            if (e instanceof RuntimeException) {
                                                                com.google.android.gms.ads.internal.zzt.zzh().zzg(e, "VideoStreamFullFileCache.preload");
                                                            }
                                                            fileOutputStream.close();
                                                            if (this.zzh) {
                                                                StringBuilder sb19 = new StringBuilder(String.valueOf(str).length() + 26);
                                                                sb19.append("Preload aborted for URL \"");
                                                                sb19.append(str);
                                                                sb19.append("\"");
                                                                String string17 = sb19.toString();
                                                                int i114 = com.google.android.gms.ads.internal.util.zze.zza;
                                                                com.google.android.gms.ads.internal.util.client.zzo.zzh(string17);
                                                            } else {
                                                                StringBuilder sb110 = new StringBuilder(String.valueOf(str).length() + 25);
                                                                sb110.append("Preload failed for URL \"");
                                                                sb110.append(str);
                                                                sb110.append("\"");
                                                                String string18 = sb110.toString();
                                                                int i115 = com.google.android.gms.ads.internal.util.zze.zza;
                                                                com.google.android.gms.ads.internal.util.client.zzo.zzj(string18, e);
                                                            }
                                                            if (file5.exists() && !file5.delete()) {
                                                                com.google.android.gms.ads.internal.util.client.zzo.zzi("Could not delete partial cache file at ".concat(String.valueOf(file5.getAbsolutePath())));
                                                            }
                                                            zzq(str, file5.getAbsolutePath(), str4, string);
                                                            zze.remove(strConcat);
                                                            return false;
                                                        }
                                                    } catch (RuntimeException e6) {
                                                        e = e6;
                                                        strConcat = str6;
                                                        obj = str2;
                                                        string = null;
                                                        str4 = obj;
                                                        if (e instanceof RuntimeException) {
                                                            com.google.android.gms.ads.internal.zzt.zzh().zzg(e, "VideoStreamFullFileCache.preload");
                                                        }
                                                        fileOutputStream.close();
                                                        if (this.zzh) {
                                                            StringBuilder sb111 = new StringBuilder(String.valueOf(str).length() + 26);
                                                            sb111.append("Preload aborted for URL \"");
                                                            sb111.append(str);
                                                            sb111.append("\"");
                                                            String string19 = sb111.toString();
                                                            int i116 = com.google.android.gms.ads.internal.util.zze.zza;
                                                            com.google.android.gms.ads.internal.util.client.zzo.zzh(string19);
                                                        } else {
                                                            StringBuilder sb112 = new StringBuilder(String.valueOf(str).length() + 25);
                                                            sb112.append("Preload failed for URL \"");
                                                            sb112.append(str);
                                                            sb112.append("\"");
                                                            String string110 = sb112.toString();
                                                            int i117 = com.google.android.gms.ads.internal.util.zze.zza;
                                                            com.google.android.gms.ads.internal.util.client.zzo.zzj(string110, e);
                                                        }
                                                        if (file5.exists()) {
                                                            com.google.android.gms.ads.internal.util.client.zzo.zzi("Could not delete partial cache file at ".concat(String.valueOf(file5.getAbsolutePath())));
                                                        }
                                                        zzq(str, file5.getAbsolutePath(), str4, string);
                                                        zze.remove(strConcat);
                                                        return false;
                                                    }
                                                } else {
                                                    i3 = i21;
                                                    str6 = strConcat;
                                                }
                                                str12 = str12;
                                                channel = channel;
                                                iIntValue = iIntValue;
                                                readableByteChannelNewChannel = readableByteChannelNewChannel;
                                                i19 = i3;
                                                zzbuVar = zzbuVar;
                                                byteBufferAllocate = byteBufferAllocate;
                                                strConcat = str6;
                                                contentLength = contentLength;
                                            } catch (IOException e7) {
                                                e = e7;
                                                str6 = strConcat;
                                                strConcat = str6;
                                                obj = str2;
                                                string = null;
                                                str4 = obj;
                                                if (e instanceof RuntimeException) {
                                                    com.google.android.gms.ads.internal.zzt.zzh().zzg(e, "VideoStreamFullFileCache.preload");
                                                }
                                                fileOutputStream.close();
                                                if (this.zzh) {
                                                    StringBuilder sb113 = new StringBuilder(String.valueOf(str).length() + 26);
                                                    sb113.append("Preload aborted for URL \"");
                                                    sb113.append(str);
                                                    sb113.append("\"");
                                                    String string111 = sb113.toString();
                                                    int i118 = com.google.android.gms.ads.internal.util.zze.zza;
                                                    com.google.android.gms.ads.internal.util.client.zzo.zzh(string111);
                                                } else {
                                                    StringBuilder sb114 = new StringBuilder(String.valueOf(str).length() + 25);
                                                    sb114.append("Preload failed for URL \"");
                                                    sb114.append(str);
                                                    sb114.append("\"");
                                                    String string112 = sb114.toString();
                                                    int i119 = com.google.android.gms.ads.internal.util.zze.zza;
                                                    com.google.android.gms.ads.internal.util.client.zzo.zzj(string112, e);
                                                }
                                                if (file5.exists()) {
                                                    com.google.android.gms.ads.internal.util.client.zzo.zzi("Could not delete partial cache file at ".concat(String.valueOf(file5.getAbsolutePath())));
                                                }
                                                zzq(str, file5.getAbsolutePath(), str4, string);
                                                zze.remove(strConcat);
                                                return false;
                                            } catch (RuntimeException e8) {
                                                e = e8;
                                                str6 = strConcat;
                                                strConcat = str6;
                                                obj = str2;
                                                string = null;
                                                str4 = obj;
                                                if (e instanceof RuntimeException) {
                                                    com.google.android.gms.ads.internal.zzt.zzh().zzg(e, "VideoStreamFullFileCache.preload");
                                                }
                                                fileOutputStream.close();
                                                if (this.zzh) {
                                                    StringBuilder sb115 = new StringBuilder(String.valueOf(str).length() + 26);
                                                    sb115.append("Preload aborted for URL \"");
                                                    sb115.append(str);
                                                    sb115.append("\"");
                                                    String string113 = sb115.toString();
                                                    int i1110 = com.google.android.gms.ads.internal.util.zze.zza;
                                                    com.google.android.gms.ads.internal.util.client.zzo.zzh(string113);
                                                } else {
                                                    StringBuilder sb116 = new StringBuilder(String.valueOf(str).length() + 25);
                                                    sb116.append("Preload failed for URL \"");
                                                    sb116.append(str);
                                                    sb116.append("\"");
                                                    String string114 = sb116.toString();
                                                    int i1111 = com.google.android.gms.ads.internal.util.zze.zza;
                                                    com.google.android.gms.ads.internal.util.client.zzo.zzj(string114, e);
                                                }
                                                if (file5.exists()) {
                                                    com.google.android.gms.ads.internal.util.client.zzo.zzi("Could not delete partial cache file at ".concat(String.valueOf(file5.getAbsolutePath())));
                                                }
                                                zzq(str, file5.getAbsolutePath(), str4, string);
                                                zze.remove(strConcat);
                                                return false;
                                            }
                                        } catch (IOException | RuntimeException e9) {
                                            e = e9;
                                            strConcat = str6;
                                            obj = decimalFormat;
                                            string = null;
                                            str4 = obj;
                                            if (e instanceof RuntimeException) {
                                                com.google.android.gms.ads.internal.zzt.zzh().zzg(e, "VideoStreamFullFileCache.preload");
                                            }
                                            fileOutputStream.close();
                                            if (this.zzh) {
                                                StringBuilder sb117 = new StringBuilder(String.valueOf(str).length() + 26);
                                                sb117.append("Preload aborted for URL \"");
                                                sb117.append(str);
                                                sb117.append("\"");
                                                String string115 = sb117.toString();
                                                int i1112 = com.google.android.gms.ads.internal.util.zze.zza;
                                                com.google.android.gms.ads.internal.util.client.zzo.zzh(string115);
                                            } else {
                                                StringBuilder sb118 = new StringBuilder(String.valueOf(str).length() + 25);
                                                sb118.append("Preload failed for URL \"");
                                                sb118.append(str);
                                                sb118.append("\"");
                                                String string116 = sb118.toString();
                                                int i1113 = com.google.android.gms.ads.internal.util.zze.zza;
                                                com.google.android.gms.ads.internal.util.client.zzo.zzj(string116, e);
                                            }
                                            if (file5.exists()) {
                                                com.google.android.gms.ads.internal.util.client.zzo.zzi("Could not delete partial cache file at ".concat(String.valueOf(file5.getAbsolutePath())));
                                            }
                                            zzq(str, file5.getAbsolutePath(), str4, string);
                                            zze.remove(strConcat);
                                            return false;
                                        }
                                    } catch (IOException | RuntimeException e10) {
                                        e = e10;
                                        string = strConcat;
                                        fileOutputStream = fileOutputStream;
                                        strConcat = str6;
                                        str4 = decimalFormat;
                                        if (e instanceof RuntimeException) {
                                            com.google.android.gms.ads.internal.zzt.zzh().zzg(e, "VideoStreamFullFileCache.preload");
                                        }
                                        fileOutputStream.close();
                                        if (this.zzh) {
                                            StringBuilder sb119 = new StringBuilder(String.valueOf(str).length() + 26);
                                            sb119.append("Preload aborted for URL \"");
                                            sb119.append(str);
                                            sb119.append("\"");
                                            String string117 = sb119.toString();
                                            int i1114 = com.google.android.gms.ads.internal.util.zze.zza;
                                            com.google.android.gms.ads.internal.util.client.zzo.zzh(string117);
                                        } else {
                                            StringBuilder sb1110 = new StringBuilder(String.valueOf(str).length() + 25);
                                            sb1110.append("Preload failed for URL \"");
                                            sb1110.append(str);
                                            sb1110.append("\"");
                                            String string118 = sb1110.toString();
                                            int i1115 = com.google.android.gms.ads.internal.util.zze.zza;
                                            com.google.android.gms.ads.internal.util.client.zzo.zzj(string118, e);
                                        }
                                        if (file5.exists()) {
                                            com.google.android.gms.ads.internal.util.client.zzo.zzi("Could not delete partial cache file at ".concat(String.valueOf(file5.getAbsolutePath())));
                                        }
                                        zzq(str, file5.getAbsolutePath(), str4, string);
                                        zze.remove(strConcat);
                                        return false;
                                    }
                                }
                            } catch (IOException | RuntimeException e11) {
                                e = e11;
                                strConcat = strConcat;
                            }
                        } catch (IOException | RuntimeException e12) {
                            e = e12;
                            str3 = str2;
                            string = null;
                            str5 = str3;
                            fileOutputStream = null;
                            str4 = str5;
                            if (e instanceof RuntimeException) {
                                com.google.android.gms.ads.internal.zzt.zzh().zzg(e, "VideoStreamFullFileCache.preload");
                            }
                            fileOutputStream.close();
                            if (this.zzh) {
                                StringBuilder sb1111 = new StringBuilder(String.valueOf(str).length() + 26);
                                sb1111.append("Preload aborted for URL \"");
                                sb1111.append(str);
                                sb1111.append("\"");
                                String string119 = sb1111.toString();
                                int i1116 = com.google.android.gms.ads.internal.util.zze.zza;
                                com.google.android.gms.ads.internal.util.client.zzo.zzh(string119);
                            } else {
                                StringBuilder sb1112 = new StringBuilder(String.valueOf(str).length() + 25);
                                sb1112.append("Preload failed for URL \"");
                                sb1112.append(str);
                                sb1112.append("\"");
                                String string1110 = sb1112.toString();
                                int i1117 = com.google.android.gms.ads.internal.util.zze.zza;
                                com.google.android.gms.ads.internal.util.client.zzo.zzj(string1110, e);
                            }
                            if (file5.exists()) {
                                com.google.android.gms.ads.internal.util.client.zzo.zzi("Could not delete partial cache file at ".concat(String.valueOf(file5.getAbsolutePath())));
                            }
                            zzq(str, file5.getAbsolutePath(), str4, string);
                            zze.remove(strConcat);
                            return false;
                        }
                    } catch (IOException | RuntimeException e13) {
                        e = e13;
                        str2 = "error";
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchr
    public final void zzl() {
        this.zzh = true;
    }
}
