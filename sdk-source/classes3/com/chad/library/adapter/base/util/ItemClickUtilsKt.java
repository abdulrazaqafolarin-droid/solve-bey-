package com.chad.library.adapter.base.util;

import android.view.View;
import androidx.annotation.IdRes;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ItemClickUtils.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001aT\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0003*\u00020\u0004*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00020\n\u001aJ\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0003*\u00020\u0004*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00020\f¨\u0006\r"}, d2 = {"addOnDebouncedChildClick", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "T", "VH", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "id", "", "time", "", "block", "Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemChildClickListener;", "setOnDebouncedItemClick", "Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemClickListener;", "com.github.CymChad.brvah"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ItemClickUtilsKt {
    @NotNull
    public static final <T, VH extends RecyclerView.ViewHolder> BaseQuickAdapter<T, VH> addOnDebouncedChildClick(@NotNull BaseQuickAdapter<T, VH> baseQuickAdapter, @IdRes int i, long j, @NotNull final BaseQuickAdapter.OnItemChildClickListener<T> onItemChildClickListener) {
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<this>");
        Intrinsics.checkNotNullParameter(onItemChildClickListener, "block");
        return baseQuickAdapter.addOnItemChildClickListener(i, new DebouncedClickListener<T>(j) { // from class: com.chad.library.adapter.base.util.ItemClickUtilsKt.addOnDebouncedChildClick.1
            @Override // com.chad.library.adapter.base.util.DebouncedClickListener
            public void onSingleClick(@NotNull BaseQuickAdapter<T, ?> adapter, @NotNull View view, int position) {
                Intrinsics.checkNotNullParameter(adapter, "adapter");
                Intrinsics.checkNotNullParameter(view, ViewHierarchyConstants.VIEW_KEY);
                onItemChildClickListener.onItemClick(adapter, view, position);
            }
        });
    }

    public static /* synthetic */ BaseQuickAdapter addOnDebouncedChildClick$default(BaseQuickAdapter baseQuickAdapter, int i, long j, BaseQuickAdapter.OnItemChildClickListener onItemChildClickListener, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            j = 500;
        }
        return addOnDebouncedChildClick(baseQuickAdapter, i, j, onItemChildClickListener);
    }

    @NotNull
    public static final <T, VH extends RecyclerView.ViewHolder> BaseQuickAdapter<T, VH> setOnDebouncedItemClick(@NotNull BaseQuickAdapter<T, VH> baseQuickAdapter, long j, @NotNull final BaseQuickAdapter.OnItemClickListener<T> onItemClickListener) {
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<this>");
        Intrinsics.checkNotNullParameter(onItemClickListener, "block");
        return baseQuickAdapter.setOnItemClickListener(new DebouncedClickListener<T>(j) { // from class: com.chad.library.adapter.base.util.ItemClickUtilsKt.setOnDebouncedItemClick.1
            @Override // com.chad.library.adapter.base.util.DebouncedClickListener
            public void onSingleClick(@NotNull BaseQuickAdapter<T, ?> adapter, @NotNull View view, int position) {
                Intrinsics.checkNotNullParameter(adapter, "adapter");
                Intrinsics.checkNotNullParameter(view, ViewHierarchyConstants.VIEW_KEY);
                onItemClickListener.onClick(adapter, view, position);
            }
        });
    }

    public static /* synthetic */ BaseQuickAdapter setOnDebouncedItemClick$default(BaseQuickAdapter baseQuickAdapter, long j, BaseQuickAdapter.OnItemClickListener onItemClickListener, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 500;
        }
        return setOnDebouncedItemClick(baseQuickAdapter, j, onItemClickListener);
    }
}
