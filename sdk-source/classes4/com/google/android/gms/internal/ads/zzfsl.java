package com.google.android.gms.internal.ads;

import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzfsl {
    private final zzfsx zza;
    private final WebView zzb;
    private final List zzc = new ArrayList();
    private final Map zzd = new HashMap();

    @Nullable
    private final String zze;

    @Nullable
    private final String zzf;
    private final zzfsm zzg;

    private zzfsl(zzfsx zzfsxVar, WebView webView, String str, List list, @Nullable String str2, @Nullable String str3, zzfsm zzfsmVar) {
        this.zza = zzfsxVar;
        this.zzb = webView;
        this.zzg = zzfsmVar;
        this.zzf = str2;
        this.zze = str3;
    }

    public static zzfsl zza(zzfsx zzfsxVar, WebView webView, @Nullable String str, @Nullable String str2) {
        if (str2 != null) {
            zzfuh.zzd(str2, UserVerificationMethods.USER_VERIFY_HANDPRINT, "CustomReferenceData is greater than 256 characters");
        }
        return new zzfsl(zzfsxVar, webView, null, null, str, str2, zzfsm.HTML);
    }

    public static zzfsl zzb(zzfsx zzfsxVar, WebView webView, @Nullable String str, @Nullable String str2) {
        zzfuh.zzd(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, UserVerificationMethods.USER_VERIFY_HANDPRINT, "CustomReferenceData is greater than 256 characters");
        return new zzfsl(zzfsxVar, webView, null, null, str, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, zzfsm.JAVASCRIPT);
    }

    public final zzfsx zzc() {
        return this.zza;
    }

    public final List zzd() {
        return Collections.unmodifiableList(this.zzc);
    }

    public final Map zze() {
        return Collections.unmodifiableMap(this.zzd);
    }

    public final WebView zzf() {
        return this.zzb;
    }

    @Nullable
    public final String zzg() {
        return this.zzf;
    }

    @Nullable
    public final String zzh() {
        return this.zze;
    }

    public final zzfsm zzi() {
        return this.zzg;
    }
}
