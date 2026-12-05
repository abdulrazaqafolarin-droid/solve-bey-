package com.flyjingfish.openimagelib.utils;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public enum SaveImageUtils {
    INSTANCE;

    private final ExecutorService cThreadPool = Executors.newFixedThreadPool(5);
    private final Handler handler = new Handler(Looper.getMainLooper());

    public interface OnSaveFinish {
        void onFinish(String str);
    }

    SaveImageUtils() {
    }

    public void saveFile(final Context context, final File file, final boolean z2, final OnSaveFinish onSaveFinish) {
        this.cThreadPool.submit(new Runnable() { // from class: com.flyjingfish.openimagelib.utils.c
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.a.e(context, file, z2, onSaveFinish);
            }
        });
    }

    /* JADX INFO: renamed from: saveFileIgnoreThread, reason: merged with bridge method [inline-methods] */
    public void e(Context context, File file, boolean z2, final OnSaveFinish onSaveFinish) throws Throwable {
        final String strF = FileUtils.f(context, file, z2);
        if (onSaveFinish != null) {
            this.handler.post(new Runnable() { // from class: com.flyjingfish.openimagelib.utils.b
                @Override // java.lang.Runnable
                public final void run() {
                    onSaveFinish.onFinish(strF);
                }
            });
        }
    }
}
