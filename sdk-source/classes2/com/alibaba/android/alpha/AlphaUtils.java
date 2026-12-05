package com.alibaba.android.alpha;

import android.app.ActivityManager;
import android.content.Context;
import android.database.Cursor;
import android.os.Process;
import android.text.TextUtils;
import java.io.Closeable;
import java.io.FileInputStream;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class AlphaUtils {
    public static Comparator<Task> a = new Comparator<Task>() { // from class: com.alibaba.android.alpha.AlphaUtils.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Task task, Task task2) {
            return task.getExecutePriority() - task2.getExecutePriority();
        }
    };
    public static String b;

    public static String a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        if (context == null) {
            return null;
        }
        String str = b;
        if (str != null) {
            return str;
        }
        int iMyPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            return null;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo != null && runningAppProcessInfo.pid == iMyPid) {
                b = runningAppProcessInfo.processName;
                break;
            }
        }
        return b;
    }

    public static String b() throws Throwable {
        FileInputStream fileInputStream;
        int i2;
        byte[] bArr = new byte[1024];
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream("/proc/" + Process.myPid() + "/cmdline");
            try {
                try {
                    i2 = fileInputStream.read(bArr);
                    closeSafely(fileInputStream);
                } catch (Exception e) {
                    e = e;
                    AlphaLog.w(e);
                    closeSafely(fileInputStream);
                    i2 = 0;
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream2 = fileInputStream;
                closeSafely(fileInputStream2);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            closeSafely(fileInputStream2);
            throw th;
        }
        if (i2 > 0) {
            return new String(bArr, 0, i2).trim();
        }
        return null;
    }

    public static boolean closeSafely(Closeable closeable) {
        if (closeable == null) {
            return false;
        }
        try {
            closeable.close();
            return true;
        } catch (Exception e) {
            AlphaLog.w(e);
            return false;
        }
    }

    public static String getCurrProcessName(Context context) throws Throwable {
        String strB = b();
        return (!TextUtils.isEmpty(strB) || context == null) ? strB : a(context);
    }

    public static boolean isInMainProcess(Context context) {
        String packageName = context.getPackageName();
        return packageName != null && packageName.equalsIgnoreCase(getCurrProcessName(context));
    }

    public static boolean isMatchMode(Context context, int i2) {
        if (i2 == 3) {
            return true;
        }
        if (isInMainProcess(context) && i2 == 1) {
            return true;
        }
        return !isInMainProcess(context) && i2 == 2;
    }

    public static boolean isMatchProcess(Context context, String str) {
        return TextUtils.equals(str, getCurrProcessName(context));
    }

    public static void sort(List<Task> list) {
        if (list.size() <= 1) {
            return;
        }
        Collections.sort(list, a);
    }

    public static boolean closeSafely(Cursor cursor) {
        if (cursor == null) {
            return false;
        }
        try {
            cursor.close();
            return true;
        } catch (Exception e) {
            AlphaLog.w(e);
            return false;
        }
    }
}
