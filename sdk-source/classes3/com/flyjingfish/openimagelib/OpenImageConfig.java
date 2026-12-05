package com.flyjingfish.openimagelib;

import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import com.flyjingfish.openimagelib.listener.BigImageHelper;
import com.flyjingfish.openimagelib.listener.DownloadMediaHelper;
import com.flyjingfish.openimagelib.listener.ImageFragmentCreate;
import com.flyjingfish.openimagelib.listener.VideoFragmentCreate;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class OpenImageConfig {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static volatile OpenImageConfig f417n;
    public BigImageHelper a;
    public DownloadMediaHelper b;
    public ImageFragmentCreate c;
    public VideoFragmentCreate d;
    public boolean e;
    public boolean f;
    public float g;
    protected boolean isReadMode = true;
    protected boolean supportSuperBigImage = true;
    protected float readModeRule = 2.0f;
    public boolean h = true;
    public boolean i = true;
    public int j = 1;
    public boolean k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f418l = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f419m = -1;

    public static OpenImageConfig getInstance() {
        if (f417n == null) {
            synchronized (OpenImageConfig.class) {
                try {
                    if (f417n == null) {
                        f417n = new OpenImageConfig();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f417n;
    }

    public void closePreload() {
        this.k = true;
        this.j = -1;
    }

    public BigImageHelper getBigImageHelper() {
        return this.a;
    }

    public DownloadMediaHelper getDownloadMediaHelper() {
        return this.b;
    }

    public ImageFragmentCreate getImageFragmentCreate() {
        return this.c;
    }

    public int getPreloadCount() {
        return this.j;
    }

    public float getReadModeRule() {
        return this.readModeRule;
    }

    public int getScaledTouchSlop() {
        return this.f419m;
    }

    public float getTouchCloseScale() {
        return this.g;
    }

    public VideoFragmentCreate getVideoFragmentCreate() {
        return this.d;
    }

    public boolean isBothLoadCover() {
        return this.f418l;
    }

    public boolean isDisEnableClickClose() {
        return this.f;
    }

    public boolean isDisEnableTouchClose() {
        return this.e;
    }

    public boolean isFixAndroid12OnBackPressed() {
        return this.i;
    }

    public boolean isFixSharedAnimMemoryLeaks() {
        return this.h;
    }

    public boolean isLazyPreload() {
        return this.k;
    }

    public boolean isReadMode() {
        return this.isReadMode;
    }

    public boolean isSupportSuperBigImage() {
        return this.supportSuperBigImage;
    }

    public void setBigImageHelper(BigImageHelper bigImageHelper) {
        this.a = bigImageHelper;
    }

    public void setBothLoadCover(boolean z2) {
        this.f418l = z2;
    }

    public void setDisEnableClickClose(boolean z2) {
        this.f = z2;
    }

    public void setDisEnableTouchClose(boolean z2) {
        this.e = z2;
    }

    public void setDownloadMediaHelper(DownloadMediaHelper downloadMediaHelper) {
        this.b = downloadMediaHelper;
    }

    public void setFixAndroid12OnBackPressed(boolean z2) {
        this.i = z2;
    }

    public void setFixSharedAnimMemoryLeaks(boolean z2) {
        this.h = z2;
    }

    public void setImageFragmentCreate(ImageFragmentCreate imageFragmentCreate) {
        this.c = imageFragmentCreate;
    }

    public void setPreloadCount(boolean z2, @IntRange(from = 1, to = 10) int i) {
        this.k = z2;
        this.j = i;
    }

    public void setReadMode(boolean z2) {
        this.isReadMode = z2;
    }

    public void setReadModeRule(float f) {
        this.readModeRule = f;
    }

    public void setSupportSuperBigImage(boolean z2) {
        this.supportSuperBigImage = z2;
    }

    public void setTouchCloseScale(@FloatRange(from = 0.009999999776482582d, to = 0.9900000095367432d) float f) {
        this.g = f;
    }

    public void setVideoFragmentCreate(VideoFragmentCreate videoFragmentCreate) {
        this.d = videoFragmentCreate;
    }

    public void getScaledTouchSlop(int i) {
        this.f419m = i;
    }
}
