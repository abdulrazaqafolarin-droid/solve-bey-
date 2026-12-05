package com.bytedance.sdk.openadsdk.common;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.uml;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.wol;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class gm extends Dialog {
    private static final String[] oq = {"SDK version", "App", "App version", "OS", "Device", "Creative info"};
    private String bob;
    private Button csi;
    private TextView fou;
    private final Handler kq;
    private ImageView rhi;

    public gm(@NonNull Context context) {
        super(context, uml.rhi(context, "tt_privacy_dialog_theme_ad_report"));
        this.kq = new Handler(Looper.getMainLooper());
        this.bob = "";
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(kq(getContext()), new ViewGroup.LayoutParams(bss.bob(getContext()), (int) (((double) bss.csi(getContext())) * 0.9d)));
        oq();
        if (getWindow() != null) {
            getWindow().setGravity(80);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        try {
            super.show();
            this.kq.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.gm.3
                @Override // java.lang.Runnable
                public void run() {
                    gm.this.fou.setText(gm.this.bob);
                }
            }, 1000L);
        } catch (Exception e) {
            ApmHelper.reportCustomError("showPrivacyAdReportDialogError", "showPrivacyAdReportDialogError", e);
        }
    }

    private void oq() {
        final String strRhi = wol.rhi();
        final String strSyt = wol.syt();
        final String str = "Android " + Build.VERSION.RELEASE;
        final String str2 = Build.BRAND + " " + Build.MODEL;
        this.csi.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.gm.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ClipboardManager clipboardManager = (ClipboardManager) gm.this.getContext().getSystemService("clipboard");
                if (clipboardManager != null) {
                    StringBuilder sb = new StringBuilder();
                    String[] strArr = {BuildConfig.VERSION_NAME, strRhi, strSyt, str, str2, gm.this.bob};
                    for (int i = 0; i < gm.oq.length; i++) {
                        sb.append(gm.oq[i]);
                        sb.append(": ");
                        sb.append(strArr[i]);
                        sb.append("\n");
                    }
                    try {
                        clipboardManager.setPrimaryClip(ClipData.newPlainText("pangle sdk build info", sb));
                    } catch (Throwable unused) {
                    }
                }
            }
        });
        this.rhi.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.gm.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                gm.this.fou.setText("loading ...");
                gm.this.cancel();
            }
        });
    }

    public void kq(String str, com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        JSONObject jSONObjectUv;
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObjectUv = new JSONObject(str);
            } else {
                jSONObjectUv = umlVar.uv();
            }
            this.bob = com.bytedance.sdk.component.utils.kq.kq(jSONObjectUv).toString();
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.fax.bob("TTPrivacyAdReportDialog", e.getMessage());
        }
    }

    private View kq(Context context) {
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        csiVar.setBackground(com.bytedance.sdk.openadsdk.utils.ubx.kq(context, "tt_ad_report_info_bg"));
        csiVar.setOrientation(1);
        csiVar.setLayoutParams(layoutParams);
        com.bytedance.sdk.openadsdk.core.rhi.rjo rjoVar = new com.bytedance.sdk.openadsdk.core.rhi.rjo(context);
        rjoVar.setLayoutParams(new ViewGroup.LayoutParams(-1, kq(44.0f)));
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(kq(191.0f), kq(24.0f));
        layoutParams2.addRule(13);
        sytVar.setGravity(17);
        sytVar.setText("Ad Report");
        sytVar.setTextColor(Color.parseColor("#161823"));
        sytVar.setTextSize(1, 17.0f);
        sytVar.setLayoutParams(layoutParams2);
        this.rhi = new com.bytedance.sdk.openadsdk.core.rhi.fou(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(kq(40.0f), kq(44.0f));
        layoutParams3.addRule(11);
        layoutParams3.addRule(15);
        layoutParams3.rightMargin = kq(8.0f);
        this.rhi.setPadding(kq(12.0f), kq(14.0f), kq(12.0f), kq(14.0f));
        this.rhi.setImageResource(uml.fou(context, "tt_ad_xmark"));
        this.rhi.setLayoutParams(layoutParams3);
        View view = new View(context);
        ViewGroup.LayoutParams layoutParams4 = new ViewGroup.LayoutParams(-1, kq(0.5f));
        view.setBackgroundColor(Color.parseColor("#1F161823"));
        view.setLayoutParams(layoutParams4);
        ScrollView scrollView = new ScrollView(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams5.leftMargin = kq(16.0f);
        layoutParams5.rightMargin = kq(16.0f);
        layoutParams5.weight = 1.0f;
        layoutParams5.setMarginStart(kq(16.0f));
        layoutParams5.setMarginEnd(kq(16.0f));
        scrollView.setLayoutParams(layoutParams5);
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar2 = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        ViewGroup.LayoutParams layoutParams6 = new ViewGroup.LayoutParams(-1, -1);
        csiVar2.setOrientation(1);
        csiVar2.setLayoutParams(layoutParams6);
        String strRhi = wol.rhi();
        String strSyt = wol.syt();
        String str = "Android " + Build.VERSION.RELEASE;
        String str2 = Build.BRAND + " " + Build.MODEL;
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVarKq = kq(context, "SDK version", BuildConfig.VERSION_NAME);
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVarKq2 = kq(context, "App", strRhi);
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVarKq3 = kq(context, "App version", strSyt);
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVarKq4 = kq(context, "OS", str);
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVarKq5 = kq(context, "Device", str2);
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVarKq6 = kq(context, "Creative info", "loading ...");
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar3 = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, kq(76.0f));
        csiVar3.setBackgroundColor(-1);
        csiVar3.setLayoutParams(layoutParams7);
        this.csi = new Button(context);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, -1);
        int iKq = kq(16.0f);
        layoutParams8.setMargins(iKq, iKq, iKq, iKq);
        this.csi.setBackground(com.bytedance.sdk.openadsdk.utils.ubx.kq(context, "tt_ad_report_info_button_bg"));
        this.csi.setText("copy all");
        this.csi.setTextColor(Color.parseColor("#333333"));
        this.csi.setTextSize(14.0f);
        this.csi.setLayoutParams(layoutParams8);
        csiVar.addView(rjoVar);
        rjoVar.addView(sytVar);
        rjoVar.addView(this.rhi);
        csiVar.addView(view);
        csiVar.addView(scrollView);
        scrollView.addView(csiVar2);
        csiVar2.addView(csiVarKq);
        csiVar2.addView(csiVarKq2);
        csiVar2.addView(csiVarKq3);
        csiVar2.addView(csiVarKq4);
        csiVar2.addView(csiVarKq5);
        csiVar2.addView(csiVarKq6);
        csiVar.addView(csiVar3);
        csiVar3.addView(this.csi);
        return csiVar;
    }

    private com.bytedance.sdk.openadsdk.core.rhi.csi kq(Context context, String str, String str2) {
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, str.equals("Creative info") ? -2 : kq(74.0f));
        csiVar.setOrientation(1);
        csiVar.setPadding(0, kq(16.0f), 0, kq(16.0f));
        csiVar.setLayoutParams(layoutParams);
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.bottomMargin = kq(7.0f);
        sytVar.setIncludeFontPadding(false);
        sytVar.setText(str);
        sytVar.setTextColor(Color.parseColor("#333333"));
        sytVar.setTextSize(16.0f);
        sytVar.setTypeface(Typeface.defaultFromStyle(1));
        sytVar.setLayoutParams(layoutParams2);
        csiVar.addView(sytVar);
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar2 = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        if (str.equals("Creative info")) {
            this.fou = sytVar2;
        }
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        sytVar2.setIncludeFontPadding(false);
        sytVar2.setTextColor(Color.parseColor("#666666"));
        sytVar2.setText(str2);
        sytVar2.setTextSize(14.0f);
        sytVar2.setLayoutParams(layoutParams3);
        csiVar.addView(sytVar2);
        return csiVar;
    }

    private int kq(float f) {
        return bss.oq(getContext(), f);
    }
}
