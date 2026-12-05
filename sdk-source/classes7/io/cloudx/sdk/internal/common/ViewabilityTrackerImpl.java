package io.cloudx.sdk.internal.common;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ViewabilityTracker.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000g\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u00011\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017R\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!R\u0014\u0010&\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010!R\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010(R(\u00100\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010*8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010;\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010:R\u0014\u0010>\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010=R \u0010A\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B¨\u0006C"}, d2 = {"Lio/cloudx/sdk/internal/common/ViewabilityTrackerImpl;", "Lio/cloudx/sdk/internal/common/ViewabilityTracker;", "Landroid/view/View;", "view", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlinx/coroutines/flow/StateFlow;", "", "isViewShown", "<init>", "(Landroid/view/View;Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/flow/StateFlow;)V", "", "destroy", "()V", "n", "j", "()Z", "a", "Landroid/view/View;", "b", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "c", "Lkotlinx/coroutines/flow/MutableStateFlow;", "isAttached", "d", "isLifecycleResumed", "e", "isEnoughAreaVisible", "f", "_isViewable", "Lkotlinx/coroutines/Job;", "g", "Lkotlinx/coroutines/Job;", "layoutRecalculationJob", "h", "lifecycleOwnerUpdateJob", "i", "isViewableJob", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroidx/lifecycle/LifecycleEventObserver;", "lifecycleObserver", "Landroidx/lifecycle/LifecycleOwner;", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "k", "Landroidx/lifecycle/LifecycleOwner;", "o", "(Landroidx/lifecycle/LifecycleOwner;)V", "currentLifecycleOwner", "io/cloudx/sdk/internal/common/ViewabilityTrackerImpl$onWindowAttachListener$1", "l", "Lio/cloudx/sdk/internal/common/ViewabilityTrackerImpl$onWindowAttachListener$1;", "onWindowAttachListener", "Landroid/view/ViewTreeObserver$OnScrollChangedListener;", "m", "Landroid/view/ViewTreeObserver$OnScrollChangedListener;", "onScrollChangedListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "onGlobalLayoutListener", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "globalVisibleRect", "p", "Lkotlinx/coroutines/flow/StateFlow;", "isViewable", "()Lkotlinx/coroutines/flow/StateFlow;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ViewabilityTrackerImpl implements ViewabilityTracker {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final View view;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final MutableStateFlow<Boolean> isAttached;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final MutableStateFlow<Boolean> isLifecycleResumed;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final MutableStateFlow<Boolean> isEnoughAreaVisible;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final MutableStateFlow<Boolean> _isViewable;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public Job layoutRecalculationJob;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Job lifecycleOwnerUpdateJob;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Job isViewableJob;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final LifecycleEventObserver lifecycleObserver;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    public LifecycleOwner currentLifecycleOwner;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final ViewabilityTrackerImpl$onWindowAttachListener$1 onWindowAttachListener;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final ViewTreeObserver.OnScrollChangedListener onScrollChangedListener;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Rect globalVisibleRect;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final StateFlow<Boolean> isViewable;

    /* JADX INFO: compiled from: ViewabilityTracker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.view.View$OnAttachStateChangeListener, io.cloudx.sdk.internal.common.ViewabilityTrackerImpl$onWindowAttachListener$1] */
    public ViewabilityTrackerImpl(@NotNull View view, @NotNull CoroutineScope scope, @NotNull StateFlow<Boolean> isViewShown) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(isViewShown, "isViewShown");
        this.view = view;
        this.scope = CoroutineScopeKt.plus(scope, Dispatchers.getMain());
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.valueOf(view.isAttachedToWindow()));
        this.isAttached = MutableStateFlow;
        MutableStateFlow<Boolean> MutableStateFlow2 = StateFlowKt.MutableStateFlow((Object) null);
        this.isLifecycleResumed = MutableStateFlow2;
        MutableStateFlow<Boolean> MutableStateFlow3 = StateFlowKt.MutableStateFlow(Boolean.valueOf(j()));
        this.isEnoughAreaVisible = MutableStateFlow3;
        MutableStateFlow<Boolean> MutableStateFlow4 = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._isViewable = MutableStateFlow4;
        this.lifecycleOwnerUpdateJob = FlowKt.launchIn(FlowKt.onEach(MutableStateFlow, new ViewabilityTrackerImpl$lifecycleOwnerUpdateJob$1(this, null)), scope);
        this.isViewableJob = FlowKt.launchIn(FlowKt.onEach(FlowKt.flowCombine(FlowKt.flowCombine(FlowKt.flowCombine(isViewShown, MutableStateFlow, new ViewabilityTrackerImpl$isViewableJob$1(null)), MutableStateFlow3, new ViewabilityTrackerImpl$isViewableJob$2(null)), MutableStateFlow2, new ViewabilityTrackerImpl$isViewableJob$3(null)), new ViewabilityTrackerImpl$isViewableJob$4(this, null)), scope);
        this.lifecycleObserver = new LifecycleEventObserver() { // from class: io.cloudx.sdk.internal.common.b
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                ViewabilityTrackerImpl.k(this.a, lifecycleOwner, event);
            }
        };
        ?? r8 = new View.OnAttachStateChangeListener() { // from class: io.cloudx.sdk.internal.common.ViewabilityTrackerImpl$onWindowAttachListener$1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                this.a.isAttached.setValue(Boolean.TRUE);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                this.a.isAttached.setValue(Boolean.FALSE);
            }
        };
        view.addOnAttachStateChangeListener(r8);
        this.onWindowAttachListener = r8;
        ViewTreeObserver.OnScrollChangedListener onScrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: io.cloudx.sdk.internal.common.c
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                ViewabilityTrackerImpl.m(this.a);
            }
        };
        view.getViewTreeObserver().addOnScrollChangedListener(onScrollChangedListener);
        this.onScrollChangedListener = onScrollChangedListener;
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: io.cloudx.sdk.internal.common.d
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                ViewabilityTrackerImpl.l(this.a);
            }
        };
        view.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
        this.onGlobalLayoutListener = onGlobalLayoutListener;
        this.globalVisibleRect = new Rect(0, 0, 0, 0);
        this.isViewable = MutableStateFlow4;
    }

    public static final void k(ViewabilityTrackerImpl viewabilityTrackerImpl, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
        if (i == 1) {
            viewabilityTrackerImpl.isLifecycleResumed.setValue(Boolean.FALSE);
        } else {
            if (i != 2) {
                return;
            }
            viewabilityTrackerImpl.isLifecycleResumed.setValue(Boolean.TRUE);
        }
    }

    public static final void l(ViewabilityTrackerImpl viewabilityTrackerImpl) {
        viewabilityTrackerImpl.n();
    }

    public static final void m(ViewabilityTrackerImpl viewabilityTrackerImpl) {
        viewabilityTrackerImpl.n();
    }

    @Override // io.cloudx.sdk.CloudXDestroyable
    public void destroy() {
        this.view.removeOnAttachStateChangeListener(this.onWindowAttachListener);
        ViewTreeObserver viewTreeObserver = this.view.getViewTreeObserver();
        viewTreeObserver.removeOnGlobalLayoutListener(this.onGlobalLayoutListener);
        viewTreeObserver.removeOnScrollChangedListener(this.onScrollChangedListener);
        o(null);
        Job.DefaultImpls.cancel$default(this.isViewableJob, (CancellationException) null, 1, (Object) null);
        Job.DefaultImpls.cancel$default(this.lifecycleOwnerUpdateJob, (CancellationException) null, 1, (Object) null);
        Job job = this.layoutRecalculationJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // io.cloudx.sdk.internal.common.ViewabilityTracker
    @NotNull
    public StateFlow<Boolean> isViewable() {
        return this.isViewable;
    }

    public final boolean j() {
        return this.view.getGlobalVisibleRect(this.globalVisibleRect);
    }

    public final void n() {
        Job job = this.layoutRecalculationJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.layoutRecalculationJob = BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new ViewabilityTrackerImpl$recalculateIsEnoughAreaVisible$1(this, null), 3, (Object) null);
    }

    public final void o(LifecycleOwner lifecycleOwner) {
        Lifecycle lifecycle;
        Lifecycle lifecycle2;
        LifecycleOwner lifecycleOwner2 = this.currentLifecycleOwner;
        if (Intrinsics.areEqual(lifecycleOwner2, lifecycleOwner)) {
            return;
        }
        this.currentLifecycleOwner = lifecycleOwner;
        if (lifecycleOwner2 != null && (lifecycle2 = lifecycleOwner2.getLifecycle()) != null) {
            lifecycle2.removeObserver(this.lifecycleObserver);
        }
        this.isLifecycleResumed.setValue((Object) null);
        if (lifecycleOwner == null || (lifecycle = lifecycleOwner.getLifecycle()) == null) {
            return;
        }
        lifecycle.addObserver(this.lifecycleObserver);
    }
}
