package com.bytedance.adsdk.oq.bob.bob;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blankj.utilcode.constant.MemoryConstants;
import com.bytedance.adsdk.oq.fax;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob extends fou {
    private final LinearLayout.LayoutParams dgq;
    private final List<String> nn;
    private LinearLayout syt;
    private final List<TextView> ubx;
    private String vvw;

    public bob(com.bytedance.adsdk.oq.dgq dgqVar, csi csiVar, Context context) {
        List<com.bytedance.adsdk.oq.nn.kq> listBob;
        super(dgqVar, csiVar);
        this.dgq = new LinearLayout.LayoutParams(-2, -2);
        this.nn = new ArrayList();
        this.ubx = new ArrayList();
        com.bytedance.adsdk.oq.nn nnVar = ((fou) this).rjo;
        if (nnVar == null || (listBob = nnVar.bob()) == null || listBob.size() <= 0) {
            return;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.syt = linearLayout;
        int i = 0;
        linearLayout.setOrientation(0);
        oq(listBob.get(0).rjo);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(80);
        this.syt.addView(linearLayout2);
        List<String> listVvw = vvw();
        while (i < listBob.size()) {
            com.bytedance.adsdk.oq.nn.kq kqVar = listBob.get(i);
            TextView textView = new TextView(context);
            kq(textView, kqVar, (listVvw == null || i >= listVvw.size()) ? "" : listVvw.get(i));
            int i2 = kqVar.rhi;
            if (i2 != 0) {
                this.dgq.bottomMargin = (int) (i2 * com.bytedance.adsdk.oq.rhi.rhi.kq());
                linearLayout2.addView(textView, this.dgq);
            } else {
                linearLayout2.addView(textView);
            }
            i++;
        }
        float fKq = com.bytedance.adsdk.oq.rhi.rhi.kq();
        kq(this.syt, (int) (((fou) this).rjo.kq() * fKq), (int) (((fou) this).rjo.oq() * fKq));
    }

    private void bob(float f) {
        List<com.bytedance.adsdk.oq.nn.kq> listBob;
        com.bytedance.adsdk.oq.nn nnVar = ((fou) this).rjo;
        if (nnVar == null || (listBob = nnVar.bob()) == null || listBob.size() <= 0) {
            return;
        }
        this.syt.setOrientation(0);
        this.syt.setGravity(17);
        if (this.syt.getChildCount() <= 0) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) this.syt.getChildAt(0);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(80);
        this.syt.removeAllViews();
        if (linearLayout.getChildCount() != listBob.size()) {
            return;
        }
        List<String> listVvw = vvw();
        this.ubx.clear();
        int i = 0;
        while (i < listBob.size()) {
            com.bytedance.adsdk.oq.nn.kq kqVar = listBob.get(i);
            TextView textView = (TextView) linearLayout.getChildAt(i);
            this.ubx.add(textView);
            kq(textView, kqVar, (listVvw == null || i >= listVvw.size()) ? "" : listVvw.get(i));
            i++;
        }
        linearLayout.removeAllViews();
        for (int i2 = 0; i2 < listBob.size(); i2++) {
            com.bytedance.adsdk.oq.nn.kq kqVar2 = listBob.get(i2);
            TextView textView2 = this.ubx.get(i2);
            textView2.setAlpha(f);
            linearLayout.setAlpha(f);
            int i3 = kqVar2.rhi;
            if (i3 != 0) {
                this.dgq.bottomMargin = (int) (i3 * com.bytedance.adsdk.oq.rhi.rhi.kq());
                linearLayout.addView(textView2, this.dgq);
            } else {
                linearLayout.addView(textView2);
            }
        }
        this.syt.setAlpha(f);
        this.syt.addView(linearLayout);
        float fKq = com.bytedance.adsdk.oq.rhi.rhi.kq();
        kq(this.syt, (int) (((fou) this).rjo.kq() * fKq), (int) (((fou) this).rjo.oq() * fKq));
    }

    private void kq(TextView textView, com.bytedance.adsdk.oq.nn.kq kqVar, String str) {
        if (TextUtils.isEmpty(str)) {
            textView.setText("");
        } else {
            textView.setText(str);
        }
        if (!TextUtils.isEmpty(kqVar.bob)) {
            textView.setTextColor(Color.parseColor(kqVar.bob));
        }
        if (!TextUtils.isEmpty(kqVar.fou)) {
            textView.setBackgroundColor(Color.parseColor(kqVar.fou));
        }
        textView.setGravity(17);
        textView.setTextSize(kqVar.csi);
    }

    private void oq(String str) {
        if (TextUtils.isEmpty(str)) {
            this.syt.setGravity(17);
            return;
        }
        str.hashCode();
        if (str.equals(ViewHierarchyConstants.DIMENSION_LEFT_KEY)) {
            this.syt.setGravity(3);
        } else if (str.equals("right")) {
            this.syt.setGravity(5);
        } else {
            this.syt.setGravity(17);
        }
    }

    private List<String> vvw() {
        com.bytedance.adsdk.oq.dgq dgqVar;
        fax faxVarNb;
        List<com.bytedance.adsdk.oq.nn.kq> listBob;
        if (((fou) this).rjo == null || (dgqVar = this.oq) == null || (faxVarNb = dgqVar.nb()) == null) {
            return null;
        }
        String strFou = ((fou) this).rjo.fou();
        if ((!TextUtils.isEmpty(strFou) || !TextUtils.isEmpty(this.vvw)) && (listBob = ((fou) this).rjo.bob()) != null) {
            String strKq = this.vvw;
            if (TextUtils.isEmpty(strKq)) {
                strKq = faxVarNb.kq(strFou);
            }
            if (!TextUtils.isEmpty(strKq)) {
                int length = strKq.length();
                this.nn.clear();
                for (int i = 0; i < listBob.size(); i++) {
                    com.bytedance.adsdk.oq.nn.kq kqVar = listBob.get(i);
                    int iMax = kqVar.kq;
                    int iMax2 = kqVar.oq;
                    if (iMax < 0) {
                        iMax = Math.max(iMax + length, 0);
                    }
                    if (iMax2 < 0) {
                        iMax2 = Math.max(iMax2 + length, 0);
                    }
                    if (iMax + iMax2 > length) {
                        this.nn.add("");
                    } else {
                        if (listBob.size() == 1 && iMax == 0 && iMax2 == 0) {
                            iMax2 = length;
                        }
                        this.nn.add(strKq.substring(iMax, iMax2 + iMax));
                    }
                }
                return this.nn;
            }
        }
        return null;
    }

    @Override // com.bytedance.adsdk.oq.bob.bob.fou, com.bytedance.adsdk.oq.bob.bob.kq
    public void oq(Canvas canvas, Matrix matrix, int i) {
        if (this.syt != null) {
            canvas.save();
            canvas.concat(matrix);
            kq(i);
            bob(rhi());
            this.syt.draw(canvas);
            canvas.restore();
            return;
        }
        super.oq(canvas, matrix, i);
    }

    private static void kq(View view, int i, int i2) {
        view.layout(0, 0, i, i2);
        view.measure(View.MeasureSpec.makeMeasureSpec(i, MemoryConstants.GB), View.MeasureSpec.makeMeasureSpec(i2, MemoryConstants.GB));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public void kq(String str) {
        this.vvw = str;
    }
}
