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
import com.afollestad.date.util.Util;
import com.afollestad.date.util.ViewsKt;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: YearAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BD\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0006H\u0000¢\u0006\u0004\b \u0010!J\u0013\u0010#\u001a\u00020\u0006*\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010$J\u0013\u0010%\u001a\u00020\u0006*\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010$R.\u0010,\u001a\u0004\u0018\u00010\u00062\b\u0010&\u001a\u0004\u0018\u00010\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u001f\"\u0004\b*\u0010+R \u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00102R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R/\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u00068"}, d2 = {"Lcom/afollestad/date/adapters/YearAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/afollestad/date/adapters/YearViewHolder;", "Landroid/graphics/Typeface;", "normalFont", "mediumFont", "", "selectionColor", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "year", "", "onSelection", "<init>", "(Landroid/graphics/Typeface;Landroid/graphics/Typeface;ILkotlin/jvm/functions/Function1;)V", "position", "", "getItemId", "(I)J", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/afollestad/date/adapters/YearViewHolder;", "getItemCount", "()I", "holder", "onBindViewHolder", "(Lcom/afollestad/date/adapters/YearViewHolder;I)V", "getSelectedPosition", "()Ljava/lang/Integer;", "onRowClicked$com_afollestad_date_picker", "(I)V", "onRowClicked", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "(I)I", "b", "value", CmcdData.Factory.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/Integer;", "getSelectedYear", "setSelectedYear", "(Ljava/lang/Integer;)V", "selectedYear", "Lkotlin/Pair;", "j", "Lkotlin/Pair;", "yearRange", "k", "Landroid/graphics/Typeface;", CmcdData.Factory.STREAM_TYPE_LIVE, "m", "I", "n", "Lkotlin/jvm/functions/Function1;", "com.afollestad.date-picker"}, k = 1, mv = {1, 4, 0})
public final class YearAdapter extends RecyclerView.Adapter<YearViewHolder> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public Integer selectedYear;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public final Pair<Integer, Integer> yearRange;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public final Typeface normalFont;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Typeface mediumFont;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final int selectionColor;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Function1<Integer, Unit> onSelection;

    /* JADX WARN: Multi-variable type inference failed */
    public YearAdapter(@NotNull Typeface typeface, @NotNull Typeface typeface2, @ColorInt int i2, @NotNull Function1<? super Integer, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(typeface, "normalFont");
        Intrinsics.checkParameterIsNotNull(typeface2, "mediumFont");
        Intrinsics.checkParameterIsNotNull(function1, "onSelection");
        this.normalFont = typeface;
        this.mediumFont = typeface2;
        this.selectionColor = i2;
        this.onSelection = function1;
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(calendar, "Calendar.getInstance()");
        int year = CalendarsKt.getYear(calendar);
        this.yearRange = new Pair<>(Integer.valueOf(year - 100), Integer.valueOf(year + 100));
        setHasStableIds(true);
    }

    public final int a(int i2) {
        return (i2 - ((Number) this.yearRange.getFirst()).intValue()) - 1;
    }

    public final int b(int i2) {
        return i2 + 1 + ((Number) this.yearRange.getFirst()).intValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return ((Number) this.yearRange.getSecond()).intValue() - ((Number) this.yearRange.getFirst()).intValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return b(position);
    }

    @Nullable
    public final Integer getSelectedPosition() {
        Integer num = this.selectedYear;
        if (num != null) {
            return Integer.valueOf(a(num.intValue()));
        }
        return null;
    }

    @Nullable
    public final Integer getSelectedYear() {
        return this.selectedYear;
    }

    public final void onRowClicked$com_afollestad_date_picker(int position) {
        Integer numValueOf = Integer.valueOf(b(position));
        this.onSelection.invoke(Integer.valueOf(numValueOf.intValue()));
        setSelectedYear(numValueOf);
    }

    public final void setSelectedYear(@Nullable Integer num) {
        Integer num2 = this.selectedYear;
        this.selectedYear = num;
        if (num2 != null) {
            notifyItemChanged(a(num2.intValue()));
        }
        if (num != null) {
            notifyItemChanged(a(num.intValue()));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull YearViewHolder holder, int position) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        int iB = b(position);
        Integer num = this.selectedYear;
        boolean z = num != null && iB == num.intValue();
        View view = holder.itemView;
        Intrinsics.checkExpressionValueIsNotNull(view, "holder.itemView");
        Context context = view.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "holder.itemView.context");
        Resources resources = context.getResources();
        holder.getTextView().setText(String.valueOf(iB));
        holder.getTextView().setSelected(z);
        holder.getTextView().setTextSize(0, resources.getDimension(z ? R.dimen.year_month_list_text_size_selected : R.dimen.year_month_list_text_size));
        holder.getTextView().setTypeface(z ? this.mediumFont : this.normalFont);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public YearViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        Context context = parent.getContext();
        YearViewHolder yearViewHolder = new YearViewHolder(ViewsKt.inflate(parent, R.layout.year_list_row), this);
        TextView textView = yearViewHolder.getTextView();
        Util util = Util.INSTANCE;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        textView.setTextColor(util.createTextSelector(context, this.selectionColor, false));
        return yearViewHolder;
    }
}
