package com.mathsolvenow.panda.app.util;

import android.app.ActivityManager;
import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.preference.Preferences;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DeviceUtil.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u000bR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/mathsolvenow/panda/app/util/DeviceUtil;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lkotlin/Pair;", "", "getDeviceMemoryInfo", "(Landroid/content/Context;)Lkotlin/Pair;", "getCountryFromLocation", "(Landroid/content/Context;)Ljava/lang/String;", "a", "Ljava/lang/String;", "country", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceUtil {

    @NotNull
    public static final DeviceUtil INSTANCE = new DeviceUtil();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public static String country;

    public final String a(Context context) {
        String upperCase;
        try {
            Object systemService = context.getSystemService(Preferences.GLOBAL_MMKV_ID);
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            String networkCountryIso = ((TelephonyManager) systemService).getNetworkCountryIso();
            Intrinsics.checkNotNullExpressionValue(networkCountryIso, "getNetworkCountryIso(...)");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            upperCase = networkCountryIso.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        } catch (Exception e) {
            e.printStackTrace();
            upperCase = "";
        }
        LogUtils.INSTANCE.debugInfo("getCountryFromSim country = " + upperCase);
        return upperCase;
    }

    @NotNull
    public final String getCountryFromLocation(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!TextUtils.isEmpty(country)) {
            String str = country;
            return str == null ? "" : str;
        }
        String strA = a(context);
        country = strA;
        if (TextUtils.isEmpty(strA)) {
            country = context.getResources().getConfiguration().locale.getCountry();
        }
        String str2 = country;
        return str2 == null ? "" : str2;
    }

    @NotNull
    public final Pair<String, String> getDeviceMemoryInfo(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getSystemService("activity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
            float f = memoryInfo.totalMem / 1048576.0f;
            return new Pair<>(f + "M", (memoryInfo.availMem / 1048576.0f) + "M");
        } catch (Exception unused) {
            return new Pair<>("Unknown", "Unknown");
        }
    }
}
