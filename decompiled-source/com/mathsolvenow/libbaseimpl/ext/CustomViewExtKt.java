package com.mathsolvenow.libbaseimpl.ext;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.kingja.loadsir.core.Transport;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.ext.util.CommonExtKt;
import com.mathsolvenow.libbaseimpl.R;
import com.mathsolvenow.libbaseimpl.network.stateCallback.ListDataUiState;
import com.mathsolvenow.libbaseimpl.util.SettingUtil;
import com.mathsolvenow.libbaseimpl.weight.loadCallBack.EmptyCallback;
import com.mathsolvenow.libbaseimpl.weight.loadCallBack.ErrorCallback;
import com.mathsolvenow.libbaseimpl.weight.loadCallBack.LoadingCallback;
import com.mathsolvenow.libbaseimpl.weight.recyclerview.DefineLoadMoreView;
import com.mathsolvenow.libbaseimpl.weight.viewpager.ScaleTransitionPagerTitleView;
import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.UIUtil;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CustomViewExt.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0016\u0010\u0005\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0016\u0010\u0006\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0018\u0010\u0007\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a\u0018\u0010\b\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a\u0018\u0010\t\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a\"\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00022\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f\u001a(\u0010\u0010\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u001a(\u0010\u0010\u001a\u00020\u0018*\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00132\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u001a\u0012\u0010\u0019\u001a\u00020\u001a*\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001c\u001a\u0012\u0010\u001d\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001f\u001a\u0018\u0010\u0010\u001a\u00020\u0001*\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f\u001a\u0014\u0010\u0010\u001a\u00020\"*\u00020\"2\b\b\u0002\u0010#\u001a\u00020\u0004\u001aA\u0010$\u001a\u00020\"*\u00020\"2\b\b\u0002\u0010#\u001a\u00020\u00042\b\b\u0002\u0010%\u001a\u00020&2!\u0010'\u001a\u001d\u0012\u0013\u0012\u00110\"¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020\u00010(\u001aG\u0010,\u001a\u00020\u0001*\u00020-2\u0006\u0010.\u001a\u00020/2\u000e\b\u0002\u00100\u001a\b\u0012\u0004\u0012\u00020\u0004012#\b\u0002\u00102\u001a\u001d\u0012\u0013\u0012\u00110&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(3\u0012\u0004\u0012\u00020\u00010(\u001a4\u0010\u0010\u001a\u00020/*\u00020/2\u0006\u00104\u001a\u0002052\u0016\u00106\u001a\u0012\u0012\u0004\u0012\u00020507j\b\u0012\u0004\u0012\u000205`82\b\b\u0002\u00109\u001a\u00020\u0017\u001a\u0010\u0010:\u001a\u00020\u00012\b\u0010;\u001a\u0004\u0018\u00010<\u001aH\u0010=\u001a\u00020\u0001\"\u0004\b\u0000\u0010>2\f\u0010?\u001a\b\u0012\u0004\u0012\u0002H>0@2\u0010\u0010A\u001a\f\u0012\u0004\u0012\u0002H>\u0012\u0002\b\u00030B2\n\u0010C\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010D\u001a\u00020\u00182\u0006\u0010E\u001a\u00020 ¨\u0006F"}, d2 = {"setErrorText", "", "Lcom/kingja/loadsir/core/LoadService;", "message", "", "setEmptyText", "setLoadingText", "showError", "showEmpty", "showLoading", "loadServiceInit", "", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/view/View;", "callback", "Lkotlin/Function0;", V9EventType.Type.INIT, "Landroidx/recyclerview/widget/RecyclerView;", "layoutManger", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "bindAdapter", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "isScroll", "", "Lcom/yanzhenjie/recyclerview/SwipeRecyclerView;", "initFooter", "Lcom/mathsolvenow/libbaseimpl/weight/recyclerview/DefineLoadMoreView;", "loadmoreListener", "Lcom/yanzhenjie/recyclerview/SwipeRecyclerView$LoadMoreListener;", "initFloatBtn", "floatbtn", "Lcom/google/android/material/floatingactionbutton/FloatingActionButton;", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "onRefreshListener", "Landroidx/appcompat/widget/Toolbar;", "titleStr", "initClose", "backImg", "", "onBack", "Lkotlin/Function1;", "Lkotlin/ParameterName;", RewardPlus.NAME, "toolbar", "bindViewPager2", "Lnet/lucode/hackware/magicindicator/MagicIndicator;", "viewPager", "Landroidx/viewpager2/widget/ViewPager2;", "mStringList", "", "action", "index", "fragment", "Landroidx/fragment/app/Fragment;", "fragments", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "isUserInputEnabled", "hideSoftKeyboard", "activity", "Landroid/app/Activity;", "loadListData", "T", DataSchemeDataSource.SCHEME_DATA, "Lcom/mathsolvenow/libbaseimpl/network/stateCallback/ListDataUiState;", "baseQuickAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "loadService", "recyclerView", "swipeRefreshLayout", "libbaseimpl_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CustomViewExtKt {

    /* JADX INFO: renamed from: com.mathsolvenow.libbaseimpl.ext.CustomViewExtKt$bindViewPager2$2, reason: invalid class name */
    /* JADX INFO: compiled from: CustomViewExt.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"com/mathsolvenow/libbaseimpl/ext/CustomViewExtKt$bindViewPager2$2", "Lnet/lucode/hackware/magicindicator/buildins/commonnavigator/abs/CommonNavigatorAdapter;", "getCount", "", "getTitleView", "Lnet/lucode/hackware/magicindicator/buildins/commonnavigator/abs/IPagerTitleView;", "context", "Landroid/content/Context;", "index", "getIndicator", "Lnet/lucode/hackware/magicindicator/buildins/commonnavigator/abs/IPagerIndicator;", "libbaseimpl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass2 extends CommonNavigatorAdapter {
        final /* synthetic */ Function1<Integer, Unit> $action;
        final /* synthetic */ List<String> $mStringList;
        final /* synthetic */ ViewPager2 $viewPager;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(List<String> list, ViewPager2 viewPager2, Function1<? super Integer, Unit> function1) {
            this.$mStringList = list;
            this.$viewPager = viewPager2;
            this.$action = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void getTitleView$lambda$1$lambda$0(ViewPager2 viewPager2, int i, Function1 function1, View view) {
            viewPager2.setCurrentItem(i);
            function1.invoke(Integer.valueOf(i));
        }

        public int getCount() {
            return this.$mStringList.size();
        }

        public IPagerIndicator getIndicator(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setMode(2);
            linePagerIndicator.setLineHeight(UIUtil.dip2px(KtxKt.getAppContext(), 3.0d));
            linePagerIndicator.setLineWidth(UIUtil.dip2px(KtxKt.getAppContext(), 30.0d));
            linePagerIndicator.setRoundRadius(UIUtil.dip2px(KtxKt.getAppContext(), 6.0d));
            linePagerIndicator.setStartInterpolator(new AccelerateInterpolator());
            linePagerIndicator.setEndInterpolator(new DecelerateInterpolator(2.0f));
            linePagerIndicator.setColors(new Integer[]{-1});
            return linePagerIndicator;
        }

        public IPagerTitleView getTitleView(Context context, final int index) {
            Intrinsics.checkNotNullParameter(context, "context");
            ColorTransitionPagerTitleView scaleTransitionPagerTitleView = new ScaleTransitionPagerTitleView(KtxKt.getAppContext());
            List<String> list = this.$mStringList;
            final ViewPager2 viewPager2 = this.$viewPager;
            final Function1<Integer, Unit> function1 = this.$action;
            scaleTransitionPagerTitleView.setText(CommonExtKt.toHtml$default(list.get(index), 0, 1, null));
            scaleTransitionPagerTitleView.setTextSize(17.0f);
            scaleTransitionPagerTitleView.setNormalColor(-1);
            scaleTransitionPagerTitleView.setSelectedColor(-1);
            scaleTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.libbaseimpl.ext.u
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CustomViewExtKt.AnonymousClass2.getTitleView$lambda$1$lambda$0(viewPager2, index, function1, view);
                }
            });
            return scaleTransitionPagerTitleView;
        }
    }

    public static final void bindViewPager2(@NotNull final MagicIndicator magicIndicator, @NotNull ViewPager2 viewPager2, @NotNull List<String> list, @NotNull final Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(magicIndicator, "<this>");
        Intrinsics.checkNotNullParameter(viewPager2, "viewPager");
        Intrinsics.checkNotNullParameter(list, "mStringList");
        Intrinsics.checkNotNullParameter(function1, "action");
        CommonNavigator commonNavigator = new CommonNavigator(KtxKt.getAppContext());
        commonNavigator.setAdapter(new AnonymousClass2(list, viewPager2, function1));
        magicIndicator.setNavigator(commonNavigator);
        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.mathsolvenow.libbaseimpl.ext.CustomViewExtKt.bindViewPager2.3
            public void onPageScrollStateChanged(int state) {
                super.onPageScrollStateChanged(state);
                magicIndicator.onPageScrollStateChanged(state);
            }

            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                super.onPageScrolled(position, positionOffset, positionOffsetPixels);
                magicIndicator.onPageScrolled(position, positionOffset, positionOffsetPixels);
            }

            public void onPageSelected(int position) {
                super.onPageSelected(position);
                magicIndicator.onPageSelected(position);
                function1.invoke(Integer.valueOf(position));
            }
        });
    }

    public static /* synthetic */ void bindViewPager2$default(MagicIndicator magicIndicator, ViewPager2 viewPager2, List list, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            list = new ArrayList();
        }
        if ((i & 4) != 0) {
            function1 = new Function1() { // from class: com.mathsolvenow.libbaseimpl.ext.q
                public final Object invoke(Object obj2) {
                    return CustomViewExtKt.bindViewPager2$lambda$10(((Integer) obj2).intValue());
                }
            };
        }
        bindViewPager2(magicIndicator, viewPager2, list, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindViewPager2$lambda$10(int i) {
        return Unit.INSTANCE;
    }

    public static final void hideSoftKeyboard(@Nullable Activity activity) {
        View currentFocus;
        if (activity == null || (currentFocus = activity.getCurrentFocus()) == null) {
            return;
        }
        Object systemService = activity.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
    }

    @NotNull
    public static final RecyclerView init(@NotNull RecyclerView recyclerView, @NotNull RecyclerView.LayoutManager layoutManager, @NotNull RecyclerView.Adapter<?> adapter, boolean z) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManger");
        Intrinsics.checkNotNullParameter(adapter, "bindAdapter");
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setHasFixedSize(true);
        recyclerView.setAdapter(adapter);
        recyclerView.setNestedScrollingEnabled(z);
        return recyclerView;
    }

    public static /* synthetic */ RecyclerView init$default(RecyclerView recyclerView, RecyclerView.LayoutManager layoutManager, RecyclerView.Adapter adapter, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        return init(recyclerView, layoutManager, (RecyclerView.Adapter<?>) adapter, z);
    }

    @NotNull
    public static final Toolbar initClose(@NotNull final Toolbar toolbar, @NotNull String str, int i, @NotNull final Function1<? super Toolbar, Unit> function1) {
        Intrinsics.checkNotNullParameter(toolbar, "<this>");
        Intrinsics.checkNotNullParameter(str, "titleStr");
        Intrinsics.checkNotNullParameter(function1, "onBack");
        toolbar.setBackgroundColor(SettingUtil.INSTANCE.getColor(KtxKt.getAppContext()));
        toolbar.setTitle(CommonExtKt.toHtml$default(str, 0, 1, null));
        toolbar.setNavigationIcon(i);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.libbaseimpl.ext.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                function1.invoke(toolbar);
            }
        });
        return toolbar;
    }

    public static /* synthetic */ Toolbar initClose$default(Toolbar toolbar, String str, int i, Function1 function1, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "";
        }
        if ((i2 & 2) != 0) {
            i = R.drawable.impl_ic_back;
        }
        return initClose(toolbar, str, i, function1);
    }

    public static final void initFloatBtn(@NotNull final RecyclerView recyclerView, @NotNull final FloatingActionButton floatingActionButton) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        Intrinsics.checkNotNullParameter(floatingActionButton, "floatbtn");
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.mathsolvenow.libbaseimpl.ext.CustomViewExtKt.initFloatBtn.1
            @SuppressLint({"RestrictedApi"})
            public void onScrolled(RecyclerView recyclerView2, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrolled(recyclerView2, dx, dy);
                if (recyclerView.canScrollVertically(-1)) {
                    return;
                }
                floatingActionButton.setVisibility(4);
            }
        });
        floatingActionButton.setBackgroundTintList(SettingUtil.INSTANCE.getOneColorStateList(KtxKt.getAppContext()));
        floatingActionButton.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.libbaseimpl.ext.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomViewExtKt.initFloatBtn$lambda$6(recyclerView, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initFloatBtn$lambda$6(RecyclerView recyclerView, View view) {
        LinearLayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        if (layoutManager.findLastVisibleItemPosition() >= 40) {
            recyclerView.scrollToPosition(0);
        } else {
            recyclerView.smoothScrollToPosition(0);
        }
    }

    @NotNull
    public static final DefineLoadMoreView initFooter(@NotNull SwipeRecyclerView swipeRecyclerView, @NotNull final SwipeRecyclerView.LoadMoreListener loadMoreListener) {
        Intrinsics.checkNotNullParameter(swipeRecyclerView, "<this>");
        Intrinsics.checkNotNullParameter(loadMoreListener, "loadmoreListener");
        final DefineLoadMoreView defineLoadMoreView = new DefineLoadMoreView(KtxKt.getAppContext());
        defineLoadMoreView.setLoadViewColor(SettingUtil.INSTANCE.getOneColorStateList(KtxKt.getAppContext()));
        defineLoadMoreView.setmLoadMoreListener(new SwipeRecyclerView.LoadMoreListener() { // from class: com.mathsolvenow.libbaseimpl.ext.l
            public final void onLoadMore() {
                CustomViewExtKt.initFooter$lambda$4(defineLoadMoreView, loadMoreListener);
            }
        });
        swipeRecyclerView.addFooterView(defineLoadMoreView);
        swipeRecyclerView.setLoadMoreView(defineLoadMoreView);
        swipeRecyclerView.setLoadMoreListener(loadMoreListener);
        return defineLoadMoreView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initFooter$lambda$4(DefineLoadMoreView defineLoadMoreView, SwipeRecyclerView.LoadMoreListener loadMoreListener) {
        defineLoadMoreView.onLoading();
        loadMoreListener.onLoadMore();
    }

    public static final <T> void loadListData(@NotNull ListDataUiState<T> listDataUiState, @NotNull BaseQuickAdapter<T, ?> baseQuickAdapter, @NotNull LoadService<?> loadService, @NotNull SwipeRecyclerView swipeRecyclerView, @NotNull SwipeRefreshLayout swipeRefreshLayout) {
        Intrinsics.checkNotNullParameter(listDataUiState, DataSchemeDataSource.SCHEME_DATA);
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "baseQuickAdapter");
        Intrinsics.checkNotNullParameter(loadService, "loadService");
        Intrinsics.checkNotNullParameter(swipeRecyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(swipeRefreshLayout, "swipeRefreshLayout");
        swipeRefreshLayout.setRefreshing(false);
        swipeRecyclerView.loadMoreFinish(listDataUiState.isEmpty(), listDataUiState.getHasMore());
        if (!listDataUiState.isSuccess()) {
            if (listDataUiState.isRefresh()) {
                showError(loadService, listDataUiState.getErrMessage());
                return;
            } else {
                swipeRecyclerView.loadMoreError(0, listDataUiState.getErrMessage());
                return;
            }
        }
        if (listDataUiState.isFirstEmpty()) {
            showEmpty$default(loadService, null, 1, null);
        } else if (listDataUiState.isRefresh()) {
            baseQuickAdapter.submitList(listDataUiState.getListData());
            loadService.showSuccess();
        } else {
            baseQuickAdapter.submitList(listDataUiState.getListData());
            loadService.showSuccess();
        }
    }

    @NotNull
    public static final LoadService<Object> loadServiceInit(@NotNull View view, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.checkNotNullParameter(function0, "callback");
        LoadService<Object> loadServiceRegister = LoadSir.getDefault().register(view, new n(function0));
        loadServiceRegister.showSuccess();
        SettingUtil settingUtil = SettingUtil.INSTANCE;
        int color = settingUtil.getColor(KtxKt.getAppContext());
        Intrinsics.checkNotNull(loadServiceRegister);
        settingUtil.setLoadingColor(color, loadServiceRegister);
        return loadServiceRegister;
    }

    public static final void setEmptyText(@NotNull LoadService<?> loadService, @NotNull final String str) {
        Intrinsics.checkNotNullParameter(loadService, "<this>");
        Intrinsics.checkNotNullParameter(str, "message");
        if (str.length() > 0) {
            loadService.setCallBack(EmptyCallback.class, new Transport() { // from class: com.mathsolvenow.libbaseimpl.ext.m
                @Override // com.kingja.loadsir.core.Transport
                public final void order(Context context, View view) {
                    CustomViewExtKt.setEmptyText$lambda$1(str, context, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setEmptyText$lambda$1(String str, Context context, View view) {
        ((TextView) view.findViewById(R.id.emptytext)).setText(str);
    }

    public static final void setErrorText(@NotNull LoadService<?> loadService, @NotNull final String str) {
        Intrinsics.checkNotNullParameter(loadService, "<this>");
        Intrinsics.checkNotNullParameter(str, "message");
        if (str.length() > 0) {
            loadService.setCallBack(ErrorCallback.class, new Transport() { // from class: com.mathsolvenow.libbaseimpl.ext.s
                @Override // com.kingja.loadsir.core.Transport
                public final void order(Context context, View view) {
                    CustomViewExtKt.setErrorText$lambda$0(str, context, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setErrorText$lambda$0(String str, Context context, View view) {
        ((TextView) view.findViewById(R.id.error_text)).setText(str);
    }

    public static final void setLoadingText(@NotNull LoadService<?> loadService, @NotNull final String str) {
        Intrinsics.checkNotNullParameter(loadService, "<this>");
        Intrinsics.checkNotNullParameter(str, "message");
        if (str.length() > 0) {
            loadService.setCallBack(LoadingCallback.class, new Transport() { // from class: com.mathsolvenow.libbaseimpl.ext.p
                @Override // com.kingja.loadsir.core.Transport
                public final void order(Context context, View view) {
                    CustomViewExtKt.setLoadingText$lambda$2(str, context, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setLoadingText$lambda$2(String str, Context context, View view) {
        ((TextView) view.findViewById(R.id.loading_tips)).setText(str);
    }

    public static final void showEmpty(@NotNull LoadService<?> loadService, @NotNull String str) {
        Intrinsics.checkNotNullParameter(loadService, "<this>");
        Intrinsics.checkNotNullParameter(str, "message");
        setEmptyText(loadService, str);
        loadService.showCallback(EmptyCallback.class);
    }

    public static /* synthetic */ void showEmpty$default(LoadService loadService, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        showEmpty(loadService, str);
    }

    public static final void showError(@NotNull LoadService<?> loadService, @NotNull String str) {
        Intrinsics.checkNotNullParameter(loadService, "<this>");
        Intrinsics.checkNotNullParameter(str, "message");
        setErrorText(loadService, str);
        loadService.showCallback(ErrorCallback.class);
    }

    public static /* synthetic */ void showError$default(LoadService loadService, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        showError(loadService, str);
    }

    public static final void showLoading(@NotNull LoadService<?> loadService, @NotNull String str) {
        Intrinsics.checkNotNullParameter(loadService, "<this>");
        Intrinsics.checkNotNullParameter(str, "message");
        setLoadingText(loadService, str);
        loadService.showCallback(LoadingCallback.class);
    }

    public static /* synthetic */ void showLoading$default(LoadService loadService, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        showLoading(loadService, str);
    }

    public static /* synthetic */ SwipeRecyclerView init$default(SwipeRecyclerView swipeRecyclerView, RecyclerView.LayoutManager layoutManager, RecyclerView.Adapter adapter, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        return init(swipeRecyclerView, layoutManager, (RecyclerView.Adapter<?>) adapter, z);
    }

    public static /* synthetic */ Toolbar init$default(Toolbar toolbar, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        return init(toolbar, str);
    }

    public static /* synthetic */ ViewPager2 init$default(ViewPager2 viewPager2, Fragment fragment, ArrayList arrayList, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        return init(viewPager2, fragment, (ArrayList<Fragment>) arrayList, z);
    }

    @NotNull
    public static final SwipeRecyclerView init(@NotNull SwipeRecyclerView swipeRecyclerView, @NotNull RecyclerView.LayoutManager layoutManager, @NotNull RecyclerView.Adapter<?> adapter, boolean z) {
        Intrinsics.checkNotNullParameter(swipeRecyclerView, "<this>");
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManger");
        Intrinsics.checkNotNullParameter(adapter, "bindAdapter");
        swipeRecyclerView.setLayoutManager(layoutManager);
        swipeRecyclerView.setHasFixedSize(true);
        swipeRecyclerView.setAdapter(adapter);
        swipeRecyclerView.setNestedScrollingEnabled(z);
        return swipeRecyclerView;
    }

    public static final void init(@NotNull SwipeRefreshLayout swipeRefreshLayout, @NotNull final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(swipeRefreshLayout, "<this>");
        Intrinsics.checkNotNullParameter(function0, "onRefreshListener");
        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.mathsolvenow.libbaseimpl.ext.r
            public final void onRefresh() {
                function0.invoke();
            }
        });
        swipeRefreshLayout.setColorSchemeColors(new int[]{SettingUtil.INSTANCE.getColor(KtxKt.getAppContext())});
    }

    @NotNull
    public static final Toolbar init(@NotNull Toolbar toolbar, @NotNull String str) {
        Intrinsics.checkNotNullParameter(toolbar, "<this>");
        Intrinsics.checkNotNullParameter(str, "titleStr");
        toolbar.setBackgroundColor(SettingUtil.INSTANCE.getColor(KtxKt.getAppContext()));
        toolbar.setTitle(str);
        return toolbar;
    }

    @NotNull
    public static final ViewPager2 init(@NotNull ViewPager2 viewPager2, @NotNull Fragment fragment, @NotNull final ArrayList<Fragment> arrayList, boolean z) {
        Intrinsics.checkNotNullParameter(viewPager2, "<this>");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(arrayList, "fragments");
        viewPager2.setUserInputEnabled(z);
        viewPager2.setAdapter(new FragmentStateAdapter(fragment) { // from class: com.mathsolvenow.libbaseimpl.ext.CustomViewExtKt.init.2
            public Fragment createFragment(int position) {
                Fragment fragment2 = arrayList.get(position);
                Intrinsics.checkNotNullExpressionValue(fragment2, "get(...)");
                return fragment2;
            }

            public int getItemCount() {
                return arrayList.size();
            }
        });
        return viewPager2;
    }
}
