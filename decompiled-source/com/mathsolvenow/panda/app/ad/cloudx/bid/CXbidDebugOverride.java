package com.mathsolvenow.panda.app.ad.cloudx.bid;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.ad.manager.AdUnitIds;
import com.mathsolvenow.panda.app.util.AppConstantInfo;
import com.mathsolvenow.panda.preference.IPreferences;
import com.mathsolvenow.panda.preference.Preferences;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CXbidDebugOverride.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0017\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u0004\u0018\u00010\u00112\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u0006J\u0015\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\nJ\r\u0010\u001d\u001a\u00020\u0011¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0004¢\u0006\u0004\b#\u0010\u0006J\u0015\u0010$\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b$\u0010\nJ\r\u0010%\u001a\u00020\u0011¢\u0006\u0004\b%\u0010\u001eJ\u0015\u0010&\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b&\u0010 J\u000f\u0010'\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b'\u0010\"J\r\u0010(\u001a\u00020\b¢\u0006\u0004\b(\u0010\u0003R-\u0010/\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0*0)8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00064"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/cloudx/bid/CXbidDebugOverride;", "", "<init>", "()V", "", "isMasterEnabled", "()Z", "enabled", "", "setMasterEnabled", "(Z)V", "", "adUnitId", "isAdmobOverrideEnabled", "(Ljava/lang/String;)Z", "setAdmobOverrideEnabled", "(Ljava/lang/String;Z)V", "", "getAdmobEcpmInput", "(Ljava/lang/String;)D", "ecpm", "setAdmobEcpmInput", "(Ljava/lang/String;D)V", "getAdmobEcpmOverride", "(Ljava/lang/String;)Ljava/lang/Double;", "effectiveLoadAdUnitId", "(Ljava/lang/String;)Ljava/lang/String;", "isCloudxOverrideEnabled", "setCloudxOverrideEnabled", "getCloudxEcpmInput", "()D", "setCloudxEcpmInput", "(D)V", "getCloudxEcpmOverride", "()Ljava/lang/Double;", "isFallbackOverrideEnabled", "setFallbackOverrideEnabled", "getFallbackEcpmInput", "setFallbackEcpmInput", "getFallbackEcpmOverride", "clearAll", "", "Lkotlin/Pair;", "a", "Lkotlin/Lazy;", "getADMOB_AD_UNITS", "()Ljava/util/List;", "ADMOB_AD_UNITS", "Lcom/mathsolvenow/panda/preference/IPreferences;", "c", "()Lcom/mathsolvenow/panda/preference/IPreferences;", "store", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCXbidDebugOverride.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CXbidDebugOverride.kt\ncom/mathsolvenow/panda/app/ad/cloudx/bid/CXbidDebugOverride\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,187:1\n1869#2,2:188\n*S KotlinDebug\n*F\n+ 1 CXbidDebugOverride.kt\ncom/mathsolvenow/panda/app/ad/cloudx/bid/CXbidDebugOverride\n*L\n180#1:188,2\n*E\n"})
public final class CXbidDebugOverride {

