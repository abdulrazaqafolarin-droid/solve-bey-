package com.afollestad.date.adapters;

import android.view.View;
import android.view.ViewGroup;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.date.R;
import com.afollestad.date.data.DayOfMonthKt;
import com.afollestad.date.data.MonthItem;
import com.afollestad.date.renderers.MonthItemRenderer;
import com.afollestad.date.util.ViewsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MonthItemAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B2\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR:\u0010(\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R/\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/afollestad/date/adapters/MonthItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/afollestad/date/adapters/MonthItemViewHolder;", "Lcom/afollestad/date/renderers/MonthItemRenderer;", "itemRenderer", "Lkotlin/Function1;", "Lcom/afollestad/date/data/MonthItem$DayOfMonth;", "Lkotlin/ParameterName;", "name", "day", "", "onSelection", "<init>", "(Lcom/afollestad/date/renderers/MonthItemRenderer;Lkotlin/jvm/functions/Function1;)V", "", "position", "", "getItemId", "(I)J", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/afollestad/date/adapters/MonthItemViewHolder;", "getItemCount", "()I", "holder", "onBindViewHolder", "(Lcom/afollestad/date/adapters/MonthItemViewHolder;I)V", "", "Lcom/afollestad/date/data/MonthItem;", "value", CmcdData.Factory.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/List;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "items", "j", "Lcom/afollestad/date/renderers/MonthItemRenderer;", "k", "Lkotlin/jvm/functions/Function1;", "com.afollestad.date-picker"}, k = 1, mv = {1, 4, 0})
public final class MonthItemAdapter extends RecyclerView.Adapter<MonthItemViewHolder> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public List<? extends MonthItem> items;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public final MonthItemRenderer itemRenderer;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public final Function1<MonthItem.DayOfMonth, Unit> onSelection;

    /* JADX WARN: Multi-variable type inference failed */
    public MonthItemAdapter(@NotNull MonthItemRenderer monthItemRenderer, @NotNull Function1<? super MonthItem.DayOfMonth, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(monthItemRenderer, "itemRenderer");
        Intrinsics.checkParameterIsNotNull(function1, "onSelection");
        this.itemRenderer = monthItemRenderer;
        this.onSelection = function1;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<? extends MonthItem> list = this.items;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        List<? extends MonthItem> list = this.items;
        return (list != null ? list.get(position) : null) instanceof MonthItem.WeekHeader ? R.layout.month_grid_header : R.layout.month_grid_item;
    }

    @Nullable
    public final List<MonthItem> getItems() {
        return this.items;
    }

    public final void setItems(@Nullable List<? extends MonthItem> list) {
        List<? extends MonthItem> list2 = this.items;
        this.items = list;
        DayOfMonthKt.applyDiffTo(list2, list, this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull MonthItemViewHolder holder, int position) {
        MonthItem monthItem;
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        List<? extends MonthItem> list = this.items;
        if (list == null || (monthItem = list.get(position)) == null) {
            throw new IllegalStateException("Impossible!");
        }
        MonthItemRenderer monthItemRenderer = this.itemRenderer;
        View view = holder.itemView;
        Intrinsics.checkExpressionValueIsNotNull(view, "holder.itemView");
        monthItemRenderer.render(monthItem, view, holder.getTextView(), this.onSelection);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public MonthItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        return new MonthItemViewHolder(ViewsKt.inflate(parent, viewType));
    }
}
