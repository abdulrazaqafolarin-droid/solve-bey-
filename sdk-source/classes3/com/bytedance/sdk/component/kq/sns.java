package com.bytedance.sdk.component.kq;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class sns<K, V> {
    private final Map<K, V> kq = new HashMap();
    private final Map<V, Set<K>> oq = new HashMap();

    public void kq(Set<K> set, V v2) {
        for (K k : set) {
            if (this.kq.containsKey(k)) {
                oq(k);
            }
        }
        Set<K> hashSet = this.oq.get(v2);
        if (hashSet == null) {
            hashSet = new HashSet<>();
            this.oq.put(v2, hashSet);
        }
        hashSet.addAll(set);
        Iterator<K> it = set.iterator();
        while (it.hasNext()) {
            this.kq.put(it.next(), v2);
        }
    }

    public void oq(K k) {
        Set<K> set;
        V vRemove = this.kq.remove(k);
        if (vRemove == null || (set = this.oq.get(vRemove)) == null) {
            return;
        }
        set.remove(k);
        if (set.isEmpty()) {
            this.oq.remove(vRemove);
        }
    }

    public V kq(K k) {
        return this.kq.get(k);
    }

    public void kq() {
        this.kq.clear();
        this.oq.clear();
    }
}
