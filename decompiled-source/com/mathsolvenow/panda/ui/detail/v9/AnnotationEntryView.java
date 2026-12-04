package com.mathsolvenow.panda.ui.detail.v9;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.data.model.bean.CommonGenerationState;
import com.mathsolvenow.panda.databinding.ViewAnnotationEntryBinding;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AnnotationEntryView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 %2\u00020\u0001:\u0001%B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0011\u001a\u00020\f2\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R$\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/AnnotationEntryView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "status", "", "updateStatus", "(Ljava/lang/String;)V", "Lkotlin/Function1;", "listener", "setEntryClickListener", "(Lkotlin/jvm/functions/Function1;)V", MimeTypes.BASE_TYPE_TEXT, "", "showLoading", "f", "(Ljava/lang/String;Z)V", "e", "()V", "Lcom/mathsolvenow/panda/databinding/ViewAnnotationEntryBinding;", "a", "Lcom/mathsolvenow/panda/databinding/ViewAnnotationEntryBinding;", "binding", "Lcom/mathsolvenow/panda/data/model/bean/CommonGenerationState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/data/model/bean/CommonGenerationState;", "currentStatus", "c", "Lkotlin/jvm/functions/Function1;", "entryClickListener", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnnotationEntryView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotationEntryView.kt\ncom/mathsolvenow/panda/ui/detail/v9/AnnotationEntryView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,111:1\n256#2,2:112\n256#2,2:114\n256#2,2:116\n256#2,2:118\n256#2,2:120\n256#2,2:122\n256#2,2:124\n256#2,2:126\n256#2,2:128\n256#2,2:130\n256#2,2:132\n256#2,2:134\n256#2,2:136\n256#2,2:138\n256#2,2:140\n256#2,2:142\n*S KotlinDebug\n*F\n+ 1 AnnotationEntryView.kt\ncom/mathsolvenow/panda/ui/detail/v9/AnnotationEntryView\n*L\n29#1:112,2\n43#1:114,2\n44#1:116,2\n47#1:118,2\n48#1:120,2\n55#1:122,2\n56#1:124,2\n63#1:126,2\n64#1:128,2\n65#1:130,2\n66#1:132,2\n70#1:134,2\n71#1:136,2\n88#1:138,2\n89#1:140,2\n90#1:142,2\n*E\n"})
public final class AnnotationEntryView extends FrameLayout {

    @NotNull
    public static final String STATUS_FAILED = "failed";

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ViewAnnotationEntryBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public CommonGenerationState currentStatus;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Function1<? super String, Unit> entryClickListener;

    /* JADX INFO: compiled from: AnnotationEntryView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CommonGenerationState.values().length];
            try {
                iArr[CommonGenerationState.NOT_SUPPORTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CommonGenerationState.GENERATING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CommonGenerationState.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CommonGenerationState.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CommonGenerationState.NOT_STARTED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnnotationEntryView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void c(AnnotationEntryView annotationEntryView, View view) {
        Function1<? super String, Unit> function1 = annotationEntryView.entryClickListener;
        if (function1 != null) {
            function1.invoke(annotationEntryView.currentStatus.getRawValue());
        }
    }

    public static final void d(AnnotationEntryView annotationEntryView, View view) {
        Function1<? super String, Unit> function1 = annotationEntryView.entryClickListener;
        if (function1 != null) {
            function1.invoke(annotationEntryView.currentStatus.getRawValue());
        }
    }

    public final void e() {
        ViewGroup.LayoutParams layoutParams = this.binding.annotationEntryRoot.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -2;
            this.binding.annotationEntryRoot.setLayoutParams(layoutParams);
        }
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.width = -2;
            setLayoutParams(layoutParams2);
        }
    }

    public final void f(String text, boolean showLoading) {
        LinearLayout linearLayout = this.binding.mainContainer;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "mainContainer");
        linearLayout.setVisibility(0);
        LinearLayout linearLayout2 = this.binding.failedContainer;
        Intrinsics.checkNotNullExpressionValue(linearLayout2, "failedContainer");
        linearLayout2.setVisibility(8);
        AnnotationCircleLoaderView annotationCircleLoaderView = this.binding.loadingView;
        Intrinsics.checkNotNullExpressionValue(annotationCircleLoaderView, "loadingView");
        annotationCircleLoaderView.setVisibility(showLoading ? 0 : 8);
        this.binding.titleText.setText(text);
        e();
    }

    public final void setEntryClickListener(@Nullable Function1<? super String, Unit> listener) {
        this.entryClickListener = listener;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void updateStatus(@Nullable String status) throws NoWhenBranchMatchedException {
        CommonGenerationState commonGenerationStateFromRaw = CommonGenerationState.INSTANCE.fromRaw(status);
        this.currentStatus = commonGenerationStateFromRaw;
        int i = WhenMappings.$EnumSwitchMapping$0[commonGenerationStateFromRaw.ordinal()];
        if (i == 1) {
            setVisibility(8);
            FrameLayout frameLayout = this.binding.annotationEntryRoot;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "annotationEntryRoot");
            frameLayout.setVisibility(8);
            return;
        }
        if (i == 2) {
            setVisibility(0);
            FrameLayout frameLayout2 = this.binding.annotationEntryRoot;
            Intrinsics.checkNotNullExpressionValue(frameLayout2, "annotationEntryRoot");
            frameLayout2.setVisibility(0);
            String string = getContext().getString(R.string.annotation_loading);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            f(string, true);
            return;
        }
        if (i == 3) {
            setVisibility(0);
            FrameLayout frameLayout3 = this.binding.annotationEntryRoot;
            Intrinsics.checkNotNullExpressionValue(frameLayout3, "annotationEntryRoot");
            frameLayout3.setVisibility(0);
            String string2 = getContext().getString(R.string.annotation_success);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            f(string2, false);
            return;
        }
        if (i != 4) {
            if (i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            setVisibility(0);
            FrameLayout frameLayout4 = this.binding.annotationEntryRoot;
            Intrinsics.checkNotNullExpressionValue(frameLayout4, "annotationEntryRoot");
            frameLayout4.setVisibility(0);
            String string3 = getContext().getString(R.string.annotation_initial);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            f(string3, false);
            return;
        }
        setVisibility(0);
        FrameLayout frameLayout5 = this.binding.annotationEntryRoot;
        Intrinsics.checkNotNullExpressionValue(frameLayout5, "annotationEntryRoot");
        frameLayout5.setVisibility(0);
        LinearLayout linearLayout = this.binding.mainContainer;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "mainContainer");
        linearLayout.setVisibility(8);
        LinearLayout linearLayout2 = this.binding.failedContainer;
        Intrinsics.checkNotNullExpressionValue(linearLayout2, "failedContainer");
        linearLayout2.setVisibility(0);
        e();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnnotationEntryView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ AnnotationEntryView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnnotationEntryView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewAnnotationEntryBinding viewAnnotationEntryBindingInflate = ViewAnnotationEntryBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewAnnotationEntryBindingInflate, "inflate(...)");
        this.binding = viewAnnotationEntryBindingInflate;
        this.currentStatus = CommonGenerationState.NOT_STARTED;
        setVisibility(8);
        viewAnnotationEntryBindingInflate.annotationEntryRoot.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnnotationEntryView.c(this.a, view);
            }
        });
        viewAnnotationEntryBindingInflate.retryButton.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnnotationEntryView.d(this.a, view);
            }
        });
    }
}
