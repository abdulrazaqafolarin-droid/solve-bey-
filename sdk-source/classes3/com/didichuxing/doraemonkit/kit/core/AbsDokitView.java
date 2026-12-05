package com.didichuxing.doraemonkit.kit.core;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.annotation.IdRes;
import androidx.annotation.StringRes;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AbsDokitView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0005J/\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u0005J\u000f\u0010\u001e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u0005J\u0019\u0010 \u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0000H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010\u0005J\u000f\u0010#\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010\u0005J\u0019\u0010&\u001a\u0004\u0018\u00010%2\b\b\u0001\u0010$\u001a\u00020\u0013¢\u0006\u0004\b&\u0010'J%\u0010+\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010)*\u00020(2\b\b\u0001\u0010*\u001a\u00020\u0013H\u0004¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\b¢\u0006\u0004\b-\u0010\u0005J\u0017\u00100\u001a\u00020\b2\b\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b0\u00101J\u001f\u00104\u001a\u00020\b2\u0006\u00102\u001a\u00020%2\u0006\u00103\u001a\u00020\fH\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\fH\u0016¢\u0006\u0004\b6\u0010\u000eJ\u0015\u00109\u001a\u00020\b2\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J\u001d\u0010=\u001a\u00020\b2\u0006\u00108\u001a\u0002072\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\bH\u0016¢\u0006\u0004\b?\u0010\u0005R\u001a\u0010D\u001a\u00020%8\u0006X\u0086D¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\"\u0010L\u001a\u00020E8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001a\u0010O\u001a\u00020\f8\u0006X\u0086D¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010\u000eR\u0018\u0010Q\u001a\u0004\u0018\u00010P8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR$\u0010Z\u001a\u0004\u0018\u00010S8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR$\u0010b\u001a\u0004\u0018\u00010[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u00102\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010A\u001a\u0004\bd\u0010C\"\u0004\be\u0010fR$\u0010n\u001a\u0004\u0018\u00010g8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\bo\u0010pR\u0013\u0010s\u001a\u0004\u0018\u00010(8F¢\u0006\u0006\u001a\u0004\bq\u0010rR\u0013\u0010w\u001a\u0004\u0018\u00010t8F¢\u0006\u0006\u001a\u0004\bu\u0010vR\u0013\u0010{\u001a\u0004\u0018\u00010x8F¢\u0006\u0006\u001a\u0004\by\u0010zR\u0013\u0010\u007f\u001a\u0004\u0018\u00010|8F¢\u0006\u0006\u001a\u0004\b}\u0010~R\u0013\u0010\u0080\u0001\u001a\u00020\f8F¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010\u000eR\u0014\u0010\u0083\u0001\u001a\u00020\u00138F¢\u0006\b\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0014\u0010\u0085\u0001\u001a\u00020\u00138F¢\u0006\b\u001a\u0006\b\u0084\u0001\u0010\u0082\u0001¨\u0006\u0086\u0001"}, d2 = {"Lcom/didichuxing/doraemonkit/kit/core/AbsDokitView;", "Lcom/didichuxing/doraemonkit/kit/core/DokitView;", "Lcom/didichuxing/doraemonkit/kit/core/TouchProxy$OnTouchEventListener;", "Lcom/didichuxing/doraemonkit/kit/core/DokitViewManager$DokitViewAttachedListener;", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "setActivity", "(Landroid/app/Activity;)V", "onDestroy", "", "canDrag", "()Z", "onBackPressed", "shouldDealBackKey", "onEnterBackground", "onEnterForeground", "", "x", "y", "dx", "dy", "onMove", "(IIII)V", "onUp", "(II)V", "onDown", "onHomeKeyPress", "onRecentAppKeyPress", "dokitView", "onDokitViewAdd", "(Lcom/didichuxing/doraemonkit/kit/core/AbsDokitView;)V", "onResume", "onPause", "resId", "", "getString", "(I)Ljava/lang/String;", "Landroid/view/View;", "T", "id", "findViewById", "(I)Landroid/view/View;", "detach", "Landroid/widget/FrameLayout;", "decorRootView", "dealDecorRootView", "(Landroid/widget/FrameLayout;)V", "tag", "isActivityBackResume", "updateViewLayout", "(Ljava/lang/String;Z)V", "restrictBorderline", "Ljava/lang/Runnable;", "run", "post", "(Ljava/lang/Runnable;)V", "", "delayMillis", "postDelayed", "(Ljava/lang/Runnable;J)V", "immInvalidate", "a", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "Lcom/didichuxing/doraemonkit/kit/core/DoKitViewLaunchMode;", "b", "Lcom/didichuxing/doraemonkit/kit/core/DoKitViewLaunchMode;", "getMode", "()Lcom/didichuxing/doraemonkit/kit/core/DoKitViewLaunchMode;", "setMode", "(Lcom/didichuxing/doraemonkit/kit/core/DoKitViewLaunchMode;)V", "mode", "c", "Z", "isNormalMode", "", "mWindowManager", "Ljava/lang/Void;", "Landroid/widget/FrameLayout$LayoutParams;", "d", "Landroid/widget/FrameLayout$LayoutParams;", "getNormalLayoutParams", "()Landroid/widget/FrameLayout$LayoutParams;", "setNormalLayoutParams", "(Landroid/widget/FrameLayout$LayoutParams;)V", "normalLayoutParams", "Landroid/view/WindowManager$LayoutParams;", "e", "Landroid/view/WindowManager$LayoutParams;", "getSystemLayoutParams", "()Landroid/view/WindowManager$LayoutParams;", "setSystemLayoutParams", "(Landroid/view/WindowManager$LayoutParams;)V", "systemLayoutParams", "f", "getTag", "setTag", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "g", "Landroid/os/Bundle;", "getBundle", "()Landroid/os/Bundle;", "setBundle", "(Landroid/os/Bundle;)V", "bundle", "getActivity", "()Landroid/app/Activity;", "getDoKitView", "()Landroid/view/View;", "doKitView", "Lcom/didichuxing/doraemonkit/kit/core/DokitFrameLayout;", "getParentView", "()Lcom/didichuxing/doraemonkit/kit/core/DokitFrameLayout;", "parentView", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "Landroid/content/res/Resources;", "getResources", "()Landroid/content/res/Resources;", "resources", "isShow", "getScreenShortSideLength", "()I", "screenShortSideLength", "getScreenLongSideLength", "screenLongSideLength", "dokit-no-op_release"}, k = 1, mv = {1, 4, 2})
public abstract class AbsDokitView implements DokitView, TouchProxy.OnTouchEventListener, DokitViewManager.DokitViewAttachedListener {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final boolean isNormalMode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public FrameLayout.LayoutParams normalLayoutParams;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public WindowManager.LayoutParams systemLayoutParams;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public Bundle bundle;

