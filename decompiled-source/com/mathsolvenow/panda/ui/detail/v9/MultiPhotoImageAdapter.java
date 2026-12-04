package com.mathsolvenow.panda.ui.detail.v9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.mathsolvenow.panda.R;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MultiPhotoImageAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001dB<\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012%\b\u0002\u0010\f\u001a\u001f\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR1\u0010\f\u001a\u001f\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/MultiPhotoImageAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/mathsolvenow/panda/ui/detail/v9/MultiPhotoImageAdapter$PhotoViewHolder;", "", "", "imagePaths", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", RewardPlus.NAME, "position", "", "onItemClick", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/mathsolvenow/panda/ui/detail/v9/MultiPhotoImageAdapter$PhotoViewHolder;", "holder", "onBindViewHolder", "(Lcom/mathsolvenow/panda/ui/detail/v9/MultiPhotoImageAdapter$PhotoViewHolder;I)V", "getItemCount", "()I", "i", "Ljava/util/List;", "j", "Lkotlin/jvm/functions/Function1;", "PhotoViewHolder", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MultiPhotoImageAdapter extends RecyclerView.Adapter<PhotoViewHolder> {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final List<String> imagePaths;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public final Function1<Integer, Unit> onItemClick;

    /* JADX INFO: compiled from: MultiPhotoImageAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/MultiPhotoImageAdapter$PhotoViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/ImageView;", "c", "Landroid/widget/ImageView;", "getImageView", "()Landroid/widget/ImageView;", "imageView", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PhotoViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final ImageView imageView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PhotoViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.ivPhoto);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.imageView = (ImageView) viewFindViewById;
        }

        @NotNull
        public final ImageView getImageView() {
            return this.imageView;
        }
    }

    public /* synthetic */ MultiPhotoImageAdapter(List list, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? null : function1);
    }

    public static final void b(MultiPhotoImageAdapter multiPhotoImageAdapter, int i, View view) {
        Function1<Integer, Unit> function1 = multiPhotoImageAdapter.onItemClick;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(i));
        }
    }

    public int getItemCount() {
        return this.imagePaths.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MultiPhotoImageAdapter(@NotNull List<String> list, @Nullable Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(list, "imagePaths");
        this.imagePaths = list;
        this.onItemClick = function1;
    }

    public void onBindViewHolder(@NotNull PhotoViewHolder holder, final int position) {
        RequestBuilder requestBuilderLoad;
        Intrinsics.checkNotNullParameter(holder, "holder");
        String str = this.imagePaths.get(position);
        if (StringsKt.startsWith$default(str, "http://", false, 2, (Object) null) || StringsKt.startsWith$default(str, "https://", false, 2, (Object) null)) {
            requestBuilderLoad = Glide.with(((RecyclerView.ViewHolder) holder).itemView.getContext()).load(str);
        } else {
            File file = new File(str);
            requestBuilderLoad = file.exists() ? Glide.with(((RecyclerView.ViewHolder) holder).itemView.getContext()).load(file) : Glide.with(((RecyclerView.ViewHolder) holder).itemView.getContext()).load(2131099715);
        }
        Intrinsics.checkNotNull(requestBuilderLoad);
        requestBuilderLoad.centerInside().into(holder.getImageView());
        ((RecyclerView.ViewHolder) holder).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.h2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MultiPhotoImageAdapter.b(this.a, position, view);
            }
        });
    }

    @NotNull
    public PhotoViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_multi_photo_page, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new PhotoViewHolder(viewInflate);
    }
}
