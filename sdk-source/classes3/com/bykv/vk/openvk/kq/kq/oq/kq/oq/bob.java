package com.bykv.vk.openvk.kq.kq.oq.kq.oq;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob {
    public static final ConcurrentHashMap<String, oq> kq = new ConcurrentHashMap<>();

    public static synchronized void kq(Context context, com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar, com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq interfaceC0004kq) {
        if (bobVar == null) {
            return;
        }
        try {
            ConcurrentHashMap<String, oq> concurrentHashMap = kq;
            oq oqVar = concurrentHashMap.get(bobVar.sns());
            if (oqVar == null) {
                oqVar = new oq(context, bobVar);
                concurrentHashMap.put(bobVar.sns(), oqVar);
                bobVar.rhi();
                bobVar.sns();
            }
            oqVar.kq(interfaceC0004kq);
            bobVar.rhi();
            bobVar.sns();
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar) {
        try {
            oq oqVarRemove = kq.remove(bobVar.sns());
            if (oqVarRemove != null) {
                oqVarRemove.kq(true);
            }
            bobVar.rhi();
            bobVar.sns();
        } catch (Throwable th) {
            throw th;
        }
    }
}
