package com.azure.core.models;

import com.azure.core.util.ExpandableStringEnum;
import com.fasterxml.jackson.annotation.JsonCreator;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class CloudEventDataFormat extends ExpandableStringEnum<CloudEventDataFormat> {
    public static final CloudEventDataFormat BYTES = (CloudEventDataFormat) ExpandableStringEnum.fromString("BYTES", CloudEventDataFormat.class);
    public static final CloudEventDataFormat JSON = (CloudEventDataFormat) ExpandableStringEnum.fromString("JSON", CloudEventDataFormat.class);

    @Deprecated
    public CloudEventDataFormat() {
    }

    @JsonCreator
    public static CloudEventDataFormat fromString(String str) {
        return (CloudEventDataFormat) ExpandableStringEnum.fromString(str, CloudEventDataFormat.class);
    }
}
