package com.yanzhenjie.recyclerview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.yanzhenjie.recyclerview.touch.DefaultItemTouchHelper;
import com.yanzhenjie.recyclerview.touch.OnItemMoveListener;
import com.yanzhenjie.recyclerview.touch.OnItemMovementListener;
import com.yanzhenjie.recyclerview.touch.OnItemStateChangedListener;
import com.yanzhenjie.recyclerview.widget.DefaultLoadMoreView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class SwipeRecyclerView extends RecyclerView {
    public static final int LEFT_DIRECTION = 1;
    public static final int RIGHT_DIRECTION = -1;
    public int a;
    public int b;
    public boolean c;
    public DefaultItemTouchHelper d;
    public SwipeMenuCreator e;
    public OnItemMenuClickListener f;
    public OnItemClickListener g;
    public OnItemLongClickListener h;
    public AdapterWrapper i;
    public boolean j;
    public List<Integer> k;
    public RecyclerView.AdapterDataObserver l;
    public List<View> m;
    protected SwipeMenuLayout mOldSwipedLayout;
    protected int mOldTouchedPosition;
    protected int mScaleTouchSlop;
    public List<View> n;
    public int o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public LoadMoreView u;
    public LoadMoreListener v;

    @Retention(RetentionPolicy.SOURCE)
    public @interface DirectionMode {
    }

    public static class ItemClickListener implements OnItemClickListener {
        public SwipeRecyclerView a;
        public OnItemClickListener b;

        public ItemClickListener(SwipeRecyclerView swipeRecyclerView, OnItemClickListener onItemClickListener) {
            this.a = swipeRecyclerView;
            this.b = onItemClickListener;
        }

        @Override // com.yanzhenjie.recyclerview.OnItemClickListener
        public void onItemClick(View view, int i) {
            int headerCount = i - this.a.getHeaderCount();
            if (headerCount >= 0) {
                this.b.onItemClick(view, headerCount);
            }
        }
    }

    public static class ItemLongClickListener implements OnItemLongClickListener {
        public SwipeRecyclerView a;
        public OnItemLongClickListener b;

        public ItemLongClickListener(SwipeRecyclerView swipeRecyclerView, OnItemLongClickListener onItemLongClickListener) {
            this.a = swipeRecyclerView;
            this.b = onItemLongClickListener;
        }

        @Override // com.yanzhenjie.recyclerview.OnItemLongClickListener
        public void onItemLongClick(View view, int i) {
            int headerCount = i - this.a.getHeaderCount();
            if (headerCount >= 0) {
                this.b.onItemLongClick(view, headerCount);
            }
        }
    }

    public static class ItemMenuClickListener implements OnItemMenuClickListener {
        public SwipeRecyclerView a;
        public OnItemMenuClickListener b;

        public ItemMenuClickListener(SwipeRecyclerView swipeRecyclerView, OnItemMenuClickListener onItemMenuClickListener) {
            this.a = swipeRecyclerView;
            this.b = onItemMenuClickListener;
        }

        @Override // com.yanzhenjie.recyclerview.OnItemMenuClickListener
        public void onItemClick(SwipeMenuBridge swipeMenuBridge, int i) {
            int headerCount = i - this.a.getHeaderCount();
            if (headerCount >= 0) {
                this.b.onItemClick(swipeMenuBridge, headerCount);
            }
        }
    }

    public interface LoadMoreListener {
        void onLoadMore();
    }

    public interface LoadMoreView {
        void onLoadError(int i, String str);

        void onLoadFinish(boolean z, boolean z2);

        void onLoading();

        void onWaitToLoadMore(LoadMoreListener loadMoreListener);
    }

    public SwipeRecyclerView(Context context) {
        this(context, null);
    }

    public void addFooterView(View view) {
        this.n.add(view);
        AdapterWrapper adapterWrapper = this.i;
        if (adapterWrapper != null) {
            adapterWrapper.d(view);
        }
    }

    public void addHeaderView(View view) {
        this.m.add(view);
        AdapterWrapper adapterWrapper = this.i;
        if (adapterWrapper != null) {
            adapterWrapper.f(view);
        }
    }

    public final void b(String str) {
        if (this.i != null) {
            throw new IllegalStateException(str);
        }
    }

    public final void c() {
        if (this.r) {
            return;
        }
        if (!this.q) {
            LoadMoreView loadMoreView = this.u;
            if (loadMoreView != null) {
                loadMoreView.onWaitToLoadMore(this.v);
                return;
            }
            return;
        }
        if (this.p || this.s || !this.t) {
            return;
        }
        this.p = true;
        LoadMoreView loadMoreView2 = this.u;
        if (loadMoreView2 != null) {
            loadMoreView2.onLoading();
        }
        LoadMoreListener loadMoreListener = this.v;
        if (loadMoreListener != null) {
            loadMoreListener.onLoadMore();
        }
    }

    public final View d(View view) {
        if (view instanceof SwipeMenuLayout) {
            return view;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        while (!arrayList.isEmpty()) {
            View view2 = (View) arrayList.remove(0);
            if (view2 instanceof ViewGroup) {
                if (view2 instanceof SwipeMenuLayout) {
                    return view2;
                }
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    arrayList.add(viewGroup.getChildAt(i));
                }
            }
        }
        return view;
    }

    public final boolean e(int i, int i2, boolean z) {
        int i3 = this.a - i;
        int i4 = this.b - i2;
        if (Math.abs(i3) > this.mScaleTouchSlop && Math.abs(i3) > Math.abs(i4)) {
            return false;
        }
        if (Math.abs(i4) >= this.mScaleTouchSlop || Math.abs(i3) >= this.mScaleTouchSlop) {
            return z;
        }
        return false;
    }

    public final void f() {
        if (this.d == null) {
            DefaultItemTouchHelper defaultItemTouchHelper = new DefaultItemTouchHelper();
            this.d = defaultItemTouchHelper;
            defaultItemTouchHelper.attachToRecyclerView(this);
        }
    }

    public int getFooterCount() {
        AdapterWrapper adapterWrapper = this.i;
        if (adapterWrapper == null) {
            return 0;
        }
        return adapterWrapper.h();
    }

    public int getHeaderCount() {
        AdapterWrapper adapterWrapper = this.i;
        if (adapterWrapper == null) {
            return 0;
        }
        return adapterWrapper.i();
    }

    public int getItemViewType(int i) {
        AdapterWrapper adapterWrapper = this.i;
        if (adapterWrapper == null) {
            return 0;
        }
        return adapterWrapper.getItemViewType(i);
    }

    public RecyclerView.Adapter getOriginAdapter() {
        AdapterWrapper adapterWrapper = this.i;
        if (adapterWrapper == null) {
            return null;
        }
        return adapterWrapper.j();
    }

    public boolean isItemViewSwipeEnabled() {
        f();
        return this.d.isItemViewSwipeEnabled();
    }

    public boolean isLongPressDragEnabled() {
        f();
        return this.d.isLongPressDragEnabled();
    }

    public boolean isSwipeItemMenuEnabled() {
        return this.j;
    }

    public void loadMoreError(int i, String str) {
        this.p = false;
        this.r = true;
        LoadMoreView loadMoreView = this.u;
        if (loadMoreView != null) {
            loadMoreView.onLoadError(i, str);
        }
    }

    public final void loadMoreFinish(boolean z, boolean z2) {
        this.p = false;
        this.r = false;
        this.s = z;
        this.t = z2;
        LoadMoreView loadMoreView = this.u;
        if (loadMoreView != null) {
            loadMoreView.onLoadFinish(z, z2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0042  */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        SwipeMenuLayout swipeMenuLayout;
        boolean z;
        SwipeMenuLayout swipeMenuLayout2;
        ViewParent parent;
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        if (this.c || this.e == null) {
            return zOnInterceptTouchEvent;
        }
        boolean z2 = true;
        if (motionEvent.getPointerCount() > 1) {
            return true;
        }
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int childAdapterPosition = getChildAdapterPosition(findChildViewUnder(x, y));
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(childAdapterPosition);
        if (viewHolderFindViewHolderForAdapterPosition != null) {
            View viewD = d(viewHolderFindViewHolderForAdapterPosition.itemView);
            if (viewD instanceof SwipeMenuLayout) {
                swipeMenuLayout = (SwipeMenuLayout) viewD;
            } else {
                swipeMenuLayout = null;
            }
        } else {
            swipeMenuLayout = null;
        }
        boolean z3 = this.j && !this.k.contains(Integer.valueOf(childAdapterPosition));
        if (swipeMenuLayout != null) {
            swipeMenuLayout.setSwipeEnable(z3);
        }
        if (!z3) {
            return zOnInterceptTouchEvent;
        }
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    zOnInterceptTouchEvent = e(x, y, zOnInterceptTouchEvent);
                    if (this.mOldSwipedLayout == null || (parent = getParent()) == null) {
                        return zOnInterceptTouchEvent;
                    }
                    int i = this.a - x;
                    boolean z4 = i > 0 && (this.mOldSwipedLayout.hasRightMenu() || this.mOldSwipedLayout.isLeftCompleteOpen());
                    boolean z5 = i < 0 && (this.mOldSwipedLayout.hasLeftMenu() || this.mOldSwipedLayout.isRightCompleteOpen());
                    if (!z4 && !z5) {
                        z2 = false;
                    }
                    parent.requestDisallowInterceptTouchEvent(z2);
                } else if (action != 3) {
                    return zOnInterceptTouchEvent;
                }
            }
            return e(x, y, zOnInterceptTouchEvent);
        }
        this.a = x;
        this.b = y;
        if (childAdapterPosition == this.mOldTouchedPosition || (swipeMenuLayout2 = this.mOldSwipedLayout) == null || !swipeMenuLayout2.isMenuOpen()) {
            z = false;
        } else {
            this.mOldSwipedLayout.smoothCloseMenu();
            z = true;
        }
        if (z) {
            this.mOldSwipedLayout = null;
            this.mOldTouchedPosition = -1;
            return z;
        }
        if (swipeMenuLayout == null) {
            return z;
        }
        this.mOldSwipedLayout = swipeMenuLayout;
        this.mOldTouchedPosition = childAdapterPosition;
        return z;
    }

    public void onScrollStateChanged(int i) {
        this.o = i;
    }

    public void onScrolled(int i, int i2) {
        LinearLayoutManager layoutManager = getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = layoutManager;
            int itemCount = layoutManager.getItemCount();
            if (itemCount > 0 && itemCount == linearLayoutManager.findLastVisibleItemPosition() + 1) {
                int i3 = this.o;
                if (i3 == 1 || i3 == 2) {
                    c();
                    return;
                }
                return;
            }
            return;
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            int itemCount2 = layoutManager.getItemCount();
            if (itemCount2 <= 0) {
                return;
            }
            int[] iArrFindLastCompletelyVisibleItemPositions = staggeredGridLayoutManager.findLastCompletelyVisibleItemPositions((int[]) null);
            if (itemCount2 == iArrFindLastCompletelyVisibleItemPositions[iArrFindLastCompletelyVisibleItemPositions.length - 1] + 1) {
                int i4 = this.o;
                if (i4 == 1 || i4 == 2) {
                    c();
                }
            }
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        SwipeMenuLayout swipeMenuLayout;
        if (motionEvent.getAction() == 2 && (swipeMenuLayout = this.mOldSwipedLayout) != null && swipeMenuLayout.isMenuOpen()) {
            this.mOldSwipedLayout.smoothCloseMenu();
        }
        return super.onTouchEvent(motionEvent);
    }

    public void removeFooterView(View view) {
        this.n.remove(view);
        AdapterWrapper adapterWrapper = this.i;
        if (adapterWrapper != null) {
            adapterWrapper.p(view);
        }
    }

    public void removeHeaderView(View view) {
        this.m.remove(view);
        AdapterWrapper adapterWrapper = this.i;
        if (adapterWrapper != null) {
            adapterWrapper.q(view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setAdapter(RecyclerView.Adapter adapter) {
        AdapterWrapper adapterWrapper = this.i;
        if (adapterWrapper != null) {
            adapterWrapper.j().unregisterAdapterDataObserver(this.l);
        }
        if (adapter == null) {
            this.i = null;
        } else {
            adapter.registerAdapterDataObserver(this.l);
            AdapterWrapper adapterWrapper2 = new AdapterWrapper(getContext(), adapter);
            this.i = adapterWrapper2;
            adapterWrapper2.r(this.g);
            this.i.s(this.h);
            this.i.u(this.e);
            this.i.t(this.f);
            if (this.m.size() > 0) {
                Iterator<View> it = this.m.iterator();
                while (it.hasNext()) {
                    this.i.e(it.next());
                }
            }
            if (this.n.size() > 0) {
                Iterator<View> it2 = this.n.iterator();
                while (it2.hasNext()) {
                    this.i.c(it2.next());
                }
            }
        }
        super.setAdapter(this.i);
    }

    public void setAutoLoadMore(boolean z) {
        this.q = z;
    }

    public void setItemViewSwipeEnabled(boolean z) {
        f();
        this.c = z;
        this.d.setItemViewSwipeEnabled(z);
    }

    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof GridLayoutManager) {
            final GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            final GridLayoutManager.SpanSizeLookup spanSizeLookup = gridLayoutManager.getSpanSizeLookup();
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.yanzhenjie.recyclerview.SwipeRecyclerView.1
                public int getSpanSize(int i) {
                    if (SwipeRecyclerView.this.i.m(i) || SwipeRecyclerView.this.i.l(i)) {
                        return gridLayoutManager.getSpanCount();
                    }
                    GridLayoutManager.SpanSizeLookup spanSizeLookup2 = spanSizeLookup;
                    if (spanSizeLookup2 != null) {
                        return spanSizeLookup2.getSpanSize(i - SwipeRecyclerView.this.getHeaderCount());
                    }
                    return 1;
                }
            });
        }
        super.setLayoutManager(layoutManager);
    }

    public void setLoadMoreListener(LoadMoreListener loadMoreListener) {
        this.v = loadMoreListener;
    }

    public void setLoadMoreView(LoadMoreView loadMoreView) {
        this.u = loadMoreView;
    }

    public void setLongPressDragEnabled(boolean z) {
        f();
        this.d.setLongPressDragEnabled(z);
    }

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        if (onItemClickListener == null) {
            return;
        }
        b("Cannot set item click listener, setAdapter has already been called.");
        this.g = new ItemClickListener(this, onItemClickListener);
    }

    public void setOnItemLongClickListener(OnItemLongClickListener onItemLongClickListener) {
        if (onItemLongClickListener == null) {
            return;
        }
        b("Cannot set item long click listener, setAdapter has already been called.");
        this.h = new ItemLongClickListener(this, onItemLongClickListener);
    }

    public void setOnItemMenuClickListener(OnItemMenuClickListener onItemMenuClickListener) {
        if (onItemMenuClickListener == null) {
            return;
        }
        b("Cannot set menu item click listener, setAdapter has already been called.");
        this.f = new ItemMenuClickListener(this, onItemMenuClickListener);
    }

    public void setOnItemMoveListener(OnItemMoveListener onItemMoveListener) {
        f();
        this.d.setOnItemMoveListener(onItemMoveListener);
    }

    public void setOnItemMovementListener(OnItemMovementListener onItemMovementListener) {
        f();
        this.d.setOnItemMovementListener(onItemMovementListener);
    }

    public void setOnItemStateChangedListener(OnItemStateChangedListener onItemStateChangedListener) {
        f();
        this.d.setOnItemStateChangedListener(onItemStateChangedListener);
    }

    public void setSwipeItemMenuEnabled(boolean z) {
        this.j = z;
    }

    public void setSwipeMenuCreator(SwipeMenuCreator swipeMenuCreator) {
        if (swipeMenuCreator == null) {
            return;
        }
        b("Cannot set menu creator, setAdapter has already been called.");
        this.e = swipeMenuCreator;
    }

    public void smoothCloseMenu() {
        SwipeMenuLayout swipeMenuLayout = this.mOldSwipedLayout;
        if (swipeMenuLayout == null || !swipeMenuLayout.isMenuOpen()) {
            return;
        }
        this.mOldSwipedLayout.smoothCloseMenu();
    }

    public void smoothOpenLeftMenu(int i) {
        smoothOpenMenu(i, 1, 200);
    }

    public void smoothOpenMenu(int i, int i2, int i3) {
        SwipeMenuLayout swipeMenuLayout = this.mOldSwipedLayout;
        if (swipeMenuLayout != null && swipeMenuLayout.isMenuOpen()) {
            this.mOldSwipedLayout.smoothCloseMenu();
        }
        int headerCount = i + getHeaderCount();
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(headerCount);
        if (viewHolderFindViewHolderForAdapterPosition != null) {
            View viewD = d(viewHolderFindViewHolderForAdapterPosition.itemView);
            if (viewD instanceof SwipeMenuLayout) {
                SwipeMenuLayout swipeMenuLayout2 = (SwipeMenuLayout) viewD;
                this.mOldSwipedLayout = swipeMenuLayout2;
                if (i2 == -1) {
                    this.mOldTouchedPosition = headerCount;
                    swipeMenuLayout2.smoothOpenRightMenu(i3);
                } else if (i2 == 1) {
                    this.mOldTouchedPosition = headerCount;
                    swipeMenuLayout2.smoothOpenLeftMenu(i3);
                }
            }
        }
    }

    public void smoothOpenRightMenu(int i) {
        smoothOpenMenu(i, -1, 200);
    }

    public void startDrag(RecyclerView.ViewHolder viewHolder) {
        f();
        this.d.startDrag(viewHolder);
    }

    public void startSwipe(RecyclerView.ViewHolder viewHolder) {
        f();
        this.d.startSwipe(viewHolder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void useDefaultLoadMore() {
        DefaultLoadMoreView defaultLoadMoreView = new DefaultLoadMoreView(getContext());
        addFooterView(defaultLoadMoreView);
        setLoadMoreView(defaultLoadMoreView);
    }

    public SwipeRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public boolean isSwipeItemMenuEnabled(int i) {
        return !this.k.contains(Integer.valueOf(i));
    }

    public void setSwipeItemMenuEnabled(int i, boolean z) {
        if (z) {
            if (this.k.contains(Integer.valueOf(i))) {
                this.k.remove(Integer.valueOf(i));
            }
        } else {
            if (this.k.contains(Integer.valueOf(i))) {
                return;
            }
            this.k.add(Integer.valueOf(i));
        }
    }

    public void smoothOpenLeftMenu(int i, int i2) {
        smoothOpenMenu(i, 1, i2);
    }

    public void smoothOpenRightMenu(int i, int i2) {
        smoothOpenMenu(i, -1, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SwipeRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mOldTouchedPosition = -1;
        this.j = true;
        this.k = new ArrayList();
        this.l = new RecyclerView.AdapterDataObserver() { // from class: com.yanzhenjie.recyclerview.SwipeRecyclerView.2
            public void onChanged() {
                SwipeRecyclerView.this.i.notifyDataSetChanged();
            }

            public void onItemRangeChanged(int i2, int i3) {
                SwipeRecyclerView.this.i.notifyItemRangeChanged(i2 + SwipeRecyclerView.this.getHeaderCount(), i3);
            }

            public void onItemRangeInserted(int i2, int i3) {
                SwipeRecyclerView.this.i.notifyItemRangeInserted(i2 + SwipeRecyclerView.this.getHeaderCount(), i3);
            }

            public void onItemRangeMoved(int i2, int i3, int i4) {
                SwipeRecyclerView.this.i.notifyItemMoved(i2 + SwipeRecyclerView.this.getHeaderCount(), i3 + SwipeRecyclerView.this.getHeaderCount());
            }

            public void onItemRangeRemoved(int i2, int i3) {
                SwipeRecyclerView.this.i.notifyItemRangeRemoved(i2 + SwipeRecyclerView.this.getHeaderCount(), i3);
            }

            public void onItemRangeChanged(int i2, int i3, Object obj) {
                SwipeRecyclerView.this.i.notifyItemRangeChanged(i2 + SwipeRecyclerView.this.getHeaderCount(), i3, obj);
            }
        };
        this.m = new ArrayList();
        this.n = new ArrayList();
        this.o = -1;
        this.p = false;
        this.q = true;
        this.r = false;
        this.s = true;
        this.t = false;
        this.mScaleTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }
}
