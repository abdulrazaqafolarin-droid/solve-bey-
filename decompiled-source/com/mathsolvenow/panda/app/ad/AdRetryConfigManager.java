package com.mathsolvenow.panda.app.ad;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.util.AppConstantInfo;
import com.mathsolvenow.panda.preference.Preferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AdRetryConfigManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u0003J\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/AdRetryConfigManager;", "", "<init>", "()V", "Lcom/mathsolvenow/panda/app/ad/AdType;", "adType", "", "getRetryInterval", "(Lcom/mathsolvenow/panda/app/ad/AdType;)J", "", "seconds", "", "setDebugRetryInterval", "(I)V", "clearDebugRetryInterval", "getDebugRetryIntervalSeconds", "()I", "", "getAllRetryIntervalInfo", "()Ljava/lang/String;", "a", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAdRetryConfigManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdRetryConfigManager.kt\ncom/mathsolvenow/panda/app/ad/AdRetryConfigManager\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,91:1\n13472#2,2:92\n*S KotlinDebug\n*F\n+ 1 AdRetryConfigManager.kt\ncom/mathsolvenow/panda/app/ad/AdRetryConfigManager\n*L\n84#1:92,2\n*E\n"})
public final class AdRetryConfigManager {

    @NotNull
    public static final AdRetryConfigManager INSTANCE = new AdRetryConfigManager();

    public final long a(AdType adType) {
        int i = Preferences.INSTANCE.getGlobal().getInt("debug_ad_retry_interval_seconds", -1);
        if (!AppConstantInfo.INSTANCE.isDebug() || i <= 0) {
            LogUtils.INSTANCE.debugInfo("广告服务", adType.getTypeName() + " 使用默认重试间隔：" + adType.getRetryInterval() + "ms");
            return adType.getRetryInterval();
        }
        long j = ((long) i) * 1000;
        LogUtils.INSTANCE.debugInfo("广告服务", adType.getTypeName() + " 使用调试重试间隔：" + i + "秒 (" + j + "ms)");
        return j;
    }

    public final void clearDebugRetryInterval() {
        if (AppConstantInfo.INSTANCE.isDebug()) {
            Preferences.INSTANCE.getGlobal().remove("debug_ad_retry_interval_seconds");
            LogUtils.INSTANCE.debugInfo("广告服务", "清除调试重试间隔设置");
        }
    }

    @NotNull
    public final String getAllRetryIntervalInfo() {
        StringBuilder sb = new StringBuilder();
        for (AdType adType : AdType.values()) {
            sb.append(adType.getTypeName() + ": " + ((INSTANCE.getRetryInterval(adType) / ((long) 1000)) / ((long) 60)) + "分钟\n");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.trim(string).toString();
    }

    public final int getDebugRetryIntervalSeconds() {
        if (AppConstantInfo.INSTANCE.isDebug()) {
            return Preferences.INSTANCE.getGlobal().getInt("debug_ad_retry_interval_seconds", -1);
        }
        return -1;
    }

    public final long getRetryInterval(@NotNull AdType adType) {
        Intrinsics.checkNotNullParameter(adType, "adType");
        return AppConstantInfo.INSTANCE.isDebug() ? a(adType) : adType.getRetryInterval();
    }

    public final void setDebugRetryInterval(int seconds) {
        if (!AppConstantInfo.INSTANCE.isDebug()) {
            LogUtils.INSTANCE.debugInfo("广告服务", "非调试模式，忽略重试间隔设置");
            return;
        }
        Preferences.INSTANCE.getGlobal().putInt("debug_ad_retry_interval_seconds", seconds);
        LogUtils.INSTANCE.debugInfo("广告服务", "设置调试重试间隔：" + seconds + "秒");
    }
}
