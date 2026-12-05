package com.yanzhenjie.recyclerview.touch;

import android.graphics.Canvas;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
class ItemTouchHelperCallback extends ItemTouchHelper.Callback {
    public OnItemMovementListener a;
    public OnItemMoveListener b;
    public OnItemStateChangedListener c;
    public boolean d;
    public boolean e;

    public OnItemMoveListener a() {
        return this.b;
    }

    public OnItemMovementListener b() {
        return this.a;
    }

    public OnItemStateChangedListener c() {
        return this.c;
    }

    public void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        super.clearView(recyclerView, viewHolder);
        OnItemStateChangedListener onItemStateChangedListener = this.c;
        if (onItemStateChangedListener != null) {
            onItemStateChangedListener.onSelectedChanged(viewHolder, 0);
        }
    }

    public void d(boolean z) {
        this.d = z;
    }

    public void e(boolean z) {
        this.e = z;
    }

    public void f(OnItemMoveListener onItemMoveListener) {
        this.b = onItemMoveListener;
    }

    public void g(OnItemMovementListener onItemMovementListener) {
        this.a = onItemMovementListener;
    }

    public int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        OnItemMovementListener onItemMovementListener = this.a;
        if (onItemMovementListener != null) {
            return ItemTouchHelper.Callback.makeMovementFlags(onItemMovementListener.onDragFlags(recyclerView, viewHolder), this.a.onSwipeFlags(recyclerView, viewHolder));
        }
        LinearLayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            return layoutManager.getOrientation() == 0 ? ItemTouchHelper.Callback.makeMovementFlags(15, 3) : ItemTouchHelper.Callback.makeMovementFlags(15, 12);
        }
        if (layoutManager instanceof LinearLayoutManager) {
            return layoutManager.getOrientation() == 0 ? ItemTouchHelper.Callback.makeMovementFlags(12, 3) : ItemTouchHelper.Callback.makeMovementFlags(3, 12);
        }
        return ItemTouchHelper.Callback.makeMovementFlags(0, 0);
    }

    public void h(OnItemStateChangedListener onItemStateChangedListener) {
        this.c = onItemStateChangedListener;
    }

    public boolean isItemViewSwipeEnabled() {
        return this.d;
    }

    public boolean isLongPressDragEnabled() {
        return this.e;
    }

    public void onChildDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f, float f2, int i, boolean z) {
        float fAbs;
        int width;
        if (i == 1) {
            LinearLayoutManager layoutManager = recyclerView.getLayoutManager();
            float f3 = 1.0f;
            if (layoutManager instanceof LinearLayoutManager) {
                int orientation = layoutManager.getOrientation();
                if (orientation == 0) {
                    fAbs = Math.abs(f2);
                    width = viewHolder.itemView.getHeight();
                } else if (orientation == 1) {
                    fAbs = Math.abs(f);
                    width = viewHolder.itemView.getWidth();
                }
                f3 = 1.0f - (fAbs / width);
            }
            viewHolder.itemView.setAlpha(f3);
        }
        super.onChildDraw(canvas, recyclerView, viewHolder, f, f2, i, z);
    }

    public boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        OnItemMoveListener onItemMoveListener = this.b;
        if (onItemMoveListener != null) {
            return onItemMoveListener.onItemMove(viewHolder, viewHolder2);
        }
        return false;
    }

    public void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i) {
        super.onSelectedChanged(viewHolder, i);
        OnItemStateChangedListener onItemStateChangedListener = this.c;
        if (onItemStateChangedListener == null || i == 0) {
            return;
        }
        onItemStateChangedListener.onSelectedChanged(viewHolder, i);
    }

    public void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
        OnItemMoveListener onItemMoveListener = this.b;
        if (onItemMoveListener != null) {
            onItemMoveListener.onItemDismiss(viewHolder);
        }
    }
}
