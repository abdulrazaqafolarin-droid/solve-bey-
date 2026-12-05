package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.util.TokenBuffer;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class ExternalTypeHandler {
    public final JavaType a;
    public final ExtTypedProperty[] b;
    public final Map<String, Object> c;
    public final String[] d;
    public final TokenBuffer[] e;

    public static class Builder {
        public final JavaType a;
        public final List<ExtTypedProperty> b = new ArrayList();
        public final Map<String, Object> c = new HashMap();

        public Builder(JavaType javaType) {
            this.a = javaType;
        }

        public final void a(String str, Integer num) {
            Object obj = this.c.get(str);
            if (obj == null) {
                this.c.put(str, num);
                return;
            }
            if (obj instanceof List) {
                ((List) obj).add(num);
                return;
            }
            LinkedList linkedList = new LinkedList();
            linkedList.add(obj);
            linkedList.add(num);
            this.c.put(str, linkedList);
        }

        public void addExternal(SettableBeanProperty settableBeanProperty, TypeDeserializer typeDeserializer) {
            Integer numValueOf = Integer.valueOf(this.b.size());
            this.b.add(new ExtTypedProperty(settableBeanProperty, typeDeserializer));
            a(settableBeanProperty.getName(), numValueOf);
            a(typeDeserializer.getPropertyName(), numValueOf);
        }

        public ExternalTypeHandler build(BeanPropertyMap beanPropertyMap) {
            int size = this.b.size();
            ExtTypedProperty[] extTypedPropertyArr = new ExtTypedProperty[size];
            for (int i = 0; i < size; i++) {
                ExtTypedProperty extTypedProperty = this.b.get(i);
                SettableBeanProperty settableBeanPropertyFind = beanPropertyMap.find(extTypedProperty.d());
                if (settableBeanPropertyFind != null) {
                    extTypedProperty.g(settableBeanPropertyFind);
                }
                extTypedPropertyArr[i] = extTypedProperty;
            }
            return new ExternalTypeHandler(this.a, extTypedPropertyArr, this.c, null, null);
        }
    }

    public static final class ExtTypedProperty {
        public final SettableBeanProperty a;
        public final TypeDeserializer b;
        public final String c;
        public SettableBeanProperty d;

        public ExtTypedProperty(SettableBeanProperty settableBeanProperty, TypeDeserializer typeDeserializer) {
            this.a = settableBeanProperty;
            this.b = typeDeserializer;
            this.c = typeDeserializer.getPropertyName();
        }

        public String a() {
            Class<?> defaultImpl = this.b.getDefaultImpl();
            if (defaultImpl == null) {
                return null;
            }
            return this.b.getTypeIdResolver().idFromValueAndType(null, defaultImpl);
        }

        public SettableBeanProperty b() {
            return this.a;
        }

        public SettableBeanProperty c() {
            return this.d;
        }

        public String d() {
            return this.c;
        }

        public boolean e() {
            return this.b.hasDefaultImpl();
        }

        public boolean f(String str) {
            return str.equals(this.c);
        }

        public void g(SettableBeanProperty settableBeanProperty) {
            this.d = settableBeanProperty;
        }
    }

    public ExternalTypeHandler(JavaType javaType, ExtTypedProperty[] extTypedPropertyArr, Map<String, Object> map, String[] strArr, TokenBuffer[] tokenBufferArr) {
        this.a = javaType;
        this.b = extTypedPropertyArr;
        this.c = map;
        this.d = strArr;
        this.e = tokenBufferArr;
    }

    public static Builder builder(JavaType javaType) {
        return new Builder(javaType);
    }

    public final Object _deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, int i, String str) throws IOException {
        JsonParser jsonParserAsParser = this.e[i].asParser(jsonParser);
        if (jsonParserAsParser.nextToken() == JsonToken.VALUE_NULL) {
            return null;
        }
        TokenBuffer tokenBufferBufferForInputBuffering = deserializationContext.bufferForInputBuffering(jsonParser);
        tokenBufferBufferForInputBuffering.writeStartArray();
        tokenBufferBufferForInputBuffering.writeString(str);
        tokenBufferBufferForInputBuffering.copyCurrentStructure(jsonParserAsParser);
        tokenBufferBufferForInputBuffering.writeEndArray();
        JsonParser jsonParserAsParser2 = tokenBufferBufferForInputBuffering.asParser(jsonParser);
        jsonParserAsParser2.nextToken();
        return this.b[i].b().deserialize(jsonParserAsParser2, deserializationContext);
    }

    public final void _deserializeAndSet(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, int i, String str) throws IOException {
        if (str == null) {
            deserializationContext.reportInputMismatch(this.a, "Internal error in external Type Id handling: `null` type id passed", new Object[0]);
        }
        JsonParser jsonParserAsParser = this.e[i].asParser(jsonParser);
        if (jsonParserAsParser.nextToken() == JsonToken.VALUE_NULL) {
            this.b[i].b().set(obj, null);
            return;
        }
        TokenBuffer tokenBufferBufferForInputBuffering = deserializationContext.bufferForInputBuffering(jsonParser);
        tokenBufferBufferForInputBuffering.writeStartArray();
        tokenBufferBufferForInputBuffering.writeString(str);
        tokenBufferBufferForInputBuffering.copyCurrentStructure(jsonParserAsParser);
        tokenBufferBufferForInputBuffering.writeEndArray();
        JsonParser jsonParserAsParser2 = tokenBufferBufferForInputBuffering.asParser(jsonParser);
        jsonParserAsParser2.nextToken();
        this.b[i].b().deserializeAndSet(jsonParserAsParser2, deserializationContext, obj);
    }

    public final boolean a(JsonParser jsonParser, DeserializationContext deserializationContext, String str, Object obj, String str2, int i) throws IOException {
        if (!this.b[i].f(str)) {
            return false;
        }
        if (obj == null || this.e[i] == null) {
            this.d[i] = str2;
            return true;
        }
        _deserializeAndSet(jsonParser, deserializationContext, obj, i, str2);
        this.e[i] = null;
        return true;
    }

    public Object complete(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        int length = this.b.length;
        for (int i = 0; i < length; i++) {
            String strA = this.d[i];
            ExtTypedProperty extTypedProperty = this.b[i];
            if (strA == null) {
                TokenBuffer tokenBuffer = this.e[i];
                if (tokenBuffer != null) {
                    if (tokenBuffer.firstToken().isScalarValue()) {
                        JsonParser jsonParserAsParser = tokenBuffer.asParser(jsonParser);
                        jsonParserAsParser.nextToken();
                        SettableBeanProperty settableBeanPropertyB = extTypedProperty.b();
                        Object objDeserializeIfNatural = TypeDeserializer.deserializeIfNatural(jsonParserAsParser, deserializationContext, settableBeanPropertyB.getType());
                        if (objDeserializeIfNatural != null) {
                            settableBeanPropertyB.set(obj, objDeserializeIfNatural);
                        }
                    }
                    if (extTypedProperty.e()) {
                        strA = extTypedProperty.a();
                        if (strA == null) {
                            deserializationContext.reportPropertyInputMismatch(this.a, extTypedProperty.b().getName(), "Invalid default type id for property '%s': `null` returned by TypeIdResolver", extTypedProperty.d());
                        }
                    } else {
                        deserializationContext.reportPropertyInputMismatch(this.a, extTypedProperty.b().getName(), "Missing external type id property '%s' (and no 'defaultImpl' specified)", extTypedProperty.d());
                    }
                }
            } else if (this.e[i] == null) {
                SettableBeanProperty settableBeanPropertyB2 = extTypedProperty.b();
                if (settableBeanPropertyB2.isRequired() || deserializationContext.isEnabled(DeserializationFeature.FAIL_ON_MISSING_EXTERNAL_TYPE_ID_PROPERTY)) {
                    deserializationContext.reportPropertyInputMismatch(obj.getClass(), settableBeanPropertyB2.getName(), "Missing property '%s' for external type id '%s'", settableBeanPropertyB2.getName(), extTypedProperty.d());
                }
                return obj;
            }
            _deserializeAndSet(jsonParser, deserializationContext, obj, i, strA);
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a3  */
    public boolean handlePropertyValue(JsonParser jsonParser, DeserializationContext deserializationContext, String str, Object obj) throws IOException {
        Object obj2 = this.c.get(str);
        if (obj2 == null) {
            return false;
        }
        if (obj2 instanceof List) {
            Iterator it = ((List) obj2).iterator();
            Integer num = (Integer) it.next();
            if (this.b[num.intValue()].f(str)) {
                String text = jsonParser.getText();
                jsonParser.skipChildren();
                this.d[num.intValue()] = text;
                while (it.hasNext()) {
                    this.d[((Integer) it.next()).intValue()] = text;
                }
            } else {
                TokenBuffer tokenBufferBufferAsCopyOfValue = deserializationContext.bufferAsCopyOfValue(jsonParser);
                this.e[num.intValue()] = tokenBufferBufferAsCopyOfValue;
                while (it.hasNext()) {
                    this.e[((Integer) it.next()).intValue()] = tokenBufferBufferAsCopyOfValue;
                }
            }
            return true;
        }
        int iIntValue = ((Integer) obj2).intValue();
        if (this.b[iIntValue].f(str)) {
            this.d[iIntValue] = jsonParser.getValueAsString();
            jsonParser.skipChildren();
            if (obj != null && this.e[iIntValue] != null) {
                String[] strArr = this.d;
                String str2 = strArr[iIntValue];
                strArr[iIntValue] = null;
                _deserializeAndSet(jsonParser, deserializationContext, obj, iIntValue, str2);
                this.e[iIntValue] = null;
            }
        } else {
            this.e[iIntValue] = deserializationContext.bufferAsCopyOfValue(jsonParser);
            if (obj != null && this.d[iIntValue] != null) {
                String[] strArr2 = this.d;
                String str3 = strArr2[iIntValue];
                strArr2[iIntValue] = null;
                _deserializeAndSet(jsonParser, deserializationContext, obj, iIntValue, str3);
                this.e[iIntValue] = null;
            }
        }
        return true;
    }

    public boolean handleTypePropertyValue(JsonParser jsonParser, DeserializationContext deserializationContext, String str, Object obj) throws IOException {
        Object obj2 = this.c.get(str);
        boolean z2 = false;
        if (obj2 == null) {
            return false;
        }
        String text = jsonParser.getText();
        if (!(obj2 instanceof List)) {
            return a(jsonParser, deserializationContext, str, obj, text, ((Integer) obj2).intValue());
        }
        Iterator it = ((List) obj2).iterator();
        while (it.hasNext()) {
            if (a(jsonParser, deserializationContext, str, obj, text, ((Integer) it.next()).intValue())) {
                z2 = true;
            }
        }
        return z2;
    }

    public ExternalTypeHandler start() {
        return new ExternalTypeHandler(this);
    }

    public ExternalTypeHandler(ExternalTypeHandler externalTypeHandler) {
        this.a = externalTypeHandler.a;
        ExtTypedProperty[] extTypedPropertyArr = externalTypeHandler.b;
        this.b = extTypedPropertyArr;
        this.c = externalTypeHandler.c;
        int length = extTypedPropertyArr.length;
        this.d = new String[length];
        this.e = new TokenBuffer[length];
    }

    public Object complete(JsonParser jsonParser, DeserializationContext deserializationContext, PropertyValueBuffer propertyValueBuffer, PropertyBasedCreator propertyBasedCreator) throws IOException {
        String strA;
        Object obj;
        int length = this.b.length;
        Object[] objArr = new Object[length];
        for (int i = 0; i < length; i++) {
            String str = this.d[i];
            ExtTypedProperty extTypedProperty = this.b[i];
            if (str == null) {
                TokenBuffer tokenBuffer = this.e[i];
                if (tokenBuffer != null && tokenBuffer.firstToken() != JsonToken.VALUE_NULL) {
                    if (!extTypedProperty.e()) {
                        deserializationContext.reportPropertyInputMismatch(this.a, extTypedProperty.b().getName(), "Missing external type id property '%s'", extTypedProperty.d());
                        strA = str;
                    } else {
                        strA = extTypedProperty.a();
                    }
                }
            } else if (this.e[i] == null) {
                SettableBeanProperty settableBeanPropertyB = extTypedProperty.b();
                if (settableBeanPropertyB.isRequired() || deserializationContext.isEnabled(DeserializationFeature.FAIL_ON_MISSING_EXTERNAL_TYPE_ID_PROPERTY)) {
                    strA = str;
                    strA = str;
                    strA = str;
                    deserializationContext.reportPropertyInputMismatch(this.a, settableBeanPropertyB.getName(), "Missing property '%s' for external type id '%s'", settableBeanPropertyB.getName(), this.b[i].d());
                    strA = str;
                }
            }
            strA = str;
            strA = str;
            strA = str;
            if (this.e[i] != null) {
                objArr[i] = _deserialize(jsonParser, deserializationContext, i, strA);
            }
            SettableBeanProperty settableBeanPropertyB2 = extTypedProperty.b();
            if (settableBeanPropertyB2.getCreatorIndex() >= 0) {
                propertyValueBuffer.assignParameter(settableBeanPropertyB2, objArr[i]);
                SettableBeanProperty settableBeanPropertyC = extTypedProperty.c();
                if (settableBeanPropertyC != null && settableBeanPropertyC.getCreatorIndex() >= 0) {
                    if (!settableBeanPropertyC.getType().hasRawClass(String.class)) {
                        obj = strA;
                        TokenBuffer tokenBufferBufferForInputBuffering = deserializationContext.bufferForInputBuffering(jsonParser);
                        tokenBufferBufferForInputBuffering.writeString(strA);
                        Object objDeserialize = settableBeanPropertyC.getValueDeserializer().deserialize(tokenBufferBufferForInputBuffering.asParserOnFirstToken(), deserializationContext);
                        tokenBufferBufferForInputBuffering.close();
                        obj = objDeserialize;
                    }
                    obj = strA;
                    propertyValueBuffer.assignParameter(settableBeanPropertyC, obj);
                }
            }
        }
        Object objBuild = propertyBasedCreator.build(deserializationContext, propertyValueBuffer);
        for (int i2 = 0; i2 < length; i2++) {
            SettableBeanProperty settableBeanPropertyB3 = this.b[i2].b();
            if (settableBeanPropertyB3.getCreatorIndex() < 0) {
                settableBeanPropertyB3.set(objBuild, objArr[i2]);
            }
        }
        return objBuild;
    }
}
