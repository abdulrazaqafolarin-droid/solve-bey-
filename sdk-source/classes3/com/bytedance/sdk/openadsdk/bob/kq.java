package com.bytedance.sdk.openadsdk.bob;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.utils.bss;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq extends com.bytedance.sdk.openadsdk.core.rhi.syt {
    private boolean bob;
    private int fou;
    private Paint kq;
    private float oq;

    public kq(Context context) {
        super(context);
        kq();
    }

    private void kq() {
        this.oq = bss.kq(getContext(), 8.0f);
        this.kq = new Paint();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        kq(getText().toString(), getWidth());
    }

    @Override // com.bytedance.sdk.openadsdk.core.rhi.syt, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.fou = getMeasuredHeight();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, this.fou);
        } else {
            layoutParams.height = this.fou;
        }
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rhi.syt, android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        int i = this.fou;
        if (i == 0 || layoutParams == null) {
            return;
        }
        layoutParams.height = i;
    }

    public void setMinTextSize(float f) {
        if (f <= 0.0f) {
            return;
        }
        this.oq = f;
    }

    private void kq(String str, int i) {
        if (!this.bob && i > 0) {
            float textSize = getTextSize();
            this.kq.set(getPaint());
            int paddingLeft = (i - getPaddingLeft()) - getPaddingRight();
            float fKq = kq(textSize, str);
            while (fKq > paddingLeft) {
                textSize -= 1.0f;
                this.kq.setTextSize(textSize);
                if (textSize <= this.oq) {
                    break;
                } else {
                    fKq = kq(textSize, str);
                }
            }
            setTextSize(0, textSize);
            this.bob = true;
        }
    }

    private float kq(float f, String str) {
        this.kq.setTextSize(f);
        return this.kq.measureText(str);
    }
}
