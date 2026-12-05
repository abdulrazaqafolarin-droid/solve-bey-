package com.afollestad.date.managers;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CheckResult;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.date.R;
import com.afollestad.date.adapters.MonthAdapter;
import com.afollestad.date.adapters.MonthItemAdapter;
import com.afollestad.date.adapters.YearAdapter;
import com.afollestad.date.controllers.VibratorController;
import com.afollestad.date.data.DateFormatter;
import com.afollestad.date.util.AttrsKt;
import com.afollestad.date.util.ContextsKt;
import com.afollestad.date.util.DebouncerKt;
import com.afollestad.date.util.RecyclerViewsKt;
import com.afollestad.date.util.TypefaceHelper;
import com.afollestad.date.util.Util;
import com.afollestad.date.util.ViewsKt;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DatePickerLayoutManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 x2\u00020\u0001:\u0004xyz{B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\u00152\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\u00020\u00152\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b$\u0010#J\u001d\u0010(\u001a\u00020\u00152\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\u00020\u00152\u0006\u0010*\u001a\u00020\f¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\u00020\u00152\u0006\u0010*\u001a\u00020\f¢\u0006\u0004\b-\u0010,J)\u00101\u001a\u00020\u00152\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00150.2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00150.¢\u0006\u0004\b1\u00102J\u0015\u00105\u001a\u00020\u00152\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0015H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0015H\u0002¢\u0006\u0004\b9\u00108J\u000f\u0010:\u001a\u00020\u0015H\u0002¢\u0006\u0004\b:\u00108R\u0017\u0010>\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b7\u0010;\u001a\u0004\b<\u0010=R\u0014\u0010?\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010B\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010AR\u0014\u0010D\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010AR\u0014\u0010F\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010;R\u0016\u0010J\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010L\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010IR\u0016\u0010P\u001a\u00020M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010R\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010IR\u0016\u0010T\u001a\u00020M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010OR\u0016\u0010X\u001a\u00020U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010\\\u001a\u00020Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010^\u001a\u00020Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010[R\u0016\u0010`\u001a\u00020Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010[R\u0014\u0010b\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010;R\u0014\u0010d\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010;R\u0014\u0010f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010;R\u0014\u0010h\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010;R\u0014\u0010j\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010;R\u0014\u0010n\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0014\u0010q\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u0014\u0010u\u001a\u00020r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010w¨\u0006|"}, d2 = {"Lcom/afollestad/date/managers/DatePickerLayoutManager;", "", "Landroid/content/Context;", "context", "Landroid/content/res/TypedArray;", "typedArray", "Landroid/view/ViewGroup;", "root", "Lcom/afollestad/date/controllers/VibratorController;", "vibrator", "<init>", "(Landroid/content/Context;Landroid/content/res/TypedArray;Landroid/view/ViewGroup;Lcom/afollestad/date/controllers/VibratorController;)V", "", "widthMeasureSpec", "heightMeasureSpec", "Lcom/afollestad/date/managers/DatePickerLayoutManager$Size;", "onMeasure", "(II)Lcom/afollestad/date/managers/DatePickerLayoutManager$Size;", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "", "onLayout", "(III)V", "Lcom/afollestad/date/adapters/MonthItemAdapter;", "monthItemAdapter", "Lcom/afollestad/date/adapters/YearAdapter;", "yearAdapter", "Lcom/afollestad/date/adapters/MonthAdapter;", "monthAdapter", "setAdapters", "(Lcom/afollestad/date/adapters/MonthItemAdapter;Lcom/afollestad/date/adapters/YearAdapter;Lcom/afollestad/date/adapters/MonthAdapter;)V", "", "show", "showOrHideGoPrevious", "(Z)V", "showOrHideGoNext", "Ljava/util/Calendar;", "currentMonth", "selectedDate", "setHeadersContent", "(Ljava/util/Calendar;Ljava/util/Calendar;)V", "pos", "scrollToYearPosition", "(I)V", "scrollToMonthPosition", "Lkotlin/Function0;", "onGoToPrevious", "onGoToNext", "onNavigate", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Lcom/afollestad/date/managers/DatePickerLayoutManager$Mode;", "mode", "setMode", "(Lcom/afollestad/date/managers/DatePickerLayoutManager$Mode;)V", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "()V", "c", "b", "I", "getSelectionColor", "()I", "selectionColor", "headerBackgroundColor", "Landroid/graphics/Typeface;", "Landroid/graphics/Typeface;", "normalFont", "d", "mediumFont", "e", "calendarHorizontalPadding", "Landroid/widget/TextView;", "f", "Landroid/widget/TextView;", "selectedYearView", "g", "selectedDateView", "Landroid/widget/ImageView;", CmcdData.Factory.STREAMING_FORMAT_HLS, "Landroid/widget/ImageView;", "goPreviousMonthView", CmcdData.Factory.OBJECT_TYPE_INIT_SEGMENT, "visibleMonthView", "j", "goNextMonthView", "Landroid/view/View;", "k", "Landroid/view/View;", "listsDividerView", "Landroidx/recyclerview/widget/RecyclerView;", CmcdData.Factory.STREAM_TYPE_LIVE, "Landroidx/recyclerview/widget/RecyclerView;", "daysRecyclerView", "m", "yearsRecyclerView", "n", "monthRecyclerView", "o", "currentMonthTopMargin", TtmlNode.TAG_P, "chevronsTopMargin", "q", "currentMonthHeight", "r", "dividerHeight", CmcdData.Factory.STREAMING_FORMAT_SS, "headersWithFactor", "Lcom/afollestad/date/data/DateFormatter;", "t", "Lcom/afollestad/date/data/DateFormatter;", "dateFormatter", "u", "Lcom/afollestad/date/managers/DatePickerLayoutManager$Size;", "size", "Lcom/afollestad/date/managers/DatePickerLayoutManager$Orientation;", "v", "Lcom/afollestad/date/managers/DatePickerLayoutManager$Orientation;", "orientation", "w", "Lcom/afollestad/date/controllers/VibratorController;", "Companion", "Mode", "Orientation", "Size", "com.afollestad.date-picker"}, k = 1, mv = {1, 4, 0})
public final class DatePickerLayoutManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int selectionColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int headerBackgroundColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Typeface normalFont;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Typeface mediumFont;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int calendarHorizontalPadding;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public TextView selectedYearView;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public TextView selectedDateView;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public ImageView goPreviousMonthView;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public TextView visibleMonthView;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public ImageView goNextMonthView;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public View listsDividerView;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public RecyclerView daysRecyclerView;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public RecyclerView yearsRecyclerView;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public RecyclerView monthRecyclerView;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final int currentMonthTopMargin;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final int chevronsTopMargin;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final int currentMonthHeight;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final int dividerHeight;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final int headersWithFactor;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final DateFormatter dateFormatter;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final Size size;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Orientation orientation;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final VibratorController vibrator;

    /* JADX INFO: compiled from: DatePickerLayoutManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/afollestad/date/managers/DatePickerLayoutManager$Companion;", "", "()V", "DAYS_IN_WEEK", "", "inflateInto", "Lcom/afollestad/date/managers/DatePickerLayoutManager;", "context", "Landroid/content/Context;", "typedArray", "Landroid/content/res/TypedArray;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "com.afollestad.date-picker"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        public Companion() {
        }

        @CheckResult
        @NotNull
        public final DatePickerLayoutManager inflateInto(@NotNull Context context, @NotNull TypedArray typedArray, @NotNull ViewGroup container) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(typedArray, "typedArray");
            Intrinsics.checkParameterIsNotNull(container, TtmlNode.RUBY_CONTAINER);
            View.inflate(context, R.layout.date_picker, container);
            return new DatePickerLayoutManager(context, typedArray, container, new VibratorController(context, typedArray));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: DatePickerLayoutManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/afollestad/date/managers/DatePickerLayoutManager$Mode;", "", "(Ljava/lang/String;I)V", "CALENDAR", "MONTH_LIST", "YEAR_LIST", "com.afollestad.date-picker"}, k = 1, mv = {1, 1, 15})
    public enum Mode {
        CALENDAR,
        MONTH_LIST,
        YEAR_LIST
    }

    /* JADX INFO: compiled from: DatePickerLayoutManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u0000 \u00052\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0006"}, d2 = {"Lcom/afollestad/date/managers/DatePickerLayoutManager$Orientation;", "", "(Ljava/lang/String;I)V", "PORTRAIT", "LANDSCAPE", "Companion", "com.afollestad.date-picker"}, k = 1, mv = {1, 1, 15})
    public enum Orientation {
        PORTRAIT,
        LANDSCAPE;


        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: DatePickerLayoutManager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/afollestad/date/managers/DatePickerLayoutManager$Orientation$Companion;", "", "()V", "get", "Lcom/afollestad/date/managers/DatePickerLayoutManager$Orientation;", "context", "Landroid/content/Context;", "com.afollestad.date-picker"}, k = 1, mv = {1, 1, 15})
        public static final class Companion {
            public Companion() {
            }

            @NotNull
            public final Orientation get(@NotNull Context context) {
                Intrinsics.checkParameterIsNotNull(context, "context");
                Resources resources = context.getResources();
                Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
                return resources.getConfiguration().orientation == 1 ? Orientation.PORTRAIT : Orientation.LANDSCAPE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }
    }

    /* JADX INFO: compiled from: DatePickerLayoutManager.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\bJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\b\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\b\"\u0004\b\u001b\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/afollestad/date/managers/DatePickerLayoutManager$Size;", "", "", "width", "height", "<init>", "(II)V", "component1", "()I", "component2", "copy", "(II)Lcom/afollestad/date/managers/DatePickerLayoutManager$Size;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "I", "getWidth", "setWidth", "(I)V", "b", "getHeight", "setHeight", "com.afollestad.date-picker"}, k = 1, mv = {1, 4, 0})
    public static final /* data */ class Size {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public int width;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public int height;

        public Size(int i2, int i3) {
            this.width = i2;
            this.height = i3;
        }

        public static /* synthetic */ Size copy$default(Size size, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i2 = size.width;
            }
            if ((i4 & 2) != 0) {
                i3 = size.height;
            }
            return size.copy(i2, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        @NotNull
        public final Size copy(int width, int height) {
            return new Size(width, height);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Size)) {
                return false;
            }
            Size size = (Size) other;
            return this.width == size.width && this.height == size.height;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getWidth() {
            return this.width;
        }

        public int hashCode() {
            return (this.width * 31) + this.height;
        }

        public final void setHeight(int i2) {
            this.height = i2;
        }

        public final void setWidth(int i2) {
            this.width = i2;
        }

        @NotNull
        public String toString() {
            return "Size(width=" + this.width + ", height=" + this.height + ")";
        }
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 15})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Mode.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[Mode.CALENDAR.ordinal()] = 1;
            iArr[Mode.MONTH_LIST.ordinal()] = 2;
            iArr[Mode.YEAR_LIST.ordinal()] = 3;
        }
    }

    public DatePickerLayoutManager(@NotNull final Context context, @NotNull TypedArray typedArray, @NotNull ViewGroup viewGroup, @NotNull VibratorController vibratorController) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(typedArray, "typedArray");
        Intrinsics.checkParameterIsNotNull(viewGroup, "root");
        Intrinsics.checkParameterIsNotNull(vibratorController, "vibrator");
        this.vibrator = vibratorController;
        this.selectionColor = AttrsKt.color(typedArray, R.styleable.DatePicker_date_picker_selection_color, new Function0<Integer>() { // from class: com.afollestad.date.managers.DatePickerLayoutManager$selectionColor$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final int d() {
                return ContextsKt.resolveColor$default(context, R.attr.colorAccent, null, 2, null);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                return Integer.valueOf(d());
            }
        });
        this.headerBackgroundColor = AttrsKt.color(typedArray, R.styleable.DatePicker_date_picker_header_background_color, new Function0<Integer>() { // from class: com.afollestad.date.managers.DatePickerLayoutManager$headerBackgroundColor$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final int d() {
                return ContextsKt.resolveColor$default(context, R.attr.colorAccent, null, 2, null);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                return Integer.valueOf(d());
            }
        });
        this.normalFont = AttrsKt.font(typedArray, context, R.styleable.DatePicker_date_picker_normal_font, new Function0<Typeface>() { // from class: com.afollestad.date.managers.DatePickerLayoutManager$normalFont$1
            @NotNull
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final Typeface invoke() {
                return TypefaceHelper.INSTANCE.create("sans-serif");
            }
        });
        this.mediumFont = AttrsKt.font(typedArray, context, R.styleable.DatePicker_date_picker_medium_font, new Function0<Typeface>() { // from class: com.afollestad.date.managers.DatePickerLayoutManager$mediumFont$1
            @NotNull
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final Typeface invoke() {
                return TypefaceHelper.INSTANCE.create("sans-serif-medium");
            }
        });
        this.calendarHorizontalPadding = typedArray.getDimensionPixelSize(R.styleable.DatePicker_date_picker_calendar_horizontal_padding, 0);
        View viewFindViewById = viewGroup.findViewById(R.id.current_year);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "root.findViewById(R.id.current_year)");
        this.selectedYearView = (TextView) viewFindViewById;
        View viewFindViewById2 = viewGroup.findViewById(R.id.current_date);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById2, "root.findViewById(R.id.current_date)");
        this.selectedDateView = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewGroup.findViewById(R.id.left_chevron);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById3, "root.findViewById(R.id.left_chevron)");
        this.goPreviousMonthView = (ImageView) viewFindViewById3;
        View viewFindViewById4 = viewGroup.findViewById(R.id.current_month);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById4, "root.findViewById(R.id.current_month)");
        this.visibleMonthView = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewGroup.findViewById(R.id.right_chevron);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById5, "root.findViewById(R.id.right_chevron)");
        this.goNextMonthView = (ImageView) viewFindViewById5;
        View viewFindViewById6 = viewGroup.findViewById(R.id.year_month_list_divider);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById6, "root.findViewById(R.id.year_month_list_divider)");
        this.listsDividerView = viewFindViewById6;
        View viewFindViewById7 = viewGroup.findViewById(R.id.day_list);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById7, "root.findViewById(R.id.day_list)");
        this.daysRecyclerView = (RecyclerView) viewFindViewById7;
        View viewFindViewById8 = viewGroup.findViewById(R.id.year_list);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById8, "root.findViewById(R.id.year_list)");
        this.yearsRecyclerView = (RecyclerView) viewFindViewById8;
        View viewFindViewById9 = viewGroup.findViewById(R.id.month_list);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById9, "root.findViewById(R.id.month_list)");
        this.monthRecyclerView = (RecyclerView) viewFindViewById9;
        this.currentMonthTopMargin = context.getResources().getDimensionPixelSize(R.dimen.current_month_top_margin);
        this.chevronsTopMargin = context.getResources().getDimensionPixelSize(R.dimen.chevrons_top_margin);
        this.currentMonthHeight = context.getResources().getDimensionPixelSize(R.dimen.current_month_header_height);
        this.dividerHeight = context.getResources().getDimensionPixelSize(R.dimen.divider_height);
        this.headersWithFactor = context.getResources().getInteger(R.integer.headers_width_factor);
        this.dateFormatter = new DateFormatter();
        this.size = new Size(0, 0);
        this.orientation = Orientation.INSTANCE.get(context);
        a();
        c();
        b();
    }

    public final void a() {
        TextView textView = this.selectedYearView;
        textView.setBackground(new ColorDrawable(this.headerBackgroundColor));
        textView.setTypeface(this.normalFont);
        DebouncerKt.onClickDebounced(textView, new Function1<TextView, Unit>() { // from class: com.afollestad.date.managers.DatePickerLayoutManager$setupHeaderViews$$inlined$apply$lambda$1
            {
                super(1);
            }

            public final void a(@NotNull TextView textView2) {
                Intrinsics.checkParameterIsNotNull(textView2, "it");
                this.this$0.setMode(DatePickerLayoutManager.Mode.YEAR_LIST);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((TextView) obj);
                return Unit.INSTANCE;
            }
        });
        TextView textView2 = this.selectedDateView;
        textView2.setSelected(true);
        textView2.setBackground(new ColorDrawable(this.headerBackgroundColor));
        textView2.setTypeface(this.mediumFont);
        DebouncerKt.onClickDebounced(textView2, new Function1<TextView, Unit>() { // from class: com.afollestad.date.managers.DatePickerLayoutManager$setupHeaderViews$$inlined$apply$lambda$2
            {
                super(1);
            }

            public final void a(@NotNull TextView textView3) {
                Intrinsics.checkParameterIsNotNull(textView3, "it");
                this.this$0.setMode(DatePickerLayoutManager.Mode.CALENDAR);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((TextView) obj);
                return Unit.INSTANCE;
            }
        });
    }

    public final void b() {
        RecyclerView recyclerView = this.daysRecyclerView;
        recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), recyclerView.getResources().getInteger(R.integer.day_grid_span)));
        RecyclerViewsKt.attachTopDivider(recyclerView, this.listsDividerView);
        int i2 = this.calendarHorizontalPadding;
        ViewsKt.updatePadding$default(recyclerView, i2, 0, i2, 0, 10, null);
        RecyclerView recyclerView2 = this.yearsRecyclerView;
        recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext()));
        recyclerView2.addItemDecoration(new DividerItemDecoration(recyclerView2.getContext(), 1));
        RecyclerViewsKt.attachTopDivider(recyclerView2, this.listsDividerView);
        RecyclerView recyclerView3 = this.monthRecyclerView;
        recyclerView3.setLayoutManager(new LinearLayoutManager(recyclerView3.getContext()));
        recyclerView3.addItemDecoration(new DividerItemDecoration(recyclerView3.getContext(), 1));
        RecyclerViewsKt.attachTopDivider(recyclerView3, this.listsDividerView);
    }

    public final void c() {
        ImageView imageView = this.goPreviousMonthView;
        Util util = Util.INSTANCE;
        imageView.setBackground(util.createCircularSelector(this.selectionColor));
        TextView textView = this.visibleMonthView;
        textView.setTypeface(this.mediumFont);
        DebouncerKt.onClickDebounced(textView, new Function1<TextView, Unit>() { // from class: com.afollestad.date.managers.DatePickerLayoutManager$setupNavigationViews$$inlined$apply$lambda$1
            {
                super(1);
            }

            public final void a(@NotNull TextView textView2) {
                Intrinsics.checkParameterIsNotNull(textView2, "it");
                this.this$0.setMode(DatePickerLayoutManager.Mode.MONTH_LIST);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((TextView) obj);
                return Unit.INSTANCE;
            }
        });
        this.goNextMonthView.setBackground(util.createCircularSelector(this.selectionColor));
    }

    public final int getSelectionColor() {
        return this.selectionColor;
    }

    public final void onLayout(int left, int top, int right) {
        ViewsKt.placeAt$default(this.selectedYearView, top, 0, 0, 0, 14, null);
        ViewsKt.placeAt$default(this.selectedDateView, this.selectedYearView.getBottom(), 0, 0, 0, 14, null);
        Orientation orientation = this.orientation;
        Orientation orientation2 = Orientation.PORTRAIT;
        int right2 = orientation == orientation2 ? left : this.selectedDateView.getRight();
        TextView textView = this.visibleMonthView;
        ViewsKt.placeAt$default(textView, this.orientation == orientation2 ? this.selectedDateView.getBottom() + this.currentMonthTopMargin : this.currentMonthTopMargin, (right - ((right - right2) / 2)) - (textView.getMeasuredWidth() / 2), 0, 0, 12, null);
        ViewsKt.placeAt$default(this.listsDividerView, this.visibleMonthView.getBottom(), right2, 0, 0, 12, null);
        ViewsKt.placeAt$default(this.daysRecyclerView, this.listsDividerView.getBottom(), right2 + this.calendarHorizontalPadding, 0, 0, 12, null);
        int bottom = ((this.visibleMonthView.getBottom() - (this.visibleMonthView.getMeasuredHeight() / 2)) - (this.goPreviousMonthView.getMeasuredHeight() / 2)) + this.chevronsTopMargin;
        ViewsKt.placeAt$default(this.goPreviousMonthView, bottom, this.daysRecyclerView.getLeft() + this.calendarHorizontalPadding, 0, 0, 12, null);
        ViewsKt.placeAt$default(this.goNextMonthView, bottom, (this.daysRecyclerView.getRight() - this.goNextMonthView.getMeasuredWidth()) - this.calendarHorizontalPadding, 0, 0, 12, null);
        this.yearsRecyclerView.layout(this.daysRecyclerView.getLeft(), this.daysRecyclerView.getTop(), this.daysRecyclerView.getRight(), this.daysRecyclerView.getBottom());
        this.monthRecyclerView.layout(this.daysRecyclerView.getLeft(), this.daysRecyclerView.getTop(), this.daysRecyclerView.getRight(), this.daysRecyclerView.getBottom());
    }

    @CheckResult
    @NotNull
    public final Size onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int measuredHeight;
        int measuredHeight2;
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        int i2 = size / this.headersWithFactor;
        this.selectedYearView.measure(View.MeasureSpec.makeMeasureSpec(i2, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        this.selectedDateView.measure(View.MeasureSpec.makeMeasureSpec(i2, 1073741824), (size2 <= 0 || this.orientation == Orientation.PORTRAIT) ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(size2 - this.selectedYearView.getMeasuredHeight(), 1073741824));
        Orientation orientation = this.orientation;
        Orientation orientation2 = Orientation.PORTRAIT;
        int i3 = orientation == orientation2 ? size : size - i2;
        this.visibleMonthView.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.currentMonthHeight, 1073741824));
        this.listsDividerView.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(this.dividerHeight, 1073741824));
        if (this.orientation == orientation2) {
            measuredHeight = this.selectedYearView.getMeasuredHeight() + this.selectedDateView.getMeasuredHeight() + this.visibleMonthView.getMeasuredHeight();
            measuredHeight2 = this.listsDividerView.getMeasuredHeight();
        } else {
            measuredHeight = this.visibleMonthView.getMeasuredHeight();
            measuredHeight2 = this.listsDividerView.getMeasuredHeight();
        }
        int i4 = measuredHeight + measuredHeight2;
        int i5 = i3 - (this.calendarHorizontalPadding * 2);
        this.daysRecyclerView.measure(View.MeasureSpec.makeMeasureSpec(i5, 1073741824), size2 > 0 ? View.MeasureSpec.makeMeasureSpec(size2 - i4, Integer.MIN_VALUE) : View.MeasureSpec.makeMeasureSpec(0, 0));
        int i6 = i5 / 7;
        this.goPreviousMonthView.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(i6, 1073741824));
        this.goNextMonthView.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(i6, 1073741824));
        this.yearsRecyclerView.measure(View.MeasureSpec.makeMeasureSpec(this.daysRecyclerView.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(this.daysRecyclerView.getMeasuredHeight(), 1073741824));
        this.monthRecyclerView.measure(View.MeasureSpec.makeMeasureSpec(this.daysRecyclerView.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(this.daysRecyclerView.getMeasuredHeight(), 1073741824));
        Size size3 = this.size;
        size3.setWidth(size);
        size3.setHeight(i4 + this.daysRecyclerView.getMeasuredHeight() + this.chevronsTopMargin + this.currentMonthTopMargin);
        return size3;
    }

    public final void onNavigate(@NotNull final Function0<Unit> onGoToPrevious, @NotNull final Function0<Unit> onGoToNext) {
        Intrinsics.checkParameterIsNotNull(onGoToPrevious, "onGoToPrevious");
        Intrinsics.checkParameterIsNotNull(onGoToNext, "onGoToNext");
        DebouncerKt.onClickDebounced(this.goPreviousMonthView, new Function1<ImageView, Unit>() { // from class: com.afollestad.date.managers.DatePickerLayoutManager.onNavigate.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void a(@NotNull ImageView imageView) {
                Intrinsics.checkParameterIsNotNull(imageView, "it");
                onGoToPrevious.invoke();
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((ImageView) obj);
                return Unit.INSTANCE;
            }
        });
        DebouncerKt.onClickDebounced(this.goNextMonthView, new Function1<ImageView, Unit>() { // from class: com.afollestad.date.managers.DatePickerLayoutManager.onNavigate.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void a(@NotNull ImageView imageView) {
                Intrinsics.checkParameterIsNotNull(imageView, "it");
                onGoToNext.invoke();
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((ImageView) obj);
                return Unit.INSTANCE;
            }
        });
    }

    public final void scrollToMonthPosition(int pos) {
        this.monthRecyclerView.scrollToPosition(pos - 2);
    }

    public final void scrollToYearPosition(int pos) {
        this.yearsRecyclerView.scrollToPosition(pos - 2);
    }

    public final void setAdapters(@NotNull MonthItemAdapter monthItemAdapter, @NotNull YearAdapter yearAdapter, @NotNull MonthAdapter monthAdapter) {
        Intrinsics.checkParameterIsNotNull(monthItemAdapter, "monthItemAdapter");
        Intrinsics.checkParameterIsNotNull(yearAdapter, "yearAdapter");
        Intrinsics.checkParameterIsNotNull(monthAdapter, "monthAdapter");
        this.daysRecyclerView.setAdapter(monthItemAdapter);
        this.yearsRecyclerView.setAdapter(yearAdapter);
        this.monthRecyclerView.setAdapter(monthAdapter);
    }

    public final void setHeadersContent(@NotNull Calendar currentMonth, @NotNull Calendar selectedDate) {
        Intrinsics.checkParameterIsNotNull(currentMonth, "currentMonth");
        Intrinsics.checkParameterIsNotNull(selectedDate, "selectedDate");
        this.visibleMonthView.setText(this.dateFormatter.monthAndYear(currentMonth));
        this.selectedYearView.setText(this.dateFormatter.year(selectedDate));
        this.selectedDateView.setText(this.dateFormatter.date(selectedDate));
    }

    public final void setMode(@NotNull Mode mode) {
        Intrinsics.checkParameterIsNotNull(mode, "mode");
        RecyclerView recyclerView = this.daysRecyclerView;
        Mode mode2 = Mode.CALENDAR;
        ViewsKt.showOrConceal(recyclerView, mode == mode2);
        RecyclerView recyclerView2 = this.yearsRecyclerView;
        Mode mode3 = Mode.YEAR_LIST;
        ViewsKt.showOrConceal(recyclerView2, mode == mode3);
        ViewsKt.showOrConceal(this.monthRecyclerView, mode == Mode.MONTH_LIST);
        int i2 = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
        if (i2 == 1) {
            RecyclerViewsKt.invalidateTopDividerNow(this.daysRecyclerView, this.listsDividerView);
        } else if (i2 == 2) {
            RecyclerViewsKt.invalidateTopDividerNow(this.monthRecyclerView, this.listsDividerView);
        } else if (i2 == 3) {
            RecyclerViewsKt.invalidateTopDividerNow(this.yearsRecyclerView, this.listsDividerView);
        }
        TextView textView = this.selectedYearView;
        textView.setSelected(mode == mode3);
        textView.setTypeface(mode == mode3 ? this.mediumFont : this.normalFont);
        TextView textView2 = this.selectedDateView;
        textView2.setSelected(mode == mode2);
        textView2.setTypeface(mode == mode2 ? this.mediumFont : this.normalFont);
        this.vibrator.vibrateForSelection();
    }

    public final void showOrHideGoNext(boolean show) {
        ViewsKt.showOrConceal(this.goNextMonthView, show);
    }

    public final void showOrHideGoPrevious(boolean show) {
        ViewsKt.showOrConceal(this.goPreviousMonthView, show);
    }
}
