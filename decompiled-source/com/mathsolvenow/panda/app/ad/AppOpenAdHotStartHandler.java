package com.mathsolvenow.panda.app.ad;

import android.app.Activity;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.ad.manager.AdCallbacks;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.preference.Preferences;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AppOpenAdHotStartHandler.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0003J\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\bJC\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\f2\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00142\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u000bR\u0014\u0010\u001f\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010%\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010 R\u0016\u0010(\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/AppOpenAdHotStartHandler;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "handleHotStart", "(Landroid/app/Activity;)V", "", "shouldShowAppOpenAdToday", "()Z", "", "reason", "setSkipNextShow", "(Ljava/lang/String;)V", "clearSkipFlag", "clearAllGroupRecords", "i", "groupName", "Lkotlin/Function0;", "onShowSuccess", "onAdClosed", CampaignEx.JSON_KEY_AD_Q, "(Landroid/app/Activity;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "o", "", "timestamp", "n", "(J)Z", TtmlNode.TAG_P, "APP_OPEN_AD_DATE", "Ljava/lang/String;", "a", "J", "skipShowTime", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "skipReason", "c", "Z", "isHandlingHotStart", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppOpenAdHotStartHandler {

    @NotNull
    public static final String APP_OPEN_AD_DATE = "lastAppOpenAdShownDate";

    @NotNull
    public static final AppOpenAdHotStartHandler INSTANCE = new AppOpenAdHotStartHandler();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static volatile long skipShowTime = -1;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static String skipReason = "";

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static volatile boolean isHandlingHotStart;

    public static final Unit j() {
        Preferences preferences = Preferences.INSTANCE;
        preferences.getGlobal().putLong("group3_first_show_time_v2", System.currentTimeMillis());
        preferences.getGlobal().putLong("group3_last_hot_start_time_v2", System.currentTimeMillis());
        preferences.getGlobal().putInt("group3_show_phase_v2", 1);
        LogUtils.INSTANCE.debugInfo("广告服务", "分组3：更新第1次展示记录");
        return Unit.INSTANCE;
    }

    public static final Unit k() {
        AppOpenPaulHelper.INSTANCE.loadAds();
        LogUtils.INSTANCE.debugInfo("广告服务", "分组3：第1次展示完成，重新请求");
        return Unit.INSTANCE;
    }

    public static final Unit l() {
        Preferences.INSTANCE.getGlobal().putLong("group3_last_hot_start_time_v2", System.currentTimeMillis());
        LogUtils.INSTANCE.debugInfo("广告服务", "分组3：更新热启动展示记录");
        return Unit.INSTANCE;
    }

    public static final Unit m() {
        AppOpenPaulHelper.INSTANCE.loadAds();
        LogUtils.INSTANCE.debugInfo("广告服务", "分组3：间隔2分钟展示完成，重新请求");
        return Unit.INSTANCE;
    }

    public static final Unit r(String str, Function0 function0, Map map, Ref.LongRef longRef, String str2) {
        Intrinsics.checkNotNullParameter(str2, "adUid");
        LogUtils.INSTANCE.debugInfo("广告服务", str + "：插页广告（作为开屏）展示成功");
        INSTANCE.o();
        if (function0 != null) {
            function0.invoke();
        }
        map.put(FirebaseEvent.PARAMS_AD_ID, str2);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Intmode_Int_Show_Success, map);
        longRef.element = System.currentTimeMillis();
        return Unit.INSTANCE;
    }

    public static final Unit s(String str, Map map, Ref.LongRef longRef, Function0 function0, String str2) {
        Intrinsics.checkNotNullParameter(str2, "adUid");
        LogUtils.INSTANCE.debugInfo("广告服务", str + "：插页广告（作为开屏）关闭");
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        firebaseLogger.logEvent(FirebaseEvent.Intmode_Int_Closed, map);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map);
        linkedHashMap.put("time", Long.valueOf(System.currentTimeMillis() - longRef.element));
        linkedHashMap.put(FirebaseEvent.PARAMS_AD_ID, str2);
        firebaseLogger.logEvent(FirebaseEvent.Intmode_Int_show_to_close_time, linkedHashMap);
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void setSkipNextShow$default(AppOpenAdHotStartHandler appOpenAdHotStartHandler, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        appOpenAdHotStartHandler.setSkipNextShow(str);
    }

    public static final Unit t(String str, Map map, String str2) {
        Intrinsics.checkNotNullParameter(str2, "adUid");
        LogUtils.INSTANCE.debugInfo("广告服务", str + "：插页广告（作为开屏）点击");
        map.put(FirebaseEvent.PARAMS_AD_ID, str2);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Intmode_Int_Clicked, map);
        return Unit.INSTANCE;
    }

    public static final Unit u(String str, Map map, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str2, "error");
        Intrinsics.checkNotNullParameter(str3, "adUid");
        LogUtils.INSTANCE.debugInfo("广告服务", str + "：插页广告（作为开屏）展示失败：" + str2);
        map.put(FirebaseEvent.PARAMS_AD_ID, str3);
        map.put(FirebaseEvent.PARAMS_Error_Msg, str2);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Intmode_Int_Show_Fail, map);
        return Unit.INSTANCE;
    }

    public final void clearAllGroupRecords() {
        LogUtils.INSTANCE.debugInfo("广告服务", "清理所有分组的广告记录");
        Preferences preferences = Preferences.INSTANCE;
        preferences.getGlobal().remove(APP_OPEN_AD_DATE);
        preferences.getGlobal().remove("group3_first_show_time_v2");
        preferences.getGlobal().remove("group3_last_hot_start_time_v2");
        preferences.getGlobal().remove("group3_show_phase_v2");
    }

    public final void clearSkipFlag() {
        skipShowTime = -1L;
        skipReason = "";
        LogUtils.INSTANCE.debugInfo("广告服务", "清除跳过开屏广告标志");
    }

    public final void handleHotStart(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (CacheUtil.INSTANCE.isPlusUser()) {
            LogUtils.INSTANCE.debugInfo("广告服务", "当前是会员，不展示广告");
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Intmode_Int_Request_Reject, MapsKt.mapOf(new Pair[]{TuplesKt.to(FirebaseEvent.PARAMS_AD_POSITION, AdPosition.HotStart.getValue()), TuplesKt.to(FirebaseEvent.PARAMS_Reject_Reason, ADShowRejectReason.Freq_Vip.getValue())}));
            return;
        }
        if (isHandlingHotStart) {
            LogUtils.INSTANCE.debugInfo("广告服务", "正在处理热启动广告，跳过重复调用");
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Intmode_Int_Request_Reject, MapsKt.mapOf(new Pair[]{TuplesKt.to(FirebaseEvent.PARAMS_AD_POSITION, AdPosition.HotStart.getValue()), TuplesKt.to(FirebaseEvent.PARAMS_Reject_Reason, ADShowRejectReason.Freq_Page_No.getValue()), TuplesKt.to("Reject_Reason_Msg", "正在处理热启动广告，跳过重复调用")}));
            return;
        }
        isHandlingHotStart = true;
        try {
            LogUtils logUtils = LogUtils.INSTANCE;
            logUtils.debugInfo("广告服务", "开始处理热启动开屏广告逻辑");
            if (!p()) {
                i(activity);
                return;
            }
            logUtils.debugInfo("广告服务", "检测到跳过标志，跳过本次开屏广告展示");
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Intmode_Int_Request_Reject, MapsKt.mapOf(new Pair[]{TuplesKt.to(FirebaseEvent.PARAMS_AD_POSITION, AdPosition.HotStart.getValue()), TuplesKt.to(FirebaseEvent.PARAMS_Reject_Reason, ADShowRejectReason.Freq_Page_No.getValue()), TuplesKt.to("Reject_Reason_Msg", skipReason)}));
            clearSkipFlag();
        } finally {
            isHandlingHotStart = false;
        }
    }

    public final void i(Activity activity) {
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo("广告服务", "分组3：复杂频控逻辑的插页广告");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Preferences preferences = Preferences.INSTANCE;
        long j = preferences.getGlobal().getLong("group3_first_show_time_v2", 0L);
        int i = 0;
        int i2 = preferences.getGlobal().getInt("group3_show_phase_v2", 0);
        if (n(j)) {
            i = i2;
        } else {
            logUtils.debugInfo("广告服务", "分组3：检测到日期变更，重置展示阶段");
            preferences.getGlobal().putInt("group3_show_phase_v2", 0);
            preferences.getGlobal().remove("group3_first_show_time_v2");
            preferences.getGlobal().remove("group3_last_hot_start_time_v2");
        }
        if (i == 0) {
            logUtils.debugInfo("广告服务", "分组3：第1次展示插页广告作为开屏广告");
            q(activity, FirebaseEvent.Test_Android_HotStartV3_TestC, new Function0() { // from class: com.mathsolvenow.panda.app.ad.b
                public final Object invoke() {
                    return AppOpenAdHotStartHandler.j();
                }
            }, new Function0() { // from class: com.mathsolvenow.panda.app.ad.c
                public final Object invoke() {
                    return AppOpenAdHotStartHandler.k();
                }
            });
        } else {
            if (i != 1) {
                return;
            }
            if (jCurrentTimeMillis - preferences.getGlobal().getLong("group3_last_hot_start_time_v2", 0L) >= 120000) {
                logUtils.debugInfo("广告服务", "分组3：热启动阶段展示插页广告");
                q(activity, FirebaseEvent.Test_Android_HotStartV3_TestC, new Function0() { // from class: com.mathsolvenow.panda.app.ad.d
                    public final Object invoke() {
                        return AppOpenAdHotStartHandler.l();
                    }
                }, new Function0() { // from class: com.mathsolvenow.panda.app.ad.e
                    public final Object invoke() {
                        return AppOpenAdHotStartHandler.m();
                    }
                });
            } else {
                FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Intmode_Int_Request_Reject, MapsKt.mapOf(new Pair[]{TuplesKt.to(FirebaseEvent.PARAMS_AD_POSITION, AdPosition.HotStart.getValue()), TuplesKt.to(FirebaseEvent.PARAMS_Reject_Reason, ADShowRejectReason.Freq_Cooling)}));
                logUtils.debugInfo("广告服务", "分组3：距离上次热启动展示不足2分钟，跳过");
            }
        }
    }

    public final boolean n(long timestamp) {
        if (timestamp <= 0) {
            return false;
        }
        return Intrinsics.areEqual(new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date()), new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(timestamp)));
    }

    public final void o() {
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        Preferences.INSTANCE.getGlobal().putString(APP_OPEN_AD_DATE, str);
        LogUtils.INSTANCE.debugInfo("广告服务", "标记今日已展示开屏广告：" + str);
    }

    public final boolean p() {
        if (skipShowTime < 0) {
            return false;
        }
        LogUtils.INSTANCE.debugInfo("广告服务", "跳过展示广告");
        return true;
    }

    public final void q(Activity activity, final String groupName, final Function0<Unit> onShowSuccess, final Function0<Unit> onAdClosed) {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        final Map<String, ? extends Object> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(FirebaseEvent.PARAMS_SESSION_ID, string), TuplesKt.to(FirebaseEvent.PARAMS_AD_POSITION, AdPosition.HotStart.getValue()), TuplesKt.to(FirebaseEvent.PARAMS_AD_FORMAT, AdType.INTERSTITIAL.getTypeName()), TuplesKt.to("group", groupName)});
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        firebaseLogger.logEvent(FirebaseEvent.Intmode_Int_Request_Sent, mapMutableMapOf);
        AppOpenPaulHelper appOpenPaulHelper = AppOpenPaulHelper.INSTANCE;
        if (!appOpenPaulHelper.isReadyToShowAd()) {
            firebaseLogger.logEvent(FirebaseEvent.Intmode_Int_Load_Fail, mapMutableMapOf);
            LogUtils.INSTANCE.debugInfo("广告服务", groupName + "：插页广告未准备好");
            appOpenPaulHelper.loadAds();
            return;
        }
        LogUtils.INSTANCE.debugInfo("广告服务", groupName + "：插页广告已准备好，作为开屏广告展示");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(mapMutableMapOf);
        linkedHashMap.put("Landing_Position", activity.getClass().getSimpleName());
        firebaseLogger.logEvent(FirebaseEvent.ads_apphot_start, linkedHashMap);
        firebaseLogger.logEvent(FirebaseEvent.Intmode_Int_Load_Success, mapMutableMapOf);
        final Ref.LongRef longRef = new Ref.LongRef();
        appOpenPaulHelper.showAd(activity, new AdCallbacks(new Function1() { // from class: com.mathsolvenow.panda.app.ad.f
            public final Object invoke(Object obj) {
                return AppOpenAdHotStartHandler.r(groupName, onShowSuccess, mapMutableMapOf, longRef, (String) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.app.ad.g
            public final Object invoke(Object obj) {
                return AppOpenAdHotStartHandler.s(groupName, mapMutableMapOf, longRef, onAdClosed, (String) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.app.ad.h
            public final Object invoke(Object obj) {
                return AppOpenAdHotStartHandler.t(groupName, mapMutableMapOf, (String) obj);
            }
        }, new Function2() { // from class: com.mathsolvenow.panda.app.ad.i
            public final Object invoke(Object obj, Object obj2) {
                return AppOpenAdHotStartHandler.u(groupName, mapMutableMapOf, (String) obj, (String) obj2);
            }
        }, null, 16, null));
    }

    public final void setSkipNextShow(@NotNull String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        skipShowTime = System.currentTimeMillis();
        skipReason = reason;
        LogUtils.INSTANCE.debugInfo("广告服务", "设置跳过下次开屏广告展示，原因：" + reason);
    }

    public final boolean shouldShowAppOpenAdToday() {
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        String string = Preferences.INSTANCE.getGlobal().getString(APP_OPEN_AD_DATE, "");
        boolean z = !Intrinsics.areEqual(str, string);
        LogUtils.INSTANCE.debugInfo("广告服务", "今日是否应该展示开屏广告：" + z + " (今日：" + str + ", 上次展示：" + string + ")");
        return z;
    }
}
