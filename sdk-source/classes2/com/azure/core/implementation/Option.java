package com.azure.core.implementation;

import com.azure.core.util.logging.ClientLogger;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class Option<T> {
    public static final ClientLogger c = new ClientLogger((Class<?>) Option.class);
    public static final Option<?> d = new Option<>();
    public static final Option<?> e = new Option<>(null);
    public final boolean a;
    public final T b;

    public Option() {
        this.a = false;
        this.b = null;
    }

    public static <T> Option<T> empty() {
        return (Option<T>) e;
    }

    public static <T> Option<T> of(T t) {
        return t == null ? empty() : new Option<>(t);
    }

    public static <T> Option<T> uninitialized() {
        return (Option<T>) d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Option)) {
            return false;
        }
        Option option = (Option) obj;
        if (this.a ^ option.a) {
            return false;
        }
        return Objects.equals(this.b, option.b);
    }

    public T getValue() {
        if (this.a) {
            return this.b;
        }
        throw c.logExceptionAsError(new NoSuchElementException("No value initialized"));
    }

    public int hashCode() {
        if (this.a) {
            return Objects.hashCode(this.b);
        }
        return -1;
    }

    public boolean isInitialized() {
        return this.a;
    }

    public Option(T t) {
        this.a = true;
        this.b = t;
    }
}
