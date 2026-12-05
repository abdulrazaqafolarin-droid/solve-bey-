package com.apm.insight.runtime;

import androidx.work.WorkRequest;
import cn.jiguang.internal.JConstants;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: AppAliveTrack.java */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class b {
    private static long a = -30000;
    private static File b;

    public static void a(long j2) throws Throwable {
        if (j2 - a < WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
            return;
        }
        a = j2;
        try {
            if (b == null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                b = new File(com.apm.insight.l.j.j(com.apm.insight.e.g()), "apminsight/TrackInfo/" + ((jCurrentTimeMillis - (jCurrentTimeMillis % JConstants.DAY)) / JConstants.DAY) + "/" + com.apm.insight.e.f());
            }
            com.apm.insight.l.f.a(b, String.valueOf(System.currentTimeMillis()), false);
        } catch (IOException unused) {
        }
    }

    public static String a(long j2, String str) {
        try {
            return com.apm.insight.l.f.a(new File(com.apm.insight.l.j.j(com.apm.insight.e.g()), "apminsight/TrackInfo/" + ((j2 - (j2 % JConstants.DAY)) / JConstants.DAY) + "/" + str), "\n");
        } catch (Throwable th) {
            return th.getMessage();
        }
    }

    public static void a() {
        File file = new File(com.apm.insight.l.j.j(com.apm.insight.e.g()), "apminsight/TrackInfo/");
        String[] list = file.list();
        if (list != null && list.length > 5) {
            Arrays.sort(list);
            for (int i2 = 0; i2 < list.length - 5; i2++) {
                com.apm.insight.l.f.a(new File(file, list[i2]));
            }
        }
    }
}
