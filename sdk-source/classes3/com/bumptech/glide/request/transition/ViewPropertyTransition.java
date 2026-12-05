package com.bumptech.glide.request.transition;

import android.view.View;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class ViewPropertyTransition<R> implements Transition<R> {
    public final Animator a;

    public interface Animator {
        void animate(View view);
    }

    public ViewPropertyTransition(Animator animator) {
        this.a = animator;
    }

    @Override // com.bumptech.glide.request.transition.Transition
    public boolean transition(R r2, Transition.ViewAdapter viewAdapter) {
        if (viewAdapter.getView() == null) {
            return false;
        }
        this.a.animate(viewAdapter.getView());
        return false;
    }
}
