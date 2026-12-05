package com.afollestad.date;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.annotation.CheckResult;
import androidx.annotation.IntRange;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.afollestad.date.adapters.MonthAdapter;
import com.afollestad.date.adapters.MonthItemAdapter;
import com.afollestad.date.adapters.YearAdapter;
import com.afollestad.date.controllers.DatePickerController;
import com.afollestad.date.controllers.MinMaxController;
import com.afollestad.date.controllers.VibratorController;
import com.afollestad.date.data.DateFormatter;
import com.afollestad.date.data.MonthItem;
import com.afollestad.date.managers.DatePickerLayoutManager;
import com.afollestad.date.renderers.MonthItemRenderer;
import com.afollestad.date.util.AttrsKt;
import com.afollestad.date.util.TypefaceHelper;
import com.afollestad.date.view.DatePickerSavedState;
import java.util.Calendar;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DatePicker.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 b2\u00020\u0001:\u0001bB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ9\u0010\r\u001a\u00020\f2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0001\u0010\u0011\u001a\u00020\u000f2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u0013J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0016\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u0017\u001a\u00020\f2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\b\u0001\u0010\u0011\u001a\u00020\u000f2\b\b\u0001\u0010\u0019\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u001aJ\u000f\u0010\u001b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001b\u0010\u0015J\u0015\u0010\u001c\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u0018J+\u0010\u001c\u001a\u00020\f2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\b\u0001\u0010\u0011\u001a\u00020\u000f2\b\b\u0001\u0010\u0019\u001a\u00020\u000f¢\u0006\u0004\b\u001c\u0010\u001aJ2\u0010\"\u001a\u00020\f2!\u0010!\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\f0\u001dH\u0007¢\u0006\u0004\b\"\u0010#JI\u0010'\u001a\u00020\f2:\u0010!\u001a6\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(%\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\f0$j\u0002`&¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\f¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\fH\u0014¢\u0006\u0004\b+\u0010*J\u0011\u0010-\u001a\u0004\u0018\u00010,H\u0014¢\u0006\u0004\b-\u0010.J\u0019\u00100\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u00010,H\u0014¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\fH\u0014¢\u0006\u0004\b2\u0010*J\u001f\u00105\u001a\u00020\f2\u0006\u00103\u001a\u00020\u000f2\u0006\u00104\u001a\u00020\u000fH\u0014¢\u0006\u0004\b5\u00106J7\u0010<\u001a\u00020\f2\u0006\u00107\u001a\u00020\n2\u0006\u00108\u001a\u00020\u000f2\u0006\u00109\u001a\u00020\u000f2\u0006\u0010:\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020\u000fH\u0014¢\u0006\u0004\b<\u0010=J\u001d\u0010A\u001a\u00020\f2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020?0>H\u0002¢\u0006\u0004\bA\u0010BR\u001a\u0010G\u001a\u00020C8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bA\u0010D\u001a\u0004\bE\u0010FR\u001a\u0010M\u001a\u00020H8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0014\u0010Q\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010Y\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010]\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010a\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`¨\u0006c"}, d2 = {"Lcom/afollestad/date/DatePicker;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Ljava/util/Calendar;", "calendar", "", "notifyListeners", "", "setDate", "(Ljava/util/Calendar;Z)V", "", "year", "month", "selectedDate", "(Ljava/lang/Integer;ILjava/lang/Integer;Z)V", "getDate", "()Ljava/util/Calendar;", "getMinDate", "setMinDate", "(Ljava/util/Calendar;)V", "dayOfMonth", "(III)V", "getMaxDate", "setMaxDate", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "date", "block", "onDateChanged", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function2;", "previous", "Lcom/afollestad/date/OnDateChanged;", "addOnDateChanged", "(Lkotlin/jvm/functions/Function2;)V", "clearOnDateChanged", "()V", "onAttachedToWindow", "Landroid/os/Parcelable;", "onSaveInstanceState", "()Landroid/os/Parcelable;", "state", "onRestoreInstanceState", "(Landroid/os/Parcelable;)V", "onFinishInflate", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "changed", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "onLayout", "(ZIIII)V", "", "Lcom/afollestad/date/data/MonthItem;", "days", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)V", "Lcom/afollestad/date/controllers/DatePickerController;", "Lcom/afollestad/date/controllers/DatePickerController;", "getController$com_afollestad_date_picker", "()Lcom/afollestad/date/controllers/DatePickerController;", "controller", "Lcom/afollestad/date/controllers/MinMaxController;", "b", "Lcom/afollestad/date/controllers/MinMaxController;", "getMinMaxController$com_afollestad_date_picker", "()Lcom/afollestad/date/controllers/MinMaxController;", "minMaxController", "Lcom/afollestad/date/managers/DatePickerLayoutManager;", "c", "Lcom/afollestad/date/managers/DatePickerLayoutManager;", "layoutManager", "Lcom/afollestad/date/adapters/MonthItemAdapter;", "d", "Lcom/afollestad/date/adapters/MonthItemAdapter;", "monthItemAdapter", "Lcom/afollestad/date/adapters/YearAdapter;", "e", "Lcom/afollestad/date/adapters/YearAdapter;", "yearAdapter", "Lcom/afollestad/date/adapters/MonthAdapter;", "f", "Lcom/afollestad/date/adapters/MonthAdapter;", "monthAdapter", "Lcom/afollestad/date/renderers/MonthItemRenderer;", "g", "Lcom/afollestad/date/renderers/MonthItemRenderer;", "monthItemRenderer", "Companion", "com.afollestad.date-picker"}, k = 1, mv = {1, 4, 0})
public final class DatePicker extends ViewGroup {
    public static final long MONTH_MAX = 11;
    public static final long MONTH_MIN = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final DatePickerController controller;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final MinMaxController minMaxController;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final DatePickerLayoutManager layoutManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final MonthItemAdapter monthItemAdapter;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final YearAdapter yearAdapter;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final MonthAdapter monthAdapter;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final MonthItemRenderer monthItemRenderer;

