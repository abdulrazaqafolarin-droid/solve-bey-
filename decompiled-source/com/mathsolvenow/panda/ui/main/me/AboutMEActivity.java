package com.mathsolvenow.panda.ui.main.me;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import com.blankj.utilcode.util.SizeUtils;
import com.mathsolvenow.libbase.ext.view.EdgeToEdgeExtKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.base.BaseActivity;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.util.AppUrlConfig;
import com.mathsolvenow.panda.databinding.ActivityAboutMeBinding;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AboutMEActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ)\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/me/AboutMEActivity;", "Lcom/mathsolvenow/libbaseimpl/base/BaseActivity;", "Lcom/mathsolvenow/panda/ui/main/me/AboutMeModel;", "Lcom/mathsolvenow/panda/databinding/ActivityAboutMeBinding;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "initView", "(Landroid/os/Bundle;)V", "", "iconRes", "textRes", "", "isAddMargin", "Landroid/widget/TextView;", "t", "(IIZ)Landroid/widget/TextView;", "Landroid/text/SpannableString;", "u", "(II)Landroid/text/SpannableString;", "D", "C", "z", "x", "w", "", "url", "y", "(Ljava/lang/String;)V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAboutMEActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AboutMEActivity.kt\ncom/mathsolvenow/panda/ui/main/me/AboutMEActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,150:1\n1878#2,3:151\n1878#2,3:154\n29#3:157\n*S KotlinDebug\n*F\n+ 1 AboutMEActivity.kt\ncom/mathsolvenow/panda/ui/main/me/AboutMEActivity\n*L\n84#1:151,3\n98#1:154,3\n140#1:157\n*E\n"})
public final class AboutMEActivity extends BaseActivity<AboutMeModel, ActivityAboutMeBinding> {
    public static final void A(AboutMEActivity aboutMEActivity, View view) {
        aboutMEActivity.x();
    }

    public static final void B(AboutMEActivity aboutMEActivity, View view) {
        aboutMEActivity.w();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void v(AboutMEActivity aboutMEActivity, View view) {
        aboutMEActivity.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C() {
        List listListOf = CollectionsKt.listOf(new Pair[]{TuplesKt.to(Integer.valueOf(R.mipmap.ic_about_num1), Integer.valueOf(R.string.provide_quick_answers)), TuplesKt.to(Integer.valueOf(R.mipmap.ic_about_num2), Integer.valueOf(R.string.improve_the_learning)), TuplesKt.to(Integer.valueOf(R.mipmap.ic_about_num3), Integer.valueOf(R.string.guide_students)), TuplesKt.to(Integer.valueOf(R.mipmap.ic_about_num4), Integer.valueOf(R.string.support_the_development))});
        int i = 0;
        for (Object obj : listListOf) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair pair = (Pair) obj;
            ((ActivityAboutMeBinding) getMDatabind()).layoutCore.addView(t(((Number) pair.component1()).intValue(), ((Number) pair.component2()).intValue(), !(i == listListOf.size() - 1)));
            i = i2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D() {
        List listListOf = CollectionsKt.listOf(new Pair[]{TuplesKt.to(Integer.valueOf(R.mipmap.ic_about_num1), Integer.valueOf(R.string.efficient_and_intelligent)), TuplesKt.to(Integer.valueOf(R.mipmap.ic_about_num2), Integer.valueOf(R.string.exclusive_interpretation)), TuplesKt.to(Integer.valueOf(R.mipmap.ic_about_num3), Integer.valueOf(R.string.consolidation_of_learning))});
        int i = 0;
        for (Object obj : listListOf) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair pair = (Pair) obj;
            ((ActivityAboutMeBinding) getMDatabind()).layoutFeatures.addView(t(((Number) pair.component1()).intValue(), ((Number) pair.component2()).intValue(), !(i == listListOf.size() - 1)));
            i = i2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void initView(@Nullable Bundle savedInstanceState) {
        NestedScrollView nestedScrollView = ((ActivityAboutMeBinding) getMDatabind()).layoutScroll;
        Intrinsics.checkNotNullExpressionValue(nestedScrollView, "layoutScroll");
        EdgeToEdgeExtKt.applySystemBarsInsets$default(nestedScrollView, false, false, false, true, false, false, false, 112, null);
        D();
        C();
        ((ActivityAboutMeBinding) getMDatabind()).titleView.getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.main.me.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AboutMEActivity.v(this.a, view);
            }
        });
        z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final TextView t(int iconRes, int textRes, boolean isAddMargin) {
        TextView textView = new TextView(this);
        textView.setText(u(iconRes, textRes));
        textView.setTextSize(16.0f);
        textView.setTextColor(ContextCompat.getColor(this, 2131099844));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        if (isAddMargin) {
            layoutParams.bottomMargin = SizeUtils.dp2px(16.0f);
        }
        textView.setLayoutParams(layoutParams);
        return textView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final SpannableString u(int iconRes, int textRes) {
        String string = getString(textRes);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableString spannableString = new SpannableString("  " + string);
        Drawable drawable = ContextCompat.getDrawable(this, iconRes);
        if (drawable != null) {
            int iDp2px = SizeUtils.dp2px(16.0f);
            drawable.setBounds(0, 0, iDp2px, iDp2px);
            spannableString.setSpan(new ImageSpan(drawable, 1), 0, 1, 33);
        }
        return spannableString;
    }

    public final void w() {
        y(AppUrlConfig.INSTANCE.getPrivacyPolicyURL());
    }

    public final void x() {
        y(AppUrlConfig.INSTANCE.getTermsOfServiceURL());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y(String url) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("FaqAreaView", "打开URL失败: " + url + ", 错误: " + e.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z() {
        ((ActivityAboutMeBinding) getMDatabind()).tvTerms.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.main.me.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AboutMEActivity.A(this.a, view);
            }
        });
        ((ActivityAboutMeBinding) getMDatabind()).tvPrivacy.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.main.me.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AboutMEActivity.B(this.a, view);
            }
        });
    }
}
