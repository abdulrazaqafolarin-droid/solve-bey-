package com.mathsolvenow.panda.config;

import android.text.TextUtils;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.util.DeviceUtil;
import com.mathsolvenow.panda.data.model.bean.UserInfo;
import com.mathsolvenow.panda.user.manager.UserManager;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AdTopConfig.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/config/AdTopConfig;", "", "<init>", "()V", "TAG", "", "refreshConfig", "", "getAdTop", "", "percentage", "Lcom/mathsolvenow/panda/config/AdTopPercentage;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdTopConfig {

    @NotNull
    public static final AdTopConfig INSTANCE = new AdTopConfig();

    @NotNull
    public static final String TAG = "AdTopConfig";

    public final double getAdTop(@NotNull AdTopPercentage percentage) {
        Intrinsics.checkNotNullParameter(percentage, "percentage");
        UserManager userManager = UserManager.INSTANCE;
        UserInfo userInfoData = userManager.getUserInfoData();
        String countryCode = userInfoData != null ? userInfoData.getCountryCode() : null;
        LogUtils logUtils = LogUtils.INSTANCE;
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        logUtils.debugInfo(TAG, "当前本地local地区，" + deviceUtil.getCountryFromLocation(KtxKt.getAppContext()) + "，user中保存的地址值：" + countryCode);
        if (userManager.getUserInfoData() != null && Intrinsics.areEqual(countryCode, "en")) {
            String lowerCase = deviceUtil.getCountryFromLocation(KtxKt.getAppContext()).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!Intrinsics.areEqual(countryCode, lowerCase)) {
                UserInfo userInfoData2 = userManager.getUserInfoData();
                if (userInfoData2 != null) {
                    userInfoData2.setCountryCode("");
                }
                UserInfo userInfoData3 = userManager.getUserInfoData();
                Intrinsics.checkNotNull(userInfoData3);
                userInfoData3.setCountryCode("");
                userManager.saveUserInfo(userInfoData3);
                countryCode = "";
            }
        }
        if (countryCode == null || TextUtils.isEmpty(countryCode)) {
            countryCode = deviceUtil.getCountryFromLocation(KtxKt.getAppContext());
        }
        int value = percentage.getValue();
        String upperCase = countryCode.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String str = FirebaseConfigKeys.AD_TOP_KEY_PREFIX + value + "_" + upperCase;
        double d = FirebaseConfigManager.INSTANCE.getDouble(str);
        if (d == 0.0d) {
            FirebaseLogger.INSTANCE.logEvent("AD_Top_Get_Value_Error", MapsKt.mapOf(TuplesKt.to("ad_key", str)));
        }
        return d;
    }

    public final void refreshConfig() {
        try {
            LogUtils.INSTANCE.debugInfo(TAG, "刷新adTop配置，" + FirebaseConfigManager.INSTANCE.getDouble("NewUserAdLTVTOP30_AE"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
