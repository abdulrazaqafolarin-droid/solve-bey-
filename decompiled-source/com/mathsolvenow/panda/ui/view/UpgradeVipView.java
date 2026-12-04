package com.mathsolvenow.panda.ui.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.blankj.utilcode.util.StringUtils;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.databinding.ViewUpgradeVipBinding;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UpgradeVipView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/UpgradeVipView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", MimeTypes.BASE_TYPE_TEXT, "", "setText", "(Ljava/lang/String;)V", "setButtonText", "", "visible", "setBannerVisibility", "(Z)V", "f", "()V", "Landroid/widget/TextView;", "textView", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/widget/TextView;)V", "Lcom/mathsolvenow/panda/databinding/ViewUpgradeVipBinding;", "a", "Lcom/mathsolvenow/panda/databinding/ViewUpgradeVipBinding;", "binding", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/Lazy;", "getGradientColors", "()[I", "gradientColors", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpgradeVipView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ViewUpgradeVipBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy gradientColors;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public UpgradeVipView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final int[] e(Context context) {
        return new int[]{ContextCompat.getColor(context, 2131100697), ContextCompat.getColor(context, 2131100696)};
    }

    private final int[] getGradientColors() {
        return (int[]) this.gradientColors.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setText$lambda$2(UpgradeVipView upgradeVipView) {
        TextView textView = upgradeVipView.binding.tvUpgradeText;
        Intrinsics.checkNotNullExpressionValue(textView, "tvUpgradeText");
        upgradeVipView.d(textView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupGradientText$lambda$0(UpgradeVipView upgradeVipView) {
        TextView textView = upgradeVipView.binding.tvUpgradeText;
        Intrinsics.checkNotNullExpressionValue(textView, "tvUpgradeText");
        upgradeVipView.d(textView);
    }

    public final void d(TextView textView) {
        TextPaint paint = textView.getPaint();
        paint.setShader(new LinearGradient(0.0f, 0.0f, paint.measureText(textView.getText().toString()), 0.0f, getGradientColors(), (float[]) null, Shader.TileMode.CLAMP));
        textView.invalidate();
    }

    @SuppressLint({"SetTextI18n"})
    public final void f() {
        this.binding.tvUpgradeText.setText(StringUtils.getString(R.string.no_ads_and_higher_accuracy) + "?");
        this.binding.tvUpgradeText.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.view.x2
            @Override // java.lang.Runnable
            public final void run() {
                UpgradeVipView.setupGradientText$lambda$0(this.a);
            }
        });
    }

    public final void setBannerVisibility(boolean visible) {
        setVisibility(visible ? 0 : 8);
    }

    public final void setButtonText(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, MimeTypes.BASE_TYPE_TEXT);
        this.binding.btnUpgrade.setText(text);
    }

    public final void setText(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, MimeTypes.BASE_TYPE_TEXT);
        this.binding.tvUpgradeText.setText(text);
        this.binding.tvUpgradeText.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.view.v2
            @Override // java.lang.Runnable
            public final void run() {
                UpgradeVipView.setText$lambda$2(this.a);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public UpgradeVipView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ UpgradeVipView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public UpgradeVipView(@NotNull final Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewUpgradeVipBinding viewUpgradeVipBindingInflate = ViewUpgradeVipBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewUpgradeVipBindingInflate, "inflate(...)");
        this.binding = viewUpgradeVipBindingInflate;
        f();
        this.gradientColors = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.view.w2
            public final Object invoke() {
                return UpgradeVipView.e(context);
            }
        });
    }
}
