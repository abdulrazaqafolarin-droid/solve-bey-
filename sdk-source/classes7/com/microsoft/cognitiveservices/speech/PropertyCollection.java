package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.unity3d.ads.metadata.MediationMetaData;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class PropertyCollection implements AutoCloseable {
    public SafeHandle a;

    public PropertyCollection(IntRef intRef) {
        this.a = null;
        if (intRef != null) {
            this.a = new SafeHandle(intRef.getValue(), SafeHandleType.PropertyCollection);
        }
    }

    private final native String getPropertyString(SafeHandle safeHandle, int i, String str, String str2);

    private final native long setPropertyString(SafeHandle safeHandle, int i, String str, String str2);

    @Override // java.lang.AutoCloseable
    public void close() {
        SafeHandle safeHandle = this.a;
        if (safeHandle != null) {
            safeHandle.close();
            this.a = null;
        }
    }

    public String getProperty(PropertyId propertyId) {
        Contracts.throwIfNull(this.a, "collection");
        return getPropertyString(this.a, propertyId.getValue(), null, "");
    }

    public void setProperty(PropertyId propertyId, String str) {
        Contracts.throwIfNull(this.a, "collection");
        Contracts.throwIfNull(str, TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE);
        Contracts.throwIfFail(setPropertyString(this.a, propertyId.getValue(), null, str));
    }

    public String getProperty(String str) {
        return getPropertyString(this.a, -1, str, "");
    }

    public void setProperty(String str, String str2) {
        Contracts.throwIfNull(this.a, "collection");
        Contracts.throwIfNullOrWhitespace(str, MediationMetaData.KEY_NAME);
        Contracts.throwIfNull(str2, TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE);
        Contracts.throwIfFail(setPropertyString(this.a, -1, str, str2));
    }

    public String getProperty(String str, String str2) {
        Contracts.throwIfNull(this.a, "collection");
        Contracts.throwIfNullOrWhitespace(str, MediationMetaData.KEY_NAME);
        return getPropertyString(this.a, -1, str, str2);
    }
}
