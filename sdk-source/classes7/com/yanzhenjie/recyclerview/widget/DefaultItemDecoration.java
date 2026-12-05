package com.yanzhenjie.recyclerview.widget;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class DefaultItemDecoration extends RecyclerView.ItemDecoration {
    public final int a;
    public final int b;
    public final Drawer c;

    public DefaultItemDecoration(@ColorInt int i) {
        this(i, 4, 4);
    }

    public final void a(Canvas canvas, View view, int i, int i2, int i3) {
        boolean zF = f(0, i, i2, i3);
        boolean zH = h(0, i, i2, i3);
        boolean zE = e(0, i, i2, i3);
        boolean zG = g(0, i, i2, i3);
        if (i2 == 1) {
            if (zF && zG) {
                return;
            }
            if (zE) {
                this.c.c(view, canvas);
                return;
            } else if (zG) {
                this.c.b(view, canvas);
                return;
            } else {
                this.c.b(view, canvas);
                this.c.c(view, canvas);
                return;
            }
        }
        if (zE && zF) {
            this.c.c(view, canvas);
            this.c.a(view, canvas);
            return;
        }
        if (zE && zH) {
            this.c.d(view, canvas);
            this.c.c(view, canvas);
            return;
        }
        if (zG && zF) {
            this.c.b(view, canvas);
            this.c.a(view, canvas);
            return;
        }
        if (zG && zH) {
            this.c.b(view, canvas);
            this.c.d(view, canvas);
            return;
        }
        if (zE) {
            this.c.d(view, canvas);
            this.c.c(view, canvas);
            this.c.a(view, canvas);
            return;
        }
        if (zG) {
            this.c.b(view, canvas);
            this.c.d(view, canvas);
            this.c.a(view, canvas);
        } else if (zF) {
            this.c.b(view, canvas);
            this.c.c(view, canvas);
            this.c.a(view, canvas);
        } else if (zH) {
            this.c.b(view, canvas);
            this.c.d(view, canvas);
            this.c.c(view, canvas);
        } else {
            this.c.b(view, canvas);
            this.c.d(view, canvas);
            this.c.c(view, canvas);
            this.c.a(view, canvas);
        }
    }

    public final void b(Canvas canvas, View view, int i, int i2, int i3) {
        boolean zF = f(1, i, i2, i3);
        boolean zH = h(1, i, i2, i3);
        boolean zE = e(1, i, i2, i3);
        boolean zG = g(1, i, i2, i3);
        if (i2 == 1) {
            if (zF && zH) {
                return;
            }
            if (zF) {
                this.c.a(view, canvas);
                return;
            } else if (zH) {
                this.c.d(view, canvas);
                return;
            } else {
                this.c.d(view, canvas);
                this.c.a(view, canvas);
                return;
            }
        }
        if (zF && zE) {
            this.c.c(view, canvas);
            this.c.a(view, canvas);
            return;
        }
        if (zF && zG) {
            this.c.b(view, canvas);
            this.c.a(view, canvas);
            return;
        }
        if (zH && zE) {
            this.c.d(view, canvas);
            this.c.c(view, canvas);
            return;
        }
        if (zH && zG) {
            this.c.b(view, canvas);
            this.c.d(view, canvas);
            return;
        }
        if (zF) {
            this.c.b(view, canvas);
            this.c.c(view, canvas);
            this.c.a(view, canvas);
            return;
        }
        if (zH) {
            this.c.b(view, canvas);
            this.c.d(view, canvas);
            this.c.c(view, canvas);
        } else if (zE) {
            this.c.d(view, canvas);
            this.c.c(view, canvas);
            this.c.a(view, canvas);
        } else if (zG) {
            this.c.b(view, canvas);
            this.c.d(view, canvas);
            this.c.a(view, canvas);
        } else {
            this.c.b(view, canvas);
            this.c.d(view, canvas);
            this.c.c(view, canvas);
            this.c.a(view, canvas);
        }
    }

    public final int c(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).getOrientation();
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            return ((StaggeredGridLayoutManager) layoutManager).getOrientation();
        }
        return 1;
    }

    public final int d(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof GridLayoutManager) {
            return ((GridLayoutManager) layoutManager).getSpanCount();
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            return ((StaggeredGridLayoutManager) layoutManager).getSpanCount();
        }
        return 1;
    }

    public final boolean e(int i, int i2, int i3, int i4) {
        if (i == 1) {
            return i3 == 1 || i2 % i3 == 0;
        }
        return i2 < i3;
    }

    public final boolean f(int i, int i2, int i3, int i4) {
        if (i == 1) {
            return i2 < i3;
        }
        return i3 == 1 || i2 % i3 == 0;
    }

    public final boolean g(int i, int i2, int i3, int i4) {
        if (i == 1) {
            return i3 == 1 || (i2 + 1) % i3 == 0;
        }
        if (i3 == 1) {
            return i2 + 1 == i4;
        }
        int i5 = i4 % i3;
        int i6 = ((i4 - i5) / i3) + (i5 > 0 ? 1 : 0);
        int i7 = i2 + 1;
        int i8 = i7 % i3;
        if (i8 == 0) {
            return i6 == i7 / i3;
        }
        return i6 == ((i7 - i8) / i3) + 1;
    }

    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (!(layoutManager instanceof LinearLayoutManager)) {
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                int i = this.a;
                int i2 = this.b;
                rect.set(i, i2, i, i2);
                return;
            }
            return;
        }
        int iC = c(layoutManager);
        int childLayoutPosition = recyclerView.getChildLayoutPosition(view);
        int iD = d(layoutManager);
        int itemCount = layoutManager.getItemCount();
        if (iC == 1) {
            j(rect, childLayoutPosition, iD, itemCount);
        } else {
            i(rect, childLayoutPosition, iD, itemCount);
        }
    }

    public final boolean h(int i, int i2, int i3, int i4) {
        if (i != 1) {
            return i3 == 1 || (i2 + 1) % i3 == 0;
        }
        if (i3 == 1) {
            return i2 + 1 == i4;
        }
        int i5 = i4 % i3;
        int i6 = ((i4 - i5) / i3) + (i5 > 0 ? 1 : 0);
        int i7 = i2 + 1;
        int i8 = i7 % i3;
        if (i8 == 0) {
            return i6 == i7 / i3;
        }
        return i6 == ((i7 - i8) / i3) + 1;
    }

    public final void i(Rect rect, int i, int i2, int i3) {
        boolean zF = f(0, i, i2, i3);
        boolean zH = h(0, i, i2, i3);
        boolean zE = e(0, i, i2, i3);
        boolean zG = g(0, i, i2, i3);
        if (i2 == 1) {
            if (zE && zG) {
                rect.set(0, 0, 0, 0);
                return;
            }
            if (zE) {
                rect.set(0, 0, this.a, 0);
                return;
            } else if (zG) {
                rect.set(this.a, 0, 0, 0);
                return;
            } else {
                int i4 = this.a;
                rect.set(i4, 0, i4, 0);
                return;
            }
        }
        if (zE && zF) {
            rect.set(0, 0, this.a, this.b);
            return;
        }
        if (zE && zH) {
            rect.set(0, this.b, this.a, 0);
            return;
        }
        if (zG && zF) {
            rect.set(this.a, 0, 0, this.b);
            return;
        }
        if (zG && zH) {
            rect.set(this.a, this.b, 0, 0);
            return;
        }
        if (zE) {
            int i5 = this.b;
            rect.set(0, i5, this.a, i5);
            return;
        }
        if (zG) {
            int i6 = this.a;
            int i7 = this.b;
            rect.set(i6, i7, 0, i7);
        } else if (zF) {
            int i8 = this.a;
            rect.set(i8, 0, i8, this.b);
        } else if (zH) {
            int i9 = this.a;
            rect.set(i9, this.b, i9, 0);
        } else {
            int i10 = this.a;
            int i11 = this.b;
            rect.set(i10, i11, i10, i11);
        }
    }

    public final void j(Rect rect, int i, int i2, int i3) {
        boolean zF = f(1, i, i2, i3);
        boolean zH = h(1, i, i2, i3);
        boolean zE = e(1, i, i2, i3);
        boolean zG = g(1, i, i2, i3);
        if (i2 == 1) {
            if (zF && zH) {
                rect.set(0, 0, 0, 0);
                return;
            }
            if (zF) {
                rect.set(0, 0, 0, this.b);
                return;
            } else if (zH) {
                rect.set(0, this.b, 0, 0);
                return;
            } else {
                int i4 = this.b;
                rect.set(0, i4, 0, i4);
                return;
            }
        }
        if (zF && zE) {
            rect.set(0, 0, this.a, this.b);
            return;
        }
        if (zF && zG) {
            rect.set(this.a, 0, 0, this.b);
            return;
        }
        if (zH && zE) {
            rect.set(0, this.b, this.a, 0);
            return;
        }
        if (zH && zG) {
            rect.set(this.a, this.b, 0, 0);
            return;
        }
        if (zF) {
            int i5 = this.a;
            rect.set(i5, 0, i5, this.b);
            return;
        }
        if (zH) {
            int i6 = this.a;
            rect.set(i6, this.b, i6, 0);
            return;
        }
        if (zE) {
            int i7 = this.b;
            rect.set(0, i7, this.a, i7);
        } else if (zG) {
            int i8 = this.a;
            int i9 = this.b;
            rect.set(i8, i9, 0, i9);
        } else {
            int i10 = this.a;
            int i11 = this.b;
            rect.set(i10, i11, i10, i11);
        }
    }

    public void onDraw(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        int iC = c(layoutManager);
        int iD = d(layoutManager);
        int childCount = layoutManager.getChildCount();
        if (layoutManager instanceof LinearLayoutManager) {
            canvas.save();
            for (int i = 0; i < childCount; i++) {
                View childAt = layoutManager.getChildAt(i);
                int childLayoutPosition = recyclerView.getChildLayoutPosition(childAt);
                if (iC == 1) {
                    b(canvas, childAt, childLayoutPosition, iD, childCount);
                } else {
                    a(canvas, childAt, childLayoutPosition, iD, childCount);
                }
            }
            canvas.restore();
            return;
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            canvas.save();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt2 = layoutManager.getChildAt(i2);
                this.c.b(childAt2, canvas);
                this.c.d(childAt2, canvas);
                this.c.c(childAt2, canvas);
                this.c.a(childAt2, canvas);
            }
            canvas.restore();
        }
    }

    public DefaultItemDecoration(@ColorInt int i, int i2, int i3) {
        int iRound = Math.round(i2 / 2.0f);
        this.a = iRound;
        int iRound2 = Math.round(i3 / 2.0f);
        this.b = iRound2;
        this.c = new ColorDrawer(i, iRound, iRound2);
    }
}
