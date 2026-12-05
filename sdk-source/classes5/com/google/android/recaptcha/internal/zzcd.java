package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: com.google.android.recaptcha:recaptcha@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public final class zzcd {

    @NotNull
    private final WebView zza;

    @NotNull
    private final CoroutineScope zzb;

    public zzcd(@NotNull WebView webView, @NotNull CoroutineScope coroutineScope) {
        this.zza = webView;
        this.zzb = coroutineScope;
    }

    public final void zzb(@NotNull String str, @NotNull String... strArr) {
        BuildersKt.launch$default(this.zzb, (CoroutineContext) null, (CoroutineStart) null, new zzcc((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null), 3, (Object) null);
    }
}
