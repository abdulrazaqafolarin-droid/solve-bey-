package com.mathsolvenow.panda.ui.detail.v9;

import com.hjq.shape.layout.ShapeConstraintLayout;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.databinding.ActivitySolveyStreamDetailV9Binding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SolveyStreamDetailActivityV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/mathsolvenow/panda/ui/detail/v9/SolveyStreamDetailActivityV9$setupThinkingViewListeners$2", "Lcom/mathsolvenow/panda/ui/detail/v9/ThinkingView$OnExpandStateChangeListener;", "onExpandStateChanged", "", "isExpanded", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSolveyStreamDetailActivityV9.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveyStreamDetailActivityV9.kt\ncom/mathsolvenow/panda/ui/detail/v9/SolveyStreamDetailActivityV9$setupThinkingViewListeners$2\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,3284:1\n254#2:3285\n*S KotlinDebug\n*F\n+ 1 SolveyStreamDetailActivityV9.kt\ncom/mathsolvenow/panda/ui/detail/v9/SolveyStreamDetailActivityV9$setupThinkingViewListeners$2\n*L\n2489#1:3285\n*E\n"})
public final class SolveyStreamDetailActivityV9$setupThinkingViewListeners$2 implements ThinkingView.OnExpandStateChangeListener {
    public final /* synthetic */ SolveyStreamDetailActivityV9 a;

    public SolveyStreamDetailActivityV9$setupThinkingViewListeners$2(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9) {
        this.a = solveyStreamDetailActivityV9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9) {
        if (solveyStreamDetailActivityV9.isFinishing() || solveyStreamDetailActivityV9.isDestroyed() || !((ActivitySolveyStreamDetailV9Binding) solveyStreamDetailActivityV9.getMDatabind()).thinkingView.isExpanded()) {
            return;
        }
        solveyStreamDetailActivityV9.i0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.panda.ui.detail.v9.ThinkingView.OnExpandStateChangeListener
    public void onExpandStateChanged(boolean isExpanded) {
        if (!isExpanded) {
            this.a.o0();
            if (this.a.layoutSendAskWasVisibleBeforeExpand) {
                this.a.l2(true);
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "ThinkingView收起，恢复显示layoutSendAsk");
                return;
            }
            return;
        }
        ShapeConstraintLayout shapeConstraintLayout = ((ActivitySolveyStreamDetailV9Binding) this.a.getMDatabind()).layoutSendAsk;
        Intrinsics.checkNotNullExpressionValue(shapeConstraintLayout, "layoutSendAsk");
        if (shapeConstraintLayout.getVisibility() == 0) {
            this.a.layoutSendAskWasVisibleBeforeExpand = true;
            ((ActivitySolveyStreamDetailV9Binding) this.a.getMDatabind()).layoutSendAsk.setVisibility(8);
            LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "ThinkingView展开，隐藏layoutSendAsk");
        }
        ShapeConstraintLayout shapeConstraintLayout2 = ((ActivitySolveyStreamDetailV9Binding) this.a.getMDatabind()).layoutSendAsk;
        final SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9 = this.a;
        shapeConstraintLayout2.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.g4
            @Override // java.lang.Runnable
            public final void run() {
                SolveyStreamDetailActivityV9$setupThinkingViewListeners$2.b(solveyStreamDetailActivityV9);
            }
        });
    }
}
