package com.bumptech.glide;

import android.graphics.drawable.Drawable;
import android.widget.AbsListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.bumptech.glide.util.Util;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class ListPreloader<T> implements AbsListView.OnScrollListener {
    public final int a;
    public final PreloadTargetQueue b;
    public final RequestManager c;
    public final PreloadModelProvider<T> d;
    public final PreloadSizeProvider<T> e;
    public int f;
    public int g;
    public int i;
    public int h = -1;
    public boolean j = true;

    public interface PreloadModelProvider<U> {
        @NonNull
        List<U> getPreloadItems(int i);

        @Nullable
        RequestBuilder<?> getPreloadRequestBuilder(@NonNull U u2);
    }

    public interface PreloadSizeProvider<T> {
        @Nullable
        int[] getPreloadSize(@NonNull T t2, int i, int i2);
    }

    public static final class PreloadTargetQueue {
        public final Queue<PreloadTarget> a;

        public PreloadTargetQueue(int i) {
            this.a = Util.createQueue(i);
            for (int i2 = 0; i2 < i; i2++) {
                this.a.offer(new PreloadTarget());
            }
        }

        public PreloadTarget a(int i, int i2) {
            PreloadTarget preloadTargetPoll = this.a.poll();
            this.a.offer(preloadTargetPoll);
            preloadTargetPoll.b = i;
            preloadTargetPoll.a = i2;
            return preloadTargetPoll;
        }
    }

    public ListPreloader(@NonNull RequestManager requestManager, @NonNull PreloadModelProvider<T> preloadModelProvider, @NonNull PreloadSizeProvider<T> preloadSizeProvider, int i) {
        this.c = requestManager;
        this.d = preloadModelProvider;
        this.e = preloadSizeProvider;
        this.a = i;
        this.b = new PreloadTargetQueue(i + 1);
    }

    public final void a() {
        for (int i = 0; i < this.b.a.size(); i++) {
            this.c.clear(this.b.a(0, 0));
        }
    }

    public final void b(int i, int i2) {
        int iMin;
        int iMax;
        if (i < i2) {
            iMax = Math.max(this.f, i);
            iMin = i2;
        } else {
            iMin = Math.min(this.g, i);
            iMax = i2;
        }
        int iMin2 = Math.min(this.i, iMin);
        int iMin3 = Math.min(this.i, Math.max(0, iMax));
        if (i < i2) {
            for (int i3 = iMin3; i3 < iMin2; i3++) {
                d(this.d.getPreloadItems(i3), i3, true);
            }
        } else {
            for (int i4 = iMin2 - 1; i4 >= iMin3; i4--) {
                d(this.d.getPreloadItems(i4), i4, false);
            }
        }
        this.g = iMin3;
        this.f = iMin2;
    }

    public final void c(int i, boolean z2) {
        if (this.j != z2) {
            this.j = z2;
            a();
        }
        b(i, (z2 ? this.a : -this.a) + i);
    }

    public final void d(List<T> list, int i, boolean z2) {
        int size = list.size();
        if (z2) {
            for (int i2 = 0; i2 < size; i2++) {
                e(list.get(i2), i, i2);
            }
            return;
        }
        for (int i3 = size - 1; i3 >= 0; i3--) {
            e(list.get(i3), i, i3);
        }
    }

    public final void e(@Nullable T t2, int i, int i2) {
        int[] preloadSize;
        RequestBuilder<?> preloadRequestBuilder;
        if (t2 == null || (preloadSize = this.e.getPreloadSize(t2, i, i2)) == null || (preloadRequestBuilder = this.d.getPreloadRequestBuilder(t2)) == null) {
            return;
        }
        preloadRequestBuilder.into(this.b.a(preloadSize[0], preloadSize[1]));
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        if (this.i == 0 && i3 == 0) {
            return;
        }
        this.i = i3;
        int i4 = this.h;
        if (i > i4) {
            c(i2 + i, true);
        } else if (i < i4) {
            c(i, false);
        }
        this.h = i;
    }

    public static final class PreloadTarget implements Target<Object> {
        public int a;
        public int b;

        @Nullable
        public Request c;

        @Override // com.bumptech.glide.request.target.Target
        @Nullable
        public Request getRequest() {
            return this.c;
        }

        @Override // com.bumptech.glide.request.target.Target
        public void getSize(@NonNull SizeReadyCallback sizeReadyCallback) {
            sizeReadyCallback.onSizeReady(this.b, this.a);
        }

        @Override // com.bumptech.glide.request.target.Target
        public void setRequest(@Nullable Request request) {
            this.c = request;
        }

        @Override // com.bumptech.glide.manager.LifecycleListener
        public void onDestroy() {
        }

        @Override // com.bumptech.glide.manager.LifecycleListener
        public void onStart() {
        }

        @Override // com.bumptech.glide.manager.LifecycleListener
        public void onStop() {
        }

        @Override // com.bumptech.glide.request.target.Target
        public void onLoadCleared(@Nullable Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.target.Target
        public void removeCallback(@NonNull SizeReadyCallback sizeReadyCallback) {
        }

        @Override // com.bumptech.glide.request.target.Target
        public void onResourceReady(@NonNull Object obj, @Nullable Transition<? super Object> transition) {
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
    }
}
