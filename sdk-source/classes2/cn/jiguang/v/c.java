package cn.jiguang.v;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.r.f;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class c {
    private static String a = "JDataControlManager";
    private static String c = "DISABLE_DATA";
    private static String d = "ENABLE_DATA";
    private ConcurrentHashMap<String, ConcurrentHashMap<String, Set<Integer>>> b;
    private Context e;

    public static final class a {
        private static final c a = new c();
    }

    private c() {
        this.b = new ConcurrentHashMap<>();
    }

    public synchronized Bundle a(Context context, String str, Bundle bundle) {
        try {
            f.c(a, "setDataControl control=" + bundle + " sdkType=" + str);
            this.e = context;
            ConcurrentHashMap<String, Set<Integer>> concurrentHashMap = this.b.get(str);
            if (concurrentHashMap == null) {
                concurrentHashMap = new ConcurrentHashMap<>();
            }
            Set<Integer> hashSet = concurrentHashMap.get("enable_c_c");
            if (hashSet == null) {
                hashSet = new HashSet<>();
            }
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("enable_c_c");
            Set<Integer> hashSet2 = concurrentHashMap.get("disable_c_c");
            if (hashSet2 == null) {
                hashSet2 = new HashSet<>();
            }
            ArrayList<Integer> integerArrayList2 = bundle.getIntegerArrayList("disable_c_c");
            if (integerArrayList2 != null) {
                hashSet2.addAll(integerArrayList2);
            }
            if (integerArrayList != null) {
                for (Integer num : integerArrayList) {
                    num.intValue();
                    hashSet2.remove(num);
                }
            }
            if (integerArrayList2 != null) {
                for (Integer num2 : integerArrayList2) {
                    num2.intValue();
                    hashSet.remove(num2);
                }
            }
            if (integerArrayList != null) {
                hashSet.addAll(integerArrayList);
            }
            concurrentHashMap.put("enable_c_c", hashSet);
            concurrentHashMap.put("disable_c_c", hashSet2);
            this.b.put(str, concurrentHashMap);
        } catch (Throwable th) {
            throw th;
        }
        return b();
    }

    public Bundle b() {
        ConcurrentHashMap concurrentHashMap;
        try {
            ArrayList<Integer> arrayList = new ArrayList<>();
            ArrayList<Integer> arrayList2 = new ArrayList<>();
            Bundle bundle = new Bundle();
            synchronized (this) {
                concurrentHashMap = new ConcurrentHashMap(this.b);
            }
            if (!concurrentHashMap.isEmpty()) {
                Iterator it = concurrentHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) ((Map.Entry) it.next()).getValue();
                    Set set = (Set) concurrentHashMap2.get("enable_c_c");
                    if (set != null) {
                        arrayList.addAll(new ArrayList(set));
                    }
                    Set set2 = (Set) concurrentHashMap2.get("disable_c_c");
                    if (set2 != null) {
                        arrayList2.addAll(new ArrayList(set2));
                    }
                }
                bundle.putIntegerArrayList(c, arrayList2);
                bundle.putIntegerArrayList(d, arrayList);
            }
            if (!arrayList2.isEmpty()) {
                Iterator<Integer> it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    cn.jiguang.ao.a.a().b(it2.next().intValue());
                }
            }
            f.c(a, "sendDataToRemoteProcess bundle=" + bundle);
            return bundle;
        } catch (Throwable th) {
            f.c(a, "sendDataToRemoteProcess throwable=" + th);
            return null;
        }
    }

    public static c a() {
        return a.a;
    }
}
