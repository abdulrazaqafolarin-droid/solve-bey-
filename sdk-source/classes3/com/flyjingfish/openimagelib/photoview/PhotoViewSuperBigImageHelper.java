package com.flyjingfish.openimagelib.photoview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import com.flyjingfish.openimagelib.utils.BitmapUtils;
import com.flyjingfish.openimagelib.utils.OpenImageLogUtils;
import com.flyjingfish.openimagelib.utils.ScreenUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class PhotoViewSuperBigImageHelper {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static float f449t;
    public final PhotoView a;
    public int b;
    public int c;
    public int d;
    public int e;
    public boolean f;
    public SkiaImageRegionDecoder g;
    public int[] i;
    public boolean j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public RectF f450l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f451m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f452n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f453o;
    public final ReadWriteLock h = new ReentrantReadWriteLock(true);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Matrix f454p = new Matrix();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Matrix f455q = new Matrix();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Handler f456r = new Handler(Looper.getMainLooper()) { // from class: com.flyjingfish.openimagelib.photoview.PhotoViewSuperBigImageHelper.2
        public BitmapLoadTask a;

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            if (message.what == 2 && PhotoViewSuperBigImageHelper.this.f && PhotoViewSuperBigImageHelper.this.b != 0 && PhotoViewSuperBigImageHelper.this.c != 0 && PhotoViewSuperBigImageHelper.this.f453o) {
                RectF rectF = (RectF) message.obj;
                if (rectF.width() <= PhotoViewSuperBigImageHelper.this.b && rectF.height() <= PhotoViewSuperBigImageHelper.this.c) {
                    PhotoViewSuperBigImageHelper.this.a.c();
                    return;
                }
                BitmapLoadTask bitmapLoadTask = this.a;
                if (bitmapLoadTask != null) {
                    bitmapLoadTask.cancel(true);
                }
                PhotoViewSuperBigImageHelper photoViewSuperBigImageHelper = PhotoViewSuperBigImageHelper.this;
                BitmapLoadTask bitmapLoadTask2 = new BitmapLoadTask(photoViewSuperBigImageHelper, photoViewSuperBigImageHelper.g, rectF, PhotoViewSuperBigImageHelper.this.i, PhotoViewSuperBigImageHelper.this.k);
                this.a = bitmapLoadTask2;
                PhotoViewSuperBigImageHelper.this.v(bitmapLoadTask2);
            }
        }
    };

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Executor f457s = AsyncTask.THREAD_POOL_EXECUTOR;

    public static class BitmapLoadTask extends AsyncTask<Void, Void, DecoderBitmap> {
        public final WeakReference<PhotoViewSuperBigImageHelper> a;
        public final WeakReference<ImageRegionDecoder> b;
        public final RectF c;
        public final int[] d;
        public final int e;
        public final int f;
        public final int g;

        public BitmapLoadTask(PhotoViewSuperBigImageHelper photoViewSuperBigImageHelper, ImageRegionDecoder imageRegionDecoder, RectF rectF, int[] iArr, int i) {
            this.a = new WeakReference<>(photoViewSuperBigImageHelper);
            this.b = new WeakReference<>(imageRegionDecoder);
            this.c = new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom);
            this.d = iArr;
            this.g = i;
            this.e = photoViewSuperBigImageHelper.z();
            this.f = photoViewSuperBigImageHelper.y();
        }

        public static int a(Rect rect, int i, int i2) {
            int iWidth = rect.width();
            int iHeight = rect.height();
            int i3 = 1;
            while (true) {
                int i4 = i3 * 2;
                if (iWidth / i4 < i || iHeight / i4 < i2) {
                    break;
                }
                i3 = i4;
            }
            return i3;
        }

        public static Bitmap d(Bitmap bitmap, float f, int i, int i2) {
            Matrix matrix = new Matrix();
            matrix.postRotate(f, i, i2);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            OpenImageLogUtils.logE("rotateBitmap", "source=" + bitmap.getWidth() + "," + bitmap.getHeight() + "newBitmap=" + bitmapCreateBitmap.getWidth() + "," + bitmapCreateBitmap.getHeight());
            return bitmapCreateBitmap;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DecoderBitmap doInBackground(Void... voidArr) {
            int iAbs;
            int i;
            int iAbs2;
            int i2;
            int iWidth;
            int i3;
            int iHeight;
            int i4;
            try {
                PhotoViewSuperBigImageHelper photoViewSuperBigImageHelper = this.a.get();
                ImageRegionDecoder imageRegionDecoder = this.b.get();
                if (imageRegionDecoder == null || photoViewSuperBigImageHelper == null || !imageRegionDecoder.isReady() || isCancelled()) {
                    return null;
                }
                photoViewSuperBigImageHelper.h.readLock().lock();
                try {
                    if (!imageRegionDecoder.isReady()) {
                        photoViewSuperBigImageHelper.h.readLock().unlock();
                        return null;
                    }
                    RectF rectF = this.c;
                    float f = rectF.left;
                    if (f > 0.0f) {
                        i = (int) f;
                        iAbs = 0;
                    } else {
                        iAbs = (int) Math.abs(f);
                        i = 0;
                    }
                    float f2 = rectF.top;
                    if (f2 > 0.0f) {
                        i2 = (int) f2;
                        iAbs2 = 0;
                    } else {
                        iAbs2 = (int) Math.abs(f2);
                        i2 = 0;
                    }
                    if (rectF.right > this.e) {
                        float fWidth = rectF.width();
                        float f3 = rectF.right;
                        i3 = this.e;
                        iWidth = (int) (fWidth - (f3 - i3));
                    } else {
                        iWidth = (int) rectF.width();
                        i3 = (int) rectF.right;
                    }
                    if (rectF.bottom > this.f) {
                        float fHeight = rectF.height();
                        float f4 = rectF.bottom;
                        i4 = this.f;
                        iHeight = (int) (fHeight - (f4 - i4));
                    } else {
                        iHeight = (int) rectF.height();
                        i4 = (int) rectF.bottom;
                    }
                    float fHeight2 = rectF.height() / this.d[1];
                    int i5 = this.g;
                    if (i5 == 90 || i5 == 270) {
                        fHeight2 = rectF.height() / this.d[0];
                    }
                    float f5 = iAbs;
                    if (f5 - PhotoViewSuperBigImageHelper.f449t > 0.0f) {
                        float unused = PhotoViewSuperBigImageHelper.f449t;
                    }
                    float f6 = iAbs2;
                    if (f6 - PhotoViewSuperBigImageHelper.f449t > 0.0f) {
                        float unused2 = PhotoViewSuperBigImageHelper.f449t;
                    }
                    float f7 = iWidth;
                    if (PhotoViewSuperBigImageHelper.f449t + f7 > rectF.width()) {
                        rectF.width();
                    } else {
                        float unused3 = PhotoViewSuperBigImageHelper.f449t;
                    }
                    float f8 = iHeight;
                    if (PhotoViewSuperBigImageHelper.f449t + f8 > rectF.height()) {
                        rectF.height();
                    } else {
                        float unused4 = PhotoViewSuperBigImageHelper.f449t;
                    }
                    Rect rect = new Rect((int) (f5 / fHeight2), (int) (f6 / fHeight2), (int) (f7 / fHeight2), (int) (f8 / fHeight2));
                    RectF rectF2 = new RectF(i, i2, i3, i4);
                    int iA = a(rect, (int) rectF2.width(), (int) rectF2.height());
                    RectF rectF3 = new RectF(rect.left, rect.top, rect.right, rect.bottom);
                    PhotoViewSuperBigImageHelper.D(rectF3, this.g, this.d);
                    try {
                        Bitmap bitmapB = imageRegionDecoder.b(new Rect((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom), iA);
                        DecoderBitmap decoderBitmap = new DecoderBitmap(d(bitmapB, this.g, bitmapB.getWidth() / 2, bitmapB.getHeight() / 2), rectF2, rectF);
                        photoViewSuperBigImageHelper.h.readLock().unlock();
                        return decoderBitmap;
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                } catch (Throwable th) {
                    photoViewSuperBigImageHelper.h.readLock().unlock();
                    throw th;
                }
            } catch (Exception | OutOfMemoryError unused5) {
                return null;
            }
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(DecoderBitmap decoderBitmap) {
            PhotoViewSuperBigImageHelper photoViewSuperBigImageHelper = this.a.get();
            if (photoViewSuperBigImageHelper == null || decoderBitmap == null) {
                return;
            }
            photoViewSuperBigImageHelper.F(decoderBitmap);
        }
    }

    public static class DecoderBitmap {
        public Bitmap a;
        public RectF b;
        public RectF c;

        public DecoderBitmap(Bitmap bitmap, RectF rectF, RectF rectF2) {
            this.a = bitmap;
            this.b = rectF;
            this.c = rectF2;
        }
    }

    public static class DecoderInitTask extends AsyncTask<Void, Void, Boolean> {
        public final WeakReference<PhotoViewSuperBigImageHelper> a;
        public final WeakReference<Context> b;
        public final WeakReference<ImageRegionDecoder> c;
        public final String d;

        public DecoderInitTask(Context context, PhotoViewSuperBigImageHelper photoViewSuperBigImageHelper, ImageRegionDecoder imageRegionDecoder, String str) {
            this.a = new WeakReference<>(photoViewSuperBigImageHelper);
            this.b = new WeakReference<>(context);
            this.c = new WeakReference<>(imageRegionDecoder);
            this.d = str;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean doInBackground(Void... voidArr) {
            try {
                Context context = this.b.get();
                ImageRegionDecoder imageRegionDecoder = this.c.get();
                if (context != null && imageRegionDecoder != null) {
                    imageRegionDecoder.a(context, SkiaImageRegionDecoder.e(this.d));
                    return Boolean.TRUE;
                }
            } catch (Exception unused) {
            }
            return Boolean.FALSE;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Boolean bool) {
            PhotoViewSuperBigImageHelper photoViewSuperBigImageHelper = this.a.get();
            if (photoViewSuperBigImageHelper != null) {
                photoViewSuperBigImageHelper.f453o = bool.booleanValue();
            }
        }
    }

    public class MyOnGlobalLayoutListener implements ViewTreeObserver.OnGlobalLayoutListener {
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            PhotoViewSuperBigImageHelper.f449t = Math.max(PhotoViewSuperBigImageHelper.this.a.getWidth() / 2.0f, ScreenUtils.dp2px(PhotoViewSuperBigImageHelper.this.a.getContext(), 100.0f));
            PhotoViewSuperBigImageHelper.this.f451m = true;
            PhotoViewSuperBigImageHelper photoViewSuperBigImageHelper = PhotoViewSuperBigImageHelper.this;
            photoViewSuperBigImageHelper.d = photoViewSuperBigImageHelper.a.getWidth();
            PhotoViewSuperBigImageHelper photoViewSuperBigImageHelper2 = PhotoViewSuperBigImageHelper.this;
            photoViewSuperBigImageHelper2.e = photoViewSuperBigImageHelper2.a.getHeight();
            PhotoViewSuperBigImageHelper.this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }

        public MyOnGlobalLayoutListener() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoViewSuperBigImageHelper(PhotoView photoView) {
        this.a = photoView;
        f449t = ScreenUtils.dp2px(photoView.getContext(), 100.0f);
        photoView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.flyjingfish.openimagelib.photoview.PhotoViewSuperBigImageHelper.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                PhotoViewSuperBigImageHelper.this.f456r.removeCallbacksAndMessages(null);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
            }
        });
        photoView.getViewTreeObserver().addOnGlobalLayoutListener(new MyOnGlobalLayoutListener());
    }

    public static void D(RectF rectF, int i, int[] iArr) {
        RectF rectF2 = new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom);
        if (i == 90) {
            rectF.left = rectF2.top;
            rectF.top = iArr[1] - rectF2.right;
            rectF.right = rectF2.bottom;
            rectF.bottom = rectF2.width() + rectF.top;
            return;
        }
        if (i == 270) {
            rectF.left = iArr[0] - rectF2.bottom;
            rectF.top = rectF2.left;
            rectF.right = rectF2.height() + rectF.left;
            rectF.bottom = rectF2.right;
            return;
        }
        if (i == 180) {
            float f = iArr[0] - rectF2.left;
            rectF.left = f;
            rectF.top = iArr[1] - rectF2.top;
            rectF.right = f + rectF2.width();
            rectF.bottom = rectF.top + rectF2.height();
        }
    }

    public final void A() {
        int[] iArr;
        if (this.j || (iArr = this.i) == null) {
            return;
        }
        int i = iArr[0];
        int i2 = this.b;
        boolean z2 = i > i2 && iArr[1] > this.c;
        int i3 = this.k;
        if (i3 == 90 || i3 == 270) {
            z2 = iArr[1] > i2 && i > this.c;
        }
        if (z2) {
            float fMin = Math.min((z() * 1.0f) / this.b, (y() * 1.0f) / this.c);
            this.g = new SkiaImageRegionDecoder();
            this.f = true;
            int[] iArr2 = this.i;
            try {
                this.a.setMaximumScale(((Math.max(iArr2[0], iArr2[1]) * 1.0f) / Math.max(this.b, this.c)) / fMin);
            } catch (Exception unused) {
            }
            v(new DecoderInitTask(this.a.getContext(), this, this.g, this.f452n));
        }
    }

    public final /* synthetic */ void B(String str, int[] iArr, boolean z2, int i) {
        this.i = iArr;
        this.j = z2;
        this.k = i;
        if (this.f451m) {
            A();
        } else {
            this.a.getViewTreeObserver().addOnGlobalLayoutListener(new MyOnGlobalLayoutListener() { // from class: com.flyjingfish.openimagelib.photoview.PhotoViewSuperBigImageHelper.3
                @Override // com.flyjingfish.openimagelib.photoview.PhotoViewSuperBigImageHelper.MyOnGlobalLayoutListener, android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    PhotoViewSuperBigImageHelper.this.A();
                }
            });
        }
    }

    public void C(RectF rectF) {
        this.f450l = rectF;
        G();
    }

    public void E(String str) {
        this.f452n = str;
        Drawable drawableX = x();
        if (drawableX == null || str == null || "gif".equalsIgnoreCase(BitmapUtils.getImageTypeWithMime(this.a.getContext(), str))) {
            return;
        }
        this.b = drawableX.getIntrinsicWidth();
        this.c = drawableX.getIntrinsicHeight();
        LoadImageUtils.INSTANCE.g(this.a.getContext(), str, new OnLocalRealFinishListener() { // from class: com.flyjingfish.openimagelib.photoview.h
            @Override // com.flyjingfish.openimagelib.photoview.OnLocalRealFinishListener
            public final void a(String str2, int[] iArr, boolean z2, int i) {
                this.a.B(str2, iArr, z2, i);
            }
        });
    }

    public void F(DecoderBitmap decoderBitmap) {
        Bitmap bitmap;
        RectF rectF;
        RectF rectF2;
        if (decoderBitmap == null || (rectF = this.f450l) == null || (rectF2 = decoderBitmap.c) == null || rectF2.left != rectF.left || rectF2.right != rectF.right || rectF2.top != rectF.top || rectF2.bottom != rectF.bottom) {
            if (decoderBitmap != null && (bitmap = decoderBitmap.a) != null && !bitmap.isRecycled()) {
                decoderBitmap.a.recycle();
            }
            G();
            return;
        }
        Bitmap bitmap2 = decoderBitmap.a;
        Bitmap subsamplingScaleBitmap = this.a.getSubsamplingScaleBitmap();
        if (subsamplingScaleBitmap != null && subsamplingScaleBitmap != bitmap2) {
            subsamplingScaleBitmap.recycle();
        }
        RectF rectF3 = decoderBitmap.b;
        this.a.getAttacher().V();
        this.f455q.reset();
        this.f454p.reset();
        this.f455q.setRectToRect(new RectF(0.0f, 0.0f, bitmap2.getWidth(), bitmap2.getHeight()), rectF3, Matrix.ScaleToFit.FILL);
        this.f454p.set(this.f455q);
        this.a.m(bitmap2, this.f454p);
    }

    public final void G() {
        if (this.f450l == null || !this.f) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        messageObtain.obj = this.f450l;
        this.f456r.removeMessages(2);
        this.f456r.sendMessageDelayed(messageObtain, 100L);
    }

    public final void v(AsyncTask<Void, Void, ?> asyncTask) {
        asyncTask.executeOnExecutor(this.f457s, new Void[0]);
    }

    public Matrix w() {
        return this.f455q;
    }

    public final Drawable x() {
        return this.a.getDrawable();
    }

    public final int y() {
        return this.a.getHeight();
    }

    public final int z() {
        return this.a.getWidth();
    }
}
