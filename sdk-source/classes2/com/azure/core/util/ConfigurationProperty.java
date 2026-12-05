package com.azure.core.util;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ConfigurationProperty<T> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Function<String, String> f1246j = new Function() { // from class: com.azure.core.util.s
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ConfigurationProperty.b((String) obj);
        }
    };
    public final String a;
    public final List<String> b;
    public final String c;
    public final String d;
    public final Function<String, T> e;
    public final Function<String, String> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final T f1247g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f1248h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f1249i;

    public ConfigurationProperty(String str, T t, boolean z, Function<String, T> function, boolean z2, String str2, String str3, String[] strArr, Function<String, String> function2) {
        Objects.requireNonNull(str, "'name' cannot be null");
        this.a = str;
        Objects.requireNonNull(function, "'converter' cannot be null");
        this.e = function;
        this.c = str2;
        this.d = str3;
        this.b = strArr == null ? Collections.emptyList() : Arrays.asList(strArr);
        this.f1247g = t;
        this.f1249i = z;
        this.f1248h = z2;
        this.f = function2 == null ? f1246j : function2;
    }

    public static /* synthetic */ String b(String str) {
        return "redacted";
    }

    public Iterable<String> getAliases() {
        return this.b;
    }

    public Function<String, T> getConverter() {
        return this.e;
    }

    public T getDefaultValue() {
        return this.f1247g;
    }

    public String getEnvironmentVariableName() {
        return this.c;
    }

    public String getName() {
        return this.a;
    }

    public String getSystemPropertyName() {
        return this.d;
    }

    public Function<String, String> getValueSanitizer() {
        return this.f;
    }

    public boolean isRequired() {
        return this.f1249i;
    }

    public boolean isShared() {
        return this.f1248h;
    }
}
