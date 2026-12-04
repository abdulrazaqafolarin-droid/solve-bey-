package com.mathsolvenow.panda.ui.ocr;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.mathsolvenow.panda.databinding.DialogOcrFialBinding;
import com.mathsolvenow.panda.ui.dialog.BaseDialogFragment;
import com.mathsolvenow.panda.ui.ocr.OcrFailDialog;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.buildins.UIUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OcrFailDialog.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0011H\u0016¢\u0006\u0004\b!\u0010\u0004R*\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R*\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010$\u001a\u0004\b+\u0010&\"\u0004\b,\u0010(R\u0016\u00100\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010/R\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010/R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00066"}, d2 = {"Lcom/mathsolvenow/panda/ui/ocr/OcrFailDialog;", "Lcom/mathsolvenow/panda/ui/dialog/BaseDialogFragment;", "Lcom/mathsolvenow/panda/databinding/DialogOcrFialBinding;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "initializeViewBinding", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lcom/mathsolvenow/panda/databinding/DialogOcrFialBinding;", "", CampaignEx.JSON_KEY_TITLE, "content", "btnText", "", "isShowBack", "", "initData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "", "getDialogMargin", "()F", "onStart", "Lkotlin/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function0;", "getNextClick", "()Lkotlin/jvm/functions/Function0;", "setNextClick", "(Lkotlin/jvm/functions/Function0;)V", "nextClick", "c", "getBackClick", "setBackClick", "backClick", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "contextText", "e", "titleText", "f", "g", "Z", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OcrFailDialog extends BaseDialogFragment<DialogOcrFialBinding> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> nextClick;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> backClick;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public String contextText = "";

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public String titleText = "";

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public String btnText = "";

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean isShowBack;

    public static final void e(OcrFailDialog ocrFailDialog, View view) {
        Function0<Unit> function0 = ocrFailDialog.nextClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void f(OcrFailDialog ocrFailDialog, View view) {
        Function0<Unit> function0 = ocrFailDialog.backClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static /* synthetic */ void initData$default(OcrFailDialog ocrFailDialog, String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        ocrFailDialog.initData(str, str2, str3, z);
    }

    @Nullable
    public final Function0<Unit> getBackClick() {
        return this.backClick;
    }

    @Override // com.mathsolvenow.panda.ui.dialog.BaseDialogFragment
    public float getDialogMargin() {
        return UIUtil.dip2px(getContext(), 50.0d);
    }

    @Nullable
    public final Function0<Unit> getNextClick() {
        return this.nextClick;
    }

    public final void initData(@NotNull String title, @NotNull String content, @NotNull String btnText, boolean isShowBack) {
        Intrinsics.checkNotNullParameter(title, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(btnText, "btnText");
        this.contextText = content;
        this.titleText = title;
        this.btnText = btnText;
        this.isShowBack = isShowBack;
    }

    public void onCancel(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
    }

    public void onStart() {
        super.onStart();
        setCancelable(false);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        getBinding().tvRetake.setOnClickListener(new View.OnClickListener() { // from class: h1.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                OcrFailDialog.e(this.a, view2);
            }
        });
        getBinding().tvOcrFailContent.setText(this.contextText);
        getBinding().tvRetake.setText(this.btnText);
        getBinding().tvOcrFailTitle.setText(this.titleText);
        getBinding().ivBack.setVisibility(this.isShowBack ? 0 : 8);
        getBinding().ivBack.setOnClickListener(new View.OnClickListener() { // from class: h1.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                OcrFailDialog.f(this.a, view2);
            }
        });
    }

    public final void setBackClick(@Nullable Function0<Unit> function0) {
        this.backClick = function0;
    }

    public final void setNextClick(@Nullable Function0<Unit> function0) {
        this.nextClick = function0;
    }

    @Override // com.mathsolvenow.panda.ui.dialog.BaseDialogFragment
    @NotNull
    public DialogOcrFialBinding initializeViewBinding(@NotNull LayoutInflater inflater, @Nullable ViewGroup container) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DialogOcrFialBinding dialogOcrFialBindingInflate = DialogOcrFialBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(dialogOcrFialBindingInflate, "inflate(...)");
        return dialogOcrFialBindingInflate;
    }
}
