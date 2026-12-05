package com.bykv.vk.openvk.kq.kq.kq.rhi;

import android.content.Context;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob extends csi implements SurfaceHolder.Callback, oq {
    public static final ArrayList<rhi> d = new ArrayList<>();
    public WeakReference<kq> a;
    public rhi b;
    public oq.kq c;

    public bob(Context context) {
        super(context);
        a();
    }

    public final void a() {
        rhi rhiVar = new rhi(this);
        this.b = rhiVar;
        d.add(rhiVar);
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.rhi.oq
    public void kq(kq kqVar) {
        this.a = new WeakReference<>(kqVar);
        SurfaceHolder holder = getHolder();
        holder.setFormat(-3);
        Iterator<rhi> it = d.iterator();
        while (it.hasNext()) {
            rhi next = it.next();
            if (next != null && next.kq() == null) {
                holder.removeCallback(next);
                it.remove();
            }
        }
        holder.addCallback(this.b);
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    public void setWindowVisibilityChangedListener(oq.kq kqVar) {
        this.c = kqVar;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        WeakReference<kq> weakReference = this.a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.a.get().kq(surfaceHolder, i, i2, i3);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        WeakReference<kq> weakReference = this.a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.a.get().kq(surfaceHolder);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        WeakReference<kq> weakReference = this.a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.a.get().oq(surfaceHolder);
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.rhi.oq
    public void kq(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = i2;
        layoutParams.width = i;
        setLayoutParams(layoutParams);
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.rhi.oq
    public View getView() {
        return this;
    }
}
