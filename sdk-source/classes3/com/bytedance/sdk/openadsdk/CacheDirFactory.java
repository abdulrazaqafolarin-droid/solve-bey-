package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import com.bykv.vk.openvk.kq.kq.kq.kq.oq;
import com.bykv.vk.openvk.kq.kq.oq.kq.kq.kq;
import com.bytedance.sdk.component.utils.rjo;
import com.bytedance.sdk.openadsdk.core.sns;
import java.io.File;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class CacheDirFactory {
    public static volatile oq MEDIA_CACHE_DIR = null;
    public static String ROOT_DIR = null;
    public static final int SPLASH_USE_INTERNAL_STORAGE = 1;
    private static String kq;

    public static int getCacheType() {
        return 1;
    }

    public static String getDiskCacheDirPath(String str) {
        return getRootDir() + File.separator + str;
    }

    public static oq getICacheDir(int i) {
        return kq();
    }

    public static String getImageCacheDir(String str) {
        if (kq == null) {
            kq = getDiskCacheDirPath(str);
        }
        return kq;
    }

    public static String getRootDir() {
        if (!TextUtils.isEmpty(ROOT_DIR)) {
            return ROOT_DIR;
        }
        File fileKq = rjo.kq(sns.kq(), com.bytedance.sdk.openadsdk.multipro.oq.bob(), "tt_ad");
        if (fileKq.isFile()) {
            fileKq.delete();
        }
        if (!fileKq.exists()) {
            fileKq.mkdirs();
        }
        String absolutePath = fileKq.getAbsolutePath();
        ROOT_DIR = absolutePath;
        return absolutePath;
    }

    private static oq kq() {
        if (MEDIA_CACHE_DIR == null) {
            synchronized (CacheDirFactory.class) {
                try {
                    if (MEDIA_CACHE_DIR == null) {
                        kq kqVar = new kq();
                        MEDIA_CACHE_DIR = kqVar;
                        kqVar.kq(getRootDir());
                        MEDIA_CACHE_DIR.fou();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return MEDIA_CACHE_DIR;
    }
}
