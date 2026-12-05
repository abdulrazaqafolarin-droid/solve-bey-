package com.bytedance.adsdk.kq.oq.fou;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public enum fou implements csi {
    LEFT_PAREN("("),
    RIGHT_PAREN(")"),
    LEFT_BRACKET("["),
    RIGHT_BRACKET("]"),
    COMMA(",");

    private static final Map<String, fou> rhi;
    private final String rjo;

    static {
        HashMap map = new HashMap(128);
        rhi = map;
        for (fou fouVar : map.values()) {
            rhi.put(fouVar.kq(), fouVar);
        }
    }

    fou(String str) {
        this.rjo = str;
    }

    public static boolean kq(csi csiVar) {
        return csiVar instanceof fou;
    }

    public String kq() {
        return this.rjo;
    }
}
