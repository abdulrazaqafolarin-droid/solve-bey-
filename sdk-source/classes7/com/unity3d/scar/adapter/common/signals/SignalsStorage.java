package com.unity3d.scar.adapter.common.signals;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class SignalsStorage<T> {
    public final Map<String, T> a = new ConcurrentHashMap();

    public T getQueryInfo(String str) {
        return this.a.get(str);
    }

    public void put(String str, T t) {
        this.a.put(str, t);
    }
}