    /* JADX INFO: renamed from: com.afollestad.date.DatePicker$1, reason: invalid class name */
    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u00072\u0015\u0010\u0004\u001a\u00110\u0000¢\u0006\f\b\u0001\u0012\b\b\u0002\u0012\u0004\b\b(\u00032\u0015\u0010\u0006\u001a\u00110\u0000¢\u0006\f\b\u0001\u0012\b\b\u0002\u0012\u0004\b\b(\u0005¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Ljava/util/Calendar;", "Lkotlin/ParameterName;", "name", "currentMonth", "p1", "selectedDate", "p2", "", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/Calendar;Ljava/util/Calendar;)V"}, k = 3, mv = {1, 4, 0})
    public static final /* synthetic */ class AnonymousClass1 extends FunctionReference implements Function2<Calendar, Calendar, Unit> {
        public AnonymousClass1(DatePickerLayoutManager datePickerLayoutManager) {
            super(2, datePickerLayoutManager);
        }

        public final void a(@NotNull Calendar calendar, @NotNull Calendar calendar2) {
            Intrinsics.checkParameterIsNotNull(calendar, "p1");
            Intrinsics.checkParameterIsNotNull(calendar2, "p2");
            ((DatePickerLayoutManager) ((CallableReference) this).receiver).setHeadersContent(calendar, calendar2);
        }

        public final String getName() {
            return "setHeadersContent";
        }

        public final KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinClass(DatePickerLayoutManager.class);
        }

