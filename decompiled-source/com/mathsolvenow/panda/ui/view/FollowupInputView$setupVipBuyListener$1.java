package com.mathsolvenow.panda.ui.view;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.viewmodel.QSViewModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FollowupInputView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/mathsolvenow/panda/ui/view/FollowupInputView$setupVipBuyListener$1", "Landroidx/lifecycle/LifecycleEventObserver;", "onStateChanged", "", "source", "Landroidx/lifecycle/LifecycleOwner;", "event", "Landroidx/lifecycle/Lifecycle$Event;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FollowupInputView$setupVipBuyListener$1 implements LifecycleEventObserver {
    public final /* synthetic */ FollowupInputView a;
    public final /* synthetic */ LifecycleOwner b;

    public FollowupInputView$setupVipBuyListener$1(FollowupInputView followupInputView, LifecycleOwner lifecycleOwner) {
        this.a = followupInputView;
        this.b = lifecycleOwner;
    }

    public static final void b(FollowupInputView followupInputView, Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && followupInputView.isLocked) {
            LogUtils.INSTANCE.debugInfo(followupInputView.TAG, "✅ VIP购买成功，通知外部解除追问锁定");
            followupInputView.setLocked(false);
            Function0 function0 = followupInputView.onUnlockCallback;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event != Lifecycle.Event.ON_CREATE || this.a.hasSetupVipListener) {
            return;
        }
        Observable observable = LiveEventBus.get(QSViewModel.VIP_BUY_STATUS, Boolean.TYPE);
        LifecycleOwner lifecycleOwner = this.b;
        final FollowupInputView followupInputView = this.a;
        observable.observe(lifecycleOwner, new Observer() { // from class: com.mathsolvenow.panda.ui.view.b0
            public final void onChanged(Object obj) {
                FollowupInputView$setupVipBuyListener$1.b(followupInputView, (Boolean) obj);
            }
        });
        this.a.hasSetupVipListener = true;
    }
}
