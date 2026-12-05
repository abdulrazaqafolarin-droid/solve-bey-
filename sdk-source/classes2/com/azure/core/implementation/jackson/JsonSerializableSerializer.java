package com.azure.core.implementation.jackson;

import com.azure.core.implementation.ReflectionSerializable;
import com.azure.json.JsonSerializable;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.Module;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.databind.ser.BeanSerializerBuilder;
import com.fasterxml.jackson.databind.ser.BeanSerializerModifier;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class JsonSerializableSerializer extends JsonSerializer<JsonSerializable> {
    public static Module d() {
        return new SimpleModule().setSerializerModifier(new BeanSerializerModifier() { // from class: com.azure.core.implementation.jackson.JsonSerializableSerializer.1
            public JsonSerializer<?> modifySerializer(SerializationConfig serializationConfig, BeanDescription beanDescription, JsonSerializer<?> jsonSerializer) {
                return ReflectionSerializable.supportsJsonSerializable(beanDescription.getBeanClass()) ? new JsonSerializableSerializer() : jsonSerializer;
            }

            public BeanSerializerBuilder updateBuilder(SerializationConfig serializationConfig, BeanDescription beanDescription, BeanSerializerBuilder beanSerializerBuilder) {
                return ReflectionSerializable.supportsJsonSerializable(beanDescription.getBeanClass()) ? new BeanSerializerBuilder(beanDescription) { // from class: com.azure.core.implementation.jackson.JsonSerializableSerializer.1.1
                    public JsonSerializer<?> build() {
                        return new JsonSerializableSerializer();
                    }
                } : beanSerializerBuilder;
            }
        });
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void serialize(JsonSerializable jsonSerializable, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        new JacksonJsonWriter(jsonGenerator).writeJson(jsonSerializable);
    }

    public Class<JsonSerializable> handledType() {
        return JsonSerializable.class;
    }
}
