package com.azure.core.implementation.jackson;

import com.azure.core.implementation.Option;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.io.SerializedString;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanPropertyWriter;
import com.fasterxml.jackson.databind.util.NameTransformer;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class OptionBeanPropertyWriter extends BeanPropertyWriter {
    private static final long serialVersionUID = 1;

    public static final class UnwrappingOptionBeanPropertyWriter extends UnwrappingBeanPropertyWriter {
        private static final long serialVersionUID = 1;

        public UnwrappingOptionBeanPropertyWriter(BeanPropertyWriter beanPropertyWriter, NameTransformer nameTransformer) {
            super(beanPropertyWriter, nameTransformer);
        }

        public UnwrappingBeanPropertyWriter _new(NameTransformer nameTransformer, SerializedString serializedString) {
            return new UnwrappingOptionBeanPropertyWriter(this, nameTransformer, serializedString);
        }

        public void serializeAsField(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws Exception {
            Object obj2;
            if (((BeanPropertyWriter) this)._nullSerializer == null && ((obj2 = OptionBeanPropertyWriter.super.get(obj)) == null || obj2.equals(Option.uninitialized()))) {
                return;
            }
            super.serializeAsField(obj, jsonGenerator, serializerProvider);
        }

        public UnwrappingOptionBeanPropertyWriter(UnwrappingOptionBeanPropertyWriter unwrappingOptionBeanPropertyWriter, NameTransformer nameTransformer, SerializedString serializedString) {
            super(unwrappingOptionBeanPropertyWriter, nameTransformer, serializedString);
        }
    }

    public OptionBeanPropertyWriter(BeanPropertyWriter beanPropertyWriter) {
        super(beanPropertyWriter);
    }

    public BeanPropertyWriter _new(PropertyName propertyName) {
        return new OptionBeanPropertyWriter(this, propertyName);
    }

    public void serializeAsField(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws Exception {
        Object obj2;
        if (((BeanPropertyWriter) this)._nullSerializer == null && ((obj2 = super.get(obj)) == null || obj2.equals(Option.uninitialized()))) {
            return;
        }
        super.serializeAsField(obj, jsonGenerator, serializerProvider);
    }

    public BeanPropertyWriter unwrappingWriter(NameTransformer nameTransformer) {
        return new UnwrappingOptionBeanPropertyWriter(this, nameTransformer);
    }

    public OptionBeanPropertyWriter(OptionBeanPropertyWriter optionBeanPropertyWriter, PropertyName propertyName) {
        super(optionBeanPropertyWriter, propertyName);
    }
}
