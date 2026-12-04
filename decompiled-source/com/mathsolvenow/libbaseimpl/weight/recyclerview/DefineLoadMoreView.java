package com.mathsolvenow.libbaseimpl.weight.recyclerview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.blankj.utilcode.util.ConvertUtils;
import com.mathsolvenow.libbaseimpl.R;
import com.mathsolvenow.libbaseimpl.util.SettingUtil;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DefineLoadMoreView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0012\u001a\u00020\u0011H\u0016J\u0018\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\u0010\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u000fH\u0016J\u0018\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0010\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020 H\u0017J\u000e\u0010!\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020#R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/mathsolvenow/libbaseimpl/weight/recyclerview/DefineLoadMoreView;", "Landroid/widget/LinearLayout;", "Lcom/yanzhenjie/recyclerview/SwipeRecyclerView$LoadMoreView;", "Landroid/view/View$OnClickListener;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "mProgressBar", "Landroid/widget/ProgressBar;", "getMProgressBar", "()Landroid/widget/ProgressBar;", "mTvMessage", "Landroid/widget/TextView;", "mLoadMoreListener", "Lcom/yanzhenjie/recyclerview/SwipeRecyclerView$LoadMoreListener;", "setmLoadMoreListener", "", "onLoading", "onLoadFinish", "dataEmpty", "", "hasMore", "onWaitToLoadMore", "loadMoreListener", "onLoadError", "errorCode", "", "errorMessage", "", "onClick", "v", "Landroid/view/View;", "setLoadViewColor", "colorstatelist", "Landroid/content/res/ColorStateList;", "libbaseimpl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DefineLoadMoreView extends LinearLayout implements SwipeRecyclerView.LoadMoreView, View.OnClickListener {

    @Nullable
    private SwipeRecyclerView.LoadMoreListener mLoadMoreListener;

    @NotNull
    private final ProgressBar mProgressBar;

    @NotNull
    private final TextView mTvMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefineLoadMoreView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        setGravity(17);
        setVisibility(8);
        setMinimumHeight(ConvertUtils.dp2px(36.0f));
        View.inflate(context, R.layout.impl_layout_fotter_loadmore, this);
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.loading_view);
        this.mProgressBar = progressBar;
        progressBar.setIndeterminateTintMode(PorterDuff.Mode.SRC_ATOP);
        progressBar.setIndeterminateTintList(SettingUtil.INSTANCE.getOneColorStateList(context));
        this.mTvMessage = (TextView) findViewById(R.id.tv_message);
        setOnClickListener(this);
    }

    @NotNull
    public final ProgressBar getMProgressBar() {
        return this.mProgressBar;
    }

    @Override // android.view.View.OnClickListener
    @SuppressLint({"LogNotTimber"})
    public void onClick(@NotNull View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        SwipeRecyclerView.LoadMoreListener loadMoreListener = this.mLoadMoreListener;
        if (loadMoreListener == null || Intrinsics.areEqual(this.mTvMessage.getText(), "没有更多数据啦") || this.mProgressBar.getVisibility() == 0) {
            return;
        }
        loadMoreListener.onLoadMore();
    }

    @SuppressLint({"LogNotTimber"})
    public void onLoadError(int errorCode, @NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        setVisibility(0);
        this.mProgressBar.setVisibility(8);
        this.mTvMessage.setVisibility(0);
        this.mTvMessage.setText(errorMessage);
        Log.i("hgj", "加载失败啦");
    }

    public void onLoadFinish(boolean dataEmpty, boolean hasMore) {
        if (hasMore) {
            setVisibility(4);
            return;
        }
        setVisibility(0);
        if (dataEmpty) {
            this.mProgressBar.setVisibility(8);
            this.mTvMessage.setVisibility(0);
            this.mTvMessage.setText("暂时没有数据");
        } else {
            this.mProgressBar.setVisibility(8);
            this.mTvMessage.setVisibility(0);
            this.mTvMessage.setText("没有更多数据啦");
        }
    }

    public void onLoading() {
        setVisibility(0);
        this.mProgressBar.setVisibility(0);
        this.mTvMessage.setVisibility(0);
        this.mTvMessage.setText("正在努力加载，请稍后");
    }

    public void onWaitToLoadMore(@NotNull SwipeRecyclerView.LoadMoreListener loadMoreListener) {
        Intrinsics.checkNotNullParameter(loadMoreListener, "loadMoreListener");
        this.mLoadMoreListener = loadMoreListener;
        setVisibility(0);
        this.mProgressBar.setVisibility(8);
        this.mTvMessage.setVisibility(0);
        this.mTvMessage.setText("点我加载更多");
    }

    public final void setLoadViewColor(@NotNull ColorStateList colorstatelist) {
        Intrinsics.checkNotNullParameter(colorstatelist, "colorstatelist");
        this.mProgressBar.setIndeterminateTintMode(PorterDuff.Mode.SRC_ATOP);
        this.mProgressBar.setIndeterminateTintList(colorstatelist);
    }

    public final void setmLoadMoreListener(@NotNull SwipeRecyclerView.LoadMoreListener mLoadMoreListener) {
        Intrinsics.checkNotNullParameter(mLoadMoreListener, "mLoadMoreListener");
        this.mLoadMoreListener = mLoadMoreListener;
    }
}
