package com.flyjingfish.openimagelib.listener;

import androidx.annotation.IdRes;
import com.flyjingfish.openimagelib.beans.OpenImageUrl;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public interface SourceImageViewIdGet<T extends OpenImageUrl> {
    @IdRes
    int getImageViewId(T t2, int i);
}
