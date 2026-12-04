package com.mathsolvenow.panda.ui.multiphoto;

import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.mathsolvenow.panda.databinding.ItemPhotoThumbnailBinding;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PhotoThumbnailAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u0000 #2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002$#B/\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00062\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R*\u0010\"\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00058\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcom/mathsolvenow/panda/ui/multiphoto/PhotoThumbnailAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoItem;", "Lcom/mathsolvenow/panda/ui/multiphoto/PhotoThumbnailAdapter$ViewHolder;", "Lkotlin/Function1;", "", "", "onItemClick", "onDeleteClick", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "", "list", "submitList", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/mathsolvenow/panda/ui/multiphoto/PhotoThumbnailAdapter$ViewHolder;", "holder", "position", "onBindViewHolder", "(Lcom/mathsolvenow/panda/ui/multiphoto/PhotoThumbnailAdapter$ViewHolder;I)V", "i", "Lkotlin/jvm/functions/Function1;", "j", "value", CampaignEx.JSON_KEY_AD_K, "I", "getSelectedIndex", "()I", "setSelectedIndex", "(I)V", "selectedIndex", "Companion", "ViewHolder", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhotoThumbnailAdapter extends ListAdapter<MultiPhotoItem, ViewHolder> {

    @NotNull
    public static final PhotoThumbnailAdapter$Companion$DIFF_CALLBACK$1 l = new DiffUtil.ItemCallback<MultiPhotoItem>() { // from class: com.mathsolvenow.panda.ui.multiphoto.PhotoThumbnailAdapter$Companion$DIFF_CALLBACK$1
        public boolean areContentsTheSame(MultiPhotoItem oldItem, MultiPhotoItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }

        public boolean areItemsTheSame(MultiPhotoItem oldItem, MultiPhotoItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem.getId(), newItem.getId());
        }
    };

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Function1<Integer, Unit> onItemClick;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Function1<Integer, Unit> onDeleteClick;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int selectedIndex;

    /* JADX INFO: compiled from: PhotoThumbnailAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/ui/multiphoto/PhotoThumbnailAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/mathsolvenow/panda/databinding/ItemPhotoThumbnailBinding;", "binding", "<init>", "(Lcom/mathsolvenow/panda/databinding/ItemPhotoThumbnailBinding;)V", "c", "Lcom/mathsolvenow/panda/databinding/ItemPhotoThumbnailBinding;", "getBinding", "()Lcom/mathsolvenow/panda/databinding/ItemPhotoThumbnailBinding;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final ItemPhotoThumbnailBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull ItemPhotoThumbnailBinding itemPhotoThumbnailBinding) {
            super(itemPhotoThumbnailBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemPhotoThumbnailBinding, "binding");
            this.binding = itemPhotoThumbnailBinding;
        }

        @NotNull
        public final ItemPhotoThumbnailBinding getBinding() {
            return this.binding;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PhotoThumbnailAdapter(@NotNull Function1<? super Integer, Unit> function1, @NotNull Function1<? super Integer, Unit> function2) {
        super(l);
        Intrinsics.checkNotNullParameter(function1, "onItemClick");
        Intrinsics.checkNotNullParameter(function2, "onDeleteClick");
        this.onItemClick = function1;
        this.onDeleteClick = function2;
        this.selectedIndex = -1;
    }

    public static final void d(ViewHolder viewHolder, PhotoThumbnailAdapter photoThumbnailAdapter, View view) {
        int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
        if (bindingAdapterPosition != -1) {
            photoThumbnailAdapter.onItemClick.invoke(Integer.valueOf(bindingAdapterPosition));
        }
    }

    public static final void e(ViewHolder viewHolder, PhotoThumbnailAdapter photoThumbnailAdapter, View view) {
        int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
        if (bindingAdapterPosition != -1) {
            photoThumbnailAdapter.onDeleteClick.invoke(Integer.valueOf(bindingAdapterPosition));
        }
    }

    public static final void f(PhotoThumbnailAdapter photoThumbnailAdapter) {
        int itemCount = photoThumbnailAdapter.getItemCount();
        int i = photoThumbnailAdapter.selectedIndex;
        if (i < 0 || i >= itemCount) {
            return;
        }
        photoThumbnailAdapter.notifyItemChanged(i);
    }

    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    public final void setSelectedIndex(int i) {
        int i2 = this.selectedIndex;
        this.selectedIndex = i;
        if (i2 >= 0 && i2 < getItemCount()) {
            notifyItemChanged(i2);
        }
        if (i < 0 || i >= getItemCount()) {
            return;
        }
        notifyItemChanged(i);
    }

    public void submitList(@Nullable List<MultiPhotoItem> list) {
        super.submitList(list != null ? CollectionsKt.toList(list) : null, new Runnable() { // from class: com.mathsolvenow.panda.ui.multiphoto.p0
            @Override // java.lang.Runnable
            public final void run() {
                PhotoThumbnailAdapter.f(this.a);
            }
        });
    }

    public void onBindViewHolder(@NotNull final ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        MultiPhotoItem multiPhotoItem = (MultiPhotoItem) getItem(position);
        boolean z = position == this.selectedIndex;
        ItemPhotoThumbnailBinding binding = holder.getBinding();
        Glide.with(binding.ivThumbnail).load(new File(multiPhotoItem.getDisplayPath())).centerCrop().into(binding.ivThumbnail);
        float f = binding.getRoot().getContext().getResources().getDisplayMetrics().density;
        int i = (int) ((2 * f) + 0.5f);
        float f2 = 12 * f;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(f2);
        gradientDrawable.setStroke(i, z ? -1 : 0);
        binding.layoutThumbnail.setBackground(gradientDrawable);
        ((RecyclerView.ViewHolder) holder).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.multiphoto.n0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PhotoThumbnailAdapter.d(holder, this, view);
            }
        });
        binding.layoutDelete.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.multiphoto.o0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PhotoThumbnailAdapter.e(holder, this, view);
            }
        });
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemPhotoThumbnailBinding itemPhotoThumbnailBindingInflate = ItemPhotoThumbnailBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itemPhotoThumbnailBindingInflate, "inflate(...)");
        return new ViewHolder(itemPhotoThumbnailBindingInflate);
    }
}
