package com.azure.core.implementation.jackson;

import com.azure.core.annotation.JsonFlatten;
import com.azure.core.implementation.TypeUtil;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.deser.BeanDeserializerModifier;
import com.fasterxml.jackson.databind.deser.ResolvableDeserializer;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class AdditionalPropertiesDeserializer extends StdDeserializer<Object> implements ResolvableDeserializer {
    private static final long serialVersionUID = 700052863615540646L;
    private final JsonDeserializer<?> defaultDeserializer;
    private final ObjectMapper mapper;

    public AdditionalPropertiesDeserializer(Class<?> cls, JsonDeserializer<?> jsonDeserializer, ObjectMapper objectMapper) {
        super(cls);
        this.defaultDeserializer = jsonDeserializer;
        this.mapper = objectMapper;
    }

    public static SimpleModule a(final ObjectMapper objectMapper) {
        SimpleModule simpleModule = new SimpleModule();
        simpleModule.setDeserializerModifier(new BeanDeserializerModifier() { // from class: com.azure.core.implementation.jackson.AdditionalPropertiesDeserializer.1
            public JsonDeserializer<?> modifyDeserializer(DeserializationConfig deserializationConfig, BeanDescription beanDescription, JsonDeserializer<?> jsonDeserializer) {
                JsonProperty annotation;
                Iterator<Class<?>> it = TypeUtil.getAllClasses(beanDescription.getBeanClass()).iterator();
                while (it.hasNext()) {
                    for (Field field : it.next().getDeclaredFields()) {
                        if ("additionalProperties".equalsIgnoreCase(field.getName()) && (annotation = field.getAnnotation(JsonProperty.class)) != null && annotation.value().isEmpty()) {
                            return new AdditionalPropertiesDeserializer(beanDescription.getBeanClass(), jsonDeserializer, objectMapper);
                        }
                    }
                }
                return jsonDeserializer;
            }
        });
        return simpleModule;
    }

    public static int c(String str) {
        int i2;
        int iIndexOf = 0;
        do {
            iIndexOf = str.indexOf(46, iIndexOf);
            if (iIndexOf == -1) {
                return -1;
            }
            i2 = iIndexOf - 2;
            if (i2 >= 0) {
                if (str.charAt(iIndexOf - 1) != '\\') {
                    break;
                }
            } else {
                return iIndexOf;
            }
        } while (str.charAt(i2) == '\\');
        return iIndexOf;
    }

    public static String d(String str) {
        int iC = c(str);
        return iC == -1 ? str : str.substring(0, iC);
    }

    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        ObjectNode tree = this.mapper.readTree(jsonParser);
        ObjectNode objectNodeDeepCopy = tree.deepCopy();
        Class clsHandledType = this.defaultDeserializer.handledType();
        boolean z = clsHandledType.getAnnotation(JsonFlatten.class) != null;
        Iterator<Class<?>> it = TypeUtil.getAllClasses(clsHandledType).iterator();
        while (it.hasNext()) {
            for (Field field : it.next().getDeclaredFields()) {
                if (!field.isSynthetic()) {
                    String strValue = field.getAnnotation(JsonProperty.class).value();
                    if (z) {
                        strValue = d(strValue);
                    }
                    if (!strValue.isEmpty() && objectNodeDeepCopy.has(strValue)) {
                        objectNodeDeepCopy.remove(strValue);
                    }
                }
            }
        }
        tree.set("additionalProperties", objectNodeDeepCopy);
        JsonParser jsonParserCreateParser = new JsonFactory().createParser(tree.toString());
        jsonParserCreateParser.nextToken();
        return this.defaultDeserializer.deserialize(jsonParserCreateParser, deserializationContext);
    }

    public void resolve(DeserializationContext deserializationContext) throws JsonMappingException {
        this.defaultDeserializer.resolve(deserializationContext);
    }
}
