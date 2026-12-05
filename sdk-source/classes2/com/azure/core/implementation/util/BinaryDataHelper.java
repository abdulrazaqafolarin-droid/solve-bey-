package com.azure.core.implementation.util;

import com.azure.core.util.BinaryData;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class BinaryDataHelper {
    public static BinaryDataAccessor a;

    public interface BinaryDataAccessor {
        BinaryData createBinaryData(BinaryDataContent binaryDataContent);

        BinaryDataContent getContent(BinaryData binaryData);
    }

    public static void a() {
        if (a == null) {
            BinaryData.fromString("");
        }
    }

    public static BinaryData createBinaryData(BinaryDataContent binaryDataContent) {
        a();
        return a.createBinaryData(binaryDataContent);
    }

    public static BinaryDataContent getContent(BinaryData binaryData) {
        a();
        return a.getContent(binaryData);
    }

    public static void setAccessor(BinaryDataAccessor binaryDataAccessor) {
        a = binaryDataAccessor;
    }
}
