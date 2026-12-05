package cn.jiguang.r;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Base64;
import androidx.media3.exoplayer.upstream.CmcdData;
import cn.jiguang.ar.j;
import cn.jiguang.ar.k;
import cn.jiguang.ar.u;
import cn.jiguang.ar.w;
import cn.jiguang.e.g;
import cn.jiguang.e.l;
import cn.jiguang.e.m;
import cn.jiguang.net.HttpRequest;
import cn.jiguang.net.HttpResponse;
import cn.jiguang.net.HttpUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.applovin.sdk.AppLovinEventTypes;
import com.azure.core.http.ContentType;
import com.azure.core.util.AuthorizationChallengeHandler;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedList;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b {
    public static String a;
    private static final String b;
    private static final String c;
    private static LinkedList<String> d;

    static {
        String strB = k.b(new byte[]{121, 68, 84, 105, 123, 44, 62, 31, 67, 124, 59, 115, 38, 5, 68, 44, 38, 124, 97, 69, 83, 113, 38, 117, 127, 31, 87, 112, 39, 122, 124, 95, 80, 106});
        b = strB;
        String strB2 = k.b(new byte[]{126, 101, 68, 80, 106, 50, 57, 62, 83, 69, 42, 109, 33, 36, 84, 21, 52, 97, 102, 103, 6, 14, 115, 120, 99, 98, 88, 14, 122, 102, 57, 102, 89, 15, 117, 101, 121, 97, 67});
        c = strB2;
        a = "";
        LinkedList<String> linkedList = new LinkedList<>();
        d = linkedList;
        linkedList.clear();
        d.add(strB);
        d.add(strB2);
    }

    private static long a(String str) {
        if (str != null) {
            try {
                if (str.length() > 23) {
                    Date date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.ENGLISH).parse(str.substring(0, 23));
                    if (date != null) {
                        return date.getTime();
                    }
                    return 0L;
                }
            } catch (Throwable th) {
                f.i("LogFileHelper", "Error parsing timestamp from log: " + th.getMessage());
            }
        }
        return 0L;
    }

    public static void b(final Context context) {
        if (context == null) {
            return;
        }
        int iIntValue = ((Integer) l.a(context, g.aP())).intValue();
        int iE = m.e(context);
        boolean zD = m.d(context);
        int iMax = Math.max(iIntValue, 10);
        f.c("LogFileHelper", "startUpload delay is " + iMax + ", uploadLog is " + zD + ", serverUploadState is " + iE);
        if (iE == 0) {
            f.c("LogFileHelper", "serverUploadState is 0, not uploadLog");
        } else if (iE < 2 || zD) {
            cn.jiguang.aq.d.a("DELAY_TASK", new cn.jiguang.aq.b() { // from class: cn.jiguang.r.b.2
                @Override // cn.jiguang.aq.b
                public void a() {
                    String str;
                    try {
                        long jF = cn.jiguang.d.a.f(context);
                        if (jF == 0) {
                            return;
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append(context.getFilesDir());
                        String str2 = File.separator;
                        sb.append(str2);
                        sb.append(e.a);
                        sb.append(str2);
                        String string = sb.toString();
                        File file = new File(string + e.b);
                        if (!file.getParentFile().exists()) {
                            f.c("LogFileHelper", "there is no log file dir!");
                            return;
                        }
                        if (file.exists() && file.length() != 0) {
                            String strI = cn.jiguang.ar.a.i(context);
                            String str3 = "android-" + strI + "-" + jF + ".aes";
                            File file2 = new File(string + str3);
                            if (file2.exists()) {
                                file2.delete();
                                file2.createNewFile();
                                str = " repeat Create aesFile : " + file2.getName();
                            } else {
                                file2.createNewFile();
                                str = "Create aesFile : " + file2.getName();
                            }
                            f.a("LogFileHelper", str);
                            cn.jiguang.s.a.a(cn.jiguang.q.a.a(context), file, file2);
                            if (file2.length() == 0) {
                                f.c("LogFileHelper", "aesFile encrypt fail");
                                file2.delete();
                                return;
                            }
                            String strA = b.a(context, str3);
                            if (TextUtils.isEmpty(strA)) {
                                f.c("LogFileHelper", "getUploadToken url is empty");
                                file2.delete();
                                return;
                            }
                            boolean zA = cn.jiguang.s.b.a(context, strA, file2);
                            if (zA) {
                                if (d.c(context)) {
                                    file.delete();
                                }
                                b.a(context, zA, strI, "");
                            }
                            file2.delete();
                            return;
                        }
                        f.c("LogFileHelper", "there is no log file to upload!");
                    } catch (Throwable th) {
                        f.i("LogFileHelper", "startUpload error is " + th.getMessage());
                    }
                }
            }, iMax * 1000);
        } else {
            f.c("LogFileHelper", "serverUploadState is 2 and local_upload is false, not uploadLog");
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c7  */
    public static String a(Context context, long j2) {
        long j3;
        Throwable th;
        StringBuilder sb = new StringBuilder();
        sb.append(context.getFilesDir());
        String str = File.separator;
        sb.append(str);
        sb.append(e.a);
        sb.append(str);
        String string = sb.toString();
        File file = new File(string);
        if (!file.exists() || !file.isDirectory()) {
            f.i("LogFileHelper", "Log directory does not exist or is not a directory: " + string);
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        try {
            File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: cn.jiguang.r.b.3
                @Override // java.io.FilenameFilter
                public boolean accept(File file2, String str2) {
                    return str2.endsWith(".txt");
                }
            });
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: cn.jiguang.r.b.4
                    @Override // java.util.Comparator
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public int compare(File file2, File file3) {
                        return Long.compare(file2.lastModified(), file3.lastModified());
                    }
                });
                j3 = j2;
                for (File file2 : fileArrListFiles) {
                    try {
                        try {
                            BufferedReader bufferedReader = new BufferedReader(new FileReader(file2));
                            while (true) {
                                try {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        break;
                                    }
                                    long jA = a(line);
                                    if (jA > j2) {
                                        sb2.append(line);
                                        sb2.append("\n");
                                    }
                                    j3 = jA;
                                } catch (Throwable th2) {
                                    try {
                                        bufferedReader.close();
                                    } catch (Throwable th3) {
                                        th2.addSuppressed(th3);
                                    }
                                    throw th2;
                                }
                            }
                            bufferedReader.close();
                        } catch (IOException e) {
                            f.i("LogFileHelper", "Error reading log file: " + e.getMessage());
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        f.i("LogFileHelper", "Error merging logs: " + th.getMessage());
                        j2 = j3;
                        if (!TextUtils.isEmpty(sb2)) {
                            m.a(context, j2);
                        }
                        return sb2.toString();
                    }
                }
                j2 = j3;
            }
        } catch (Throwable th5) {
            j3 = j2;
            th = th5;
        }
        if (!TextUtils.isEmpty(sb2)) {
            m.a(context, j2);
        }
        return sb2.toString();
    }

    public static String a(Context context, String str) {
        try {
            String strA = cn.jiguang.q.a.a(context);
            if (TextUtils.isEmpty(strA)) {
                f.i("LogFileHelper", "request upload token failed because can't get appKey");
                return "";
            }
            u.a(context, d);
            for (String str2 : d) {
                long jF = cn.jiguang.d.a.f(context);
                if (jF == 0) {
                    f.i("LogFileHelper", "request l config failed because can't get uid");
                    return null;
                }
                String strJ = cn.jiguang.d.a.j(context);
                if (TextUtils.isEmpty(strJ)) {
                    f.i("LogFileHelper", "request l config failed because need register first");
                    return null;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("appkey", strA);
                jSONObject.put("uid", jF);
                jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY);
                jSONObject.put("key", str);
                String upperCase = u.f(jF + u.f(strJ).toUpperCase()).toUpperCase();
                if (TextUtils.isEmpty(upperCase)) {
                    return null;
                }
                String strEncodeToString = Base64.encodeToString((jF + ":" + upperCase).getBytes(), 10);
                if (TextUtils.isEmpty(strEncodeToString)) {
                    return null;
                }
                f.c("LogFileHelper", "url:" + str2 + ", param json:" + jSONObject.toString());
                HttpRequest httpRequest = new HttpRequest(str2);
                httpRequest.setRequestProperty("Content-Type", ContentType.APPLICATION_JSON);
                httpRequest.setRequestProperty("Accept", ContentType.APPLICATION_JSON);
                httpRequest.setRequestProperty("X-Http-Platform", "android");
                httpRequest.setRequestProperty("X-Http-Appkey", strA);
                httpRequest.setRequestProperty(AuthorizationChallengeHandler.AUTHORIZATION, "Basic " + strEncodeToString);
                httpRequest.setRequestProperty("Charset", "UTF-8");
                httpRequest.setBody(jSONObject.toString());
                HttpResponse httpResponseHttpPost = HttpUtils.httpPost(context, httpRequest);
                int responseCode = httpResponseHttpPost.getResponseCode();
                f.c("LogFileHelper", "responseCode:" + responseCode);
                if (200 == responseCode) {
                    String responseBody = httpResponseHttpPost.getResponseBody();
                    if (TextUtils.isEmpty(responseBody)) {
                        continue;
                    } else {
                        f.c("LogFileHelper", "request upload token success, body len:" + responseBody.length());
                        JSONObject jSONObject2 = new JSONObject(responseBody);
                        if (jSONObject2.optInt(JThirdPlatFormInterface.KEY_CODE) == 2000) {
                            return jSONObject2.optJSONObject("data") != null ? jSONObject2.optJSONObject("data").optString("uploadPreSignedURL") : "";
                        }
                        f.i("LogFileHelper", "start to open log ");
                        a(context, false, "", jSONObject2.optString(AppLovinEventTypes.USER_VIEWED_CONTENT));
                    }
                }
            }
            return "";
        } catch (Throwable th) {
            f.i("LogFileHelper", "getUploadToken error is " + th.getMessage());
        }
    }

    public static void a(final Context context) {
        if (context == null) {
            return;
        }
        int iIntValue = ((Integer) l.a(context, g.aP())).intValue();
        if (iIntValue <= 10) {
            iIntValue = 10;
        }
        cn.jiguang.aq.d.a("DELAY_TASK", new cn.jiguang.aq.b() { // from class: cn.jiguang.r.b.1
            @Override // cn.jiguang.aq.b
            public void a() {
                try {
                    long jF = cn.jiguang.d.a.f(context);
                    if (jF == 0) {
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(context.getFilesDir());
                    String str = File.separator;
                    sb.append(str);
                    sb.append("nes");
                    String string = sb.toString();
                    String str2 = "android-" + cn.jiguang.ar.a.i(context) + "-" + jF + ".zip";
                    String str3 = context.getFilesDir() + str + str2;
                    w.a(string, str3);
                    File file = new File(str3);
                    if (!file.getParentFile().exists()) {
                        f.c("LogFileHelper", "there is no log file dir!");
                        return;
                    }
                    if (file.exists() && file.length() != 0) {
                        String strA = b.a(context, str2);
                        if (TextUtils.isEmpty(strA)) {
                            f.c("LogFileHelper", "getUploadToken url is empty");
                            file.delete();
                            return;
                        } else {
                            if (cn.jiguang.s.b.a(context, strA, file)) {
                                j.b(new File(string));
                            }
                            file.delete();
                            return;
                        }
                    }
                    f.c("LogFileHelper", "there is no log file to upload!");
                } catch (Throwable th) {
                    f.i("LogFileHelper", "startUpload error is " + th.getMessage());
                }
            }
        }, iIntValue * 1000);
    }

    public static void a(Context context, boolean z, String str, String str2) {
        if (((Boolean) l.a(context, g.az())).booleanValue()) {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("com.jiguang.openlog");
            launchIntentForPackage.putExtra("uid", cn.jiguang.d.a.f(context));
            launchIntentForPackage.putExtra("appKey", cn.jiguang.q.a.a(context));
            launchIntentForPackage.putExtra("appName", str);
            launchIntentForPackage.putExtra(AppLovinEventTypes.USER_VIEWED_CONTENT, str2);
            launchIntentForPackage.putExtra("result", z);
            context.startActivity(launchIntentForPackage);
        }
    }
}
