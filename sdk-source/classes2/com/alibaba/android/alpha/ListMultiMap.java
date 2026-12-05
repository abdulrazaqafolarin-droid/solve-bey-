package com.alibaba.android.alpha;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class ListMultiMap<K, V> {
    public HashMap<K, List<V>> a = new HashMap<>();
    public int b = 0;

    public void clear() {
        this.a.clear();
        this.b = 0;
    }

    public boolean contains(K k2, V v) {
        List<V> list;
        if (!containsKey(k2) || (list = get(k2)) == null || list.isEmpty()) {
            return false;
        }
        return list.contains(v);
    }

    public boolean containsKey(K k2) {
        return this.a.containsKey(k2);
    }

    public boolean containsValue(V v) {
        Iterator<Map.Entry<K, List<V>>> it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            List<V> value = it.next().getValue();
            if (value != null && value.contains(v)) {
                return true;
            }
        }
        return false;
    }

    public List<V> get(K k2) {
        return this.a.get(k2);
    }

    public boolean isEmpty() {
        return this.b <= 0;
    }

    public void put(K k2, V v) {
        if (this.a.containsKey(k2)) {
            this.a.get(k2).add(v);
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(v);
            this.a.put(k2, arrayList);
        }
        this.b++;
    }

    public List<V> remove(K k2) {
        List<V> listRemove = this.a.remove(k2);
        if (listRemove != null && !listRemove.isEmpty()) {
            this.b -= listRemove.size();
        }
        return listRemove;
    }

    public V removeValue(V v) {
        Iterator<Map.Entry<K, List<V>>> it = this.a.entrySet().iterator();
        boolean z = false;
        while (it.hasNext()) {
            List<V> value = it.next().getValue();
            if (value != null && value.contains(v)) {
                value.remove(v);
                this.b--;
                z = true;
            }
        }
        if (z) {
            return v;
        }
        return null;
    }

    public int size() {
        return this.b;
    }

    public String toString() {
        return this.a.toString();
    }

    public V remove(K k2, V v) {
        List<V> list = this.a.get(k2);
        if (list == null || list.isEmpty() || !list.remove(v)) {
            return null;
        }
        this.b--;
        return v;
    }
}