    @JvmField
    @Nullable
    protected Void mWindowManager;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "";

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public DoKitViewLaunchMode mode = DoKitViewLaunchMode.SINGLE_INSTANCE;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public String tag = "";

    public boolean canDrag() {
        return true;
    }

    @Nullable
    public final <T extends View> T findViewById(@IdRes int id) {
        return null;
    }

    @Nullable
    public final Activity getActivity() {
        return null;
    }

    @Nullable
    public final Bundle getBundle() {
        return this.bundle;
    }

    @Nullable
    public final Context getContext() {
        return null;
    }

    @Nullable
    public final View getDoKitView() {
        return null;
    }

    @NotNull
    public final DoKitViewLaunchMode getMode() {
        return this.mode;
    }

    @Nullable
    public final FrameLayout.LayoutParams getNormalLayoutParams() {
        return this.normalLayoutParams;
    }

    @Nullable
    public final DokitFrameLayout getParentView() {
        return null;
    }

    @Nullable
    public final Resources getResources() {
        return null;
    }

    public final int getScreenLongSideLength() {
        return -1;
    }

    public final int getScreenShortSideLength() {
        return -1;
    }

    @Nullable
    public final String getString(@StringRes int resId) {
        return null;
    }

    @Nullable
    public final WindowManager.LayoutParams getSystemLayoutParams() {
        return this.systemLayoutParams;
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    @NotNull
    public final String getTag() {
        return this.tag;
    }

    public abstract /* synthetic */ void initDokitViewLayoutParams(DokitViewLayoutParams dokitViewLayoutParams);

    /* JADX INFO: renamed from: isNormalMode, reason: from getter */
    public final boolean getIsNormalMode() {
        return this.isNormalMode;
    }

    public final boolean isShow() {
        return false;
    }

    public boolean onBackPressed() {
        return false;
    }

    public abstract /* synthetic */ void onCreate(Context context);

    public abstract /* synthetic */ View onCreateView(Context context, FrameLayout frameLayout);

    public abstract /* synthetic */ void onViewCreated(FrameLayout frameLayout);

    public final void post(@NotNull Runnable run) {
        Intrinsics.checkNotNullParameter(run, "run");
    }

    public final void postDelayed(@NotNull Runnable run, long delayMillis) {
        Intrinsics.checkNotNullParameter(run, "run");
    }

    public boolean restrictBorderline() {
        return true;
    }

    public final void setActivity(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public final void setBundle(@Nullable Bundle bundle) {
        this.bundle = bundle;
    }

    public final void setMode(@NotNull DoKitViewLaunchMode doKitViewLaunchMode) {
        Intrinsics.checkNotNullParameter(doKitViewLaunchMode, "<set-?>");
        this.mode = doKitViewLaunchMode;
    }

    public final void setNormalLayoutParams(@Nullable FrameLayout.LayoutParams layoutParams) {
        this.normalLayoutParams = layoutParams;
    }

    public final void setSystemLayoutParams(@Nullable WindowManager.LayoutParams layoutParams) {
        this.systemLayoutParams = layoutParams;
    }

    public final void setTag(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tag = str;
    }

    public boolean shouldDealBackKey() {
        return false;
    }

    public void updateViewLayout(@NotNull String tag, boolean isActivityBackResume) {
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    public final void detach() {
    }

    public void immInvalidate() {
    }

    public void onDestroy() {
    }

    public void onEnterBackground() {
    }

    public void onEnterForeground() {
    }

    public void onHomeKeyPress() {
    }

    public void onPause() {
    }

    public void onRecentAppKeyPress() {
    }

    public void onResume() {
    }

    public final void dealDecorRootView(@Nullable FrameLayout decorRootView) {
    }

    @Override // com.didichuxing.doraemonkit.kit.core.DokitViewManager.DokitViewAttachedListener
    public void onDokitViewAdd(@Nullable AbsDokitView dokitView) {
    }

    @Override // com.didichuxing.doraemonkit.kit.core.TouchProxy.OnTouchEventListener
    public void onDown(int x2, int y2) {
    }

    @Override // com.didichuxing.doraemonkit.kit.core.TouchProxy.OnTouchEventListener
    public void onUp(int x2, int y2) {
    }

    @Override // com.didichuxing.doraemonkit.kit.core.TouchProxy.OnTouchEventListener
    public void onMove(int x2, int y2, int dx, int dy) {
    }
}
