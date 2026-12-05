package com.azure.core.implementation.jackson;

import com.azure.core.implementation.Option;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.fasterxml.jackson.databind.ser.BeanSerializerModifier;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class OptionPropertiesModifier extends BeanSerializerModifier {
    public List<BeanPropertyWriter> changeProperties(SerializationConfig serializationConfig, BeanDescription beanDescription, List<BeanPropertyWriter> list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            BeanPropertyWriter beanPropertyWriter = list.get(i2);
            if (beanPropertyWriter.getType().isTypeOrSubTypeOf(Option.class)) {
                list.set(i2, new OptionBeanPropertyWriter(beanPropertyWriter));
            }
        }
        return list;
    }
}
