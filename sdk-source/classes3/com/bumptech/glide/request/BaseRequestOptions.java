package com.bumptech.glide.request;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import com.blankj.utilcode.constant.MemoryConstants;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.MultiTransformation;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.model.stream.HttpGlideUrlLoader;
import com.bumptech.glide.load.resource.bitmap.BitmapEncoder;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.CenterInside;
import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.Downsampler;
import com.bumptech.glide.load.resource.bitmap.DrawableTransformation;
import com.bumptech.glide.load.resource.bitmap.FitCenter;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.load.resource.gif.GifDrawableTransformation;
import com.bumptech.glide.load.resource.gif.GifOptions;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.signature.EmptySignature;
import com.bumptech.glide.util.CachedHashCodeArrayMap;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import com.facebook.internal.Utility;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public abstract class BaseRequestOptions<T extends BaseRequestOptions<T>> implements Cloneable {
    public int a;

    @Nullable
    public Drawable e;
    public int f;

    @Nullable
    public Drawable g;
    public int h;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f126m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public Drawable f128o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f129p;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f133t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @Nullable
    public Resources.Theme f134u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f135v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f136w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f137x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f139z;
    public float b = 1.0f;

    @NonNull
    public DiskCacheStrategy c = DiskCacheStrategy.AUTOMATIC;

    @NonNull
    public Priority d = Priority.NORMAL;
    public boolean i = true;
    public int j = -1;
    public int k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    public Key f125l = EmptySignature.obtain();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f127n = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public Options f130q = new Options();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public Map<Class<?>, Transformation<?>> f131r = new CachedHashCodeArrayMap();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public Class<?> f132s = Object.class;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f138y = true;

    public static boolean c(int i, int i2) {
        return (i & i2) != 0;
    }

    public boolean a() {
        return this.f138y;
    }

    @NonNull
    @CheckResult
    public T apply(@NonNull BaseRequestOptions<?> baseRequestOptions) {
        if (this.f135v) {
            return (T) mo0clone().apply(baseRequestOptions);
        }
        if (c(baseRequestOptions.a, 2)) {
            this.b = baseRequestOptions.b;
        }
        if (c(baseRequestOptions.a, 262144)) {
            this.f136w = baseRequestOptions.f136w;
        }
        if (c(baseRequestOptions.a, MemoryConstants.MB)) {
            this.f139z = baseRequestOptions.f139z;
        }
        if (c(baseRequestOptions.a, 4)) {
            this.c = baseRequestOptions.c;
        }
        if (c(baseRequestOptions.a, 8)) {
            this.d = baseRequestOptions.d;
        }
        if (c(baseRequestOptions.a, 16)) {
            this.e = baseRequestOptions.e;
            this.f = 0;
            this.a &= -33;
        }
        if (c(baseRequestOptions.a, 32)) {
            this.f = baseRequestOptions.f;
            this.e = null;
            this.a &= -17;
        }
        if (c(baseRequestOptions.a, 64)) {
            this.g = baseRequestOptions.g;
            this.h = 0;
            this.a &= -129;
        }
        if (c(baseRequestOptions.a, 128)) {
            this.h = baseRequestOptions.h;
            this.g = null;
            this.a &= -65;
        }
        if (c(baseRequestOptions.a, 256)) {
            this.i = baseRequestOptions.i;
        }
        if (c(baseRequestOptions.a, 512)) {
            this.k = baseRequestOptions.k;
            this.j = baseRequestOptions.j;
        }
        if (c(baseRequestOptions.a, MemoryConstants.KB)) {
            this.f125l = baseRequestOptions.f125l;
        }
        if (c(baseRequestOptions.a, 4096)) {
            this.f132s = baseRequestOptions.f132s;
        }
        if (c(baseRequestOptions.a, Utility.DEFAULT_STREAM_BUFFER_SIZE)) {
            this.f128o = baseRequestOptions.f128o;
            this.f129p = 0;
            this.a &= -16385;
        }
        if (c(baseRequestOptions.a, 16384)) {
            this.f129p = baseRequestOptions.f129p;
            this.f128o = null;
            this.a &= -8193;
        }
        if (c(baseRequestOptions.a, 32768)) {
            this.f134u = baseRequestOptions.f134u;
        }
        if (c(baseRequestOptions.a, 65536)) {
            this.f127n = baseRequestOptions.f127n;
        }
        if (c(baseRequestOptions.a, 131072)) {
            this.f126m = baseRequestOptions.f126m;
        }
        if (c(baseRequestOptions.a, 2048)) {
            this.f131r.putAll(baseRequestOptions.f131r);
            this.f138y = baseRequestOptions.f138y;
        }
        if (c(baseRequestOptions.a, 524288)) {
            this.f137x = baseRequestOptions.f137x;
        }
        if (!this.f127n) {
            this.f131r.clear();
            int i = this.a;
            this.f126m = false;
            this.a = i & (-133121);
            this.f138y = true;
        }
        this.a |= baseRequestOptions.a;
        this.f130q.putAll(baseRequestOptions.f130q);
        return (T) selfOrThrowIfLocked();
    }

    @NonNull
    public T autoClone() {
        if (this.f133t && !this.f135v) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.f135v = true;
        return (T) lock();
    }

    public final boolean b(int i) {
        return c(this.a, i);
    }

    @NonNull
    @CheckResult
    public T centerCrop() {
        return (T) k(DownsampleStrategy.CENTER_OUTSIDE, new CenterCrop());
    }

    @NonNull
    @CheckResult
    public T centerInside() {
        return (T) g(DownsampleStrategy.CENTER_INSIDE, new CenterInside());
    }

    @NonNull
    @CheckResult
    public T circleCrop() {
        return (T) k(DownsampleStrategy.CENTER_INSIDE, new CircleCrop());
    }

    @NonNull
    public final T d(@NonNull DownsampleStrategy downsampleStrategy, @NonNull Transformation<Bitmap> transformation) {
        return (T) h(downsampleStrategy, transformation, false);
    }

    @NonNull
    @CheckResult
    public T decode(@NonNull Class<?> cls) {
        if (this.f135v) {
            return (T) mo0clone().decode(cls);
        }
        this.f132s = (Class) Preconditions.checkNotNull(cls);
        this.a |= 4096;
        return (T) selfOrThrowIfLocked();
    }

    @NonNull
    @CheckResult
    public T disallowHardwareConfig() {
        return (T) set(Downsampler.ALLOW_HARDWARE_CONFIG, Boolean.FALSE);
    }

    @NonNull
    @CheckResult
    public T diskCacheStrategy(@NonNull DiskCacheStrategy diskCacheStrategy) {
        if (this.f135v) {
            return (T) mo0clone().diskCacheStrategy(diskCacheStrategy);
        }
        this.c = (DiskCacheStrategy) Preconditions.checkNotNull(diskCacheStrategy);
        this.a |= 4;
        return (T) selfOrThrowIfLocked();
    }

    @NonNull
    @CheckResult
    public T dontAnimate() {
        return (T) set(GifOptions.DISABLE_ANIMATION, Boolean.TRUE);
    }

    @NonNull
    @CheckResult
    public T dontTransform() {
        if (this.f135v) {
            return (T) mo0clone().dontTransform();
        }
        this.f131r.clear();
        int i = this.a;
        this.f126m = false;
        this.f127n = false;
        this.a = (i & (-133121)) | 65536;
        this.f138y = true;
        return (T) selfOrThrowIfLocked();
    }

    @NonNull
    @CheckResult
    public T downsample(@NonNull DownsampleStrategy downsampleStrategy) {
        return (T) set(DownsampleStrategy.OPTION, Preconditions.checkNotNull(downsampleStrategy));
    }

    @NonNull
    public final T e(@NonNull DownsampleStrategy downsampleStrategy, @NonNull Transformation<Bitmap> transformation) {
        if (this.f135v) {
            return (T) mo0clone().e(downsampleStrategy, transformation);
        }
        downsample(downsampleStrategy);
        return (T) j(transformation, false);
    }

    @NonNull
    @CheckResult
    public T encodeFormat(@NonNull Bitmap.CompressFormat compressFormat) {
        return (T) set(BitmapEncoder.COMPRESSION_FORMAT, Preconditions.checkNotNull(compressFormat));
    }

    @NonNull
    @CheckResult
    public T encodeQuality(@IntRange(from = 0, to = 100) int i) {
        return (T) set(BitmapEncoder.COMPRESSION_QUALITY, Integer.valueOf(i));
    }

    public boolean equals(Object obj) {
        if (obj instanceof BaseRequestOptions) {
            return isEquivalentTo((BaseRequestOptions) obj);
        }
        return false;
    }

    @NonNull
    @CheckResult
    public T error(@Nullable Drawable drawable) {
        if (this.f135v) {
            return (T) mo0clone().error(drawable);
        }
        this.e = drawable;
        int i = this.a | 16;
        this.f = 0;
        this.a = i & (-33);
        return (T) selfOrThrowIfLocked();
    }

    public T f(@NonNull Option<?> option) {
        if (this.f135v) {
            return (T) mo0clone().f(option);
        }
        this.f130q.remove(option);
        return (T) selfOrThrowIfLocked();
    }

    @NonNull
    @CheckResult
    public T fallback(@Nullable Drawable drawable) {
        if (this.f135v) {
            return (T) mo0clone().fallback(drawable);
        }
        this.f128o = drawable;
        int i = this.a | Utility.DEFAULT_STREAM_BUFFER_SIZE;
        this.f129p = 0;
        this.a = i & (-16385);
        return (T) selfOrThrowIfLocked();
    }

    @NonNull
    @CheckResult
    public T fitCenter() {
        return (T) g(DownsampleStrategy.FIT_CENTER, new FitCenter());
    }

    @NonNull
    @CheckResult
    public T format(@NonNull DecodeFormat decodeFormat) {
        Preconditions.checkNotNull(decodeFormat);
        return (T) set(Downsampler.DECODE_FORMAT, decodeFormat).set(GifOptions.DECODE_FORMAT, decodeFormat);
    }

    @NonNull
    @CheckResult
    public T frame(@IntRange(from = 0) long j) {
        return (T) set(VideoDecoder.TARGET_FRAME, Long.valueOf(j));
    }

    @NonNull
    public final T g(@NonNull DownsampleStrategy downsampleStrategy, @NonNull Transformation<Bitmap> transformation) {
        return (T) h(downsampleStrategy, transformation, true);
    }

    @NonNull
    public final DiskCacheStrategy getDiskCacheStrategy() {
        return this.c;
    }

    public final int getErrorId() {
        return this.f;
    }

    @Nullable
    public final Drawable getErrorPlaceholder() {
        return this.e;
    }

    @Nullable
    public final Drawable getFallbackDrawable() {
        return this.f128o;
    }

    public final int getFallbackId() {
        return this.f129p;
    }

    public final boolean getOnlyRetrieveFromCache() {
        return this.f137x;
    }

    @NonNull
    public final Options getOptions() {
        return this.f130q;
    }

    public final int getOverrideHeight() {
        return this.j;
    }

    public final int getOverrideWidth() {
        return this.k;
    }

    @Nullable
    public final Drawable getPlaceholderDrawable() {
        return this.g;
    }

    public final int getPlaceholderId() {
        return this.h;
    }

    @NonNull
    public final Priority getPriority() {
        return this.d;
    }

    @NonNull
    public final Class<?> getResourceClass() {
        return this.f132s;
    }

    @NonNull
    public final Key getSignature() {
        return this.f125l;
    }

    public final float getSizeMultiplier() {
        return this.b;
    }

    @Nullable
    public final Resources.Theme getTheme() {
        return this.f134u;
    }

    @NonNull
    public final Map<Class<?>, Transformation<?>> getTransformations() {
        return this.f131r;
    }

    public final boolean getUseAnimationPool() {
        return this.f139z;
    }

    public final boolean getUseUnlimitedSourceGeneratorsPool() {
        return this.f136w;
    }

    @NonNull
    public final T h(@NonNull DownsampleStrategy downsampleStrategy, @NonNull Transformation<Bitmap> transformation, boolean z2) {
        T t2 = z2 ? (T) k(downsampleStrategy, transformation) : (T) e(downsampleStrategy, transformation);
        t2.f138y = true;
        return t2;
    }

    public int hashCode() {
        return Util.hashCode(this.f134u, Util.hashCode(this.f125l, Util.hashCode(this.f132s, Util.hashCode(this.f131r, Util.hashCode(this.f130q, Util.hashCode(this.d, Util.hashCode(this.c, Util.hashCode(this.f137x, Util.hashCode(this.f136w, Util.hashCode(this.f127n, Util.hashCode(this.f126m, Util.hashCode(this.k, Util.hashCode(this.j, Util.hashCode(this.i, Util.hashCode(this.f128o, Util.hashCode(this.f129p, Util.hashCode(this.g, Util.hashCode(this.h, Util.hashCode(this.e, Util.hashCode(this.f, Util.hashCode(this.b)))))))))))))))))))));
    }

    public final boolean isAutoCloneEnabled() {
        return this.f135v;
    }

    public final boolean isDiskCacheStrategySet() {
        return b(4);
    }

    public final boolean isEquivalentTo(BaseRequestOptions<?> baseRequestOptions) {
        return Float.compare(baseRequestOptions.b, this.b) == 0 && this.f == baseRequestOptions.f && Util.bothNullOrEqual(this.e, baseRequestOptions.e) && this.h == baseRequestOptions.h && Util.bothNullOrEqual(this.g, baseRequestOptions.g) && this.f129p == baseRequestOptions.f129p && Util.bothNullOrEqual(this.f128o, baseRequestOptions.f128o) && this.i == baseRequestOptions.i && this.j == baseRequestOptions.j && this.k == baseRequestOptions.k && this.f126m == baseRequestOptions.f126m && this.f127n == baseRequestOptions.f127n && this.f136w == baseRequestOptions.f136w && this.f137x == baseRequestOptions.f137x && this.c.equals(baseRequestOptions.c) && this.d == baseRequestOptions.d && this.f130q.equals(baseRequestOptions.f130q) && this.f131r.equals(baseRequestOptions.f131r) && this.f132s.equals(baseRequestOptions.f132s) && Util.bothNullOrEqual(this.f125l, baseRequestOptions.f125l) && Util.bothNullOrEqual(this.f134u, baseRequestOptions.f134u);
    }

    public final boolean isLocked() {
        return this.f133t;
    }

    public final boolean isMemoryCacheable() {
        return this.i;
    }

    public final boolean isPrioritySet() {
        return b(8);
    }

    public final boolean isSkipMemoryCacheSet() {
        return b(256);
    }

    public final boolean isTransformationAllowed() {
        return this.f127n;
    }

    public final boolean isTransformationRequired() {
        return this.f126m;
    }

    public final boolean isTransformationSet() {
        return b(2048);
    }

    public final boolean isValidOverride() {
        return Util.isValidDimensions(this.k, this.j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public T j(@NonNull Transformation<Bitmap> transformation, boolean z2) {
        if (this.f135v) {
            return (T) mo0clone().j(transformation, z2);
        }
        DrawableTransformation drawableTransformation = new DrawableTransformation(transformation, z2);
        l(Bitmap.class, transformation, z2);
        l(Drawable.class, drawableTransformation, z2);
        l(BitmapDrawable.class, drawableTransformation.asBitmapDrawable(), z2);
        l(GifDrawable.class, new GifDrawableTransformation(transformation), z2);
        return (T) selfOrThrowIfLocked();
    }

    @NonNull
    @CheckResult
    public final T k(@NonNull DownsampleStrategy downsampleStrategy, @NonNull Transformation<Bitmap> transformation) {
        if (this.f135v) {
            return (T) mo0clone().k(downsampleStrategy, transformation);
        }
        downsample(downsampleStrategy);
        return (T) transform(transformation);
    }

    @NonNull
    public <Y> T l(@NonNull Class<Y> cls, @NonNull Transformation<Y> transformation, boolean z2) {
        if (this.f135v) {
            return (T) mo0clone().l(cls, transformation, z2);
        }
        Preconditions.checkNotNull(cls);
        Preconditions.checkNotNull(transformation);
        this.f131r.put(cls, transformation);
        int i = this.a;
        this.f127n = true;
        this.a = 67584 | i;
        this.f138y = false;
        if (z2) {
            this.a = i | 198656;
            this.f126m = true;
        }
        return (T) selfOrThrowIfLocked();
    }

    @NonNull
    public T lock() {
        this.f133t = true;
        return (T) i();
    }

    @NonNull
    @CheckResult
    public T onlyRetrieveFromCache(boolean z2) {
        if (this.f135v) {
            return (T) mo0clone().onlyRetrieveFromCache(z2);
        }
        this.f137x = z2;
        this.a |= 524288;
        return (T) selfOrThrowIfLocked();
    }

    @NonNull
    @CheckResult
    public T optionalCenterCrop() {
        return (T) e(DownsampleStrategy.CENTER_OUTSIDE, new CenterCrop());
    }

    @NonNull
    @CheckResult
    public T optionalCenterInside() {
        return (T) d(DownsampleStrategy.CENTER_INSIDE, new CenterInside());
    }

    @NonNull
    @CheckResult
    public T optionalCircleCrop() {
        return (T) e(DownsampleStrategy.CENTER_OUTSIDE, new CircleCrop());
    }

    @NonNull
    @CheckResult
    public T optionalFitCenter() {
        return (T) d(DownsampleStrategy.FIT_CENTER, new FitCenter());
    }

    @NonNull
    @CheckResult
    public T optionalTransform(@NonNull Transformation<Bitmap> transformation) {
        return (T) j(transformation, false);
    }

    @NonNull
    @CheckResult
    public T override(int i, int i2) {
        if (this.f135v) {
            return (T) mo0clone().override(i, i2);
        }
        this.k = i;
        this.j = i2;
        this.a |= 512;
        return (T) selfOrThrowIfLocked();
    }

    @NonNull
    @CheckResult
    public T placeholder(@Nullable Drawable drawable) {
        if (this.f135v) {
            return (T) mo0clone().placeholder(drawable);
        }
        this.g = drawable;
        int i = this.a | 64;
        this.h = 0;
        this.a = i & (-129);
        return (T) selfOrThrowIfLocked();
    }

    @NonNull
    @CheckResult
    public T priority(@NonNull Priority priority) {
        if (this.f135v) {
            return (T) mo0clone().priority(priority);
        }
        this.d = (Priority) Preconditions.checkNotNull(priority);
        this.a |= 8;
        return (T) selfOrThrowIfLocked();
    }

    @NonNull
    public final T selfOrThrowIfLocked() {
        if (this.f133t) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return (T) i();
    }

    @NonNull
    @CheckResult
    public <Y> T set(@NonNull Option<Y> option, @NonNull Y y2) {
        if (this.f135v) {
            return (T) mo0clone().set(option, y2);
        }
        Preconditions.checkNotNull(option);
        Preconditions.checkNotNull(y2);
        this.f130q.set(option, y2);
        return (T) selfOrThrowIfLocked();
    }

    @NonNull
    @CheckResult
    public T signature(@NonNull Key key) {
        if (this.f135v) {
            return (T) mo0clone().signature(key);
        }
        this.f125l = (Key) Preconditions.checkNotNull(key);
        this.a |= MemoryConstants.KB;
        return (T) selfOrThrowIfLocked();
    }

    @NonNull
    @CheckResult
    public T sizeMultiplier(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        if (this.f135v) {
            return (T) mo0clone().sizeMultiplier(f);
        }
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.b = f;
        this.a |= 2;
        return (T) selfOrThrowIfLocked();
    }

    @NonNull
    @CheckResult
    public T skipMemoryCache(boolean z2) {
        if (this.f135v) {
            return (T) mo0clone().skipMemoryCache(true);
        }
        this.i = !z2;
        this.a |= 256;
        return (T) selfOrThrowIfLocked();
    }

    @NonNull
    @CheckResult
    public T theme(@Nullable Resources.Theme theme) {
        if (this.f135v) {
            return (T) mo0clone().theme(theme);
        }
        this.f134u = theme;
        if (theme != null) {
            this.a |= 32768;
            return (T) set(ResourceDrawableDecoder.THEME, theme);
        }
        this.a &= -32769;
        return (T) f(ResourceDrawableDecoder.THEME);
    }

    @NonNull
    @CheckResult
    public T timeout(@IntRange(from = 0) int i) {
        return (T) set(HttpGlideUrlLoader.TIMEOUT, Integer.valueOf(i));
    }

    @NonNull
    @CheckResult
    public T transform(@NonNull Transformation<Bitmap> transformation) {
        return (T) j(transformation, true);
    }

    @NonNull
    @CheckResult
    @Deprecated
    public T transforms(@NonNull Transformation<Bitmap>... transformationArr) {
        return (T) j(new MultiTransformation(transformationArr), true);
    }

    @NonNull
    @CheckResult
    public T useAnimationPool(boolean z2) {
        if (this.f135v) {
            return (T) mo0clone().useAnimationPool(z2);
        }
        this.f139z = z2;
        this.a |= MemoryConstants.MB;
        return (T) selfOrThrowIfLocked();
    }

    @NonNull
    @CheckResult
    public T useUnlimitedSourceGeneratorsPool(boolean z2) {
        if (this.f135v) {
            return (T) mo0clone().useUnlimitedSourceGeneratorsPool(z2);
        }
        this.f136w = z2;
        this.a |= 262144;
        return (T) selfOrThrowIfLocked();
    }

    @Override // 
    @CheckResult
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public T mo0clone() {
        try {
            T t2 = (T) super.clone();
            Options options = new Options();
            t2.f130q = options;
            options.putAll(this.f130q);
            ArrayMap cachedHashCodeArrayMap = new CachedHashCodeArrayMap();
            t2.f131r = cachedHashCodeArrayMap;
            cachedHashCodeArrayMap.putAll(this.f131r);
            t2.f133t = false;
            t2.f135v = false;
            return t2;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @NonNull
    @CheckResult
    public <Y> T optionalTransform(@NonNull Class<Y> cls, @NonNull Transformation<Y> transformation) {
        return (T) l(cls, transformation, false);
    }

    @NonNull
    @CheckResult
    public T transform(@NonNull Transformation<Bitmap>... transformationArr) {
        if (transformationArr.length > 1) {
            return (T) j(new MultiTransformation(transformationArr), true);
        }
        return transformationArr.length == 1 ? (T) transform(transformationArr[0]) : (T) selfOrThrowIfLocked();
    }

    @NonNull
    @CheckResult
    public T override(int i) {
        return (T) override(i, i);
    }

    @NonNull
    @CheckResult
    public <Y> T transform(@NonNull Class<Y> cls, @NonNull Transformation<Y> transformation) {
        return (T) l(cls, transformation, true);
    }

    @NonNull
    @CheckResult
    public T error(@DrawableRes int i) {
        if (this.f135v) {
            return (T) mo0clone().error(i);
        }
        this.f = i;
        int i2 = this.a | 32;
        this.e = null;
        this.a = i2 & (-17);
        return (T) selfOrThrowIfLocked();
    }

    @NonNull
    @CheckResult
    public T fallback(@DrawableRes int i) {
        if (this.f135v) {
            return (T) mo0clone().fallback(i);
        }
        this.f129p = i;
        int i2 = this.a | 16384;
        this.f128o = null;
        this.a = i2 & (-8193);
        return (T) selfOrThrowIfLocked();
    }

    @NonNull
    @CheckResult
    public T placeholder(@DrawableRes int i) {
        if (this.f135v) {
            return (T) mo0clone().placeholder(i);
        }
        this.h = i;
        int i2 = this.a | 128;
        this.g = null;
        this.a = i2 & (-65);
        return (T) selfOrThrowIfLocked();
    }

    public final T i() {
        return this;
    }
}
