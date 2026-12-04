package com.mathsolvenow.panda.ui.welcome.onboarding;

import android.view.View;
import com.mathsolvenow.panda.databinding.ViewOnboardingSocialBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: View.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "androidx/core/view/ViewKt$doOnPreDraw$1"}, k = 3, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnPreDraw$1\n+ 2 NewOnboardingActivity.kt\ncom/mathsolvenow/panda/ui/welcome/onboarding/NewOnboardingActivity\n*L\n1#1,414:1\n504#2:415\n*E\n"})
public final class NewOnboardingActivity$layoutReviewCarousel$lambda$52$$inlined$doOnPreDraw$1 implements Runnable {
    public final /* synthetic */ View a;
    public final /* synthetic */ ViewOnboardingSocialBinding b;

    public NewOnboardingActivity$layoutReviewCarousel$lambda$52$$inlined$doOnPreDraw$1(View view, ViewOnboardingSocialBinding viewOnboardingSocialBinding) {
        this.a = view;
        this.b = viewOnboardingSocialBinding;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.reviews.requestTransform();
    }
}
