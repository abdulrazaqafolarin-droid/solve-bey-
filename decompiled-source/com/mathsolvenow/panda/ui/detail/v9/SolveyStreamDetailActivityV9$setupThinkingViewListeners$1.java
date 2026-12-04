package com.mathsolvenow.panda.ui.detail.v9;

import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.databinding.ActivitySolveyStreamDetailV9Binding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SolveyStreamDetailActivityV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/mathsolvenow/panda/ui/detail/v9/SolveyStreamDetailActivityV9$setupThinkingViewListeners$1", "Lcom/mathsolvenow/panda/ui/detail/v9/ThinkingView$OnScrollEnabledChangeListener;", "onScrollEnabledChanged", "", "enabled", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSolveyStreamDetailActivityV9.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveyStreamDetailActivityV9.kt\ncom/mathsolvenow/panda/ui/detail/v9/SolveyStreamDetailActivityV9$setupThinkingViewListeners$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,3284:1\n254#2:3285\n*S KotlinDebug\n*F\n+ 1 SolveyStreamDetailActivityV9.kt\ncom/mathsolvenow/panda/ui/detail/v9/SolveyStreamDetailActivityV9$setupThinkingViewListeners$1\n*L\n2475#1:3285\n*E\n"})
public final class SolveyStreamDetailActivityV9$setupThinkingViewListeners$1 implements ThinkingView.OnScrollEnabledChangeListener {
    public final /* synthetic */ SolveyStreamDetailActivityV9 a;

    public SolveyStreamDetailActivityV9$setupThinkingViewListeners$1(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9) {
        this.a = solveyStreamDetailActivityV9;
    }

    public static final boolean b(View view, MotionEvent motionEvent) {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.panda.ui.detail.v9.ThinkingView.OnScrollEnabledChangeListener
    public void onScrollEnabledChanged(boolean enabled) {
        if (!enabled) {
            ((ActivitySolveyStreamDetailV9Binding) this.a.getMDatabind()).solveRootView.setOnTouchListener(new View.OnTouchListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.f4
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return SolveyStreamDetailActivityV9$setupThinkingViewListeners$1.b(view, motionEvent);
                }
            });
            LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "ThinkingView 滑动控制: 禁止滑动");
            return;
        }
        ConstraintLayout constraintLayout = ((ActivitySolveyStreamDetailV9Binding) this.a.getMDatabind()).layoutAnswerOcclusion;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "layoutAnswerOcclusion");
        if (constraintLayout.getVisibility() == 0) {
            return;
        }
        ((ActivitySolveyStreamDetailV9Binding) this.a.getMDatabind()).solveRootView.setOnTouchListener(null);
        LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "ThinkingView 滑动控制: 允许滑动");
    }
}
