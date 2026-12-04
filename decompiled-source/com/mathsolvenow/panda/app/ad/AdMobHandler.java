package com.mathsolvenow.panda.app.ad;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import androidx.lifecycle.ViewModelKt;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.ad.manager.AdUnitIds;
import com.mathsolvenow.panda.config.FirebaseConfigManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: AdMobHandler.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u0019R\"\u0010\u001e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010$\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\"\u0010\u001f\"\u0004\b#\u0010!R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000b0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/AdMobHandler;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "", "onCompleteCallBack", "initAdMob", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "", "adUnitId", "", "isStartPreload", "(Ljava/lang/String;)Z", "isHavePreLoadADID", "", "costTime", "Lcom/google/android/gms/ads/initialization/InitializationStatus;", "initializationStatus", "e", "(JLcom/google/android/gms/ads/initialization/InitializationStatus;)V", "description", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Ljava/lang/String;", CampaignEx.JSON_KEY_DESC, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "Z", "isInit", "()Z", "setInit", "(Z)V", "getEnableAdmobPreload", "setEnableAdmobPreload", "enableAdmobPreload", "", "c", "Ljava/util/List;", "preloadADList", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdMobHandler {

    @NotNull
    public static final AdMobHandler INSTANCE = new AdMobHandler();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static volatile boolean isInit;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static boolean enableAdmobPreload;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<String> preloadADList;

    static {
        AdUnitIds adUnitIds = AdUnitIds.INSTANCE;
        preloadADList = CollectionsKt.listOf(new String[]{adUnitIds.getINTERSTITIALS_AD_ID(), adUnitIds.getOCR_A1(), adUnitIds.getOCR_A2(), adUnitIds.getOCR_A3(), adUnitIds.getOCR_A4(), adUnitIds.getOCR_A5(), adUnitIds.getOCR_B1(), adUnitIds.getOCR_B2(), adUnitIds.getOCR_C1(), adUnitIds.getOCR_C2(), adUnitIds.getOCR_C3(), adUnitIds.getOCR_D1(), adUnitIds.getOCR_D2()});
    }

    public static final void c(long j, Function0 function0, InitializationStatus initializationStatus) {
        Intrinsics.checkNotNullParameter(initializationStatus, "initializationStatus");
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        if (function0 != null) {
            function0.invoke();
        }
        INSTANCE.e(jCurrentTimeMillis, initializationStatus);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void initAdMob$default(AdMobHandler adMobHandler, Context context, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        adMobHandler.initAdMob(context, function0);
    }

    public final String b(String description) {
        if (description == null || StringsKt.isBlank(description)) {
            return "0";
        }
        try {
            if (StringsKt.startsWith$default(StringsKt.trim(description).toString(), '{', false, 2, (Object) null)) {
                JSONObject jSONObject = new JSONObject(description);
                if (jSONObject.has("Code")) {
                    description = String.valueOf(jSONObject.getInt("Code"));
                } else {
                    description = jSONObject.has("code") ? String.valueOf(jSONObject.getInt("code")) : d(description);
                }
            } else {
                description = d(description);
            }
            return description;
        } catch (Exception unused) {
            return d(description);
        }
    }

    public final String d(String desc) {
        List groupValues;
        String str;
        MatchResult matchResultFind$default = Regex.find$default(new Regex("(\\d+)[:\\s]"), desc, 0, 2, (Object) null);
        return (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null || (str = (String) groupValues.get(1)) == null) ? "0" : str;
    }

    public final void e(long costTime, InitializationStatus initializationStatus) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(App.INSTANCE.getAppViewModelInstance()), Dispatchers.getIO(), (CoroutineStart) null, new AdMobHandler$reportAdInitTime$1(costTime, initializationStatus, null), 2, (Object) null);
    }

    public final boolean getEnableAdmobPreload() {
        return enableAdmobPreload;
    }

    @SuppressLint({"DefaultLocale"})
    public final void initAdMob(@NotNull Context context, @Nullable final Function0<Unit> onCompleteCallBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isInit) {
            return;
        }
        Log.d("InterstitialAd", "初始化广告服务");
        isInit = true;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            MobileAds.initialize(context, new OnInitializationCompleteListener() { // from class: com.mathsolvenow.panda.app.ad.a
                public final void onInitializationComplete(InitializationStatus initializationStatus) {
                    AdMobHandler.c(jCurrentTimeMillis, onCompleteCallBack, initializationStatus);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            String message = e.getMessage();
            if (message != null && message.length() > 80) {
                message = message.substring(0, 80);
                Intrinsics.checkNotNullExpressionValue(message, "substring(...)");
            }
            FirebaseLogger.INSTANCE.logEvent("Ads_Init_Error", MapsKt.mapOf(TuplesKt.to("error", String.valueOf(message))));
            LogUtils.INSTANCE.debugInfo("InterstitialAd", "初始化广告服务失败: " + e);
        }
    }

    public final boolean isHavePreLoadADID(@NotNull String adUnitId) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        return preloadADList.contains(adUnitId);
    }

    public final boolean isInit() {
        return isInit;
    }

    public final boolean isStartPreload(@NotNull String adUnitId) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        return enableAdmobPreload && isHavePreLoadADID(adUnitId) && FirebaseConfigManager.INSTANCE.getBoolean("adPreConfigV2");
    }

    public final void setEnableAdmobPreload(boolean z) {
        enableAdmobPreload = z;
    }

    public final void setInit(boolean z) {
        isInit = z;
    }
}
