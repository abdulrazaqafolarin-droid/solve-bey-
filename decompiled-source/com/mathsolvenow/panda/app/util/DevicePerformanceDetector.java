package com.mathsolvenow.panda.app.util;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import com.blankj.utilcode.util.SDCardUtils;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.preference.Preferences;
import java.io.File;
import java.io.FileFilter;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: DevicePerformanceDetector.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0014\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/mathsolvenow/panda/app/util/DevicePerformanceDetector;", "", "<init>", "()V", "", "detectAndCache", "forceReDetect", "", "e", "()Z", "", "c", "()I", "Landroid/content/Context;", "context", "", "f", "(Landroid/content/Context;)D", "a", "Lkotlin/Lazy;", "isLowEndDevice", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DevicePerformanceDetector {

    @NotNull
    public static final DevicePerformanceDetector INSTANCE = new DevicePerformanceDetector();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Lazy isLowEndDevice = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.util.d
        public final Object invoke() {
            return Boolean.valueOf(DevicePerformanceDetector.g());
        }
    });

    public static final boolean d(File file) {
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return new Regex("cpu[0-9]+").matches(name);
    }

    public static final boolean g() {
        return INSTANCE.e();
    }

    public final int c() {
        try {
            File[] fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new FileFilter() { // from class: com.mathsolvenow.panda.app.util.e
                @Override // java.io.FileFilter
                public final boolean accept(File file) {
                    return DevicePerformanceDetector.d(file);
                }
            });
            int length = fileArrListFiles != null ? fileArrListFiles.length : Runtime.getRuntime().availableProcessors();
            LogUtils.INSTANCE.debugInfo("DevicePerformance", "CPU 核心数: " + length);
            return length;
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("DevicePerformance", "获取 CPU 核心数失败，使用默认值: " + e.getMessage());
            return Runtime.getRuntime().availableProcessors();
        }
    }

    public final void detectAndCache() {
        Preferences preferences = Preferences.INSTANCE;
        if (preferences.getGlobal().getBoolean("device_perf_detected", false)) {
            LogUtils.INSTANCE.debugInfo("DevicePerformance", "设备性能已检测过，使用缓存结果: isLowEnd=" + isLowEndDevice());
            return;
        }
        Application appContext = KtxKt.getAppContext();
        int iC = c();
        double dF = f(appContext);
        int i = Build.VERSION.SDK_INT;
        boolean z = iC <= 4 || dF <= 3.0d;
        preferences.getGlobal().putBoolean("device_is_low_end", z);
        preferences.getGlobal().putBoolean("device_perf_detected", true);
        preferences.getGlobal().putInt("device_cpu_cores", iC);
        preferences.getGlobal().putFloat("device_total_ram_gb", (float) dF);
        LogUtils logUtils = LogUtils.INSTANCE;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dF)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        logUtils.debugInfo("DevicePerformance", "✅ 设备性能检测完成: CPU核心=" + iC + ", 总内存=" + str + "GB, Android版本=" + i + " (" + Build.VERSION.RELEASE + "), 判定为" + (z ? "低端机" : "正常设备"));
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        Pair pair = TuplesKt.to("cpu_cores", Integer.valueOf(iC));
        Pair pair2 = TuplesKt.to("total_ram_gb", Integer.valueOf((int) dF));
        Pair pair3 = TuplesKt.to("android_version", Integer.valueOf(i));
        Pair pair4 = TuplesKt.to("is_low_end", Boolean.valueOf(z));
        Pair pair5 = TuplesKt.to("device_model", Build.MODEL);
        Pair pair6 = TuplesKt.to("device_brand", Build.BRAND);
        Pair pair7 = TuplesKt.to("device_storage", (SDCardUtils.getExternalAvailableSize() / ((long) 1073741824)) + "GB");
        String[] strArr = Build.SUPPORTED_ABIS;
        Intrinsics.checkNotNullExpressionValue(strArr, "SUPPORTED_ABIS");
        firebaseLogger.logEvent("device_performance_detected", MapsKt.mapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, TuplesKt.to("device_cpu_abi", ArraysKt.joinToString$default(strArr, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null))}));
    }

    public final boolean e() {
        Preferences preferences = Preferences.INSTANCE;
        if (preferences.getGlobal().getBoolean("device_perf_detected", false)) {
            return preferences.getGlobal().getBoolean("device_is_low_end", false);
        }
        detectAndCache();
        return preferences.getGlobal().getBoolean("device_is_low_end", false);
    }

    public final double f(Context context) {
        try {
            Object systemService = context.getSystemService("activity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
            double d = memoryInfo.totalMem / 1.073741824E9d;
            LogUtils logUtils = LogUtils.INSTANCE;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            logUtils.debugInfo("DevicePerformance", "设备总内存: " + str + " GB");
            return d;
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("DevicePerformance", "获取设备内存失败，使用默认值: " + e.getMessage());
            return 2.0d;
        }
    }

    public final void forceReDetect() {
        Preferences.INSTANCE.getGlobal().putBoolean("device_perf_detected", false);
        detectAndCache();
    }

    public final boolean isLowEndDevice() {
        return ((Boolean) isLowEndDevice.getValue()).booleanValue();
    }
}
