package cn.jiguang.commons.a;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ay {
    private final ax a;

    private ay() {
        this.a = new ax();
    }

    public final int a(int i2, boolean z, int i3) {
        try {
            Object objA = a(i2, z);
            if (objA instanceof Integer) {
                return ((Integer) objA).intValue();
            }
            if (objA instanceof Number) {
                return ((Number) objA).intValue();
            }
            if (objA instanceof String) {
                return Integer.parseInt((String) objA);
            }
            return -1;
        } catch (Throwable th) {
            di.d("DataManager", "cast int err:" + i2 + ":" + th.getMessage());
            return -1;
        }
    }

    public final String b(int i2, boolean z) {
        try {
            Object objA = a(i2, z);
            if (objA == null) {
                return null;
            }
            return objA instanceof String ? (String) objA : objA.toString();
        } catch (Throwable th) {
            di.d("DataManager", "cast str err:" + i2 + ":" + th.getMessage());
            return null;
        }
    }

    public final <T> List<T> c(int i2, boolean z) {
        try {
            Object objA = a(i2, z);
            if (objA instanceof List) {
                return (List) objA;
            }
            return null;
        } catch (Throwable th) {
            di.d("DataManager", "cast list err:" + i2 + ":" + th.getMessage());
            return null;
        }
    }

    public /* synthetic */ ay(byte b) {
        this();
    }

    public static ay a() {
        return az.a;
    }

    public final Object a(int i2) {
        return a(i2, false);
    }

    public final Object a(int i2, boolean z) {
        if (!a(Integer.valueOf(i2))) {
            return null;
        }
        di.a("DataManager", "gd:" + i2 + ",cmd=" + z);
        return this.a.a(i2, z, new Object[0]);
    }

    public final <T> T a(Class<T> cls, int i2, boolean z) {
        try {
            T t = (T) a(i2, z);
            if (t != null && cls.isInstance(t)) {
                return t;
            }
            return null;
        } catch (Throwable th) {
            di.d("DataManager", "cast " + cls.getSimpleName() + " err:" + i2 + ":" + th.getMessage());
            return null;
        }
    }

    public final Map<Integer, Object> a(Map<Integer, Boolean> map) {
        if (map == null || map.isEmpty()) {
            return Collections.emptyMap();
        }
        HashMap map2 = new HashMap(map.size());
        for (Map.Entry<Integer, Boolean> entry : map.entrySet()) {
            Integer key = entry.getKey();
            Boolean value = entry.getValue();
            try {
                if (a(key)) {
                    try {
                        map2.put(key, a(key.intValue(), value != null ? value.booleanValue() : false));
                    } catch (Throwable th) {
                        di.e("DataManager", "gd:" + key + ",err=" + th.getMessage());
                    }
                }
            } catch (Throwable th2) {
                di.e("DataManager", "gd:" + key + ",validate err=" + th2.getMessage());
            }
        }
        return map2;
    }

    public final Map<Integer, Object> a(Set<Integer> set) {
        if (set == null || set.isEmpty()) {
            return Collections.emptyMap();
        }
        HashMap map = new HashMap(set.size());
        for (Integer num : set) {
            try {
                if (a(num)) {
                    try {
                        map.put(num, a(num.intValue(), false));
                    } catch (Throwable th) {
                        di.e("DataManager", "gd:" + num + ",err=" + th.getMessage());
                    }
                }
            } catch (Throwable th2) {
                di.e("DataManager", "gd:" + num + ",validate err=" + th2.getMessage());
            }
        }
        return map;
    }

    private static boolean a(Integer num) {
        try {
            if (num == null) {
                di.d("DataManager", "gd:null configId");
                return false;
            }
            if (aj.c(num.intValue())) {
                return true;
            }
            di.d("DataManager", "gd:" + num + " not found");
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }
}
