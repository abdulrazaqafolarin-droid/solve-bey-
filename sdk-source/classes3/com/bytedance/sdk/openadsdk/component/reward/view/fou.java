package com.bytedance.sdk.openadsdk.component.reward.view;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.resource.drawable.a;
import com.bumptech.glide.load.resource.drawable.b;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.widget.mxq;
import com.bytedance.sdk.openadsdk.core.widget.sns;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.wol;
import com.facebook.internal.security.CertificateUtil;
import java.lang.ref.WeakReference;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou extends com.bytedance.sdk.openadsdk.core.rhi.csi {
    private TextView bob;
    private TextView csi;
    private sns fou;
    private mxq kq;
    private TextView oq;
    private TextView rhi;
    private boolean rjo;
    private com.bytedance.sdk.openadsdk.component.reward.kq.kq syt;

    public static class kq implements com.bytedance.sdk.component.csi.mxq {
        private final String bob;
        private final WeakReference<ImageView> fou;
        private final uml kq;
        private final String oq;

        public kq(ImageView imageView, uml umlVar, String str, String str2) {
            this.fou = new WeakReference<>(imageView);
            this.kq = umlVar;
            this.oq = str;
            this.bob = str2;
        }

        @Override // com.bytedance.sdk.component.csi.mxq
        public void kq(com.bytedance.sdk.component.csi.ubx ubxVar) {
            Object objOq = ubxVar.oq();
            if (objOq != null) {
                ImageView imageView = this.fou.get();
                if (objOq instanceof Bitmap) {
                    if (imageView != null) {
                        imageView.setImageBitmap((Bitmap) objOq);
                    }
                } else if (objOq instanceof Drawable) {
                    if (Build.VERSION.SDK_INT >= 28 && a.a(objOq)) {
                        b.a(objOq).start();
                    }
                    if (imageView != null) {
                        imageView.setImageDrawable((Drawable) objOq);
                    }
                }
                com.bytedance.sdk.openadsdk.fou.bob.oq(this.kq, this.bob, "load_vast_icon_success", (JSONObject) null);
            }
        }

        @Override // com.bytedance.sdk.component.csi.mxq
        public void kq(int i, String str, @Nullable Throwable th) {
            kq(i, str, this.oq);
        }

        private void kq(final int i, final String str, final String str2) {
            com.bytedance.sdk.openadsdk.fou.bob.kq(new com.bytedance.sdk.component.syt.syt("load_vast_icon_fail") { // from class: com.bytedance.sdk.openadsdk.component.reward.view.fou.kq.1
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("error_code", i);
                        jSONObject.put("description", i + CertificateUtil.DELIMITER + str);
                        jSONObject.put("url", str2);
                    } catch (Throwable unused) {
                    }
                    com.bytedance.sdk.openadsdk.fou.bob.oq(kq.this.kq, kq.this.bob, "load_vast_icon_fail", jSONObject);
                }
            });
        }
    }

    public fou(@NonNull Context context) {
        super(context);
        setOrientation(1);
        setVisibility(8);
        setBackgroundColor(-1);
    }

    private void csi() {
        setOrientation(0);
        setGravity(16);
        Context context = getContext();
        setPadding(bss.oq(context, 16.0f), bss.oq(context, 12.0f), bss.oq(context, 16.0f), bss.oq(context, 12.0f));
        sns snsVar = new sns(context);
        this.fou = snsVar;
        snsVar.setBackgroundColor(0);
        this.fou.setId(com.bytedance.sdk.openadsdk.utils.mxq.fou);
        addView(this.fou, new LinearLayout.LayoutParams(bss.oq(context, 48.0f), bss.oq(context, 48.0f)));
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        csiVar.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.leftMargin = bss.oq(context, 12.0f);
        layoutParams.weight = 1.0f;
        addView(csiVar, layoutParams);
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        this.csi = sytVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        sytVar.setEllipsize(truncateAt);
        this.csi.setGravity(16);
        this.csi.setSingleLine(true);
        this.csi.setTextSize(2, 17.0f);
        this.csi.setId(com.bytedance.sdk.openadsdk.utils.mxq.csi);
        this.csi.setTextColor(-16777216);
        csiVar.addView(this.csi, new LinearLayout.LayoutParams(-1, -2));
        mxq mxqVar = new mxq(context);
        this.kq = mxqVar;
        mxqVar.setId(com.bytedance.sdk.openadsdk.utils.mxq.rjo);
        csiVar.addView(this.kq, new LinearLayout.LayoutParams(-2, bss.oq(context, 14.0f)));
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar2 = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        this.oq = sytVar2;
        sytVar2.setGravity(17);
        this.oq.setEllipsize(truncateAt);
        this.oq.setSingleLine(true);
        this.oq.setTextColor(-1);
        this.oq.setTextSize(2, 16.0f);
        this.oq.setId(520093705);
        this.oq.setBackground(kq(context));
        this.oq.setText(this.syt.oq.jqv());
        addView(this.oq, new LinearLayout.LayoutParams(bss.oq(context, 164.0f), bss.oq(context, 36.0f)));
    }

    private void fou() {
        this.rjo = true;
        uml umlVar = this.syt.oq;
        int iUi = umlVar.ui();
        if ((iUi == 43 || iUi == 44) && ha.oq(umlVar)) {
            bob();
        } else if (this.syt.oxe == 1) {
            rhi();
        } else {
            csi();
        }
        if (this.oq == null) {
            this.oq = (TextView) this.syt.nz.findViewById(520093705);
        }
        TextView textView = this.oq;
        if (textView != null) {
            textView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.fou.1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    int width = ((ViewGroup) fou.this.oq.getParent()).getWidth();
                    if (width > 0) {
                        fou.this.oq.setMaxWidth((int) (width * 0.45f));
                    }
                }
            });
            if (!umlVar.bns()) {
                this.oq.setText(umlVar.vd() == 3 ? getButtonTextForNewStyleBar() : umlVar.jqv());
            } else if (umlVar.hw() != null && TextUtils.isEmpty(umlVar.hw().rhi())) {
                bss.kq((View) this.oq, 8);
            }
        }
        if (this.fou != null && umlVar.qvq() != null && !TextUtils.isEmpty(umlVar.qvq().kq())) {
            String strKq = umlVar.qvq().kq();
            if (umlVar.bns()) {
                com.bytedance.sdk.openadsdk.nn.fou.kq(umlVar.qvq()).bob(1).kq(new com.bytedance.sdk.openadsdk.nn.oq(umlVar, umlVar.qvq().kq(), new kq(this.fou, umlVar, strKq, this.syt.csi)));
                if (umlVar.hw() != null && umlVar.hw().oq() != null) {
                    umlVar.hw().oq().oq(0L);
                }
            } else {
                com.bytedance.sdk.openadsdk.gm.oq.oq().kq(umlVar.qvq(), this.fou, umlVar);
            }
        }
        TextView textView2 = this.csi;
        if (textView2 != null) {
            textView2.setText(umlVar.gg());
        }
        TextView textView3 = this.rhi;
        if (textView3 != null) {
            textView3.setText(kq(umlVar));
        }
        if (this.bob != null) {
            String strUml = ha.uml(this.syt.oq);
            if (TextUtils.isEmpty(strUml)) {
                strUml = "Play now";
            }
            this.bob.setText(strUml);
            this.bob.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.fou.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (fou.this.syt != null) {
                        com.bytedance.sdk.openadsdk.component.reward.oq.kq(fou.this.syt);
                    }
                }
            });
        }
        mxq mxqVar = this.kq;
        if (mxqVar != null) {
            bss.kq((TextView) null, mxqVar, umlVar);
        }
        if (this.syt.oxe == 2 && umlVar.vd() == 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.oq.getLayoutParams();
            layoutParams.height = bss.oq(this.syt.bss, 55.0f);
            layoutParams.topMargin = bss.oq(this.syt.bss, 20.0f);
            this.oq.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) getLayoutParams();
            layoutParams2.bottomMargin = bss.oq(this.syt.bss, 12.0f);
            setLayoutParams(layoutParams2);
        }
        oq();
    }

    private String getCnOrEnBtnText() {
        return this.syt.oq.wqw() != 4 ? "View" : "Install";
    }

    private void rhi() {
        Context context = getContext();
        setPadding(bss.oq(context, 16.0f), bss.oq(context, 16.0f), bss.oq(context, 16.0f), bss.oq(context, 24.0f));
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        csiVar.setOrientation(0);
        csiVar.setGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = bss.oq(context, 12.0f);
        addView(csiVar, layoutParams);
        sns snsVar = new sns(context);
        this.fou = snsVar;
        snsVar.setBackgroundColor(0);
        this.fou.setId(com.bytedance.sdk.openadsdk.utils.mxq.fou);
        csiVar.addView(this.fou, new LinearLayout.LayoutParams(bss.oq(context, 48.0f), bss.oq(context, 48.0f)));
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar2 = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        csiVar2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.leftMargin = bss.oq(context, 12.0f);
        csiVar.addView(csiVar2, layoutParams2);
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        this.csi = sytVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        sytVar.setEllipsize(truncateAt);
        this.csi.setGravity(16);
        this.csi.setSingleLine(true);
        this.csi.setTextSize(2, 17.0f);
        this.csi.setId(com.bytedance.sdk.openadsdk.utils.mxq.csi);
        this.csi.setTextColor(-16777216);
        csiVar2.addView(this.csi, new LinearLayout.LayoutParams(-1, -2));
        mxq mxqVar = new mxq(context);
        this.kq = mxqVar;
        mxqVar.setId(com.bytedance.sdk.openadsdk.utils.mxq.rjo);
        csiVar2.addView(this.kq, new LinearLayout.LayoutParams(-2, bss.oq(context, 14.0f)));
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar2 = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        this.oq = sytVar2;
        sytVar2.setGravity(17);
        this.oq.setEllipsize(truncateAt);
        this.oq.setSingleLine(true);
        this.oq.setTextColor(-1);
        this.oq.setTextSize(2, 16.0f);
        this.oq.setId(520093705);
        this.oq.setBackground(kq(context));
        this.oq.setText(this.syt.oq.jqv());
        addView(this.oq, new LinearLayout.LayoutParams(-1, bss.oq(context, 36.0f)));
    }

    public void bob() {
        Context context = getContext();
        int iOq = bss.oq(context, 12.0f);
        setPadding(iOq, iOq, iOq, iOq);
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        csiVar.setOrientation(0);
        csiVar.setGravity(16);
        addView(csiVar, layoutParams);
        sns snsVar = new sns(context);
        this.fou = snsVar;
        snsVar.setBackgroundColor(0);
        this.fou.setId(com.bytedance.sdk.openadsdk.utils.mxq.fou);
        csiVar.addView(this.fou, new LinearLayout.LayoutParams(bss.oq(context, 54.0f), bss.oq(context, 54.0f)));
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar2 = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        csiVar2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.leftMargin = bss.oq(context, 12.0f);
        csiVar.addView(csiVar2, layoutParams2);
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        this.csi = sytVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        sytVar.setEllipsize(truncateAt);
        this.csi.setGravity(16);
        this.csi.setSingleLine(true);
        this.csi.setTextSize(2, 17.0f);
        this.csi.setId(com.bytedance.sdk.openadsdk.utils.mxq.csi);
        this.csi.setTextColor(-16777216);
        csiVar2.addView(this.csi, new LinearLayout.LayoutParams(-1, -2));
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar2 = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        this.rhi = sytVar2;
        sytVar2.setTextColor(-16777216);
        this.rhi.setTextSize(2, 13.0f);
        this.rhi.setMaxLines(2);
        this.rhi.setAlpha(0.8f);
        this.rhi.setEllipsize(truncateAt);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = bss.oq(context, 4.0f);
        csiVar2.addView(this.rhi, layoutParams3);
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar3 = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = bss.oq(context, 12.0f);
        csiVar3.setOrientation(0);
        addView(csiVar3, layoutParams4);
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar3 = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        this.bob = sytVar3;
        sytVar3.setGravity(17);
        this.bob.setEllipsize(truncateAt);
        this.bob.setSingleLine(true);
        this.bob.setTextColor(-16777216);
        this.bob.setTextSize(2, 16.0f);
        this.bob.setBackground(oq(context));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, bss.oq(context, 36.0f), 1.0f);
        layoutParams5.rightMargin = bss.oq(context, 3.0f);
        csiVar3.addView(this.bob, layoutParams5);
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar4 = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        this.oq = sytVar4;
        sytVar4.setGravity(17);
        this.oq.setEllipsize(truncateAt);
        this.oq.setSingleLine(true);
        this.oq.setTextColor(-1);
        this.oq.setTextSize(2, 16.0f);
        this.oq.setId(520093705);
        this.oq.setBackground(bob(context));
        this.oq.setText(this.syt.oq.jqv());
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, bss.oq(context, 36.0f), 1.0f);
        layoutParams6.leftMargin = bss.oq(context, 3.0f);
        csiVar3.addView(this.oq, layoutParams6);
    }

    public String getButtonTextForNewStyleBar() {
        boolean zEquals;
        String strJqv;
        String strBob = wol.bob(this.syt.bss);
        if (strBob == null) {
            strBob = "";
        }
        try {
            zEquals = strBob.equals(Locale.ENGLISH.getLanguage());
        } catch (Throwable unused) {
            zEquals = false;
        }
        if (TextUtils.isEmpty(this.syt.oq.jqv())) {
            strJqv = this.syt.oq.wqw() != 4 ? "View" : "Install";
        } else {
            strJqv = this.syt.oq.jqv();
            if (strJqv == null || !wol.rhi(strJqv) || strJqv.length() <= 2) {
                if (strJqv != null && !wol.rhi(strJqv) && strJqv.length() > 7 && zEquals) {
                    strJqv = getCnOrEnBtnText();
                }
            } else if (zEquals) {
                strJqv = getCnOrEnBtnText();
            }
        }
        if (zEquals && !wol.rhi(strJqv)) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.oq.getLayoutParams();
            layoutParams.bottomMargin = bss.oq(this.syt.bss, 4.0f);
            this.oq.setLayoutParams(layoutParams);
        }
        return strJqv;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i != 0 || this.rjo) {
            return;
        }
        fou();
    }

    private String kq(uml umlVar) {
        if (TextUtils.isEmpty(umlVar.gg())) {
            return !TextUtils.isEmpty(umlVar.be()) ? umlVar.be() : "";
        }
        return umlVar.gg();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void oq() {
        com.bytedance.sdk.openadsdk.core.bob.csi csiVarCsi = this.syt.ebt.csi();
        final com.bytedance.sdk.openadsdk.core.bob.oq oqVarFou = this.syt.ebt.fou();
        final uml umlVar = this.syt.oq;
        if (umlVar.evn() == null) {
            return;
        }
        if (umlVar.vd() != 5 && this.oq != null) {
            if (umlVar.evn().csi) {
                this.oq.setOnClickListener(csiVarCsi);
                this.oq.setOnTouchListener(csiVarCsi);
            } else {
                this.oq.setOnClickListener(oqVarFou);
            }
        }
        if (umlVar.vd() == 1) {
            if (!umlVar.evn().kq) {
                bss.kq((View) this, (View.OnClickListener) oqVarFou, "TTBaseVideoActivity#mRlDownloadBar");
                this.csi.setOnClickListener(oqVarFou);
                this.kq.setOnClickListener(oqVarFou);
                this.fou.setOnClickListener(oqVarFou);
                return;
            }
            bss.kq((View) this, (View.OnClickListener) csiVarCsi, "TTBaseVideoActivity#mRlDownloadBar");
            bss.kq((View) this, (View.OnTouchListener) csiVarCsi, "TTBaseVideoActivity#mRlDownloadBar");
            this.csi.setOnClickListener(csiVarCsi);
            this.csi.setOnTouchListener(csiVarCsi);
            this.kq.setOnClickListener(csiVarCsi);
            this.kq.setOnTouchListener(csiVarCsi);
            this.fou.setOnClickListener(csiVarCsi);
            this.fou.setOnTouchListener(csiVarCsi);
            return;
        }
        if (umlVar.vd() != 5) {
            if (!umlVar.evn().bob) {
                bss.kq((View) this, (View.OnClickListener) oqVarFou, "TTBaseVideoActivity#mRlDownloadBar");
                return;
            } else {
                bss.kq((View) this, (View.OnClickListener) csiVarCsi, "TTBaseVideoActivity#mRlDownloadBar");
                bss.kq((View) this, (View.OnTouchListener) csiVarCsi, "TTBaseVideoActivity#mRlDownloadBar");
                return;
            }
        }
        String str = "VAST_ICON";
        if (!umlVar.evn().csi) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.fou.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    View.OnClickListener onClickListener2 = oqVarFou;
                    if (onClickListener2 != null) {
                        onClickListener2.onClick(view);
                    }
                    if (view == null || !"VAST_ICON".equals(view.getTag(570425345))) {
                        if (umlVar.hw() != null) {
                            umlVar.hw().kq().rjo(fou.this.syt.mq.vvw());
                        }
                    } else {
                        if (umlVar.hw() == null || umlVar.hw().oq() == null) {
                            return;
                        }
                        umlVar.hw().oq().kq(fou.this.syt.mq.vvw());
                    }
                }
            };
            TextView textView = this.oq;
            if (textView != null) {
                textView.setOnClickListener(onClickListener);
            }
            TextView textView2 = this.csi;
            if (textView2 != null && !TextUtils.isEmpty(textView2.getText())) {
                this.csi.setOnClickListener(onClickListener);
            }
            sns snsVar = this.fou;
            if (snsVar != null) {
                snsVar.setTag(570425345, "VAST_ICON");
                this.fou.setOnClickListener(oqVarFou);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.core.bob.rjo rjoVar = new com.bytedance.sdk.openadsdk.core.bob.rjo("VAST_ACTION_BUTTON", umlVar.hw(), csiVarCsi) { // from class: com.bytedance.sdk.openadsdk.component.reward.view.fou.3
        };
        com.bytedance.sdk.openadsdk.core.bob.rjo rjoVar2 = new com.bytedance.sdk.openadsdk.core.bob.rjo(str, umlVar.hw(), csiVarCsi) { // from class: com.bytedance.sdk.openadsdk.component.reward.view.fou.4
        };
        TextView textView3 = this.oq;
        if (textView3 != null) {
            textView3.setOnClickListener(rjoVar);
            this.oq.setOnTouchListener(rjoVar);
        }
        sns snsVar2 = this.fou;
        if (snsVar2 != null) {
            snsVar2.setOnClickListener(rjoVar2);
            this.fou.setOnTouchListener(rjoVar2);
        }
        TextView textView4 = this.csi;
        if (textView4 == null || TextUtils.isEmpty(textView4.getText())) {
            return;
        }
        this.csi.setOnClickListener(rjoVar);
        this.csi.setOnTouchListener(rjoVar);
    }

    public void kq() {
        Keyframe keyframeOfFloat = Keyframe.ofFloat(0.0f, 0.0f);
        Keyframe keyframeOfFloat2 = Keyframe.ofFloat(0.65f, 1.0f);
        Keyframe keyframeOfFloat3 = Keyframe.ofFloat(0.765f, 0.9f);
        Keyframe keyframeOfFloat4 = Keyframe.ofFloat(0.88f, 1.0f);
        Keyframe keyframeOfFloat5 = Keyframe.ofFloat(0.95f, 0.95f);
        Keyframe keyframeOfFloat6 = Keyframe.ofFloat(1.0f, 1.0f);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofKeyframe("scaleX", keyframeOfFloat, keyframeOfFloat2, keyframeOfFloat3, keyframeOfFloat4, keyframeOfFloat5, keyframeOfFloat6), PropertyValuesHolder.ofKeyframe("scaleY", keyframeOfFloat, keyframeOfFloat2, keyframeOfFloat3, keyframeOfFloat4, keyframeOfFloat5, keyframeOfFloat6));
        objectAnimatorOfPropertyValuesHolder.setDuration(1000L);
        objectAnimatorOfPropertyValuesHolder.start();
    }

    public void kq(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        this.syt = kqVar;
        if (kqVar.oq.vd() == 1) {
            fou();
        }
    }

    private static Drawable kq(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#1A73E8"));
        gradientDrawable.setCornerRadius(bss.oq(context, 18.0f));
        return gradientDrawable;
    }

    private static Drawable oq(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#000000"));
        gradientDrawable.setAlpha(30);
        gradientDrawable.setCornerRadius(bss.oq(context, 8.0f));
        return gradientDrawable;
    }

    private static Drawable bob(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#FE2C55"));
        gradientDrawable.setCornerRadius(bss.oq(context, 8.0f));
        return gradientDrawable;
    }
}
