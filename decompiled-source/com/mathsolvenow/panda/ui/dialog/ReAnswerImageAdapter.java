package com.mathsolvenow.panda.ui.dialog;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.mathsolvenow.panda.databinding.ItemReanswerImageBinding;
import com.mathsolvenow.panda.ui.dialog.ReAnswerImageAdapter;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ReAnswerBottomSheetDialog.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR$\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u001bj\b\u0012\u0004\u0012\u00020\u0004`\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lcom/mathsolvenow/panda/ui/dialog/ReAnswerImageAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/mathsolvenow/panda/ui/dialog/ReAnswerImageAdapter$VH;", "Lkotlin/Function1;", "Landroid/net/Uri;", "", "onRemove", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", DataSchemeDataSource.SCHEME_DATA, "submit", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/mathsolvenow/panda/ui/dialog/ReAnswerImageAdapter$VH;", "holder", "position", "onBindViewHolder", "(Lcom/mathsolvenow/panda/ui/dialog/ReAnswerImageAdapter$VH;I)V", "getItemCount", "()I", "i", "Lkotlin/jvm/functions/Function1;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "j", "Ljava/util/ArrayList;", "items", "VH", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReAnswerImageAdapter extends RecyclerView.Adapter<VH> {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Function1<Uri, Unit> onRemove;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<Uri> items;

    /* JADX INFO: compiled from: ReAnswerBottomSheetDialog.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/mathsolvenow/panda/ui/dialog/ReAnswerImageAdapter$VH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/mathsolvenow/panda/databinding/ItemReanswerImageBinding;", "binding", "Lkotlin/Function1;", "Landroid/net/Uri;", "", "onRemove", "<init>", "(Lcom/mathsolvenow/panda/databinding/ItemReanswerImageBinding;Lkotlin/jvm/functions/Function1;)V", "uri", "bind", "(Landroid/net/Uri;)V", "c", "Lcom/mathsolvenow/panda/databinding/ItemReanswerImageBinding;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function1;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class VH extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final ItemReanswerImageBinding binding;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final Function1<Uri, Unit> onRemove;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public VH(@NotNull ItemReanswerImageBinding itemReanswerImageBinding, @NotNull Function1<? super Uri, Unit> function1) {
            super(itemReanswerImageBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemReanswerImageBinding, "binding");
            Intrinsics.checkNotNullParameter(function1, "onRemove");
            this.binding = itemReanswerImageBinding;
            this.onRemove = function1;
        }

        public static final void b(VH vh, Uri uri, View view) {
            vh.onRemove.invoke(uri);
        }

        public final void bind(@NotNull final Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Glide.with(((RecyclerView.ViewHolder) this).itemView.getContext()).load(uri).thumbnail(0.1f).into(this.binding.ivThumb);
            this.binding.btnRemove.setOnClickListener(new View.OnClickListener() { // from class: g1.q0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ReAnswerImageAdapter.VH.b(this.a, uri, view);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReAnswerImageAdapter(@NotNull Function1<? super Uri, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "onRemove");
        this.onRemove = function1;
        this.items = new ArrayList<>();
    }

    public int getItemCount() {
        return this.items.size();
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void submit(@NotNull List<? extends Uri> data) {
        Intrinsics.checkNotNullParameter(data, DataSchemeDataSource.SCHEME_DATA);
        this.items.clear();
        this.items.addAll(data);
        notifyDataSetChanged();
    }

    public void onBindViewHolder(@NotNull VH holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Uri uri = this.items.get(position);
        Intrinsics.checkNotNullExpressionValue(uri, "get(...)");
        holder.bind(uri);
    }

    @NotNull
    public VH onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemReanswerImageBinding itemReanswerImageBindingInflate = ItemReanswerImageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itemReanswerImageBindingInflate, "inflate(...)");
        return new VH(itemReanswerImageBindingInflate, this.onRemove);
    }
}
