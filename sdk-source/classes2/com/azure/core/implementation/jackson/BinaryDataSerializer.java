package com.azure.core.implementation.jackson;

import com.azure.core.implementation.util.BinaryDataContent;
import com.azure.core.implementation.util.BinaryDataContentType;
import com.azure.core.implementation.util.BinaryDataHelper;
import com.azure.core.util.BinaryData;
import com.azure.core.util.logging.ClientLogger;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.module.SimpleModule;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class BinaryDataSerializer extends JsonSerializer<BinaryData> {
    public static final ClientLogger a = new ClientLogger((Class<?>) BinaryDataSerializer.class);

    /* JADX INFO: renamed from: com.azure.core.implementation.jackson.BinaryDataSerializer$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BinaryDataContentType.values().length];
            a = iArr;
            try {
                iArr[BinaryDataContentType.BINARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[BinaryDataContentType.OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[BinaryDataContentType.TEXT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static SimpleModule d() {
        SimpleModule simpleModule = new SimpleModule();
        simpleModule.addSerializer(BinaryData.class, new BinaryDataSerializer());
        return simpleModule;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void serialize(BinaryData binaryData, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        if (binaryData == null) {
            return;
        }
        BinaryDataContent content = BinaryDataHelper.getContent(binaryData);
        int i2 = AnonymousClass1.a[content.getContentType().ordinal()];
        if (i2 == 1) {
            jsonGenerator.writeBinary(content.toBytes());
            return;
        }
        if (i2 == 2) {
            jsonGenerator.writeRawValue(content.toString());
            return;
        }
        if (i2 == 3) {
            jsonGenerator.writeString(content.toString());
            return;
        }
        throw a.logExceptionAsError(new IllegalStateException("Unsupported BinaryData content type: " + content.getClass().getName()));
    }
}
