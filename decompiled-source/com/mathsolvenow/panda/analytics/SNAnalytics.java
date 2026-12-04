package com.mathsolvenow.panda.analytics;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.tencent.mmkv.MMKV;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SNAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ1\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\n¢\u0006\u0004\b\b\u0010\fJ\r\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u0003J\u0015\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0003J%\u0010\u0015\u001a\u00020\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0015\u0010\tJ%\u0010\u0016\u001a\u00020\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0016\u0010\tJ\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/mathsolvenow/panda/analytics/SNAnalytics;", "", "<init>", "()V", "", "fbEventName", "adEventName", "", "logEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "", "map", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "logAppFirstOpen", "", "count", "logIAPMixEvent", "(I)V", "increaseSolveySuccessCount", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "answerId", "solveFailWithUserConnect", "solveFailWithGPTTimeOut", "", "a", "()Z", "Ljava/text/SimpleDateFormat;", "Ljava/text/SimpleDateFormat;", "dateFormatter", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSNAnalytics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SNAnalytics.kt\ncom/mathsolvenow/panda/analytics/SNAnalytics\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,97:1\n1#2:98\n*E\n"})
public final class SNAnalytics {

    @NotNull
    public static final SNAnalytics INSTANCE = new SNAnalytics();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final SimpleDateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z", Locale.getDefault());

    public static /* synthetic */ void solveFailWithGPTTimeOut$default(SNAnalytics sNAnalytics, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        sNAnalytics.solveFailWithGPTTimeOut(str, str2);
    }

    public static /* synthetic */ void solveFailWithUserConnect$default(SNAnalytics sNAnalytics, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        sNAnalytics.solveFailWithUserConnect(str, str2);
    }

    public final boolean a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = Long.parseLong(CacheUtil.INSTANCE.getFirstInstallTime());
        long hours = TimeUnit.MILLISECONDS.toHours(jCurrentTimeMillis - j);
        LogUtils.INSTANCE.debugInfo("isWithin24HoursOfInstallation diffHour:" + hours + "  firstInstallTime:" + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(j)));
        return hours < 24;
    }

    public final void increaseSolveySuccessCount() {
        MMKV mmkvMmkvWithID = MMKV.mmkvWithID("solvely");
        Intrinsics.checkNotNullExpressionValue(mmkvMmkvWithID, "mmkvWithID(...)");
        int iDecodeInt = mmkvMmkvWithID.decodeInt("solvely_success");
        mmkvMmkvWithID.encode("solvely_success", iDecodeInt + 1);
        if (iDecodeInt == 2) {
            logIAPMixEvent(1);
            AdjustLogger.logEvent$default(AdjustLogger.INSTANCE, "yq2htm", null, 2, null);
        }
    }

    public final void logAppFirstOpen() {
        CacheUtil cacheUtil = CacheUtil.INSTANCE;
        if (cacheUtil.isFirst()) {
            FirebaseLogger.INSTANCE.logEvent("App_First_Opened", MapsKt.mapOf(new Pair[]{TuplesKt.to("LocalTime", dateFormatter.format(new Date())), TuplesKt.to("DevicePlatform", "Android")}));
            cacheUtil.setFirst(false);
            if (cacheUtil.getSendFirstSolveState() == 0) {
                cacheUtil.updateSendFirstSolveState(1);
            }
        }
    }

    public final void logEvent(@NotNull String fbEventName, @NotNull String adEventName) {
        Intrinsics.checkNotNullParameter(fbEventName, "fbEventName");
        Intrinsics.checkNotNullParameter(adEventName, "adEventName");
        FirebaseLogger.INSTANCE.logEvent(fbEventName);
        AdjustLogger.logEvent$default(AdjustLogger.INSTANCE, adEventName, null, 2, null);
    }

    public final void logIAPMixEvent(int count) {
        try {
            if (a()) {
                for (int i = 0; i < count; i++) {
                    logEvent(FirebaseEvent.IAP_MIX_01, "5gdow2");
                    FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.IAP_MIX_01);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void solveFailWithGPTTimeOut(@Nullable String questionId, @Nullable String answerId) {
        Map<String, ? extends Object> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("status", "GPTTimeOut/FormatError")});
        if (questionId != null) {
            mapMutableMapOf.put(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId);
        }
        if (answerId != null) {
            mapMutableMapOf.put("answerId", answerId);
        }
        FirebaseLogger.INSTANCE.logEvent("Solve_Fail", mapMutableMapOf);
    }

    public final void solveFailWithUserConnect(@Nullable String questionId, @Nullable String answerId) {
        Map<String, ? extends Object> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("status", "UserConnect")});
        if (questionId != null) {
            mapMutableMapOf.put(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId);
        }
        if (answerId != null) {
            mapMutableMapOf.put("answerId", answerId);
        }
        FirebaseLogger.INSTANCE.logEvent("Solve_Fail", mapMutableMapOf);
    }

    public final void logEvent(@NotNull String fbEventName, @NotNull String adEventName, @NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(fbEventName, "fbEventName");
        Intrinsics.checkNotNullParameter(adEventName, "adEventName");
        Intrinsics.checkNotNullParameter(map, "map");
        FirebaseLogger.INSTANCE.logEvent(fbEventName, map);
        AdjustLogger.INSTANCE.logEvent(adEventName, map);
    }
}
