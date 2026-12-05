package com.google.firebase.iid;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
@Deprecated
public interface InstanceIdResult {
    @NonNull
    String getId();

    @NonNull
    String getToken();
}
