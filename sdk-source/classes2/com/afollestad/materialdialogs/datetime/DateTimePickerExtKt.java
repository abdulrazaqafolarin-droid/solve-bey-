package com.afollestad.materialdialogs.datetime;

import android.widget.TimePicker;
import androidx.annotation.CheckResult;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.viewpager.widget.ViewPager;
import com.afollestad.date.CalendarsKt;
import com.afollestad.date.DatePicker;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.WhichButton;
import com.afollestad.materialdialogs.actions.DialogActionExtKt;
import com.afollestad.materialdialogs.callbacks.DialogCallbackExtKt;
import com.afollestad.materialdialogs.customview.DialogCustomViewExtKt;
import com.afollestad.materialdialogs.datetime.internal.DateTimePickerAdapter;
import com.afollestad.materialdialogs.datetime.internal.TimeChangeListener;
import com.afollestad.materialdialogs.datetime.utils.DateTimeExtKt;
import com.afollestad.materialdialogs.datetime.utils.ViewExtKt;
import com.afollestad.materialdialogs.utils.MDUtil;
import com.afollestad.viewpagerdots.DotsIndicator;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DateTimePickerExt.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u0093\u0001\u0010\u0011\u001a\u00020\u0000*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052>\b\u0002\u0010\u0010\u001a8\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\tj\u0002`\u000f¢\u0006\u0004\b\u0011\u0010\u0012\u001a!\u0010\u0015\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0014\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0017\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0017\u0010\u0018*n\u0010\u0019\"4\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t24\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t¨\u0006\r"}, d2 = {"Lcom/afollestad/materialdialogs/MaterialDialog;", "Ljava/util/Calendar;", "minDateTime", "maxDateTime", "currentDateTime", "", "requireFutureDateTime", "show24HoursView", "autoFlipToTime", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "dialog", "datetime", "", "Lcom/afollestad/materialdialogs/datetime/DateTimeCallback;", "dateTimeCallback", "dateTimePicker", "(Lcom/afollestad/materialdialogs/MaterialDialog;Ljava/util/Calendar;Ljava/util/Calendar;Ljava/util/Calendar;ZZZLkotlin/jvm/functions/Function2;)Lcom/afollestad/materialdialogs/MaterialDialog;", "from", "to", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/Calendar;Ljava/util/Calendar;)Z", "selectedDateTime", "(Lcom/afollestad/materialdialogs/MaterialDialog;)Ljava/util/Calendar;", "DateTimeCallback"}, k = 2, mv = {1, 4, 0})
public final class DateTimePickerExtKt {
    public static final boolean a(Calendar calendar, Calendar calendar2) {
        return (calendar == null || CalendarsKt.getDayOfMonth(calendar) == CalendarsKt.getDayOfMonth(calendar2)) ? false : true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    @NotNull
    public static final MaterialDialog dateTimePicker(@NotNull final MaterialDialog materialDialog, @Nullable final Calendar calendar, @Nullable final Calendar calendar2, @Nullable final Calendar calendar3, final boolean z, final boolean z2, final boolean z3, @Nullable final Function2<? super MaterialDialog, ? super Calendar, Unit> function2) throws TypeCastException {
        Intrinsics.checkParameterIsNotNull(materialDialog, "$this$dateTimePicker");
        Integer numValueOf = Integer.valueOf(R.layout.md_datetime_picker_pager);
        MDUtil mDUtil = MDUtil.INSTANCE;
        DialogCustomViewExtKt.customView$default(materialDialog, numValueOf, null, false, true, false, mDUtil.isLandscape(materialDialog.getWindowContext()), 22, null);
        ViewPager pager = ViewExtKt.getPager(materialDialog);
        pager.setAdapter(new DateTimePickerAdapter());
        DotsIndicator pageIndicator = ViewExtKt.getPageIndicator(materialDialog);
        if (pageIndicator != null) {
            pageIndicator.attachViewPager(pager);
            pageIndicator.setDotTint(MDUtil.resolveColor$default(mDUtil, materialDialog.getWindowContext(), null, Integer.valueOf(android.R.attr.textColorPrimary), null, 10, null));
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
        datePicker.addOnDateChanged(new Function2<Calendar, Calendar, Unit>() { // from class: com.afollestad.materialdialogs.datetime.DateTimePickerExtKt$dateTimePicker$$inlined$apply$lambda$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public final void a(@NotNull Calendar calendar4, @NotNull Calendar calendar5) {
                Intrinsics.checkParameterIsNotNull(calendar4, "previous");
                Intrinsics.checkParameterIsNotNull(calendar5, "date");
                DatePicker datePicker2 = ViewExtKt.getDatePicker(materialDialog);
                Intrinsics.checkExpressionValueIsNotNull(datePicker2, "getDatePicker()");
                TimePicker timePicker = ViewExtKt.getTimePicker(materialDialog);
                Intrinsics.checkExpressionValueIsNotNull(timePicker, "getTimePicker()");
                DialogActionExtKt.setActionButtonEnabled(materialDialog, WhichButton.POSITIVE, !z || DateTimeExtKt.isFutureTime(datePicker2, timePicker));
                if (z3 && DateTimePickerExtKt.a(calendar4, calendar5)) {
                    ViewPager pager2 = ViewExtKt.getPager(materialDialog);
                    Intrinsics.checkExpressionValueIsNotNull(pager2, "getPager()");
                    pager2.setCurrentItem(1);
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((Calendar) obj, (Calendar) obj2);
                return Unit.INSTANCE;
            }
        });
        final TimePicker timePicker = ViewExtKt.getTimePicker(materialDialog);
        timePicker.setIs24HourView(Boolean.valueOf(z2));
        ViewExtKt.hour(timePicker, calendar3 != null ? calendar3.get(11) : 12);
        ViewExtKt.minute(timePicker, calendar3 != null ? calendar3.get(12) : 0);
        timePicker.setOnTimeChangedListener(new TimePicker.OnTimeChangedListener() { // from class: com.afollestad.materialdialogs.datetime.DateTimePickerExtKt$dateTimePicker$$inlined$apply$lambda$2
            @Override // android.widget.TimePicker.OnTimeChangedListener
            public final void onTimeChanged(TimePicker timePicker2, int i2, int i3) {
                DatePicker datePicker2 = ViewExtKt.getDatePicker(materialDialog);
                Intrinsics.checkExpressionValueIsNotNull(datePicker2, "getDatePicker()");
                TimePicker timePicker3 = timePicker;
                Intrinsics.checkExpressionValueIsNotNull(timePicker3, "this");
                DialogActionExtKt.setActionButtonEnabled(materialDialog, WhichButton.POSITIVE, !z || DateTimeExtKt.isFutureTime(datePicker2, timePicker3));
            }
        });
        MaterialDialog.positiveButton$default(materialDialog, Integer.valueOf(android.R.string.ok), null, new Function1<MaterialDialog, Unit>() { // from class: com.afollestad.materialdialogs.datetime.DateTimePickerExtKt.dateTimePicker.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void a(@NotNull MaterialDialog materialDialog2) {
                Intrinsics.checkParameterIsNotNull(materialDialog2, "it");
                DatePicker datePicker2 = ViewExtKt.getDatePicker(materialDialog);
                Intrinsics.checkExpressionValueIsNotNull(datePicker2, "getDatePicker()");
                TimePicker timePicker2 = ViewExtKt.getTimePicker(materialDialog);
                Intrinsics.checkExpressionValueIsNotNull(timePicker2, "getTimePicker()");
                Calendar calendar4 = DateTimeExtKt.toCalendar(datePicker2, timePicker2);
                Function2 function3 = function2;
                if (function3 != null) {
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((MaterialDialog) obj);
                return Unit.INSTANCE;
            }
        }, 2, null);
        MaterialDialog.negativeButton$default(materialDialog, Integer.valueOf(android.R.string.cancel), null, null, 6, null);
        if (z) {
            final TimeChangeListener timeChangeListener = new TimeChangeListener(materialDialog.getWindowContext(), ViewExtKt.getTimePicker(materialDialog), new Function1<TimePicker, Unit>() { // from class: com.afollestad.materialdialogs.datetime.DateTimePickerExtKt$dateTimePicker$changeListener$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final void a(@NotNull TimePicker timePicker2) {
                    Intrinsics.checkParameterIsNotNull(timePicker2, "it");
                    DatePicker datePicker2 = ViewExtKt.getDatePicker(materialDialog);
                    Intrinsics.checkExpressionValueIsNotNull(datePicker2, "getDatePicker()");
                    DialogActionExtKt.setActionButtonEnabled(materialDialog, WhichButton.POSITIVE, !z || DateTimeExtKt.isFutureTime(datePicker2, timePicker2));
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((TimePicker) obj);
                    return Unit.INSTANCE;
                }
            });
            DialogCallbackExtKt.onDismiss(materialDialog, new Function1<MaterialDialog, Unit>() { // from class: com.afollestad.materialdialogs.datetime.DateTimePickerExtKt.dateTimePicker.5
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

    public static /* synthetic */ MaterialDialog dateTimePicker$default(MaterialDialog materialDialog, Calendar calendar, Calendar calendar2, Calendar calendar3, boolean z, boolean z2, boolean z3, Function2 function2, int i2, Object obj) {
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
            z2 = false;
        }
        if ((i2 & 32) != 0) {
            z3 = true;
        }
        if ((i2 & 64) != 0) {
            function2 = null;
        }
        return dateTimePicker(materialDialog, calendar, calendar2, calendar3, z, z2, z3, function2);
    }

    @CheckResult
    @NotNull
    public static final Calendar selectedDateTime(@NotNull MaterialDialog materialDialog) {
        Intrinsics.checkParameterIsNotNull(materialDialog, "$this$selectedDateTime");
        DatePicker datePicker = ViewExtKt.getDatePicker(materialDialog);
        Intrinsics.checkExpressionValueIsNotNull(datePicker, "getDatePicker()");
        TimePicker timePicker = ViewExtKt.getTimePicker(materialDialog);
        Intrinsics.checkExpressionValueIsNotNull(timePicker, "getTimePicker()");
        return DateTimeExtKt.toCalendar(datePicker, timePicker);
    }
}
