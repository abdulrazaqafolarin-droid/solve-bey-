package cn.jiguang.commons.a;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class w {
    private final ConcurrentHashMap<Integer, q> a;
    private final List<String[]> b;
    private final String c;
    private final String d;
    private final String e;
    private final int f;

    public w(ConcurrentHashMap<Integer, q> concurrentHashMap, List<String[]> list, String str, String str2, String str3, int i2) {
        this.a = new ConcurrentHashMap<>(concurrentHashMap);
        this.b = new ArrayList(list);
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = i2;
    }

    public final ConcurrentHashMap<Integer, q> a() {
        return this.a;
    }
}
