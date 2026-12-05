package com.flyjingfish.openimageglidelib;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
final class ProgressManager {
    public static volatile ProgressManager f;
    public static final boolean g;
    public final Map<String, List<ProgressListener>> a = new WeakHashMap();
    public final Map<String, List<ProgressListener>> b = new WeakHashMap();
    public int e = 150;
    public final Handler c = new Handler(Looper.getMainLooper());
    public final Interceptor d = new Interceptor() { // from class: com.flyjingfish.openimageglidelib.d
        public final Response intercept(Interceptor.Chain chain) {
            return this.a.e(chain);
        }
    };

    static {
        boolean z2;
        try {
            OkHttpClient.Companion companion = OkHttpClient.Companion;
            z2 = true;
        } catch (ClassNotFoundException unused) {
            z2 = false;
        }
        g = z2;
    }

    public static <T> T c(T t2, String str) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(str);
    }

    public static ProgressManager d() {
        if (f == null) {
            if (!g) {
                throw new IllegalStateException("Must be dependency Okhttp");
            }
            synchronized (ProgressManager.class) {
                try {
                    if (f == null) {
                        f = new ProgressManager();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f;
    }

    public void b(String str, ProgressListener progressListener) {
        List<ProgressListener> linkedList;
        if (str == null) {
            return;
        }
        c(str, "url cannot be null");
        c(progressListener, "listener cannot be null");
        synchronized (ProgressManager.class) {
            try {
                linkedList = this.b.get(str);
                if (linkedList == null) {
                    linkedList = new LinkedList<>();
                    this.b.put(str, linkedList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        linkedList.add(progressListener);
    }

    public final /* synthetic */ Response e(Interceptor.Chain chain) throws IOException {
        return l(chain.proceed(k(chain.request())));
    }

    public final Response f(Response response, String str) {
        return (TextUtils.isEmpty(str) || !str.contains("?FlyJingFish=")) ? response : response.newBuilder().header("Location", str).build();
    }

    public final Request g(String str, Request request) {
        return !str.contains("?FlyJingFish=") ? request : request.newBuilder().url(str.substring(0, str.indexOf("?FlyJingFish="))).header("FlyJingFish", str).build();
    }

    public void h(String str) {
        if (str == null) {
            return;
        }
        this.b.remove(str);
    }

    public final String i(Map<String, List<ProgressListener>> map, Response response, String str) {
        List<ProgressListener> list = map.get(str);
        if (list == null || list.size() <= 0) {
            return null;
        }
        String strHeader = response.header("Location");
        if (TextUtils.isEmpty(strHeader)) {
            return strHeader;
        }
        if (str.contains("?FlyJingFish=") && !strHeader.contains("?FlyJingFish=")) {
            strHeader = strHeader + str.substring(str.indexOf("?FlyJingFish="), str.length());
        }
        if (!map.containsKey(strHeader)) {
            map.put(strHeader, list);
            return strHeader;
        }
        List<ProgressListener> list2 = map.get(strHeader);
        for (ProgressListener progressListener : list) {
            if (!list2.contains(progressListener)) {
                list2.add(progressListener);
            }
        }
        return strHeader;
    }

    public OkHttpClient.Builder j(OkHttpClient.Builder builder) {
        c(builder, "builder cannot be null");
        return builder.addNetworkInterceptor(this.d);
    }

    public Request k(Request request) {
        if (request == null) {
            return request;
        }
        String string = request.url().toString();
        Request requestG = g(string, request);
        if (requestG.body() == null || !this.a.containsKey(string)) {
            return requestG;
        }
        return requestG.newBuilder().method(requestG.method(), new ProgressRequestBody(this.c, requestG.body(), this.a.get(string), this.e)).build();
    }

    public Response l(Response response) {
        if (response == null) {
            return response;
        }
        String string = response.request().url().toString();
        if (!TextUtils.isEmpty(response.request().header("FlyJingFish"))) {
            string = response.request().header("FlyJingFish");
        }
        if (response.isRedirect()) {
            i(this.a, response, string);
            return f(response, i(this.b, response, string));
        }
        if (response.body() == null || !this.b.containsKey(string)) {
            return response;
        }
        return response.newBuilder().body(new ProgressResponseBody(this.c, response.body(), this.b.get(string), this.e)).build();
    }
}
