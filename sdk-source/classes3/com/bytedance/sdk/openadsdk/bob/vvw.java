package com.bytedance.sdk.openadsdk.bob;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.uml;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.utils.bss;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class vvw extends Dialog {
    private com.bytedance.sdk.openadsdk.core.rhi.oq bob;
    private com.bytedance.sdk.openadsdk.core.rhi.syt csi;
    private com.bytedance.sdk.openadsdk.core.rhi.syt fou;
    private com.bytedance.sdk.openadsdk.core.rhi.csi kq;
    private kq oq;
    private com.bytedance.sdk.openadsdk.core.rhi.fou rhi;
    private final nn rjo;

    public interface kq {
        void bob();

        void kq();

        void kq(int i, FilterWord filterWord, String str);

        void oq();
    }

    public vvw(@NonNull Context context, nn nnVar) {
        super(context, uml.rhi(context, "tt_quick_option_dialog"));
        setCanceledOnTouchOutside(false);
        this.rjo = nnVar;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        oq();
        super.dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVarKq = kq(sns.kq());
        this.kq = csiVarKq;
        setContentView(csiVarKq);
        kq(this.kq);
        bob();
        kq();
        fou();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        kq kqVar = this.oq;
        if (kqVar != null) {
            kqVar.kq();
        }
    }

    private void bob() {
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        Window window = getWindow();
        if (window != null) {
            if (window.getDecorView() != null) {
                window.getDecorView().setPadding(0, 0, 0, 0);
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            window.setGravity(80);
        }
    }

    private void fou() {
        setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.bytedance.sdk.openadsdk.bob.vvw.5
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                if (vvw.this.oq != null) {
                    vvw.this.oq.bob();
                }
            }
        });
    }

    private void kq(View view) {
        kq((EditText) this.bob);
        nn nnVar = this.rjo;
        if (nnVar != null) {
            String strRjo = nnVar.rjo();
            if (!TextUtils.isEmpty(strRjo)) {
                this.bob.setText(strRjo);
                this.fou.setText(String.format(Locale.getDefault(), "%d%s", Integer.valueOf(strRjo.length()), "/200"));
            }
            this.csi.setEnabled(!TextUtils.isEmpty(strRjo));
        }
        this.csi.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.bob.vvw.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                String string = vvw.this.bob.getText().toString();
                if (vvw.this.oq != null) {
                    vvw.this.oq.kq(4, nn.kq, string);
                }
                vvw.this.dismiss();
            }
        });
        this.rhi.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.bob.vvw.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (vvw.this.oq != null) {
                    vvw.this.oq.oq();
                }
                vvw.this.dismiss();
            }
        });
        this.bob.addTextChangedListener(new TextWatcher() { // from class: com.bytedance.sdk.openadsdk.bob.vvw.3
            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                com.bytedance.sdk.openadsdk.core.rhi.syt sytVar;
                int iRound = Math.round(charSequence.length());
                vvw.this.fou.setText(iRound + "/200");
                boolean z2 = true;
                if (iRound <= 0) {
                    sytVar = vvw.this.csi;
                    if (vvw.this.rjo == null || TextUtils.isEmpty(vvw.this.rjo.rjo())) {
                        z2 = false;
                    }
                } else if (vvw.this.csi.isEnabled()) {
                    return;
                } else {
                    sytVar = vvw.this.csi;
                }
                sytVar.setEnabled(z2);
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }
        });
    }

    public void oq() {
        InputMethodManager inputMethodManager;
        com.bytedance.sdk.openadsdk.core.rhi.oq oqVar = this.bob;
        if (oqVar == null || (inputMethodManager = (InputMethodManager) oqVar.getContext().getSystemService("input_method")) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(this.kq.getWindowToken(), 0);
    }

    public static void kq(EditText editText) {
        editText.setFilters(new InputFilter[]{new InputFilter() { // from class: com.bytedance.sdk.openadsdk.bob.vvw.4
            @Override // android.text.InputFilter
            public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                while (i < i2) {
                    int type = Character.getType(charSequence.charAt(i));
                    if (type == 19 || type == 28) {
                        return "";
                    }
                    i++;
                }
                return null;
            }
        }, new InputFilter.LengthFilter(200)});
    }

    public void kq(kq kqVar) {
        this.oq = kqVar;
    }

    public void kq() {
        com.bytedance.sdk.openadsdk.core.rhi.oq oqVar = this.bob;
        if (oqVar == null) {
            return;
        }
        oqVar.requestFocus();
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(5);
        }
    }

    public void kq(String str, com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        nn nnVar = this.rjo;
        if (nnVar != null) {
            nnVar.kq(str, umlVar);
        }
    }

    private com.bytedance.sdk.openadsdk.core.rhi.csi kq(Context context) {
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        csiVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        csiVar.setOrientation(1);
        csiVar.setBackground(com.bytedance.sdk.openadsdk.utils.ubx.kq(context, "tt_dislike_dialog_bg"));
        com.bytedance.sdk.openadsdk.core.rhi.rjo rjoVar = new com.bytedance.sdk.openadsdk.core.rhi.rjo(context);
        rjoVar.setLayoutParams(new LinearLayout.LayoutParams(-1, bss.oq(context, 48.0f)));
        this.rhi = new com.bytedance.sdk.openadsdk.core.rhi.fou(context);
        int iOq = bss.oq(context, 24.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iOq, iOq);
        layoutParams.addRule(16);
        layoutParams.addRule(11);
        int iOq2 = bss.oq(context, 10.0f);
        layoutParams.topMargin = iOq2;
        layoutParams.rightMargin = iOq2;
        this.rhi.setLayoutParams(layoutParams);
        this.rhi.setClickable(true);
        this.rhi.setFocusable(true);
        this.rhi.setImageDrawable(com.bytedance.sdk.openadsdk.utils.ubx.kq(context, "tt_titlebar_close_seletor"));
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(16);
        layoutParams2.topMargin = bss.oq(context, 12.0f);
        sytVar.setLayoutParams(layoutParams2);
        sytVar.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        sytVar.setGravity(17);
        sytVar.setSingleLine(true);
        sytVar.setText(uml.kq(context, "tt_other_reason"));
        sytVar.setTextColor(Color.parseColor("#161823"));
        sytVar.setTextSize(15.0f);
        sytVar.setTypeface(Typeface.defaultFromStyle(0));
        View view = new View(context);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, bss.oq(context, 0.5f)));
        view.setBackgroundColor(Color.argb(51, 22, 24, 35));
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar2 = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        csiVar2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        csiVar2.setOrientation(1);
        com.bytedance.sdk.openadsdk.core.rhi.oq oqVar = new com.bytedance.sdk.openadsdk.core.rhi.oq(context);
        this.bob = oqVar;
        oqVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(200), new InputFilter.AllCaps()});
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.leftMargin = bss.oq(context, 16.0f);
        layoutParams3.rightMargin = bss.oq(context, 16.0f);
        layoutParams3.topMargin = bss.oq(context, 11.5f);
        this.bob.setLayoutParams(layoutParams3);
        this.bob.setLines(4);
        this.bob.setGravity(48);
        this.bob.setTextSize(15.0f);
        this.bob.setTextColor(Color.rgb(22, 24, 35));
        this.bob.setHintTextColor(Color.parseColor("#57161823"));
        this.bob.setBackground(null);
        this.bob.setImeOptions(268435456);
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar3 = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        int iOq3 = bss.oq(context, 16.0f);
        int iOq4 = bss.oq(context, 17.0f);
        csiVar3.setPadding(iOq3, iOq4, iOq3, iOq4);
        csiVar3.setLayoutParams(layoutParams4);
        csiVar3.setOrientation(0);
        this.fou = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, -2);
        layoutParams5.weight = 1.0f;
        layoutParams5.gravity = 8388611;
        this.fou.setLayoutParams(layoutParams5);
        this.fou.setText(String.format("0%s", "/200"));
        this.fou.setGravity(8388611);
        this.fou.setTextColor(Color.parseColor("#57161823"));
        this.fou.setTextSize(15.0f);
        this.csi = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.gravity = 8388613;
        this.csi.setLayoutParams(layoutParams6);
        this.csi.setTextSize(14.0f);
        this.csi.setTextColor(-1);
        this.csi.setVisibility(0);
        this.csi.setSingleLine(true);
        int iOq5 = bss.oq(context, 27.0f);
        int iOq6 = bss.oq(context, 5.0f);
        this.csi.setPadding(iOq5, iOq6, iOq5, iOq6);
        int iOq7 = bss.oq(context, 6.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        float f = iOq7;
        gradientDrawable.setCornerRadius(f);
        int iRgb = Color.rgb(254, 44, 85);
        gradientDrawable.setColor(iRgb);
        gradientDrawable.setAlpha(102);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(f);
        gradientDrawable2.setColor(iRgb);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_enabled}, gradientDrawable2);
        stateListDrawable.addState(new int[0], gradientDrawable);
        this.csi.setBackground(stateListDrawable);
        this.csi.setText(uml.kq(context, "tt_done"));
        this.csi.setEnabled(false);
        csiVar.addView(rjoVar);
        csiVar.addView(view);
        csiVar.addView(csiVar2);
        rjoVar.addView(this.rhi);
        rjoVar.addView(sytVar);
        csiVar2.addView(this.bob);
        csiVar2.addView(csiVar3);
        csiVar3.addView(this.fou);
        csiVar3.addView(this.csi);
        return csiVar;
    }
}
