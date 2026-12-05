package com.bumptech.glide.load.engine;

import com.bumptech.glide.GlideContext;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.resource.UnitTransformation;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
final class DecodeHelper<Transcode> {
    public final List<ModelLoader.LoadData<?>> a = new ArrayList();
    public final List<Key> b = new ArrayList();
    public GlideContext c;
    public Object d;
    public int e;
    public int f;
    public Class<?> g;
    public DecodeJob.DiskCacheProvider h;
    public Options i;
    public Map<Class<?>, Transformation<?>> j;
    public Class<Transcode> k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f80l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f81m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Key f82n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Priority f83o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public DiskCacheStrategy f84p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f85q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f86r;

    public void a() {
        this.c = null;
        this.d = null;
        this.f82n = null;
        this.g = null;
        this.k = null;
        this.i = null;
        this.f83o = null;
        this.j = null;
        this.f84p = null;
        this.a.clear();
        this.f80l = false;
        this.b.clear();
        this.f81m = false;
    }

    public ArrayPool b() {
        return this.c.getArrayPool();
    }

    public List<Key> c() {
        if (!this.f81m) {
            this.f81m = true;
            this.b.clear();
            List<ModelLoader.LoadData<?>> listG = g();
            int size = listG.size();
            for (int i = 0; i < size; i++) {
                ModelLoader.LoadData<?> loadData = listG.get(i);
                if (!this.b.contains(loadData.sourceKey)) {
                    this.b.add(loadData.sourceKey);
                }
                for (int i2 = 0; i2 < loadData.alternateKeys.size(); i2++) {
                    if (!this.b.contains(loadData.alternateKeys.get(i2))) {
                        this.b.add(loadData.alternateKeys.get(i2));
                    }
                }
            }
        }
        return this.b;
    }

    public DiskCache d() {
        return this.h.a();
    }

    public DiskCacheStrategy e() {
        return this.f84p;
    }

    public int f() {
        return this.f;
    }

    public List<ModelLoader.LoadData<?>> g() {
        if (!this.f80l) {
            this.f80l = true;
            this.a.clear();
            List modelLoaders = this.c.getRegistry().getModelLoaders(this.d);
            int size = modelLoaders.size();
            for (int i = 0; i < size; i++) {
                ModelLoader.LoadData<?> loadDataBuildLoadData = ((ModelLoader) modelLoaders.get(i)).buildLoadData(this.d, this.e, this.f, this.i);
                if (loadDataBuildLoadData != null) {
                    this.a.add(loadDataBuildLoadData);
                }
            }
        }
        return this.a;
    }

    public <Data> LoadPath<Data, ?, Transcode> h(Class<Data> cls) {
        return this.c.getRegistry().getLoadPath(cls, this.g, this.k);
    }

    public Class<?> i() {
        return this.d.getClass();
    }

    public List<ModelLoader<File, ?>> j(File file) throws Registry.NoModelLoaderAvailableException {
        return this.c.getRegistry().getModelLoaders(file);
    }

    public Options k() {
        return this.i;
    }

    public Priority l() {
        return this.f83o;
    }

    public List<Class<?>> m() {
        return this.c.getRegistry().getRegisteredResourceClasses(this.d.getClass(), this.g, this.k);
    }

    public <Z> ResourceEncoder<Z> n(Resource<Z> resource) {
        return this.c.getRegistry().getResultEncoder(resource);
    }

    public <T> DataRewinder<T> o(T t2) {
        return this.c.getRegistry().getRewinder(t2);
    }

    public Key p() {
        return this.f82n;
    }

    public <X> Encoder<X> q(X x2) throws Registry.NoSourceEncoderAvailableException {
        return this.c.getRegistry().getSourceEncoder(x2);
    }

    public Class<?> r() {
        return this.k;
    }

    public <Z> Transformation<Z> s(Class<Z> cls) {
        Transformation<Z> transformation = (Transformation) this.j.get(cls);
        if (transformation == null) {
            for (Map.Entry<Class<?>, Transformation<?>> entry : this.j.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    transformation = (Transformation) entry.getValue();
                    break;
                }
            }
        }
        if (transformation != null) {
            return transformation;
        }
        if (!this.j.isEmpty() || !this.f85q) {
            return UnitTransformation.get();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    public int t() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean u(Class<?> cls) {
        return h(cls) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <R> void v(GlideContext glideContext, Object obj, Key key, int i, int i2, DiskCacheStrategy diskCacheStrategy, Class<?> cls, Class<R> cls2, Priority priority, Options options, Map<Class<?>, Transformation<?>> map, boolean z2, boolean z3, DecodeJob.DiskCacheProvider diskCacheProvider) {
        this.c = glideContext;
        this.d = obj;
        this.f82n = key;
        this.e = i;
        this.f = i2;
        this.f84p = diskCacheStrategy;
        this.g = cls;
        this.h = diskCacheProvider;
        this.k = cls2;
        this.f83o = priority;
        this.i = options;
        this.j = map;
        this.f85q = z2;
        this.f86r = z3;
    }

    public boolean w(Resource<?> resource) {
        return this.c.getRegistry().isResourceEncoderAvailable(resource);
    }

    public boolean x() {
        return this.f86r;
    }

    public boolean y(Key key) {
        List<ModelLoader.LoadData<?>> listG = g();
        int size = listG.size();
        for (int i = 0; i < size; i++) {
            if (listG.get(i).sourceKey.equals(key)) {
                return true;
            }
        }
        return false;
    }
}
