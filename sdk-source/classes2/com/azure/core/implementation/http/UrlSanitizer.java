package com.azure.core.implementation.http;

import com.azure.core.implementation.ImplUtils;
import com.azure.core.implementation.http.UrlSanitizer;
import com.azure.core.implementation.logging.LoggingKeys;
import com.azure.core.util.CoreUtils;
import com.azure.core.util.UrlBuilder;
import java.net.URL;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class UrlSanitizer {
    public static final Set<String> b = Collections.unmodifiableSet(new HashSet(Collections.singletonList("api-version")));
    public final Set<String> a;

    public UrlSanitizer(Collection<String> collection) {
        if (collection == null) {
            this.a = b;
            return;
        }
        Set<String> set = (Set) collection.stream().map(new Function() { // from class: j.i
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return UrlSanitizer.d((String) obj);
            }
        }).collect(Collectors.toSet());
        this.a = set;
        set.addAll(b);
    }

    public static /* synthetic */ String d(String str) {
        return str.toLowerCase(Locale.ROOT);
    }

    public final /* synthetic */ void c(UrlBuilder urlBuilder, Map.Entry entry) {
        if (this.a.contains(((String) entry.getKey()).toLowerCase(Locale.ROOT))) {
            urlBuilder.addQueryParameter((String) entry.getKey(), (String) entry.getValue());
        } else {
            urlBuilder.addQueryParameter((String) entry.getKey(), LoggingKeys.REDACTED_PLACEHOLDER);
        }
    }

    public String getRedactedUrl(URL url) {
        String query = url.getQuery();
        if (CoreUtils.isNullOrEmpty(query)) {
            return url.toString();
        }
        final UrlBuilder url2 = ImplUtils.parseUrl(url, false);
        CoreUtils.parseQueryParameters(query).forEachRemaining(new Consumer() { // from class: j.h
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.a.c(url2, (Map.Entry) obj);
            }
        });
        return url2.toString();
    }
}
