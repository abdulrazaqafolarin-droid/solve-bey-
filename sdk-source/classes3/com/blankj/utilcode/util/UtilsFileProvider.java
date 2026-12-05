package com.blankj.utilcode.util;

import android.app.Application;
import androidx.core.content.FileProvider;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class UtilsFileProvider extends FileProvider {
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onCreate() {
        Utils.init((Application) getContext().getApplicationContext());
        return true;
    }
}
