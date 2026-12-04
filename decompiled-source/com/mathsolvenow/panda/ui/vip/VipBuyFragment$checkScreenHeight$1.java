package com.mathsolvenow.panda.ui.vip;

import com.mathsolvenow.panda.databinding.ActivityVipMoreAiBuyBinding;
import com.mathsolvenow.panda.ui.view.OnLayoutOrientationChangedListener;
import com.mathsolvenow.panda.ui.view.VipAIContrastView;
import kotlin.Metadata;

/* JADX INFO: compiled from: VipBuyFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/mathsolvenow/panda/ui/vip/VipBuyFragment$checkScreenHeight$1", "Lcom/mathsolvenow/panda/ui/view/OnLayoutOrientationChangedListener;", "onLayoutOrientationChanged", "", "isVertical", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VipBuyFragment$checkScreenHeight$1 implements OnLayoutOrientationChangedListener {
    public final /* synthetic */ VipBuyFragment a;

    public VipBuyFragment$checkScreenHeight$1(VipBuyFragment vipBuyFragment) {
        this.a = vipBuyFragment;
    }

    public static final void b(VipBuyFragment vipBuyFragment) {
        if (VipBuyFragment.access$getBindingOrNull(vipBuyFragment) != null) {
            vipBuyFragment.w();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.panda.ui.view.OnLayoutOrientationChangedListener
    public void onLayoutOrientationChanged(boolean isVertical) {
        VipAIContrastView vipAIContrastView = ((ActivityVipMoreAiBuyBinding) this.a.getMViewBind()).priceContrastView;
        final VipBuyFragment vipBuyFragment = this.a;
        vipAIContrastView.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.vip.q
            @Override // java.lang.Runnable
            public final void run() {
                VipBuyFragment$checkScreenHeight$1.b(vipBuyFragment);
            }
        });
    }
}
