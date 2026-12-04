package com.mathsolvenow.panda.ui.view;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.blankj.utilcode.util.ScreenUtils;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.ext.NumberExtKt;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.databinding.DialogReviewBinding;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GoodReviewDialogV2.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00002\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000e\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000fJn\u0010\u0019\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b2U\b\u0002\u0010\r\u001aO\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000b0\u0015¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0011¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u001cJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010\u001cJ\u000f\u0010 \u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010\u001cJ\u000f\u0010!\u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\u001cR\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00100\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010-R\u0016\u00102\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010$R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u001e\u00109\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u0006:"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/GoodReviewDialogV2;", "Landroid/app/Dialog;", "Landroid/app/Activity;", "context", "<init>", "(Landroid/app/Activity;)V", "Lkotlin/Function0;", "", "onDismiss", "setOnDismissListener", "(Lkotlin/jvm/functions/Function0;)Lcom/mathsolvenow/panda/ui/view/GoodReviewDialogV2;", "", CampaignEx.JSON_KEY_TITLE, "onClick", "setTitle", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lcom/mathsolvenow/panda/ui/view/GoodReviewDialogV2;", MimeTypes.BASE_TYPE_TEXT, "Lkotlin/Function3;", "Lkotlin/ParameterName;", RewardPlus.NAME, "feedback", "", "selectedTags", "", "starNumber", "setActionButton", "(Ljava/lang/String;Lkotlin/jvm/functions/Function3;)Lcom/mathsolvenow/panda/ui/view/GoodReviewDialogV2;", "show", "()V", "dismiss", TtmlNode.TAG_P, "t", "u", CampaignEx.JSON_KEY_AD_R, "", "a", "Z", "isActionButtonClick", "Lcom/mathsolvenow/panda/databinding/DialogReviewBinding;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/Lazy;", "o", "()Lcom/mathsolvenow/panda/databinding/DialogReviewBinding;", "mBinding", "c", "I", "originalScrollViewHeight", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "originalLayoutEditHeight", "e", "isKeyboardVisible", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "f", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "layoutListener", "g", "Lkotlin/jvm/functions/Function0;", "onDismissListener", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGoodReviewDialogV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GoodReviewDialogV2.kt\ncom/mathsolvenow/panda/ui/view/GoodReviewDialogV2\n+ 2 ColorDrawable.kt\nandroidx/core/graphics/drawable/ColorDrawableKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,256:1\n28#2:257\n1563#3:258\n1634#3,3:259\n*S KotlinDebug\n*F\n+ 1 GoodReviewDialogV2.kt\ncom/mathsolvenow/panda/ui/view/GoodReviewDialogV2\n*L\n47#1:257\n218#1:258\n218#1:259,3\n*E\n"})
public final class GoodReviewDialogV2 extends Dialog {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean isActionButtonClick;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy mBinding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int originalScrollViewHeight;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int originalLayoutEditHeight;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean isKeyboardVisible;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public ViewTreeObserver.OnGlobalLayoutListener layoutListener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onDismissListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoodReviewDialogV2(@NotNull final Activity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "context");
        this.mBinding = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.view.j0
            public final Object invoke() {
                return GoodReviewDialogV2.s(activity);
            }
        });
        setContentView((View) o().getRoot());
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(80);
            window.setLayout(-1, -1);
            Window window2 = getWindow();
            if (window2 != null) {
                window2.setSoftInputMode(18);
            }
        }
        final NestedScrollView root = o().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.layoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.mathsolvenow.panda.ui.view.k0
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                GoodReviewDialogV2.j(this.a, root);
            }
        };
        root.getViewTreeObserver().addOnGlobalLayoutListener(this.layoutListener);
        o().layoutFeedBack.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.view.l0
            @Override // java.lang.Runnable
            public final void run() {
                GoodReviewDialogV2.k(this.a);
            }
        });
        o().closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.m0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GoodReviewDialogV2.l(this.a, view);
            }
        });
        o().layoutReviewRoot.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.n0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GoodReviewDialogV2.m(this.a, view);
            }
        });
        o().layoutStar.setOnRatingChanged(new Function1() { // from class: com.mathsolvenow.panda.ui.view.o0
            public final Object invoke(Object obj) {
                return GoodReviewDialogV2.n(this.a, ((Integer) obj).intValue());
            }
        });
    }

    public static final void j(GoodReviewDialogV2 goodReviewDialogV2, NestedScrollView nestedScrollView) {
        goodReviewDialogV2.o().layoutStar.getWindowVisibleDisplayFrame(new Rect());
        Rect rect = new Rect();
        nestedScrollView.getWindowVisibleDisplayFrame(rect);
        int screenHeight = ScreenUtils.getScreenHeight();
        int i = screenHeight - rect.bottom;
        boolean z = goodReviewDialogV2.isKeyboardVisible;
        boolean z2 = i > 200;
        goodReviewDialogV2.isKeyboardVisible = z2;
        if (z2 && !z && goodReviewDialogV2.o().etFeedback.hasFocus()) {
            goodReviewDialogV2.p();
        } else if (!goodReviewDialogV2.isKeyboardVisible && z) {
            goodReviewDialogV2.t();
        }
        LogUtils.INSTANCE.debugInfo("监听软键盘隐藏显示：" + goodReviewDialogV2.isKeyboardVisible + "，screenHeight：" + screenHeight + ",keyboardHeight:" + i + ",rect.bottom" + rect.bottom);
    }

    public static final void k(GoodReviewDialogV2 goodReviewDialogV2) {
        goodReviewDialogV2.originalScrollViewHeight = goodReviewDialogV2.o().layoutFeedBack.getHeight();
    }

    public static final void l(GoodReviewDialogV2 goodReviewDialogV2, View view) {
        Function0<Unit> function0 = goodReviewDialogV2.onDismissListener;
        if (function0 != null) {
            function0.invoke();
        }
        goodReviewDialogV2.dismiss();
    }

    public static final void m(GoodReviewDialogV2 goodReviewDialogV2, View view) {
        goodReviewDialogV2.dismiss();
    }

    public static final Unit n(GoodReviewDialogV2 goodReviewDialogV2, int i) {
        goodReviewDialogV2.o().emptyPlaceView.setVisibility(8);
        if (!goodReviewDialogV2.isKeyboardVisible) {
            goodReviewDialogV2.o().actionButton.setVisibility(0);
        }
        if (i < 5) {
            goodReviewDialogV2.o().layoutFeedBack.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = goodReviewDialogV2.o().actionButton.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = NumberExtKt.getDp(24);
            goodReviewDialogV2.o().actionButton.setLayoutParams(marginLayoutParams);
            goodReviewDialogV2.r();
        }
        return Unit.INSTANCE;
    }

    public static final void q(GoodReviewDialogV2 goodReviewDialogV2) {
        goodReviewDialogV2.u();
    }

    public static final DialogReviewBinding s(Activity activity) {
        return DialogReviewBinding.inflate(LayoutInflater.from(activity));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GoodReviewDialogV2 setActionButton$default(GoodReviewDialogV2 goodReviewDialogV2, String str, Function3 function3, int i, Object obj) {
        if ((i & 2) != 0) {
            function3 = null;
        }
        return goodReviewDialogV2.setActionButton(str, function3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GoodReviewDialogV2 setTitle$default(GoodReviewDialogV2 goodReviewDialogV2, String str, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        return goodReviewDialogV2.setTitle(str, function0);
    }

    public static final void v(GoodReviewDialogV2 goodReviewDialogV2, Function3 function3, View view) {
        goodReviewDialogV2.isActionButtonClick = true;
        String strValueOf = String.valueOf(goodReviewDialogV2.o().etFeedback.getText());
        List<TextView> selectedTags = goodReviewDialogV2.o().tflFeedback.getSelectedTags();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(selectedTags, 10));
        Iterator<T> it = selectedTags.iterator();
        while (it.hasNext()) {
            arrayList.add(((TextView) it.next()).getText().toString());
        }
        if (function3 != null) {
            function3.invoke(strValueOf, arrayList, Integer.valueOf(goodReviewDialogV2.o().layoutStar.getMCurStarNumber()));
        }
        if (goodReviewDialogV2.o().layoutStar.getMCurStarNumber() == 5) {
            FirebaseLogger.INSTANCE.logEvent("Rate_Popup_Yes");
        } else {
            FirebaseLogger.INSTANCE.logEvent("Rate_Popup_No");
        }
        goodReviewDialogV2.dismiss();
    }

    public static final void w(Function0 function0, View view) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        try {
            if (!this.isActionButtonClick) {
                FirebaseLogger.INSTANCE.logEvent("Rate_Popup_back");
                this.isActionButtonClick = false;
            }
            ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.layoutListener;
            if (onGlobalLayoutListener != null) {
                o().getRoot().getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
            }
            super.dismiss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final DialogReviewBinding o() {
        return (DialogReviewBinding) this.mBinding.getValue();
    }

    public final void p() {
        if (this.originalScrollViewHeight == 0) {
            this.originalScrollViewHeight = o().layoutFeedBack.getHeight();
        }
        o().actionButton.setVisibility(8);
        int height = o().tflFeedback.getHeight() + 8;
        ViewGroup.LayoutParams layoutParams = o().layoutFeedBack.getLayoutParams();
        layoutParams.height = height;
        o().layoutFeedBack.setLayoutParams(layoutParams);
        if (this.originalLayoutEditHeight == 0) {
            this.originalLayoutEditHeight = o().layoutEdit.getHeight();
        }
        ViewGroup.LayoutParams layoutParams2 = o().layoutEdit.getLayoutParams();
        layoutParams2.height = height;
        o().layoutEdit.setLayoutParams(layoutParams2);
        o().layoutEdit.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.view.q0
            @Override // java.lang.Runnable
            public final void run() {
                GoodReviewDialogV2.q(this.a);
            }
        });
    }

    public final void r() {
        String string = getContext().getString(R.string.wrong_answer);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        FlexTagData flexTagData = new FlexTagData(string, null, 2, null);
        String string2 = getContext().getString(R.string.incomplete_answer);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        FlexTagData flexTagData2 = new FlexTagData(string2, null, 2, null);
        String string3 = getContext().getString(R.string.not_enough_steps);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        FlexTagData flexTagData3 = new FlexTagData(string3, null, 2, null);
        String string4 = getContext().getString(R.string.too_slow);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        FlexTagData flexTagData4 = new FlexTagData(string4, null, 2, null);
        String string5 = getContext().getString(R.string.no_graph);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        FlexTagData flexTagData5 = new FlexTagData(string5, null, 2, null);
        String string6 = getContext().getString(R.string.too_many_ads);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        o().tflFeedback.setTags(CollectionsKt.mutableListOf(new FlexTagData[]{flexTagData, flexTagData2, flexTagData3, flexTagData4, flexTagData5, new FlexTagData(string6, null, 2, null)}));
        o().etFeedback.addTextChangedListener(new TextWatcher() { // from class: com.mathsolvenow.panda.ui.view.GoodReviewDialogV2$initFeedBackView$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }
        });
    }

    @NotNull
    public final GoodReviewDialogV2 setActionButton(@Nullable String text, @Nullable final Function3<? super String, ? super List<String>, ? super Integer, Unit> onClick) {
        if (text != null) {
            o().actionButton.setText(text);
            o().actionButton.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.p0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GoodReviewDialogV2.v(this.a, onClick, view);
                }
            });
        } else {
            o().actionButton.setVisibility(8);
        }
        return this;
    }

    @NotNull
    public final GoodReviewDialogV2 setOnDismissListener(@Nullable Function0<Unit> onDismiss) {
        this.onDismissListener = onDismiss;
        return this;
    }

    @NotNull
    public final GoodReviewDialogV2 setTitle(@Nullable String title, @Nullable final Function0<Unit> onClick) {
        if (title != null) {
            o().titleView.setText(title);
            o().titleView.setVisibility(0);
            o().titleView.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.i0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GoodReviewDialogV2.w(onClick, view);
                }
            });
        } else {
            o().titleView.setVisibility(8);
        }
        return this;
    }

    @Override // android.app.Dialog
    public void show() {
        try {
            super.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void t() {
        if (this.originalScrollViewHeight > 0) {
            ViewGroup.LayoutParams layoutParams = o().layoutFeedBack.getLayoutParams();
            layoutParams.height = this.originalScrollViewHeight;
            o().layoutFeedBack.setLayoutParams(layoutParams);
        }
        if (this.originalLayoutEditHeight > 0) {
            ViewGroup.LayoutParams layoutParams2 = o().layoutEdit.getLayoutParams();
            layoutParams2.height = this.originalLayoutEditHeight;
            o().layoutEdit.setLayoutParams(layoutParams2);
        }
        o().actionButton.setVisibility(0);
    }

    public final void u() {
        o().layoutFeedBack.smoothScrollTo(0, o().layoutEdit.getBottom());
    }
}
