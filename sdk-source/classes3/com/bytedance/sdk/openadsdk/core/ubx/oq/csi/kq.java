package com.bytedance.sdk.openadsdk.core.ubx.oq.csi;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.adsdk.ugeno.fou;
import com.bytedance.adsdk.ugeno.oq.bob;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq extends FrameLayout {
    private final C0073kq bob;
    private fou fou;
    private final RecyclerView kq;
    private final List<bob> oq;

    public static class oq extends RecyclerView.ViewHolder {
        private final ViewGroup kq;

        public oq(@NonNull View view) {
            super(view);
            this.kq = (ViewGroup) view;
        }

        public void kq(bob bobVar) {
            View viewUbx = bobVar.ubx();
            ViewParent parent = viewUbx.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(viewUbx);
            }
            this.kq.removeAllViews();
            this.kq.addView(viewUbx, new com.bytedance.adsdk.ugeno.yoga.oq.bob.kq(bobVar.nz(), bobVar.yyl()));
        }
    }

    public kq(@NonNull Context context) {
        super(context);
        this.oq = new CopyOnWriteArrayList();
        C0073kq c0073kq = new C0073kq();
        this.bob = c0073kq;
        RecyclerView recyclerView = new RecyclerView(context);
        this.kq = recyclerView;
        addView(recyclerView);
        recyclerView.setAdapter(c0073kq);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        fou fouVar = this.fou;
        if (fouVar != null) {
            fouVar.rjo();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        fou fouVar = this.fou;
        if (fouVar != null) {
            fouVar.syt();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        fou fouVar = this.fou;
        if (fouVar != null) {
            fouVar.rhi();
        }
        super.onLayout(z2, i, i2, i3, i4);
        fou fouVar2 = this.fou;
        if (fouVar2 != null) {
            fouVar2.kq(i, i2, i3, i4);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        fou fouVar = this.fou;
        if (fouVar != null) {
            int[] iArrKq = fouVar.kq(i, i2);
            super.onMeasure(iArrKq[0], iArrKq[1]);
        } else {
            super.onMeasure(i, i2);
        }
        fou fouVar2 = this.fou;
        if (fouVar2 != null) {
            fouVar2.csi();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        fou fouVar = this.fou;
        if (fouVar != null) {
            fouVar.oq(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
    }

    public void setOrientation(int i) {
        if (i == 1) {
            this.kq.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        } else {
            this.kq.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
    }

    public void kq(bob<View> bobVar) {
        if (bobVar == null) {
            return;
        }
        this.oq.add(bobVar);
        C0073kq c0073kq = this.bob;
        if (c0073kq != null) {
            c0073kq.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.ubx.oq.csi.kq$kq, reason: collision with other inner class name */
    public class C0073kq extends RecyclerView.Adapter<oq> {
        private C0073kq() {
        }

        public int getItemCount() {
            return kq.this.oq.size();
        }

        @NonNull
        /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
        public oq onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            com.bytedance.adsdk.ugeno.yoga.oq.bob bobVar = new com.bytedance.adsdk.ugeno.yoga.oq.bob(viewGroup.getContext());
            bob bobVar2 = (bob) kq.this.oq.get(i);
            bobVar.setLayoutParams(new ViewGroup.LayoutParams(bobVar2.nz(), bobVar2.yyl()));
            return new oq(bobVar);
        }

        /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NonNull oq oqVar, int i) {
            oqVar.kq((bob) kq.this.oq.get(i));
        }

        public int getItemViewType(int i) {
            return i;
        }
    }

    public void kq(fou fouVar) {
        this.fou = fouVar;
    }

    public void kq(com.bytedance.sdk.openadsdk.core.ubx.oq.csi.oq oqVar) {
        ViewGroup.LayoutParams layoutParams = this.kq.getLayoutParams();
        layoutParams.width = oqVar.nz();
        layoutParams.height = oqVar.yyl();
        this.kq.setLayoutParams(layoutParams);
    }
}
