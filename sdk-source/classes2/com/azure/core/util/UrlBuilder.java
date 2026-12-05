package com.azure.core.util;

import cn.jpush.android.local.JPushConstants;
import com.azure.core.implementation.ImplUtils;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class UrlBuilder {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Map<String, UrlBuilder> f1275g = new ConcurrentHashMap();
    public String a;
    public String b;
    public Integer c;
    public String d;
    public Map<String, QueryParameter> e;
    public Map<String, QueryParameter> f;

    /* JADX INFO: renamed from: com.azure.core.util.UrlBuilder$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[UrlTokenType.values().length];
            a = iArr;
            try {
                iArr[UrlTokenType.SCHEME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[UrlTokenType.HOST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[UrlTokenType.PORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[UrlTokenType.PATH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[UrlTokenType.QUERY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public UrlBuilder() {
        this(null);
    }

    public static String g(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        return str;
    }

    public static /* synthetic */ QueryParameter i(String str, String str2, String str3, QueryParameter queryParameter) {
        if (queryParameter == null) {
            return new QueryParameter(str, str2);
        }
        queryParameter.a(str2);
        return queryParameter;
    }

    public static /* synthetic */ String j(Map.Entry entry) {
        return ((QueryParameter) entry.getValue()).c();
    }

    public static /* synthetic */ UrlBuilder k(String str) {
        return new UrlBuilder().m(str, UrlTokenizerState.SCHEME_OR_HOST);
    }

    public static boolean n(StringBuilder sb, String str, List<String> list, boolean z) {
        for (String str2 : list) {
            if (!z) {
                sb.append('&');
            }
            sb.append(str);
            sb.append('=');
            sb.append(str2);
            z = false;
        }
        return z;
    }

    public static UrlBuilder parse(String str) {
        if (str == null) {
            str = "";
        }
        Map<String, UrlBuilder> map = f1275g;
        if (map.size() >= 10000) {
            map.clear();
        }
        return map.computeIfAbsent(str, new Function() { // from class: com.azure.core.util.e1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return UrlBuilder.k((String) obj);
            }
        }).f();
    }

    public UrlBuilder addQueryParameter(final String str, final String str2) {
        h();
        this.f.compute(str, new BiFunction() { // from class: com.azure.core.util.d1
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return UrlBuilder.i(str, str2, (String) obj, (QueryParameter) obj2);
            }
        });
        return this;
    }

    public UrlBuilder clearQuery() {
        if (CoreUtils.isNullOrEmpty(this.f)) {
            return this;
        }
        this.f.clear();
        return this;
    }

    public final void e(StringBuilder sb) {
        if (CoreUtils.isNullOrEmpty(this.e) && CoreUtils.isNullOrEmpty(this.f)) {
            return;
        }
        sb.append('?');
        Map<String, QueryParameter> map = this.f;
        boolean zN = true;
        if (map != null) {
            for (Map.Entry<String, QueryParameter> entry : map.entrySet()) {
                zN = n(sb, entry.getKey(), entry.getValue().d(), zN);
            }
            return;
        }
        this.f = new LinkedHashMap(this.e.size());
        for (Map.Entry<String, QueryParameter> entry2 : this.e.entrySet()) {
            zN = n(sb, entry2.getKey(), entry2.getValue().d(), zN);
            this.f.put(entry2.getKey(), entry2.getValue());
        }
    }

    public final UrlBuilder f() {
        UrlBuilder urlBuilder = new UrlBuilder(this.f);
        urlBuilder.a = this.a;
        urlBuilder.b = this.b;
        urlBuilder.d = this.d;
        urlBuilder.c = this.c;
        return urlBuilder;
    }

    public String getHost() {
        return this.b;
    }

    public String getPath() {
        return this.d;
    }

    public Integer getPort() {
        return this.c;
    }

    public Map<String, String> getQuery() {
        h();
        return (Map) this.f.entrySet().stream().collect(Collectors.toMap(new Function() { // from class: com.azure.core.util.f1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return (String) ((Map.Entry) obj).getKey();
            }
        }, new Function() { // from class: com.azure.core.util.g1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return UrlBuilder.j((Map.Entry) obj);
            }
        }));
    }

    public String getQueryString() {
        if (CoreUtils.isNullOrEmpty(this.e) && CoreUtils.isNullOrEmpty(this.f)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        e(sb);
        return sb.toString();
    }

    public String getScheme() {
        return this.a;
    }

    public final void h() {
        if (this.f == null) {
            this.f = new LinkedHashMap();
        }
        Map<String, QueryParameter> map = this.e;
        if (map != null) {
            this.f.putAll(map);
            this.e = null;
        }
    }

    public final /* synthetic */ void l(Map.Entry entry) {
        addQueryParameter((String) entry.getKey(), (String) entry.getValue());
    }

    public final UrlBuilder m(String str, UrlTokenizerState urlTokenizerState) {
        UrlTokenizer urlTokenizer = new UrlTokenizer(str, urlTokenizerState);
        while (urlTokenizer.d()) {
            UrlToken urlTokenA = urlTokenizer.a();
            String strG = g(urlTokenA.g());
            int i2 = AnonymousClass1.a[urlTokenA.h().ordinal()];
            if (i2 == 1) {
                this.a = strG;
            } else if (i2 == 2) {
                this.b = strG;
            } else if (i2 == 3) {
                this.c = strG == null ? null : Integer.valueOf(Integer.parseInt(strG));
            } else if (i2 == 4) {
                String str2 = this.d;
                if (str2 == null || "/".equals(str2) || !"/".equals(strG)) {
                    this.d = strG;
                }
            } else if (i2 == 5) {
                CoreUtils.parseQueryParameters(strG).forEachRemaining(new Consumer() { // from class: com.azure.core.util.h1
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        this.a.l((Map.Entry) obj);
                    }
                });
            }
        }
        return this;
    }

    public UrlBuilder setHost(String str) {
        if (str == null || str.isEmpty()) {
            this.b = null;
        } else {
            m(str, UrlTokenizerState.SCHEME_OR_HOST);
        }
        return this;
    }

    public UrlBuilder setPath(String str) {
        if (str == null || str.isEmpty()) {
            this.d = null;
        } else {
            m(str, UrlTokenizerState.PATH);
        }
        return this;
    }

    public UrlBuilder setPort(String str) {
        if (!CoreUtils.isNullOrEmpty(str)) {
            return m(str, UrlTokenizerState.PORT);
        }
        this.c = null;
        return this;
    }

    public UrlBuilder setQuery(String str) {
        return (str == null || str.isEmpty()) ? clearQuery() : m(str, UrlTokenizerState.QUERY);
    }

    public UrlBuilder setQueryParameter(String str, String str2) {
        h();
        this.f.put(str, new QueryParameter(str, str2));
        return this;
    }

    public UrlBuilder setScheme(String str) {
        if (str == null || str.isEmpty()) {
            this.a = null;
        } else {
            m(str, UrlTokenizerState.SCHEME);
        }
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.d;
        if (str == null || (!str.startsWith(JPushConstants.HTTP_PRE) && !this.d.startsWith(JPushConstants.HTTPS_PRE))) {
            String str2 = this.a;
            if (str2 != null) {
                sb.append(str2);
                if (!this.a.endsWith("://")) {
                    sb.append("://");
                }
            }
            String str3 = this.b;
            if (str3 != null) {
                sb.append(str3);
            }
        }
        if (this.c != null) {
            sb.append(':');
            sb.append(this.c);
        }
        if (this.d != null) {
            if (sb.length() != 0 && !this.d.startsWith("/")) {
                sb.append('/');
            }
            sb.append(this.d);
        }
        e(sb);
        return sb.toString();
    }

    public URL toUrl() throws MalformedURLException {
        return ImplUtils.createUrl(toString());
    }

    public UrlBuilder(Map<String, QueryParameter> map) {
        this.e = map;
    }

    public UrlBuilder setPort(int i2) {
        this.c = Integer.valueOf(i2);
        return this;
    }

    public static UrlBuilder parse(URL url) {
        return ImplUtils.parseUrl(url, true);
    }
}
