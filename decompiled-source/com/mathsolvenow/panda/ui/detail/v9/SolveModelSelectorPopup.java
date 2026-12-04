package com.mathsolvenow.panda.ui.detail.v9;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.blankj.utilcode.util.ConvertUtils;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.data.model.bean.MoreAIType;
import com.mathsolvenow.panda.databinding.ItemSolveModelSelectorRowBinding;
import com.mathsolvenow.panda.databinding.ViewSolveModelSelectorPopupBinding;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveModelSelectorPopup.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u0010\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0011¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u000b¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0011H\u0002¢\u0006\u0004\b!\u0010\u001cJ-\u0010%\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00072\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010$\u001a\u00020\u000bH\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0011H\u0002¢\u0006\u0004\b'\u0010\u001cJ\u001f\u0010*\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u000bH\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010.\u001a\u00020\u00112\u0006\u0010-\u001a\u00020,2\u0006\u0010(\u001a\u00020\u0005H\u0002¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010\r\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00105R\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00109R\u0016\u0010\u000f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u00109R \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010<R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010=R\u0014\u0010@\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010?R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006E"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveModelSelectorPopup;", "", "Landroid/content/Context;", "context", "", "Lcom/mathsolvenow/panda/ui/detail/v9/ModelOption;", "options", "", ReAnswerDialog.ARGUMENT_CURRENT_MODEL_ID, "", "generatedModelIds", "", "isSolving", "solvingModelId", "showProTag", "showTrialTag", "Lkotlin/Function1;", "", "onModelSelected", "Lkotlin/Function0;", "onDismissed", "<init>", "(Landroid/content/Context;Ljava/util/List;Ljava/lang/String;Ljava/util/Set;ZLjava/lang/String;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Landroid/view/View;", "targetView", "showPoPTo", "(Landroid/view/View;)V", "dismiss", "()V", "isShowing", "()Z", "updateVipState", "(ZZ)V", "m", CampaignEx.JSON_KEY_TITLE, "models", "rowsDisabled", "i", "(Ljava/lang/String;Ljava/util/List;Z)V", "h", "model", "disabled", CampaignEx.JSON_KEY_AD_K, "(Lcom/mathsolvenow/panda/ui/detail/v9/ModelOption;Z)Landroid/view/View;", "Lcom/mathsolvenow/panda/databinding/ItemSolveModelSelectorRowBinding;", "rowBinding", "j", "(Lcom/mathsolvenow/panda/databinding/ItemSolveModelSelectorRowBinding;Lcom/mathsolvenow/panda/ui/detail/v9/ModelOption;)V", "a", "Landroid/content/Context;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "c", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/Set;", "e", "Z", "f", "g", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function0;", "Lcom/mathsolvenow/panda/databinding/ViewSolveModelSelectorPopupBinding;", "Lcom/mathsolvenow/panda/databinding/ViewSolveModelSelectorPopupBinding;", "binding", "Landroid/widget/PopupWindow;", "l", "Landroid/widget/PopupWindow;", "popupWindow", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSolveModelSelectorPopup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveModelSelectorPopup.kt\ncom/mathsolvenow/panda/ui/detail/v9/SolveModelSelectorPopup\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,233:1\n326#2,4:234\n256#2,2:247\n256#2,2:249\n774#3:238\n865#3,2:239\n827#3:241\n855#3,2:242\n1878#3,3:244\n470#4:251\n470#4:252\n*S KotlinDebug\n*F\n+ 1 SolveModelSelectorPopup.kt\ncom/mathsolvenow/panda/ui/detail/v9/SolveModelSelectorPopup\n*L\n65#1:234,4\n192#1:247,2\n213#1:249,2\n101#1:238\n101#1:239,2\n102#1:241\n102#1:242,2\n144#1:244,3\n220#1:251\n227#1:252\n*E\n"})
public final class SolveModelSelectorPopup {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<ModelOption> options;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String currentModelId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Set<String> generatedModelIds;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final boolean isSolving;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public final String solvingModelId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean showProTag;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean showTrialTag;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Function1<ModelOption, Unit> onModelSelected;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onDismissed;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final ViewSolveModelSelectorPopupBinding binding;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final PopupWindow popupWindow;

