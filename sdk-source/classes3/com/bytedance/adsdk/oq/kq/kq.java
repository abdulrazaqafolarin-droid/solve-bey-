package com.bytedance.adsdk.oq.kq;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;
import com.bytedance.adsdk.oq.rhi.csi;
import com.google.android.flexbox.FlexItem;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq extends Paint {
    public kq() {
    }

    @Override // android.graphics.Paint
    public void setAlpha(int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            super.setAlpha(csi.kq(i, 0, 255));
        } else {
            setColor((csi.kq(i, 0, 255) << 24) | (getColor() & FlexItem.MAX_SIZE));
        }
    }

    public kq(int i) {
        super(i);
    }

    public kq(PorterDuff.Mode mode) {
        setXfermode(new PorterDuffXfermode(mode));
    }

    public kq(int i, PorterDuff.Mode mode) {
        super(i);
        setXfermode(new PorterDuffXfermode(mode));
    }

    @Override // android.graphics.Paint
    public void setTextLocales(LocaleList localeList) {
    }
}
