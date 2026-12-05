package com.bumptech.glide.request.transition;

import com.bumptech.glide.load.DataSource;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class NoTransition<R> implements Transition<R> {
    public static final NoTransition<?> a = new NoTransition<>();
    public static final TransitionFactory<?> b = new NoAnimationFactory();

    public static class NoAnimationFactory<R> implements TransitionFactory<R> {
        @Override // com.bumptech.glide.request.transition.TransitionFactory
        public Transition<R> build(DataSource dataSource, boolean z2) {
            return NoTransition.a;
        }
    }

    public static <R> Transition<R> get() {
        return a;
    }

    public static <R> TransitionFactory<R> getFactory() {
        return (TransitionFactory<R>) b;
    }

    @Override // com.bumptech.glide.request.transition.Transition
    public boolean transition(Object obj, Transition.ViewAdapter viewAdapter) {
        return false;
    }
}
