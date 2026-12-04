package com.mathsolvenow.panda.ui.view;

import kotlin.Metadata;

/* JADX INFO: compiled from: VipAIContrastView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/mathsolvenow/panda/ui/view/VipAIContrastView$setupPriceContrastListener$1", "Lcom/mathsolvenow/panda/ui/view/OnLayoutOrientationChangedListener;", "onLayoutOrientationChanged", "", "isVertical", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VipAIContrastView$setupPriceContrastListener$1 implements OnLayoutOrientationChangedListener {
    public final /* synthetic */ VipAIContrastView a;

    public VipAIContrastView$setupPriceContrastListener$1(VipAIContrastView vipAIContrastView) {
        this.a = vipAIContrastView;
    }

    public static final void b(VipAIContrastView vipAIContrastView, boolean z) {
        vipAIContrastView.a();
        OnLayoutOrientationChangedListener onLayoutOrientationChangedListener = vipAIContrastView.layoutOrientationListener;
        if (onLayoutOrientationChangedListener != null) {
            onLayoutOrientationChangedListener.onLayoutOrientationChanged(z);
        }
    }

    @Override // com.mathsolvenow.panda.ui.view.OnLayoutOrientationChangedListener
    public void onLayoutOrientationChanged(final boolean isVertical) {
        this.a.isVerticalLayout = isVertical;
        final VipAIContrastView vipAIContrastView = this.a;
        vipAIContrastView.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.view.y2
            @Override // java.lang.Runnable
            public final void run() {
                VipAIContrastView$setupPriceContrastListener$1.b(vipAIContrastView, isVertical);
            }
        });
    }
}
