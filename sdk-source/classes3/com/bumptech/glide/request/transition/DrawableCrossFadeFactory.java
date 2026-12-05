package com.bumptech.glide.request.transition;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class DrawableCrossFadeFactory implements TransitionFactory<Drawable> {
    public final int a;
    public final boolean b;
    public DrawableCrossFadeTransition c;

    public static class Builder {
        public final int a;
        public boolean b;

        public Builder() {
            this(300);
        }

        public DrawableCrossFadeFactory build() {
            return new DrawableCrossFadeFactory(this.a, this.b);
        }

        public Builder setCrossFadeEnabled(boolean z2) {
            this.b = z2;
            return this;
        }

        public Builder(int i) {
            this.a = i;
        }
    }

    public DrawableCrossFadeFactory(int i, boolean z2) {
        this.a = i;
        this.b = z2;
    }

    public final Transition<Drawable> a() {
        if (this.c == null) {
            this.c = new DrawableCrossFadeTransition(this.a, this.b);
        }
        return this.c;
    }

    @Override // com.bumptech.glide.request.transition.TransitionFactory
    public Transition<Drawable> build(DataSource dataSource, boolean z2) {
        return dataSource == DataSource.MEMORY_CACHE ? NoTransition.get() : a();
    }
}
