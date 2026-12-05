package com.flyjingfish.openimagelib;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.flyjingfish.openimagelib.beans.OpenImageUrl;
import com.flyjingfish.openimagelib.listener.OnItemClickListener;
import com.flyjingfish.openimagelib.listener.OnItemLongClickListener;
import com.flyjingfish.shapeimageviewlib.ShapeImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class OpenFragmentData {
    public OpenImageDetail a;

    @Nullable
    public OpenImageUrl b;
    public int c;
    public int d;
    public boolean e;
    public int f;
    public Drawable g;
    public String h;
    public Drawable i;
    public boolean j;
    public String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ShapeImageView.ShapeScaleType f401l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f402m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f403n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f404o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f405p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f406q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public List<OnItemClickListener> f407r = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public List<OnItemLongClickListener> f408s = new ArrayList();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Fragment f409t;

    public final Bundle a() {
        return this.f409t.getArguments();
    }

    public boolean b() {
        Bundle bundleA = a();
        if (bundleA != null) {
            this.k = bundleA.getString("open_data_image");
            OpenImageDetail openImageDetailG = ImageLoadUtils.z().G(this.k);
            this.a = openImageDetailG;
            if (openImageDetailG == null) {
                return true;
            }
            this.b = openImageDetailG.openImageUrl;
            this.c = bundleA.getInt("show_position");
            this.d = bundleA.getInt("click_position");
            int i = bundleA.getInt("src_scale_type", -1);
            this.f401l = i == -1 ? null : ShapeImageView.ShapeScaleType.values()[i];
            this.f = bundleA.getInt("error_res_id", 0);
            this.e = bundleA.getBoolean("disable_click_close", false);
            String string = bundleA.getString("on_item_click_key");
            String string2 = bundleA.getString("on_item_long_click_key");
            OnItemClickListener onItemClickListenerC = ImageLoadUtils.z().C(string);
            OnItemLongClickListener onItemLongClickListenerD = ImageLoadUtils.z().D(string2);
            if (onItemClickListenerC != null) {
                this.f407r.add(onItemClickListenerC);
            }
            if (onItemLongClickListenerD != null) {
                this.f408s.add(onItemLongClickListenerD);
            }
            String string3 = this.b.toString();
            this.g = ImageLoadUtils.z().u(string3);
            this.h = ImageLoadUtils.z().v(bundleA.getString("open_cover_drawable"));
            this.i = ImageLoadUtils.z().K(string3);
            ImageLoadUtils.z().q(string3);
            this.f402m = bundleA.getFloat("auto_aspect_ratio", 0.0f);
            this.j = bundleA.getBoolean("none_click_view", false);
            this.f404o = bundleA.getInt("preloadCount", 1);
            this.f405p = bundleA.getBoolean("lazyPreload", false);
            this.f406q = bundleA.getBoolean("bothLoadCover", false);
            this.f403n = this.a.d();
        }
        return false;
    }

    public void c(Fragment fragment) {
        this.f409t = fragment;
    }
}
