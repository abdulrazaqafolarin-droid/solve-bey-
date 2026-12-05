package com.chad.library.adapter.base;

import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.chad.library.adapter.base.BaseDifferAdapter;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BaseDifferAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u001e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004B#\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nB\u0017\b\u0016\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\u0004\b\t\u0010\rB%\b\u0016\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\u000eB\u0017\b\u0016\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\t\u0010\u000fJ+\u0010\u0013\u001a\u00020\u00122\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00122\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0016\u001a\u00020\u00122\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0016\u0010\u001aJ \u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00028\u0000H\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010 \u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00028\u0000H\u0016¢\u0006\u0004\b \u0010\u001fJ\u001d\u0010$\u001a\u00020\u00122\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"H\u0016¢\u0006\u0004\b$\u0010%J%\u0010$\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"H\u0016¢\u0006\u0004\b$\u0010&J\u0017\u0010'\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00028\u0000H\u0016¢\u0006\u0004\b)\u0010!J\u001f\u0010,\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u001bH\u0016¢\u0006\u0004\b,\u0010-J\u001f\u0010.\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u001bH\u0016¢\u0006\u0004\b.\u0010-R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00028\u00000/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00028\u0000038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R0\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u00107\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b8\u00109\"\u0004\b:\u0010\u0017¨\u0006;"}, d2 = {"Lcom/chad/library/adapter/base/BaseDifferAdapter;", "T", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "VH", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Landroidx/recyclerview/widget/AsyncDifferConfig;", "config", "", "items", "<init>", "(Landroidx/recyclerview/widget/AsyncDifferConfig;Ljava/util/List;)V", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "diffCallback", "(Landroidx/recyclerview/widget/DiffUtil$ItemCallback;)V", "(Landroidx/recyclerview/widget/DiffUtil$ItemCallback;Ljava/util/List;)V", "(Landroidx/recyclerview/widget/AsyncDifferConfig;)V", "previousList", "currentList", "", "onCurrentListChanged", "(Ljava/util/List;Ljava/util/List;)V", "list", "submitList", "(Ljava/util/List;)V", "Ljava/lang/Runnable;", "commitCallback", "(Ljava/util/List;Ljava/lang/Runnable;)V", "", "position", "data", "set", "(ILjava/lang/Object;)V", "add", "(Ljava/lang/Object;)V", "", "collection", "addAll", "(Ljava/util/Collection;)V", "(ILjava/util/Collection;)V", "removeAt", "(I)V", "remove", "fromPosition", "toPosition", "swap", "(II)V", "move", "Landroidx/recyclerview/widget/AsyncListDiffer;", "v", "Landroidx/recyclerview/widget/AsyncListDiffer;", "mDiffer", "Landroidx/recyclerview/widget/AsyncListDiffer$ListListener;", "w", "Landroidx/recyclerview/widget/AsyncListDiffer$ListListener;", "mListener", SDKConstants.PARAM_VALUE, "getItems", "()Ljava/util/List;", "setItems", "com.github.CymChad.brvah"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class BaseDifferAdapter<T, VH extends RecyclerView.ViewHolder> extends BaseQuickAdapter<T, VH> {

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final AsyncListDiffer<T> mDiffer;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final AsyncListDiffer.ListListener<T> mListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDifferAdapter(@NotNull AsyncDifferConfig<T> asyncDifferConfig, @NotNull List<? extends T> list) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(asyncDifferConfig, "config");
        Intrinsics.checkNotNullParameter(list, "items");
        AsyncListDiffer<T> asyncListDiffer = new AsyncListDiffer<>(new AdapterListUpdateCallback(this), asyncDifferConfig);
        this.mDiffer = asyncListDiffer;
        AsyncListDiffer.ListListener<T> listListener = new AsyncListDiffer.ListListener() { // from class: m.a
            public final void onCurrentListChanged(List list2, List list3) {
                BaseDifferAdapter.l(this.a, list2, list3);
            }
        };
        this.mListener = listListener;
        asyncListDiffer.addListListener(listListener);
        asyncListDiffer.submitList(list);
    }

    public static final void l(BaseDifferAdapter baseDifferAdapter, List list, List list2) {
        Intrinsics.checkNotNullParameter(baseDifferAdapter, "this$0");
        Intrinsics.checkNotNullParameter(list, "previousList");
        Intrinsics.checkNotNullParameter(list2, "currentList");
        boolean zDisplayEmptyView = baseDifferAdapter.displayEmptyView(list);
        boolean zDisplayEmptyView2 = baseDifferAdapter.displayEmptyView(list2);
        if (zDisplayEmptyView && !zDisplayEmptyView2) {
            baseDifferAdapter.notifyItemRemoved(0);
            baseDifferAdapter.getRecyclerView().scrollToPosition(0);
        } else if (zDisplayEmptyView2 && !zDisplayEmptyView) {
            baseDifferAdapter.notifyItemInserted(0);
        } else if (zDisplayEmptyView && zDisplayEmptyView2) {
            baseDifferAdapter.notifyItemChanged(0, 0);
        }
        baseDifferAdapter.onCurrentListChanged(list, list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void add(T data) {
        List<? extends T> mutableList = CollectionsKt.toMutableList(getItems());
        mutableList.add(data);
        submitList(mutableList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void addAll(@NotNull Collection<? extends T> collection) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        List<? extends T> mutableList = CollectionsKt.toMutableList(getItems());
        mutableList.addAll(collection);
        submitList(mutableList);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    @NotNull
    public final List<T> getItems() {
        List<T> currentList = this.mDiffer.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "mDiffer.currentList");
        return currentList;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void move(int fromPosition, int toPosition) {
        if ((fromPosition < 0 || fromPosition >= getItems().size()) && (toPosition < 0 || toPosition >= getItems().size())) {
            return;
        }
        List<? extends T> mutableList = CollectionsKt.toMutableList(getItems());
        mutableList.add(toPosition, mutableList.remove(fromPosition));
        submitList(mutableList);
    }

    public void onCurrentListChanged(@NotNull List<? extends T> previousList, @NotNull List<? extends T> currentList) {
        Intrinsics.checkNotNullParameter(previousList, "previousList");
        Intrinsics.checkNotNullParameter(currentList, "currentList");
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void remove(T data) {
        List<? extends T> mutableList = CollectionsKt.toMutableList(getItems());
        mutableList.remove(data);
        submitList(mutableList);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void removeAt(int position) {
        if (position < getItems().size()) {
            List<? extends T> mutableList = CollectionsKt.toMutableList(getItems());
            mutableList.remove(position);
            submitList(mutableList);
        } else {
            throw new IndexOutOfBoundsException("position: " + position + ". size:" + getItems().size());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void set(int position, T data) {
        List<? extends T> mutableList = CollectionsKt.toMutableList(getItems());
        mutableList.set(position, data);
        submitList(mutableList);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public final void setItems(@NotNull List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, SDKConstants.PARAM_VALUE);
        this.mDiffer.submitList(list, (Runnable) null);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void submitList(@Nullable List<? extends T> list) {
        this.mDiffer.submitList(list, (Runnable) null);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void swap(int fromPosition, int toPosition) {
        if ((fromPosition < 0 || fromPosition >= getItems().size()) && (toPosition < 0 || toPosition >= getItems().size())) {
            return;
        }
        List<? extends T> mutableList = CollectionsKt.toMutableList(getItems());
        Collections.swap(mutableList, fromPosition, toPosition);
        submitList(mutableList);
    }

    public final void submitList(@Nullable List<? extends T> list, @Nullable Runnable commitCallback) {
        this.mDiffer.submitList(list, commitCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void add(int position, T data) {
        if (position <= getItems().size() && position >= 0) {
            List<? extends T> mutableList = CollectionsKt.toMutableList(getItems());
            mutableList.add(position, data);
            submitList(mutableList);
        } else {
            throw new IndexOutOfBoundsException("position: " + position + ". size:" + getItems().size());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void addAll(int position, @NotNull Collection<? extends T> collection) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        if (position <= getItems().size() && position >= 0) {
            List<? extends T> mutableList = CollectionsKt.toMutableList(getItems());
            mutableList.addAll(position, collection);
            submitList(mutableList);
        } else {
            throw new IndexOutOfBoundsException("position: " + position + ". size:" + getItems().size());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseDifferAdapter(@NotNull DiffUtil.ItemCallback<T> itemCallback) {
        this(itemCallback, CollectionsKt.emptyList());
        Intrinsics.checkNotNullParameter(itemCallback, "diffCallback");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseDifferAdapter(@NotNull DiffUtil.ItemCallback<T> itemCallback, @NotNull List<? extends T> list) {
        Intrinsics.checkNotNullParameter(itemCallback, "diffCallback");
        Intrinsics.checkNotNullParameter(list, "items");
        AsyncDifferConfig asyncDifferConfigBuild = new AsyncDifferConfig.Builder(itemCallback).build();
        Intrinsics.checkNotNullExpressionValue(asyncDifferConfigBuild, "Builder(diffCallback).build()");
        this(asyncDifferConfigBuild, list);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseDifferAdapter(@NotNull AsyncDifferConfig<T> asyncDifferConfig) {
        this(asyncDifferConfig, CollectionsKt.emptyList());
        Intrinsics.checkNotNullParameter(asyncDifferConfig, "config");
    }
}
