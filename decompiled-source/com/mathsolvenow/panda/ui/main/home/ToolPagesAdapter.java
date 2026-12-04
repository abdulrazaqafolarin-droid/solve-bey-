package com.mathsolvenow.panda.ui.main.home;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.panda.databinding.ItemNewHomeToolBinding;
import com.mathsolvenow.panda.databinding.ItemNewHomeToolPageBinding;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: NewHomeFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bB\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00170\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/ToolPagesAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/mathsolvenow/panda/ui/main/home/ToolPagesAdapter$Holder;", "Lkotlin/Function1;", "Lcom/mathsolvenow/panda/ui/main/home/HomeTool;", "", "onToolClick", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "getItemCount", "()I", "Landroid/view/ViewGroup;", "parent", "viewType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/view/ViewGroup;I)Lcom/mathsolvenow/panda/ui/main/home/ToolPagesAdapter$Holder;", "holder", "position", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/mathsolvenow/panda/ui/main/home/ToolPagesAdapter$Holder;I)V", "i", "Lkotlin/jvm/functions/Function1;", "", "j", "Ljava/util/List;", "pages", "Holder", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNewHomeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewHomeFragment.kt\ncom/mathsolvenow/panda/ui/main/home/ToolPagesAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,447:1\n1878#2,3:448\n*S KotlinDebug\n*F\n+ 1 NewHomeFragment.kt\ncom/mathsolvenow/panda/ui/main/home/ToolPagesAdapter\n*L\n423#1:448,3\n*E\n"})
final class ToolPagesAdapter extends RecyclerView.Adapter<Holder> {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Function1<HomeTool, Unit> onToolClick;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final List<List<HomeTool>> pages;

    /* JADX INFO: compiled from: NewHomeFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/ToolPagesAdapter$Holder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/mathsolvenow/panda/databinding/ItemNewHomeToolPageBinding;", "binding", "<init>", "(Lcom/mathsolvenow/panda/databinding/ItemNewHomeToolPageBinding;)V", "c", "Lcom/mathsolvenow/panda/databinding/ItemNewHomeToolPageBinding;", "getBinding", "()Lcom/mathsolvenow/panda/databinding/ItemNewHomeToolPageBinding;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Holder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final ItemNewHomeToolPageBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Holder(@NotNull ItemNewHomeToolPageBinding itemNewHomeToolPageBinding) {
            super(itemNewHomeToolPageBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemNewHomeToolPageBinding, "binding");
            this.binding = itemNewHomeToolPageBinding;
        }

        @NotNull
        public final ItemNewHomeToolPageBinding getBinding() {
            return this.binding;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ToolPagesAdapter(@NotNull Function1<? super HomeTool, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "onToolClick");
        this.onToolClick = function1;
        this.pages = CollectionsKt.chunked(ArraysKt.toList(HomeTool.values()), 6);
    }

    public static final Unit c(ToolPagesAdapter toolPagesAdapter, HomeTool homeTool, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        toolPagesAdapter.onToolClick.invoke(homeTool);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull Holder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ItemNewHomeToolPageBinding binding = holder.getBinding();
        int i = 0;
        for (Object obj : CollectionsKt.listOf(new ItemNewHomeToolBinding[]{binding.tool0, binding.tool1, binding.tool2, binding.tool3, binding.tool4, binding.tool5})) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ItemNewHomeToolBinding itemNewHomeToolBinding = (ItemNewHomeToolBinding) obj;
            final HomeTool homeTool = (HomeTool) CollectionsKt.getOrNull(this.pages.get(position), i);
            itemNewHomeToolBinding.getRoot().setVisibility(homeTool == null ? 4 : 0);
            itemNewHomeToolBinding.getRoot().setOnClickListener(null);
            if (homeTool != null) {
                Context context = itemNewHomeToolBinding.getRoot().getContext();
                itemNewHomeToolBinding.title.setText(homeTool.getTitle());
                itemNewHomeToolBinding.title.setTextColor(ContextCompat.getColor(context, homeTool.getForeground()));
                itemNewHomeToolBinding.icon.setImageResource(homeTool.getIcon());
                itemNewHomeToolBinding.icon.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(context, homeTool.getForeground())));
                itemNewHomeToolBinding.getRoot().getShapeDrawableBuilder().setSolidColor(ContextCompat.getColor(context, homeTool.getBackground())).intoBackground();
                ShapeLinearLayout root = itemNewHomeToolBinding.getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                ViewExtKt.clickNoRepeat$default(root, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.main.home.p0
                    public final Object invoke(Object obj2) {
                        return ToolPagesAdapter.c(this.a, homeTool, (View) obj2);
                    }
                }, 1, null);
            }
            i = i2;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Holder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemNewHomeToolPageBinding itemNewHomeToolPageBindingInflate = ItemNewHomeToolPageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itemNewHomeToolPageBindingInflate, "inflate(...)");
        return new Holder(itemNewHomeToolPageBindingInflate);
    }

    public int getItemCount() {
        return this.pages.size();
    }
}
