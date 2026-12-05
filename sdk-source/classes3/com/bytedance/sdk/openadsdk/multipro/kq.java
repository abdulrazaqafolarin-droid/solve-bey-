package com.bytedance.sdk.openadsdk.multipro;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public interface kq {
    int kq(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr);

    int kq(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr);

    Cursor kq(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2);

    Uri kq(@NonNull Uri uri, @Nullable ContentValues contentValues);

    @NonNull
    String kq();

    String kq(@NonNull Uri uri);
}
