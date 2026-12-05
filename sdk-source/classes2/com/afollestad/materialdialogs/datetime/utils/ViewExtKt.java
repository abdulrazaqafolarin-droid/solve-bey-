package com.afollestad.materialdialogs.datetime.utils;

import android.widget.TimePicker;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.viewpager.widget.ViewPager;
import com.afollestad.date.DatePicker;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.datetime.R;
import com.afollestad.viewpagerdots.DotsIndicator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ViewExt.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u001b\u0010\u0002\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0002\u0010\u0007\u001a\u001b\u0010\u0004\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0007\u001a\u001b\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\t0\t*\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001b\u0010\r\u001a\n \n*\u0004\u0018\u00010\u00000\u0000*\u00020\bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0010\u001a\n \n*\u0004\u0018\u00010\u000f0\u000f*\u00020\bH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0012*\u00020\bH\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroid/widget/TimePicker;", "", "hour", "(Landroid/widget/TimePicker;)I", "minute", "value", "", "(Landroid/widget/TimePicker;I)V", "Lcom/afollestad/materialdialogs/MaterialDialog;", "Lcom/afollestad/date/DatePicker;", "kotlin.jvm.PlatformType", "getDatePicker", "(Lcom/afollestad/materialdialogs/MaterialDialog;)Lcom/afollestad/date/DatePicker;", "getTimePicker", "(Lcom/afollestad/materialdialogs/MaterialDialog;)Landroid/widget/TimePicker;", "Landroidx/viewpager/widget/ViewPager;", "getPager", "(Lcom/afollestad/materialdialogs/MaterialDialog;)Landroidx/viewpager/widget/ViewPager;", "Lcom/afollestad/viewpagerdots/DotsIndicator;", "getPageIndicator", "(Lcom/afollestad/materialdialogs/MaterialDialog;)Lcom/afollestad/viewpagerdots/DotsIndicator;", "", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "()Z", "datetime"}, k = 2, mv = {1, 4, 0})
public final class ViewExtKt {
    public static final boolean a() {
        return true;
    }

    public static final DatePicker getDatePicker(@NotNull MaterialDialog materialDialog) {
        Intrinsics.checkParameterIsNotNull(materialDialog, "$this$getDatePicker");
        return (DatePicker) materialDialog.findViewById(R.id.datetimeDatePicker);
    }

    @Nullable
    public static final DotsIndicator getPageIndicator(@NotNull MaterialDialog materialDialog) {
        Intrinsics.checkParameterIsNotNull(materialDialog, "$this$getPageIndicator");
        return (DotsIndicator) materialDialog.findViewById(R.id.datetimePickerPagerDots);
    }

    public static final ViewPager getPager(@NotNull MaterialDialog materialDialog) {
        Intrinsics.checkParameterIsNotNull(materialDialog, "$this$getPager");
        return (ViewPager) materialDialog.findViewById(R.id.dateTimePickerPager);
    }

    public static final TimePicker getTimePicker(@NotNull MaterialDialog materialDialog) {
        Intrinsics.checkParameterIsNotNull(materialDialog, "$this$getTimePicker");
        return (TimePicker) materialDialog.findViewById(R.id.datetimeTimePicker);
    }

    public static final int hour(@NotNull TimePicker timePicker) {
        Intrinsics.checkParameterIsNotNull(timePicker, "$this$hour");
        if (a()) {
            return timePicker.getHour();
        }
        Integer currentHour = timePicker.getCurrentHour();
        Intrinsics.checkExpressionValueIsNotNull(currentHour, "currentHour");
        return currentHour.intValue();
    }

    public static final int minute(@NotNull TimePicker timePicker) {
        Intrinsics.checkParameterIsNotNull(timePicker, "$this$minute");
        if (a()) {
            return timePicker.getMinute();
        }
        Integer currentMinute = timePicker.getCurrentMinute();
        Intrinsics.checkExpressionValueIsNotNull(currentMinute, "currentMinute");
        return currentMinute.intValue();
    }

    public static final void hour(@NotNull TimePicker timePicker, int i2) {
        Intrinsics.checkParameterIsNotNull(timePicker, "$this$hour");
        if (a()) {
            timePicker.setHour(i2);
        } else {
            timePicker.setCurrentHour(Integer.valueOf(i2));
        }
    }

    public static final void minute(@NotNull TimePicker timePicker, int i2) {
        Intrinsics.checkParameterIsNotNull(timePicker, "$this$minute");
        if (a()) {
            timePicker.setMinute(i2);
        } else {
            timePicker.setCurrentMinute(Integer.valueOf(i2));
        }
    }
}