    /* JADX WARN: Multi-variable type inference failed */
    public SolveModelSelectorPopup(@NotNull Context context, @NotNull List<ModelOption> list, @NotNull String str, @NotNull Set<String> set, boolean z, @Nullable String str2, boolean z2, boolean z3, @NotNull Function1<? super ModelOption, Unit> function1, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "options");
        Intrinsics.checkNotNullParameter(str, ReAnswerDialog.ARGUMENT_CURRENT_MODEL_ID);
        Intrinsics.checkNotNullParameter(set, "generatedModelIds");
        Intrinsics.checkNotNullParameter(function1, "onModelSelected");
        Intrinsics.checkNotNullParameter(function0, "onDismissed");
        this.context = context;
        this.options = list;
        this.currentModelId = str;
        this.generatedModelIds = set;
        this.isSolving = z;
        this.solvingModelId = str2;
        this.showProTag = z2;
        this.showTrialTag = z3;
        this.onModelSelected = function1;
        this.onDismissed = function0;
        ViewSolveModelSelectorPopupBinding viewSolveModelSelectorPopupBindingInflate = ViewSolveModelSelectorPopupBinding.inflate(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(viewSolveModelSelectorPopupBindingInflate, "inflate(...)");
        this.binding = viewSolveModelSelectorPopupBindingInflate;
        PopupWindow popupWindow = new PopupWindow((View) viewSolveModelSelectorPopupBindingInflate.getRoot(), -1, -2, true);
        this.popupWindow = popupWindow;
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setElevation(ConvertUtils.dp2px(24.0f));
        popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.k2
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                SolveModelSelectorPopup.e(this.a);
            }
        });
        viewSolveModelSelectorPopupBindingInflate.modelSelectorOverlay.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.l2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SolveModelSelectorPopup.f(this.a, view);
            }
        });
        viewSolveModelSelectorPopupBindingInflate.modelSelectorCard.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.m2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SolveModelSelectorPopup.g(view);
            }
        });
        m();
    }

    public static final void e(SolveModelSelectorPopup solveModelSelectorPopup) {
        solveModelSelectorPopup.onDismissed.invoke();
    }

    public static final void f(SolveModelSelectorPopup solveModelSelectorPopup, View view) {
        solveModelSelectorPopup.dismiss();
    }

    public static final void l(SolveModelSelectorPopup solveModelSelectorPopup, ModelOption modelOption, View view) {
        solveModelSelectorPopup.onModelSelected.invoke(modelOption);
    }

    public final void dismiss() {
        this.popupWindow.dismiss();
    }

    public final void h() {
        View view = new View(this.context);
        view.setBackgroundColor(ContextCompat.getColor(view.getContext(), 2131099824));
        LinearLayout linearLayout = this.binding.modelSelectorContent;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        layoutParams.leftMargin = ConvertUtils.dp2px(20.0f);
        layoutParams.rightMargin = ConvertUtils.dp2px(20.0f);
        layoutParams.topMargin = ConvertUtils.dp2px(24.0f);
        layoutParams.bottomMargin = ConvertUtils.dp2px(24.0f);
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(view, layoutParams);
    }

    public final void i(String title, List<ModelOption> models, boolean rowsDisabled) {
        TextView textView = new TextView(this.context);
        textView.setText(title);
        textView.setTextColor(ContextCompat.getColor(textView.getContext(), 2131099845));
        textView.setTextSize(14.0f);
        textView.setIncludeFontPadding(true);
        LinearLayout linearLayout = this.binding.modelSelectorContent;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.leftMargin = ConvertUtils.dp2px(20.0f);
        layoutParams.rightMargin = ConvertUtils.dp2px(20.0f);
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(textView, layoutParams);
        int i = 0;
        for (Object obj : models) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            View viewK = k((ModelOption) obj, rowsDisabled);
            LinearLayout linearLayout2 = this.binding.modelSelectorContent;
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.topMargin = ConvertUtils.dp2px(i == 0 ? 16.0f : 32.0f);
            Unit unit2 = Unit.INSTANCE;
            linearLayout2.addView(viewK, layoutParams2);
            i = i2;
        }
    }

    public final boolean isShowing() {
        return this.popupWindow.isShowing();
    }

    public final void j(ItemSolveModelSelectorRowBinding rowBinding, ModelOption model) {
        boolean z = model.isProFeature() && this.showProTag;
        ShapeTextView shapeTextView = rowBinding.tvModelTag;
        Intrinsics.checkNotNullExpressionValue(shapeTextView, "tvModelTag");
        shapeTextView.setVisibility(z ? 0 : 8);
        if (z) {
            if (this.showTrialTag) {
                rowBinding.tvModelTag.setText(this.context.getString(R.string.free_trial));
                rowBinding.tvModelTag.setTextColor(-1);
                rowBinding.tvModelTag.getShapeDrawableBuilder().setSolidColor(Color.parseColor("#FF5C31")).setRadius(ConvertUtils.dp2px(8.0f)).intoBackground();
            } else {
                rowBinding.tvModelTag.setText(this.context.getString(R.string.pro));
                rowBinding.tvModelTag.setTextColor(-1);
                rowBinding.tvModelTag.getShapeDrawableBuilder().setSolidColor(Color.parseColor("#FF5C31")).setRadius(ConvertUtils.dp2px(8.0f)).intoBackground();
            }
        }
    }

    public final View k(final ModelOption model, boolean disabled) {
        ItemSolveModelSelectorRowBinding itemSolveModelSelectorRowBindingInflate = ItemSolveModelSelectorRowBinding.inflate(LayoutInflater.from(this.context), this.binding.modelSelectorContent, false);
        Intrinsics.checkNotNullExpressionValue(itemSolveModelSelectorRowBindingInflate, "inflate(...)");
        itemSolveModelSelectorRowBindingInflate.ivModelIcon.setImageResource(model.getIconResId());
        if (Intrinsics.areEqual(model.getId(), MoreAIType.GPT.getValue())) {
            itemSolveModelSelectorRowBindingInflate.ivModelIcon.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(this.context, 2131099973)));
        } else {
            itemSolveModelSelectorRowBindingInflate.ivModelIcon.setImageTintList(null);
        }
        itemSolveModelSelectorRowBindingInflate.tvModelTitle.setText(model.getTitle());
        itemSolveModelSelectorRowBindingInflate.tvModelDescription.setText(model.getAiLabel());
        AppCompatImageView appCompatImageView = itemSolveModelSelectorRowBindingInflate.ivModelCheck;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "ivModelCheck");
        appCompatImageView.setVisibility(Intrinsics.areEqual(model.getId(), this.currentModelId) ? 0 : 8);
        j(itemSolveModelSelectorRowBindingInflate, model);
        itemSolveModelSelectorRowBindingInflate.ivModelIcon.setAlpha(disabled ? 0.35f : 1.0f);
        int i = disabled ? 2131099822 : 2131099844;
        int i2 = disabled ? 2131099822 : 2131099845;
        itemSolveModelSelectorRowBindingInflate.tvModelTitle.setTextColor(ContextCompat.getColor(this.context, i));
        itemSolveModelSelectorRowBindingInflate.tvModelDescription.setTextColor(ContextCompat.getColor(this.context, i2));
        itemSolveModelSelectorRowBindingInflate.modelRowRoot.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.n2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SolveModelSelectorPopup.l(this.a, model, view);
            }
        });
        ConstraintLayout root = itemSolveModelSelectorRowBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public final void m() {
        this.binding.modelSelectorContent.removeAllViews();
        List<ModelOption> list = this.options;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ModelOption modelOption = (ModelOption) obj;
            if (this.generatedModelIds.contains(modelOption.getId()) || Intrinsics.areEqual(modelOption.getId(), this.solvingModelId)) {
                arrayList.add(obj);
            }
        }
        List<ModelOption> list2 = this.options;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            ModelOption modelOption2 = (ModelOption) obj2;
            if (!this.generatedModelIds.contains(modelOption2.getId()) && !Intrinsics.areEqual(modelOption2.getId(), this.solvingModelId)) {
                arrayList2.add(obj2);
            }
        }
        if (!arrayList.isEmpty()) {
            String string = this.context.getString(R.string.solution_try_again_3);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            i(string, arrayList, false);
        }
        if (!arrayList.isEmpty() && !arrayList2.isEmpty()) {
            h();
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        String string2 = this.context.getString(R.string.solution_try_again_4);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        i(string2, arrayList2, this.isSolving);
    }

    public final void showPoPTo(@NotNull View targetView) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        ShapeLinearLayout shapeLinearLayout = this.binding.modelSelectorCard;
        Intrinsics.checkNotNullExpressionValue(shapeLinearLayout, "modelSelectorCard");
        ViewGroup.LayoutParams layoutParams = shapeLinearLayout.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.gravity = 49;
        shapeLinearLayout.setLayoutParams(layoutParams2);
        this.popupWindow.showAsDropDown(targetView, 0, ConvertUtils.dp2px(12.0f));
    }

    public final void updateVipState(boolean showProTag, boolean showTrialTag) {
        this.showProTag = showProTag;
        this.showTrialTag = showTrialTag;
        m();
    }

    public static final void g(View view) {
    }
}
