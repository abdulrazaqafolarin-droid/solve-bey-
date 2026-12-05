package com.yanzhenjie.recyclerview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.collection.SparseArrayCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.yanzhenjie.recyclerview.x.R;
import java.lang.reflect.Field;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
class AdapterWrapper extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public SparseArrayCompat<View> i = new SparseArrayCompat<>();
    public SparseArrayCompat<View> j = new SparseArrayCompat<>();
    public RecyclerView.Adapter k;
    public LayoutInflater l;
    public SwipeMenuCreator m;
    public OnItemMenuClickListener n;
    public OnItemClickListener o;
    public OnItemLongClickListener p;

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public ViewHolder(View view) {
            super(view);
        }
    }

    public AdapterWrapper(Context context, RecyclerView.Adapter adapter) {
        this.l = LayoutInflater.from(context);
        this.k = adapter;
    }

    public void c(View view) {
        this.j.put(h() + 200000, view);
    }

    public void d(View view) {
        c(view);
        notifyItemInserted(((i() + g()) + h()) - 1);
    }

    public void e(View view) {
        this.i.put(i() + 100000, view);
    }

    public void f(View view) {
        e(view);
        notifyItemInserted(i() - 1);
    }

    public final int g() {
        return this.k.getItemCount();
    }

    public int getItemCount() {
        return i() + g() + h();
    }

    public long getItemId(int i) {
        if (n(i)) {
            return (-i) - 1;
        }
        return this.k.getItemId(i - i());
    }

    public int getItemViewType(int i) {
        if (m(i)) {
            return this.i.keyAt(i);
        }
        return l(i) ? this.j.keyAt((i - i()) - g()) : this.k.getItemViewType(i - i());
    }

    public int h() {
        return this.j.size();
    }

    public int i() {
        return this.i.size();
    }

    public RecyclerView.Adapter j() {
        return this.k;
    }

    public final Class<?> k(Class<?> cls) {
        Class<? super Object> superclass = cls.getSuperclass();
        return (superclass == null || superclass.equals(Object.class)) ? cls : k(superclass);
    }

    public boolean l(int i) {
        return i >= i() + g();
    }

    public boolean m(int i) {
        return i >= 0 && i < i();
    }

    public boolean n(int i) {
        return m(i) || l(i);
    }

    public boolean o(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof ViewHolder) {
            return true;
        }
        return n(viewHolder.getAdapterPosition());
    }

    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        this.k.onAttachedToRecyclerView(recyclerView);
        GridLayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            final GridLayoutManager gridLayoutManager = layoutManager;
            final GridLayoutManager.SpanSizeLookup spanSizeLookup = gridLayoutManager.getSpanSizeLookup();
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.yanzhenjie.recyclerview.AdapterWrapper.3
                public int getSpanSize(int i) {
                    if (AdapterWrapper.this.n(i)) {
                        return gridLayoutManager.getSpanCount();
                    }
                    GridLayoutManager.SpanSizeLookup spanSizeLookup2 = spanSizeLookup;
                    if (spanSizeLookup2 != null) {
                        return spanSizeLookup2.getSpanSize(i);
                    }
                    return 1;
                }
            });
        }
    }

    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
    }

    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View view = (View) this.i.get(i);
        if (view != null) {
            return new ViewHolder(view);
        }
        View view2 = (View) this.j.get(i);
        if (view2 != null) {
            return new ViewHolder(view2);
        }
        final RecyclerView.ViewHolder viewHolderOnCreateViewHolder = this.k.onCreateViewHolder(viewGroup, i);
        if (this.o != null) {
            viewHolderOnCreateViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.yanzhenjie.recyclerview.AdapterWrapper.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    AdapterWrapper.this.o.onItemClick(view3, viewHolderOnCreateViewHolder.getAdapterPosition());
                }
            });
        }
        if (this.p != null) {
            viewHolderOnCreateViewHolder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.yanzhenjie.recyclerview.AdapterWrapper.2
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view3) {
                    AdapterWrapper.this.p.onItemLongClick(view3, viewHolderOnCreateViewHolder.getAdapterPosition());
                    return true;
                }
            });
        }
        if (this.m == null) {
            return viewHolderOnCreateViewHolder;
        }
        View viewInflate = this.l.inflate(R.layout.x_recycler_view_item, viewGroup, false);
        ((ViewGroup) viewInflate.findViewById(R.id.swipe_content)).addView(viewHolderOnCreateViewHolder.itemView);
        try {
            Field declaredField = k(viewHolderOnCreateViewHolder.getClass()).getDeclaredField("itemView");
            if (!declaredField.isAccessible()) {
                declaredField.setAccessible(true);
            }
            declaredField.set(viewHolderOnCreateViewHolder, viewInflate);
        } catch (Exception unused) {
        }
        return viewHolderOnCreateViewHolder;
    }

    public void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
        this.k.onDetachedFromRecyclerView(recyclerView);
    }

    public boolean onFailedToRecycleView(@NonNull RecyclerView.ViewHolder viewHolder) {
        if (o(viewHolder)) {
            return false;
        }
        return this.k.onFailedToRecycleView(viewHolder);
    }

    public void onViewAttachedToWindow(@NonNull RecyclerView.ViewHolder viewHolder) {
        if (!o(viewHolder)) {
            this.k.onViewAttachedToWindow(viewHolder);
            return;
        }
        StaggeredGridLayoutManager.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            layoutParams.setFullSpan(true);
        }
    }

    public void onViewDetachedFromWindow(@NonNull RecyclerView.ViewHolder viewHolder) {
        if (o(viewHolder)) {
            return;
        }
        this.k.onViewDetachedFromWindow(viewHolder);
    }

    public void onViewRecycled(@NonNull RecyclerView.ViewHolder viewHolder) {
        if (o(viewHolder)) {
            return;
        }
        this.k.onViewRecycled(viewHolder);
    }

    public void p(View view) {
        int iIndexOfValue = this.j.indexOfValue(view);
        if (iIndexOfValue == -1) {
            return;
        }
        this.j.removeAt(iIndexOfValue);
        notifyItemRemoved(i() + g() + iIndexOfValue);
    }

    public void q(View view) {
        int iIndexOfValue = this.i.indexOfValue(view);
        if (iIndexOfValue == -1) {
            return;
        }
        this.i.removeAt(iIndexOfValue);
        notifyItemRemoved(iIndexOfValue);
    }

    public void r(OnItemClickListener onItemClickListener) {
        this.o = onItemClickListener;
    }

    public void registerAdapterDataObserver(@NonNull RecyclerView.AdapterDataObserver adapterDataObserver) {
        super.registerAdapterDataObserver(adapterDataObserver);
    }

    public void s(OnItemLongClickListener onItemLongClickListener) {
        this.p = onItemLongClickListener;
    }

    public final void setHasStableIds(boolean z) {
        super.setHasStableIds(z);
    }

    public void t(OnItemMenuClickListener onItemMenuClickListener) {
        this.n = onItemMenuClickListener;
    }

    public void u(SwipeMenuCreator swipeMenuCreator) {
        this.m = swipeMenuCreator;
    }

    public void unregisterAdapterDataObserver(@NonNull RecyclerView.AdapterDataObserver adapterDataObserver) {
        super.unregisterAdapterDataObserver(adapterDataObserver);
    }

    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i, @NonNull List<Object> list) {
        if (o(viewHolder)) {
            return;
        }
        View view = viewHolder.itemView;
        int i2 = i - i();
        if ((view instanceof SwipeMenuLayout) && this.m != null) {
            SwipeMenuLayout swipeMenuLayout = (SwipeMenuLayout) view;
            SwipeMenu swipeMenu = new SwipeMenu(swipeMenuLayout);
            SwipeMenu swipeMenu2 = new SwipeMenu(swipeMenuLayout);
            this.m.onCreateMenu(swipeMenu, swipeMenu2, i2);
            SwipeMenuView swipeMenuView = (SwipeMenuView) swipeMenuLayout.getChildAt(0);
            if (swipeMenu.hasMenuItems()) {
                swipeMenuView.setOrientation(swipeMenu.getOrientation());
                swipeMenuView.createMenu(viewHolder, swipeMenu, swipeMenuLayout, 1, this.n);
            } else if (swipeMenuView.getChildCount() > 0) {
                swipeMenuView.removeAllViews();
            }
            SwipeMenuView swipeMenuView2 = (SwipeMenuView) swipeMenuLayout.getChildAt(2);
            if (swipeMenu2.hasMenuItems()) {
                swipeMenuView2.setOrientation(swipeMenu2.getOrientation());
                swipeMenuView2.createMenu(viewHolder, swipeMenu2, swipeMenuLayout, -1, this.n);
            } else if (swipeMenuView2.getChildCount() > 0) {
                swipeMenuView2.removeAllViews();
            }
        }
        this.k.onBindViewHolder(viewHolder, i2, list);
    }
}
