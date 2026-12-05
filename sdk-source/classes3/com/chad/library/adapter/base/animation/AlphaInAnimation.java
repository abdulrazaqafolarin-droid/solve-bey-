package com.chad.library.adapter.base.animation;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AlphaInAnimation.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u001d\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/chad/library/adapter/base/animation/AlphaInAnimation;", "Lcom/chad/library/adapter/base/animation/ItemAnimator;", "", "duration", "", "mFrom", "<init>", "(JF)V", "Landroid/view/View;", ViewHierarchyConstants.VIEW_KEY, "Landroid/animation/Animator;", "animator", "(Landroid/view/View;)Landroid/animation/Animator;", "a", "J", "b", "F", "Landroid/view/animation/LinearInterpolator;", "c", "Landroid/view/animation/LinearInterpolator;", "interpolator", "Companion", "com.github.CymChad.brvah"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AlphaInAnimation implements ItemAnimator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long duration;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final float mFrom;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final LinearInterpolator interpolator;

    @JvmOverloads
    public AlphaInAnimation() {
        this(0L, 0.0f, 3, null);
    }

    @Override // com.chad.library.adapter.base.animation.ItemAnimator
    @NotNull
    public Animator animator(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, ViewHierarchyConstants.VIEW_KEY);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", this.mFrom, 1.0f);
        objectAnimatorOfFloat.setDuration(this.duration);
        objectAnimatorOfFloat.setInterpolator(this.interpolator);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "animator");
        return objectAnimatorOfFloat;
    }

    @JvmOverloads
    public AlphaInAnimation(long j) {
        this(j, 0.0f, 2, null);
    }

    @JvmOverloads
    public AlphaInAnimation(long j, float f) {
        this.duration = j;
        this.mFrom = f;
        this.interpolator = new LinearInterpolator();
    }

    public /* synthetic */ AlphaInAnimation(long j, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 300L : j, (i & 2) != 0 ? 0.0f : f);
    }
}
