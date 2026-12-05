package com.tiktok.appevents;

import android.app.Application;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.util.TTLogger;
import com.tiktok.util.TTUtil;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
class TTAppEventStorage {
    public static final String a = "com.tiktok.appevents.TTAppEventStorage";
    public static final TTLogger b = new TTLogger(TTAppEventStorage.class.getCanonicalName(), TikTokBusinessSdk.getLogLevel());

    public static synchronized void a() {
        TTUtil.checkThread(a);
        b(new File(TikTokBusinessSdk.getApplicationContext().getFilesDir(), "events_cache"));
        TikTokBusinessSdk.DiskStatusListener diskStatusListener = TikTokBusinessSdk.diskListener;
        if (diskStatusListener != null) {
            diskStatusListener.onDiskChange(0, true);
        }
    }

    public static void b(File file) {
        if (file.exists()) {
            file.delete();
        }
    }

    public static void c(TTAppEventPersist tTAppEventPersist, int i) {
        List<TTAppEvent> listD;
        int size;
        if (tTAppEventPersist == null || tTAppEventPersist.g() || (size = (listD = tTAppEventPersist.d()).size()) <= i) {
            return;
        }
        b.debug("Way too many events(%d), slim it!", Integer.valueOf(size));
        int i2 = size - i;
        TTAppEventLogger.o += i2;
        TikTokBusinessSdk.diskListener.onDumped(TTAppEventLogger.o);
        tTAppEventPersist.h(new ArrayList(listD.subList(i2, size)));
    }

    public static synchronized void d(List<TTAppEvent> list) {
        TTUtil.checkThread(a);
        TTLogger tTLogger = b;
        tTLogger.debug("Tried to persist to disk", new Object[0]);
        if (!TikTokBusinessSdk.isSystemActivated()) {
            tTLogger.debug("Quit persisting to disk because global switch is turned off", new Object[0]);
            return;
        }
        List<TTAppEvent> listC = TTAppEventsQueue.c();
        TTAppEventPersist tTAppEventPersistE = e();
        if (listC.isEmpty() && tTAppEventPersistE.g() && (list == null || list.isEmpty())) {
            return;
        }
        TTAppEventPersist tTAppEventPersist = new TTAppEventPersist();
        if (list != null) {
            tTAppEventPersist.a(list);
        }
        tTAppEventPersist.a(tTAppEventPersistE.d());
        tTAppEventPersist.a(listC);
        c(tTAppEventPersist, 500);
        f(tTAppEventPersist);
    }

    public static synchronized TTAppEventPersist e() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        TTUtil.checkThread(a);
        Application applicationContext = TikTokBusinessSdk.getApplicationContext();
        File file = new File(applicationContext.getFilesDir(), "events_cache");
        if (!file.exists()) {
            return new TTAppEventPersist();
        }
        TTAppEventPersist tTAppEventPersist = new TTAppEventPersist();
        try {
            FileInputStream fileInputStreamOpenFileInput = applicationContext.openFileInput("events_cache");
            try {
                tTAppEventPersist = TTSafeReadObjectUtil.safeReadTTAppEventPersist(fileInputStreamOpenFileInput);
                b.debug("disk read data: %s", tTAppEventPersist);
                b(file);
                TikTokBusinessSdk.DiskStatusListener diskStatusListener = TikTokBusinessSdk.diskListener;
                if (diskStatusListener != null) {
                    diskStatusListener.onDiskChange(0, true);
                }
                if (fileInputStreamOpenFileInput != null) {
                    fileInputStreamOpenFileInput.close();
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    if (fileInputStreamOpenFileInput != null) {
                        try {
                            fileInputStreamOpenFileInput.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            }
        } catch (Exception e) {
            b(file);
            TTCrashHandler.handleCrash(a, e, 2);
        }
        try {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            TikTokBusinessSdk.getAppEventLogger().monitorMetric("file_r", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis2)).put("latency", jCurrentTimeMillis2 - jCurrentTimeMillis).put("size", tTAppEventPersist.d().size()), null);
        } catch (Exception unused) {
        }
        return tTAppEventPersist;
    }

    public static boolean f(TTAppEventPersist tTAppEventPersist) {
        boolean z = false;
        if (tTAppEventPersist.g()) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(TikTokBusinessSdk.getApplicationContext().openFileOutput("events_cache", 0)));
            try {
                objectOutputStream.writeObject(tTAppEventPersist);
                b.debug("Saving %d events to disk", Integer.valueOf(tTAppEventPersist.d().size()));
                TikTokBusinessSdk.DiskStatusListener diskStatusListener = TikTokBusinessSdk.diskListener;
                if (diskStatusListener != null) {
                    diskStatusListener.onDiskChange(tTAppEventPersist.d().size(), false);
                }
                z = true;
                objectOutputStream.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        objectOutputStream.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        } catch (Exception e) {
            TTCrashHandler.handleCrash(a, e, 2);
        }
        try {
            TikTokBusinessSdk.getAppEventLogger().monitorMetric("file_w", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis)).put("latency", System.currentTimeMillis() - jCurrentTimeMillis).put("success", z).put("size", tTAppEventPersist.d().size()), null);
        } catch (Exception unused) {
        }
        return z;
    }
}
