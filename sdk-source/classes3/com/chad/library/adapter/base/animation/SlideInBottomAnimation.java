package com.chad.library.adapter.base.animation;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: SlideInBottomAnimation.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/chad/library/adapter/base/animation/SlideInBottomAnimation;", "Lcom/chad/library/adapter/base/animation/ItemAnimator;", "", "duration", "<init>", "(J)V", "Landroid/view/View;", ViewHierarchyConstants.VIEW_KEY, "Landroid/animation/Animator;", "animator", "(Landroid/view/View;)Landroid/animation/Animator;", "a", "J", "Landroid/view/animation/DecelerateInterpolator;", "b", "Landroid/view/animation/DecelerateInterpolator;", "interpolator", "com.github.CymChad.brvah"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SlideInBottomAnimation implements ItemAnimator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long duration;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final DecelerateInterpolator interpolator;

    @JvmOverloads
    public SlideInBottomAnimation() {
        this(0L, 1, null);
    }

    @Override // com.chad.library.adapter.base.animation.ItemAnimator
    @NotNull
    public Animator animator(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, ViewHierarchyConstants.VIEW_KEY);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", view.getMeasuredHeight(), 0.0f);
        objectAnimatorOfFloat.setDuration(this.duration);
        objectAnimatorOfFloat.setInterpolator(this.interpolator);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "animator");
        return objectAnimatorOfFloat;
    }

    @JvmOverloads
    public SlideInBottomAnimation(long j) {
        this.duration = j;
        this.interpolator = new DecelerateInterpolator(1.3f);
    }

    public /* synthetic */ SlideInBottomAnimation(long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 400L : j);
    }
}
