package io.cloudx.sdk.internal.buildinfo;

import android.os.Build;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: VirtualDeviceDetector.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005JE\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lio/cloudx/sdk/internal/buildinfo/VirtualDeviceDetector;", "", "<init>", "()V", "isVirtualDevice", "", "fingerprint", "", "model", "manufacturer", "brand", "device", "product", "hardware", "isVirtualDevice$sdk_release", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VirtualDeviceDetector {

    @NotNull
    public static final VirtualDeviceDetector INSTANCE = new VirtualDeviceDetector();

    public final boolean isVirtualDevice() {
        String FINGERPRINT = Build.FINGERPRINT;
        Intrinsics.checkNotNullExpressionValue(FINGERPRINT, "FINGERPRINT");
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        String BRAND = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
        String DEVICE = Build.DEVICE;
        Intrinsics.checkNotNullExpressionValue(DEVICE, "DEVICE");
        String PRODUCT = Build.PRODUCT;
        Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
        String HARDWARE = Build.HARDWARE;
        Intrinsics.checkNotNullExpressionValue(HARDWARE, "HARDWARE");
        return isVirtualDevice$sdk_release(FINGERPRINT, MODEL, MANUFACTURER, BRAND, DEVICE, PRODUCT, HARDWARE);
    }

    public final boolean isVirtualDevice$sdk_release(@NotNull String fingerprint, @NotNull String model, @NotNull String manufacturer, @NotNull String brand, @NotNull String device, @NotNull String product, @NotNull String hardware) {
        Intrinsics.checkNotNullParameter(fingerprint, "fingerprint");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(hardware, "hardware");
        if (StringsKt.contains(fingerprint, "generic", true) || StringsKt.contains(fingerprint, "unknown", true) || StringsKt.contains(model, "google_sdk", true) || StringsKt.contains(model, "Emulator", true) || StringsKt.contains(model, "Android SDK built for", true) || StringsKt.contains(model, "sdk_gphone", true) || StringsKt.contains(manufacturer, "Genymotion", true)) {
            return true;
        }
        return (StringsKt.contains(brand, "generic", true) && StringsKt.contains(device, "generic", true)) || StringsKt.contains(product, "google_sdk", true) || StringsKt.contains(product, "sdk_gphone", true) || StringsKt.contains(hardware, "goldfish", true) || StringsKt.contains(hardware, "ranchu", true);
    }
}
