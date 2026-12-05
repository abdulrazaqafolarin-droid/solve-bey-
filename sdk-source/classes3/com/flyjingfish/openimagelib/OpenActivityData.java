package com.flyjingfish.openimagelib;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.flyjingfish.openimagelib.listener.OnSelectMediaListener;
import com.flyjingfish.shapeimageviewlib.ShapeImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class OpenActivityData {
    public final List<OpenImageDetail> a = new ArrayList();
    public String b;
    public int c;
    public int d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f386l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f387m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f388n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public OnSelectMediaListener f389o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ImageLoadUtils.OnBackView f390p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ImageShapeParams f391q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f392r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ShapeImageView.ShapeScaleType f393s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public UpperLayerOption f394t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f395u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f396v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f397w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f398x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f399y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public FragmentActivity f400z;

    public void a() {
        this.f400z.finishAfterTransition();
    }

    public final Intent b() {
        return this.f400z.getIntent();
    }

    public boolean c() {
        int intExtra = b().getIntExtra("src_scale_type", -1);
        this.f393s = intExtra == -1 ? null : ShapeImageView.ShapeScaleType.values()[intExtra];
        this.b = b().getStringExtra("open_data_images");
        List<OpenImageDetail> listH = ImageLoadUtils.z().H(this.b);
        if (listH == null) {
            a();
            return true;
        }
        this.a.addAll(listH);
        if (this.a.size() == 0) {
            a();
            return true;
        }
        int intExtra2 = b().getIntExtra("click_position", 0);
        this.d = 0;
        for (int i = 0; i < this.a.size(); i++) {
            if (this.a.get(i).dataPosition == intExtra2) {
                this.d = i;
                break;
            }
        }
        this.c = this.d;
        this.e = b().getStringExtra("onSelectMediaListenerKey");
        this.g = b().getStringExtra("open_cover_drawable");
        this.f389o = ImageLoadUtils.z().E(this.e);
        this.f387m = b().getStringExtra("image_fragment");
        this.f386l = b().getStringExtra("video_fragment");
        this.f388n = b().getStringExtra("upper_layer_fragment");
        this.f394t = ImageLoadUtils.z().M(this.f388n);
        this.h = b().getStringExtra("on_item_click_key");
        this.i = b().getStringExtra("on_item_long_click_key");
        this.j = b().getStringExtra("more_view_key");
        this.k = b().getStringExtra("on_back_view");
        this.f390p = ImageLoadUtils.z().B(this.k);
        this.f398x = b().getStringExtra("contextKey");
        this.f399y = b().getBooleanExtra("none_click_view", false);
        this.f391q = (ImageShapeParams) b().getParcelableExtra("ImageShapeParams");
        this.f392r = b().getBooleanExtra("wechatExitFillInEffect", false);
        this.f = b().getStringExtra("PermissionsInterceptListener");
        this.f395u = b().getIntExtra("preloadCount", 1);
        this.f396v = b().getBooleanExtra("lazyPreload", false);
        this.f397w = b().getBooleanExtra("bothLoadCover", false);
        return false;
    }

    public void d(FragmentActivity fragmentActivity) {
        this.f400z = fragmentActivity;
    }
}
