package com.afollestad.date.data;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.DiffUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MonthItemCallback.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/afollestad/date/data/MonthItemCallback;", "Landroidx/recyclerview/widget/DiffUtil$Callback;", "", "Lcom/afollestad/date/data/MonthItem;", "oldItems", "newItems", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "oldItemPosition", "newItemPosition", "", "areItemsTheSame", "(II)Z", "areContentsTheSame", "getOldListSize", "()I", "getNewListSize", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "b", "com.afollestad.date-picker"}, k = 1, mv = {1, 4, 0})
public final class MonthItemCallback extends DiffUtil.Callback {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final List<MonthItem> oldItems;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List<MonthItem> newItems;

    /* JADX WARN: Multi-variable type inference failed */
    public MonthItemCallback(@NotNull List<? extends MonthItem> list, @NotNull List<? extends MonthItem> list2) {
        Intrinsics.checkParameterIsNotNull(list, "oldItems");
        Intrinsics.checkParameterIsNotNull(list2, "newItems");
        this.oldItems = list;
        this.newItems = list2;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
        MonthItem monthItem = this.oldItems.get(oldItemPosition);
        MonthItem monthItem2 = this.newItems.get(newItemPosition);
        if ((monthItem instanceof MonthItem.WeekHeader) && (monthItem2 instanceof MonthItem.WeekHeader)) {
            if (((MonthItem.WeekHeader) monthItem).getDayOfWeek() == ((MonthItem.WeekHeader) monthItem2).getDayOfWeek()) {
                return true;
            }
        } else if ((monthItem instanceof MonthItem.DayOfMonth) && (monthItem2 instanceof MonthItem.DayOfMonth)) {
            MonthItem.DayOfMonth dayOfMonth = (MonthItem.DayOfMonth) monthItem;
            MonthItem.DayOfMonth dayOfMonth2 = (MonthItem.DayOfMonth) monthItem2;
            if (Intrinsics.areEqual(dayOfMonth.getMonth(), dayOfMonth2.getMonth()) && dayOfMonth.getDate() == dayOfMonth2.getDate() && dayOfMonth.isSelected() == dayOfMonth2.isSelected()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
        MonthItem monthItem = this.oldItems.get(oldItemPosition);
        MonthItem monthItem2 = this.newItems.get(newItemPosition);
        if ((monthItem instanceof MonthItem.WeekHeader) && (monthItem2 instanceof MonthItem.WeekHeader)) {
            if (((MonthItem.WeekHeader) monthItem).getDayOfWeek() == ((MonthItem.WeekHeader) monthItem2).getDayOfWeek()) {
                return true;
            }
        } else if ((monthItem instanceof MonthItem.DayOfMonth) && (monthItem2 instanceof MonthItem.DayOfMonth)) {
            MonthItem.DayOfMonth dayOfMonth = (MonthItem.DayOfMonth) monthItem;
            MonthItem.DayOfMonth dayOfMonth2 = (MonthItem.DayOfMonth) monthItem2;
            if (Intrinsics.areEqual(dayOfMonth.getMonth(), dayOfMonth2.getMonth()) && dayOfMonth.getDate() == dayOfMonth2.getDate()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getNewListSize() {
        return this.newItems.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getOldListSize() {
        return this.oldItems.size();
    }
}
