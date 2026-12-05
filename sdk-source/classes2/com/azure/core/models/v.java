package com.azure.core.models;

import com.azure.json.JsonReader;
import com.azure.json.ReadValueCallback;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final /* synthetic */ class v implements ReadValueCallback {
    public final Object read(Object obj) {
        return GeoLinearRing.fromJson((JsonReader) obj);
    }
}
