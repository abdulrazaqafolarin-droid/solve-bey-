package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.facebook.appevents.AppEventsConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Properties;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class ktb implements Thread.UncaughtExceptionHandler {
    public static volatile boolean kq;
    private String bob;
    private final Thread.UncaughtExceptionHandler oq = Thread.getDefaultUncaughtExceptionHandler();

    private ktb() {
        Thread.setDefaultUncaughtExceptionHandler(this);
        oq();
    }

    private void bob() {
        try {
            com.bytedance.sdk.openadsdk.component.rjo.kq.kq(com.bytedance.sdk.openadsdk.core.sns.kq());
        } catch (Throwable unused) {
        }
        try {
            if (oq.oq()) {
                com.bytedance.sdk.openadsdk.component.reward.sns.kq(com.bytedance.sdk.openadsdk.core.sns.kq()).csi();
            } else {
                com.bytedance.sdk.openadsdk.component.reward.mxq.kq(com.bytedance.sdk.openadsdk.core.sns.kq()).kq();
            }
        } catch (Throwable unused2) {
        }
        try {
            if (oq.oq()) {
                com.bytedance.sdk.openadsdk.component.reward.rjo.kq(com.bytedance.sdk.openadsdk.core.sns.kq()).csi();
            } else {
                com.bytedance.sdk.openadsdk.component.reward.rhi.kq(com.bytedance.sdk.openadsdk.core.sns.kq()).kq();
            }
        } catch (Throwable unused3) {
        }
        try {
            com.bytedance.sdk.openadsdk.core.settings.ubx.bob().kq();
        } catch (Throwable unused4) {
        }
        try {
            com.bytedance.sdk.component.adexpress.kq.oq.oq.oq();
        } catch (Throwable unused5) {
        }
    }

    public static ktb kq() {
        return new ktb();
    }

    private void oq() {
        Context contextKq = com.bytedance.sdk.openadsdk.core.sns.kq();
        if (contextKq == null) {
            return;
        }
        try {
            File file = new File(contextKq.getFilesDir(), "TTCache");
            file.mkdirs();
            this.bob = file.getPath();
        } catch (Throwable unused) {
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        kq = true;
        com.bytedance.sdk.component.syt.dgq.fou = true;
        com.bytedance.sdk.component.syt.bob.fou.bob = true;
        boolean zContains = false;
        com.bytedance.sdk.component.syt.rhi.kq(false);
        try {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            String string = stringWriter.toString();
            if (string != null) {
                zContains = string.contains(AdSlot.class.getPackage().getName());
            }
        } catch (Throwable unused) {
        }
        if (zContains) {
            kq(thread, th);
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.oq;
        if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == this) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00e4 A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x00d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x00e9 A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    private void kq(Thread thread, Throwable th) {
        FileOutputStream fileOutputStream;
        Object[] objArr;
        int i;
        FileInputStream fileInputStream = null;
        fileOutputStream = null;
        fileOutputStream = null;
        FileOutputStream fileOutputStream2 = null;
        FileInputStream fileInputStream2 = null;
        fileInputStream = null;
        try {
            if (TextUtils.isEmpty(this.bob)) {
                oq();
            }
            if (TextUtils.isEmpty(this.bob)) {
                return;
            }
            File file = new File(this.bob, "tt_crash_count.properties");
            if (!file.exists() || !file.isFile() || !file.canRead()) {
                Properties properties = new Properties();
                properties.setProperty("crash_count", AppEventsConstants.EVENT_PARAM_VALUE_YES);
                properties.setProperty("crash_last_time", String.valueOf(System.currentTimeMillis()));
                fileOutputStream = new FileOutputStream(file);
                try {
                    properties.store(fileOutputStream, "tt_crash_info");
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                        } catch (Throwable unused) {
                        }
                    }
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused2) {
                            return;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        com.bytedance.sdk.component.utils.fax.kq("TTCrashHandler", "crash count error", th);
                        if (fileOutputStream != null) {
                            try {
                                return;
                            } catch (Throwable unused3) {
                                return;
                            }
                        }
                        return;
                    } finally {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable unused4) {
                            }
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable unused5) {
                            }
                        }
                    }
                }
            }
            Properties properties2 = new Properties();
            FileInputStream fileInputStream3 = new FileInputStream(file);
            try {
                properties2.load(fileInputStream3);
                String property = properties2.getProperty("crash_count", AppEventsConstants.EVENT_PARAM_VALUE_NO);
                String property2 = properties2.getProperty("crash_last_time", AppEventsConstants.EVENT_PARAM_VALUE_NO);
                int iIntValue = Integer.valueOf(property).intValue();
                if (System.currentTimeMillis() - Long.valueOf(property2).longValue() < 300000) {
                    i = iIntValue + 1;
                    objArr = false;
                } else {
                    objArr = true;
                    i = 1;
                }
                boolean z2 = i >= 3;
                int i2 = z2 ? 0 : i;
                if (z2) {
                    try {
                        file.delete();
                    } catch (Throwable unused6) {
                    }
                } else {
                    properties2.setProperty("crash_count", String.valueOf(i2));
                    if (objArr != false) {
                        properties2.setProperty("crash_last_time", String.valueOf(System.currentTimeMillis()));
                    }
                    FileOutputStream fileOutputStream3 = new FileOutputStream(file);
                    try {
                        properties2.store(fileOutputStream3, "tt_crash_info");
                        fileOutputStream2 = fileOutputStream3;
                    } catch (Throwable th3) {
                        fileOutputStream = fileOutputStream3;
                        th = th3;
                        fileInputStream = fileInputStream3;
                        com.bytedance.sdk.component.utils.fax.kq("TTCrashHandler", "crash count error", th);
                        if (fileOutputStream != null) {
                            return;
                        } else {
                            return;
                        }
                    }
                }
                if (z2) {
                    bob();
                }
                fileOutputStream = fileOutputStream2;
                fileInputStream2 = fileInputStream3;
                if (fileInputStream2 != null) {
                    fileInputStream2.close();
                }
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream = fileOutputStream2;
            }
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream = null;
        }
    }
}
