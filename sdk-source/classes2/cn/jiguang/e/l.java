package cn.jiguang.e;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import cn.jiguang.ar.s;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class l {
    private static final Map<String, SharedPreferences> a = new ConcurrentHashMap();

    public static class a {
        private static volatile Handler a;
        private static final Object b = new Object();
        private static final LinkedList<Runnable> c = new LinkedList<>();
        private static boolean d = true;
        private static final Object e = new Object();

        /* JADX INFO: renamed from: cn.jiguang.e.l$a$a, reason: collision with other inner class name */
        public static class HandlerC0019a extends Handler {
            public HandlerC0019a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 1) {
                    cn.jiguang.aq.d.a("FUTURE_TASK", (Runnable) new cn.jiguang.aq.b() { // from class: cn.jiguang.e.l.a.a.1
                        @Override // cn.jiguang.aq.b
                        public void a() {
                            a.c();
                        }
                    }, false);
                }
            }
        }

        private static Handler b() {
            if (a == null) {
                synchronized (b) {
                    try {
                        if (a == null) {
                            a = new HandlerC0019a(Looper.getMainLooper());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void c() {
            LinkedList linkedList;
            try {
                System.currentTimeMillis();
                synchronized (e) {
                    try {
                        synchronized (b) {
                            try {
                                LinkedList<Runnable> linkedList2 = c;
                                linkedList = (LinkedList) linkedList2.clone();
                                linkedList2.clear();
                                Handler handlerB = b();
                                if (handlerB != null) {
                                    handlerB.removeMessages(1);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (linkedList.size() > 0) {
                            Iterator it = linkedList.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                cn.jiguang.r.f.i("Sp", "sp commit task error, " + th3.getMessage());
            }
        }

        public static void a(Runnable runnable, boolean z) {
            try {
                Handler handlerB = b();
                if (handlerB != null) {
                    synchronized (b) {
                        try {
                            c.add(runnable);
                            if (z && d) {
                                handlerB.sendEmptyMessageDelayed(1, 100L);
                            } else {
                                handlerB.sendEmptyMessage(1);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                cn.jiguang.r.f.i("Sp", "sp task add queue failed, " + th2.getMessage());
            }
        }
    }

    public static <T> T b(Context context, g<T> gVar) {
        T t = (T) a(d(context, gVar.b), gVar.c, gVar.d, gVar.f);
        if (t == null && gVar.e) {
            t = (T) a(c(context, gVar.b), gVar.c, gVar.d, gVar.f);
        }
        if (t == null) {
            return null;
        }
        gVar.a(t);
        return t;
    }

    private static SharedPreferences c(Context context, String str) {
        if (context == null) {
            return null;
        }
        context.getSharedPreferences(str, 4);
        return context.getSharedPreferences(str, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static SharedPreferences d(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (context == null) {
            context = cn.jiguang.ar.d.a();
        }
        Map<String, SharedPreferences> map = a;
        SharedPreferences sharedPreferences = map.get(str);
        if (sharedPreferences != null || context == null) {
            return sharedPreferences;
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences(str, 0);
        map.put(str, sharedPreferences2);
        b(context, str);
        return sharedPreferences2;
    }

    public static <T> T a(Context context, g<T> gVar) {
        T t = (T) b(context, gVar);
        return t != null ? t : gVar.d;
    }

    private static void b(Context context, String str) {
        String str2 = (String) a(context, g.am());
        if (!TextUtils.isEmpty(str2)) {
            str2.startsWith("1.");
        }
        if (((Integer) a(context, g.al())).intValue() == 0) {
            a(context, g.a.C0018a.a(), g.a.C0018a.b());
            a(context, g.a.C0018a.c(), g.a.C0018a.d());
        }
        a(context, (g<?>[]) new g[]{g.al().a(1)});
    }

    private static <T> T a(SharedPreferences sharedPreferences, String str, T t) {
        if (sharedPreferences != null && sharedPreferences.contains(str)) {
            try {
                String str2 = (T) sharedPreferences.getString(str, null);
                Object obj = str2;
                if (str2 != null && str2.length() > 0) {
                    obj = str2;
                    obj = (T) s.b(str2, cn.jiguang.a.a.f4j);
                }
                if (obj == null) {
                    return t;
                }
                if (t instanceof Boolean) {
                    return (T) Boolean.valueOf((String) obj);
                }
                if (t instanceof String) {
                    return (T) obj;
                }
                if (t instanceof Integer) {
                    return (T) Integer.valueOf((String) obj);
                }
                if (t instanceof Long) {
                    return (T) Long.valueOf((String) obj);
                }
                if (t instanceof Float) {
                    return (T) Float.valueOf((String) obj);
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static void b(Context context, g<?>... gVarArr) {
        if (gVarArr == null || gVarArr.length <= 0) {
            return;
        }
        a(context, false, gVarArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> T a(SharedPreferences sharedPreferences, String str, T t, boolean z) {
        if (sharedPreferences != null && sharedPreferences.contains(str)) {
            try {
                if (z) {
                    return (T) a(sharedPreferences, str, t);
                }
                if (t instanceof Boolean) {
                    return (T) Boolean.valueOf(sharedPreferences.getBoolean(str, ((Boolean) t).booleanValue()));
                }
                if (t instanceof String) {
                    return (T) sharedPreferences.getString(str, (String) t);
                }
                if (t instanceof Integer) {
                    return (T) Integer.valueOf(sharedPreferences.getInt(str, ((Integer) t).intValue()));
                }
                if (t instanceof Long) {
                    return (T) Long.valueOf(sharedPreferences.getLong(str, ((Long) t).longValue()));
                }
                if (t instanceof Float) {
                    return (T) Float.valueOf(sharedPreferences.getFloat(str, ((Float) t).floatValue()));
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void b(SharedPreferences.Editor editor, String str, T t, boolean z) {
        if (editor != null) {
            if (t == 0) {
                editor.remove(str);
                return;
            }
            if (z) {
                String strValueOf = String.valueOf(t);
                if (strValueOf.length() > 0) {
                    strValueOf = s.a(strValueOf, cn.jiguang.a.a.f4j);
                }
                editor.putString(str, strValueOf);
                return;
            }
            if (t instanceof Boolean) {
                editor.putBoolean(str, ((Boolean) t).booleanValue());
                return;
            }
            if (t instanceof String) {
                editor.putString(str, (String) t);
                return;
            }
            if (t instanceof Integer) {
                editor.putInt(str, ((Integer) t).intValue());
            } else if (t instanceof Long) {
                editor.putLong(str, ((Long) t).longValue());
            } else if (t instanceof Float) {
                editor.putFloat(str, ((Float) t).floatValue());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void a(Context context, g<T> gVar, g<T> gVar2) {
        Object objB;
        if (b(context, gVar) != null || (objB = b(context, gVar2)) == null) {
            return;
        }
        a(context, (g<?>[]) new g[]{gVar.a(objB)});
        a(context, (g<?>[]) new g[]{gVar2.a((Object) null)});
    }

    private static void a(final Context context, boolean z, final g<?>... gVarArr) {
        try {
            cn.jiguang.aq.b bVar = new cn.jiguang.aq.b() { // from class: cn.jiguang.e.l.1
                @Override // cn.jiguang.aq.b
                public void a() {
                    SharedPreferences sharedPreferencesD;
                    try {
                        HashMap map = new HashMap();
                        for (g gVar : gVarArr) {
                            SharedPreferences.Editor editorEdit = (SharedPreferences.Editor) map.get(gVar.b);
                            if (editorEdit == null && (sharedPreferencesD = l.d(context, gVar.b)) != null) {
                                editorEdit = sharedPreferencesD.edit();
                                map.put(gVar.b, editorEdit);
                            }
                            l.b(editorEdit, gVar.c, gVar.d, gVar.f);
                        }
                        for (Map.Entry entry : map.entrySet()) {
                            SharedPreferences.Editor editor = (SharedPreferences.Editor) entry.getValue();
                            if (editor != null) {
                                editor.apply();
                            }
                        }
                    } catch (Throwable th) {
                        cn.jiguang.r.f.i("Sp", "sp commit failed, " + th.getMessage());
                    }
                }
            };
            if (z) {
                a.a(bVar, false);
            } else {
                bVar.run();
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(Context context, g<?>... gVarArr) {
        if (gVarArr == null || gVarArr.length <= 0) {
            return;
        }
        if (!a()) {
            b(context, gVarArr);
        } else {
            cn.jiguang.r.f.c("Sp", "main thread, async sp set");
            a(context, true, gVarArr);
        }
    }

    private static boolean a() {
        try {
            return Looper.getMainLooper().getThread().getId() == Thread.currentThread().getId();
        } catch (Throwable th) {
            cn.jiguang.r.f.i("Sp", "[isMainThread] failed:" + th.getMessage());
            return true;
        }
    }
}
