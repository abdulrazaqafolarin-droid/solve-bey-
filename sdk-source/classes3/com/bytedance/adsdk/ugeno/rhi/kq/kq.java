package com.bytedance.adsdk.ugeno.rhi.kq;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bytedance.adsdk.ugeno.rhi.fou;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public abstract class kq extends LinearLayout {
    protected int bob;
    private int csi;
    private int dgq;
    private List<View> fou;
    protected Context kq;
    private float nn;
    protected int oq;
    private int rhi;
    private int rjo;
    private boolean syt;
    private float ubx;
    private String vvw;

    public kq(Context context) {
        super(context);
        this.csi = -65536;
        this.rhi = -16776961;
        this.rjo = 5;
        this.oq = 40;
        this.bob = 20;
        this.vvw = "row";
        this.kq = context;
        this.fou = new ArrayList();
        setOrientation(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fou() {
        FrameLayout frameLayout = (FrameLayout) getParent();
        if (frameLayout == null) {
            return;
        }
        float width = frameLayout.getWidth();
        float height = frameLayout.getHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        float width2 = getWidth();
        float height2 = getHeight();
        float f = this.ubx;
        layoutParams.topMargin = (int) (((int) ((height * f) / 100.0f)) - ((height2 * f) / 100.0f));
        float f2 = this.nn;
        layoutParams.leftMargin = (int) (((int) ((width * f2) / 100.0f)) - ((width2 * f2) / 100.0f));
        setLayoutParams(layoutParams);
    }

    public void bob() {
        this.fou.clear();
        removeAllViews();
    }

    public int getSize() {
        return this.fou.size();
    }

    public abstract Drawable oq(int i);

    public void oq() {
        View view = new View(getContext());
        view.setClickable(false);
        if (this instanceof oq) {
            this.bob = this.oq;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.oq, this.bob);
        if (getOrientation() == 1) {
            int i = this.rjo;
            layoutParams.topMargin = i;
            layoutParams.bottomMargin = i;
        } else {
            int i2 = this.rjo;
            layoutParams.leftMargin = i2;
            layoutParams.rightMargin = i2;
        }
        addView(view, layoutParams);
        view.setBackground(oq(this.rhi));
        this.fou.add(view);
    }

    public void setIndicatorDirection(String str) {
        this.vvw = str;
        if (TextUtils.equals(str, "column")) {
            setOrientation(1);
        } else {
            setOrientation(0);
        }
    }

    public void setIndicatorHeight(int i) {
        this.bob = i;
    }

    public void setIndicatorWidth(int i) {
        this.oq = i;
    }

    public void setIndicatorX(float f) {
        this.nn = f;
    }

    public void setIndicatorY(float f) {
        this.ubx = f;
    }

    public void setLoop(boolean z2) {
        this.syt = z2;
    }

    public void setSelectedColor(int i) {
        this.csi = i;
    }

    public void setUnSelectedColor(int i) {
        this.rhi = i;
    }

    public void kq(int i, int i2) {
        Iterator<View> it = this.fou.iterator();
        while (it.hasNext()) {
            it.next().setBackground(oq(this.rhi));
        }
        if (i < 0 || i >= this.fou.size()) {
            i = 0;
        }
        if (this.fou.size() > 0) {
            this.fou.get(i).setBackground(oq(this.csi));
            this.dgq = i2;
        }
    }

    public void kq() {
        post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.rhi.kq.kq.1
            @Override // java.lang.Runnable
            public void run() {
                kq.this.fou();
            }
        });
    }

    public void kq(int i) {
        if (this instanceof oq) {
            this.bob = this.oq;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.oq, this.bob);
        if (getOrientation() == 1) {
            int i2 = this.rjo;
            layoutParams.topMargin = i2;
            layoutParams.bottomMargin = i2;
        } else {
            int i3 = this.rjo;
            layoutParams.leftMargin = i3;
            layoutParams.rightMargin = i3;
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(this.oq, this.bob);
        if (getOrientation() == 1) {
            int i4 = this.rjo;
            layoutParams2.topMargin = i4;
            layoutParams2.bottomMargin = i4;
        } else {
            int i5 = this.rjo;
            layoutParams2.leftMargin = i5;
            layoutParams2.rightMargin = i5;
        }
        int iKq = fou.kq(this.syt, this.dgq, this.fou.size());
        int iKq2 = fou.kq(this.syt, i, this.fou.size());
        if (this.fou.size() == 0) {
            iKq2 = 0;
        }
        if (!this.fou.isEmpty() && fou.kq(iKq, this.fou) && fou.kq(iKq2, this.fou)) {
            this.fou.get(iKq).setBackground(oq(this.rhi));
            this.fou.get(iKq).setLayoutParams(layoutParams2);
            this.fou.get(iKq2).setBackground(oq(this.csi));
            this.fou.get(iKq2).setLayoutParams(layoutParams);
            this.dgq = i;
        }
    }
}
