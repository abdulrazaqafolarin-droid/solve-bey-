package com.afollestad.materialdialogs.bottomsheets;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: GridIconDialogAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/afollestad/materialdialogs/bottomsheets/GridItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "itemView", "Lcom/afollestad/materialdialogs/bottomsheets/GridIconDialogAdapter;", "adapter", "<init>", "(Landroid/view/View;Lcom/afollestad/materialdialogs/bottomsheets/GridIconDialogAdapter;)V", "view", "", "onClick", "(Landroid/view/View;)V", "Landroid/widget/ImageView;", "c", "Landroid/widget/ImageView;", "getIconView", "()Landroid/widget/ImageView;", "iconView", "Landroid/widget/TextView;", "d", "Landroid/widget/TextView;", "getTitleView", "()Landroid/widget/TextView;", "titleView", "e", "Lcom/afollestad/materialdialogs/bottomsheets/GridIconDialogAdapter;", "bottomsheets"}, k = 1, mv = {1, 4, 0})
public final class GridItemViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ImageView iconView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final TextView titleView;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final GridIconDialogAdapter<?> adapter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GridItemViewHolder(@NotNull View view, @NotNull GridIconDialogAdapter<?> gridIconDialogAdapter) {
        super(view);
        Intrinsics.checkParameterIsNotNull(view, "itemView");
        Intrinsics.checkParameterIsNotNull(gridIconDialogAdapter, "adapter");
        this.adapter = gridIconDialogAdapter;
        view.setOnClickListener(this);
        View viewFindViewById = view.findViewById(R.id.md_grid_icon);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "itemView.findViewById(R.id.md_grid_icon)");
        this.iconView = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.md_grid_title);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById2, "itemView.findViewById(R.id.md_grid_title)");
        this.titleView = (TextView) viewFindViewById2;
    }

    @NotNull
    public final ImageView getIconView() {
        return this.iconView;
    }

    @NotNull
    public final TextView getTitleView() {
        return this.titleView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.adapter.itemClicked(getAdapterPosition());
    }
}
