package com.flyjingfish.openimagelib;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class ExitSharedElementCallback2 extends BaseSharedElementCallback {
    public Float c;
    public Integer d;
    public ImageView e;
    public float f;
    public final boolean g;
    public final boolean h;
    public final Float i;

    public ExitSharedElementCallback2(Context context, ImageView imageView, boolean z2, Float f, boolean z3, OpenImage4Params openImage4Params) {
        super(context, openImage4Params);
        this.e = imageView;
        this.g = z2;
        this.i = f;
        this.h = z3;
    }

    public final /* synthetic */ void c() {
        this.e.setClipBounds(null);
        this.e = null;
    }

    @Override // android.app.SharedElementCallback
    public Parcelable onCaptureSharedElementSnapshot(View view, Matrix matrix, RectF rectF) {
        Parcelable parcelableOnCaptureSharedElementSnapshot = super.onCaptureSharedElementSnapshot(view, matrix, rectF);
        if (this.g && view != null) {
            if (this.h) {
                Rect rect = new Rect();
                view.getLocalVisibleRect(rect);
                view.setClipBounds(rect);
            }
            Float f = this.c;
            if (f != null) {
                view.setAlpha(f.floatValue());
                view.setVisibility(this.d.intValue());
            }
        }
        return parcelableOnCaptureSharedElementSnapshot;
    }

    @Override // android.app.SharedElementCallback
    public void onMapSharedElements(List<String> list, Map<String, View> map) {
        super.onMapSharedElements(list, map);
        if (list.size() == 0) {
            return;
        }
        String str = list.get(0);
        ImageView imageView = this.e;
        if (imageView == null) {
            map.clear();
            list.clear();
            return;
        }
        this.c = Float.valueOf(imageView.getAlpha());
        this.d = Integer.valueOf(this.e.getVisibility());
        map.put(str, this.e);
        if (this.g) {
            return;
        }
        Float f = this.i;
        this.f = f != null ? f.floatValue() : this.e.getAlpha();
        this.e.setAlpha(0.0f);
    }

    @Override // com.flyjingfish.openimagelib.BaseSharedElementCallback, android.app.SharedElementCallback
    public void onSharedElementEnd(List<String> list, List<View> list2, List<View> list3) {
        List<ImageView> list4;
        ViewGroup viewGroup;
        ImageView imageView;
        super.onSharedElementEnd(list, list2, list3);
        if (!this.g && (imageView = this.e) != null) {
            imageView.setAlpha(Math.max(this.c.floatValue(), this.f));
        }
        OpenImage4Params openImage4Params = this.b;
        if (openImage4Params.parentParamsView != null && (list4 = openImage4Params.imageViews) != null) {
            Iterator<ImageView> it = list4.iterator();
            while (it.hasNext()) {
                FrameLayout frameLayout = (FrameLayout) it.next().getParent();
                if (frameLayout != null && (viewGroup = (ViewGroup) frameLayout.getParent()) != null) {
                    viewGroup.removeView(frameLayout);
                    break;
                }
            }
        }
        if (this.e != null) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.flyjingfish.openimagelib.x
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c();
                }
            });
        }
        this.b = null;
    }
}
