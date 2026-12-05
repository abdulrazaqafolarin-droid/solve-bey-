package com.azure.core.models;

import com.azure.json.JsonWriter;
import com.azure.json.WriteValueCallback;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final /* synthetic */ class u implements WriteValueCallback {
    public final void write(Object obj, Object obj2) {
        ((JsonWriter) obj).writeJson((GeoLinearRing) obj2);
    }
}
