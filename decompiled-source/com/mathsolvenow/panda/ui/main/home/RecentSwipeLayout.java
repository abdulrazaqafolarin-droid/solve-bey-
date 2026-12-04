package com.mathsolvenow.panda.ui.main.home;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.databinding.ItemNewHomeRecentBinding;
import com.mathsolvenow.panda.databinding.ViewRecentSwipeBinding;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RecentSwipeLayout.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0014\u0010\u000eR\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R*\u0010 \u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010$\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001b\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR\u0016\u0010'\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010*R\u0016\u0010/\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010*R\u0016\u00101\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010&R\u0014\u00103\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010*R\u0011\u00107\u001a\u0002048F¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00068"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/RecentSwipeLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "owned", "", "bind", "(Z)V", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "Landroid/view/MotionEvent;", "event", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "onTouchEvent", "onDetachedFromWindow", "Lcom/mathsolvenow/panda/databinding/ViewRecentSwipeBinding;", "a", "Lcom/mathsolvenow/panda/databinding/ViewRecentSwipeBinding;", "binding", "Lkotlin/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function0;", "getOnDelete", "()Lkotlin/jvm/functions/Function0;", "setOnDelete", "(Lkotlin/jvm/functions/Function0;)V", "onDelete", "c", "getOnOpened", "setOnOpened", "onOpened", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "canDelete", "", "e", "F", "startX", "f", "startY", "g", "startOffset", "h", "dragging", "i", "distance", "Lcom/mathsolvenow/panda/databinding/ItemNewHomeRecentBinding;", "getRow", "()Lcom/mathsolvenow/panda/databinding/ItemNewHomeRecentBinding;", "row", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecentSwipeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecentSwipeLayout.kt\ncom/mathsolvenow/panda/ui/main/home/RecentSwipeLayout\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,93:1\n326#2,4:94\n256#2,2:98\n256#2,2:100\n256#2,2:102\n*S KotlinDebug\n*F\n+ 1 RecentSwipeLayout.kt\ncom/mathsolvenow/panda/ui/main/home/RecentSwipeLayout\n*L\n30#1:94,4\n44#1:98,2\n74#1:100,2\n82#1:102,2\n*E\n"})
public final class RecentSwipeLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ViewRecentSwipeBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onDelete;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onOpened;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean canDelete;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public float startX;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public float startY;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public float startOffset;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean dragging;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final float distance;

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public RecentSwipeLayout(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static final void d(RecentSwipeLayout recentSwipeLayout, View view) {
        if (recentSwipeLayout.canDelete) {
            recentSwipeLayout.close();
            Function0<Unit> function0 = recentSwipeLayout.onDelete;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public static final boolean e(RecentSwipeLayout recentSwipeLayout, View view, AccessibilityViewCommand.CommandArguments commandArguments) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        if (!recentSwipeLayout.canDelete) {
            return false;
        }
        Function0<Unit> function0 = recentSwipeLayout.onDelete;
        if (function0 != null) {
            function0.invoke();
        }
        return true;
    }

    public static final void f(boolean z, RecentSwipeLayout recentSwipeLayout) {
        if (z) {
            return;
        }
        ShapeFrameLayout shapeFrameLayout = recentSwipeLayout.binding.deleteAction;
        Intrinsics.checkNotNullExpressionValue(shapeFrameLayout, "deleteAction");
        shapeFrameLayout.setVisibility(8);
    }

    public final void bind(boolean owned) {
        this.canDelete = owned;
        close();
    }

    public final void close() {
        getRow().getRoot().animate().cancel();
        getRow().getRoot().setTranslationX(0.0f);
        ShapeFrameLayout shapeFrameLayout = this.binding.deleteAction;
        Intrinsics.checkNotNullExpressionValue(shapeFrameLayout, "deleteAction");
        shapeFrameLayout.setVisibility(8);
    }

    @Nullable
    public final Function0<Unit> getOnDelete() {
        return this.onDelete;
    }

    @Nullable
    public final Function0<Unit> getOnOpened() {
        return this.onOpened;
    }

    @NotNull
    public final ItemNewHomeRecentBinding getRow() {
        ItemNewHomeRecentBinding itemNewHomeRecentBinding = this.binding.card;
        Intrinsics.checkNotNullExpressionValue(itemNewHomeRecentBinding, "card");
        return itemNewHomeRecentBinding;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        close();
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.canDelete) {
            return false;
        }
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            getRow().getRoot().animate().cancel();
            this.startX = event.getX();
            this.startY = event.getY();
            this.startOffset = getRow().getRoot().getTranslationX();
            this.dragging = false;
        } else if (actionMasked == 2) {
            float x = event.getX() - this.startX;
            if ((x < 0.0f || this.startOffset < 0.0f) && Math.abs(x) > 30 * getResources().getDisplayMetrics().density && Math.abs(x) > Math.abs(event.getY() - this.startY)) {
                this.dragging = true;
                getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    /* JADX WARN: Code duplicated, block: B:26:0x0077  */
    /* JADX WARN: Code duplicated, block: B:33:0x008f  */
    @Override // android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        final boolean z;
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.canDelete || !this.dragging) {
            return super.onTouchEvent(event);
        }
        int actionMasked = event.getActionMasked();
        if (actionMasked == 1) {
            float translationX = getRow().getRoot().getTranslationX();
            if (event.getActionMasked() != 3 || Math.abs(translationX) < this.distance * 0.45f) {
                z = false;
            } else {
                z = true;
            }
            if (z && (function0 = this.onOpened) != null) {
                function0.invoke();
            }
            getRow().getRoot().animate().translationX(z ? -this.distance : 0.0f).setDuration(160L).withEndAction(new Runnable() { // from class: com.mathsolvenow.panda.ui.main.home.o0
                @Override // java.lang.Runnable
                public final void run() {
                    RecentSwipeLayout.f(z, this);
                }
            }).start();
            this.dragging = false;
            getParent().requestDisallowInterceptTouchEvent(false);
        } else if (actionMasked == 2) {
            float fCoerceIn = RangesKt.coerceIn((this.startOffset + event.getX()) - this.startX, -this.distance, 0.0f);
            ShapeFrameLayout shapeFrameLayout = this.binding.deleteAction;
            Intrinsics.checkNotNullExpressionValue(shapeFrameLayout, "deleteAction");
            shapeFrameLayout.setVisibility((fCoerceIn > 0.0f ? 1 : (fCoerceIn == 0.0f ? 0 : -1)) == 0 ? 8 : 0);
            getRow().getRoot().setTranslationX(fCoerceIn);
        } else if (actionMasked == 3) {
            float translationX2 = getRow().getRoot().getTranslationX();
            if (event.getActionMasked() != 3) {
                z = false;
            } else {
                z = false;
            }
            if (z) {
                function0.invoke();
            }
            getRow().getRoot().animate().translationX(z ? -this.distance : 0.0f).setDuration(160L).withEndAction(new Runnable() { // from class: com.mathsolvenow.panda.ui.main.home.o0
                @Override // java.lang.Runnable
                public final void run() {
                    RecentSwipeLayout.f(z, this);
                }
            }).start();
            this.dragging = false;
            getParent().requestDisallowInterceptTouchEvent(false);
        }
        return true;
    }

    public final void setOnDelete(@Nullable Function0<Unit> function0) {
        this.onDelete = function0;
    }

    public final void setOnOpened(@Nullable Function0<Unit> function0) {
        this.onOpened = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RecentSwipeLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewRecentSwipeBinding viewRecentSwipeBindingInflate = ViewRecentSwipeBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewRecentSwipeBindingInflate, "inflate(...)");
        this.binding = viewRecentSwipeBindingInflate;
        this.distance = 80 * getResources().getDisplayMetrics().density;
        ShapeFrameLayout root = getRow().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ViewGroup.LayoutParams layoutParams = root.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = 0;
        root.setLayoutParams(marginLayoutParams);
        viewRecentSwipeBindingInflate.deleteAction.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.main.home.m0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RecentSwipeLayout.d(this.a, view);
            }
        });
        ViewCompat.addAccessibilityAction(getRow().getRoot(), context.getString(R.string.ep_home_delete), new AccessibilityViewCommand() { // from class: com.mathsolvenow.panda.ui.main.home.n0
            public final boolean perform(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
                return RecentSwipeLayout.e(this.a, view, commandArguments);
            }
        });
    }

    public /* synthetic */ RecentSwipeLayout(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }
}