    @NotNull
    public static final CXbidDebugOverride INSTANCE = new CXbidDebugOverride();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Lazy ADMOB_AD_UNITS = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.cloudx.bid.a
        public final Object invoke() {
            return CXbidDebugOverride.b();
        }
    });

    public static final List b() {
        AdUnitIds adUnitIds = AdUnitIds.INSTANCE;
        return CollectionsKt.listOf(new Pair[]{TuplesKt.to("OCR_A1", adUnitIds.getOCR_A1()), TuplesKt.to("OCR_B1", adUnitIds.getOCR_B1()), TuplesKt.to("OCR_A3", adUnitIds.getOCR_A3()), TuplesKt.to("OCR_B2", adUnitIds.getOCR_B2()), TuplesKt.to("OCR_A5", adUnitIds.getOCR_A5())});
    }

    public final IPreferences c() {
        return Preferences.INSTANCE.getGlobal();
    }

    public final void clearAll() {
        if (AppConstantInfo.INSTANCE.isDebug()) {
            c().putBoolean("cxbid_debug_master_enabled", false);
            c().putBoolean("cxbid_debug_cloudx_enabled", false);
            c().putFloat("cxbid_debug_cloudx_ecpm", 0.0f);
            c().putBoolean("cxbid_debug_fallback_enabled", false);
            c().putFloat("cxbid_debug_fallback_ecpm", 0.0f);
            Iterator<T> it = getADMOB_AD_UNITS().iterator();
            while (it.hasNext()) {
                String str = (String) ((Pair) it.next()).component2();
                CXbidDebugOverride cXbidDebugOverride = INSTANCE;
                cXbidDebugOverride.c().putBoolean("cxbid_debug_admob_enabled_" + str, false);
                cXbidDebugOverride.c().putFloat("cxbid_debug_admob_ecpm_" + str, 0.0f);
            }
            LogUtils.INSTANCE.debugInfo("广告服务-CXbid-Debug", "clearAll: 所有 override 已清除");
        }
    }

    @NotNull
    public final String effectiveLoadAdUnitId(@NotNull String adUnitId) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        return (isAdmobOverrideEnabled(adUnitId) && StringsKt.startsWith$default(adUnitId, "ca-app-pub-3940256099942544/1033173712_", false, 2, (Object) null)) ? AdUnitIds.INTERSTITIAL_DEBUG : adUnitId;
    }

    @NotNull
    public final List<Pair<String, String>> getADMOB_AD_UNITS() {
        return (List) ADMOB_AD_UNITS.getValue();
    }

    public final double getAdmobEcpmInput(@NotNull String adUnitId) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        return c().getFloat("cxbid_debug_admob_ecpm_" + adUnitId, 0.0f);
    }

    @Nullable
    public final Double getAdmobEcpmOverride(@NotNull String adUnitId) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        if (!isAdmobOverrideEnabled(adUnitId)) {
            return null;
        }
        double admobEcpmInput = getAdmobEcpmInput(adUnitId);
        if (admobEcpmInput > 0.0d) {
            return Double.valueOf(admobEcpmInput);
        }
        return null;
    }

    public final double getCloudxEcpmInput() {
        return c().getFloat("cxbid_debug_cloudx_ecpm", 0.0f);
    }

    @Nullable
    public final Double getCloudxEcpmOverride() {
        if (!isCloudxOverrideEnabled()) {
            return null;
        }
        double cloudxEcpmInput = getCloudxEcpmInput();
        if (cloudxEcpmInput > 0.0d) {
            return Double.valueOf(cloudxEcpmInput);
        }
        return null;
    }

    public final double getFallbackEcpmInput() {
        return c().getFloat("cxbid_debug_fallback_ecpm", 0.0f);
    }

    @Nullable
    public final Double getFallbackEcpmOverride() {
        if (!isFallbackOverrideEnabled()) {
            return null;
        }
        double fallbackEcpmInput = getFallbackEcpmInput();
        if (fallbackEcpmInput > 0.0d) {
            return Double.valueOf(fallbackEcpmInput);
        }
        return null;
    }

    public final boolean isAdmobOverrideEnabled(@NotNull String adUnitId) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        if (!isMasterEnabled()) {
            return false;
        }
        return c().getBoolean("cxbid_debug_admob_enabled_" + adUnitId, false);
    }

    public final boolean isCloudxOverrideEnabled() {
        if (isMasterEnabled()) {
            return c().getBoolean("cxbid_debug_cloudx_enabled", false);
        }
        return false;
    }

    public final boolean isFallbackOverrideEnabled() {
        if (isMasterEnabled()) {
            return c().getBoolean("cxbid_debug_fallback_enabled", false);
        }
        return false;
    }

    public final boolean isMasterEnabled() {
        if (AppConstantInfo.INSTANCE.isDebug()) {
            return c().getBoolean("cxbid_debug_master_enabled", false);
        }
        return false;
    }

    public final void setAdmobEcpmInput(@NotNull String adUnitId, double ecpm) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        if (AppConstantInfo.INSTANCE.isDebug()) {
            c().putFloat("cxbid_debug_admob_ecpm_" + adUnitId, (float) ecpm);
        }
    }

    public final void setAdmobOverrideEnabled(@NotNull String adUnitId, boolean enabled) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        if (AppConstantInfo.INSTANCE.isDebug()) {
            c().putBoolean("cxbid_debug_admob_enabled_" + adUnitId, enabled);
        }
    }

    public final void setCloudxEcpmInput(double ecpm) {
        if (AppConstantInfo.INSTANCE.isDebug()) {
            c().putFloat("cxbid_debug_cloudx_ecpm", (float) ecpm);
        }
    }

    public final void setCloudxOverrideEnabled(boolean enabled) {
        if (AppConstantInfo.INSTANCE.isDebug()) {
            c().putBoolean("cxbid_debug_cloudx_enabled", enabled);
        }
    }

    public final void setFallbackEcpmInput(double ecpm) {
        if (AppConstantInfo.INSTANCE.isDebug()) {
            c().putFloat("cxbid_debug_fallback_ecpm", (float) ecpm);
        }
    }

    public final void setFallbackOverrideEnabled(boolean enabled) {
        if (AppConstantInfo.INSTANCE.isDebug()) {
            c().putBoolean("cxbid_debug_fallback_enabled", enabled);
        }
    }

    public final void setMasterEnabled(boolean enabled) {
        if (AppConstantInfo.INSTANCE.isDebug()) {
            c().putBoolean("cxbid_debug_master_enabled", enabled);
            LogUtils.INSTANCE.debugInfo("广告服务-CXbid-Debug", "master enabled=" + enabled);
        }
    }
}
