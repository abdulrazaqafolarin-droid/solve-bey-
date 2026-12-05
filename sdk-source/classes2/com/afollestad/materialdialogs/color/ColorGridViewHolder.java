package com.afollestad.materialdialogs.color;

import android.view.View;
import android.widget.ImageView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.color.view.ColorCircleView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ColorGridAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/afollestad/materialdialogs/color/ColorGridViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "itemView", "Lcom/afollestad/materialdialogs/color/ColorGridAdapter;", "adapter", "<init>", "(Landroid/view/View;Lcom/afollestad/materialdialogs/color/ColorGridAdapter;)V", "view", "", "onClick", "(Landroid/view/View;)V", "Lcom/afollestad/materialdialogs/color/view/ColorCircleView;", "c", "Lcom/afollestad/materialdialogs/color/view/ColorCircleView;", "getColorCircle", "()Lcom/afollestad/materialdialogs/color/view/ColorCircleView;", "colorCircle", "Landroid/widget/ImageView;", "d", "Landroid/widget/ImageView;", "getIconView", "()Landroid/widget/ImageView;", "iconView", "e", "Lcom/afollestad/materialdialogs/color/ColorGridAdapter;", TtmlNode.ATTR_TTS_COLOR}, k = 1, mv = {1, 4, 0})
public final class ColorGridViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final ColorCircleView colorCircle;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ImageView iconView;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final ColorGridAdapter adapter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorGridViewHolder(@NotNull View view, @NotNull ColorGridAdapter colorGridAdapter) {
        super(view);
        Intrinsics.checkParameterIsNotNull(view, "itemView");
        Intrinsics.checkParameterIsNotNull(colorGridAdapter, "adapter");
        this.adapter = colorGridAdapter;
        view.setOnClickListener(this);
        this.colorCircle = (ColorCircleView) view.findViewById(R.id.color_view);
        View viewFindViewById = view.findViewById(R.id.icon);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "itemView.findViewById(R.id.icon)");
        this.iconView = (ImageView) viewFindViewById;
    }

    @Nullable
    public final ColorCircleView getColorCircle() {
        return this.colorCircle;
    }

    @NotNull
    public final ImageView getIconView() {
        return this.iconView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.adapter.itemSelected$color(getAdapterPosition());
    }
}
