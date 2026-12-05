package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import java.io.File;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public interface Encoder<T> {
    boolean encode(@NonNull T t2, @NonNull File file, @NonNull Options options);
}
