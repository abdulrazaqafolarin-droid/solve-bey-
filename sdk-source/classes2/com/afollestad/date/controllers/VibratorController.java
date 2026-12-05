package com.afollestad.date.controllers;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Vibrator;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.afollestad.date.R;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: VibratorController.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rR \u0010\u0011\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010\u000e\u0012\u0004\b\u0010\u0010\n\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/afollestad/date/controllers/VibratorController;", "", "Landroid/content/Context;", "context", "Landroid/content/res/TypedArray;", "typedArray", "<init>", "(Landroid/content/Context;Landroid/content/res/TypedArray;)V", "", "vibrateForSelection", "()V", "", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "()Z", "Z", "getSelectionVibrates", "selectionVibrates$annotations", "selectionVibrates", "Landroid/os/Vibrator;", "b", "Landroid/os/Vibrator;", "vibrator", "c", "Landroid/content/Context;", "Companion", "com.afollestad.date-picker"}, k = 1, mv = {1, 4, 0})
public final class VibratorController {
    public static final long VIBRATION_DURATION = 15;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean selectionVibrates;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Vibrator vibrator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public VibratorController(@NotNull Context context, @NotNull TypedArray typedArray) throws TypeCastException {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(typedArray, "typedArray");
        this.context = context;
        this.selectionVibrates = typedArray.getBoolean(R.styleable.DatePicker_date_picker_selection_vibrates, true);
        Object systemService = context.getSystemService("vibrator");
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.os.Vibrator");
        }
        this.vibrator = (Vibrator) systemService;
    }

    public final boolean a() {
        return ContextCompat.checkSelfPermission(this.context, "android.permission.VIBRATE") == 0;
    }

    public final boolean getSelectionVibrates() {
        return this.selectionVibrates;
    }

    @SuppressLint({"MissingPermission"})
    public final void vibrateForSelection() {
        if (this.selectionVibrates && a()) {
            this.vibrator.vibrate(15L);
        }
    }

    @VisibleForTesting
    public static /* synthetic */ void selectionVibrates$annotations() {
    }
}
