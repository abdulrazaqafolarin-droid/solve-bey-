package com.azure.core.http;

import com.azure.core.implementation.util.HttpHeadersAccessHelper;
import com.azure.core.util.CoreUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class HttpHeaders implements Iterable<HttpHeader> {
    public final Map<String, HttpHeader> a;

    static {
        HttpHeadersAccessHelper.setAccessor(new HttpHeadersAccessHelper.HttpHeadersAccessor() { // from class: com.azure.core.http.HttpHeaders.1
            @Override // com.azure.core.implementation.util.HttpHeadersAccessHelper.HttpHeadersAccessor
            public void addInternal(HttpHeaders httpHeaders, String str, String str2, String str3) {
                httpHeaders.h(str, str2, str3);
            }

            @Override // com.azure.core.implementation.util.HttpHeadersAccessHelper.HttpHeadersAccessor
            public Map<String, HttpHeader> getRawHeaderMap(HttpHeaders httpHeaders) {
                return httpHeaders.a;
            }

            @Override // com.azure.core.implementation.util.HttpHeadersAccessHelper.HttpHeadersAccessor
            public void setInternal(HttpHeaders httpHeaders, String str, String str2, List<String> list) {
                httpHeaders.y(str, str2, list);
            }
        });
    }

    public HttpHeaders() {
        this.a = new HashMap();
    }

    public static String i(String str) {
        if (str == null) {
            return null;
        }
        return str.toLowerCase(Locale.ROOT);
    }

    public static /* synthetic */ HttpHeader p(String str, String str2, String str3, HttpHeader httpHeader) {
        if (httpHeader == null) {
            return new HttpHeader(str, str2);
        }
        httpHeader.addValue(str2);
        return httpHeader;
    }

    public static /* synthetic */ String u(HttpHeader httpHeader) {
        return httpHeader.getName() + "=" + httpHeader.getValue();
    }

    @Deprecated
    public HttpHeaders add(String str, String str2) {
        return h(i(str), str, str2);
    }

    @Deprecated
    public HttpHeader get(String str) {
        return j(i(str));
    }

    public int getSize() {
        return this.a.size();
    }

    @Deprecated
    public String getValue(String str) {
        return k(i(str));
    }

    @Deprecated
    public String[] getValues(String str) {
        return m(i(str));
    }

    public final HttpHeaders h(String str, final String str2, final String str3) {
        if (str2 != null && str3 != null) {
            this.a.compute(str, new BiFunction() { // from class: com.azure.core.http.b
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    return HttpHeaders.p(str2, str3, (String) obj, (HttpHeader) obj2);
                }
            });
        }
        return this;
    }

    @Override // java.lang.Iterable
    public Iterator<HttpHeader> iterator() {
        return this.a.values().iterator();
    }

    public final HttpHeader j(String str) {
        return this.a.get(str);
    }

    public final String k(String str) {
        HttpHeader httpHeaderJ = j(str);
        if (httpHeaderJ == null) {
            return null;
        }
        return httpHeaderJ.getValue();
    }

    public final String[] m(String str) {
        HttpHeader httpHeaderJ = j(str);
        if (httpHeaderJ == null) {
            return null;
        }
        return httpHeaderJ.getValues();
    }

    @Deprecated
    public HttpHeaders put(String str, String str2) {
        return set(str, str2);
    }

    public final /* synthetic */ void q(String str, HttpHeader httpHeader) {
        this.a.put(str, new HttpHeader(httpHeader.getName(), httpHeader.getValuesList()));
    }

    public final /* synthetic */ void r(String str, HttpHeader httpHeader) {
        y(str, httpHeader.getName(), httpHeader.getValuesList());
    }

    @Deprecated
    public HttpHeader remove(String str) {
        return w(i(str));
    }

    @Deprecated
    public HttpHeaders set(String str, String str2) {
        return x(i(str), str, str2);
    }

    public HttpHeaders setAll(Map<String, List<String>> map) {
        map.forEach(new BiConsumer() { // from class: com.azure.core.http.e
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                this.a.set((String) obj, (List<String>) obj2);
            }
        });
        return this;
    }

    public HttpHeaders setAllHttpHeaders(HttpHeaders httpHeaders) {
        if (httpHeaders != null) {
            httpHeaders.a.forEach(new BiConsumer() { // from class: com.azure.core.http.d
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    this.a.r((String) obj, (HttpHeader) obj2);
                }
            });
        }
        return this;
    }

    public Stream<HttpHeader> stream() {
        return this.a.values().stream();
    }

    public Map<String, String> toMap() {
        HashMap map = new HashMap();
        for (HttpHeader httpHeader : this.a.values()) {
            map.put(httpHeader.getName(), httpHeader.getValue());
        }
        return Collections.unmodifiableMap(map);
    }

    public String toString() {
        return (String) stream().map(new Function() { // from class: com.azure.core.http.f
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return HttpHeaders.u((HttpHeader) obj);
            }
        }).collect(Collectors.joining(", "));
    }

    public final HttpHeader w(String str) {
        return this.a.remove(str);
    }

    public final HttpHeaders x(String str, String str2, String str3) {
        if (str2 == null) {
            return this;
        }
        if (str3 == null) {
            w(str2);
        } else {
            this.a.put(str, new HttpHeader(str2, str3));
        }
        return this;
    }

    public final HttpHeaders y(String str, String str2, List<String> list) {
        if (str == null) {
            return this;
        }
        if (CoreUtils.isNullOrEmpty(list)) {
            w(str);
        } else {
            this.a.put(str, new HttpHeader(str2, list));
        }
        return this;
    }

    public HttpHeaders add(HttpHeaderName httpHeaderName, String str) {
        return h(httpHeaderName.getCaseInsensitiveName(), httpHeaderName.getCaseSensitiveName(), str);
    }

    public HttpHeader get(HttpHeaderName httpHeaderName) {
        return j(httpHeaderName.getCaseInsensitiveName());
    }

    public String getValue(HttpHeaderName httpHeaderName) {
        return k(httpHeaderName.getCaseInsensitiveName());
    }

    public String[] getValues(HttpHeaderName httpHeaderName) {
        return m(httpHeaderName.getCaseInsensitiveName());
    }

    public HttpHeader remove(HttpHeaderName httpHeaderName) {
        return w(httpHeaderName.getCaseInsensitiveName());
    }

    public HttpHeaders set(HttpHeaderName httpHeaderName, String str) {
        return x(httpHeaderName.getCaseInsensitiveName(), httpHeaderName.getCaseSensitiveName(), str);
    }

    public HttpHeaders(Map<String, String> map) {
        this.a = new HashMap(map.size());
        map.forEach(new BiConsumer() { // from class: com.azure.core.http.c
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                this.a.set((String) obj, (String) obj2);
            }
        });
    }

    @Deprecated
    public HttpHeaders set(String str, List<String> list) {
        return y(i(str), str, list);
    }

    public HttpHeaders set(HttpHeaderName httpHeaderName, List<String> list) {
        return y(httpHeaderName.getCaseInsensitiveName(), httpHeaderName.getCaseSensitiveName(), list);
    }

    public HttpHeaders(Iterable<HttpHeader> iterable) {
        this.a = new HashMap();
        for (HttpHeader httpHeader : iterable) {
            set(httpHeader.getName(), httpHeader.getValuesList());
        }
    }

    public HttpHeaders(HttpHeaders httpHeaders) {
        this.a = new HashMap((int) (httpHeaders.a.size() / 0.75f));
        httpHeaders.a.forEach(new BiConsumer() { // from class: com.azure.core.http.a
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                this.a.q((String) obj, (HttpHeader) obj2);
            }
        });
    }

    public HttpHeaders(int i2) {
        this.a = new HashMap(i2);
    }
}
