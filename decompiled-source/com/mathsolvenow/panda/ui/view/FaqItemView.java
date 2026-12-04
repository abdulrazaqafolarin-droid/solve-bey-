package com.mathsolvenow.panda.ui.view;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.ConvertUtils;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.databinding.ViewFaqAnswerItemBinding;
import com.mathsolvenow.panda.databinding.ViewFaqItemBinding;
import com.mathsolvenow.panda.databinding.ViewFaqSubItemBinding;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FaqItemView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\f2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R$\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010\u0018\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010/¨\u00060"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/FaqItemView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/mathsolvenow/panda/ui/view/FaqData;", "faqData", "", "setFaqData", "(Lcom/mathsolvenow/panda/ui/view/FaqData;)V", "Lkotlin/Function1;", "Landroid/view/View;", "listener", "setOnItemClickListener", "(Lkotlin/jvm/functions/Function1;)V", "", "expanded", "toggleExpanded", "(Ljava/lang/Boolean;)V", "isExpanded", "()Z", "g", "()V", "Lcom/mathsolvenow/panda/ui/view/FaqAnswer;", "answer", "c", "(Lcom/mathsolvenow/panda/ui/view/FaqAnswer;)V", "Lcom/mathsolvenow/panda/ui/view/FaqSubItem;", "subItem", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/mathsolvenow/panda/ui/view/FaqSubItem;)Landroid/view/View;", "", "url", "f", "(Ljava/lang/String;)V", "Lcom/mathsolvenow/panda/databinding/ViewFaqItemBinding;", "a", "Lcom/mathsolvenow/panda/databinding/ViewFaqItemBinding;", "binding", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function1;", "onItemClickListener", "Z", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFaqItemView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FaqItemView.kt\ncom/mathsolvenow/panda/ui/view/FaqItemView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,159:1\n1869#2,2:160\n1869#2,2:162\n29#3:164\n*S KotlinDebug\n*F\n+ 1 FaqItemView.kt\ncom/mathsolvenow/panda/ui/view/FaqItemView\n*L\n65#1:160,2\n88#1:162,2\n126#1:164\n*E\n"})
public final class FaqItemView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ViewFaqItemBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public Function1<? super View, Unit> onItemClickListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean isExpanded;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FaqItemView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void e(FaqItemView faqItemView, FaqSubItem faqSubItem, View view) {
        faqItemView.f(faqSubItem.getHyperlinkUrl());
    }

    public static final void h(FaqItemView faqItemView, View view) {
        toggleExpanded$default(faqItemView, null, 1, null);
        Function1<? super View, Unit> function1 = faqItemView.onItemClickListener;
        if (function1 != null) {
            Intrinsics.checkNotNull(view);
            function1.invoke(view);
        }
    }

    public static /* synthetic */ void toggleExpanded$default(FaqItemView faqItemView, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = null;
        }
        faqItemView.toggleExpanded(bool);
    }

    public final void c(FaqAnswer answer) {
        ViewFaqAnswerItemBinding viewFaqAnswerItemBindingInflate = ViewFaqAnswerItemBinding.inflate(LayoutInflater.from(getContext()));
        Intrinsics.checkNotNullExpressionValue(viewFaqAnswerItemBindingInflate, "inflate(...)");
        if (answer.getText().length() > 0) {
            viewFaqAnswerItemBindingInflate.tvAnswerText.setText(answer.getText());
        } else {
            viewFaqAnswerItemBindingInflate.tvAnswerText.setVisibility(8);
        }
        List<FaqSubItem> subItems = answer.getSubItems();
        if (subItems != null) {
            Iterator<T> it = subItems.iterator();
            while (it.hasNext()) {
                viewFaqAnswerItemBindingInflate.llSubItems.addView(d((FaqSubItem) it.next()));
            }
        }
        this.binding.llAnswerItems.addView(viewFaqAnswerItemBindingInflate.getRoot());
    }

    public final View d(final FaqSubItem subItem) {
        ViewFaqSubItemBinding viewFaqSubItemBindingInflate = ViewFaqSubItemBinding.inflate(LayoutInflater.from(getContext()));
        Intrinsics.checkNotNullExpressionValue(viewFaqSubItemBindingInflate, "inflate(...)");
        viewFaqSubItemBindingInflate.tvSubText.setText(subItem.getText());
        if (subItem.getHyperlinkText() != null && subItem.getHyperlinkUrl() != null) {
            TextView textView = viewFaqSubItemBindingInflate.tvHyperlink;
            textView.setText(subItem.getHyperlinkText());
            textView.setVisibility(0);
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FaqItemView.e(this.a, subItem, view);
                }
            });
        }
        LinearLayout root = viewFaqSubItemBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public final void f(String url) {
        try {
            getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("FaqItemView", "打开超链接失败: " + url + ", 错误: " + e.getMessage());
        }
    }

    public final void g() {
        this.binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FaqItemView.h(this.a, view);
            }
        });
    }

    /* JADX INFO: renamed from: isExpanded, reason: from getter */
    public final boolean getIsExpanded() {
        return this.isExpanded;
    }

    public final void setFaqData(@NotNull FaqData faqData) {
        Intrinsics.checkNotNullParameter(faqData, "faqData");
        SpannableString spannableString = new SpannableString(faqData.getQuestion());
        spannableString.setSpan(new SecondLineIndentSpan(ConvertUtils.dp2px(16.0f)), 0, faqData.getQuestion().length(), 17);
        this.binding.tvQuestion.setText(spannableString);
        this.binding.llAnswerItems.removeAllViews();
        Iterator<T> it = faqData.getAnswers().iterator();
        while (it.hasNext()) {
            c((FaqAnswer) it.next());
        }
        toggleExpanded(Boolean.FALSE);
    }

    public final void setOnItemClickListener(@NotNull Function1<? super View, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onItemClickListener = listener;
    }

    public final void toggleExpanded(@Nullable Boolean expanded) {
        boolean zBooleanValue;
        if (expanded != null) {
            zBooleanValue = expanded.booleanValue();
        } else {
            zBooleanValue = !this.isExpanded;
        }
        this.isExpanded = zBooleanValue;
        if (zBooleanValue) {
            this.binding.llAnswerItems.setVisibility(0);
            this.binding.ivArrow.setRotation(-90.0f);
        } else {
            this.binding.llAnswerItems.setVisibility(8);
            this.binding.ivArrow.setRotation(90.0f);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FaqItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ FaqItemView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FaqItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewFaqItemBinding viewFaqItemBindingInflate = ViewFaqItemBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewFaqItemBindingInflate, "inflate(...)");
        this.binding = viewFaqItemBindingInflate;
        g();
    }
}
