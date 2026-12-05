package com.google.firebase.appcheck;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public abstract class AppCheckTokenResult {
    @Nullable
    public abstract Exception getError();

    @NonNull
    public abstract String getToken();
}
