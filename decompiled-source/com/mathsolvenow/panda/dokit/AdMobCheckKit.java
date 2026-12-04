package com.mathsolvenow.panda.dokit;

import android.app.Activity;
import android.content.Context;
import com.blankj.utilcode.util.ToastUtils;
import com.didichuxing.doraemonkit.kit.AbstractKit;
import com.google.android.gms.ads.AdInspectorError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.OnAdInspectorClosedListener;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.R;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdMobCheckKit.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mathsolvenow/panda/dokit/AdMobCheckKit;", "Lcom/didichuxing/doraemonkit/kit/AbstractKit;", "<init>", "()V", RewardPlus.NAME, "", "getName", "()I", RewardPlus.ICON, "getIcon", "onAppInit", "", "context", "Landroid/content/Context;", "onClickWithReturn", "", "activity", "Landroid/app/Activity;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdMobCheckKit extends AbstractKit {
    public static final void b(AdInspectorError adInspectorError) {
        if (adInspectorError != null) {
            ToastUtils.showShort("广告检查器打开异常:" + adInspectorError, new Object[0]);
            LogUtils.INSTANCE.debugInfo("InterstitialAd", "广告检查器打开异常:" + adInspectorError);
        }
    }

    public int getIcon() {
        return R.mipmap.ic_alert_aitutor_success;
    }

    public int getName() {
        return R.string.dk_kit_ad;
    }

    public boolean onClickWithReturn(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        MobileAds.openAdInspector(activity, new OnAdInspectorClosedListener() { // from class: com.mathsolvenow.panda.dokit.e
            public final void onAdInspectorClosed(AdInspectorError adInspectorError) {
                AdMobCheckKit.b(adInspectorError);
            }
        });
        return true;
    }

    public void onAppInit(@Nullable Context context) {
    }
}
