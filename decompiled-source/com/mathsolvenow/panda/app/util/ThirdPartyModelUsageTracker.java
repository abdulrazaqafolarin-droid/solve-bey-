package com.mathsolvenow.panda.app.util;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.preference.MMKVGlobalPreferences;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ThirdPartyModelUsageTracker.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\fJ\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/mathsolvenow/panda/app/util/ThirdPartyModelUsageTracker;", "", "<init>", "()V", "", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "", "shouldLockFollowup", "(Ljava/lang/String;)Z", "Lcom/mathsolvenow/panda/app/util/ThirdPartyModelUsageTracker$ExperimentConfig;", "config", "recordFollowupUsage", "(Ljava/lang/String;Lcom/mathsolvenow/panda/app/util/ThirdPartyModelUsageTracker$ExperimentConfig;)Z", "storageKey", "Lcom/mathsolvenow/panda/preference/MMKVGlobalPreferences;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Lcom/mathsolvenow/panda/preference/MMKVGlobalPreferences;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "prefs", "today", "", "a", "(Lcom/mathsolvenow/panda/preference/MMKVGlobalPreferences;Ljava/lang/String;)V", "c", "()Ljava/lang/String;", "MM_KV_ASK_TRY_NAME", "Ljava/lang/String;", "Lcom/mathsolvenow/panda/app/util/ThirdPartyModelUsageTracker$ExperimentConfig;", "getFOLLOWUP_PURCHASE_CONFIG", "()Lcom/mathsolvenow/panda/app/util/ThirdPartyModelUsageTracker$ExperimentConfig;", "FOLLOWUP_PURCHASE_CONFIG", "ExperimentConfig", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nThirdPartyModelUsageTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThirdPartyModelUsageTracker.kt\ncom/mathsolvenow/panda/app/util/ThirdPartyModelUsageTracker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,107:1\n1#2:108\n*E\n"})
public final class ThirdPartyModelUsageTracker {

    @NotNull
    public static final ThirdPartyModelUsageTracker INSTANCE = new ThirdPartyModelUsageTracker();

    @NotNull
    public static final String MM_KV_ASK_TRY_NAME = "checkAskVipUsage";

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final ExperimentConfig FOLLOWUP_PURCHASE_CONFIG = new ExperimentConfig(MM_KV_ASK_TRY_NAME);

    /* JADX INFO: compiled from: ThirdPartyModelUsageTracker.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/mathsolvenow/panda/app/util/ThirdPartyModelUsageTracker$ExperimentConfig;", "", "", "storageKey", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/app/util/ThirdPartyModelUsageTracker$ExperimentConfig;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getStorageKey", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ExperimentConfig {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String storageKey;

        public ExperimentConfig(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "storageKey");
            this.storageKey = str;
        }

        public static /* synthetic */ ExperimentConfig copy$default(ExperimentConfig experimentConfig, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = experimentConfig.storageKey;
            }
            return experimentConfig.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStorageKey() {
            return this.storageKey;
        }

        @NotNull
        public final ExperimentConfig copy(@NotNull String storageKey) {
            Intrinsics.checkNotNullParameter(storageKey, "storageKey");
            return new ExperimentConfig(storageKey);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ExperimentConfig) && Intrinsics.areEqual(this.storageKey, ((ExperimentConfig) other).storageKey);
        }

        @NotNull
        public final String getStorageKey() {
            return this.storageKey;
        }

        public int hashCode() {
            return this.storageKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "ExperimentConfig(storageKey=" + this.storageKey + ")";
        }
    }

    public final void a(MMKVGlobalPreferences prefs, String today) {
        if (Intrinsics.areEqual(prefs.getString("last_clean_date", ""), today)) {
            return;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        try {
            Date date = simpleDateFormat.parse(today);
            if (date != null) {
                for (int i = 2; i < 8; i++) {
                    prefs.remove("third_party_model_question_ids_daily_" + simpleDateFormat.format(new Date(date.getTime() - (((long) (86400 * i)) * 1000))));
                }
            }
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("ThirdPartyModelUsageTracker", "cleanOldDailyData error: " + e.getMessage());
        }
        prefs.putString("last_clean_date", today);
    }

    public final MMKVGlobalPreferences b(String storageKey) {
        return (MMKVGlobalPreferences) Preferences.INSTANCE.getPreference(MMKVGlobalPreferences.class, storageKey);
    }

    public final String c() {
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final boolean d(String questionId, ExperimentConfig config) {
        Set setEmptySet;
        List listFilterNotNull;
        MMKVGlobalPreferences mMKVGlobalPreferencesB = b(config.getStorageKey());
        String strC = c();
        a(mMKVGlobalPreferencesB, strC);
        String str = "third_party_model_question_ids_daily_" + strC;
        Set<String> stringSet = mMKVGlobalPreferencesB.getStringSet(str, SetsKt.emptySet());
        if (stringSet == null || (listFilterNotNull = CollectionsKt.filterNotNull(stringSet)) == null || (setEmptySet = CollectionsKt.toSet(listFilterNotNull)) == null) {
            setEmptySet = SetsKt.emptySet();
        }
        if (setEmptySet.contains(questionId)) {
            return false;
        }
        HashSet hashSet = new HashSet(setEmptySet);
        hashSet.add(questionId);
        mMKVGlobalPreferencesB.putStringSet(str, hashSet);
        LogUtils.INSTANCE.debugInfo("ThirdPartyModelUsageTracker", "recordDailyUsage: 今日已使用=" + hashSet.size() + "/2");
        return hashSet.size() >= 2;
    }

    @NotNull
    public final ExperimentConfig getFOLLOWUP_PURCHASE_CONFIG() {
        return FOLLOWUP_PURCHASE_CONFIG;
    }

    public final boolean recordFollowupUsage(@NotNull String questionId, @NotNull ExperimentConfig config) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(config, "config");
        if (CacheUtil.INSTANCE.isPlusUser()) {
            return false;
        }
        return d(questionId, config);
    }

    public final boolean shouldLockFollowup(@NotNull String questionId) {
        Set setEmptySet;
        List listFilterNotNull;
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        boolean z = false;
        if (CacheUtil.INSTANCE.isPlusUser()) {
            return false;
        }
        MMKVGlobalPreferences mMKVGlobalPreferencesB = b(FOLLOWUP_PURCHASE_CONFIG.getStorageKey());
        String strC = c();
        a(mMKVGlobalPreferencesB, strC);
        Set<String> stringSet = mMKVGlobalPreferencesB.getStringSet("third_party_model_question_ids_daily_" + strC, SetsKt.emptySet());
        if (stringSet == null || (listFilterNotNull = CollectionsKt.filterNotNull(stringSet)) == null || (setEmptySet = CollectionsKt.toSet(listFilterNotNull)) == null) {
            setEmptySet = SetsKt.emptySet();
        }
        if (setEmptySet.size() >= 2 && !setEmptySet.contains(questionId)) {
            z = true;
        }
        LogUtils.INSTANCE.debugInfo("ThirdPartyModelUsageTracker", "shouldLockFollowup: isLocked=" + z + ", 今日已使用=" + setEmptySet.size() + "/2, questionId=" + questionId);
        return z;
    }
}
