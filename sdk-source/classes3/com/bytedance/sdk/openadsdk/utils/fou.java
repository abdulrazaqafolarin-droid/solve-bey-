package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou {

    public static class kq implements View.OnLayoutChangeListener {
        private int bob;
        private final Drawable kq;
        private int oq;

        public kq(Drawable drawable) {
            this.kq = drawable;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            int i9 = i3 - i;
            int i10 = i4 - i2;
            if (i9 == this.oq && i10 == this.bob) {
                return;
            }
            this.oq = i9;
            this.bob = i10;
            this.kq.setBounds(0, 0, i9, i10);
        }
    }

    public static void kq(ViewGroup viewGroup, com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        if (viewGroup == null || umlVar == null || TextUtils.isEmpty(umlVar.ha())) {
            return;
        }
        try {
            int i = mxq.tqu;
            if (viewGroup.getTag(i) != null) {
                return;
            }
            viewGroup.setTag(i, Integer.valueOf(i));
            Drawable drawableKq = kq(viewGroup.getResources(), umlVar);
            if (drawableKq == null) {
                return;
            }
            viewGroup.setForeground(drawableKq);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.fax.bob("add overlay fail", th.getMessage());
        }
    }

    public static void kq(Activity activity, com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        if (activity == null || umlVar == null || TextUtils.isEmpty(umlVar.ha())) {
            return;
        }
        try {
            View decorView = activity.getWindow().getDecorView();
            int i = mxq.tqu;
            if (decorView.getTag(i) != null) {
                return;
            }
            activity.getWindow().getDecorView().setTag(i, Integer.valueOf(i));
            Drawable drawableKq = kq(activity.getResources(), umlVar);
            if (drawableKq == null) {
                return;
            }
            activity.getWindow().getDecorView().setForeground(drawableKq);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.fax.bob("add overlay fail", th.getMessage());
        }
    }

    @Nullable
    private static Drawable kq(Resources resources, com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        try {
            String strHa = umlVar.ha();
            if (TextUtils.isEmpty(strHa)) {
                return null;
            }
            byte[] bArrDecode = Base64.decode(strHa, 0);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length));
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            bitmapDrawable.setTileModeXY(tileMode, tileMode);
            bitmapDrawable.setTargetDensity(resources.getDisplayMetrics());
            return bitmapDrawable;
        } catch (Throwable unused) {
            return null;
        }
    }
}
