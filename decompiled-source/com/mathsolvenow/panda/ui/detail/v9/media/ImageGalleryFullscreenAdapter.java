package com.mathsolvenow.panda.ui.detail.v9.media;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.mathsolvenow.panda.databinding.ItemImageGalleryFullscreenBinding;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ImageGalleryFullscreenAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bB/\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R&\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/media/ImageGalleryFullscreenAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/mathsolvenow/panda/ui/detail/v9/media/ImageGalleryFullscreenAdapter$ImageViewHolder;", "", "Lcom/mathsolvenow/panda/ui/detail/v9/media/ImageGalleryItem;", "images", "Lkotlin/Function2;", "", "", "onLoadFailed", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/mathsolvenow/panda/ui/detail/v9/media/ImageGalleryFullscreenAdapter$ImageViewHolder;", "holder", "position", "onBindViewHolder", "(Lcom/mathsolvenow/panda/ui/detail/v9/media/ImageGalleryFullscreenAdapter$ImageViewHolder;I)V", "getItemCount", "()I", "i", "Ljava/util/List;", "j", "Lkotlin/jvm/functions/Function2;", "ImageViewHolder", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ImageGalleryFullscreenAdapter extends RecyclerView.Adapter<ImageViewHolder> {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final List<ImageGalleryItem> images;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Function2<ImageGalleryItem, Integer, Unit> onLoadFailed;

    /* JADX INFO: compiled from: ImageGalleryFullscreenAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/media/ImageGalleryFullscreenAdapter$ImageViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/mathsolvenow/panda/databinding/ItemImageGalleryFullscreenBinding;", "binding", "<init>", "(Lcom/mathsolvenow/panda/databinding/ItemImageGalleryFullscreenBinding;)V", "Lcom/mathsolvenow/panda/ui/detail/v9/media/ImageGalleryItem;", "item", "", "position", "Lkotlin/Function2;", "", "onLoadFailed", "bind", "(Lcom/mathsolvenow/panda/ui/detail/v9/media/ImageGalleryItem;ILkotlin/jvm/functions/Function2;)V", "c", "Lcom/mathsolvenow/panda/databinding/ItemImageGalleryFullscreenBinding;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ImageViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final ItemImageGalleryFullscreenBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ImageViewHolder(@NotNull ItemImageGalleryFullscreenBinding itemImageGalleryFullscreenBinding) {
            super(itemImageGalleryFullscreenBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemImageGalleryFullscreenBinding, "binding");
            this.binding = itemImageGalleryFullscreenBinding;
        }

        public final void bind(@NotNull final ImageGalleryItem item, final int position, @NotNull final Function2<? super ImageGalleryItem, ? super Integer, Unit> onLoadFailed) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(onLoadFailed, "onLoadFailed");
            this.binding.imageView.resetZoom();
            Glide.with(this.binding.imageView).load(item.getImageUrl()).listener(new RequestListener<Drawable>() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.ImageGalleryFullscreenAdapter$ImageViewHolder$bind$1
                public boolean onLoadFailed(GlideException e, Object model, Target<Drawable> target, boolean isFirstResource) {
                    Intrinsics.checkNotNullParameter(target, "target");
                    onLoadFailed.invoke(item, Integer.valueOf(position));
                    return false;
                }

                public boolean onResourceReady(Drawable resource, Object model, Target<Drawable> target, DataSource dataSource, boolean isFirstResource) {
                    Intrinsics.checkNotNullParameter(resource, "resource");
                    Intrinsics.checkNotNullParameter(model, "model");
                    Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                    return false;
                }

                public /* bridge */ /* synthetic */ boolean onResourceReady(Object obj, Object obj2, Target target, DataSource dataSource, boolean z) {
                    return onResourceReady((Drawable) obj, obj2, (Target<Drawable>) target, dataSource, z);
                }
            }).into(this.binding.imageView);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ImageGalleryFullscreenAdapter(@NotNull List<ImageGalleryItem> list, @NotNull Function2<? super ImageGalleryItem, ? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(list, "images");
        Intrinsics.checkNotNullParameter(function2, "onLoadFailed");
        this.images = list;
        this.onLoadFailed = function2;
    }

    public int getItemCount() {
        return this.images.size();
    }

    public void onBindViewHolder(@NotNull ImageViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(this.images.get(position), position, this.onLoadFailed);
    }

    @NotNull
    public ImageViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemImageGalleryFullscreenBinding itemImageGalleryFullscreenBindingInflate = ItemImageGalleryFullscreenBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itemImageGalleryFullscreenBindingInflate, "inflate(...)");
        return new ImageViewHolder(itemImageGalleryFullscreenBindingInflate);
    }
}
