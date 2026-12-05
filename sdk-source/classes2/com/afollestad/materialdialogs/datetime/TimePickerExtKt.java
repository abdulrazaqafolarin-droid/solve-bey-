package com.afollestad.materialdialogs.datetime;

import android.widget.TimePicker;
import androidx.annotation.CheckResult;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.WhichButton;
import com.afollestad.materialdialogs.actions.DialogActionExtKt;
import com.afollestad.materialdialogs.callbacks.DialogCallbackExtKt;
import com.afollestad.materialdialogs.customview.DialogCustomViewExtKt;
import com.afollestad.materialdialogs.datetime.internal.TimeChangeListener;
import com.afollestad.materialdialogs.datetime.utils.DateTimeExtKt;
import com.afollestad.materialdialogs.datetime.utils.ViewExtKt;
import com.afollestad.materialdialogs.utils.MDUtil;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TimePickerExt.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0007\u001aj\u0010\u0003\u001a\u00020\u0002*\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062>\b\u0002\u0010\b\u001a8\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\tj\u0002`\u000f¨\u0006\r"}, d2 = {"selectedTime", "Ljava/util/Calendar;", "Lcom/afollestad/materialdialogs/MaterialDialog;", "timePicker", "currentTime", "requireFutureTime", "", "show24HoursView", "timeCallback", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "dialog", "datetime", "", "Lcom/afollestad/materialdialogs/datetime/DateTimeCallback;"}, k = 2, mv = {1, 1, 16})
public final class TimePickerExtKt {
    @CheckResult
    @NotNull
    public static final Calendar selectedTime(@NotNull MaterialDialog materialDialog) {
        Intrinsics.checkParameterIsNotNull(materialDialog, "$this$selectedTime");
        TimePicker timePicker = ViewExtKt.getTimePicker(materialDialog);
        Intrinsics.checkExpressionValueIsNotNull(timePicker, "getTimePicker()");
        return DateTimeExtKt.toCalendar(timePicker);
    }

    @NotNull
    public static final MaterialDialog timePicker(@NotNull final MaterialDialog materialDialog, @Nullable final Calendar calendar, final boolean z, final boolean z2, @Nullable final Function2<? super MaterialDialog, ? super Calendar, Unit> function2) {
        Intrinsics.checkParameterIsNotNull(materialDialog, "$this$timePicker");
        DialogCustomViewExtKt.customView$default(materialDialog, Integer.valueOf(R.layout.md_datetime_picker_time), null, false, true, false, MDUtil.INSTANCE.isLandscape(materialDialog.getWindowContext()), 22, null);
        final TimePicker timePicker = ViewExtKt.getTimePicker(materialDialog);
        timePicker.setIs24HourView(Boolean.valueOf(z2));
        if (calendar != null) {
            ViewExtKt.hour(timePicker, calendar.get(11));
            ViewExtKt.minute(timePicker, calendar.get(12));
        }
        timePicker.setOnTimeChangedListener(new TimePicker.OnTimeChangedListener() { // from class: com.afollestad.materialdialogs.datetime.TimePickerExtKt$timePicker$$inlined$with$lambda$1
            @Override // android.widget.TimePicker.OnTimeChangedListener
            public final void onTimeChanged(TimePicker timePicker2, int i2, int i3) {
                DialogActionExtKt.setActionButtonEnabled(materialDialog, WhichButton.POSITIVE, !z || DateTimeExtKt.isFutureTime(timePicker));
            }
        });
        MaterialDialog.positiveButton$default(materialDialog, Integer.valueOf(android.R.string.ok), null, new Function1<MaterialDialog, Unit>() { // from class: com.afollestad.materialdialogs.datetime.TimePickerExtKt.timePicker.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void a(@NotNull MaterialDialog materialDialog2) {
                Intrinsics.checkParameterIsNotNull(materialDialog2, "it");
                Function2 function3 = function2;
                if (function3 != null) {
                    TimePicker timePicker2 = ViewExtKt.getTimePicker(materialDialog);
                    Intrinsics.checkExpressionValueIsNotNull(timePicker2, "getTimePicker()");
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((MaterialDialog) obj);
                return Unit.INSTANCE;
            }
        }, 2, null);
        MaterialDialog.negativeButton$default(materialDialog, Integer.valueOf(android.R.string.cancel), null, null, 6, null);
        if (z) {
            final TimeChangeListener timeChangeListener = new TimeChangeListener(materialDialog.getWindowContext(), ViewExtKt.getTimePicker(materialDialog), new Function1<TimePicker, Unit>() { // from class: com.afollestad.materialdialogs.datetime.TimePickerExtKt$timePicker$changeListener$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final void a(@NotNull TimePicker timePicker2) {
                    Intrinsics.checkParameterIsNotNull(timePicker2, "it");
                    DialogActionExtKt.setActionButtonEnabled(materialDialog, WhichButton.POSITIVE, !z || DateTimeExtKt.isFutureTime(timePicker2));
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((TimePicker) obj);
                    return Unit.INSTANCE;
                }
            });
            DialogCallbackExtKt.onDismiss(materialDialog, new Function1<MaterialDialog, Unit>() { // from class: com.afollestad.materialdialogs.datetime.TimePickerExtKt.timePicker.3
                {
                    super(1);
                }

                public final void a(@NotNull MaterialDialog materialDialog2) {
                    Intrinsics.checkParameterIsNotNull(materialDialog2, "it");
                    timeChangeListener.dispose();
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((MaterialDialog) obj);
                    return Unit.INSTANCE;
                }
            });
        }
        return materialDialog;
    }

    public static /* synthetic */ MaterialDialog timePicker$default(MaterialDialog materialDialog, Calendar calendar, boolean z, boolean z2, Function2 function2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            calendar = null;
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            z2 = true;
        }
        if ((i2 & 8) != 0) {
            function2 = null;
        }
        return timePicker(materialDialog, calendar, z, z2, function2);
    }
}
