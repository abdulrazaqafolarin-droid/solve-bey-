package com.azure.core.models;

import com.azure.core.util.BinaryData;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class MessageContent {
    public BinaryData a;
    public String b;

    public BinaryData getBodyAsBinaryData() {
        return this.a;
    }

    public String getContentType() {
        return this.b;
    }

    public MessageContent setBodyAsBinaryData(BinaryData binaryData) {
        this.a = binaryData;
        return this;
    }

    public MessageContent setContentType(String str) {
        this.b = str;
        return this;
    }
}
