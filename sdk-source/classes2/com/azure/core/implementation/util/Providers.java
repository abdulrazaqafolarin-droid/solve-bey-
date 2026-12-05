package com.azure.core.implementation.util;

import com.azure.core.util.CoreUtils;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.logging.LogLevel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class Providers<TProvider, TInstance> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ClientLogger f1234h = new ClientLogger((Class<?>) Providers.class);
    public final TProvider a;
    public final String b;
    public final Map<String, TProvider> c;
    public final String d;
    public final boolean e;
    public final String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Class<TProvider> f1235g;

    public Providers(final Class<TProvider> cls, String str, String str2) {
        this.f1235g = cls;
        ServiceLoader serviceLoaderLoad = ServiceLoader.load(cls, Providers.class.getClassLoader());
        HashMap map = new HashMap();
        this.c = map;
        Iterator it = serviceLoaderLoad.iterator();
        if (it.hasNext()) {
            TProvider tprovider = (TProvider) it.next();
            this.a = tprovider;
            String name = tprovider.getClass().getName();
            this.b = name;
            map.put(name, tprovider);
            f1234h.log(LogLevel.VERBOSE, new Supplier() { // from class: com.azure.core.implementation.util.w
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.a.d(cls);
                }
            });
        } else {
            this.a = null;
            this.b = null;
        }
        while (it.hasNext()) {
            Object next = it.next();
            final String name2 = next.getClass().getName();
            this.c.put(name2, (TProvider) next);
            f1234h.log(LogLevel.VERBOSE, new Supplier() { // from class: com.azure.core.implementation.util.x
                @Override // java.util.function.Supplier
                public final Object get() {
                    return Providers.e(name2);
                }
            });
        }
        this.d = str;
        this.e = CoreUtils.isNullOrEmpty(str);
        this.f = str2;
    }

    public static /* synthetic */ String e(String str) {
        return "Additional provider found on the classpath: " + str;
    }

    public final String c(String str) {
        return "A request was made to use a specific " + this.f1235g.getSimpleName() + " but it wasn't found on the classpath. If you're using a dependency manager ensure you're including the dependency that provides the specific implementation. If you're including the specific implementation ensure that the " + this.f1235g.getSimpleName() + " service it supplies is being included in the 'META-INF/services' file '" + this.f1235g.getName() + "'. The requested provider was: " + str + ".";
    }

    public TInstance create(Function<TProvider, TInstance> function, TInstance tinstance, Class<? extends TProvider> cls) {
        String name;
        TProvider tprovider;
        if (cls == null && this.e) {
            name = this.b;
            tprovider = this.a;
            if (tprovider == null) {
                if (tinstance != null) {
                    return tinstance;
                }
                throw f1234h.logExceptionAsError(new IllegalStateException(this.f));
            }
        } else {
            name = cls == null ? this.d : cls.getName();
            tprovider = this.c.get(name);
            if (tprovider == null) {
                throw f1234h.logExceptionAsError(new IllegalStateException(c(name)));
            }
        }
        try {
            return function.apply(tprovider);
        } catch (ClassCastException e) {
            throw f1234h.logExceptionAsError(new IllegalStateException(c(name), e));
        }
    }

    public final /* synthetic */ String d(Class cls) {
        return "Using " + this.b + " as the default " + cls.getName() + ".";
    }
}
