package com.azure.core.util.serializer;

import com.azure.core.implementation.serializer.DefaultJsonSerializer;
import java.util.Iterator;
import java.util.ServiceLoader;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class JsonSerializerProviders {
    public static JsonSerializerProvider a;
    public static boolean b;

    public static synchronized void a() {
        if (b) {
            return;
        }
        b = true;
        Iterator it = ServiceLoader.load(JsonSerializerProvider.class, JsonSerializerProviders.class.getClassLoader()).iterator();
        if (it.hasNext()) {
            a = (JsonSerializerProvider) it.next();
        }
    }

    public static JsonSerializer createInstance() {
        return createInstance(false);
    }

    public static JsonSerializer createInstance(boolean z) {
        if (a == null) {
            a();
        }
        JsonSerializerProvider jsonSerializerProvider = a;
        if (jsonSerializerProvider != null) {
            return jsonSerializerProvider.createInstance();
        }
        if (z) {
            return new DefaultJsonSerializer();
        }
        throw new IllegalStateException("A request was made to load the default JSON serializer provider but one could not be found on the classpath. If you are using a dependency manager, consider including a dependency on azure-core-serializer-json-jackson or azure-core-serializer-json-gson. Depending on your existing dependencies, you have the choice of Jackson or GSON implementations. Additionally, refer to https://aka.ms/azsdk/java/docs/custom-jsonserializer to learn about writing your own implementation.");
    }
}
