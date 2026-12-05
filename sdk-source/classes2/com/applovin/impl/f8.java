package com.applovin.impl;

import android.app.Activity;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.Animation;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class f8 {
    private final com.applovin.impl.sdk.k a;
    private final com.applovin.impl.sdk.o b;
    private final View c;

    public f8(View view, com.applovin.impl.sdk.k kVar) {
        this.a = kVar;
        this.b = kVar.O();
        this.c = view;
    }

    public long a(h3 h3Var) {
        long j2;
        if (com.applovin.impl.sdk.o.a()) {
            this.b.a("ViewabilityTracker", "Checking visibility...");
        }
        Point pointB = o0.b(this.c.getContext());
        if (this.c.isShown()) {
            j2 = 0;
        } else {
            if (com.applovin.impl.sdk.o.a()) {
                this.b.b("ViewabilityTracker", "View is hidden");
            }
            j2 = 2;
        }
        if (this.c.getAlpha() < h3Var.j0()) {
            if (com.applovin.impl.sdk.o.a()) {
                this.b.b("ViewabilityTracker", "View is transparent");
            }
            j2 |= 4;
        }
        Animation animation = this.c.getAnimation();
        if (animation != null && animation.hasStarted() && !animation.hasEnded()) {
            if (com.applovin.impl.sdk.o.a()) {
                this.b.b("ViewabilityTracker", "View is animating");
            }
            j2 |= 8;
        }
        if (this.c.getParent() == null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.b.b("ViewabilityTracker", "No parent view found");
            }
            j2 |= 16;
        }
        int iPxToDp = AppLovinSdkUtils.pxToDp(this.c.getContext(), this.c.getWidth());
        if (iPxToDp < Math.min(h3Var.p0(), pointB.x)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.b.b("ViewabilityTracker", "View has width (" + iPxToDp + ") below threshold");
            }
            j2 |= 32;
        }
        int iPxToDp2 = AppLovinSdkUtils.pxToDp(this.c.getContext(), this.c.getHeight());
        if (iPxToDp2 < h3Var.l0()) {
            if (com.applovin.impl.sdk.o.a()) {
                this.b.b("ViewabilityTracker", "View has height (" + iPxToDp2 + ") below threshold");
            }
            j2 |= 64;
        }
        Rect rect = new Rect(0, 0, pointB.x, pointB.y);
        int[] iArr = {-1, -1};
        this.c.getLocationOnScreen(iArr);
        int i2 = iArr[0];
        Rect rect2 = new Rect(i2, iArr[1], this.c.getWidth() + i2, iArr[1] + this.c.getHeight());
        if (!Rect.intersects(rect, rect2)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.b.b("ViewabilityTracker", "Rect (" + rect2 + ") outside of screen's bounds (" + rect + ")");
            }
            j2 |= 128;
        }
        Activity activityB = this.a.e().b();
        if (activityB != null && !e8.a(this.c, activityB)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.b.b("ViewabilityTracker", "View is not in top activity's view hierarchy");
            }
            j2 |= 256;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.b.a("ViewabilityTracker", "Returning flags: " + Long.toBinaryString(j2));
        }
        return j2;
    }
}
