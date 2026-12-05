package com.yanzhenjie.recyclerview.touch;

import androidx.recyclerview.widget.ItemTouchHelper;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class DefaultItemTouchHelper extends ItemTouchHelper {
    public ItemTouchHelperCallback a;

    public DefaultItemTouchHelper() {
        this(new ItemTouchHelperCallback());
    }

    public OnItemMoveListener getOnItemMoveListener() {
        return this.a.a();
    }

    public OnItemMovementListener getOnItemMovementListener() {
        return this.a.b();
    }

    public OnItemStateChangedListener getOnItemStateChangedListener() {
        return this.a.c();
    }

    public boolean isItemViewSwipeEnabled() {
        return this.a.isItemViewSwipeEnabled();
    }

    public boolean isLongPressDragEnabled() {
        return this.a.isLongPressDragEnabled();
    }

    public void setItemViewSwipeEnabled(boolean z) {
        this.a.d(z);
    }

    public void setLongPressDragEnabled(boolean z) {
        this.a.e(z);
    }

    public void setOnItemMoveListener(OnItemMoveListener onItemMoveListener) {
        this.a.f(onItemMoveListener);
    }

    public void setOnItemMovementListener(OnItemMovementListener onItemMovementListener) {
        this.a.g(onItemMovementListener);
    }

    public void setOnItemStateChangedListener(OnItemStateChangedListener onItemStateChangedListener) {
        this.a.h(onItemStateChangedListener);
    }

    public DefaultItemTouchHelper(ItemTouchHelperCallback itemTouchHelperCallback) {
        super(itemTouchHelperCallback);
        this.a = itemTouchHelperCallback;
    }
}
