package com.mathsolvenow.panda.app.ad;

import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.ad.cloudx.bid.OcrCXbidHelper;
import com.mathsolvenow.panda.app.ad.helper.BaseAdHelper;
import com.mathsolvenow.panda.app.ad.helper.InterstitialFollowUpBackAdHelper;
import com.mathsolvenow.panda.app.util.ABTest;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AppOpenAdPreloader.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/AppOpenAdPreloader;", "", "<init>", "()V", "", "preloadAds", "f", "g", "h", "c", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppOpenAdPreloader {

    @NotNull
    public static final AppOpenAdPreloader INSTANCE = new AppOpenAdPreloader();

    public static final void d() {
        BaseAdHelper.loadAdOfReload$default(InterstitialFollowUpBackAdHelper.INSTANCE, null, 1, null);
    }

    public static final boolean e() {
        INSTANCE.c();
        return false;
    }

    public final void c() {
        LogUtils.INSTANCE.debugInfo("广告服务", "预加载开屏广告");
        h();
        f();
        g();
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.app.ad.k
            @Override // java.lang.Runnable
            public final void run() {
                AppOpenAdPreloader.d();
            }
        }, 10000L);
    }

    public final void f() {
        LogUtils.INSTANCE.debugInfo("广告服务", "开始预加载ocr插页广告");
        OcrAdExperimentHelper ocrAdExperimentHelper = OcrAdExperimentHelper.INSTANCE;
        ocrAdExperimentHelper.initAdRequest();
        ocrAdExperimentHelper.loadAds();
        if (ABTest.INSTANCE.isCloudXExperiment()) {
            OcrCXbidHelper.INSTANCE.preheatCloudX();
        }
    }

    public final void g() {
        LogUtils.INSTANCE.debugInfo("广告服务", "开始预加载解题返回位置插页广告");
        SolveBackAdHelper solveBackAdHelper = SolveBackAdHelper.INSTANCE;
        solveBackAdHelper.initAdRequest();
        solveBackAdHelper.loadAds();
    }

    public final void h() {
        LogUtils.INSTANCE.debugInfo("广告服务", "开始预加载热启开屏位置插页广告");
        AppOpenPaulHelper appOpenPaulHelper = AppOpenPaulHelper.INSTANCE;
        appOpenPaulHelper.initAdRequest();
        appOpenPaulHelper.loadAds();
    }

    public final void preloadAds() {
        Looper.getMainLooper().getQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.mathsolvenow.panda.app.ad.j
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                return AppOpenAdPreloader.e();
            }
        });
    }
}
