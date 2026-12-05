package com.azure.core.implementation.jackson;

import com.azure.core.models.ResponseError;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.deser.BeanDeserializerModifier;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import com.fasterxml.jackson.databind.module.SimpleModule;
import java.io.IOException;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class ResponseErrorDeserializer extends StdDeserializer<Object> {
    public static final Pattern a = Pattern.compile("\"code\"", 2);
    public static final Pattern b = Pattern.compile("\"message\"", 2);
    public static final Pattern c = Pattern.compile("\"target\"", 2);
    public static final Pattern d = Pattern.compile("\"details\"", 2);
    private static final long serialVersionUID = 1;
    private final ObjectMapper mapper;

    public static SimpleModule a(final ObjectMapper objectMapper) {
        SimpleModule simpleModule = new SimpleModule();
        simpleModule.setDeserializerModifier(new BeanDeserializerModifier() { // from class: com.azure.core.implementation.jackson.ResponseErrorDeserializer.1
            public JsonDeserializer<?> modifyDeserializer(DeserializationConfig deserializationConfig, BeanDescription beanDescription, JsonDeserializer<?> jsonDeserializer) {
                return ResponseError.class.isAssignableFrom(beanDescription.getBeanClass()) ? new ResponseErrorDeserializer(beanDescription.getBeanClass(), objectMapper) : jsonDeserializer;
            }
        });
        return simpleModule;
    }

    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        jsonParser.setCodec(this.mapper);
        JsonNode valueAsTree = jsonParser.readValueAsTree();
        if (valueAsTree == null) {
            return null;
        }
        if (valueAsTree.get("error") != null) {
            valueAsTree = valueAsTree.get("error");
        }
        JsonParser jsonParserCreateParser = new JsonFactory().createParser(d.matcher(c.matcher(b.matcher(a.matcher(valueAsTree.toString()).replaceFirst("\"code\"")).replaceFirst("\"message\"")).replaceFirst("\"target\"")).replaceFirst("\"details\""));
        jsonParserCreateParser.setCodec(this.mapper);
        return jsonParserCreateParser.readValueAs(handledType());
    }

    public ResponseErrorDeserializer(Class<?> cls, ObjectMapper objectMapper) {
        super(cls);
        this.mapper = objectMapper;
    }
}
