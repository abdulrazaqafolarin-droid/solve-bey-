package com.afollestad.date.util;

import android.view.View;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Debouncer.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/afollestad/date/util/Debouncer;", "", "<init>", "()V", "Landroid/view/View;", "view", "", "canPerform", "(Landroid/view/View;)Z", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "Z", "enabled", "Ljava/lang/Runnable;", "b", "Ljava/lang/Runnable;", "enableAgain", "com.afollestad.date-picker"}, k = 1, mv = {1, 4, 0})
public final class Debouncer {
    public static final Debouncer INSTANCE = new Debouncer();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static volatile boolean enabled = true;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Runnable enableAgain = new Runnable() { // from class: com.afollestad.date.util.Debouncer$enableAgain$1
        @Override // java.lang.Runnable
        public final void run() {
            Debouncer debouncer = Debouncer.INSTANCE;
            Debouncer.enabled = true;
        }
    };

    public final boolean canPerform(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        if (!enabled) {
            return false;
        }
        enabled = false;
        view.post(enableAgain);
        return true;
    }
}
