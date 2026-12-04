package com.mathsolvenow.panda.app.ad.cloudx;

import com.mathsolvenow.panda.app.ad.cloudx.CloudXAdUnitIds;
import com.mathsolvenow.panda.app.util.AppConstantInfo;
import com.mathsolvenow.panda.app.util.BuildType;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CloudXAdUnitIds.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/cloudx/CloudXAdUnitIds;", "", "<init>", "()V", "", "a", "Lkotlin/Lazy;", "getOCR_INTERSTITIAL", "()Ljava/lang/String;", "OCR_INTERSTITIAL", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CloudXAdUnitIds {

    @NotNull
    public static final CloudXAdUnitIds INSTANCE = new CloudXAdUnitIds();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Lazy OCR_INTERSTITIAL = LazyKt.lazy(new Function0() { // from class: v0.a
        public final Object invoke() {
            return CloudXAdUnitIds.b();
        }
    });

    public static final String b() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "caxRFRCBQBl9Ij3PcoFiS" : "p2KczM_S3lUVMqtz3AQED";
    }

    @NotNull
    public final String getOCR_INTERSTITIAL() {
        return (String) OCR_INTERSTITIAL.getValue();
    }
}
