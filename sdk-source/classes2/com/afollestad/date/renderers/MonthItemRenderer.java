package com.afollestad.date.renderers;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.afollestad.date.R;
import com.afollestad.date.controllers.MinMaxController;
import com.afollestad.date.data.DayOfWeek;
import com.afollestad.date.data.MonthItem;
import com.afollestad.date.data.snapshot.DateSnapshot;
import com.afollestad.date.util.AttrsKt;
import com.afollestad.date.util.ColorsKt;
import com.afollestad.date.util.ContextsKt;
import com.afollestad.date.util.DebouncerKt;
import com.afollestad.date.util.Util;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MonthItemRenderer.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\f\b\u0000\u0018\u0000 +2\u00020\u0001:\u0001+B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ9\u0010\u0016\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ;\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010!\u001a\u00020 *\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010#R\u0014\u0010%\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/afollestad/date/renderers/MonthItemRenderer;", "", "Landroid/content/Context;", "context", "Landroid/content/res/TypedArray;", "typedArray", "Landroid/graphics/Typeface;", "normalFont", "Lcom/afollestad/date/controllers/MinMaxController;", "minMaxController", "<init>", "(Landroid/content/Context;Landroid/content/res/TypedArray;Landroid/graphics/Typeface;Lcom/afollestad/date/controllers/MinMaxController;)V", "Lcom/afollestad/date/data/MonthItem;", "item", "Landroid/view/View;", "rootView", "Landroid/widget/TextView;", "textView", "Lkotlin/Function1;", "Lcom/afollestad/date/data/MonthItem$DayOfMonth;", "", "onSelection", "render", "(Lcom/afollestad/date/data/MonthItem;Landroid/view/View;Landroid/widget/TextView;Lkotlin/jvm/functions/Function1;)V", "Lcom/afollestad/date/data/DayOfWeek;", "dayOfWeek", "c", "(Lcom/afollestad/date/data/DayOfWeek;Landroid/widget/TextView;)V", "dayOfMonth", "b", "(Lcom/afollestad/date/data/MonthItem$DayOfMonth;Landroid/view/View;Landroid/widget/TextView;Lkotlin/jvm/functions/Function1;)V", "", "", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "(I)Ljava/lang/String;", "I", "selectionColor", "disabledBackgroundColor", "Landroid/content/Context;", "d", "Landroid/graphics/Typeface;", "e", "Lcom/afollestad/date/controllers/MinMaxController;", "Companion", "com.afollestad.date-picker"}, k = 1, mv = {1, 4, 0})
public final class MonthItemRenderer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @Deprecated
    public static final Companion INSTANCE = new Companion(null);
    public static final float DEFAULT_DISABLED_BACKGROUND_OPACITY = 0.3f;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int selectionColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int disabledBackgroundColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Typeface normalFont;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final MinMaxController minMaxController;

    /* JADX INFO: compiled from: MonthItemRenderer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/afollestad/date/renderers/MonthItemRenderer$Companion;", "", "()V", "DEFAULT_DISABLED_BACKGROUND_OPACITY", "", "com.afollestad.date-picker"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public MonthItemRenderer(@NotNull Context context, @NotNull TypedArray typedArray, @NotNull Typeface typeface, @NotNull MinMaxController minMaxController) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(typedArray, "typedArray");
        Intrinsics.checkParameterIsNotNull(typeface, "normalFont");
        Intrinsics.checkParameterIsNotNull(minMaxController, "minMaxController");
        this.context = context;
        this.normalFont = typeface;
        this.minMaxController = minMaxController;
        this.selectionColor = AttrsKt.color(typedArray, R.styleable.DatePicker_date_picker_selection_color, new Function0<Integer>() { // from class: com.afollestad.date.renderers.MonthItemRenderer$selectionColor$1
            {
                super(0);
            }

            public final int d() {
                return ContextsKt.resolveColor$default(this.this$0.context, R.attr.colorAccent, null, 2, null);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                return Integer.valueOf(d());
            }
        });
        this.disabledBackgroundColor = AttrsKt.color(typedArray, R.styleable.DatePicker_date_picker_disabled_background_color, new Function0<Integer>() { // from class: com.afollestad.date.renderers.MonthItemRenderer$disabledBackgroundColor$1
            {
                super(0);
            }

            public final int d() {
                int iResolveColor$default = ContextsKt.resolveColor$default(this.this$0.context, android.R.attr.textColorSecondary, null, 2, null);
                MonthItemRenderer.Companion unused = MonthItemRenderer.INSTANCE;
                return ColorsKt.withAlpha(iResolveColor$default, 0.3f);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                return Integer.valueOf(d());
            }
        });
    }

    public final String a(int i2) {
        return i2 < 1 ? "" : String.valueOf(i2);
    }

    public final void b(final MonthItem.DayOfMonth dayOfMonth, View rootView, TextView textView, final Function1<? super MonthItem.DayOfMonth, Unit> onSelection) {
        rootView.setBackground(null);
        Util util = Util.INSTANCE;
        Context context = textView.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        textView.setTextColor(Util.createTextSelector$default(util, context, this.selectionColor, false, 4, null));
        textView.setText(a(dayOfMonth.getDate()));
        textView.setTypeface(this.normalFont);
        textView.setGravity(17);
        textView.setBackground(null);
        textView.setOnClickListener(null);
        if (dayOfMonth.getDate() == -1) {
            rootView.setEnabled(false);
            textView.setSelected(false);
            return;
        }
        DateSnapshot dateSnapshot = new DateSnapshot(dayOfMonth.getMonth().getMonth(), dayOfMonth.getDate(), dayOfMonth.getMonth().getYear());
        textView.setSelected(dayOfMonth.isSelected());
        if (this.minMaxController.isOutOfMinRange(dateSnapshot)) {
            int outOfMinRangeBackgroundRes = this.minMaxController.getOutOfMinRangeBackgroundRes(dateSnapshot);
            Context context2 = rootView.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context2, "context");
            rootView.setBackground(util.coloredDrawable(context2, outOfMinRangeBackgroundRes, this.disabledBackgroundColor));
            rootView.setEnabled(false);
            return;
        }
        if (!this.minMaxController.isOutOfMaxRange(dateSnapshot)) {
            rootView.setEnabled(textView.getText().toString().length() > 0);
            textView.setBackground(util.createCircularSelector(this.selectionColor));
            DebouncerKt.onClickDebounced(textView, new Function1<TextView, Unit>() { // from class: com.afollestad.date.renderers.MonthItemRenderer$renderDayOfMonth$$inlined$apply$lambda$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final void a(@NotNull TextView textView2) {
                    Intrinsics.checkParameterIsNotNull(textView2, "it");
                    onSelection.invoke(dayOfMonth);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((TextView) obj);
                    return Unit.INSTANCE;
                }
            });
        } else {
            int outOfMaxRangeBackgroundRes = this.minMaxController.getOutOfMaxRangeBackgroundRes(dateSnapshot);
            Context context3 = rootView.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context3, "context");
            rootView.setBackground(util.coloredDrawable(context3, outOfMaxRangeBackgroundRes, this.disabledBackgroundColor));
            rootView.setEnabled(false);
        }
    }

    public final void c(DayOfWeek dayOfWeek, TextView textView) {
        Context context = textView.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        textView.setTextColor(ContextsKt.resolveColor$default(context, android.R.attr.textColorSecondary, null, 2, null));
        textView.setText(String.valueOf(StringsKt.first(dayOfWeek.name())));
        textView.setTypeface(this.normalFont);
    }

    public final void render(@NotNull MonthItem item, @NotNull View rootView, @NotNull TextView textView, @NotNull Function1<? super MonthItem.DayOfMonth, Unit> onSelection) {
        Intrinsics.checkParameterIsNotNull(item, "item");
        Intrinsics.checkParameterIsNotNull(rootView, "rootView");
        Intrinsics.checkParameterIsNotNull(textView, "textView");
        Intrinsics.checkParameterIsNotNull(onSelection, "onSelection");
        if (item instanceof MonthItem.WeekHeader) {
            c(((MonthItem.WeekHeader) item).getDayOfWeek(), textView);
        } else if (item instanceof MonthItem.DayOfMonth) {
            b((MonthItem.DayOfMonth) item, rootView, textView, onSelection);
        }
    }
}
