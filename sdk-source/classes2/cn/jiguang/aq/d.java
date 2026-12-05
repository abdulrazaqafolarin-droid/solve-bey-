package cn.jiguang.aq;

import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import cn.jiguang.q.h;
import cn.jiguang.q.i;
import cn.jiguang.r.f;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class d {
    private static final HashMap<String, ExecutorService> a = new HashMap<>();
    private static final HashMap<String, String> b;

    static {
        HashMap<String, String> map = new HashMap<>();
        b = map;
        map.put("SDK_INIT", "ic");
        map.put("SDK_SERVICE_INIT", "mn");
        map.put("TCP_CONN_TASK", "tc");
        map.put("TCP_REPORT_TASK", "tr");
        map.put("UPLOAD_REPORT", "rp");
        map.put("ONCE_TASK", "oc");
        map.put("GET_ON_EVENT_TASK", "gt");
        map.put("SCHEDULE_TASK", "sc");
        map.put("MAJOR_TASK", "mj");
        map.put("NORMAL_TASK", "nr");
        map.put("FUTURE_TASK", "fr");
        map.put("DELAY_TASK", CmcdConfiguration.KEY_DEADLINE);
        map.put("AIDL_TASK", "al");
        map.put("DYNAMIC_LOAD_TASK", "dlo");
        map.put("IPC_ACTION_TASK", "ca");
        map.put("MAIN_IPC_ACTION_TASK", "m_ca");
    }

    public static void a(String str) {
        try {
            a(c(str));
        } catch (Throwable th) {
            f.l("SDKWorker_XExecutor", "shutdown executor " + str + "error: " + th);
        }
    }

    public static boolean b(String str) {
        try {
            ExecutorService executorServiceC = c(str);
            return (executorServiceC == null || executorServiceC.isShutdown() || executorServiceC.isTerminated()) ? false : true;
        } catch (Throwable th) {
            f.l("SDKWorker_XExecutor", "check executor " + str + " isAlive error: " + th);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0045  */
    /* JADX WARN: Code duplicated, block: B:22:0x0047 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:12:0x0028, B:14:0x0030, B:85:0x020b, B:19:0x003a, B:20:0x0042, B:71:0x00f7, B:72:0x00fa, B:84:0x01fd, B:74:0x0115, B:75:0x011f, B:76:0x013c, B:77:0x0157, B:78:0x015b, B:79:0x0174, B:80:0x0190, B:81:0x01a9, B:82:0x01c6, B:83:0x01e0, B:22:0x0047, B:25:0x0053, B:28:0x005f, B:31:0x006b, B:34:0x0076, B:37:0x0081, B:40:0x008c, B:43:0x0098, B:46:0x00a2, B:49:0x00ac, B:52:0x00b7, B:55:0x00c1, B:58:0x00cb, B:61:0x00d6, B:64:0x00e1, B:67:0x00ec), top: B:90:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x004f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0053 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:12:0x0028, B:14:0x0030, B:85:0x020b, B:19:0x003a, B:20:0x0042, B:71:0x00f7, B:72:0x00fa, B:84:0x01fd, B:74:0x0115, B:75:0x011f, B:76:0x013c, B:77:0x0157, B:78:0x015b, B:79:0x0174, B:80:0x0190, B:81:0x01a9, B:82:0x01c6, B:83:0x01e0, B:22:0x0047, B:25:0x0053, B:28:0x005f, B:31:0x006b, B:34:0x0076, B:37:0x0081, B:40:0x008c, B:43:0x0098, B:46:0x00a2, B:49:0x00ac, B:52:0x00b7, B:55:0x00c1, B:58:0x00cb, B:61:0x00d6, B:64:0x00e1, B:67:0x00ec), top: B:90:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:28:0x005f A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:12:0x0028, B:14:0x0030, B:85:0x020b, B:19:0x003a, B:20:0x0042, B:71:0x00f7, B:72:0x00fa, B:84:0x01fd, B:74:0x0115, B:75:0x011f, B:76:0x013c, B:77:0x0157, B:78:0x015b, B:79:0x0174, B:80:0x0190, B:81:0x01a9, B:82:0x01c6, B:83:0x01e0, B:22:0x0047, B:25:0x0053, B:28:0x005f, B:31:0x006b, B:34:0x0076, B:37:0x0081, B:40:0x008c, B:43:0x0098, B:46:0x00a2, B:49:0x00ac, B:52:0x00b7, B:55:0x00c1, B:58:0x00cb, B:61:0x00d6, B:64:0x00e1, B:67:0x00ec), top: B:90:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0067  */
    /* JADX WARN: Code duplicated, block: B:31:0x006b A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:12:0x0028, B:14:0x0030, B:85:0x020b, B:19:0x003a, B:20:0x0042, B:71:0x00f7, B:72:0x00fa, B:84:0x01fd, B:74:0x0115, B:75:0x011f, B:76:0x013c, B:77:0x0157, B:78:0x015b, B:79:0x0174, B:80:0x0190, B:81:0x01a9, B:82:0x01c6, B:83:0x01e0, B:22:0x0047, B:25:0x0053, B:28:0x005f, B:31:0x006b, B:34:0x0076, B:37:0x0081, B:40:0x008c, B:43:0x0098, B:46:0x00a2, B:49:0x00ac, B:52:0x00b7, B:55:0x00c1, B:58:0x00cb, B:61:0x00d6, B:64:0x00e1, B:67:0x00ec), top: B:90:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:34:0x0076 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:12:0x0028, B:14:0x0030, B:85:0x020b, B:19:0x003a, B:20:0x0042, B:71:0x00f7, B:72:0x00fa, B:84:0x01fd, B:74:0x0115, B:75:0x011f, B:76:0x013c, B:77:0x0157, B:78:0x015b, B:79:0x0174, B:80:0x0190, B:81:0x01a9, B:82:0x01c6, B:83:0x01e0, B:22:0x0047, B:25:0x0053, B:28:0x005f, B:31:0x006b, B:34:0x0076, B:37:0x0081, B:40:0x008c, B:43:0x0098, B:46:0x00a2, B:49:0x00ac, B:52:0x00b7, B:55:0x00c1, B:58:0x00cb, B:61:0x00d6, B:64:0x00e1, B:67:0x00ec), top: B:90:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x007e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0081 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:12:0x0028, B:14:0x0030, B:85:0x020b, B:19:0x003a, B:20:0x0042, B:71:0x00f7, B:72:0x00fa, B:84:0x01fd, B:74:0x0115, B:75:0x011f, B:76:0x013c, B:77:0x0157, B:78:0x015b, B:79:0x0174, B:80:0x0190, B:81:0x01a9, B:82:0x01c6, B:83:0x01e0, B:22:0x0047, B:25:0x0053, B:28:0x005f, B:31:0x006b, B:34:0x0076, B:37:0x0081, B:40:0x008c, B:43:0x0098, B:46:0x00a2, B:49:0x00ac, B:52:0x00b7, B:55:0x00c1, B:58:0x00cb, B:61:0x00d6, B:64:0x00e1, B:67:0x00ec), top: B:90:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    /* JADX WARN: Code duplicated, block: B:40:0x008c A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:12:0x0028, B:14:0x0030, B:85:0x020b, B:19:0x003a, B:20:0x0042, B:71:0x00f7, B:72:0x00fa, B:84:0x01fd, B:74:0x0115, B:75:0x011f, B:76:0x013c, B:77:0x0157, B:78:0x015b, B:79:0x0174, B:80:0x0190, B:81:0x01a9, B:82:0x01c6, B:83:0x01e0, B:22:0x0047, B:25:0x0053, B:28:0x005f, B:31:0x006b, B:34:0x0076, B:37:0x0081, B:40:0x008c, B:43:0x0098, B:46:0x00a2, B:49:0x00ac, B:52:0x00b7, B:55:0x00c1, B:58:0x00cb, B:61:0x00d6, B:64:0x00e1, B:67:0x00ec), top: B:90:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0094  */
    /* JADX WARN: Code duplicated, block: B:43:0x0098 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:12:0x0028, B:14:0x0030, B:85:0x020b, B:19:0x003a, B:20:0x0042, B:71:0x00f7, B:72:0x00fa, B:84:0x01fd, B:74:0x0115, B:75:0x011f, B:76:0x013c, B:77:0x0157, B:78:0x015b, B:79:0x0174, B:80:0x0190, B:81:0x01a9, B:82:0x01c6, B:83:0x01e0, B:22:0x0047, B:25:0x0053, B:28:0x005f, B:31:0x006b, B:34:0x0076, B:37:0x0081, B:40:0x008c, B:43:0x0098, B:46:0x00a2, B:49:0x00ac, B:52:0x00b7, B:55:0x00c1, B:58:0x00cb, B:61:0x00d6, B:64:0x00e1, B:67:0x00ec), top: B:90:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a2 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:12:0x0028, B:14:0x0030, B:85:0x020b, B:19:0x003a, B:20:0x0042, B:71:0x00f7, B:72:0x00fa, B:84:0x01fd, B:74:0x0115, B:75:0x011f, B:76:0x013c, B:77:0x0157, B:78:0x015b, B:79:0x0174, B:80:0x0190, B:81:0x01a9, B:82:0x01c6, B:83:0x01e0, B:22:0x0047, B:25:0x0053, B:28:0x005f, B:31:0x006b, B:34:0x0076, B:37:0x0081, B:40:0x008c, B:43:0x0098, B:46:0x00a2, B:49:0x00ac, B:52:0x00b7, B:55:0x00c1, B:58:0x00cb, B:61:0x00d6, B:64:0x00e1, B:67:0x00ec), top: B:90:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ac A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:12:0x0028, B:14:0x0030, B:85:0x020b, B:19:0x003a, B:20:0x0042, B:71:0x00f7, B:72:0x00fa, B:84:0x01fd, B:74:0x0115, B:75:0x011f, B:76:0x013c, B:77:0x0157, B:78:0x015b, B:79:0x0174, B:80:0x0190, B:81:0x01a9, B:82:0x01c6, B:83:0x01e0, B:22:0x0047, B:25:0x0053, B:28:0x005f, B:31:0x006b, B:34:0x0076, B:37:0x0081, B:40:0x008c, B:43:0x0098, B:46:0x00a2, B:49:0x00ac, B:52:0x00b7, B:55:0x00c1, B:58:0x00cb, B:61:0x00d6, B:64:0x00e1, B:67:0x00ec), top: B:90:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b7 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:12:0x0028, B:14:0x0030, B:85:0x020b, B:19:0x003a, B:20:0x0042, B:71:0x00f7, B:72:0x00fa, B:84:0x01fd, B:74:0x0115, B:75:0x011f, B:76:0x013c, B:77:0x0157, B:78:0x015b, B:79:0x0174, B:80:0x0190, B:81:0x01a9, B:82:0x01c6, B:83:0x01e0, B:22:0x0047, B:25:0x0053, B:28:0x005f, B:31:0x006b, B:34:0x0076, B:37:0x0081, B:40:0x008c, B:43:0x0098, B:46:0x00a2, B:49:0x00ac, B:52:0x00b7, B:55:0x00c1, B:58:0x00cb, B:61:0x00d6, B:64:0x00e1, B:67:0x00ec), top: B:90:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c1 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:12:0x0028, B:14:0x0030, B:85:0x020b, B:19:0x003a, B:20:0x0042, B:71:0x00f7, B:72:0x00fa, B:84:0x01fd, B:74:0x0115, B:75:0x011f, B:76:0x013c, B:77:0x0157, B:78:0x015b, B:79:0x0174, B:80:0x0190, B:81:0x01a9, B:82:0x01c6, B:83:0x01e0, B:22:0x0047, B:25:0x0053, B:28:0x005f, B:31:0x006b, B:34:0x0076, B:37:0x0081, B:40:0x008c, B:43:0x0098, B:46:0x00a2, B:49:0x00ac, B:52:0x00b7, B:55:0x00c1, B:58:0x00cb, B:61:0x00d6, B:64:0x00e1, B:67:0x00ec), top: B:90:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cb A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:12:0x0028, B:14:0x0030, B:85:0x020b, B:19:0x003a, B:20:0x0042, B:71:0x00f7, B:72:0x00fa, B:84:0x01fd, B:74:0x0115, B:75:0x011f, B:76:0x013c, B:77:0x0157, B:78:0x015b, B:79:0x0174, B:80:0x0190, B:81:0x01a9, B:82:0x01c6, B:83:0x01e0, B:22:0x0047, B:25:0x0053, B:28:0x005f, B:31:0x006b, B:34:0x0076, B:37:0x0081, B:40:0x008c, B:43:0x0098, B:46:0x00a2, B:49:0x00ac, B:52:0x00b7, B:55:0x00c1, B:58:0x00cb, B:61:0x00d6, B:64:0x00e1, B:67:0x00ec), top: B:90:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d6 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:12:0x0028, B:14:0x0030, B:85:0x020b, B:19:0x003a, B:20:0x0042, B:71:0x00f7, B:72:0x00fa, B:84:0x01fd, B:74:0x0115, B:75:0x011f, B:76:0x013c, B:77:0x0157, B:78:0x015b, B:79:0x0174, B:80:0x0190, B:81:0x01a9, B:82:0x01c6, B:83:0x01e0, B:22:0x0047, B:25:0x0053, B:28:0x005f, B:31:0x006b, B:34:0x0076, B:37:0x0081, B:40:0x008c, B:43:0x0098, B:46:0x00a2, B:49:0x00ac, B:52:0x00b7, B:55:0x00c1, B:58:0x00cb, B:61:0x00d6, B:64:0x00e1, B:67:0x00ec), top: B:90:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00de  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e1 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:12:0x0028, B:14:0x0030, B:85:0x020b, B:19:0x003a, B:20:0x0042, B:71:0x00f7, B:72:0x00fa, B:84:0x01fd, B:74:0x0115, B:75:0x011f, B:76:0x013c, B:77:0x0157, B:78:0x015b, B:79:0x0174, B:80:0x0190, B:81:0x01a9, B:82:0x01c6, B:83:0x01e0, B:22:0x0047, B:25:0x0053, B:28:0x005f, B:31:0x006b, B:34:0x0076, B:37:0x0081, B:40:0x008c, B:43:0x0098, B:46:0x00a2, B:49:0x00ac, B:52:0x00b7, B:55:0x00c1, B:58:0x00cb, B:61:0x00d6, B:64:0x00e1, B:67:0x00ec), top: B:90:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ec A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:12:0x0028, B:14:0x0030, B:85:0x020b, B:19:0x003a, B:20:0x0042, B:71:0x00f7, B:72:0x00fa, B:84:0x01fd, B:74:0x0115, B:75:0x011f, B:76:0x013c, B:77:0x0157, B:78:0x015b, B:79:0x0174, B:80:0x0190, B:81:0x01a9, B:82:0x01c6, B:83:0x01e0, B:22:0x0047, B:25:0x0053, B:28:0x005f, B:31:0x006b, B:34:0x0076, B:37:0x0081, B:40:0x008c, B:43:0x0098, B:46:0x00a2, B:49:0x00ac, B:52:0x00b7, B:55:0x00c1, B:58:0x00cb, B:61:0x00d6, B:64:0x00e1, B:67:0x00ec), top: B:90:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00fa A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:12:0x0028, B:14:0x0030, B:85:0x020b, B:19:0x003a, B:20:0x0042, B:71:0x00f7, B:72:0x00fa, B:84:0x01fd, B:74:0x0115, B:75:0x011f, B:76:0x013c, B:77:0x0157, B:78:0x015b, B:79:0x0174, B:80:0x0190, B:81:0x01a9, B:82:0x01c6, B:83:0x01e0, B:22:0x0047, B:25:0x0053, B:28:0x005f, B:31:0x006b, B:34:0x0076, B:37:0x0081, B:40:0x008c, B:43:0x0098, B:46:0x00a2, B:49:0x00ac, B:52:0x00b7, B:55:0x00c1, B:58:0x00cb, B:61:0x00d6, B:64:0x00e1, B:67:0x00ec), top: B:90:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0115 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:12:0x0028, B:14:0x0030, B:85:0x020b, B:19:0x003a, B:20:0x0042, B:71:0x00f7, B:72:0x00fa, B:84:0x01fd, B:74:0x0115, B:75:0x011f, B:76:0x013c, B:77:0x0157, B:78:0x015b, B:79:0x0174, B:80:0x0190, B:81:0x01a9, B:82:0x01c6, B:83:0x01e0, B:22:0x0047, B:25:0x0053, B:28:0x005f, B:31:0x006b, B:34:0x0076, B:37:0x0081, B:40:0x008c, B:43:0x0098, B:46:0x00a2, B:49:0x00ac, B:52:0x00b7, B:55:0x00c1, B:58:0x00cb, B:61:0x00d6, B:64:0x00e1, B:67:0x00ec), top: B:90:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x011f A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:12:0x0028, B:14:0x0030, B:85:0x020b, B:19:0x003a, B:20:0x0042, B:71:0x00f7, B:72:0x00fa, B:84:0x01fd, B:74:0x0115, B:75:0x011f, B:76:0x013c, B:77:0x0157, B:78:0x015b, B:79:0x0174, B:80:0x0190, B:81:0x01a9, B:82:0x01c6, B:83:0x01e0, B:22:0x0047, B:25:0x0053, B:28:0x005f, B:31:0x006b, B:34:0x0076, B:37:0x0081, B:40:0x008c, B:43:0x0098, B:46:0x00a2, B:49:0x00ac, B:52:0x00b7, B:55:0x00c1, B:58:0x00cb, B:61:0x00d6, B:64:0x00e1, B:67:0x00ec), top: B:90:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x013c A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:12:0x0028, B:14:0x0030, B:85:0x020b, B:19:0x003a, B:20:0x0042, B:71:0x00f7, B:72:0x00fa, B:84:0x01fd, B:74:0x0115, B:75:0x011f, B:76:0x013c, B:77:0x0157, B:78:0x015b, B:79:0x0174, B:80:0x0190, B:81:0x01a9, B:82:0x01c6, B:83:0x01e0, B:22:0x0047, B:25:0x0053, B:28:0x005f, B:31:0x006b, B:34:0x0076, B:37:0x0081, B:40:0x008c, B:43:0x0098, B:46:0x00a2, B:49:0x00ac, B:52:0x00b7, B:55:0x00c1, B:58:0x00cb, B:61:0x00d6, B:64:0x00e1, B:67:0x00ec), top: B:90:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x015b A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:12:0x0028, B:14:0x0030, B:85:0x020b, B:19:0x003a, B:20:0x0042, B:71:0x00f7, B:72:0x00fa, B:84:0x01fd, B:74:0x0115, B:75:0x011f, B:76:0x013c, B:77:0x0157, B:78:0x015b, B:79:0x0174, B:80:0x0190, B:81:0x01a9, B:82:0x01c6, B:83:0x01e0, B:22:0x0047, B:25:0x0053, B:28:0x005f, B:31:0x006b, B:34:0x0076, B:37:0x0081, B:40:0x008c, B:43:0x0098, B:46:0x00a2, B:49:0x00ac, B:52:0x00b7, B:55:0x00c1, B:58:0x00cb, B:61:0x00d6, B:64:0x00e1, B:67:0x00ec), top: B:90:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0174 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:12:0x0028, B:14:0x0030, B:85:0x020b, B:19:0x003a, B:20:0x0042, B:71:0x00f7, B:72:0x00fa, B:84:0x01fd, B:74:0x0115, B:75:0x011f, B:76:0x013c, B:77:0x0157, B:78:0x015b, B:79:0x0174, B:80:0x0190, B:81:0x01a9, B:82:0x01c6, B:83:0x01e0, B:22:0x0047, B:25:0x0053, B:28:0x005f, B:31:0x006b, B:34:0x0076, B:37:0x0081, B:40:0x008c, B:43:0x0098, B:46:0x00a2, B:49:0x00ac, B:52:0x00b7, B:55:0x00c1, B:58:0x00cb, B:61:0x00d6, B:64:0x00e1, B:67:0x00ec), top: B:90:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0190 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:12:0x0028, B:14:0x0030, B:85:0x020b, B:19:0x003a, B:20:0x0042, B:71:0x00f7, B:72:0x00fa, B:84:0x01fd, B:74:0x0115, B:75:0x011f, B:76:0x013c, B:77:0x0157, B:78:0x015b, B:79:0x0174, B:80:0x0190, B:81:0x01a9, B:82:0x01c6, B:83:0x01e0, B:22:0x0047, B:25:0x0053, B:28:0x005f, B:31:0x006b, B:34:0x0076, B:37:0x0081, B:40:0x008c, B:43:0x0098, B:46:0x00a2, B:49:0x00ac, B:52:0x00b7, B:55:0x00c1, B:58:0x00cb, B:61:0x00d6, B:64:0x00e1, B:67:0x00ec), top: B:90:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01a9 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:12:0x0028, B:14:0x0030, B:85:0x020b, B:19:0x003a, B:20:0x0042, B:71:0x00f7, B:72:0x00fa, B:84:0x01fd, B:74:0x0115, B:75:0x011f, B:76:0x013c, B:77:0x0157, B:78:0x015b, B:79:0x0174, B:80:0x0190, B:81:0x01a9, B:82:0x01c6, B:83:0x01e0, B:22:0x0047, B:25:0x0053, B:28:0x005f, B:31:0x006b, B:34:0x0076, B:37:0x0081, B:40:0x008c, B:43:0x0098, B:46:0x00a2, B:49:0x00ac, B:52:0x00b7, B:55:0x00c1, B:58:0x00cb, B:61:0x00d6, B:64:0x00e1, B:67:0x00ec), top: B:90:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01c6 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:12:0x0028, B:14:0x0030, B:85:0x020b, B:19:0x003a, B:20:0x0042, B:71:0x00f7, B:72:0x00fa, B:84:0x01fd, B:74:0x0115, B:75:0x011f, B:76:0x013c, B:77:0x0157, B:78:0x015b, B:79:0x0174, B:80:0x0190, B:81:0x01a9, B:82:0x01c6, B:83:0x01e0, B:22:0x0047, B:25:0x0053, B:28:0x005f, B:31:0x006b, B:34:0x0076, B:37:0x0081, B:40:0x008c, B:43:0x0098, B:46:0x00a2, B:49:0x00ac, B:52:0x00b7, B:55:0x00c1, B:58:0x00cb, B:61:0x00d6, B:64:0x00e1, B:67:0x00ec), top: B:90:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01e0 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:12:0x0028, B:14:0x0030, B:85:0x020b, B:19:0x003a, B:20:0x0042, B:71:0x00f7, B:72:0x00fa, B:84:0x01fd, B:74:0x0115, B:75:0x011f, B:76:0x013c, B:77:0x0157, B:78:0x015b, B:79:0x0174, B:80:0x0190, B:81:0x01a9, B:82:0x01c6, B:83:0x01e0, B:22:0x0047, B:25:0x0053, B:28:0x005f, B:31:0x006b, B:34:0x0076, B:37:0x0081, B:40:0x008c, B:43:0x0098, B:46:0x00a2, B:49:0x00ac, B:52:0x00b7, B:55:0x00c1, B:58:0x00cb, B:61:0x00d6, B:64:0x00e1, B:67:0x00ec), top: B:90:0x0028 }] */
    private static ExecutorService c(String str) {
        int i2;
        ThreadPoolExecutor threadPoolExecutor;
        ExecutorService executorService;
        ExecutorService threadPoolExecutor2;
        ExecutorService executorService2;
        HashMap<String, String> map = b;
        String str2 = str;
        if (map.get(str2) == null) {
            str2 = "NORMAL_TASK";
        }
        String str3 = map.get(str2);
        HashMap<String, ExecutorService> map2 = a;
        ExecutorService executorService3 = map2.get(str2);
        if (executorService3 != null && !executorService3.isShutdown()) {
            return executorService3;
        }
        synchronized (d.class) {
            try {
                ExecutorService executorService4 = map2.get(str2);
                if (executorService4 == null) {
                    i2 = 3;
                    switch (str2) {
                        case "SDK_INIT":
                        case "SDK_SERVICE_INIT":
                        case "TCP_CONN_TASK":
                        case "MAJOR_TASK":
                            threadPoolExecutor2 = new ThreadPoolExecutor(2, 2, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new c(str3));
                            i2 = 1;
                            executorService = threadPoolExecutor2;
                            break;
                        case "AIDL_TASK":
                            threadPoolExecutor2 = new ThreadPoolExecutor(1, 1, 15L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new c(str3));
                            i2 = 1;
                            executorService = threadPoolExecutor2;
                            break;
                        case "DYNAMIC_LOAD_TASK":
                        case "IPC_ACTION_TASK":
                        case "MAIN_IPC_ACTION_TASK":
                            threadPoolExecutor2 = new ThreadPoolExecutor(1, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new c(str3));
                            i2 = 1;
                            executorService = threadPoolExecutor2;
                            break;
                        case "UPLOAD_REPORT":
                        case "SCHEDULE_TASK":
                            threadPoolExecutor = new ThreadPoolExecutor(2, 2, 10L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new c(str3));
                            threadPoolExecutor.allowCoreThreadTimeOut(true);
                            threadPoolExecutor2 = threadPoolExecutor;
                            i2 = 1;
                            executorService = threadPoolExecutor2;
                            break;
                        case "ONCE_TASK":
                            threadPoolExecutor = new ThreadPoolExecutor(1, 1, 3L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new c(str3));
                            threadPoolExecutor.allowCoreThreadTimeOut(true);
                            threadPoolExecutor2 = threadPoolExecutor;
                            i2 = 1;
                            executorService = threadPoolExecutor2;
                            break;
                        case "TCP_REPORT_TASK":
                            threadPoolExecutor = new ThreadPoolExecutor(2, 2, 3L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new c(str3));
                            threadPoolExecutor.allowCoreThreadTimeOut(true);
                            threadPoolExecutor2 = threadPoolExecutor;
                            i2 = 1;
                            executorService = threadPoolExecutor2;
                            break;
                        case "GET_ON_EVENT_TASK":
                            threadPoolExecutor = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new c(str3));
                            threadPoolExecutor.allowCoreThreadTimeOut(true);
                            threadPoolExecutor2 = threadPoolExecutor;
                            i2 = 1;
                            executorService = threadPoolExecutor2;
                            break;
                        case "FUTURE_TASK":
                            ThreadPoolExecutor threadPoolExecutor3 = new ThreadPoolExecutor(3, 3, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(5), new c(str3));
                            threadPoolExecutor3.allowCoreThreadTimeOut(true);
                            executorService = threadPoolExecutor3;
                            break;
                        case "DELAY_TASK":
                            threadPoolExecutor2 = Executors.newScheduledThreadPool(1, new c(str3));
                            i2 = 1;
                            executorService = threadPoolExecutor2;
                            break;
                        case "NORMAL_TASK":
                        default:
                            threadPoolExecutor2 = new ThreadPoolExecutor(1, 5, 1L, TimeUnit.SECONDS, new LinkedBlockingDeque(2), new c(str3));
                            i2 = 1;
                            executorService = threadPoolExecutor2;
                            break;
                    }
                    ((ThreadPoolExecutor) executorService).setRejectedExecutionHandler(new a(str3, i2));
                    map2.put(str2, executorService);
                    executorService2 = executorService;
                } else if (executorService4.isShutdown()) {
                    executorService2 = executorService4;
                    i2 = 3;
                    switch (str2) {
                        case -1761572955:
                            if (str2.equals("MAIN_IPC_ACTION_TASK")) {
                            }
                            break;
                        case -1642909390:
                            if (str2.equals("UPLOAD_REPORT")) {
                            }
                            break;
                        case -1155811197:
                            if (str2.equals("ONCE_TASK")) {
                            }
                            break;
                        case -1132229919:
                            if (str2.equals("DELAY_TASK")) {
                            }
                            break;
                        case -657461836:
                            if (str2.equals("AIDL_TASK")) {
                            }
                            break;
                        case -96658502:
                            if (str2.equals("TCP_CONN_TASK")) {
                            }
                            break;
                        case 92320065:
                            if (str2.equals("GET_ON_EVENT_TASK")) {
                            }
                            break;
                        case 183091307:
                            if (str2.equals("MAJOR_TASK")) {
                            }
                            break;
                        case 467326238:
                            if (str2.equals("DYNAMIC_LOAD_TASK")) {
                            }
                            break;
                        case 528640557:
                            if (str2.equals("SCHEDULE_TASK")) {
                            }
                            break;
                        case 1082250773:
                            if (str2.equals("SDK_INIT")) {
                            }
                            break;
                        case 1350548607:
                            if (str2.equals("SDK_SERVICE_INIT")) {
                            }
                            break;
                        case 1553188395:
                            if (str2.equals("IPC_ACTION_TASK")) {
                            }
                            break;
                        case 1677919873:
                            if (str2.equals("FUTURE_TASK")) {
                            }
                            break;
                        case 1884112434:
                            if (str2.equals("TCP_REPORT_TASK")) {
                            }
                            break;
                        case 1921363421:
                            if (str2.equals("NORMAL_TASK")) {
                            }
                            break;
                        default:
                            break;
                    }
                    /*  JADX ERROR: Method code generation error
                        java.lang.NullPointerException: Switch insn not found in header
                        	at java.base/java.util.Objects.requireNonNull(Objects.java:259)
                        	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                        	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                        	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeSynchronizedRegion(RegionGen.java:240)
                        	at jadx.core.dex.regions.SynchronizedRegion.generate(SynchronizedRegion.java:44)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                        */
                    /*
                        Method dump skipped, instruction units count: 628
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.aq.d.c(java.lang.String):java.util.concurrent.ExecutorService");
                }

                public static void a(String str, Runnable runnable) {
                    a(str, runnable, 0L, true);
                }

                public static void a(String str, Runnable runnable, long j2) {
                    a(str, runnable, j2, true);
                }

                public static void a(String str, final Runnable runnable, long j2, final boolean z) {
                    try {
                        Runnable runnable2 = new Runnable() { // from class: cn.jiguang.aq.d.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    if (!z || (!h.b() && !i.a())) {
                                        runnable.run();
                                    }
                                } catch (Throwable th) {
                                    f.l("SDKWorker_XExecutor", "execute run failed, e:" + th);
                                }
                            }
                        };
                        ExecutorService executorServiceC = c(str);
                        if (executorServiceC != null) {
                            if (j2 <= 0 || !(executorServiceC instanceof ScheduledExecutorService)) {
                                executorServiceC.execute(runnable2);
                            } else {
                                ((ScheduledExecutorService) executorServiceC).schedule(runnable2, j2, TimeUnit.MILLISECONDS);
                            }
                        }
                    } catch (Throwable th) {
                        f.l("SDKWorker_XExecutor", "execute failed, try again e:" + th);
                    }
                }

                public static void a(String str, Runnable runnable, boolean z) {
                    a(str, runnable, 0L, z);
                }

                private static void a(ExecutorService executorService) {
                    if (executorService == null) {
                        return;
                    }
                    try {
                        executorService.shutdown();
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        if (executorService.awaitTermination(100L, timeUnit)) {
                            return;
                        }
                        executorService.shutdownNow();
                        if (executorService.awaitTermination(100L, timeUnit)) {
                            return;
                        }
                        f.a("SDKWorker_XExecutor", "executor did not terminate");
                    } catch (InterruptedException unused) {
                        executorService.shutdownNow();
                        f.a("SDKWorker_XExecutor", "current thread is interrupted by self");
                        Thread.currentThread().interrupt();
                    } catch (Throwable th) {
                        f.i("SDKWorker_XExecutor", "shutDown e:" + th);
                    }
                }
            }
