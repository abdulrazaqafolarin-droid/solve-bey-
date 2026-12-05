package com.azure.core.implementation.jackson;

import com.azure.core.implementation.ReflectionSerializable;
import com.azure.core.implementation.ReflectionUtils;
import com.azure.core.implementation.ReflectiveInvoker;
import com.azure.core.util.logging.ClientLogger;
import com.azure.json.JsonReader;
import com.azure.json.JsonSerializable;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.Module;
import com.fasterxml.jackson.databind.deser.BeanDeserializerModifier;
import com.fasterxml.jackson.databind.module.SimpleModule;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class JsonSerializableDeserializer extends JsonDeserializer<JsonSerializable<?>> {
    public static final ClientLogger c = new ClientLogger((Class<?>) JsonSerializableDeserializer.class);
    public final Class<? extends JsonSerializable<?>> a;
    public final ReflectiveInvoker b;

    public JsonSerializableDeserializer(Class<? extends JsonSerializable<?>> cls) {
        this.a = cls;
        try {
            this.b = ReflectionUtils.getMethodInvoker(cls, cls.getDeclaredMethod("fromJson", JsonReader.class));
        } catch (Exception e) {
            throw c.logExceptionAsError(new IllegalStateException(e));
        }
    }

    public static Module d() {
        return new SimpleModule().setDeserializerModifier(new BeanDeserializerModifier() { // from class: com.azure.core.implementation.jackson.JsonSerializableDeserializer.1
            public JsonDeserializer<?> modifyDeserializer(DeserializationConfig deserializationConfig, BeanDescription beanDescription, JsonDeserializer<?> jsonDeserializer) {
                return ReflectionSerializable.supportsJsonSerializable(beanDescription.getBeanClass()) ? new JsonSerializableDeserializer(beanDescription.getBeanClass()) : jsonDeserializer;
            }
        });
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public JsonSerializable<?> deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        try {
            return this.a.cast(this.b.invokeStatic(AzureJsonUtils.b(jsonParser)));
        } catch (Exception e) {
            throw ((IOException) c.logThrowableAsError(e instanceof IOException ? (IOException) e : new IOException(e)));
        }
    }
}
