package io.cloudx.adapter.meta;

import com.facebook.ads.AdSettings;
import kotlin.Metadata;

/* JADX INFO: compiled from: MetaAdapterInitializer.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\"\u0016\u0010\t\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\b¨\u0006\n"}, d2 = {"", "b", "()Ljava/lang/String;", "", "enable", "", "a", "(Z)V", "Z", "isInitialized", "adapter-meta_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MetaAdapterInitializerKt {
    public static boolean a;

    public static final void a(boolean z) {
        AdSettings.setTestMode(z);
        AdSettings.setDebugBuild(z);
    }

    public static final String b() {
        return "CLOUDX_3.2.0:6.21.0";
    }
}
