package com.chad.library.adapter4;

import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.chad.library.adapter4.BaseDifferAdapter;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BaseDifferAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u001e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005B#\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\n\u0010\u000bB\u0017\b\u0016\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\n\u0010\u000eB%\b\u0016\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\n\u0010\u000fB\u0017\b\u0016\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\n\u0010\u0010J+\u0010\u0014\u001a\u00020\u00132\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00132\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u0017\u001a\u00020\u00132\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u0017\u0010\u001bJ \u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00028\u0000H\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010!\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00028\u0000H\u0016¢\u0006\u0004\b!\u0010 J\u001d\u0010%\u001a\u00020\u00132\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000#H\u0016¢\u0006\u0004\b%\u0010&J%\u0010%\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000#H\u0016¢\u0006\u0004\b%\u0010'J\u0017\u0010(\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00028\u0000H\u0016¢\u0006\u0004\b*\u0010\"J\u0017\u0010-\u001a\u00020\u00132\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u00101\u001a\u00020\u00132\u0006\u0010/\u001a\u00020\u001c2\u0006\u00100\u001a\u00020\u001cH\u0016¢\u0006\u0004\b1\u00102J\u001f\u00103\u001a\u00020\u00132\u0006\u0010/\u001a\u00020\u001c2\u0006\u00100\u001a\u00020\u001cH\u0016¢\u0006\u0004\b3\u00102J)\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00028\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001f\u00104J!\u0010!\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00028\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b!\u00105J)\u0010!\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00028\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b!\u00104J'\u0010%\u001a\u00020\u00132\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000#2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b%\u00106J/\u0010%\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000#2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b%\u00107J!\u0010(\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b(\u00108J!\u0010*\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00028\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b*\u00105J!\u0010-\u001a\u00020\u00132\u0006\u0010,\u001a\u00020+2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b-\u00109J)\u00101\u001a\u00020\u00132\u0006\u0010/\u001a\u00020\u001c2\u0006\u00100\u001a\u00020\u001c2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b1\u0010:J)\u00103\u001a\u00020\u00132\u0006\u0010/\u001a\u00020\u001c2\u0006\u00100\u001a\u00020\u001c2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b3\u0010:R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00028\u00000;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00028\u00000?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR0\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\f\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bD\u0010E\"\u0004\bF\u0010\u0018¨\u0006G"}, d2 = {"Lcom/chad/library/adapter4/BaseDifferAdapter;", "", "T", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "VH", "Lcom/chad/library/adapter4/BaseQuickAdapter;", "Landroidx/recyclerview/widget/AsyncDifferConfig;", "config", "", "items", "<init>", "(Landroidx/recyclerview/widget/AsyncDifferConfig;Ljava/util/List;)V", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "diffCallback", "(Landroidx/recyclerview/widget/DiffUtil$ItemCallback;)V", "(Landroidx/recyclerview/widget/DiffUtil$ItemCallback;Ljava/util/List;)V", "(Landroidx/recyclerview/widget/AsyncDifferConfig;)V", "previousList", "currentList", "", "onCurrentListChanged", "(Ljava/util/List;Ljava/util/List;)V", "list", "submitList", "(Ljava/util/List;)V", "Ljava/lang/Runnable;", "commitCallback", "(Ljava/util/List;Ljava/lang/Runnable;)V", "", "position", "data", "set", "(ILjava/lang/Object;)V", "add", "(Ljava/lang/Object;)V", "", "collection", "addAll", "(Ljava/util/Collection;)V", "(ILjava/util/Collection;)V", "removeAt", "(I)V", "remove", "Lkotlin/ranges/IntRange;", "range", "removeAtRange", "(Lkotlin/ranges/IntRange;)V", "fromPosition", "toPosition", "swap", "(II)V", "move", "(ILjava/lang/Object;Ljava/lang/Runnable;)V", "(Ljava/lang/Object;Ljava/lang/Runnable;)V", "(Ljava/util/Collection;Ljava/lang/Runnable;)V", "(ILjava/util/Collection;Ljava/lang/Runnable;)V", "(ILjava/lang/Runnable;)V", "(Lkotlin/ranges/IntRange;Ljava/lang/Runnable;)V", "(IILjava/lang/Runnable;)V", "Landroidx/recyclerview/widget/AsyncListDiffer;", "x", "Landroidx/recyclerview/widget/AsyncListDiffer;", "mDiffer", "Landroidx/recyclerview/widget/AsyncListDiffer$ListListener;", "y", "Landroidx/recyclerview/widget/AsyncListDiffer$ListListener;", "mListener", SDKConstants.PARAM_VALUE, "getItems", "()Ljava/util/List;", "setItems", "com.github.CymChad.brvah"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseDifferAdapter<T, VH extends RecyclerView.ViewHolder> extends BaseQuickAdapter<T, VH> {

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final AsyncListDiffer<T> mDiffer;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final AsyncListDiffer.ListListener<T> mListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDifferAdapter(@NotNull AsyncDifferConfig<T> asyncDifferConfig, @NotNull List<? extends T> list) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(asyncDifferConfig, "config");
        Intrinsics.checkNotNullParameter(list, "items");
        AsyncListDiffer<T> asyncListDiffer = new AsyncListDiffer<>(new AdapterListUpdateCallback(this), asyncDifferConfig);
        this.mDiffer = asyncListDiffer;
        AsyncListDiffer.ListListener<T> listListener = new AsyncListDiffer.ListListener() { // from class: p.a
            public final void onCurrentListChanged(List list2, List list3) {
                BaseDifferAdapter.l(this.a, list2, list3);
            }
        };
        this.mListener = listListener;
        asyncListDiffer.addListListener(listListener);
        asyncListDiffer.submitList(list);
    }

    public static final void l(BaseDifferAdapter baseDifferAdapter, List list, List list2) {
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

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    public void add(@NotNull T data) {
        Intrinsics.checkNotNullParameter(data, "data");
        add(data, (Runnable) null);
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    public void addAll(@NotNull Collection<? extends T> collection) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        addAll(collection, (Runnable) null);
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    @NotNull
    public final List<T> getItems() {
        List<T> currentList = this.mDiffer.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        return currentList;
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    public void move(int fromPosition, int toPosition) {
        move(fromPosition, toPosition, null);
    }

    public void onCurrentListChanged(@NotNull List<? extends T> previousList, @NotNull List<? extends T> currentList) {
        Intrinsics.checkNotNullParameter(previousList, "previousList");
        Intrinsics.checkNotNullParameter(currentList, "currentList");
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    public void remove(@NotNull T data) {
        Intrinsics.checkNotNullParameter(data, "data");
        remove(data, null);
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    public void removeAt(int position) {
        removeAt(position, null);
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    public void removeAtRange(@NotNull IntRange range) {
        Intrinsics.checkNotNullParameter(range, "range");
        removeAtRange(range, null);
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    public void set(int position, @NotNull T data) {
        Intrinsics.checkNotNullParameter(data, "data");
        set(position, data, null);
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    public final void setItems(@NotNull List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, SDKConstants.PARAM_VALUE);
        this.mDiffer.submitList(list, (Runnable) null);
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    public void submitList(@Nullable List<? extends T> list) {
        this.mDiffer.submitList(list, (Runnable) null);
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    public void swap(int fromPosition, int toPosition) {
        swap(fromPosition, toPosition, null);
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    public void add(int position, @NotNull T data) {
        Intrinsics.checkNotNullParameter(data, "data");
        add(position, data, null);
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    public void addAll(int position, @NotNull Collection<? extends T> collection) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        addAll(position, collection, null);
    }

    public void move(int fromPosition, int toPosition, @Nullable Runnable commitCallback) {
        if ((fromPosition < 0 || fromPosition >= getItems().size()) && (toPosition < 0 || toPosition >= getItems().size())) {
            return;
        }
        List<? extends T> mutableList = CollectionsKt.toMutableList(getItems());
        mutableList.add(toPosition, mutableList.remove(fromPosition));
        submitList(mutableList, commitCallback);
    }

    public void remove(@NotNull T data, @Nullable Runnable commitCallback) {
        Intrinsics.checkNotNullParameter(data, "data");
        List<? extends T> mutableList = CollectionsKt.toMutableList(getItems());
        mutableList.remove(data);
        submitList(mutableList, commitCallback);
    }

    public void removeAt(int position, @Nullable Runnable commitCallback) {
        if (position < getItems().size()) {
            List<? extends T> mutableList = CollectionsKt.toMutableList(getItems());
            mutableList.remove(position);
            submitList(mutableList, commitCallback);
        } else {
            throw new IndexOutOfBoundsException("position: " + position + ". size:" + getItems().size());
        }
    }

    public void removeAtRange(@NotNull IntRange range, @Nullable Runnable commitCallback) {
        Intrinsics.checkNotNullParameter(range, "range");
        if (range.isEmpty()) {
            return;
        }
        if (range.getFirst() < getItems().size()) {
            int size = range.getLast() >= getItems().size() ? getItems().size() - 1 : range.getLast();
            List<? extends T> mutableList = CollectionsKt.toMutableList(getItems());
            int first = range.getFirst();
            if (first <= size) {
                while (true) {
                    mutableList.remove(size);
                    if (size == first) {
                        break;
                    } else {
                        size--;
                    }
                }
            }
            submitList(mutableList, commitCallback);
            return;
        }
        throw new IndexOutOfBoundsException("Range first position: " + range.getFirst() + " - last position: " + range.getLast() + ". size:" + getItems().size());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void set(int position, @NotNull T data, @Nullable Runnable commitCallback) {
        Intrinsics.checkNotNullParameter(data, "data");
        List<? extends T> mutableList = CollectionsKt.toMutableList(getItems());
        mutableList.set(position, data);
        submitList(mutableList, commitCallback);
    }

    public final void submitList(@Nullable List<? extends T> list, @Nullable Runnable commitCallback) {
        this.mDiffer.submitList(list, commitCallback);
    }

    public void swap(int fromPosition, int toPosition, @Nullable Runnable commitCallback) {
        if ((fromPosition < 0 || fromPosition >= getItems().size()) && (toPosition < 0 || toPosition >= getItems().size())) {
            return;
        }
        List<? extends T> mutableList = CollectionsKt.toMutableList(getItems());
        Collections.swap(mutableList, fromPosition, toPosition);
        submitList(mutableList, commitCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void add(@NotNull T data, @Nullable Runnable commitCallback) {
        Intrinsics.checkNotNullParameter(data, "data");
        List<? extends T> mutableList = CollectionsKt.toMutableList(getItems());
        mutableList.add(data);
        submitList(mutableList, commitCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void addAll(@NotNull Collection<? extends T> collection, @Nullable Runnable commitCallback) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        List<? extends T> mutableList = CollectionsKt.toMutableList(getItems());
        mutableList.addAll(collection);
        submitList(mutableList, commitCallback);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseDifferAdapter(@NotNull DiffUtil.ItemCallback<T> itemCallback) {
        this(itemCallback, CollectionsKt.emptyList());
        Intrinsics.checkNotNullParameter(itemCallback, "diffCallback");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void add(int position, @NotNull T data, @Nullable Runnable commitCallback) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (position <= getItems().size() && position >= 0) {
            List<? extends T> mutableList = CollectionsKt.toMutableList(getItems());
            mutableList.add(position, data);
            submitList(mutableList, commitCallback);
        } else {
            throw new IndexOutOfBoundsException("position: " + position + ". size:" + getItems().size());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void addAll(int position, @NotNull Collection<? extends T> collection, @Nullable Runnable commitCallback) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        if (position <= getItems().size() && position >= 0) {
            List<? extends T> mutableList = CollectionsKt.toMutableList(getItems());
            mutableList.addAll(position, collection);
            submitList(mutableList, commitCallback);
        } else {
            throw new IndexOutOfBoundsException("position: " + position + ". size:" + getItems().size());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseDifferAdapter(@NotNull DiffUtil.ItemCallback<T> itemCallback, @NotNull List<? extends T> list) {
        Intrinsics.checkNotNullParameter(itemCallback, "diffCallback");
        Intrinsics.checkNotNullParameter(list, "items");
        AsyncDifferConfig asyncDifferConfigBuild = new AsyncDifferConfig.Builder(itemCallback).build();
        Intrinsics.checkNotNullExpressionValue(asyncDifferConfigBuild, "build(...)");
        this(asyncDifferConfigBuild, list);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseDifferAdapter(@NotNull AsyncDifferConfig<T> asyncDifferConfig) {
        this(asyncDifferConfig, CollectionsKt.emptyList());
        Intrinsics.checkNotNullParameter(asyncDifferConfig, "config");
    }
}
