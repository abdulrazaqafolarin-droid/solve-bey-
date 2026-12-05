package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.share.internal.ShareConstants;
import java.text.DecimalFormat;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class ou extends rhi {
    public ou(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar) {
        super(context, dynamicRootView, sytVar);
        this.syt += 6;
        if (this.vvw.wol()) {
            com.bytedance.sdk.component.adexpress.rhi.kq kqVar = new com.bytedance.sdk.component.adexpress.rhi.kq(context, this.vvw.rjo(), this.vvw.csi(), 1, this.vvw.syt());
            this.nze = kqVar;
            kqVar.setMaxLines(1);
        } else {
            TextView textView = new TextView(context);
            this.nze = textView;
            textView.setIncludeFontPadding(false);
        }
        this.nze.setTag(Integer.valueOf(getClickArea()));
        addView(this.nze, getWidgetLayoutParams());
    }

    private boolean kq() {
        DynamicRootView dynamicRootView = this.suf;
        return (dynamicRootView == null || dynamicRootView.getRenderRequest() == null || this.suf.getRenderRequest().nn() == 4) ? false : true;
    }

    private void nn() {
        int iKq;
        if (TextUtils.equals(this.wki.nn().oq(), ShareConstants.FEED_SOURCE_PARAM) || TextUtils.equals(this.wki.nn().oq(), "title") || TextUtils.equals(this.wki.nn().oq(), "text_star")) {
            int[] iArrOq = com.bytedance.sdk.component.adexpress.dynamic.csi.ubx.oq(this.vvw.rhi(), this.vvw.csi(), true);
            int iKq2 = (int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(getContext(), this.vvw.oq());
            int iKq3 = (int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(getContext(), this.vvw.bob());
            int iKq4 = (int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(getContext(), this.vvw.fou());
            int iKq5 = (int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(getContext(), this.vvw.kq());
            int iMin = Math.min(iKq2, iKq5);
            if (TextUtils.equals(this.wki.nn().oq(), ShareConstants.FEED_SOURCE_PARAM) && (iKq = ((this.syt - ((int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(getContext(), this.vvw.csi()))) - iKq2) - iKq5) > 1 && iKq <= iMin * 2) {
                int i = iKq / 2;
                this.nze.setPadding(iKq3, iKq2 - i, iKq4, iKq5 - (iKq - i));
                return;
            }
            int i2 = (((iArrOq[1] + iKq2) + iKq5) - this.syt) - 2;
            if (i2 <= 1) {
                return;
            }
            if (i2 <= iMin * 2) {
                int i3 = i2 / 2;
                this.nze.setPadding(iKq3, iKq2 - i3, iKq4, iKq5 - (i2 - i3));
            } else if (i2 > iKq2 + iKq5) {
                final int i4 = (i2 - iKq2) - iKq5;
                this.nze.setPadding(iKq3, 0, iKq4, 0);
                if (i4 <= ((int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(getContext(), 1.0f)) + 1) {
                    ((TextView) this.nze).setTextSize(this.vvw.csi() - 1.0f);
                } else if (i4 <= (((int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(getContext(), 1.0f)) + 1) * 2) {
                    ((TextView) this.nze).setTextSize(this.vvw.csi() - 2.0f);
                } else {
                    post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ou.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                ViewGroup.LayoutParams layoutParams = ou.this.nze.getLayoutParams();
                                ou ouVar = ou.this;
                                layoutParams.height = ouVar.syt + i4;
                                ouVar.nze.setLayoutParams(layoutParams);
                                ou.this.nze.setTranslationY(-i4);
                                ((ViewGroup) ou.this.nze.getParent()).setClipChildren(false);
                                ((ViewGroup) ou.this.nze.getParent().getParent()).setClipChildren(false);
                            } catch (Throwable unused) {
                            }
                        }
                    });
                }
            } else if (iKq2 > iKq5) {
                this.nze.setPadding(iKq3, iKq2 - (i2 - iMin), iKq4, iKq5 - iMin);
            } else {
                this.nze.setPadding(iKq3, iKq2 - iMin, iKq4, iKq5 - (i2 - iMin));
            }
        }
        if (TextUtils.equals(this.wki.nn().oq(), "fillButton")) {
            this.nze.setTextAlignment(2);
            ((TextView) this.nze).setGravity(17);
        }
    }

    private void ubx() {
        if (this.nze instanceof com.bytedance.sdk.component.adexpress.rhi.kq) {
            String text = getText();
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(text);
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.optString(i));
                }
            } catch (JSONException unused) {
                arrayList.add(text);
            }
            ((com.bytedance.sdk.component.adexpress.rhi.kq) this.nze).setMaxLines(1);
            ((com.bytedance.sdk.component.adexpress.rhi.kq) this.nze).setTextColor(this.vvw.rjo());
            ((com.bytedance.sdk.component.adexpress.rhi.kq) this.nze).setTextSize(this.vvw.csi());
            ((com.bytedance.sdk.component.adexpress.rhi.kq) this.nze).setAnimationText(arrayList);
            ((com.bytedance.sdk.component.adexpress.rhi.kq) this.nze).setAnimationType(this.vvw.wee());
            ((com.bytedance.sdk.component.adexpress.rhi.kq) this.nze).setAnimationDuration(this.vvw.bss() * 1000);
            ((com.bytedance.sdk.component.adexpress.rhi.kq) this.nze).kq();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rhi, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.wf
    public boolean dgq() {
        int i;
        double d;
        super.dgq();
        if (TextUtils.isEmpty(getText())) {
            this.nze.setVisibility(4);
            return true;
        }
        if (this.vvw.wol()) {
            ubx();
            return true;
        }
        ((TextView) this.nze).setText(this.vvw.rhi());
        ((TextView) this.nze).setTextDirection(5);
        this.nze.setTextAlignment(this.vvw.syt());
        ((TextView) this.nze).setTextColor(this.vvw.rjo());
        ((TextView) this.nze).setTextSize(this.vvw.csi());
        if (this.vvw.jhe()) {
            int iUml = this.vvw.uml();
            if (iUml > 0) {
                ((TextView) this.nze).setLines(iUml);
                ((TextView) this.nze).setEllipsize(TextUtils.TruncateAt.END);
            }
        } else {
            ((TextView) this.nze).setMaxLines(1);
            ((TextView) this.nze).setGravity(17);
            ((TextView) this.nze).setEllipsize(TextUtils.TruncateAt.END);
        }
        com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar = this.wki;
        if (sytVar != null && sytVar.nn() != null) {
            if (com.bytedance.sdk.component.adexpress.fou.oq() && kq() && (TextUtils.equals(this.wki.nn().oq(), "text_star") || TextUtils.equals(this.wki.nn().oq(), "score-count") || TextUtils.equals(this.wki.nn().oq(), "score-count-type-1") || TextUtils.equals(this.wki.nn().oq(), "score-count-type-2"))) {
                setVisibility(8);
                return true;
            }
            if (TextUtils.equals(this.wki.nn().oq(), "score-count") || TextUtils.equals(this.wki.nn().oq(), "score-count-type-2")) {
                try {
                    try {
                        i = Integer.parseInt(getText());
                    } catch (NumberFormatException unused) {
                        i = -1;
                    }
                    if (i < 0) {
                        if (com.bytedance.sdk.component.adexpress.fou.oq()) {
                            setVisibility(8);
                            return true;
                        }
                        this.nze.setVisibility(0);
                    }
                    if (TextUtils.equals(this.wki.nn().oq(), "score-count-type-2")) {
                        ((TextView) this.nze).setText(String.format(new DecimalFormat("(###,###,###)").format(i), Integer.valueOf(i)));
                        ((TextView) this.nze).setGravity(17);
                        return true;
                    }
                    kq((TextView) this.nze, i, getContext(), "tt_comment_num");
                } catch (Exception unused2) {
                }
            } else if (TextUtils.equals(this.wki.nn().oq(), "text_star")) {
                try {
                    d = Double.parseDouble(getText());
                } catch (Exception unused3) {
                    d = -1.0d;
                }
                if (d < 0.0d || d > 5.0d) {
                    if (com.bytedance.sdk.component.adexpress.fou.oq()) {
                        setVisibility(8);
                        return true;
                    }
                    this.nze.setVisibility(0);
                }
                ((TextView) this.nze).setIncludeFontPadding(false);
                ((TextView) this.nze).setText(String.format("%.1f", Double.valueOf(d)));
            } else if (TextUtils.equals("privacy-detail", this.wki.nn().oq())) {
                ((TextView) this.nze).setText("Permission list | Privacy policy");
            } else if (TextUtils.equals(this.wki.nn().oq(), "development-name")) {
                ((TextView) this.nze).setText(com.bytedance.sdk.component.utils.uml.kq(com.bytedance.sdk.component.adexpress.fou.kq(), "tt_text_privacy_development") + getText());
            } else if (TextUtils.equals(this.wki.nn().oq(), "app-version")) {
                ((TextView) this.nze).setText(com.bytedance.sdk.component.utils.uml.kq(com.bytedance.sdk.component.adexpress.fou.kq(), "tt_text_privacy_app_version") + getText());
            } else {
                ((TextView) this.nze).setText(getText());
            }
            this.nze.setTextAlignment(this.vvw.syt());
            ((TextView) this.nze).setGravity(this.vvw.dgq());
            if (com.bytedance.sdk.component.adexpress.fou.oq()) {
                nn();
            }
        }
        return true;
    }

    public String getText() {
        String strRhi = this.vvw.rhi();
        if (TextUtils.isEmpty(strRhi)) {
            if (!com.bytedance.sdk.component.adexpress.fou.oq() && TextUtils.equals(this.wki.nn().oq(), "text_star")) {
                strRhi = "5";
            }
            if (!com.bytedance.sdk.component.adexpress.fou.oq() && TextUtils.equals(this.wki.nn().oq(), "score-count")) {
                strRhi = "6870";
            }
        }
        return (TextUtils.equals(this.wki.nn().oq(), "title") || TextUtils.equals(this.wki.nn().oq(), "subtitle")) ? strRhi.replace("\n", "") : strRhi;
    }

    public void kq(TextView textView, int i, Context context, String str) {
        textView.setText("(" + String.format(com.bytedance.sdk.component.utils.uml.kq(context, str), Integer.valueOf(i)) + ")");
        if (i == -1) {
            textView.setVisibility(8);
        }
    }
}
