package com.mathsolvenow.panda.ui.welcome.onboarding;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.mathsolvenow.panda.ui.appweb.AppWebPayload;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: NewOnboardingActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class NewOnboardingActivity$layoutReviewCarousel$2$1 implements ViewPager2.PageTransformer {
    public final /* synthetic */ int a;
    public final /* synthetic */ NewOnboardingActivity b;
    public final /* synthetic */ boolean c;

    public NewOnboardingActivity$layoutReviewCarousel$2$1(int i, NewOnboardingActivity newOnboardingActivity, boolean z) {
        this.a = i;
        this.b = newOnboardingActivity;
        this.c = z;
    }

    public final void transformPage(View view, float f) {
        Intrinsics.checkNotNullParameter(view, AppWebPayload.PRESENTATION_PAGE);
        float fAbs = 1.0f / ((((Math.abs(f) * (this.a + this.b.d0(12))) / this.b.getResources().getDisplayMetrics().density) * (this.c ? 7.0E-4f : 3.0E-4f)) + 1.0f);
        view.setScaleX(fAbs);
        view.setScaleY(fAbs);
        view.setAlpha(this.c ? 1.0f : 1.0f - (RangesKt.coerceAtMost(Math.abs(f) * 2.0f, 1.0f) * 0.4f));
    }
}
