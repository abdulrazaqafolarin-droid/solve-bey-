package com.bytedance.sdk.openadsdk.common;

import android.R;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.utils.bss;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class mq {
    fax csi;
    private ImageView dgq;
    private View fax;
    private boolean gm;
    private TextView jhe;
    sns kq;
    private final com.bytedance.sdk.component.dgq.rhi mxq;
    private com.bytedance.sdk.openadsdk.core.rhi.csi nb;
    private com.bytedance.sdk.openadsdk.core.rhi.rhi nn;
    private boolean nze;
    TTAdDislikeToast oq;
    private final RelativeLayout rhi;
    private final uml rjo;
    private com.bytedance.sdk.openadsdk.core.widget.kq.rhi.kq sns;
    private final Context syt;
    private ImageView ubx;
    private TextView uml;
    private ImageView vvw;
    private final String wcx;
    private ImageView wki;
    final AtomicBoolean bob = new AtomicBoolean(false);
    final AtomicBoolean fou = new AtomicBoolean(false);
    private boolean mq = false;
    private final int suf = bss.oq(com.bytedance.sdk.openadsdk.core.sns.kq(), 44.0f);

    public mq(Context context, RelativeLayout relativeLayout, uml umlVar, com.bytedance.sdk.component.dgq.rhi rhiVar, String str, boolean z2) {
        this.syt = context;
        this.rhi = relativeLayout;
        this.rjo = umlVar;
        this.mxq = rhiVar;
        this.wcx = str;
        this.gm = z2;
        this.csi = new fax(context, this.gm);
        rjo();
        syt();
    }

    private void dgq() {
        try {
            if (this.kq == null) {
                sns snsVar = new sns(this.syt, this.rjo);
                this.kq = snsVar;
                snsVar.setDislikeSource("landing_page");
                this.kq.setCallback(new sns.kq() { // from class: com.bytedance.sdk.openadsdk.common.mq.2
                    @Override // com.bytedance.sdk.openadsdk.common.sns.kq
                    public void kq(View view) {
                        mq.this.bob.set(true);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.sns.kq
                    public void oq(View view) {
                        mq.this.bob.set(false);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.sns.kq
                    public void kq(FilterWord filterWord) {
                        if (mq.this.fou.get() || filterWord == null || filterWord.hasSecondOptions()) {
                            return;
                        }
                        mq.this.fou.set(true);
                    }
                });
            }
            FrameLayout frameLayout = (FrameLayout) this.rhi.getRootView().findViewById(R.id.content);
            frameLayout.addView(this.kq);
            if (this.oq == null) {
                TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this.syt);
                this.oq = tTAdDislikeToast;
                frameLayout.addView(tTAdDislikeToast);
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("initDislike error", "TTTitleNewStyleManager", th);
        }
    }

    private void nn() {
        this.oq.show(TTAdDislikeToast.getDislikeTip());
    }

    @SuppressLint({"SetTextI18n"})
    private void rjo() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.rhi.getLayoutParams();
        layoutParams.height = this.suf;
        this.rhi.setLayoutParams(layoutParams);
        int iOq = bss.oq(this.syt, 8.0f);
        this.rhi.setPadding(iOq, 0, iOq, 0);
        this.dgq = (ImageView) this.rhi.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.wj);
        this.ubx = (ImageView) this.rhi.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.noa);
        this.vvw = (ImageView) this.rhi.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.rao);
        this.wki = (ImageView) this.rhi.findViewById(520093740);
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar = (com.bytedance.sdk.openadsdk.core.rhi.csi) this.rhi.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.hn);
        this.nb = csiVar;
        this.jhe = (TextView) csiVar.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.kq);
        this.uml = (TextView) this.nb.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.oq);
        if (ubx()) {
            this.jhe.setTextDirection(4);
            this.uml.setTextDirection(4);
            this.jhe.setGravity(8388629);
            this.uml.setGravity(8388629);
            this.ubx.setImageResource(com.bytedance.sdk.component.utils.uml.fou(this.syt, "tt_titlebar_forward"));
            this.vvw.setImageResource(com.bytedance.sdk.component.utils.uml.fou(this.syt, "tt_titlebar_backward"));
        }
        this.nn = (com.bytedance.sdk.openadsdk.core.rhi.rhi) this.rhi.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.hlh);
        this.vvw.setVisibility(0);
        this.ubx.setVisibility(0);
        this.dgq.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.mq.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (mq.this.mxq != null) {
                    mq.this.mxq.rjo();
                    mq.this.mxq.removeAllViews();
                    ViewGroup viewGroup = (ViewGroup) mq.this.mxq.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(mq.this.mxq);
                    }
                    mq.this.mxq.mxq();
                }
                if (mq.this.syt instanceof Activity) {
                    ((Activity) mq.this.syt).finish();
                }
            }
        });
        this.ubx.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.mq.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (mq.this.mxq == null || !mq.this.mxq.dgq()) {
                    return;
                }
                if (mq.this.sns != null) {
                    mq.this.sns.kq();
                }
                mq.this.mxq.nn();
            }
        });
        this.vvw.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.mq.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (mq.this.mxq == null || !mq.this.mxq.ubx()) {
                    return;
                }
                mq.this.mxq.vvw();
            }
        });
        this.wki.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.mq.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                mq mqVar = mq.this;
                mqVar.kq(mqVar.csi, view);
            }
        });
        kq(true);
        this.ubx.setClickable(false);
        this.vvw.setClickable(false);
        ImageView imageView = this.ubx;
        int color = Color.parseColor("#A8FFFFFF");
        PorterDuff.Mode mode = PorterDuff.Mode.ADD;
        imageView.setColorFilter(color, mode);
        this.vvw.setColorFilter(Color.parseColor("#A8FFFFFF"), mode);
        this.fax = this.rhi;
    }

    private void syt() {
        View view = this.fax;
        if (view == null) {
            return;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.kq(view2);
            }
        });
    }

    private boolean ubx() {
        return this.syt.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    public ImageView bob() {
        return this.dgq;
    }

    public TextView csi() {
        return this.uml;
    }

    public TextView fou() {
        return this.jhe;
    }

    public void rhi() {
        if (this.fou.get()) {
            nn();
            return;
        }
        if (this.kq == null) {
            dgq();
        }
        sns snsVar = this.kq;
        if (snsVar != null) {
            snsVar.kq();
        }
    }

    private boolean fou(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (char c : str.toCharArray()) {
            if (Character.getDirectionality(c) == 1 || Character.getDirectionality(c) == 2) {
                return true;
            }
        }
        return false;
    }

    public String bob(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            String host = Uri.parse(str).getHost();
            if (!TextUtils.isEmpty(host)) {
                return host.startsWith("www.") ? host.substring(4) : host;
            }
        } catch (Exception unused) {
        }
        return "";
    }

    public void oq() {
        try {
            final RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.rhi.getLayoutParams();
            if (this.nze) {
                return;
            }
            int i = layoutParams.height;
            int i2 = this.suf;
            if (i == i2) {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i2, i2 / 2);
                valueAnimatorOfInt.setDuration(300L);
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.common.mq.9
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        layoutParams.height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        mq.this.rhi.setLayoutParams(layoutParams);
                        mq.this.rhi.requestLayout();
                    }
                });
                valueAnimatorOfInt.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.openadsdk.common.mq.10
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        mq.this.nze = false;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        mq.this.nze = true;
                        mq.this.kq(8);
                        mq.this.kq(false);
                        mq.this.mq = true;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                    }
                });
                valueAnimatorOfInt.start();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kq(View view) {
        if (this.mq) {
            kq();
            this.mq = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(final fax faxVar, View view) {
        faxVar.setOnMenuItemClickListener(new fax.kq() { // from class: com.bytedance.sdk.openadsdk.common.mq.6
            @Override // com.bytedance.sdk.openadsdk.common.fax.kq
            public void bob() {
                if (mq.this.mxq != null) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    String url = mq.this.mxq.getWebView().getUrl();
                    if (!TextUtils.isEmpty(url)) {
                        intent.setData(Uri.parse(url));
                        com.bytedance.sdk.component.utils.oq.kq(mq.this.syt, intent, null);
                    }
                    faxVar.kq();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.common.fax.kq
            public void fou() {
                if (!mq.this.gm) {
                    mq.this.rhi();
                }
                faxVar.kq();
            }

            @Override // com.bytedance.sdk.openadsdk.common.fax.kq
            public void kq() {
                if (mq.this.mxq != null) {
                    mq.this.mxq.syt();
                    if (mq.this.nn != null) {
                        mq.this.nn.setVisibility(0);
                        mq.this.nn.setProgress(0);
                    }
                    faxVar.kq();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.common.fax.kq
            public void oq() {
                ClipboardManager clipboardManager;
                if (mq.this.mxq != null) {
                    String url = mq.this.mxq.getWebView().getUrl();
                    if (!TextUtils.isEmpty(url) && (clipboardManager = (ClipboardManager) mq.this.syt.getSystemService("clipboard")) != null) {
                        clipboardManager.setPrimaryClip(ClipData.newPlainText("URL", url));
                    }
                }
                faxVar.kq();
            }
        });
        faxVar.kq(view);
    }

    @SuppressLint({"SetTextI18n"})
    public void kq(boolean z2) {
        if (this.jhe == null || this.uml == null) {
            return;
        }
        String string = fou().getText().toString();
        String strReplaceAll = TextUtils.isEmpty(string) ? " " : string.replaceAll("[\n\r]+", " ");
        String string2 = csi().getText().toString();
        this.jhe.setText(strReplaceAll);
        this.uml.setText(string2);
        if (z2) {
            this.jhe.setVisibility(0);
            com.bytedance.sdk.openadsdk.core.rhi.csi csiVar = this.nb;
            if (csiVar != null) {
                ViewGroup.LayoutParams layoutParams = csiVar.getLayoutParams();
                layoutParams.width = -2;
                this.nb.setLayoutParams(layoutParams);
            }
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.rhi.getLayoutParams();
            layoutParams2.height = this.suf;
            this.rhi.setLayoutParams(layoutParams2);
            return;
        }
        this.jhe.setVisibility(8);
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar2 = this.nb;
        if (csiVar2 != null) {
            ViewGroup.LayoutParams layoutParams3 = csiVar2.getLayoutParams();
            layoutParams3.width = -1;
            this.nb.setLayoutParams(layoutParams3);
        }
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.rhi.getLayoutParams();
        layoutParams4.height = this.suf / 2;
        this.rhi.setLayoutParams(layoutParams4);
    }

    public void oq(String str) {
        String strBob = bob(str);
        TextView textView = this.uml;
        if (!TextUtils.isEmpty(strBob)) {
            str = strBob;
        }
        textView.setText(str);
    }

    public void kq() {
        try {
            final RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.rhi.getLayoutParams();
            if (this.nze) {
                return;
            }
            int i = layoutParams.height;
            int i2 = this.suf;
            if (i == i2 / 2) {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i2 / 2, i2);
                valueAnimatorOfInt.setDuration(300L);
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.common.mq.7
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                        layoutParams.height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        mq.this.rhi.setLayoutParams(layoutParams);
                        mq.this.rhi.requestLayout();
                    }
                });
                valueAnimatorOfInt.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.openadsdk.common.mq.8
                    @Override // android.animation.Animator.AnimatorListener
                    @SuppressLint({"SetTextI18n"})
                    public void onAnimationEnd(@NonNull Animator animator) {
                        mq.this.nze = false;
                        mq.this.kq(0);
                        mq.this.kq(true);
                        mq.this.mq = false;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(@NonNull Animator animator) {
                        mq.this.nze = true;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(@NonNull Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(@NonNull Animator animator) {
                    }
                });
                valueAnimatorOfInt.start();
            }
        } catch (Throwable unused) {
        }
    }

    public void kq(String str) {
        this.jhe.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(int i) {
        ImageView imageView = this.dgq;
        if (imageView != null) {
            imageView.setVisibility(i);
        }
        ImageView imageView2 = this.ubx;
        if (imageView2 != null) {
            imageView2.setVisibility(i);
        }
        ImageView imageView3 = this.vvw;
        if (imageView3 != null) {
            imageView3.setVisibility(i);
        }
        ImageView imageView4 = this.wki;
        if (imageView4 != null) {
            imageView4.setVisibility(i);
        }
    }

    public void kq(WebView webView, com.bytedance.sdk.openadsdk.core.widget.kq.rhi.kq kqVar) {
        this.sns = kqVar;
        try {
            if (this.ubx != null) {
                if (webView.canGoBack()) {
                    this.ubx.setClickable(true);
                    this.ubx.clearColorFilter();
                } else {
                    this.ubx.setClickable(false);
                    this.ubx.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);
                }
            }
            if (this.vvw != null) {
                if (webView.canGoForward()) {
                    this.vvw.setClickable(true);
                    this.vvw.clearColorFilter();
                } else {
                    this.vvw.setClickable(false);
                    this.vvw.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);
                }
            }
        } catch (Throwable unused) {
        }
    }
}
