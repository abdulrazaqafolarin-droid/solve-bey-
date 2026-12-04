package com.mathsolvenow.panda.ui.view;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.blankj.utilcode.util.StringUtils;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.util.AppUrlConfig;
import com.mathsolvenow.panda.databinding.ViewFaqAreaBinding;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FaqAreaView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\fJ\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\fJ\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/FaqAreaView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "l", "()V", "Lcom/mathsolvenow/panda/ui/view/FaqData;", "faqData", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/mathsolvenow/panda/ui/view/FaqData;)V", "i", "g", "f", "", "url", "h", "(Ljava/lang/String;)V", "Lcom/mathsolvenow/panda/databinding/ViewFaqAreaBinding;", "a", "Lcom/mathsolvenow/panda/databinding/ViewFaqAreaBinding;", "binding", "", "Lcom/mathsolvenow/panda/ui/view/FaqItemView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "faqItems", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFaqAreaView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FaqAreaView.kt\ncom/mathsolvenow/panda/ui/view/FaqAreaView\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,154:1\n29#2:155\n*S KotlinDebug\n*F\n+ 1 FaqAreaView.kt\ncom/mathsolvenow/panda/ui/view/FaqAreaView\n*L\n119#1:155\n*E\n"})
public final class FaqAreaView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ViewFaqAreaBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<FaqItemView> faqItems;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FaqAreaView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final Unit e(View view) {
        Intrinsics.checkNotNullParameter(view, "itemView");
        return Unit.INSTANCE;
    }

    public static final void j(FaqAreaView faqAreaView, View view) {
        faqAreaView.g();
    }

    public static final void k(FaqAreaView faqAreaView, View view) {
        faqAreaView.f();
    }

    public final void d(FaqData faqData) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FaqItemView faqItemView = new FaqItemView(context, null, 0, 6, null);
        faqItemView.setFaqData(faqData);
        faqItemView.setOnItemClickListener(new Function1() { // from class: com.mathsolvenow.panda.ui.view.w
            public final Object invoke(Object obj) {
                return FaqAreaView.e((View) obj);
            }
        });
        this.faqItems.add(faqItemView);
        this.binding.llFaqItems.addView(faqItemView);
    }

    public final void f() {
        h(AppUrlConfig.INSTANCE.getPrivacyPolicyURL());
    }

    public final void g() {
        h(AppUrlConfig.INSTANCE.getTermsOfServiceURL());
    }

    public final void h(String url) {
        try {
            getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("FaqAreaView", "打开URL失败: " + url + ", 错误: " + e.getMessage());
        }
    }

    public final void i() {
        this.binding.tvTerms.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FaqAreaView.j(this.a, view);
            }
        });
        this.binding.tvPrivacy.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FaqAreaView.k(this.a, view);
            }
        });
    }

    public final void l() {
        String str = "1. " + StringUtils.getString(R.string.how_does_solvely_plus);
        String string = StringUtils.getString(R.string.membership_becomes_active);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        d(new FaqData(str, CollectionsKt.listOf(new FaqAnswer(string, null, false, null, null, 30, null))));
        String str2 = "2. " + StringUtils.getString(R.string.i_have_already_subscribed);
        String string2 = StringUtils.getString(R.string.there_are_several);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = StringUtils.getString(R.string.please_make_sure_you);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        FaqSubItem faqSubItem = new FaqSubItem(string3, null, null, 6, null);
        String string4 = StringUtils.getString(R.string.payment_issues);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        d(new FaqData(str2, CollectionsKt.listOf(new FaqAnswer(string2, CollectionsKt.listOf(new FaqSubItem[]{faqSubItem, new FaqSubItem(string4, null, null, 6, null)}), false, null, null, 28, null))));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FaqAreaView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ FaqAreaView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FaqAreaView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewFaqAreaBinding viewFaqAreaBindingInflate = ViewFaqAreaBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewFaqAreaBindingInflate, "inflate(...)");
        this.binding = viewFaqAreaBindingInflate;
        this.faqItems = new ArrayList();
        l();
        i();
    }
}
