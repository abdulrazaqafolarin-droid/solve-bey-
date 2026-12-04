package com.mathsolvenow.panda.ui.dialog;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.QuickViewHolder;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.util.SolveLanguageItem;
import com.mathsolvenow.panda.ui.dialog.SolveLanguageAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveLanguageDialog.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\r\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/mathsolvenow/panda/ui/dialog/SolveLanguageAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/mathsolvenow/panda/app/util/SolveLanguageItem;", "Lcom/chad/library/adapter/base/viewholder/QuickViewHolder;", "Lkotlin/Function1;", "", "onItemClick", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "holder", "", "position", "item", "onBindViewHolder", "(Lcom/chad/library/adapter/base/viewholder/QuickViewHolder;ILcom/mathsolvenow/panda/app/util/SolveLanguageItem;)V", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/content/Context;Landroid/view/ViewGroup;I)Lcom/chad/library/adapter/base/viewholder/QuickViewHolder;", "v", "Lkotlin/jvm/functions/Function1;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSolveLanguageDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveLanguageDialog.kt\ncom/mathsolvenow/panda/ui/dialog/SolveLanguageAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,324:1\n1#2:325\n*E\n"})
public final class SolveLanguageAdapter extends BaseQuickAdapter<SolveLanguageItem, QuickViewHolder> {

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final Function1<SolveLanguageItem, Unit> onItemClick;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SolveLanguageAdapter(@NotNull Function1<? super SolveLanguageItem, Unit> function1) {
        super((List) null, 1, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(function1, "onItemClick");
        this.onItemClick = function1;
    }

    public static final void l(QuickViewHolder quickViewHolder, SolveLanguageAdapter solveLanguageAdapter, View view) {
        SolveLanguageItem solveLanguageItem;
        int bindingAdapterPosition = quickViewHolder.getBindingAdapterPosition();
        if (bindingAdapterPosition == -1 || (solveLanguageItem = (SolveLanguageItem) solveLanguageAdapter.getItem(bindingAdapterPosition)) == null) {
            return;
        }
        solveLanguageAdapter.onItemClick.invoke(solveLanguageItem);
    }

    public void onBindViewHolder(@NotNull QuickViewHolder holder, int position, @Nullable SolveLanguageItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (item != null) {
            holder.setText(R.id.tvLanguageName, item.getNativeName() + " - " + item.getEnglishName());
        }
    }

    @NotNull
    public QuickViewHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        final QuickViewHolder quickViewHolder = new QuickViewHolder(R.layout.item_solve_language, parent);
        ((RecyclerView.ViewHolder) quickViewHolder).itemView.setOnClickListener(new View.OnClickListener() { // from class: g1.s0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SolveLanguageAdapter.l(quickViewHolder, this, view);
            }
        });
        return quickViewHolder;
    }
}
