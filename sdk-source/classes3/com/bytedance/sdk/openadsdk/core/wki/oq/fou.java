package com.bytedance.sdk.openadsdk.core.wki.oq;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.rs;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.widget.fax;
import com.bytedance.sdk.openadsdk.core.widget.gm;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.mxq;
import com.bytedance.sdk.openadsdk.utils.ubx;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou extends csi {
    private final Rect aq;
    private TextView bss;
    private final Rect clh;
    private boolean ea;
    private final Rect evn;
    private int fm;
    private int hlh;
    private float hn;
    private float jhy;
    private TextView jq;
    private ImageView ls;
    private ColorStateList mz;
    private final int noa;
    private TextView nz;
    private SeekBar oxe;
    private View pfu;
    private ImageView pms;
    private ColorStateList pw;
    private final Rect qdf;
    private boolean qip;
    private final gm rao;
    private final int rhg;
    private float rrl;
    private final Rect rul;
    private TextView rz;
    private View syw;
    private TextView tvh;
    private int uaj;
    private int ui;
    private float vd;
    private float vho;
    private ImageView wbn;
    private TextView wee;
    private ColorStateList wj;
    private View wol;
    private final View.OnTouchListener wxb;
    private int xk;
    private final rs xp;
    private TextView ye;
    private int ysx;
    private ImageView yyl;

    public fou(Context context, ViewGroup viewGroup, boolean z2, int i, uml umlVar, com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar, boolean z3) {
        super(context, viewGroup, z2, i, umlVar, bobVar, z3);
        this.xp = new rs(this);
        this.ea = false;
        this.qip = false;
        this.ysx = 0;
        this.xk = 0;
        this.ui = 0;
        this.uaj = 0;
        this.hlh = 0;
        this.qdf = new Rect();
        this.aq = new Rect();
        this.fm = 0;
        this.wxb = new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.fou.7
            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 2) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                } else if (actionMasked == 3) {
                    view.getParent().requestDisallowInterceptTouchEvent(false);
                }
                return false;
            }
        };
        this.rul = new Rect();
        this.evn = new Rect();
        this.clh = new Rect();
        this.ebt = sns.kq().getApplicationContext();
        fou(z3);
        this.bob = viewGroup;
        this.mq = z2;
        gm gmVar = new gm(this);
        this.rao = gmVar;
        gmVar.kq(this.mq);
        DisplayMetrics displayMetrics = this.ebt.getResources().getDisplayMetrics();
        this.rhg = displayMetrics.widthPixels;
        this.noa = displayMetrics.heightPixels;
        this.nb = i;
        this.zfx = bobVar;
        this.ou = umlVar;
        fou(8);
        kq(context, this.bob);
        fou();
        vvw();
    }

    private void ebt() {
        TextView textView = this.jq;
        if (textView != null) {
            textView.setTextSize(0, this.rrl);
            ColorStateList colorStateList = this.mz;
            if (colorStateList != null) {
                this.jq.setTextColor(colorStateList);
            }
            this.jq.setAlpha(this.jhy);
            this.jq.setShadowLayer(bss.oq(this.ebt, 1.0f), 0.0f, 0.0f, com.bytedance.sdk.component.utils.uml.rjo(this.ebt, "tt_72000000"));
            TextView textView2 = this.jq;
            Rect rect = this.rul;
            bss.kq(textView2, rect.left, rect.top, rect.right, rect.bottom);
        }
        TextView textView3 = this.ye;
        if (textView3 != null) {
            textView3.setTextSize(0, this.vho);
            ColorStateList colorStateList2 = this.pw;
            if (colorStateList2 != null) {
                this.ye.setTextColor(colorStateList2);
            }
            this.ye.setAlpha(this.vd);
            this.ye.setShadowLayer(bss.oq(this.ebt, 1.0f), 0.0f, 0.0f, com.bytedance.sdk.component.utils.uml.rjo(this.ebt, "tt_72000000"));
            TextView textView4 = this.ye;
            Rect rect2 = this.evn;
            bss.kq(textView4, rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
        ImageView imageView = this.pms;
        if (imageView != null) {
            Rect rect3 = this.clh;
            bss.kq(imageView, rect3.left, rect3.top, rect3.right, rect3.bottom);
        }
        ImageView imageView2 = this.pms;
        if (imageView2 != null) {
            imageView2.setImageDrawable(com.bytedance.sdk.component.utils.uml.bob(this.ebt, "tt_enlarge_video"));
        }
        TextView textView5 = this.wee;
        if (textView5 != null) {
            ColorStateList colorStateList3 = this.wj;
            if (colorStateList3 != null) {
                textView5.setTextColor(colorStateList3);
            }
            this.wee.setAlpha(this.hn);
            TextView textView6 = this.wee;
            Rect rect4 = this.evn;
            bss.kq(textView6, rect4.left, rect4.top, rect4.right, rect4.bottom);
        }
        View view = this.wol;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = this.fm;
            this.wol.setLayoutParams(layoutParams);
            this.wol.setBackground(ubx.kq(this.ebt, "tt_video_black_desc_gradient"));
        }
        oq(false, true);
    }

    private void ou() {
        DisplayMetrics displayMetrics = this.ebt.getResources().getDisplayMetrics();
        TextView textView = this.jq;
        if (textView != null) {
            this.rrl = textView.getTextSize();
            this.jq.setTextSize(2, 14.0f);
            ColorStateList textColors = this.jq.getTextColors();
            this.mz = textColors;
            if (textColors != null) {
                this.jq.setTextColor(-1);
            }
            this.jhy = this.jq.getAlpha();
            this.jq.setAlpha(0.85f);
            this.jq.setShadowLayer(0.0f, bss.oq(this.ebt, 0.5f), bss.oq(this.ebt, 0.5f), com.bytedance.sdk.component.utils.uml.rjo(this.ebt, "tt_b2000000"));
            ViewGroup.LayoutParams layoutParams = this.jq.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                this.rul.set(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                bss.kq(this.jq, (int) TypedValue.applyDimension(1, 16.0f, displayMetrics), this.rul.top, (int) TypedValue.applyDimension(1, 14.0f, displayMetrics), this.rul.bottom);
            }
        }
        TextView textView2 = this.ye;
        if (textView2 != null) {
            this.vho = textView2.getTextSize();
            this.ye.setTextSize(2, 14.0f);
            ColorStateList textColors2 = this.ye.getTextColors();
            this.pw = textColors2;
            if (textColors2 != null) {
                this.ye.setTextColor(-1);
            }
            this.vd = this.ye.getAlpha();
            this.ye.setAlpha(0.85f);
            this.ye.setShadowLayer(0.0f, bss.oq(this.ebt, 0.5f), bss.oq(this.ebt, 0.5f), com.bytedance.sdk.component.utils.uml.rjo(this.ebt, "tt_b2000000"));
            ViewGroup.LayoutParams layoutParams2 = this.ye.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                this.evn.set(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                TextView textView3 = this.ye;
                int iApplyDimension = (int) TypedValue.applyDimension(1, 14.0f, displayMetrics);
                Rect rect = this.evn;
                bss.kq(textView3, iApplyDimension, rect.top, rect.right, rect.bottom);
            }
        }
        ImageView imageView = this.pms;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                this.clh.set(marginLayoutParams3.leftMargin, marginLayoutParams3.topMargin, marginLayoutParams3.rightMargin, marginLayoutParams3.bottomMargin);
                ImageView imageView2 = this.pms;
                Rect rect2 = this.clh;
                bss.kq(imageView2, rect2.left, rect2.top, (int) TypedValue.applyDimension(1, 16.0f, displayMetrics), this.clh.bottom);
            }
        }
        ImageView imageView3 = this.pms;
        if (imageView3 != null) {
            imageView3.setImageDrawable(com.bytedance.sdk.component.utils.uml.bob(this.ebt, "tt_shrink_fullscreen"));
        }
        TextView textView4 = this.wee;
        if (textView4 != null) {
            ColorStateList textColors3 = textView4.getTextColors();
            this.wj = textColors3;
            if (textColors3 != null) {
                this.wee.setTextColor(-1);
            }
            this.hn = this.wee.getAlpha();
            this.wee.setAlpha(0.85f);
            ViewGroup.LayoutParams layoutParams4 = this.wee.getLayoutParams();
            if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
                this.aq.set(marginLayoutParams4.leftMargin, marginLayoutParams4.topMargin, marginLayoutParams4.rightMargin, marginLayoutParams4.bottomMargin);
                TextView textView5 = this.wee;
                int iApplyDimension2 = (int) TypedValue.applyDimension(1, 1.0f, displayMetrics);
                Rect rect3 = this.evn;
                bss.kq(textView5, iApplyDimension2, rect3.top, rect3.right, rect3.bottom);
            }
        }
        View view = this.wol;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
            this.fm = layoutParams5.height;
            layoutParams5.height = (int) TypedValue.applyDimension(1, 49.0f, displayMetrics);
            this.wol.setLayoutParams(layoutParams5);
            this.wol.setBackgroundResource(com.bytedance.sdk.component.utils.uml.fou(this.ebt, "tt_shadow_fullscreen_top"));
        }
        oq(false, true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.csi
    public void bob(boolean z2) {
        TextView textView = this.bss;
        if (textView != null) {
            bss.kq((View) textView, (!this.mq && z2) ? 0 : 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.csi
    public void csi() {
        this.xp.removeMessages(1);
        this.xp.sendMessageDelayed(this.xp.obtainMessage(1), 2000L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.csi
    public void dgq() {
        this.oxe.setProgress(0);
        this.oxe.setSecondaryProgress(0);
        this.ye.setText(com.bytedance.sdk.component.utils.uml.kq(this.ebt, "tt_00_00"));
        this.jq.setText(com.bytedance.sdk.component.utils.uml.kq(this.ebt, "tt_00_00"));
        fou(8);
        if (nb()) {
            this.fou.setVisibility(8);
        }
        ImageView imageView = this.syt;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        fou(8);
        bss.kq(this.pfu, 8);
        bss.kq(this.nn, 8);
        bss.kq((View) this.ubx, 8);
        bss.kq(this.vvw, 8);
        bss.kq((View) this.wki, 8);
        bss.kq((View) this.suf, 8);
        bss.kq((View) this.nze, 8);
        fax faxVar = this.ibd;
        if (faxVar != null) {
            faxVar.kq(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.csi
    @SuppressLint({"ClickableViewAccessibility"})
    public void fou() {
        super.fou();
        this.rao.kq(this.bob);
        bss.kq((View) this.yyl, (this.mq || (this.nb & 1) == 1) ? 8 : 0);
        this.yyl.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.fou.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (fou.this.mxq()) {
                    fou fouVar = fou.this;
                    fouVar.rs.bob(fouVar, view);
                }
            }
        });
        bss.kq((View) this.nz, (!this.mq || (this.nb & 2) == 2) ? 0 : 8);
        this.nz.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.fou.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (fou.this.mxq()) {
                    fou fouVar = fou.this;
                    fouVar.rs.fou(fouVar, view);
                }
            }
        });
        this.wbn.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.fou.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (fou.this.mxq()) {
                    fou fouVar = fou.this;
                    fouVar.rs.csi(fouVar, view);
                }
            }
        });
        this.ls.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.fou.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                fou.this.oq(false, true);
                fou.this.syt();
                fou.this.rjo();
                fou.this.mxq();
            }
        });
        this.pms.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.fou.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (fou.this.mxq()) {
                    fou fouVar = fou.this;
                    fouVar.rs.oq(fouVar, view);
                }
            }
        });
        this.oxe.setThumbOffset(0);
        this.oxe.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.fou.6
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i, boolean z2) {
                if (fou.this.mxq()) {
                    fou fouVar = fou.this;
                    fouVar.rs.kq(fouVar, i, z2);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                if (!fou.this.ea && fou.this.ebt != null) {
                    seekBar.setThumb(ubx.kq(sns.kq(), "tt_seek_thumb_press"));
                }
                if (fou.this.mxq()) {
                    seekBar.setThumbOffset(0);
                    fou fouVar = fou.this;
                    fouVar.rs.oq(fouVar, seekBar.getProgress());
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                if (!fou.this.ea && fou.this.ebt != null) {
                    seekBar.setThumb(ubx.kq(sns.kq(), "tt_seek_thumb_normal"));
                }
                if (fou.this.mxq()) {
                    seekBar.setThumbOffset(0);
                    fou fouVar = fou.this;
                    fouVar.rs.kq(fouVar, seekBar.getProgress());
                }
            }
        });
        this.oxe.setOnTouchListener(this.wxb);
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.csi, com.bykv.vk.openvk.kq.kq.kq.fou.oq
    @SuppressLint({"ClickableViewAccessibility"})
    public /* bridge */ /* synthetic */ void kq(uml umlVar, WeakReference weakReference, boolean z2) {
        kq(umlVar, (WeakReference<Context>) weakReference, z2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.csi, com.bytedance.sdk.openadsdk.core.widget.fax.oq
    public boolean nn() {
        return this.ea;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.csi
    public void oq(boolean z2) {
        int i = nn() ? this.noa : this.sns;
        int iOq = nn() ? this.rhg : this.wcx;
        if (this.fax <= 0 || this.gm <= 0 || i <= 0) {
            return;
        }
        if (!mq() && !nn() && (this.nb & 8) != 8) {
            iOq = bss.oq(this.ebt, 228.0f);
        }
        int i2 = this.gm;
        int i3 = this.fax;
        int i4 = (int) (i3 * ((i * 1.0f) / i2));
        if (i4 > iOq) {
            i = (int) (i2 * ((iOq * 1.0f) / i3));
        } else {
            iOq = i4;
        }
        if (!z2 && !nn()) {
            i = this.sns;
            iOq = this.wcx;
        }
        this.fou.kq(i, iOq);
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.csi
    public void rhi() {
        this.xp.removeMessages(1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.csi
    public void rjo() {
        uml umlVar;
        bss.rhi(this.rhi);
        bss.rhi(this.rjo);
        bss.csi(this.syw);
        if (this.syt != null && (umlVar = this.ou) != null && umlVar.job() != null && this.ou.job().nn() != null) {
            bss.rhi(this.syt);
            com.bytedance.sdk.openadsdk.gm.oq.oq().kq(this.ou.job().nn(), this.ou.job().bob(), this.ou.job().oq(), this.syt, this.ou);
        }
        if (this.csi.getVisibility() == 0) {
            bss.kq((View) this.csi, 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.csi
    public void syt() {
        bss.csi(this.rhi);
        bss.csi(this.syw);
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.csi, com.bytedance.sdk.openadsdk.core.widget.fax.oq
    public void ubx() {
        kq(true, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.csi
    public void kq(Context context, View view) {
        super.kq(context, view);
        this.nz = (TextView) view.findViewById(mxq.gg);
        this.yyl = (ImageView) view.findViewById(mxq.xb);
        this.wol = view.findViewById(mxq.tk);
        this.wbn = (ImageView) view.findViewById(mxq.xgx);
        this.bss = (TextView) view.findViewById(mxq.ayo);
        this.wee = (TextView) view.findViewById(mxq.qvq);
        this.tvh = (TextView) view.findViewById(mxq.ze);
        this.syw = view.findViewById(mxq.oyl);
        this.ls = (ImageView) view.findViewById(mxq.wqw);
        TextView textView = (TextView) view.findViewById(mxq.vi);
        this.rz = textView;
        textView.setText(com.bytedance.sdk.component.utils.uml.kq(context, "tt_video_retry_des_txt"));
        this.oxe = (SeekBar) view.findViewById(mxq.jvy);
        this.ye = (TextView) view.findViewById(mxq.lqo);
        this.jq = (TextView) view.findViewById(mxq.ax);
        this.pfu = view.findViewById(mxq.kiq);
        this.pms = (ImageView) view.findViewById(mxq.tn);
        this.dgq = view.findViewById(mxq.kfr);
    }

    private void csi(boolean z2) {
        if (z2) {
            ou();
        } else {
            ebt();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.csi
    public void oq(@Nullable ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        if (viewGroup == null || (viewGroup2 = this.bob) == null || !(viewGroup2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        this.ea = false;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.bob.getLayoutParams();
        marginLayoutParams.width = this.ui;
        marginLayoutParams.height = this.uaj;
        marginLayoutParams.leftMargin = this.xk;
        marginLayoutParams.topMargin = this.ysx;
        this.bob.setLayoutParams(marginLayoutParams);
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.addRule(3, this.hlh);
            viewGroup.setLayoutParams(layoutParams2);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            Rect rect = this.qdf;
            bss.kq(viewGroup, rect.left, rect.top, rect.right, rect.bottom);
        }
        oq(true);
        this.pms.setImageDrawable(com.bytedance.sdk.component.utils.uml.bob(this.ebt, "tt_enlarge_video"));
        this.oxe.setThumb(ubx.kq(this.ebt, "tt_seek_thumb_normal"));
        this.oxe.setThumbOffset(0);
        com.bykv.vk.openvk.kq.kq.oq.fou.kq.kq((View) this.bob, true);
        csi(this.ea);
        bss.kq(this.wol, 8);
        if ((this.nb & 2) == 2) {
            bss.kq((View) this.nz, 0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.csi
    public void kq(String str) {
        TextView textView = this.bss;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.wee;
        if (textView2 != null) {
            textView2.setText(str);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.csi
    public void kq(int i) {
        View view = this.pfu;
        if (view == null || view.getVisibility() != 0) {
            this.oxe.setProgress(i);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.csi
    public void kq(long j, long j2) {
        this.ye.setText(com.bykv.vk.openvk.kq.kq.oq.fou.kq.kq(j2));
        this.jq.setText(com.bykv.vk.openvk.kq.kq.oq.fou.kq.kq(j));
        this.oxe.setProgress(com.bykv.vk.openvk.kq.kq.oq.fou.kq.kq(j, j2));
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.csi, com.bykv.vk.openvk.kq.kq.kq.fou.oq
    public void kq() {
        kq(false, this.mq);
        gm();
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.csi
    public void kq(long j) {
        this.jq.setText(com.bykv.vk.openvk.kq.kq.oq.fou.kq.kq(j));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.csi
    @SuppressLint({"ClickableViewAccessibility"})
    public void kq(uml umlVar, WeakReference<Context> weakReference, boolean z2) {
        String strBe;
        String strKq;
        uml umlVar2;
        if (umlVar == null) {
            return;
        }
        kq(this.bob, sns.kq());
        kq(false, this.mq);
        bss.kq(this.nn, 0);
        bss.kq((View) this.ubx, 0);
        bss.kq(this.vvw, 0);
        if (this.ubx != null && (umlVar2 = this.ou) != null && umlVar2.job() != null && this.ou.job().nn() != null) {
            com.bytedance.sdk.openadsdk.gm.oq.oq().kq(this.ou.job().nn(), this.ou.job().bob(), this.ou.job().oq(), this.ubx, this.ou);
        }
        if (!TextUtils.isEmpty(umlVar.fsp())) {
            strBe = umlVar.fsp();
        } else if (!TextUtils.isEmpty(umlVar.gg())) {
            strBe = umlVar.gg();
        } else if (!TextUtils.isEmpty(umlVar.be())) {
            strBe = umlVar.be();
        } else {
            strBe = "";
        }
        uml umlVar3 = this.ou;
        if (umlVar3 != null && umlVar3.qvq() != null && this.ou.qvq().kq() != null) {
            bss.kq((View) this.wki, 0);
            bss.kq((View) this.suf, 4);
            if (this.wki != null) {
                com.bytedance.sdk.openadsdk.gm.oq.oq().kq(this.ou.qvq(), this.wki, umlVar);
                this.wki.setOnClickListener(this.ktb);
                this.wki.setOnTouchListener(this.ktb);
            }
        } else if (!TextUtils.isEmpty(strBe)) {
            bss.kq((View) this.wki, 4);
            bss.kq((View) this.suf, 0);
            TextView textView = this.suf;
            if (textView != null) {
                textView.setText(strBe.substring(0, 1));
                this.suf.setOnClickListener(this.ktb);
                this.suf.setOnTouchListener(this.ktb);
            }
        }
        if (this.nze != null && !TextUtils.isEmpty(strBe)) {
            this.nze.setText(strBe);
        }
        bss.kq((View) this.nze, 0);
        bss.kq((View) this.mxq, 0);
        int iWqw = umlVar.wqw();
        if (iWqw == 4) {
            strKq = com.bytedance.sdk.component.utils.uml.kq(this.ebt, "tt_video_download_apk");
        } else if (iWqw != 5) {
            strKq = com.bytedance.sdk.component.utils.uml.kq(this.ebt, "tt_video_mobile_go_detail");
        } else {
            strKq = com.bytedance.sdk.component.utils.uml.kq(this.ebt, "tt_video_dial_phone");
        }
        TextView textView2 = this.mxq;
        if (textView2 != null) {
            textView2.setText(strKq);
            this.mxq.setOnClickListener(this.ktb);
            this.mxq.setOnTouchListener(this.ktb);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.csi
    public boolean oq(int i) {
        SeekBar seekBar = this.oxe;
        return seekBar != null && i > seekBar.getSecondaryProgress();
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.csi
    public void kq(@Nullable ViewGroup viewGroup) {
        if (viewGroup != null && (this.bob.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            this.ea = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.bob.getLayoutParams();
            this.xk = marginLayoutParams.leftMargin;
            this.ysx = marginLayoutParams.topMargin;
            this.ui = marginLayoutParams.width;
            this.uaj = marginLayoutParams.height;
            marginLayoutParams.width = -1;
            marginLayoutParams.height = -1;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.leftMargin = 0;
            this.bob.setLayoutParams(marginLayoutParams);
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                int[] rules = layoutParams2.getRules();
                this.hlh = rules.length > 0 ? rules[3] : 0;
                layoutParams2.addRule(3, 0);
                viewGroup.setLayoutParams(layoutParams2);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                this.qdf.set(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                bss.kq(viewGroup, 0, 0, 0, 0);
            }
            oq(true);
            this.pms.setImageDrawable(com.bytedance.sdk.component.utils.uml.bob(this.ebt, "tt_shrink_video"));
            this.oxe.setThumb(ubx.kq(this.ebt, "tt_seek_thumb_fullscreen_selector"));
            this.oxe.setThumbOffset(0);
            com.bykv.vk.openvk.kq.kq.oq.fou.kq.kq((View) this.bob, false);
            csi(this.ea);
            bss.kq(this.wol, 8);
            if (!this.mq) {
                bss.kq((View) this.yyl, 8);
                bss.kq((View) this.nz, 8);
            } else if ((this.nb & 1) == 1) {
                bss.kq((View) this.yyl, 8);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.csi, com.bytedance.sdk.component.utils.rs.kq
    public void kq(Message message) {
        if (message.what != 1) {
            return;
        }
        ubx();
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.csi
    public void kq(boolean z2, boolean z3, boolean z4) {
        bss.kq(this.pfu, 0);
        if (this.ea) {
            bss.kq(this.wol, 0);
            bss.kq((View) this.wee, 0);
        } else if (z4) {
            bss.kq(this.wol, 8);
        }
        bss.kq((View) this.csi, (!z2 || this.rhi.getVisibility() == 0) ? 8 : 0);
        if (!this.mq && !this.ea) {
            if ((this.nb & 1) != 1 && !z4) {
                bss.kq((View) this.yyl, 0);
            }
            bss.kq((View) this.nz, z4 ? 8 : 0);
        }
        bss.kq((View) this.ye, 0);
        bss.kq((View) this.jq, 0);
        bss.kq((View) this.oxe, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.csi
    public void kq(boolean z2, boolean z3) {
        bss.kq(this.pfu, 8);
        bss.kq(this.wol, 8);
        bss.kq((View) this.csi, 8);
        if (!this.mq && !this.ea) {
            bss.kq((View) this.yyl, 8);
            if ((this.nb & 2) != 2) {
                bss.kq((View) this.nz, 8);
            }
        } else if ((this.nb & 1) == 1) {
            bss.kq((View) this.yyl, 8);
        }
        if (z3) {
            bss.kq((View) this.yyl, 8);
            bss.kq((View) this.nz, 8);
        }
        bob(false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.csi, com.bytedance.sdk.openadsdk.core.widget.gm.kq
    public void kq(View view, boolean z2) {
        if (nn()) {
            String str = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());
            uml umlVar = this.ou;
            if (umlVar != null && !TextUtils.isEmpty(umlVar.gg())) {
                kq(this.ou.gg());
            }
            this.tvh.setText(str);
        } else {
            kq("");
            this.tvh.setText("");
        }
        if (this.ha) {
            return;
        }
        bob(this.mq && !this.ea);
        if (mxq()) {
            this.rs.kq(this, view, true, this.rhi.getVisibility() != 0);
        }
    }
}
