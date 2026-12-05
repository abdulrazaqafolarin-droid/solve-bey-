package com.bytedance.sdk.openadsdk.core.ubx;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.rjo.syt;
import com.facebook.appevents.integrity.IntegrityManager;
import com.facebook.appevents.internal.ViewHierarchyConstants;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq {
    private int csi;
    private int dgq;
    private boolean fax;
    private Context gm;
    protected String kq;
    private float mxq;
    private TextUtils.TruncateAt nn;
    private float nze;
    private int rjo;
    private float sns;
    private boolean suf;
    private float ubx;
    private float vvw;
    private float wcx;
    private int wki;
    protected int oq = -16777216;
    private float bob = 12.0f;
    private float fou = -1.0f;
    private int rhi = Integer.MAX_VALUE;
    private int syt = 8388611;

    public oq(Context context, boolean z2) {
        this.gm = context;
        this.fax = z2;
    }

    private TextUtils.TruncateAt bob(String str) {
        if (TextUtils.equals(str, IntegrityManager.INTEGRITY_TYPE_NONE)) {
            return null;
        }
        return TextUtils.TruncateAt.END;
    }

    private int fou(String str) {
        str.hashCode();
        switch (str) {
            case "underline":
                return 8;
            case "strikethrough":
                return 16;
            case "none":
            default:
                return Integer.MAX_VALUE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0035  */
    private int oq(String str) {
        byte b;
        int iHashCode = str.hashCode();
        if (iHashCode != -1178781136) {
            if (iHashCode != -1039745817) {
                if (iHashCode == 3029637 && str.equals("bold")) {
                    b = 0;
                } else {
                    b = -1;
                }
            } else if (str.equals("normal")) {
                b = 2;
            } else {
                b = -1;
            }
        } else if (str.equals("italic")) {
            b = 1;
        } else {
            b = -1;
        }
        if (b != 0) {
            return b != 1 ? 0 : 2;
        }
        return 1;
    }

    public void kq(com.bytedance.adsdk.ugeno.dgq.rhi.kq kqVar) {
        if (kqVar == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.kq)) {
            kqVar.setText(TextUtils.equals("null", this.kq) ? "" : this.kq);
        }
        kqVar.setTextSize(1, this.bob);
        kqVar.setMinTextSize(syt.kq(this.gm, this.fou));
        kqVar.setTextColor(this.oq);
        kqVar.setGravity(this.syt);
        kqVar.setLines(this.rjo);
        kqVar.setMaxLines(this.rhi);
        int i = this.dgq;
        if (i != Integer.MAX_VALUE) {
            kqVar.setPaintFlags(i);
        }
        kqVar.setEllipsize(this.nn);
        if (this.ubx > 0.0f) {
            if (this.fax) {
                bob(kqVar);
            } else {
                oq(kqVar);
            }
        }
        kqVar.setTypeface(kq((int) this.vvw));
        fou(kqVar);
        float fKq = syt.kq(this.gm, this.bob);
        if (fKq > 0.0f) {
            kqVar.setLetterSpacing(this.wcx / fKq);
        }
        kqVar.setIncludeFontPadding(false);
    }

    private void bob(com.bytedance.adsdk.ugeno.dgq.rhi.kq kqVar) {
        float f = this.ubx;
        if (f <= 3.0f) {
            kqVar.setLineSpacing(0.0f, f);
        } else if (Build.VERSION.SDK_INT >= 28) {
            int iRound = Math.round(syt.kq(this.gm, (f - (this.bob * 1.2f)) / 2.0f));
            kqVar.setPadding(kqVar.getPaddingLeft(), kqVar.getPaddingTop() + iRound, kqVar.getPaddingRight(), kqVar.getPaddingBottom() + iRound);
            kqVar.setLineHeight(Math.round(syt.kq(this.gm, this.ubx)));
        }
    }

    private void fou(com.bytedance.adsdk.ugeno.dgq.rhi.kq kqVar) {
        if (!this.fax) {
            kqVar.setShadowLayer(this.sns, this.nze, this.mxq, this.wki);
        } else if (this.suf) {
            float f = this.sns;
            if (f <= 0.0f) {
                f = 1.0E-5f;
            }
            kqVar.setShadowLayer(f, this.nze, this.mxq, this.wki);
        }
    }

    private void oq(com.bytedance.adsdk.ugeno.dgq.rhi.kq kqVar) {
        kqVar.setLineSpacing(0.0f, this.ubx);
    }

    public void kq(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        str.hashCode();
        switch (str) {
            case "shadowColor":
                this.wki = com.bytedance.adsdk.ugeno.rjo.kq.kq(str2);
                this.suf = true;
                break;
            case "shadowOffsetX":
                this.nze = syt.kq(this.gm, com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, 0.0f));
                break;
            case "shadowOffsetY":
                this.mxq = syt.kq(this.gm, com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, 0.0f));
                break;
            case "textAlign":
                this.syt = kq(str2);
                break;
            case "textColor":
                this.oq = com.bytedance.adsdk.ugeno.rjo.kq.kq(str2);
                break;
            case "textStyle":
                this.csi = oq(str2);
                break;
            case "shadowBlur":
                this.sns = com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, 0.0f);
                break;
            case "textSize":
                this.bob = com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, 0.0f);
                break;
            case "textDecoration":
                this.dgq = fou(str2);
                break;
            case "fontWeight":
                float fKq = com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, -1.0f);
                this.vvw = fKq;
                if (fKq < 1.0f || fKq > 1000.0f) {
                    this.vvw = 400.0f;
                    break;
                }
                break;
            case "lineHeight":
                this.ubx = com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, 1.0f);
                break;
            case "text":
                this.kq = str2;
                break;
            case "lines":
                this.rjo = com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, 0);
                break;
            case "ellipsis":
                this.nn = bob(str2);
                break;
            case "minTextSize":
                this.fou = com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, -1.0f);
                break;
            case "maxLines":
                int iKq = com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, Integer.MAX_VALUE);
                this.rhi = iKq > 0 ? iKq : Integer.MAX_VALUE;
                break;
            case "letterSpacing":
                this.wcx = syt.kq(this.gm, com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, 0.0f));
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private int kq(String str) {
        str.hashCode();
        byte b = -1;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    b = 0;
                }
                break;
            case -348726240:
                if (str.equals("center_vertical")) {
                    b = 1;
                }
                break;
            case 3317767:
                if (str.equals(ViewHierarchyConstants.DIMENSION_LEFT_KEY)) {
                    b = 2;
                }
                break;
            case 108511772:
                if (str.equals("right")) {
                    b = 3;
                }
                break;
            case 1063616078:
                if (str.equals("center_horizontal")) {
                    b = 4;
                }
                break;
        }
        switch (b) {
            case 0:
                return 17;
            case 1:
                return 16;
            case 2:
            default:
                return 3;
            case 3:
                return 5;
            case 4:
                return 1;
        }
    }

    private Typeface kq(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            return Typeface.create(Typeface.DEFAULT, i, false);
        }
        return i >= 700 ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT;
    }
}
