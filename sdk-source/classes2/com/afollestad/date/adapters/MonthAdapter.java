package com.afollestad.date.adapters;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.date.CalendarsKt;
import com.afollestad.date.R;
import com.afollestad.date.data.DateFormatter;
import com.afollestad.date.util.Util;
import com.afollestad.date.util.ViewsKt;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MonthAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BL\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0003H\u0000¢\u0006\u0004\b \u0010!J\u0013\u0010$\u001a\u00020#*\u00020\u0003H\u0002¢\u0006\u0004\b$\u0010%R.\u0010-\u001a\u0004\u0018\u00010\u00032\b\u0010&\u001a\u0004\u0018\u00010\u00038\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u00102\u001a\n /*\u0004\u0018\u00010.0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00106R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R/\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006<"}, d2 = {"Lcom/afollestad/date/adapters/MonthAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/afollestad/date/adapters/MonthViewHolder;", "", "selectionColor", "Landroid/graphics/Typeface;", "normalFont", "mediumFont", "Lcom/afollestad/date/data/DateFormatter;", "dateFormatter", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "month", "", "onSelection", "<init>", "(ILandroid/graphics/Typeface;Landroid/graphics/Typeface;Lcom/afollestad/date/data/DateFormatter;Lkotlin/jvm/functions/Function1;)V", "position", "", "getItemId", "(I)J", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/afollestad/date/adapters/MonthViewHolder;", "getItemCount", "()I", "holder", "onBindViewHolder", "(Lcom/afollestad/date/adapters/MonthViewHolder;I)V", "onRowClicked$com_afollestad_date_picker", "(I)V", "onRowClicked", "", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "(I)Ljava/lang/String;", "value", CmcdData.Factory.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/Integer;", "getSelectedMonth", "()Ljava/lang/Integer;", "setSelectedMonth", "(Ljava/lang/Integer;)V", "selectedMonth", "Ljava/util/Calendar;", "kotlin.jvm.PlatformType", "j", "Ljava/util/Calendar;", "calendar", "k", "I", CmcdData.Factory.STREAM_TYPE_LIVE, "Landroid/graphics/Typeface;", "m", "n", "Lcom/afollestad/date/data/DateFormatter;", "o", "Lkotlin/jvm/functions/Function1;", "com.afollestad.date-picker"}, k = 1, mv = {1, 4, 0})
public final class MonthAdapter extends RecyclerView.Adapter<MonthViewHolder> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public Integer selectedMonth;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public final Calendar calendar;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public final int selectionColor;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Typeface normalFont;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Typeface mediumFont;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final DateFormatter dateFormatter;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Function1<Integer, Unit> onSelection;

    /* JADX WARN: Multi-variable type inference failed */
    public MonthAdapter(@ColorInt int i2, @NotNull Typeface typeface, @NotNull Typeface typeface2, @NotNull DateFormatter dateFormatter, @NotNull Function1<? super Integer, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(typeface, "normalFont");
        Intrinsics.checkParameterIsNotNull(typeface2, "mediumFont");
        Intrinsics.checkParameterIsNotNull(dateFormatter, "dateFormatter");
        Intrinsics.checkParameterIsNotNull(function1, "onSelection");
        this.selectionColor = i2;
        this.normalFont = typeface;
        this.mediumFont = typeface2;
        this.dateFormatter = dateFormatter;
        this.onSelection = function1;
        this.calendar = Calendar.getInstance();
        setHasStableIds(true);
    }

    public final String a(int i2) {
        Calendar calendar = this.calendar;
        Intrinsics.checkExpressionValueIsNotNull(calendar, "calendar");
        CalendarsKt.setMonth(calendar, i2);
        DateFormatter dateFormatter = this.dateFormatter;
        Calendar calendar2 = this.calendar;
        Intrinsics.checkExpressionValueIsNotNull(calendar2, "calendar");
        return dateFormatter.month(calendar2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.calendar.getActualMaximum(2) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Nullable
    public final Integer getSelectedMonth() {
        return this.selectedMonth;
    }

    public final void onRowClicked$com_afollestad_date_picker(int position) {
        Integer numValueOf = Integer.valueOf(position);
        this.onSelection.invoke(Integer.valueOf(numValueOf.intValue()));
        setSelectedMonth(numValueOf);
    }

    public final void setSelectedMonth(@Nullable Integer num) {
        Integer num2 = this.selectedMonth;
        this.selectedMonth = num;
        if (num2 != null) {
            notifyItemChanged(num2.intValue());
        }
        if (num != null) {
            notifyItemChanged(num.intValue());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull MonthViewHolder holder, int position) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Integer num = this.selectedMonth;
        boolean z = num != null && position == num.intValue();
        View view = holder.itemView;
        Intrinsics.checkExpressionValueIsNotNull(view, "holder.itemView");
        Context context = view.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "holder.itemView.context");
        Resources resources = context.getResources();
        holder.getTextView().setText(a(position));
        holder.getTextView().setSelected(z);
        holder.getTextView().setTextSize(0, resources.getDimension(z ? R.dimen.year_month_list_text_size_selected : R.dimen.year_month_list_text_size));
        holder.getTextView().setTypeface(z ? this.mediumFont : this.normalFont);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public MonthViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        Context context = parent.getContext();
        MonthViewHolder monthViewHolder = new MonthViewHolder(ViewsKt.inflate(parent, R.layout.year_list_row), this);
        TextView textView = monthViewHolder.getTextView();
        Util util = Util.INSTANCE;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        textView.setTextColor(util.createTextSelector(context, this.selectionColor, false));
        return monthViewHolder;
    }
}
