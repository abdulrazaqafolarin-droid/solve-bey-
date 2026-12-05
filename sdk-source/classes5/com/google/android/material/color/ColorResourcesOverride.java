package com.google.android.material.color;

import android.content.Context;
import android.os.Build;
import androidx.annotation.Nullable;
import androidx.core.os.BuildCompat;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
interface ColorResourcesOverride {
    @Nullable
    static ColorResourcesOverride getInstance() {
        int i = Build.VERSION.SDK_INT;
        if (30 <= i && i <= 33) {
            return ResourcesLoaderColorResourcesOverride.getInstance();
        }
        if (BuildCompat.isAtLeastU()) {
            return ResourcesLoaderColorResourcesOverride.getInstance();
        }
        return null;
    }

    boolean applyIfPossible(Context context, Map<Integer, Integer> map);
}
