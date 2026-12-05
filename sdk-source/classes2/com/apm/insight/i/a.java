package com.apm.insight.i;

import android.content.Context;
import android.text.TextUtils;
import java.util.UUID;

/* JADX INFO: compiled from: DeviceUuidFactory.java */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a {
    private static volatile UUID a = null;
    private static String b = "";

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:26:0x0043
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @android.annotation.SuppressLint({"MissingPermission", "HardwareIds"})
    private a(android.content.Context r3) {
        /*
            r2 = this;
            r2.<init>()
            java.util.UUID r0 = com.apm.insight.i.a.a
            if (r0 != 0) goto L54
            java.lang.Class<com.apm.insight.i.a> r0 = com.apm.insight.i.a.class
            monitor-enter(r0)
            java.util.UUID r1 = com.apm.insight.i.a.a     // Catch: java.lang.Throwable -> L1f
            if (r1 != 0) goto L50
            com.apm.insight.runtime.o r1 = com.apm.insight.runtime.o.a()     // Catch: java.lang.Throwable -> L1f
            java.lang.String r1 = r1.c()     // Catch: java.lang.Throwable -> L1f
            if (r1 == 0) goto L21
            java.util.UUID r3 = java.util.UUID.fromString(r1)     // Catch: java.lang.Throwable -> L1f
            com.apm.insight.i.a.a = r3     // Catch: java.lang.Throwable -> L1f
            goto L50
        L1f:
            r3 = move-exception
            goto L52
        L21:
            android.content.ContentResolver r3 = r3.getContentResolver()     // Catch: java.lang.Throwable -> L2c
            java.lang.String r1 = "android_id"
            java.lang.String r3 = android.provider.Settings.Secure.getString(r3, r1)     // Catch: java.lang.Throwable -> L2c
            goto L2d
        L2c:
            r3 = 0
        L2d:
            if (r3 == 0) goto L3d
            java.lang.String r1 = "utf8"
            byte[] r3 = r3.getBytes(r1)     // Catch: java.lang.Throwable -> L43
            java.util.UUID r3 = java.util.UUID.nameUUIDFromBytes(r3)     // Catch: java.lang.Throwable -> L43
            com.apm.insight.i.a.a = r3     // Catch: java.lang.Throwable -> L43
            goto L43
        L3d:
            java.util.UUID r3 = java.util.UUID.randomUUID()     // Catch: java.lang.Throwable -> L43
            com.apm.insight.i.a.a = r3     // Catch: java.lang.Throwable -> L43
        L43:
            com.apm.insight.runtime.o r3 = com.apm.insight.runtime.o.a()     // Catch: java.lang.Throwable -> L50
            java.util.UUID r1 = com.apm.insight.i.a.a     // Catch: java.lang.Throwable -> L50
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L50
            r3.b(r1)     // Catch: java.lang.Throwable -> L50
        L50:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1f
            return
        L52:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1f
            throw r3
        L54:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.i.a.<init>(android.content.Context):void");
    }

    public static synchronized String a(Context context) {
        try {
            if (TextUtils.isEmpty(b)) {
                new a(context);
                UUID uuid = a;
                if (uuid != null) {
                    b = uuid.toString();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return b;
    }
}
