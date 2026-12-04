package com.mathsolvenow.panda.ui.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import com.blankj.utilcode.util.ColorUtils;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.libbase.ext.view.EdgeToEdgeExtKt;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.app.util.SolveAIModelConfig;
import com.mathsolvenow.panda.data.model.bean.MoreAIType;
import com.mathsolvenow.panda.data.model.bean.MoreAITypeKt;
import com.mathsolvenow.panda.databinding.OcrUcropMultiPhotoViewBinding;
import com.mathsolvenow.panda.preference.IPreferences;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.dialog.MoreVipSelectDialog;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yalantis.ucrop.callback.BitmapCropCallback;
import com.yalantis.ucrop.view.TransformImageView;
import com.yalantis.ucrop.view.UCropView;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.grantland.widget.AutofitTextView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MultiPhotoOcrUCropView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001`B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\nJ\u000f\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\nJ\u000f\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\nJ\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\nJ)\u0010\u0018\u001a\u00020\b2\u001a\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J2\u0010&\u001a\u00020\b2#\u0010%\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\b0!¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u000b¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u000b¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\b2\b\u0010/\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b0\u00101J\u0015\u00103\u001a\u00020\b2\u0006\u00102\u001a\u00020\u000b¢\u0006\u0004\b3\u0010.J\u001b\u00105\u001a\u00020\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b04¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u000b¢\u0006\u0004\b7\u0010+J\u000f\u00108\u001a\u00020\bH\u0014¢\u0006\u0004\b8\u0010\nR\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010G\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR*\u0010J\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010P\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010FR\u0016\u0010S\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010FR\u0016\u00107\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010FR\u001e\u0010X\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR$\u0010\u0017\u001a\u0004\u0018\u00010Y8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_¨\u0006a"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/MultiPhotoOcrUCropView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "s", "()V", "", "isVip", "", "type", "A", "(ZLjava/lang/String;)V", "v", "u", CampaignEx.JSON_KEY_AD_R, CampaignEx.JSON_KEY_AD_Q, TtmlNode.TAG_P, "Lkotlin/Function2;", "callback", "setOnAISelectCallback", "(Lkotlin/jvm/functions/Function2;)V", "Landroid/net/Uri;", "inputUri", "outputUri", "Landroid/graphics/RectF;", "rect", "setViewData", "(Landroid/net/Uri;Landroid/net/Uri;Landroid/graphics/RectF;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", RewardPlus.NAME, "cropPath", "onCropped", "cropForAddMore", "(Lkotlin/jvm/functions/Function1;)V", "getCropRectInImage", "()Landroid/graphics/RectF;", "isGuideTextHidden", "()Z", "visible", "setAddMoreVisible", "(Z)V", "isBuy", "setBuyStatus", "(Ljava/lang/Boolean;)V", "locked", "setMultiplePhotoLocked", "Lkotlin/Function0;", "setOnLockedClickCallback", "(Lkotlin/jvm/functions/Function0;)V", "isMultiplePhotoLocked", "onDetachedFromWindow", "Lcom/mathsolvenow/panda/databinding/OcrUcropMultiPhotoViewBinding;", "a", "Lcom/mathsolvenow/panda/databinding/OcrUcropMultiPhotoViewBinding;", "binding", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "totalRotationDegrees", "Landroid/os/Handler;", "c", "Landroid/os/Handler;", "mainHandler", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "isUploadFireBase", "e", "Lkotlin/jvm/functions/Function2;", "onAISelectCallback", "Lcom/mathsolvenow/panda/ui/dialog/MoreVipSelectDialog;", "f", "Lcom/mathsolvenow/panda/ui/dialog/MoreVipSelectDialog;", "vipSelectDialog", "g", "enableMultiModel", "h", "Ljava/lang/String;", MoreVipSelectDialog.ARGUMENT_SELECT_TYPE, "i", "j", CampaignEx.JSON_KEY_AD_K, "Lkotlin/jvm/functions/Function0;", "onLockedClickCallback", "Lcom/mathsolvenow/panda/ui/view/MultiPhotoOcrUCropView$Callback;", "l", "Lcom/mathsolvenow/panda/ui/view/MultiPhotoOcrUCropView$Callback;", "getCallback", "()Lcom/mathsolvenow/panda/ui/view/MultiPhotoOcrUCropView$Callback;", "setCallback", "(Lcom/mathsolvenow/panda/ui/view/MultiPhotoOcrUCropView$Callback;)V", "Callback", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultiPhotoOcrUCropView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiPhotoOcrUCropView.kt\ncom/mathsolvenow/panda/ui/view/MultiPhotoOcrUCropView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,364:1\n256#2,2:365\n256#2,2:367\n256#2,2:369\n256#2,2:371\n256#2,2:373\n256#2,2:375\n256#2,2:377\n256#2,2:379\n256#2,2:381\n256#2,2:383\n256#2,2:385\n*S KotlinDebug\n*F\n+ 1 MultiPhotoOcrUCropView.kt\ncom/mathsolvenow/panda/ui/view/MultiPhotoOcrUCropView\n*L\n108#1:365,2\n117#1:367,2\n141#1:369,2\n308#1:371,2\n332#1:373,2\n334#1:375,2\n339#1:377,2\n342#1:379,2\n343#1:381,2\n344#1:383,2\n333#1:385,2\n*E\n"})
public final class MultiPhotoOcrUCropView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final OcrUcropMultiPhotoViewBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public float totalRotationDegrees;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Handler mainHandler;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean isUploadFireBase;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Function2<? super Boolean, ? super String, Unit> onAISelectCallback;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public MoreVipSelectDialog vipSelectDialog;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final boolean enableMultiModel;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public String selectType;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean isVip;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean isMultiplePhotoLocked;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onLockedClickCallback;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    public Callback callback;

    /* JADX INFO: compiled from: MultiPhotoOcrUCropView.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&¨\u0006\u000b"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/MultiPhotoOcrUCropView$Callback;", "", "onConfirmCrop", "", "cropPath", "", "onConfirmCropFail", "t", "", "onCancel", "onAddMoreClick", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Callback {
        void onAddMoreClick();

        void onCancel();

        void onConfirmCrop(@Nullable String cropPath);

        void onConfirmCropFail(@NotNull Throwable t);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public MultiPhotoOcrUCropView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static final void B(MultiPhotoOcrUCropView multiPhotoOcrUCropView, RectF rectF) {
        if (multiPhotoOcrUCropView.isUploadFireBase) {
            return;
        }
        multiPhotoOcrUCropView.isUploadFireBase = true;
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.photo_crop_confirm_click_crop);
    }

    public static final Unit l(MultiPhotoOcrUCropView multiPhotoOcrUCropView, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        multiPhotoOcrUCropView.q();
        return Unit.INSTANCE;
    }

    public static final Unit m(MultiPhotoOcrUCropView multiPhotoOcrUCropView, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        multiPhotoOcrUCropView.u();
        return Unit.INSTANCE;
    }

    public static final Unit n(MultiPhotoOcrUCropView multiPhotoOcrUCropView, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        multiPhotoOcrUCropView.r();
        return Unit.INSTANCE;
    }

    public static final Unit o(MultiPhotoOcrUCropView multiPhotoOcrUCropView, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        Callback callback = multiPhotoOcrUCropView.callback;
        if (callback != null) {
            callback.onAddMoreClick();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setMultiplePhotoLocked$lambda$10(MultiPhotoOcrUCropView multiPhotoOcrUCropView) {
        ShapeTextView shapeTextView = multiPhotoOcrUCropView.binding.tvLimitTip;
        Intrinsics.checkNotNullExpressionValue(shapeTextView, "tvLimitTip");
        shapeTextView.setVisibility(8);
    }

    public static final Unit t(MultiPhotoOcrUCropView multiPhotoOcrUCropView, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        multiPhotoOcrUCropView.v();
        return Unit.INSTANCE;
    }

    public static final Unit w(boolean z, final MultiPhotoOcrUCropView multiPhotoOcrUCropView, boolean z2, String str) {
        Intrinsics.checkNotNullParameter(str, "type");
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Model_List_Select_Click, MapsKt.mapOf(new Pair[]{TuplesKt.to("state", z ? FirebaseEvent.Params_Subscribed : FirebaseEvent.Params_Unsubscribed), TuplesKt.to("modelName", str)}));
        multiPhotoOcrUCropView.A(z2, str);
        if (z2 || Intrinsics.areEqual(str, MoreAIType.Solvely.getValue())) {
            multiPhotoOcrUCropView.selectType = str;
            Preferences.INSTANCE.getGlobal().putString(MoreAITypeKt.KEY_USER_SELECT_AI_TYPE, str);
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.ui.view.s0
                @Override // java.lang.Runnable
                public final void run() {
                    MultiPhotoOcrUCropView.x(this.a);
                }
            }, 500L);
        }
        Function2<? super Boolean, ? super String, Unit> function2 = multiPhotoOcrUCropView.onAISelectCallback;
        if (function2 != null) {
            function2.invoke(Boolean.valueOf(z2), str);
        }
        return Unit.INSTANCE;
    }

    public static final void x(MultiPhotoOcrUCropView multiPhotoOcrUCropView) {
        MoreVipSelectDialog moreVipSelectDialog = multiPhotoOcrUCropView.vipSelectDialog;
        if (moreVipSelectDialog != null) {
            moreVipSelectDialog.dismiss();
        }
        multiPhotoOcrUCropView.vipSelectDialog = null;
    }

    public static final Unit y() {
        return Unit.INSTANCE;
    }

    public static final Unit z(boolean z) {
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Model_List_Select_Show, MapsKt.mapOf(TuplesKt.to("state", z ? FirebaseEvent.Params_Subscribed : FirebaseEvent.Params_Unsubscribed)));
        return Unit.INSTANCE;
    }

    public final void A(boolean isVip, String type) {
        if (!isVip) {
            ShapeLinearLayout shapeLinearLayout = this.binding.layoutPro;
            Intrinsics.checkNotNullExpressionValue(shapeLinearLayout, "layoutPro");
            shapeLinearLayout.setVisibility(0);
            this.binding.ivAIType.setImageDrawable(ContextCompat.getDrawable(getContext(), R.mipmap.ic_more_ai_solve));
            this.binding.tvAIType.setText(ContextCompat.getString(getContext(), R.string.fast_answer));
            return;
        }
        ShapeLinearLayout shapeLinearLayout2 = this.binding.layoutPro;
        Intrinsics.checkNotNullExpressionValue(shapeLinearLayout2, "layoutPro");
        shapeLinearLayout2.setVisibility(8);
        if (Intrinsics.areEqual(type, MoreAIType.Solvely.getValue())) {
            this.binding.ivAIType.setImageDrawable(ContextCompat.getDrawable(getContext(), R.mipmap.ic_more_ai_solve));
            this.binding.tvAIType.setText(ContextCompat.getString(getContext(), R.string.fast_answer));
            return;
        }
        if (Intrinsics.areEqual(type, MoreAIType.MultiModel.getValue())) {
            this.binding.ivAIType.setImageDrawable(ContextCompat.getDrawable(getContext(), R.mipmap.ic_solve_model_multi_model));
            this.binding.tvAIType.setText(ContextCompat.getString(getContext(), R.string.mode_name_2));
            return;
        }
        if (Intrinsics.areEqual(type, MoreAIType.Google.getValue())) {
            this.binding.ivAIType.setImageDrawable(ContextCompat.getDrawable(getContext(), R.mipmap.ic_google));
            this.binding.tvAIType.setText(ContextCompat.getString(getContext(), R.string.gemini_pro));
        } else if (Intrinsics.areEqual(type, MoreAIType.GPT.getValue())) {
            this.binding.ivAIType.setImageDrawable(ContextCompat.getDrawable(getContext(), R.mipmap.ic_gpt_white));
            this.binding.tvAIType.setText(ContextCompat.getString(getContext(), R.string.gpt_5_pro));
        } else if (Intrinsics.areEqual(type, MoreAIType.Claude.getValue())) {
            this.binding.ivAIType.setImageDrawable(ContextCompat.getDrawable(getContext(), R.mipmap.ic_claude));
            this.binding.tvAIType.setText(ContextCompat.getString(getContext(), R.string.claude_max));
        }
    }

    public final void cropForAddMore(@NotNull final Function1<? super String, Unit> onCropped) {
        Intrinsics.checkNotNullParameter(onCropped, "onCropped");
        this.binding.cropView.getCropImageView().cropAndSaveImage(Bitmap.CompressFormat.JPEG, 90, new BitmapCropCallback() { // from class: com.mathsolvenow.panda.ui.view.MultiPhotoOcrUCropView.cropForAddMore.1
            public void onBitmapCropped(Uri resultUri, int offsetX, int offsetY, int imageWidth, int imageHeight) {
                Intrinsics.checkNotNullParameter(resultUri, "resultUri");
                onCropped.invoke(resultUri.getPath());
                LogUtils.INSTANCE.debugInfo("OCR识别", "裁剪完成:" + resultUri.getPath());
            }

            public void onCropFailure(Throwable t) {
                Intrinsics.checkNotNullParameter(t, "t");
                LogUtils.INSTANCE.debugInfo("OCR识别", "cropForAddMore裁剪失败:" + t);
                onCropped.invoke((Object) null);
            }
        });
    }

    @Nullable
    public final Callback getCallback() {
        return this.callback;
    }

    @Nullable
    public final RectF getCropRectInImage() {
        return this.binding.cropView.getCropRectInImage();
    }

    public final boolean isGuideTextHidden() {
        return this.binding.cropView.isGuideTextHidden();
    }

    /* JADX INFO: renamed from: isMultiplePhotoLocked, reason: from getter */
    public final boolean getIsMultiplePhotoLocked() {
        return this.isMultiplePhotoLocked;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.mainHandler.removeCallbacksAndMessages(null);
        super.onDetachedFromWindow();
    }

    public final void p() {
        this.binding.cropView.getCropImageView().cropAndSaveImage(Bitmap.CompressFormat.JPEG, 90, new BitmapCropCallback() { // from class: com.mathsolvenow.panda.ui.view.MultiPhotoOcrUCropView$cropBitmap$1
            public void onBitmapCropped(Uri resultUri, int offsetX, int offsetY, int imageWidth, int imageHeight) {
                Intrinsics.checkNotNullParameter(resultUri, "resultUri");
                MultiPhotoOcrUCropView.Callback callback = this.a.getCallback();
                if (callback != null) {
                    callback.onConfirmCrop(resultUri.getPath());
                }
                LogUtils.INSTANCE.debugInfo("OCR识别", "裁剪完成:" + resultUri.getPath());
            }

            public void onCropFailure(Throwable t) {
                Intrinsics.checkNotNullParameter(t, "t");
                MultiPhotoOcrUCropView.Callback callback = this.a.getCallback();
                if (callback != null) {
                    callback.onConfirmCropFail(t);
                }
                LogUtils.INSTANCE.debugInfo("OCR识别", "裁剪失败:" + t);
            }
        });
    }

    public final void q() {
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.photo_crop_confirm_cancel);
        Callback callback = this.callback;
        if (callback != null) {
            callback.onCancel();
        }
    }

    public final void r() {
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.photo_crop_confirm_click, MapsKt.mapOf(TuplesKt.to("isTryMultiplePhoto", Boolean.valueOf(!this.isMultiplePhotoLocked))));
        if (!this.isMultiplePhotoLocked) {
            p();
            return;
        }
        Function0<Unit> function0 = this.onLockedClickCallback;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void s() {
        IPreferences global = Preferences.INSTANCE.getGlobal();
        String value = this.selectType;
        if (value == null) {
            value = MoreAIType.Solvely.getValue();
        }
        global.putString(MoreAITypeKt.KEY_USER_SELECT_AI_TYPE, value);
        ShapeLinearLayout shapeLinearLayout = this.binding.layoutMoreAI;
        Intrinsics.checkNotNullExpressionValue(shapeLinearLayout, "layoutMoreAI");
        shapeLinearLayout.setVisibility(0);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Crop_Page_model_Switch_Show, MapsKt.mapOf(TuplesKt.to("state", this.isVip ? FirebaseEvent.Params_Subscribed : FirebaseEvent.Params_Unsubscribed)));
        ShapeLinearLayout shapeLinearLayout2 = this.binding.layoutMoreAI;
        Intrinsics.checkNotNullExpressionValue(shapeLinearLayout2, "layoutMoreAI");
        ViewExtKt.clickNoRepeat$default(shapeLinearLayout2, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.view.y0
            public final Object invoke(Object obj) {
                return MultiPhotoOcrUCropView.t(this.a, (View) obj);
            }
        }, 1, null);
        boolean z = this.isVip;
        String value2 = this.selectType;
        if (value2 == null) {
            value2 = MoreAIType.Solvely.getValue();
        }
        A(z, value2);
    }

    public final void setAddMoreVisible(boolean visible) {
        LinearLayout linearLayout = this.binding.btnAddMore;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "btnAddMore");
        linearLayout.setVisibility(visible ? 0 : 8);
    }

    public final void setBuyStatus(@Nullable Boolean isBuy) {
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(isBuy, bool) && this.vipSelectDialog != null && !TextUtils.isEmpty(this.selectType)) {
            this.binding.layoutPro.setVisibility(8);
            MoreVipSelectDialog moreVipSelectDialog = this.vipSelectDialog;
            if (moreVipSelectDialog != null) {
                boolean zBooleanValue = isBuy.booleanValue();
                String str = this.selectType;
                Intrinsics.checkNotNull(str);
                moreVipSelectDialog.updateUserVipStatus(zBooleanValue, str);
            }
        }
        if (Intrinsics.areEqual(isBuy, bool)) {
            setMultiplePhotoLocked(false);
        }
    }

    public final void setCallback(@Nullable Callback callback) {
        this.callback = callback;
    }

    public final void setMultiplePhotoLocked(boolean locked) {
        this.isMultiplePhotoLocked = locked;
        LogUtils.INSTANCE.debugInfo("MultiPhotoOcrUCropView", "设置整页拍限制状态: locked=" + locked);
        if (!locked) {
            LinearLayout linearLayout = this.binding.btnAddMore;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "btnAddMore");
            linearLayout.setVisibility(0);
            ShapeTextView shapeTextView = this.binding.tvLimitTip;
            Intrinsics.checkNotNullExpressionValue(shapeTextView, "tvLimitTip");
            shapeTextView.setVisibility(8);
            ShapeLinearLayout shapeLinearLayout = this.binding.layoutMoreAI;
            Intrinsics.checkNotNullExpressionValue(shapeLinearLayout, "layoutMoreAI");
            shapeLinearLayout.setVisibility(0);
            this.binding.btnConfirm.setText(getContext().getString(R.string.solve));
            this.binding.layoutConfirm.getShapeDrawableBuilder().setSolidColor(ContextCompat.getColor(getContext(), R.color.c_007aff)).intoBackground();
            this.binding.btnConfirm.setTextColor(ContextCompat.getColor(getContext(), android.R.color.white));
            return;
        }
        ShapeTextView shapeTextView2 = this.binding.tvLimitTip;
        Intrinsics.checkNotNullExpressionValue(shapeTextView2, "tvLimitTip");
        shapeTextView2.setVisibility(0);
        this.binding.tvLimitTip.postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.ui.view.x0
            @Override // java.lang.Runnable
            public final void run() {
                MultiPhotoOcrUCropView.setMultiplePhotoLocked$lambda$10(this.a);
            }
        }, 3000L);
        ShapeLinearLayout shapeLinearLayout2 = this.binding.layoutMoreAI;
        Intrinsics.checkNotNullExpressionValue(shapeLinearLayout2, "layoutMoreAI");
        shapeLinearLayout2.setVisibility(8);
        this.binding.btnConfirm.setText(getContext().getString(R.string.unlock_unlimited));
        this.binding.layoutConfirm.getShapeDrawableBuilder().setSolidColor(ContextCompat.getColor(getContext(), R.color.c_FFCE4F)).intoBackground();
        LinearLayout linearLayout2 = this.binding.btnAddMore;
        Intrinsics.checkNotNullExpressionValue(linearLayout2, "btnAddMore");
        linearLayout2.setVisibility(8);
        this.binding.btnConfirm.setTextColor(ContextCompat.getColor(getContext(), R.color.c_111111));
    }

    public final void setOnAISelectCallback(@Nullable Function2<? super Boolean, ? super String, Unit> callback) {
        this.onAISelectCallback = callback;
    }

    public final void setOnLockedClickCallback(@NotNull Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.onLockedClickCallback = callback;
    }

    public final void setViewData(@NotNull Uri inputUri, @NotNull Uri outputUri, @NotNull RectF rect) {
        Intrinsics.checkNotNullParameter(inputUri, "inputUri");
        Intrinsics.checkNotNullParameter(outputUri, "outputUri");
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.binding.cropView.getCropImageView().setImageUri(inputUri, outputUri);
        this.binding.cropView.getCropImageView().setScaleEnabled(true);
        this.binding.cropView.getCropImageView().setRotateEnabled(false);
        this.binding.cropView.getOverlayView().setCenterDragEnabled(true);
        this.binding.cropView.getOverlayView().setShowCropGrid(false);
        this.binding.cropView.getOverlayView().setDimmedColor(ColorUtils.getColor(R.color.c_80111111));
        this.binding.cropView.getCropImageView().setMaxBitmapSize(1024);
        String string = getContext().getString(R.string.make_sure_the_full_question);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.binding.cropView.setGuideText(string, string, 1, true);
        this.binding.cropView.setOnCropChangeListener(new UCropView.OnCropChangeListener() { // from class: com.mathsolvenow.panda.ui.view.w0
            public final void onCropRectUpdated(RectF rectF) {
                MultiPhotoOcrUCropView.B(this.a, rectF);
            }
        });
        this.binding.cropView.getCropImageView().setTransformImageListener(new AnonymousClass2(rect));
    }

    public final void u() {
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.photo_crop_confirm_rotate);
        this.binding.cropView.rotateImage(90.0f);
        this.totalRotationDegrees = (this.totalRotationDegrees + 90.0f) % 360.0f;
    }

    public final void v() {
        MoreVipSelectDialog moreVipSelectDialog;
        final boolean zIsPlusUser = CacheUtil.INSTANCE.isPlusUser();
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Crop_Page_model_Switch_Click, MapsKt.mapOf(TuplesKt.to("state", zIsPlusUser ? FirebaseEvent.Params_Subscribed : FirebaseEvent.Params_Unsubscribed)));
        MoreVipSelectDialog.Companion companion = MoreVipSelectDialog.INSTANCE;
        String value = this.selectType;
        if (value == null) {
            value = MoreAIType.Solvely.getValue();
        }
        this.vipSelectDialog = companion.newInstance(value, this.enableMultiModel, new Function2() { // from class: com.mathsolvenow.panda.ui.view.z0
            public final Object invoke(Object obj, Object obj2) {
                return MultiPhotoOcrUCropView.w(zIsPlusUser, this, ((Boolean) obj).booleanValue(), (String) obj2);
            }
        }, new Function0() { // from class: com.mathsolvenow.panda.ui.view.a1
            public final Object invoke() {
                return MultiPhotoOcrUCropView.y();
            }
        }, new Function0() { // from class: com.mathsolvenow.panda.ui.view.b1
            public final Object invoke() {
                return MultiPhotoOcrUCropView.z(zIsPlusUser);
            }
        });
        if (!(getContext() instanceof AppCompatActivity) || (moreVipSelectDialog = this.vipSelectDialog) == null) {
            return;
        }
        AppCompatActivity context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        moreVipSelectDialog.show(context.getSupportFragmentManager(), "vipSelectDialog");
    }

    public /* synthetic */ MultiPhotoOcrUCropView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MultiPhotoOcrUCropView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        OcrUcropMultiPhotoViewBinding ocrUcropMultiPhotoViewBindingInflate = OcrUcropMultiPhotoViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(ocrUcropMultiPhotoViewBindingInflate, "inflate(...)");
        this.binding = ocrUcropMultiPhotoViewBindingInflate;
        this.mainHandler = new Handler(Looper.getMainLooper());
        SolveAIModelConfig solveAIModelConfig = SolveAIModelConfig.INSTANCE;
        boolean zShouldEnableMultiModelForNewSolve = solveAIModelConfig.shouldEnableMultiModelForNewSolve();
        this.enableMultiModel = zShouldEnableMultiModelForNewSolve;
        this.selectType = solveAIModelConfig.normalizeRememberedModel(Preferences.INSTANCE.getGlobal().getString(MoreAITypeKt.KEY_USER_SELECT_AI_TYPE, MoreAIType.Solvely.getValue()), zShouldEnableMultiModelForNewSolve);
        this.isVip = CacheUtil.INSTANCE.isPlusUser();
        AppCompatImageView appCompatImageView = ocrUcropMultiPhotoViewBindingInflate.btnClose;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "btnClose");
        ViewExtKt.clickNoRepeat$default(appCompatImageView, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.view.r0
            public final Object invoke(Object obj) {
                return MultiPhotoOcrUCropView.l(this.a, (View) obj);
            }
        }, 1, null);
        AppCompatImageView appCompatImageView2 = ocrUcropMultiPhotoViewBindingInflate.btnRotate;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "btnRotate");
        ViewExtKt.clickNoRepeat$default(appCompatImageView2, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.view.t0
            public final Object invoke(Object obj) {
                return MultiPhotoOcrUCropView.m(this.a, (View) obj);
            }
        }, 1, null);
        AutofitTextView autofitTextView = ocrUcropMultiPhotoViewBindingInflate.btnConfirm;
        Intrinsics.checkNotNullExpressionValue(autofitTextView, "btnConfirm");
        ViewExtKt.clickNoRepeat$default(autofitTextView, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.view.u0
            public final Object invoke(Object obj) {
                return MultiPhotoOcrUCropView.n(this.a, (View) obj);
            }
        }, 1, null);
        LinearLayout linearLayout = ocrUcropMultiPhotoViewBindingInflate.btnAddMore;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "btnAddMore");
        ViewExtKt.clickNoRepeat$default(linearLayout, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.view.v0
            public final Object invoke(Object obj) {
                return MultiPhotoOcrUCropView.o(this.a, (View) obj);
            }
        }, 1, null);
        LinearLayout linearLayout2 = ocrUcropMultiPhotoViewBindingInflate.bottomBar;
        Intrinsics.checkNotNullExpressionValue(linearLayout2, "bottomBar");
        EdgeToEdgeExtKt.applySystemBarsInsets$default(linearLayout2, false, false, false, true, false, false, false, 112, null);
        s();
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.view.MultiPhotoOcrUCropView$setViewData$2, reason: invalid class name */
    /* JADX INFO: compiled from: MultiPhotoOcrUCropView.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0014\u0010\u0004\u001a\u00020\u00032\n\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\nH\u0016¨\u0006\r"}, d2 = {"com/mathsolvenow/panda/ui/view/MultiPhotoOcrUCropView$setViewData$2", "Lcom/yalantis/ucrop/view/TransformImageView$TransformImageListener;", "onLoadComplete", "", "onLoadFailure", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onRotate", "currentAngle", "", "onScale", "currentScale", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass2 implements TransformImageView.TransformImageListener {
        public final /* synthetic */ RectF b;

        public AnonymousClass2(RectF rectF) {
            this.b = rectF;
        }

        public static final void b(MultiPhotoOcrUCropView multiPhotoOcrUCropView, RectF rectF) {
            int intrinsicWidth = multiPhotoOcrUCropView.binding.cropView.getCropImageView().getDrawable().getIntrinsicWidth();
            int intrinsicHeight = multiPhotoOcrUCropView.binding.cropView.getCropImageView().getDrawable().getIntrinsicHeight();
            LogUtils.INSTANCE.debugInfo("OCR识别", "viewWidth=" + multiPhotoOcrUCropView.binding.cropView.getCropImageView().getWidth() + ", viewHeight=" + multiPhotoOcrUCropView.binding.cropView.getCropImageView().getHeight() + ",imageWidth=" + intrinsicWidth + ", imageHeight=" + intrinsicHeight + ", rect=" + rectF);
            if (rectF.right == 0.0f) {
                multiPhotoOcrUCropView.binding.cropView.getOverlayView().setFreestyleCropMode(1);
            } else {
                multiPhotoOcrUCropView.binding.cropView.setExactCropRect(rectF);
            }
            multiPhotoOcrUCropView.binding.cropView.setGuideTextVisible(Boolean.TRUE);
        }

        public void onLoadComplete() {
            Handler handler = MultiPhotoOcrUCropView.this.mainHandler;
            final MultiPhotoOcrUCropView multiPhotoOcrUCropView = MultiPhotoOcrUCropView.this;
            final RectF rectF = this.b;
            handler.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.view.c1
                @Override // java.lang.Runnable
                public final void run() {
                    MultiPhotoOcrUCropView.AnonymousClass2.b(multiPhotoOcrUCropView, rectF);
                }
            });
        }

        public void onLoadFailure(Exception e) {
            Intrinsics.checkNotNullParameter(e, "e");
            LogUtils.INSTANCE.debugInfo("OCR识别", "加载失败:" + e);
        }

        public void onRotate(float currentAngle) {
        }

        public void onScale(float currentScale) {
        }
    }
}
