package com.yanzhenjie.recyclerview.widget;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class BorderItemDecoration extends RecyclerView.ItemDecoration {
    public final int a;
    public final int b;
    public final Drawer c;

    public BorderItemDecoration(@ColorInt int i) {
        this(i, 4, 4);
    }

    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        int i = this.a;
        int i2 = this.b;
        rect.set(i, i2, i, i2);
    }

    public void onDraw(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        canvas.save();
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        int childCount = layoutManager.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = layoutManager.getChildAt(i);
            this.c.b(childAt, canvas);
            this.c.d(childAt, canvas);
            this.c.c(childAt, canvas);
            this.c.a(childAt, canvas);
        }
        canvas.restore();
    }

    public BorderItemDecoration(@ColorInt int i, int i2, int i3) {
        int iRound = Math.round(i2 / 2.0f);
        this.a = iRound;
        int iRound2 = Math.round(i3 / 2.0f);
        this.b = iRound2;
        this.c = new ColorDrawer(i, iRound, iRound2);
    }
}
