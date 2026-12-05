package com.blankj.utilcode.util;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class ApiUtils {
    public Map<Class, BaseApi> a;
    public Map<Class, Class> b;

    @Target({ElementType.TYPE})
    @Retention(RetentionPolicy.CLASS)
    public @interface Api {
        boolean isMock() default false;
    }

    public static class BaseApi {
    }

    public static class LazyHolder {
        public static final ApiUtils a = new ApiUtils();
    }

    public static ApiUtils b() {
        return LazyHolder.a;
    }

    @Nullable
    public static <T extends BaseApi> T getApi(@NonNull Class<T> cls) {
        return (T) b().a(cls);
    }

    public static void register(@Nullable Class<? extends BaseApi> cls) {
        if (cls == null) {
            return;
        }
        b().d(cls);
    }

    @NonNull
    public static String toString_() {
        return b().toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <Result> Result a(Class cls) {
        Result result = (Result) ((BaseApi) this.a.get(cls));
        if (result != null) {
            return result;
        }
        synchronized (cls) {
            try {
                Result result2 = (Result) ((BaseApi) this.a.get(cls));
                if (result2 != null) {
                    return result2;
                }
                Class cls2 = this.b.get(cls);
                if (cls2 == null) {
                    Log.e("ApiUtils", "The <" + cls + "> doesn't implement.");
                    return null;
                }
                try {
                    Result result3 = (Result) ((BaseApi) cls2.newInstance());
                    this.a.put(cls, (BaseApi) result3);
                    return result3;
                } catch (Exception unused) {
                    Log.e("ApiUtils", "The <" + cls2 + "> has no parameterless constructor.");
                    return null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(Class cls) {
        this.b.put(cls.getSuperclass(), cls);
    }

    public String toString() {
        return "ApiUtils: " + this.b;
    }

    public ApiUtils() {
        this.a = new ConcurrentHashMap();
        this.b = new HashMap();
        c();
    }

    public final void c() {
    }
}
