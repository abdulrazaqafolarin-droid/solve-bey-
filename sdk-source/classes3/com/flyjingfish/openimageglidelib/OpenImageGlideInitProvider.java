package com.flyjingfish.openimageglidelib;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.flyjingfish.openimagelib.OpenImageConfig;
import com.flyjingfish.openimagelib.utils.OpenImageLogUtils;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class OpenImageGlideInitProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        OpenImageLogUtils.init(getContext().getApplicationContext());
        if (OpenImageConfig.getInstance().getBigImageHelper() == null) {
            OpenImageConfig.getInstance().setBigImageHelper(new GlideBigImageHelper());
        }
        if (OpenImageConfig.getInstance().getDownloadMediaHelper() != null) {
            return true;
        }
        OpenImageConfig.getInstance().setDownloadMediaHelper(new GlideDownloadMediaHelper());
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
