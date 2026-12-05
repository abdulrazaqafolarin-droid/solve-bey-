package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.bumptech.glide.signature.ObjectKey;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class GifFrameLoader {
    public final GifDecoder a;
    public final Handler b;
    public final List<FrameCallback> c;
    public final RequestManager d;
    public final BitmapPool e;
    public boolean f;
    public boolean g;
    public boolean h;
    public RequestBuilder<Bitmap> i;
    public DelayTarget j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public DelayTarget f117l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Bitmap f118m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Transformation<Bitmap> f119n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public DelayTarget f120o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public OnEveryFrameListener f121p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f122q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f123r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f124s;

    @VisibleForTesting
    public static class DelayTarget extends CustomTarget<Bitmap> {
        public final Handler d;
        public final int e;
        public final long f;
        public Bitmap g;

        public DelayTarget(Handler handler, int i, long j) {
            this.d = handler;
            this.e = i;
            this.f = j;
        }

        public Bitmap a() {
            return this.g;
        }

        @Override // com.bumptech.glide.request.target.Target
        public void onLoadCleared(@Nullable Drawable drawable) {
            this.g = null;
        }

        @Override // com.bumptech.glide.request.target.Target
        public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
            onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
        }

        public void onResourceReady(@NonNull Bitmap bitmap, @Nullable Transition<? super Bitmap> transition) {
            this.g = bitmap;
            this.d.sendMessageAtTime(this.d.obtainMessage(1, this), this.f);
        }
    }

    public interface FrameCallback {
        void onFrameReady();
    }

    public class FrameLoaderCallback implements Handler.Callback {
        public FrameLoaderCallback() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                GifFrameLoader.this.o((DelayTarget) message.obj);
                return true;
            }
            if (i != 2) {
                return false;
            }
            GifFrameLoader.this.d.clear((DelayTarget) message.obj);
            return false;
        }
    }

    @VisibleForTesting
    public interface OnEveryFrameListener {
        void onFrameReady();
    }

    public GifFrameLoader(Glide glide, GifDecoder gifDecoder, int i, int i2, Transformation<Bitmap> transformation, Bitmap bitmap) {
        this(glide.getBitmapPool(), Glide.with(glide.getContext()), gifDecoder, null, k(Glide.with(glide.getContext()), i, i2), transformation, bitmap);
    }

    public static Key g() {
        return new ObjectKey(Double.valueOf(Math.random()));
    }

    public static RequestBuilder<Bitmap> k(RequestManager requestManager, int i, int i2) {
        return requestManager.asBitmap().apply((BaseRequestOptions<?>) RequestOptions.diskCacheStrategyOf(DiskCacheStrategy.NONE).useAnimationPool(true).skipMemoryCache(true).override(i, i2));
    }

    public void a() {
        this.c.clear();
        p();
        t();
        DelayTarget delayTarget = this.j;
        if (delayTarget != null) {
            this.d.clear(delayTarget);
            this.j = null;
        }
        DelayTarget delayTarget2 = this.f117l;
        if (delayTarget2 != null) {
            this.d.clear(delayTarget2);
            this.f117l = null;
        }
        DelayTarget delayTarget3 = this.f120o;
        if (delayTarget3 != null) {
            this.d.clear(delayTarget3);
            this.f120o = null;
        }
        this.a.clear();
        this.k = true;
    }

    public ByteBuffer b() {
        return this.a.getData().asReadOnlyBuffer();
    }

    public Bitmap c() {
        DelayTarget delayTarget = this.j;
        return delayTarget != null ? delayTarget.a() : this.f118m;
    }

    public int d() {
        DelayTarget delayTarget = this.j;
        if (delayTarget != null) {
            return delayTarget.e;
        }
        return -1;
    }

    public Bitmap e() {
        return this.f118m;
    }

    public int f() {
        return this.a.getFrameCount();
    }

    public Transformation<Bitmap> h() {
        return this.f119n;
    }

    public int i() {
        return this.f124s;
    }

    public int j() {
        return this.a.getTotalIterationCount();
    }

    public int l() {
        return this.a.getByteSize() + this.f122q;
    }

    public int m() {
        return this.f123r;
    }

    public final void n() {
        if (!this.f || this.g) {
            return;
        }
        if (this.h) {
            Preconditions.checkArgument(this.f120o == null, "Pending target must be null when starting from the first frame");
            this.a.resetFrameIndex();
            this.h = false;
        }
        DelayTarget delayTarget = this.f120o;
        if (delayTarget != null) {
            this.f120o = null;
            o(delayTarget);
            return;
        }
        this.g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) this.a.getNextDelay());
        this.a.advance();
        this.f117l = new DelayTarget(this.b, this.a.getCurrentFrameIndex(), jUptimeMillis);
        this.i.apply((BaseRequestOptions<?>) RequestOptions.signatureOf(g())).m6load((Object) this.a).into(this.f117l);
    }

    @VisibleForTesting
    public void o(DelayTarget delayTarget) {
        OnEveryFrameListener onEveryFrameListener = this.f121p;
        if (onEveryFrameListener != null) {
            onEveryFrameListener.onFrameReady();
        }
        this.g = false;
        if (this.k) {
            this.b.obtainMessage(2, delayTarget).sendToTarget();
            return;
        }
        if (!this.f) {
            if (this.h) {
                this.b.obtainMessage(2, delayTarget).sendToTarget();
                return;
            } else {
                this.f120o = delayTarget;
                return;
            }
        }
        if (delayTarget.a() != null) {
            p();
            DelayTarget delayTarget2 = this.j;
            this.j = delayTarget;
            for (int size = this.c.size() - 1; size >= 0; size--) {
                this.c.get(size).onFrameReady();
            }
            if (delayTarget2 != null) {
                this.b.obtainMessage(2, delayTarget2).sendToTarget();
            }
        }
        n();
    }

    public final void p() {
        Bitmap bitmap = this.f118m;
        if (bitmap != null) {
            this.e.put(bitmap);
            this.f118m = null;
        }
    }

    public void q(Transformation<Bitmap> transformation, Bitmap bitmap) {
        this.f119n = (Transformation) Preconditions.checkNotNull(transformation);
        this.f118m = (Bitmap) Preconditions.checkNotNull(bitmap);
        this.i = this.i.apply((BaseRequestOptions<?>) new RequestOptions().transform(transformation));
        this.f122q = Util.getBitmapByteSize(bitmap);
        this.f123r = bitmap.getWidth();
        this.f124s = bitmap.getHeight();
    }

    public void r() {
        Preconditions.checkArgument(!this.f, "Can't restart a running animation");
        this.h = true;
        DelayTarget delayTarget = this.f120o;
        if (delayTarget != null) {
            this.d.clear(delayTarget);
            this.f120o = null;
        }
    }

    public final void s() {
        if (this.f) {
            return;
        }
        this.f = true;
        this.k = false;
        n();
    }

    public final void t() {
        this.f = false;
    }

    public void u(FrameCallback frameCallback) {
        if (this.k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.c.contains(frameCallback)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = this.c.isEmpty();
        this.c.add(frameCallback);
        if (zIsEmpty) {
            s();
        }
    }

    public void v(FrameCallback frameCallback) {
        this.c.remove(frameCallback);
        if (this.c.isEmpty()) {
            t();
        }
    }

    public GifFrameLoader(BitmapPool bitmapPool, RequestManager requestManager, GifDecoder gifDecoder, Handler handler, RequestBuilder<Bitmap> requestBuilder, Transformation<Bitmap> transformation, Bitmap bitmap) {
        this.c = new ArrayList();
        this.d = requestManager;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new FrameLoaderCallback()) : handler;
        this.e = bitmapPool;
        this.b = handler;
        this.i = requestBuilder;
        this.a = gifDecoder;
        q(transformation, bitmap);
    }
}
