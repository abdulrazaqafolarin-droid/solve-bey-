package com.azure.core.implementation;

import com.azure.core.models.GeoObject;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class GeoObjectHelper {
    public static GeoObjectAccessor a;

    public interface GeoObjectAccessor {
        Map<String, Object> getCustomProperties(GeoObject geoObject);
    }

    public static Map<String, Object> getCustomProperties(GeoObject geoObject) {
        return a.getCustomProperties(geoObject);
    }

    public static void setAccessor(GeoObjectAccessor geoObjectAccessor) {
        a = geoObjectAccessor;
    }
}
