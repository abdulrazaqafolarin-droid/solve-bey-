package com.mathsolvenow.panda.app.ad.helper;

import com.google.android.gms.ads.AdValue;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.AdjustLogger;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.SNAnalytics;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.app.util.DeviceUtil;
import com.mathsolvenow.panda.config.AdTopConfig;
import com.mathsolvenow.panda.config.AdTopPercentage;
import com.mathsolvenow.panda.data.model.bean.UserInfo;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AdRevenueHelper.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/helper/AdRevenueHelper;", "", "<init>", "()V", "Lcom/google/android/gms/ads/AdValue;", "adValue", "", "recordAdRevenue", "(Lcom/google/android/gms/ads/AdValue;)V", "", "revenueUsd", "", "currency", "recordCloudXRevenue", "(DLjava/lang/String;)V", "", "day", "", "isUserWithinFirstThreeDays", "(I)Z", "revenue", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(D)V", "dailyRevenue", "a", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdRevenueHelper {

    @NotNull
    public static final AdRevenueHelper INSTANCE = new AdRevenueHelper();

    public static /* synthetic */ void recordCloudXRevenue$default(AdRevenueHelper adRevenueHelper, double d, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "USD";
        }
        adRevenueHelper.recordCloudXRevenue(d, str);
    }

    public final void a(double dailyRevenue) {
        String countryFromLocation;
        double adTop = AdTopConfig.INSTANCE.getAdTop(AdTopPercentage.PERCENT_30);
        if (adTop != 0.0d && dailyRevenue >= adTop) {
            Pair pair = TuplesKt.to("daily_revenue", String.valueOf(dailyRevenue));
            Pair pair2 = TuplesKt.to("threshold", String.valueOf(adTop));
            UserInfo userInfoData = UserManager.INSTANCE.getUserInfoData();
            if (userInfoData == null || (countryFromLocation = userInfoData.getCountryCode()) == null) {
                countryFromLocation = DeviceUtil.INSTANCE.getCountryFromLocation(KtxKt.getAppContext());
            }
            SNAnalytics.INSTANCE.logEvent(FirebaseEvent.ARPDAU_top_thirty_percentile_binned_ver1, AdjustLogger.adTop30, MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to("country_code", countryFromLocation)}));
            Preferences.INSTANCE.getGlobal().putBoolean("top30_threshold_reached", true);
            LogUtils.INSTANCE.debugInfo("FirebaseLogger", "达到30%阈值! 收入: " + dailyRevenue + ", 阈值: " + adTop);
        }
    }

    public final void b(double revenue) {
        String countryFromLocation;
        if (!isUserWithinFirstThreeDays(7)) {
            LogUtils.INSTANCE.debugInfo("FirebaseLogger", "用户安装时间超过7天，跳过广告收入累计");
            return;
        }
        Preferences preferences = Preferences.INSTANCE;
        if (preferences.getGlobal().getBoolean("top30_threshold_reached", false)) {
            LogUtils.INSTANCE.debugInfo("FirebaseLogger", "已经触发过30%事件，跳过广告收入累计");
            return;
        }
        double d = preferences.getGlobal().getDouble("daily_ad_revenue", 0.0d);
        double d2 = d + revenue;
        preferences.getGlobal().putDouble("daily_ad_revenue", d2);
        LogUtils logUtils = LogUtils.INSTANCE;
        UserInfo userInfoData = UserManager.INSTANCE.getUserInfoData();
        if (userInfoData == null || (countryFromLocation = userInfoData.getCountryCode()) == null) {
            countryFromLocation = DeviceUtil.INSTANCE.getCountryFromLocation(KtxKt.getAppContext());
        }
        logUtils.debugInfo("FirebaseLogger", "累计广告收入: " + d + " + " + revenue + " = " + d2 + "，当前国家：" + countryFromLocation + ",当前国家30%阈值：" + AdTopConfig.INSTANCE.getAdTop(AdTopPercentage.PERCENT_30));
        a(d2);
    }

    public final boolean isUserWithinFirstThreeDays(int day) {
        try {
            Long longOrNull = StringsKt.toLongOrNull(CacheUtil.INSTANCE.getFirstInstallTime());
            if (longOrNull == null) {
                return false;
            }
            long jLongValue = longOrNull.longValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis - jLongValue;
            boolean z = j <= ((long) (86400 * day)) * 1000;
            long j2 = 60;
            LogUtils.INSTANCE.debugInfo("FirebaseLogger", "安装时间检查: 安装时间=" + jLongValue + ", 当前时间=" + jCurrentTimeMillis + ", 差值=" + (((j / ((long) 1000)) / j2) / j2) + "小时, 是否在" + day + "天内=" + z);
            return z;
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("FirebaseLogger", "检查安装时间异常: " + e.getMessage());
            return false;
        }
    }

    public final void recordAdRevenue(@NotNull AdValue adValue) {
        Intrinsics.checkNotNullParameter(adValue, "adValue");
        b(adValue.getValueMicros() / 1000000.0d);
    }

    public final void recordCloudXRevenue(double revenueUsd, @NotNull String currency) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        if (revenueUsd <= 0.0d) {
            return;
        }
        if (StringsKt.equals(currency, "USD", true)) {
            b(revenueUsd);
            return;
        }
        LogUtils.INSTANCE.debugInfo("FirebaseLogger", "CloudX 非 USD 币种(" + currency + ")收入暂不计入 ARPDAU 阈值检查");
    }
}
