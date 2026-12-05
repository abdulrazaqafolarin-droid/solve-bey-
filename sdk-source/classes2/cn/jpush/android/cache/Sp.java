package cn.jpush.android.cache;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.ad.g;
import cn.jpush.android.ad.m;
import cn.jpush.android.ad.n;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class Sp {
    private static final Map<String, SharedPreferences> a = new ConcurrentHashMap();

    public static class a {
        private static Handler a;
        private static Context e;
        private static final Object b = new Object();
        private static final LinkedList<Runnable> c = new LinkedList<>();
        private static boolean d = true;
        private static final Object f = new Object();

        /* JADX INFO: renamed from: cn.jpush.android.cache.Sp$a$a, reason: collision with other inner class name */
        public static class HandlerC0029a extends Handler {
            public HandlerC0029a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 1) {
                    JCoreHelper.futureExecutor(a.e, new g() { // from class: cn.jpush.android.cache.Sp.a.a.1
                        @Override // cn.jpush.android.ad.g
                        public void a() {
                            a.c(a.e);
                        }
                    });
                }
            }
        }

        private static Handler b(Context context) {
            e = context != null ? context.getApplicationContext() : JPushConstants.getAppContext(null);
            if (a == null) {
                synchronized (b) {
                    try {
                        if (a == null) {
                            a = new HandlerC0029a(Looper.getMainLooper());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void c(Context context) {
            LinkedList linkedList;
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                synchronized (f) {
                    try {
                        synchronized (b) {
                            try {
                                LinkedList<Runnable> linkedList2 = c;
                                linkedList = (LinkedList) linkedList2.clone();
                                linkedList2.clear();
                                Handler handlerB = b(context);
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
                            if (JConstants.DEBUG_MODE) {
                                Logger.d("Sp", "sp processing " + linkedList.size() + " items took " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                Logger.w("Sp", "sp commit task error, " + th3.getMessage());
            }
        }

        public static void a(Context context, Runnable runnable, boolean z) {
            try {
                Handler handlerB = b(context);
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
                Logger.w("Sp", "sp task add queue failed, " + th2.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static SharedPreferences b(Context context, String str) {
        Context appContext;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Map<String, SharedPreferences> map = a;
        SharedPreferences sharedPreferences = map.get(str);
        if (sharedPreferences != null || (appContext = JPushConstants.getAppContext(context)) == null) {
            return sharedPreferences;
        }
        SharedPreferences sharedPreferences2 = appContext.getSharedPreferences(str, 0);
        map.put(str, sharedPreferences2);
        c(appContext, str);
        return sharedPreferences2;
    }

    public static void clear(Context context, String str) {
        SharedPreferences sharedPreferencesB = b(context, str);
        if (sharedPreferencesB != null) {
            sharedPreferencesB.edit().clear().apply();
        }
    }

    public static <T> T get(Context context, Key<T> key) {
        T t = (T) getWithNull(context, key);
        return t != null ? t : key.c;
    }

    public static <T> T getWithNull(Context context, Key<T> key) {
        Object objA = a(b(context, key.a), key.b, key.c);
        if (objA == null && key.d) {
            objA = (T) a(reload(context, key.a), key.b, key.c);
        }
        if (objA == null) {
            return null;
        }
        if (key.e && (objA instanceof String)) {
            String str = objA;
            if (str.length() > 0) {
                objA = (T) m.b(str, n.a);
            }
        }
        key.set(objA);
        return (T) objA;
    }

    public static void read(Context context, Key<?>... keyArr) {
        if (keyArr == null || keyArr.length <= 0) {
            return;
        }
        for (Key<?> key : keyArr) {
            get(context, key);
        }
    }

    public static SharedPreferences reload(Context context, String str) {
        Context appContext = JPushConstants.getAppContext(context);
        if (appContext == null) {
            return null;
        }
        appContext.getSharedPreferences(str, 4);
        return appContext.getSharedPreferences(str, 0);
    }

    public static void set(Context context, Key<?>... keyArr) {
        if (keyArr == null || keyArr.length <= 0) {
            return;
        }
        if (!a()) {
            sync_set(context, keyArr);
        } else {
            Logger.d("Sp", "main thread, async sp set");
            a(context, true, keyArr);
        }
    }

    public static void sync_set(Context context, Key<?>... keyArr) {
        if (keyArr == null || keyArr.length <= 0) {
            return;
        }
        a(context, false, keyArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> T a(SharedPreferences sharedPreferences, String str, T t) {
        if (sharedPreferences != null && sharedPreferences.contains(str)) {
            try {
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
    /* JADX WARN: Type inference failed for: r3v0, types: [T] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v7 */
    public static <T> void b(SharedPreferences.Editor editor, String str, T t, boolean z) {
        ?? r3;
        if (editor != null) {
            if (t == 0) {
                editor.remove(str);
                return;
            }
            if (t instanceof Boolean) {
                editor.putBoolean(str, ((Boolean) t).booleanValue());
                return;
            }
            if (!(t instanceof String)) {
                if (t instanceof Integer) {
                    editor.putInt(str, ((Integer) t).intValue());
                    return;
                } else if (t instanceof Long) {
                    editor.putLong(str, ((Long) t).longValue());
                    return;
                } else {
                    if (t instanceof Float) {
                        editor.putFloat(str, ((Float) t).floatValue());
                        return;
                    }
                    return;
                }
            }
            String str2 = (String) t;
            if (z && str2.length() > 0) {
                r3 = t;
                r3 = t;
                r3 = (T) m.a(str2, n.a);
            }
            r3 = t;
            r3 = t;
            r3 = t;
            editor.putString(str, (String) r3);
        }
    }

    private static void a(final Context context, boolean z, final Key<?>... keyArr) {
        g gVar = new g() { // from class: cn.jpush.android.cache.Sp.1
            @Override // cn.jpush.android.ad.g
            public void a() {
                SharedPreferences sharedPreferencesB;
                try {
                    HashMap map = new HashMap();
                    for (Key key : keyArr) {
                        SharedPreferences.Editor editorEdit = (SharedPreferences.Editor) map.get(key.a);
                        if (editorEdit == null && (sharedPreferencesB = Sp.b(context, key.a)) != null) {
                            editorEdit = sharedPreferencesB.edit();
                            map.put(key.a, editorEdit);
                        }
                        Sp.b(editorEdit, key.b, key.c, key.e);
                    }
                    for (String str : map.keySet()) {
                        SharedPreferences.Editor editor = (SharedPreferences.Editor) map.get(str);
                        if (editor != null && !editor.commit()) {
                            Logger.w("Sp", "sp commit failed, sp_file: " + str);
                        }
                    }
                } catch (Throwable th) {
                    Logger.w("Sp", "sp commit failed, " + th.getMessage());
                }
            }
        };
        try {
            if (z) {
                a.a(context, gVar, false);
            } else {
                gVar.run();
            }
        } catch (Throwable unused) {
        }
    }

    private static boolean a() {
        return Looper.getMainLooper().getThread().getId() == Thread.currentThread().getId();
    }

    private static void c(Context context, String str) {
    }
}
