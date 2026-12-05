package com.blankj.utilcode.util;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class BusUtils {
    public static final Object e = "nULl";
    public final Map<String, List<BusInfo>> a;
    public final Map<String, Set<Object>> b;
    public final Map<String, List<String>> c;
    public final Map<String, Map<String, Object>> d;

    @Target({ElementType.METHOD})
    @Retention(RetentionPolicy.CLASS)
    public @interface Bus {
        int priority() default 0;

        boolean sticky() default false;

        String tag();

        ThreadMode threadMode() default ThreadMode.POSTING;
    }

    public static final class BusInfo {
        public String a;
        public String b;
        public String c;
        public String d;
        public String e;
        public boolean f;
        public String g;
        public int h;
        public Method i;
        public List<String> j;

        public final String a() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append(this.b);
            sb.append("#");
            sb.append(this.c);
            if ("".equals(this.d)) {
                str = "()";
            } else {
                str = "(" + this.d + " " + this.e + ")";
            }
            sb.append(str);
            return sb.toString();
        }

        public String toString() {
            return "BusInfo { tag : " + this.a + ", desc: " + a() + ", sticky: " + this.f + ", threadMode: " + this.g + ", method: " + this.i + ", priority: " + this.h + " }";
        }
    }

    public static class LazyHolder {
        public static final BusUtils a = new BusUtils();
    }

    public enum ThreadMode {
        MAIN,
        IO,
        CPU,
        CACHED,
        SINGLE,
        POSTING
    }

    public static BusUtils e() {
        return LazyHolder.a;
    }

    public static void post(@NonNull String str) {
        post(str, e);
    }

    public static void postSticky(@NonNull String str) {
        postSticky(str, e);
    }

    public static void register(@Nullable Object obj) {
        e().q(obj);
    }

    public static void removeSticky(String str) {
        e().r(str);
    }

    public static String toString_() {
        return e().toString();
    }

    public static void unregister(@Nullable Object obj) {
        e().s(obj);
    }

    public final void b(Object obj, String str, Object obj2) {
        List<BusInfo> list = this.a.get(str);
        if (list == null) {
            Log.e("BusUtils", "The bus of tag <" + str + "> is not exists.");
            return;
        }
        for (BusInfo busInfo : list) {
            if (busInfo.j.contains(obj.getClass().getName()) && busInfo.f) {
                synchronized (this.d) {
                    try {
                        Map<String, Object> map = this.d.get(busInfo.b);
                        if (map != null && map.containsKey(str)) {
                            i(obj, obj2, busInfo, true);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public final void c(Object obj) {
        Map<String, Object> map = this.d.get(obj.getClass().getName());
        if (map == null) {
            return;
        }
        synchronized (this.d) {
            try {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    b(obj, entry.getKey(), entry.getValue());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Class d(String str) throws ClassNotFoundException {
        str.hashCode();
        switch (str) {
            case "double":
                return Double.TYPE;
            case "int":
                return Integer.TYPE;
            case "byte":
                return Byte.TYPE;
            case "char":
                return Character.TYPE;
            case "long":
                return Long.TYPE;
            case "boolean":
                return Boolean.TYPE;
            case "float":
                return Float.TYPE;
            case "short":
                return Short.TYPE;
            default:
                return Class.forName(str);
        }
    }

    public final Method f(BusInfo busInfo) {
        try {
            return "".equals(busInfo.d) ? Class.forName(busInfo.b).getDeclaredMethod(busInfo.c, null) : Class.forName(busInfo.b).getDeclaredMethod(busInfo.c, d(busInfo.d));
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
            return null;
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public final void h(Object obj, BusInfo busInfo, boolean z2) {
        i(null, obj, busInfo, z2);
    }

    public final void i(Object obj, Object obj2, BusInfo busInfo, boolean z2) {
        if (busInfo.i == null) {
            Method methodF = f(busInfo);
            if (methodF == null) {
                return;
            } else {
                busInfo.i = methodF;
            }
        }
        k(obj, obj2, busInfo, z2);
    }

    public final void j(Object obj, BusInfo busInfo, Set<Object> set) {
        try {
            if (obj == e) {
                Iterator<Object> it = set.iterator();
                while (it.hasNext()) {
                    busInfo.i.invoke(it.next(), null);
                }
                return;
            }
            Iterator<Object> it2 = set.iterator();
            while (it2.hasNext()) {
                busInfo.i.invoke(it2.next(), obj);
            }
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
        }
    }

    public final void k(final Object obj, final Object obj2, final BusInfo busInfo, final boolean z2) {
        Runnable runnable = new Runnable() { // from class: com.blankj.utilcode.util.BusUtils.1
            @Override // java.lang.Runnable
            public void run() {
                BusUtils.this.o(obj, obj2, busInfo, z2);
            }
        };
        String str = busInfo.g;
        str.hashCode();
        switch (str) {
            case "SINGLE":
                ThreadUtils.getSinglePool().execute(runnable);
                break;
            case "IO":
                ThreadUtils.getIoPool().execute(runnable);
                break;
            case "CPU":
                ThreadUtils.getCpuPool().execute(runnable);
                break;
            case "MAIN":
                ThreadUtils.runOnUiThread(runnable);
                break;
            case "CACHED":
                ThreadUtils.getCachedPool().execute(runnable);
                break;
            default:
                runnable.run();
                break;
        }
    }

    public final void l(String str, Object obj) {
        m(str, obj, false);
    }

    public final void m(String str, Object obj, boolean z2) {
        List<BusInfo> list = this.a.get(str);
        if (list != null) {
            Iterator<BusInfo> it = list.iterator();
            while (it.hasNext()) {
                h(obj, it.next(), z2);
            }
            return;
        }
        Log.e("BusUtils", "The bus of tag <" + str + "> is not exists.");
        if (this.a.isEmpty()) {
            Log.e("BusUtils", "Please check whether the bus plugin is applied.");
        }
    }

    public final void n(String str, Object obj) {
        List<BusInfo> list = this.a.get(str);
        if (list == null) {
            Log.e("BusUtils", "The bus of tag <" + str + "> is not exists.");
            return;
        }
        for (BusInfo busInfo : list) {
            if (busInfo.f) {
                synchronized (this.d) {
                    try {
                        Map<String, Object> concurrentHashMap = this.d.get(busInfo.b);
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap<>();
                            this.d.put(busInfo.b, concurrentHashMap);
                        }
                        concurrentHashMap.put(str, obj);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                h(obj, busInfo, true);
            } else {
                h(obj, busInfo, false);
            }
        }
    }

    public final void o(Object obj, Object obj2, BusInfo busInfo, boolean z2) {
        Set<Object> hashSet = new HashSet<>();
        if (obj == null) {
            Iterator<String> it = busInfo.j.iterator();
            while (it.hasNext()) {
                Set<Object> set = this.b.get(it.next());
                if (set != null && !set.isEmpty()) {
                    hashSet.addAll(set);
                }
            }
            if (hashSet.size() == 0) {
                if (z2) {
                    return;
                }
                Log.e("BusUtils", "The " + busInfo + " was not registered before.");
                return;
            }
        } else {
            hashSet.add(obj);
        }
        j(obj2, busInfo, hashSet);
    }

    public final void p(Class<?> cls, String str) {
        if (this.c.get(str) == null) {
            synchronized (this.c) {
                if (this.c.get(str) == null) {
                    CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                    for (Map.Entry<String, List<BusInfo>> entry : this.a.entrySet()) {
                        for (BusInfo busInfo : entry.getValue()) {
                            try {
                                if (Class.forName(busInfo.b).isAssignableFrom(cls)) {
                                    copyOnWriteArrayList.add(entry.getKey());
                                    busInfo.j.add(str);
                                }
                            } catch (ClassNotFoundException e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                    this.c.put(str, copyOnWriteArrayList);
                }
            }
        }
    }

    public final void q(@Nullable Object obj) {
        boolean z2;
        if (obj == null) {
            return;
        }
        Class<?> cls = obj.getClass();
        String name = cls.getName();
        synchronized (this.b) {
            try {
                Set<Object> copyOnWriteArraySet = this.b.get(name);
                if (copyOnWriteArraySet == null) {
                    copyOnWriteArraySet = new CopyOnWriteArraySet<>();
                    this.b.put(name, copyOnWriteArraySet);
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!copyOnWriteArraySet.contains(obj)) {
                    copyOnWriteArraySet.add(obj);
                    if (z2) {
                        p(cls, name);
                    }
                    c(obj);
                    return;
                }
                Log.w("BusUtils", "The bus of <" + obj + "> already registered.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void r(String str) {
        List<BusInfo> list = this.a.get(str);
        if (list == null) {
            Log.e("BusUtils", "The bus of tag <" + str + "> is not exists.");
            return;
        }
        for (BusInfo busInfo : list) {
            if (busInfo.f) {
                synchronized (this.d) {
                    try {
                        Map<String, Object> map = this.d.get(busInfo.b);
                        if (map != null && map.containsKey(str)) {
                            map.remove(str);
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public final void s(Object obj) {
        if (obj == null) {
            return;
        }
        String name = obj.getClass().getName();
        synchronized (this.b) {
            try {
                Set<Object> set = this.b.get(name);
                if (set != null && set.contains(obj)) {
                    set.remove(obj);
                    return;
                }
                Log.e("BusUtils", "The bus of <" + obj + "> was not registered before.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return "BusUtils: " + this.a;
    }

    public BusUtils() {
        this.a = new ConcurrentHashMap();
        this.b = new ConcurrentHashMap();
        this.c = new ConcurrentHashMap();
        this.d = new ConcurrentHashMap();
        g();
    }

    public static void post(@NonNull String str, @NonNull Object obj) {
        e().l(str, obj);
    }

    public static void postSticky(@NonNull String str, Object obj) {
        e().n(str, obj);
    }

    public final void g() {
    }
}