        public final String getSignature() {
            return "setHeadersContent(Ljava/util/Calendar;Ljava/util/Calendar;)V";
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Calendar) obj, (Calendar) obj2);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.afollestad.date.DatePicker$2, reason: invalid class name */
    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u00062\u001b\u0010\u0005\u001a\u0017\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "Lcom/afollestad/date/data/MonthItem;", "Lkotlin/ParameterName;", "name", "days", "p1", "", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)V"}, k = 3, mv = {1, 4, 0})
    public static final /* synthetic */ class AnonymousClass2 extends FunctionReference implements Function1<List<? extends MonthItem>, Unit> {
        public AnonymousClass2(DatePicker datePicker) {
            super(1, datePicker);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
        public final void a(@NotNull List<? extends MonthItem> list) throws TypeCastException {
            Intrinsics.checkParameterIsNotNull(list, "p1");
            ((DatePicker) ((CallableReference) this).receiver).a(list);
        }

        public final String getName() {
            return "renderMonthItems";
        }

        public final KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinClass(DatePicker.class);
        }

        public final String getSignature() {
            return "renderMonthItems(Ljava/util/List;)V";
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws TypeCastException {
            a((List) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.afollestad.date.DatePicker$3, reason: invalid class name */
    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u0015\u0010\u0004\u001a\u00110\u0000¢\u0006\f\b\u0001\u0012\b\b\u0002\u0012\u0004\b\b(\u0003¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Lkotlin/ParameterName;", "name", "show", "p1", "", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "(Z)V"}, k = 3, mv = {1, 4, 0})
    public static final /* synthetic */ class AnonymousClass3 extends FunctionReference implements Function1<Boolean, Unit> {
        public AnonymousClass3(DatePickerLayoutManager datePickerLayoutManager) {
            super(1, datePickerLayoutManager);
        }

        public final void a(boolean z) {
            ((DatePickerLayoutManager) ((CallableReference) this).receiver).showOrHideGoPrevious(z);
        }

        public final String getName() {
            return "showOrHideGoPrevious";
        }

        public final KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinClass(DatePickerLayoutManager.class);
        }

        public final String getSignature() {
            return "showOrHideGoPrevious(Z)V";
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Boolean) obj).booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.afollestad.date.DatePicker$4, reason: invalid class name */
    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u0015\u0010\u0004\u001a\u00110\u0000¢\u0006\f\b\u0001\u0012\b\b\u0002\u0012\u0004\b\b(\u0003¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Lkotlin/ParameterName;", "name", "show", "p1", "", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "(Z)V"}, k = 3, mv = {1, 4, 0})
    public static final /* synthetic */ class AnonymousClass4 extends FunctionReference implements Function1<Boolean, Unit> {
        public AnonymousClass4(DatePickerLayoutManager datePickerLayoutManager) {
            super(1, datePickerLayoutManager);
        }

        public final void a(boolean z) {
            ((DatePickerLayoutManager) ((CallableReference) this).receiver).showOrHideGoNext(z);
        }

        public final String getName() {
            return "showOrHideGoNext";
        }

        public final KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinClass(DatePickerLayoutManager.class);
        }

        public final String getSignature() {
            return "showOrHideGoNext(Z)V";
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Boolean) obj).booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.afollestad.date.DatePicker$onFinishInflate$1, reason: invalid class name */
    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 15})
    public static final /* synthetic */ class AnonymousClass1 extends FunctionReference implements Function0<Unit> {
        public AnonymousClass1(DatePickerController datePickerController) {
            super(0, datePickerController);
        }

        public final String getName() {
            return "previousMonth";
        }

        public final KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinClass(DatePickerController.class);
        }

        public final String getSignature() {
            return "previousMonth()V";
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m161invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m161invoke() {
            ((DatePickerController) ((CallableReference) this).receiver).previousMonth();
        }
    }

    /* JADX INFO: renamed from: com.afollestad.date.DatePicker$onFinishInflate$2, reason: invalid class name */
    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 15})
    public static final /* synthetic */ class AnonymousClass2 extends FunctionReference implements Function0<Unit> {
        public AnonymousClass2(DatePickerController datePickerController) {
            super(0, datePickerController);
        }

        public final String getName() {
            return "nextMonth";
        }

        public final KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinClass(DatePickerController.class);
        }

        public final String getSignature() {
            return "nextMonth()V";
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m162invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m162invoke() {
            ((DatePickerController) ((CallableReference) this).receiver).nextMonth();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatePicker(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkParameterIsNotNull(context, "context");
        MinMaxController minMaxController = new MinMaxController();
        this.minMaxController = minMaxController;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.DatePicker);
        try {
            DatePickerLayoutManager.Companion companion = DatePickerLayoutManager.INSTANCE;
            Intrinsics.checkExpressionValueIsNotNull(typedArrayObtainStyledAttributes, "ta");
            DatePickerLayoutManager datePickerLayoutManagerInflateInto = companion.inflateInto(context, typedArrayObtainStyledAttributes, this);
            this.layoutManager = datePickerLayoutManagerInflateInto;
            this.controller = new DatePickerController(new VibratorController(context, typedArrayObtainStyledAttributes), minMaxController, new AnonymousClass1(datePickerLayoutManagerInflateInto), new AnonymousClass2(this), new AnonymousClass3(datePickerLayoutManagerInflateInto), new AnonymousClass4(datePickerLayoutManagerInflateInto), new Function0<Unit>() { // from class: com.afollestad.date.DatePicker.5
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m160invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m160invoke() {
                    DatePicker.this.layoutManager.setMode(DatePickerLayoutManager.Mode.CALENDAR);
                }
            }, null, 128, null);
            Typeface typefaceFont = AttrsKt.font(typedArrayObtainStyledAttributes, context, R.styleable.DatePicker_date_picker_medium_font, new Function0<Typeface>() { // from class: com.afollestad.date.DatePicker.6
                @NotNull
                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public final Typeface invoke() {
                    return TypefaceHelper.INSTANCE.create("sans-serif-medium");
                }
            });
            Typeface typefaceFont2 = AttrsKt.font(typedArrayObtainStyledAttributes, context, R.styleable.DatePicker_date_picker_normal_font, new Function0<Typeface>() { // from class: com.afollestad.date.DatePicker.7
                @NotNull
                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public final Typeface invoke() {
                    return TypefaceHelper.INSTANCE.create("sans-serif");
                }
            });
            MonthItemRenderer monthItemRenderer = new MonthItemRenderer(context, typedArrayObtainStyledAttributes, typefaceFont2, minMaxController);
            this.monthItemRenderer = monthItemRenderer;
            typedArrayObtainStyledAttributes.recycle();
            MonthItemAdapter monthItemAdapter = new MonthItemAdapter(monthItemRenderer, new Function1<MonthItem.DayOfMonth, Unit>() { // from class: com.afollestad.date.DatePicker.8
                {
                    super(1);
                }

                public final void a(@NotNull MonthItem.DayOfMonth dayOfMonth) {
                    Intrinsics.checkParameterIsNotNull(dayOfMonth, "it");
                    DatePicker.this.getController().setDayOfMonth(dayOfMonth.getDate());
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((MonthItem.DayOfMonth) obj);
                    return Unit.INSTANCE;
                }
            });
            this.monthItemAdapter = monthItemAdapter;
            YearAdapter yearAdapter = new YearAdapter(typefaceFont2, typefaceFont, datePickerLayoutManagerInflateInto.getSelectionColor(), new Function1<Integer, Unit>() { // from class: com.afollestad.date.DatePicker.9
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke(((Number) obj).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(int i2) {
                    DatePicker.this.getController().setYear(i2);
                }
            });
            this.yearAdapter = yearAdapter;
            MonthAdapter monthAdapter = new MonthAdapter(datePickerLayoutManagerInflateInto.getSelectionColor(), typefaceFont2, typefaceFont, new DateFormatter(), new Function1<Integer, Unit>() { // from class: com.afollestad.date.DatePicker.10
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke(((Number) obj).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(int i2) {
                    DatePicker.this.getController().setMonth(i2);
                }
            });
            this.monthAdapter = monthAdapter;
            datePickerLayoutManagerInflateInto.setAdapters(monthItemAdapter, yearAdapter, monthAdapter);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static /* synthetic */ void setDate$default(DatePicker datePicker, Calendar calendar, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        datePicker.setDate(calendar, z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public final void a(List<? extends MonthItem> days) throws TypeCastException {
        for (Object obj : days) {
            if (((MonthItem) obj) instanceof MonthItem.DayOfMonth) {
                if (obj == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.afollestad.date.data.MonthItem.DayOfMonth");
                }
                MonthItem.DayOfMonth dayOfMonth = (MonthItem.DayOfMonth) obj;
                this.yearAdapter.setSelectedYear(Integer.valueOf(dayOfMonth.getMonth().getYear()));
                Integer selectedPosition = this.yearAdapter.getSelectedPosition();
                if (selectedPosition != null) {
                    this.layoutManager.scrollToYearPosition(selectedPosition.intValue());
                }
                this.monthAdapter.setSelectedMonth(Integer.valueOf(dayOfMonth.getMonth().getMonth()));
                Integer selectedMonth = this.monthAdapter.getSelectedMonth();
                if (selectedMonth != null) {
                    this.layoutManager.scrollToMonthPosition(selectedMonth.intValue());
                }
                this.monthItemAdapter.setItems(days);
                return;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final void addOnDateChanged(@NotNull Function2<? super Calendar, ? super Calendar, Unit> block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        this.controller.addDateChangedListener(block);
    }

    public final void clearOnDateChanged() {
        this.controller.clearDateChangedListeners();
    }

    @NotNull
    /* JADX INFO: renamed from: getController$com_afollestad_date_picker, reason: from getter */
    public final DatePickerController getController() {
        return this.controller;
    }

    @CheckResult
    @Nullable
    public final Calendar getDate() {
        return this.controller.getFullDate();
    }

    @Nullable
    public final Calendar getMaxDate() {
        return this.minMaxController.getMaxDate();
    }

    @Nullable
    public final Calendar getMinDate() {
        return this.minMaxController.getMinDate();
    }

    @NotNull
    /* JADX INFO: renamed from: getMinMaxController$com_afollestad_date_picker, reason: from getter */
    public final MinMaxController getMinMaxController() {
        return this.minMaxController;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.controller.maybeInit();
    }

    @Deprecated(message = "Use addOnDateChanged instead.", replaceWith = @ReplaceWith(expression = "addOnDateChanged(block)", imports = {}))
    public final void onDateChanged(@NotNull final Function1<? super Calendar, Unit> block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        this.controller.addDateChangedListener(new Function2<Calendar, Calendar, Unit>() { // from class: com.afollestad.date.DatePicker.onDateChanged.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public final void a(@NotNull Calendar calendar, @NotNull Calendar calendar2) {
                Intrinsics.checkParameterIsNotNull(calendar, "<anonymous parameter 0>");
                Intrinsics.checkParameterIsNotNull(calendar2, "newDate");
                block.invoke(calendar2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((Calendar) obj, (Calendar) obj2);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.layoutManager.onNavigate(new AnonymousClass1(this.controller), new AnonymousClass2(this.controller));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        this.layoutManager.onLayout(left, top, right);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        DatePickerLayoutManager.Size sizeOnMeasure = this.layoutManager.onMeasure(widthMeasureSpec, heightMeasureSpec);
        setMeasuredDimension(sizeOnMeasure.getWidth(), sizeOnMeasure.getHeight());
    }

    @Override // android.view.View
    public void onRestoreInstanceState(@Nullable Parcelable state) {
        if (!(state instanceof DatePickerSavedState)) {
            super.onRestoreInstanceState(state);
            return;
        }
        DatePickerSavedState datePickerSavedState = (DatePickerSavedState) state;
        super.onRestoreInstanceState(datePickerSavedState.getSuperState());
        Calendar selectedDate = datePickerSavedState.getSelectedDate();
        if (selectedDate != null) {
            this.controller.setFullDate(selectedDate, false);
        }
    }

    @Override // android.view.View
    @Nullable
    public Parcelable onSaveInstanceState() {
        return new DatePickerSavedState(getDate(), super.onSaveInstanceState());
    }

    public final void setDate(@NotNull Calendar calendar, boolean notifyListeners) {
        Intrinsics.checkParameterIsNotNull(calendar, "calendar");
        this.controller.setFullDate(calendar, notifyListeners);
    }

    public final void setMaxDate(@NotNull Calendar calendar) {
        Intrinsics.checkParameterIsNotNull(calendar, "calendar");
        this.minMaxController.setMaxDate(calendar);
    }

    public final void setMinDate(@NotNull Calendar calendar) {
        Intrinsics.checkParameterIsNotNull(calendar, "calendar");
        this.minMaxController.setMinDate(calendar);
    }

    public static /* synthetic */ void setDate$default(DatePicker datePicker, Integer num, int i2, Integer num2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            num = null;
        }
        if ((i3 & 4) != 0) {
            num2 = null;
        }
        if ((i3 & 8) != 0) {
            z = true;
        }
        datePicker.setDate(num, i2, num2, z);
    }

    public final void setDate(@IntRange(from = 1, to = Long.MAX_VALUE) @Nullable Integer year, @IntRange(from = 0, to = MONTH_MAX) int month, @IntRange(from = 1, to = 31) @Nullable Integer selectedDate, boolean notifyListeners) {
        this.controller.setFullDate(year, month, selectedDate, notifyListeners);
    }

    public final void setMaxDate(@IntRange(from = 1, to = Long.MAX_VALUE) int year, @IntRange(from = 0, to = MONTH_MAX) int month, @IntRange(from = 1, to = 31) int dayOfMonth) {
        this.minMaxController.setMaxDate(year, month, dayOfMonth);
    }

    public final void setMinDate(@IntRange(from = 1, to = Long.MAX_VALUE) int year, @IntRange(from = 0, to = MONTH_MAX) int month, @IntRange(from = 1, to = 31) int dayOfMonth) {
        this.minMaxController.setMinDate(year, month, dayOfMonth);
    }
}
