package cn.jiguang.r;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import cn.jiguang.ar.j;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class e {
    public static String a = "jpush_log";
    public static String b = "internal_debug_log.txt";
    private static final SimpleDateFormat c = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.ENGLISH);
    private static final Object d = new Object();

    public static void a() {
        try {
            Context contextA = cn.jiguang.ar.d.a(null);
            if (contextA != null && !d.c(contextA)) {
                f.c("Logger", "Skip clearing log files due to active references");
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(contextA.getFilesDir());
            String str = File.separator;
            sb.append(str);
            sb.append(a);
            sb.append(str);
            j.d(sb.toString());
        } catch (Throwable th) {
            f.i("Logger", "clearLogFiles error is " + th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(File file) {
        try {
            if (!file.exists() || file.length() <= 10485760) {
                return;
            }
            synchronized (d) {
                try {
                    if (file.exists() && file.length() > 10485760) {
                        j.b(file);
                        file.createNewFile();
                        f.c("Logger", "Log file exceeded max size, rotated");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e) {
            Log.w("Logger", "Failed to rotate log file: " + e.getMessage());
        }
    }

    private static void a(final String str) {
        try {
            cn.jiguang.aq.d.a("ONCE_TASK", new Runnable() { // from class: cn.jiguang.r.e.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        synchronized (e.d) {
                            try {
                                Context contextA = cn.jiguang.ar.d.a(null);
                                if (contextA == null) {
                                    return;
                                }
                                StringBuilder sb = new StringBuilder();
                                sb.append(contextA.getFilesDir());
                                String str2 = File.separator;
                                sb.append(str2);
                                sb.append(e.a);
                                sb.append(str2);
                                File file = new File(sb.toString() + e.b);
                                File parentFile = file.getParentFile();
                                if (!parentFile.exists()) {
                                    parentFile.mkdirs();
                                }
                                if (!file.exists()) {
                                    file.createNewFile();
                                    f.a("Logger", "create log file: " + file.getName());
                                }
                                e.b(file);
                                j.a(file, str + "\n");
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        f.i("Logger", "write logs to file error is " + th2.getMessage());
                    }
                }
            });
        } catch (Throwable th) {
            f.i("Logger", "saveLogs error is " + th.getMessage());
        }
    }

    public static void a(String str, String str2, String str3, String str4, Throwable th) {
        String str5 = (str3 == null || str3.trim().equals("")) ? "Logger" : str3;
        if (str4 == null) {
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            String str6 = c.format(new Date());
            String strA = cn.jiguang.ar.a.a(cn.jiguang.ar.d.a());
            int iMyPid = Process.myPid();
            long id = Thread.currentThread().getId();
            String[] strArrSplit = str4.split("\n");
            boolean z = true;
            int i2 = 0;
            while (i2 < strArrSplit.length) {
                String str7 = strArrSplit[i2];
                if (!z) {
                    sb.append("\n");
                }
                sb.append((CharSequence) str6);
                sb.append(" ");
                sb.append(iMyPid);
                sb.append("-");
                sb.append(id);
                sb.append(" ");
                sb.append(strA);
                sb.append(" ");
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                sb.append(" ");
                sb.append("[");
                sb.append(str5);
                sb.append("] ");
                sb.append(str7);
                i2++;
                strArrSplit = strArrSplit;
                z = false;
            }
            if (th != null) {
                StringWriter stringWriter = new StringWriter();
                PrintWriter printWriter = new PrintWriter(stringWriter);
                try {
                    th.printStackTrace(printWriter);
                    printWriter.close();
                    String string = stringWriter.toString();
                    sb.append("\n");
                    sb.append(string);
                } catch (Throwable th2) {
                    try {
                        printWriter.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            }
            if (TextUtils.isEmpty(sb)) {
                return;
            }
            a(sb.toString().trim());
        } catch (Throwable th4) {
            Log.w("Logger", "log2File call failed: " + th4.getMessage());
        }
    }
}
