package cn.jiguang.t;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.ar.j;
import cn.jiguang.ar.m;
import cn.jiguang.internal.ActionManager;
import java.io.File;
import java.io.FileFilter;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class e {
    private static String a;
    private static String b;
    private static ConcurrentHashMap<File, Boolean> c = new ConcurrentHashMap<>();
    private static final AtomicBoolean d = new AtomicBoolean(false);
    private static volatile boolean e = false;

    private static int a(Context context, File file) {
        if (cn.jiguang.d.a.f(context) <= 0) {
            cn.jiguang.r.f.c("ReportHistory", "can't get uid, skip upload history");
            return -2;
        }
        File[] fileArrA = j.a(file, j.a.a);
        if (fileArrA != null && fileArrA.length != 0) {
            LinkedList<File> linkedList = new LinkedList();
            for (File file2 : fileArrA) {
                if (!Boolean.TRUE.equals(c.get(file2))) {
                    linkedList.add(file2);
                }
            }
            if (linkedList.isEmpty()) {
                return 0;
            }
            cn.jiguang.r.f.c("ReportHistory", "process space=" + e(file) + " history[" + linkedList.size() + "]");
            Collections.sort(linkedList, new Comparator<File>() { // from class: cn.jiguang.t.e.4
                @Override // java.util.Comparator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public int compare(File file3, File file4) {
                    long jLastModified = file3.lastModified() - file4.lastModified();
                    if (jLastModified < 0) {
                        return 1;
                    }
                    return jLastModified == 0 ? 0 : -1;
                }
            });
            for (File file3 : linkedList) {
                try {
                    JSONObject jSONObjectA = d.a(file3);
                    if (jSONObjectA == null) {
                        j.b(file3);
                    } else {
                        b(file3);
                        Set<String> setA = g.a(jSONObjectA);
                        cn.jiguang.r.f.c("ReportHistory", "report history types=" + setA);
                        int iA = g.a(context, setA, jSONObjectA, file3, null);
                        if (iA != 0 && iA != 1) {
                            return iA;
                        }
                    }
                } catch (Throwable th) {
                    cn.jiguang.r.f.i("ReportHistory", "upload e:" + th);
                }
            }
        }
        return 0;
    }

    public static void b(final Context context) {
        String str;
        cn.jiguang.aq.b bVar;
        if (!d.compareAndSet(false, true)) {
            cn.jiguang.r.f.c("ReportHistory", "isRunning, no need report");
            return;
        }
        a(false);
        try {
            String str2 = "ReportHistory#submitReportAll";
            if (TextUtils.isEmpty(cn.jiguang.q.d.c(context)) || !context.getPackageName().equals(cn.jiguang.ar.a.a(context))) {
                str = "NORMAL_TASK";
                bVar = new cn.jiguang.aq.b(str2) { // from class: cn.jiguang.t.e.3
                    @Override // cn.jiguang.aq.b
                    public void a() {
                        e.f(context);
                    }
                };
            } else {
                str = "MAJOR_TASK";
                bVar = new cn.jiguang.aq.b(str2) { // from class: cn.jiguang.t.e.2
                    @Override // cn.jiguang.aq.b
                    public void a() {
                        e.f(context);
                    }
                };
            }
            cn.jiguang.aq.d.a(str, bVar);
        } catch (Throwable th) {
            d.set(false);
            cn.jiguang.r.f.i("ReportHistory", "submit history report failed: " + th.getMessage());
        }
    }

    private static int c(Context context, File file) {
        cn.jiguang.r.f.c("ReportHistory", "upload space=" + e(file));
        b(context, file);
        d(file);
        int iA = a(context, file);
        c(file);
        return iA;
    }

    private static synchronized String d(Context context) {
        String str;
        String strReplaceFirst;
        if (!TextUtils.isEmpty(b)) {
            return b;
        }
        if (a == null) {
            String strA = cn.jiguang.ar.a.a(context);
            if (!TextUtils.isEmpty(strA)) {
                if (strA.equals(context.getPackageName())) {
                    strReplaceFirst = "";
                } else {
                    strReplaceFirst = strA.replaceFirst(context.getPackageName() + ":", "_");
                }
                a = strReplaceFirst;
            }
        }
        if (a != null) {
            str = "jpush_stat_history" + a;
        } else {
            str = "jpush_stat_history";
        }
        File fileC = j.c(str);
        if (fileC != null) {
            String absolutePath = fileC.getAbsolutePath();
            b = absolutePath;
            return absolutePath;
        }
        return "jpush_stat_history" + a;
    }

    private static String e(Context context) {
        String strE = cn.jiguang.d.a.e(context);
        if (TextUtils.isEmpty(strE)) {
            strE = "0";
        }
        return d(context) + File.separator + strE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(Context context) {
        String str;
        try {
            if (!cn.jiguang.e.j.a(context)) {
                File[] fileArrA = j.a(e(context), j.a.b);
                if (fileArrA != null) {
                    int length = fileArrA.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            File file = fileArrA[i2];
                            if (b()) {
                                str = "history, report is Tcp and http Fail";
                                break;
                            }
                            int iC = c(context, file);
                            if (iC == 0 || iC == 1) {
                                i2++;
                            }
                            d.set(false);
                        }
                    }
                } else {
                    cn.jiguang.r.f.c("ReportHistory", "no history, no report");
                }
                return;
            }
            str = "push unregistered, skip history report";
            cn.jiguang.r.f.c("ReportHistory", str);
            d.set(false);
        } catch (Throwable th) {
            try {
                cn.jiguang.r.f.l("ReportHistory", "run upload exception=" + th);
            } finally {
                d.set(false);
            }
        }
    }

    public static File a(Context context, String str) {
        return new File(e(context) + str + File.separator + UUID.randomUUID().toString());
    }

    private static void b(Context context, File file) {
        File[] fileArrA;
        try {
            JSONObject jSONObjectA = g.a(context);
            if (!m.c(jSONObjectA) && (fileArrA = j.a(new File(file, "nowrap"), j.a.a)) != null && fileArrA.length != 0) {
                cn.jiguang.r.f.c("ReportHistory", "process space=" + e(file) + " nowrap[" + fileArrA.length + "]");
                File file2 = new File(file, "tmp");
                d dVarA = d.a(fileArrA[0], jSONObjectA);
                for (int i2 = 1; i2 < fileArrA.length; i2++) {
                    d dVarA2 = d.a(fileArrA[i2], jSONObjectA);
                    if (dVarA2 != null && (dVarA == null || !dVarA.a(dVarA2, file2))) {
                        dVarA = dVarA2;
                    }
                }
                if (dVarA != null) {
                    dVarA.a((d) null, file2);
                }
            }
        } catch (Throwable th) {
            cn.jiguang.r.f.i("ReportHistory", "processNowrap e:" + th);
        }
    }

    private static Set<String> c() {
        HashSet hashSet = new HashSet();
        hashSet.add("uid");
        hashSet.add("app_key");
        hashSet.add("sdk_ver");
        hashSet.add("channel");
        hashSet.add("app_version");
        JSONObject jSONObject = new JSONObject();
        ActionManager.getInstance().wrapSdkVersionInfo(jSONObject);
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            hashSet.add(itKeys.next());
        }
        return hashSet;
    }

    private static void d(File file) {
        try {
            File[] fileArrA = j.a(new File(file, "tmp"), j.a.a);
            if (fileArrA != null && fileArrA.length != 0) {
                LinkedList linkedList = new LinkedList();
                for (File file2 : fileArrA) {
                    if (!Boolean.TRUE.equals(c.get(file2))) {
                        linkedList.add(file2);
                    }
                }
                if (linkedList.isEmpty()) {
                    return;
                }
                cn.jiguang.r.f.c("ReportHistory", "process space=" + e(file) + " tmp[" + linkedList.size() + "]");
                Set<String> setC = c();
                HashMap map = new HashMap();
                d dVarA = d.a(j.a(j.a(file, j.a.a)), setC);
                if (dVarA != null) {
                    map.put(String.valueOf(dVarA.b), dVarA);
                }
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    d dVarA2 = d.a((File) it.next(), setC);
                    if (dVarA2 != null) {
                        String strValueOf = String.valueOf(dVarA2.b);
                        d dVar = (d) map.get(strValueOf);
                        if (dVar == null || !dVar.a(dVarA2, file)) {
                            map.put(strValueOf, dVarA2);
                        }
                    }
                }
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    ((d) it2.next()).a((d) null, file);
                }
            }
        } catch (Throwable th) {
            cn.jiguang.r.f.i("ReportHistory", "processTmp e:" + th);
        }
    }

    private static String e(File file) {
        try {
            File parentFile = file.getParentFile();
            StringBuilder sb = new StringBuilder();
            sb.append(parentFile.getParentFile().getName());
            String str = File.separator;
            sb.append(str);
            sb.append(parentFile.getName());
            sb.append(str);
            sb.append(file.getName());
            return sb.toString();
        } catch (Throwable unused) {
            return file.getAbsolutePath();
        }
    }

    public static File a(Context context, String str, JSONObject jSONObject, boolean z) {
        File fileA = a(context, str);
        if (z) {
            b(fileA);
        }
        j.b(fileA, jSONObject.toString());
        return fileA;
    }

    private static void b(File file) {
        if (file != null) {
            c.put(file, Boolean.TRUE);
        }
    }

    public static FileFilter a() {
        return new FileFilter() { // from class: cn.jiguang.t.e.1
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                return (file.getName().length() == 24 || file.getName().equals("0")) ? false : true;
            }
        };
    }

    private static boolean b() {
        return e;
    }

    private static void c(File file) {
        int length = 0;
        File[] fileArrA = j.a(file, j.a.a);
        if (fileArrA == null || fileArrA.length <= 1) {
            return;
        }
        List<File> listAsList = Arrays.asList(fileArrA);
        Collections.sort(listAsList, new Comparator<File>() { // from class: cn.jiguang.t.e.5
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(File file2, File file3) {
                long jLastModified = file2.lastModified() - file3.lastModified();
                if (jLastModified < 0) {
                    return 1;
                }
                return jLastModified == 0 ? 0 : -1;
            }
        });
        for (File file2 : listAsList) {
            length = (int) (((long) length) + file2.length());
            if (length > 1048576) {
                j.b(file2);
            }
        }
        if (listAsList.size() < fileArrA.length) {
            cn.jiguang.r.f.c("ReportHistory", "trim space history=" + e(file) + "," + fileArrA.length + " to " + listAsList.size());
        }
    }

    public static void a(Context context) {
        j.a aVar = new j.a(false, true, "jpush_stat_history", 1);
        String strE = cn.jiguang.d.a.e(context);
        File[] fileArrA = j.a(context.getFilesDir(), aVar, a());
        if (fileArrA != null) {
            for (File file : fileArrA) {
                try {
                    j.b(new File(file, "nowrap"));
                    StringBuilder sb = new StringBuilder();
                    sb.append(file.getParent());
                    String str = File.separator;
                    sb.append(str);
                    sb.append(strE);
                    sb.append(str);
                    sb.append(file.getName());
                    File file2 = new File(sb.toString());
                    if (!file2.getParentFile().exists()) {
                        file2.getParentFile().mkdirs();
                    }
                    file.renameTo(file2);
                } catch (Throwable th) {
                    cn.jiguang.r.f.c("updateByAppKey", "e=" + th);
                }
            }
        }
    }

    public static void a(Context context, String... strArr) {
        FileFilter[] fileFilterArr;
        if (strArr == null || strArr.length == 0) {
            fileFilterArr = new FileFilter[1];
        } else {
            fileFilterArr = new FileFilter[strArr.length + 1];
            int i2 = 0;
            while (i2 < strArr.length) {
                int i3 = i2 + 1;
                fileFilterArr[i3] = j.a.a(strArr[i2]);
                i2 = i3;
            }
        }
        fileFilterArr[0] = new j.a(false, true, "jpush_stat_history", 1);
        File[] fileArrA = j.a(context.getFilesDir(), fileFilterArr);
        if (fileArrA != null) {
            for (File file : fileArrA) {
                j.b(file);
            }
        }
    }

    public static void a(File file) {
        if (file != null) {
            c.remove(file);
        }
    }

    public static void a(boolean z) {
        e = z;
    }
}
