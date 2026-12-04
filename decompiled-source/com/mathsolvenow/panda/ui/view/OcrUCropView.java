package com.mathsolvenow.panda.ui.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.StringUtils;
import com.hjq.shape.layout.ShapeFrameLayout;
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
import com.mathsolvenow.panda.preference.IPreferences;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.dialog.MoreVipSelectDialog;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OcrUCropView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 j2\u00020\u0001:\u0002jkB\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\nJ\u000f\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\nJ\u000f\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\nJ\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\nJ)\u0010\u0018\u001a\u00020\b2\u001a\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u000b¢\u0006\u0004\b%\u0010&J\u001b\u0010(\u001a\u00020\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0'¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u000b¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\bH\u0014¢\u0006\u0004\b,\u0010\nR\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010>\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00103R\u0014\u0010@\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u00103R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010F\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u00107R\u0014\u0010H\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u00103R\u0014\u0010J\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u00107R\u0014\u0010L\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u00103R\u0016\u0010P\u001a\u00020M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010V\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010UR*\u0010X\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010WR\u0018\u0010[\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010ZR\u0014\u0010\\\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010UR\u0016\u0010_\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010UR\u0016\u0010*\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010UR\u001e\u0010b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR$\u0010\u0017\u001a\u0004\u0018\u00010c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010i¨\u0006l"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/OcrUCropView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", CampaignEx.JSON_KEY_AD_Q, "()V", "", "isVip", "", "type", "y", "(ZLjava/lang/String;)V", "t", "s", TtmlNode.TAG_P, "o", "n", "Lkotlin/Function2;", "callback", "setOnAISelectCallback", "(Lkotlin/jvm/functions/Function2;)V", "Landroid/net/Uri;", "inputUri", "outputUri", "Landroid/graphics/RectF;", "rect", "setViewData", "(Landroid/net/Uri;Landroid/net/Uri;Landroid/graphics/RectF;)V", "isBuy", "setBuyStatus", "(Ljava/lang/Boolean;)V", "locked", "setMultiplePhotoLocked", "(Z)V", "Lkotlin/Function0;", "setOnLockedClickCallback", "(Lkotlin/jvm/functions/Function0;)V", "isMultiplePhotoLocked", "()Z", "onDetachedFromWindow", "Lcom/yalantis/ucrop/view/UCropView;", "a", "Lcom/yalantis/ucrop/view/UCropView;", "uCropView", "Landroid/view/View;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/view/View;", "btnCancel", "Landroid/widget/TextView;", "c", "Landroid/widget/TextView;", "btnConfirm", "Lcom/hjq/shape/layout/ShapeFrameLayout;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/hjq/shape/layout/ShapeFrameLayout;", "layoutConfirm", "e", "btnRotate", "f", "layoutMoreAI", "Landroidx/appcompat/widget/AppCompatImageView;", "g", "Landroidx/appcompat/widget/AppCompatImageView;", "ivAIType", "h", "tvAIType", "i", "layoutPro", "j", "tvLimitTip", CampaignEx.JSON_KEY_AD_K, "bottomBar", "", "l", "F", "totalRotationDegrees", "Landroid/os/Handler;", "m", "Landroid/os/Handler;", "mainHandler", "Z", "isUploadFireBase", "Lkotlin/jvm/functions/Function2;", "onAISelectCallback", "Lcom/mathsolvenow/panda/ui/dialog/MoreVipSelectDialog;", "Lcom/mathsolvenow/panda/ui/dialog/MoreVipSelectDialog;", "vipSelectDialog", "enableMultiModel", CampaignEx.JSON_KEY_AD_R, "Ljava/lang/String;", MoreVipSelectDialog.ARGUMENT_SELECT_TYPE, "u", "Lkotlin/jvm/functions/Function0;", "onLockedClickCallback", "Lcom/mathsolvenow/panda/ui/view/OcrUCropView$Callback;", "v", "Lcom/mathsolvenow/panda/ui/view/OcrUCropView$Callback;", "getCallback", "()Lcom/mathsolvenow/panda/ui/view/OcrUCropView$Callback;", "setCallback", "(Lcom/mathsolvenow/panda/ui/view/OcrUCropView$Callback;)V", "Companion", "Callback", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOcrUCropView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OcrUCropView.kt\ncom/mathsolvenow/panda/ui/view/OcrUCropView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,406:1\n256#2,2:407\n256#2,2:409\n256#2,2:411\n256#2,2:413\n256#2,2:415\n256#2,2:417\n256#2,2:419\n256#2,2:421\n*S KotlinDebug\n*F\n+ 1 OcrUCropView.kt\ncom/mathsolvenow/panda/ui/view/OcrUCropView\n*L\n119#1:407,2\n129#1:409,2\n157#1:411,2\n363#1:413,2\n368#1:415,2\n377#1:417,2\n379#1:419,2\n365#1:421,2\n*E\n"})
public final class OcrUCropView extends FrameLayout {

    @NotNull
    public static final String CROP_LAST_NAME = "_crop.jpg";

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final UCropView uCropView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final View btnCancel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final TextView btnConfirm;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ShapeFrameLayout layoutConfirm;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final View btnRotate;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final View layoutMoreAI;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final AppCompatImageView ivAIType;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final TextView tvAIType;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final View layoutPro;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final TextView tvLimitTip;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final View bottomBar;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public float totalRotationDegrees;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Handler mainHandler;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean isUploadFireBase;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @Nullable
    public Function2<? super Boolean, ? super String, Unit> onAISelectCallback;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @Nullable
    public MoreVipSelectDialog vipSelectDialog;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final boolean enableMultiModel;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    public String selectType;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public boolean isVip;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public boolean isMultiplePhotoLocked;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onLockedClickCallback;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @Nullable
    public Callback callback;

    /* JADX INFO: compiled from: OcrUCropView.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/OcrUCropView$Callback;", "", "onConfirmCrop", "", "cropPath", "", "onConfirmCropFail", "t", "", "onCancel", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Callback {
        void onCancel();

        void onConfirmCrop(@Nullable String cropPath);

        void onConfirmCropFail(@NotNull Throwable t);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public OcrUCropView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static final Unit k(OcrUCropView ocrUCropView, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        ocrUCropView.o();
        return Unit.INSTANCE;
    }

    public static final Unit l(OcrUCropView ocrUCropView, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        ocrUCropView.p();
        return Unit.INSTANCE;
    }

    public static final Unit m(OcrUCropView ocrUCropView, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        ocrUCropView.s();
        return Unit.INSTANCE;
    }

    public static final Unit r(OcrUCropView ocrUCropView, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        ocrUCropView.t();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setMultiplePhotoLocked$lambda$9(OcrUCropView ocrUCropView) {
        ocrUCropView.tvLimitTip.setVisibility(8);
    }

    public static final Unit u(boolean z, final OcrUCropView ocrUCropView, boolean z2, String str) {
        Intrinsics.checkNotNullParameter(str, "type");
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Model_List_Select_Click, MapsKt.mapOf(new Pair[]{TuplesKt.to("state", z ? FirebaseEvent.Params_Subscribed : FirebaseEvent.Params_Unsubscribed), TuplesKt.to("modelName", str)}));
        ocrUCropView.y(z2, str);
        if (z2 || Intrinsics.areEqual(str, MoreAIType.Solvely.getValue())) {
            ocrUCropView.selectType = str;
            Preferences.INSTANCE.getGlobal().putString(MoreAITypeKt.KEY_USER_SELECT_AI_TYPE, str);
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.ui.view.m1
                @Override // java.lang.Runnable
                public final void run() {
                    OcrUCropView.v(this.a);
                }
            }, 500L);
        }
        Function2<? super Boolean, ? super String, Unit> function2 = ocrUCropView.onAISelectCallback;
        if (function2 != null) {
            function2.invoke(Boolean.valueOf(z2), str);
        }
        return Unit.INSTANCE;
    }

    public static final void v(OcrUCropView ocrUCropView) {
        MoreVipSelectDialog moreVipSelectDialog = ocrUCropView.vipSelectDialog;
        if (moreVipSelectDialog != null) {
            moreVipSelectDialog.dismiss();
        }
        ocrUCropView.vipSelectDialog = null;
    }

    public static final Unit w() {
        return Unit.INSTANCE;
    }

    public static final Unit x(boolean z) {
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Model_List_Select_Show, MapsKt.mapOf(TuplesKt.to("state", z ? FirebaseEvent.Params_Subscribed : FirebaseEvent.Params_Unsubscribed)));
        return Unit.INSTANCE;
    }

    public static final void z(OcrUCropView ocrUCropView, RectF rectF) {
        if (ocrUCropView.isUploadFireBase) {
            return;
        }
        ocrUCropView.isUploadFireBase = true;
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.photo_crop_confirm_click_crop);
    }

    @Nullable
    public final Callback getCallback() {
        return this.callback;
    }

    /* JADX INFO: renamed from: isMultiplePhotoLocked, reason: from getter */
    public final boolean getIsMultiplePhotoLocked() {
        return this.isMultiplePhotoLocked;
    }

    public final void n() {
        this.uCropView.getCropImageView().cropAndSaveImage(Bitmap.CompressFormat.JPEG, 90, new BitmapCropCallback() { // from class: com.mathsolvenow.panda.ui.view.OcrUCropView$cropBitmap$1
            public void onBitmapCropped(Uri resultUri, int offsetX, int offsetY, int imageWidth, int imageHeight) {
                Intrinsics.checkNotNullParameter(resultUri, "resultUri");
                OcrUCropView.Callback callback = this.a.getCallback();
                if (callback != null) {
                    callback.onConfirmCrop(resultUri.getPath());
                }
                LogUtils.INSTANCE.debugInfo("OCR识别", "裁剪完成:" + resultUri.getPath());
            }

            public void onCropFailure(Throwable t) {
                Intrinsics.checkNotNullParameter(t, "t");
                OcrUCropView.Callback callback = this.a.getCallback();
                if (callback != null) {
                    callback.onConfirmCropFail(t);
                }
                LogUtils.INSTANCE.debugInfo("OCR识别", "裁剪失败:" + t);
            }
        });
    }

    public final void o() {
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.photo_crop_confirm_cancel);
        Callback callback = this.callback;
        if (callback != null) {
            callback.onCancel();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.mainHandler.removeCallbacksAndMessages(null);
        super.onDetachedFromWindow();
    }

    public final void p() {
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.photo_crop_confirm_click, MapsKt.mapOf(TuplesKt.to("isTryMultiplePhoto", Boolean.valueOf(!this.isMultiplePhotoLocked))));
        if (!this.isMultiplePhotoLocked) {
            n();
            return;
        }
        Function0<Unit> function0 = this.onLockedClickCallback;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void q() {
        IPreferences global = Preferences.INSTANCE.getGlobal();
        String value = this.selectType;
        if (value == null) {
            value = MoreAIType.Solvely.getValue();
        }
        global.putString(MoreAITypeKt.KEY_USER_SELECT_AI_TYPE, value);
        this.layoutMoreAI.setVisibility(0);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Crop_Page_model_Switch_Show, MapsKt.mapOf(TuplesKt.to("state", this.isVip ? FirebaseEvent.Params_Subscribed : FirebaseEvent.Params_Unsubscribed)));
        ViewExtKt.clickNoRepeat$default(this.layoutMoreAI, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.view.i1
            public final Object invoke(Object obj) {
                return OcrUCropView.r(this.a, (View) obj);
            }
        }, 1, null);
        boolean z = this.isVip;
        String value2 = this.selectType;
        if (value2 == null) {
            value2 = MoreAIType.Solvely.getValue();
        }
        y(z, value2);
    }

    public final void s() {
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.photo_crop_confirm_rotate);
        this.uCropView.rotateImage(90.0f);
        this.totalRotationDegrees = (this.totalRotationDegrees + 90.0f) % 360.0f;
    }

    public final void setBuyStatus(@Nullable Boolean isBuy) {
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(isBuy, bool) && this.vipSelectDialog != null && !TextUtils.isEmpty(this.selectType)) {
            this.layoutPro.setVisibility(8);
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
        LogUtils.INSTANCE.debugInfo("OcrUCropView", "设置整页拍限制状态: locked=" + locked);
        if (!locked) {
            this.tvLimitTip.setVisibility(8);
            this.layoutMoreAI.setVisibility(0);
            this.btnConfirm.setText(getContext().getString(R.string.solve));
            this.layoutConfirm.getShapeDrawableBuilder().setSolidColor(ContextCompat.getColor(getContext(), R.color.c_00c2ff)).intoBackground();
            this.btnConfirm.setTextColor(ContextCompat.getColor(getContext(), android.R.color.white));
            return;
        }
        this.tvLimitTip.setVisibility(0);
        this.tvLimitTip.postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.ui.view.d1
            @Override // java.lang.Runnable
            public final void run() {
                OcrUCropView.setMultiplePhotoLocked$lambda$9(this.a);
            }
        }, 3000L);
        this.layoutMoreAI.setVisibility(8);
        this.btnConfirm.setText(getContext().getString(R.string.unlock_unlimited));
        this.layoutConfirm.getShapeDrawableBuilder().setSolidColor(ContextCompat.getColor(getContext(), R.color.c_FFCE4F)).intoBackground();
        this.btnConfirm.setTextColor(ContextCompat.getColor(getContext(), R.color.c_111111));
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
        this.uCropView.getCropImageView().setImageUri(inputUri, outputUri);
        this.uCropView.getCropImageView().setScaleEnabled(true);
        this.uCropView.getCropImageView().setRotateEnabled(false);
        this.uCropView.getOverlayView().setCenterDragEnabled(true);
        this.uCropView.getOverlayView().setShowCropGrid(false);
        this.uCropView.getOverlayView().setDimmedColor(ColorUtils.getColor(R.color.c_80111111));
        this.uCropView.getCropImageView().setMaxBitmapSize(1024);
        this.uCropView.setOnCropChangeListener(new UCropView.OnCropChangeListener() { // from class: com.mathsolvenow.panda.ui.view.e1
            public final void onCropRectUpdated(RectF rectF) {
                OcrUCropView.z(this.a, rectF);
            }
        });
        this.uCropView.getCropImageView().setTransformImageListener(new AnonymousClass2(rect));
    }

    public final void t() {
        MoreVipSelectDialog moreVipSelectDialog;
        final boolean zIsPlusUser = CacheUtil.INSTANCE.isPlusUser();
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Crop_Page_model_Switch_Click, MapsKt.mapOf(TuplesKt.to("state", zIsPlusUser ? FirebaseEvent.Params_Subscribed : FirebaseEvent.Params_Unsubscribed)));
        MoreVipSelectDialog.Companion companion = MoreVipSelectDialog.INSTANCE;
        String value = this.selectType;
        if (value == null) {
            value = MoreAIType.Solvely.getValue();
        }
        this.vipSelectDialog = companion.newInstance(value, this.enableMultiModel, new Function2() { // from class: com.mathsolvenow.panda.ui.view.j1
            public final Object invoke(Object obj, Object obj2) {
                return OcrUCropView.u(zIsPlusUser, this, ((Boolean) obj).booleanValue(), (String) obj2);
            }
        }, new Function0() { // from class: com.mathsolvenow.panda.ui.view.k1
            public final Object invoke() {
                return OcrUCropView.w();
            }
        }, new Function0() { // from class: com.mathsolvenow.panda.ui.view.l1
            public final Object invoke() {
                return OcrUCropView.x(zIsPlusUser);
            }
        });
        if (!(getContext() instanceof AppCompatActivity) || (moreVipSelectDialog = this.vipSelectDialog) == null) {
            return;
        }
        AppCompatActivity context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        moreVipSelectDialog.show(context.getSupportFragmentManager(), "vipSelectDialog");
    }

    public final void y(boolean isVip, String type) {
        if (!isVip) {
            this.layoutPro.setVisibility(0);
            this.ivAIType.setImageDrawable(ContextCompat.getDrawable(getContext(), R.mipmap.ic_more_ai_solve));
            this.tvAIType.setText(ContextCompat.getString(getContext(), R.string.fast_answer));
            return;
        }
        this.layoutPro.setVisibility(8);
        if (Intrinsics.areEqual(type, MoreAIType.Solvely.getValue())) {
            this.ivAIType.setImageDrawable(ContextCompat.getDrawable(getContext(), R.mipmap.ic_more_ai_solve));
            this.tvAIType.setText(ContextCompat.getString(getContext(), R.string.fast_answer));
            return;
        }
        if (Intrinsics.areEqual(type, MoreAIType.MultiModel.getValue())) {
            this.ivAIType.setImageDrawable(ContextCompat.getDrawable(getContext(), R.mipmap.ic_solve_model_multi_model));
            this.tvAIType.setText(ContextCompat.getString(getContext(), R.string.mode_name_2));
            return;
        }
        if (Intrinsics.areEqual(type, MoreAIType.Google.getValue())) {
            this.ivAIType.setImageDrawable(ContextCompat.getDrawable(getContext(), R.mipmap.ic_google));
            this.tvAIType.setText(ContextCompat.getString(getContext(), R.string.gemini_pro));
        } else if (Intrinsics.areEqual(type, MoreAIType.GPT.getValue())) {
            this.ivAIType.setImageDrawable(ContextCompat.getDrawable(getContext(), R.mipmap.ic_gpt_white));
            this.tvAIType.setText(ContextCompat.getString(getContext(), R.string.gpt_5_pro));
        } else if (Intrinsics.areEqual(type, MoreAIType.Claude.getValue())) {
            this.ivAIType.setImageDrawable(ContextCompat.getDrawable(getContext(), R.mipmap.ic_claude));
            this.tvAIType.setText(ContextCompat.getString(getContext(), R.string.claude_max));
        }
    }

    public /* synthetic */ OcrUCropView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OcrUCropView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mainHandler = new Handler(Looper.getMainLooper());
        SolveAIModelConfig solveAIModelConfig = SolveAIModelConfig.INSTANCE;
        boolean zShouldEnableMultiModelForNewSolve = solveAIModelConfig.shouldEnableMultiModelForNewSolve();
        this.enableMultiModel = zShouldEnableMultiModelForNewSolve;
        this.selectType = solveAIModelConfig.normalizeRememberedModel(Preferences.INSTANCE.getGlobal().getString(MoreAITypeKt.KEY_USER_SELECT_AI_TYPE, MoreAIType.Solvely.getValue()), zShouldEnableMultiModelForNewSolve);
        this.isVip = CacheUtil.INSTANCE.isPlusUser();
        View.inflate(context, R.layout.ocr_ucrop_view, this);
        this.uCropView = findViewById(R.id.cropView);
        View viewFindViewById = findViewById(R.id.btn_cancel);
        this.btnCancel = viewFindViewById;
        TextView textView = (TextView) findViewById(R.id.btn_confirm);
        this.btnConfirm = textView;
        this.layoutConfirm = findViewById(R.id.layoutConfirm);
        View viewFindViewById2 = findViewById(R.id.btn_rotate);
        this.btnRotate = viewFindViewById2;
        this.layoutMoreAI = findViewById(R.id.layoutMoreAI);
        this.ivAIType = findViewById(R.id.ivAIType);
        this.tvAIType = (TextView) findViewById(R.id.tvAIType);
        this.layoutPro = findViewById(R.id.layoutPro);
        this.tvLimitTip = (TextView) findViewById(R.id.tvLimitTip);
        View viewFindViewById3 = findViewById(R.id.bottom_bar);
        this.bottomBar = viewFindViewById3;
        ViewExtKt.clickNoRepeat$default(viewFindViewById, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.view.f1
            public final Object invoke(Object obj) {
                return OcrUCropView.k(this.a, (View) obj);
            }
        }, 1, null);
        ViewExtKt.clickNoRepeat$default(textView, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.view.g1
            public final Object invoke(Object obj) {
                return OcrUCropView.l(this.a, (View) obj);
            }
        }, 1, null);
        ViewExtKt.clickNoRepeat$default(viewFindViewById2, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.view.h1
            public final Object invoke(Object obj) {
                return OcrUCropView.m(this.a, (View) obj);
            }
        }, 1, null);
        EdgeToEdgeExtKt.applySystemBarsInsets$default(viewFindViewById3, false, false, false, true, false, false, false, 112, null);
        q();
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.view.OcrUCropView$setViewData$2, reason: invalid class name */
    /* JADX INFO: compiled from: OcrUCropView.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0014\u0010\u0004\u001a\u00020\u00032\n\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\nH\u0016¨\u0006\r"}, d2 = {"com/mathsolvenow/panda/ui/view/OcrUCropView$setViewData$2", "Lcom/yalantis/ucrop/view/TransformImageView$TransformImageListener;", "onLoadComplete", "", "onLoadFailure", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onRotate", "currentAngle", "", "onScale", "currentScale", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass2 implements TransformImageView.TransformImageListener {
        public final /* synthetic */ RectF b;

        public AnonymousClass2(RectF rectF) {
            this.b = rectF;
        }

        public static final void b(OcrUCropView ocrUCropView, RectF rectF) {
            int intrinsicWidth = ocrUCropView.uCropView.getCropImageView().getDrawable().getIntrinsicWidth();
            int intrinsicHeight = ocrUCropView.uCropView.getCropImageView().getDrawable().getIntrinsicHeight();
            LogUtils.INSTANCE.debugInfo("OCR识别", "viewWidth=" + ocrUCropView.uCropView.getCropImageView().getWidth() + ", viewWidth=" + ocrUCropView.uCropView.getCropImageView().getHeight() + ",imageWidth=" + intrinsicWidth + ", imageHeight=" + intrinsicHeight + ", rect=" + rectF);
            if (rectF.right == 0.0f) {
                ocrUCropView.uCropView.getOverlayView().setFreestyleCropMode(1);
            } else {
                ocrUCropView.uCropView.setExactCropRect(rectF);
            }
            ocrUCropView.uCropView.setGuideTextVisible(Boolean.TRUE);
            ocrUCropView.uCropView.setGuideText(StringUtils.getString(R.string.make_sure_the_full_question), StringUtils.getString(R.string.make_sure_the_full_question), true);
        }

        public void onLoadComplete() {
            Handler handler = OcrUCropView.this.mainHandler;
            final OcrUCropView ocrUCropView = OcrUCropView.this;
            final RectF rectF = this.b;
            handler.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.view.n1
                @Override // java.lang.Runnable
                public final void run() {
                    OcrUCropView.AnonymousClass2.b(ocrUCropView, rectF);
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
