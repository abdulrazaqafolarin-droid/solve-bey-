package com.azure.core.util;

import java.time.Duration;
import java.util.Objects;
import java.util.function.Function;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ConfigurationPropertyBuilder<T> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String[] f1250j = new String[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Function<String, String> f1251k = new Function() { // from class: com.azure.core.util.t
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ConfigurationPropertyBuilder.c((String) obj);
        }
    };
    public static final Function<String, Boolean> l = new Function() { // from class: com.azure.core.util.u
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return Boolean.valueOf((String) obj);
        }
    };
    public static final Function<String, Duration> m = new Function() { // from class: com.azure.core.util.v
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ConfigurationPropertyBuilder.d((String) obj);
        }
    };
    public static final Function<String, Integer> n = new Function() { // from class: com.azure.core.util.w
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return Integer.valueOf((String) obj);
        }
    };
    public static final Function<String, String> o = Function.identity();
    public final String a;
    public final Function<String, T> b;
    public String[] c = f1250j;
    public String d;
    public String e;
    public T f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1252g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Function<String, String> f1253h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1254i;

    public ConfigurationPropertyBuilder(String str, Function<String, T> function) {
        Objects.requireNonNull(str, "'name' cannot be null");
        this.a = str;
        Objects.requireNonNull(function, "'converter' cannot be null");
        this.b = function;
    }

    public static /* synthetic */ Duration d(String str) {
        long j2 = Long.parseLong(str);
        if (j2 >= 0) {
            return Duration.ofMillis(j2);
        }
        throw new IllegalArgumentException("Duration can't be negative");
    }

    public static ConfigurationPropertyBuilder<Boolean> ofBoolean(String str) {
        return new ConfigurationPropertyBuilder(str, l).logValue(true);
    }

    public static ConfigurationPropertyBuilder<Duration> ofDuration(String str) {
        return new ConfigurationPropertyBuilder(str, m).logValue(true);
    }

    public static ConfigurationPropertyBuilder<Integer> ofInteger(String str) {
        return new ConfigurationPropertyBuilder(str, n).logValue(true);
    }

    public static ConfigurationPropertyBuilder<String> ofString(String str) {
        return new ConfigurationPropertyBuilder<>(str, o);
    }

    public ConfigurationPropertyBuilder<T> aliases(String... strArr) {
        this.c = strArr;
        return this;
    }

    public ConfigurationProperty<T> build() {
        return new ConfigurationProperty<>(this.a, this.f, this.f1254i, this.b, this.f1252g, this.d, this.e, this.c, this.f1253h);
    }

    public ConfigurationPropertyBuilder<T> defaultValue(T t) {
        this.f = t;
        return this;
    }

    public ConfigurationPropertyBuilder<T> environmentVariableName(String str) {
        this.d = str;
        return this;
    }

    public ConfigurationPropertyBuilder<T> logValue(boolean z) {
        if (z) {
            this.f1253h = f1251k;
        }
        return this;
    }

    public ConfigurationPropertyBuilder<T> required(boolean z) {
        this.f1254i = z;
        return this;
    }

    public ConfigurationPropertyBuilder<T> shared(boolean z) {
        this.f1252g = z;
        return this;
    }

    public ConfigurationPropertyBuilder<T> systemPropertyName(String str) {
        this.e = str;
        return this;
    }

    public static /* synthetic */ String c(String str) {
        return str;
    }
}
