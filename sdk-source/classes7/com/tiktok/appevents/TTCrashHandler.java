package com.tiktok.appevents;

import androidx.annotation.NonNull;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.util.HttpRequestUtil;
import com.tiktok.util.TTLogger;
import com.tiktok.util.TTUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class TTCrashHandler {
    public static final TTLogger a = new TTLogger(TTCrashHandler.class.getCanonicalName(), TikTokBusinessSdk.getLogLevel());
    public static TTCrashReport b = new TTCrashReport();

    public static class TTCrashReport implements Serializable {
        List<Monitor> reports = new ArrayList();

        public static class Monitor implements Serializable {
            public int attempt;
            public final String monitor;
            public long ts;

            public Monitor(String str, long j, int i) {
                this.monitor = str;
                this.ts = j;
                this.attempt = i;
            }
        }

        public void a(String str, long j, int i) {
            if (i < 2) {
                this.reports.add(new Monitor(str, j, i));
            }
        }
    }

    public static String a(Throwable th) {
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            sb.append(stackTraceElement.toString());
            sb.append("\n");
        }
        return sb.toString();
    }

    public static void b(Throwable th, int i) {
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObjectL = TTRequestBuilder.l();
            try {
                jSONObjectL.put("monitor", TTUtil.getMonitorException(th, null, i));
                b.a(jSONObjectL.toString(), System.currentTimeMillis(), 0);
                e(b);
                b = new TTCrashReport();
            } catch (Exception unused) {
                jSONObject = jSONObjectL;
                if (jSONObject != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(jSONObject);
                    JSONObject jSONObjectH = TTRequestBuilder.h();
                    try {
                        jSONObjectH.put("batch", new JSONArray((Collection) arrayList));
                    } catch (Exception unused2) {
                    }
                    TTRequest.g(jSONObjectH);
                }
            }
        } catch (Exception unused3) {
        }
    }

    public static TTCrashReport c() {
        TTCrashReport tTCrashReport = new TTCrashReport();
        try {
            FileInputStream fileInputStreamOpenFileInput = TikTokBusinessSdk.getApplicationContext().openFileInput("tt_crash_log");
            tTCrashReport = TTSafeReadObjectUtil.safeReadTTCrashHandler(fileInputStreamOpenFileInput);
            fileInputStreamOpenFileInput.close();
            return tTCrashReport;
        } catch (Exception unused) {
            return tTCrashReport;
        }
    }

    public static TTCrashReport d(@NonNull TTCrashReport tTCrashReport) {
        if (tTCrashReport.reports.size() == 0) {
            return tTCrashReport;
        }
        TTCrashReport tTCrashReport2 = new TTCrashReport();
        int i = 0;
        while (i < tTCrashReport.reports.size()) {
            int i2 = i + 5;
            List<TTCrashReport.Monitor> listSubList = tTCrashReport.reports.subList(i, i2 > tTCrashReport.reports.size() ? tTCrashReport.reports.size() : i2);
            ArrayList arrayList = new ArrayList();
            Iterator<TTCrashReport.Monitor> it = listSubList.iterator();
            while (it.hasNext()) {
                try {
                    arrayList.add(new JSONObject(it.next().monitor));
                } catch (Exception unused) {
                }
            }
            JSONObject jSONObjectH = TTRequestBuilder.h();
            try {
                jSONObjectH.put("batch", new JSONArray((Collection) arrayList));
            } catch (Exception unused2) {
            }
            if (HttpRequestUtil.getCodeFromApi(TTRequest.g(jSONObjectH)) != 0) {
                for (TTCrashReport.Monitor monitor : listSubList) {
                    tTCrashReport2.a(monitor.monitor, System.currentTimeMillis(), monitor.attempt + 1);
                }
            }
            i = i2;
        }
        return tTCrashReport2;
    }

    public static void e(TTCrashReport tTCrashReport) {
        try {
            FileOutputStream fileOutputStreamOpenFileOutput = TikTokBusinessSdk.getApplicationContext().openFileOutput("tt_crash_log", 0);
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStreamOpenFileOutput);
            objectOutputStream.writeObject(tTCrashReport);
            objectOutputStream.close();
            fileOutputStreamOpenFileOutput.close();
        } catch (Throwable unused) {
            d(tTCrashReport);
        }
    }

    public static void handleCrash(String str, Throwable th, int i) {
        a.error(th, "Error caused by sdk at " + str + "\n" + th.getMessage() + "\n" + a(th), new Object[0]);
        b(th, i);
    }

    public static void initCrashReporter() {
        TTCrashReport tTCrashReportC = c();
        if (tTCrashReportC != null) {
            b.reports.addAll(tTCrashReportC.reports);
            try {
                File file = new File(TikTokBusinessSdk.getApplicationContext().getFilesDir(), "tt_crash_log");
                if (file.exists()) {
                    file.delete();
                }
            } catch (Exception unused) {
            }
        }
        TTCrashReport tTCrashReportD = d(b);
        b = tTCrashReportD;
        e(tTCrashReportD);
        b = new TTCrashReport();
    }

    public static boolean isTTSDKRelatedException(Throwable th) {
        if (th == null) {
            return false;
        }
        Throwable th2 = null;
        while (th != null && th != th2) {
            if (isTTSDKRelatedException(th.getStackTrace())) {
                return true;
            }
            th2 = th;
            th = th.getCause();
        }
        return false;
    }

    public static void persistToFile() {
        Iterator<TTCrashReport.Monitor> it = b.reports.iterator();
        while (it.hasNext()) {
            a.info("persistToFile %s", it.next().monitor);
        }
        e(b);
        b = new TTCrashReport();
    }

    public static void retryLater(JSONObject jSONObject) {
        b.a(jSONObject.toString(), System.currentTimeMillis(), 0);
    }

    public static boolean isTTSDKRelatedException(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr == null) {
            return false;
        }
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            if (stackTraceElement.getClassName().startsWith("com.tiktok")) {
                return true;
            }
        }
        return false;
    }
}
