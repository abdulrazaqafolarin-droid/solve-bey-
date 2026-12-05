package com.afollestad.materialdialogs.datetime;

import androidx.annotation.CheckResult;
import com.afollestad.date.DatePicker;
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

/* JADX INFO: compiled from: DatePickerExt.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001ax\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072>\b\u0002\u0010\b\u001a8\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\tj\u0002`\u000f\u001a\f\u0010\u0010\u001a\u00020\u0003*\u00020\u0001H\u0007¨\u0006\r"}, d2 = {"datePicker", "Lcom/afollestad/materialdialogs/MaterialDialog;", "minDate", "Ljava/util/Calendar;", "maxDate", "currentDate", "requireFutureDate", "", "dateCallback", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "dialog", "datetime", "", "Lcom/afollestad/materialdialogs/datetime/DateTimeCallback;", "selectedDate"}, k = 2, mv = {1, 1, 16})
public final class DatePickerExtKt {
    @NotNull
    public static final MaterialDialog datePicker(@NotNull final MaterialDialog materialDialog, @Nullable final Calendar calendar, @Nullable final Calendar calendar2, @Nullable final Calendar calendar3, final boolean z, @Nullable final Function2<? super MaterialDialog, ? super Calendar, Unit> function2) {
        Intrinsics.checkParameterIsNotNull(materialDialog, "$this$datePicker");
        DialogCustomViewExtKt.customView$default(materialDialog, Integer.valueOf(R.layout.md_datetime_picker_date), null, false, true, false, MDUtil.INSTANCE.isLandscape(materialDialog.getWindowContext()), 22, null);
        boolean z2 = true;
        if (!(calendar == null || calendar3 == null || calendar.before(calendar3))) {
            throw new IllegalStateException("Your `minDate` must be less than `currentDate`.");
        }
        if (calendar2 != null && calendar3 != null && !calendar2.after(calendar3)) {
            z2 = false;
        }
        if (!z2) {
            throw new IllegalStateException("Your `maxDate` must be bigger than `currentDate`.");
        }
        DatePicker datePicker = ViewExtKt.getDatePicker(materialDialog);
        if (calendar != null) {
            datePicker.setMinDate(calendar);
        }
        if (calendar2 != null) {
            datePicker.setMaxDate(calendar2);
        }
        if (calendar3 != null) {
            DatePicker.setDate$default(datePicker, calendar3, false, 2, null);
        }
        datePicker.addOnDateChanged(new Function2<Calendar, Calendar, Unit>() { // from class: com.afollestad.materialdialogs.datetime.DatePickerExtKt$datePicker$$inlined$apply$lambda$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public final void a(@NotNull Calendar calendar4, @NotNull Calendar calendar5) {
                Intrinsics.checkParameterIsNotNull(calendar4, "<anonymous parameter 0>");
                Intrinsics.checkParameterIsNotNull(calendar5, "<anonymous parameter 1>");
                DatePicker datePicker2 = ViewExtKt.getDatePicker(materialDialog);
                Intrinsics.checkExpressionValueIsNotNull(datePicker2, "getDatePicker()");
                DialogActionExtKt.setActionButtonEnabled(materialDialog, WhichButton.POSITIVE, !z || DateTimeExtKt.isFutureDate(datePicker2));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((Calendar) obj, (Calendar) obj2);
                return Unit.INSTANCE;
            }
        });
        MaterialDialog.positiveButton$default(materialDialog, Integer.valueOf(android.R.string.ok), null, new Function1<MaterialDialog, Unit>() { // from class: com.afollestad.materialdialogs.datetime.DatePickerExtKt.datePicker.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void a(@NotNull MaterialDialog materialDialog2) {
                Function2 function3;
                Intrinsics.checkParameterIsNotNull(materialDialog2, "it");
                Calendar date = ViewExtKt.getDatePicker(materialDialog).getDate();
                if (date == null || (function3 = function2) == null) {
                    return;
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((MaterialDialog) obj);
                return Unit.INSTANCE;
            }
        }, 2, null);
        MaterialDialog.negativeButton$default(materialDialog, Integer.valueOf(android.R.string.cancel), null, null, 6, null);
        if (z) {
            final TimeChangeListener timeChangeListener = new TimeChangeListener(materialDialog.getWindowContext(), ViewExtKt.getDatePicker(materialDialog), new Function1<DatePicker, Unit>() { // from class: com.afollestad.materialdialogs.datetime.DatePickerExtKt$datePicker$changeListener$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final void a(@NotNull DatePicker datePicker2) {
                    Intrinsics.checkParameterIsNotNull(datePicker2, "it");
                    DialogActionExtKt.setActionButtonEnabled(materialDialog, WhichButton.POSITIVE, !z || DateTimeExtKt.isFutureDate(datePicker2));
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((DatePicker) obj);
                    return Unit.INSTANCE;
                }
            });
            DialogCallbackExtKt.onDismiss(materialDialog, new Function1<MaterialDialog, Unit>() { // from class: com.afollestad.materialdialogs.datetime.DatePickerExtKt.datePicker.5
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

    public static /* synthetic */ MaterialDialog datePicker$default(MaterialDialog materialDialog, Calendar calendar, Calendar calendar2, Calendar calendar3, boolean z, Function2 function2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            calendar = null;
        }
        if ((i2 & 2) != 0) {
            calendar2 = null;
        }
        if ((i2 & 4) != 0) {
            calendar3 = null;
        }
        if ((i2 & 8) != 0) {
            z = false;
        }
        if ((i2 & 16) != 0) {
            function2 = null;
        }
        return datePicker(materialDialog, calendar, calendar2, calendar3, z, function2);
    }

    @CheckResult
    @NotNull
    public static final Calendar selectedDate(@NotNull MaterialDialog materialDialog) {
        Intrinsics.checkParameterIsNotNull(materialDialog, "$this$selectedDate");
        Calendar date = ViewExtKt.getDatePicker(materialDialog).getDate();
        if (date == null) {
            Intrinsics.throwNpe();
        }
        return date;
    }
}
