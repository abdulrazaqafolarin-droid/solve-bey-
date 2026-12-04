package com.mathsolvenow.panda.app.ad;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.SystemBarStyle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.gms.ads.MediaContent;
import com.google.android.gms.ads.nativead.NativeAd;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.ad.helper.NativeHistoryAdHelper;
import com.mathsolvenow.panda.app.util.AppConstantInfo;
import com.mathsolvenow.panda.databinding.ActivityNativeFullBinding;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NativeFullActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0003R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/mathsolvenow/panda/app/ad/NativeFullActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "", "s", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "keyCode", "Landroid/view/KeyEvent;", "event", "", "onKeyDown", "(ILandroid/view/KeyEvent;)Z", "onDestroy", "y", "w", "Lcom/google/android/gms/ads/nativead/NativeAd;", "nativeAd", TtmlNode.TAG_P, "(Lcom/google/android/gms/ads/nativead/NativeAd;)V", CampaignEx.JSON_KEY_AD_R, "", "a", "Ljava/lang/String;", "TAG", "Lcom/mathsolvenow/panda/databinding/ActivityNativeFullBinding;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/databinding/ActivityNativeFullBinding;", "mBinding", "", "c", "F", "videoDuration", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/Float;", "mediaAspectRatio", "Landroid/os/Handler;", "e", "Lkotlin/Lazy;", CampaignEx.JSON_KEY_AD_Q, "()Landroid/os/Handler;", "mHandler", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNativeFullActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NativeFullActivity.kt\ncom/mathsolvenow/panda/app/ad/NativeFullActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,153:1\n296#2:154\n254#2:155\n*S KotlinDebug\n*F\n+ 1 NativeFullActivity.kt\ncom/mathsolvenow/panda/app/ad/NativeFullActivity\n*L\n91#1:154\n82#1:155\n*E\n"})
public final class NativeFullActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public ActivityNativeFullBinding mBinding;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public Float mediaAspectRatio;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "NativeFullActivity";

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public float videoDuration = 5.0f;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy mHandler = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.q
        public final Object invoke() {
            return NativeFullActivity.u();
        }
    });

    private final void s() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.mathsolvenow.panda.app.ad.NativeFullActivity$initBackListener$1
            {
                super(true);
            }

            public void handleOnBackPressed() {
                ActivityNativeFullBinding activityNativeFullBinding = this.a.mBinding;
                if (activityNativeFullBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                    activityNativeFullBinding = null;
                }
                AppCompatImageView appCompatImageView = activityNativeFullBinding.ivClose;
                Intrinsics.checkNotNullExpressionValue(appCompatImageView, "ivClose");
                if (appCompatImageView.getVisibility() == 0) {
                    this.a.r();
                    this.a.finish();
                }
            }
        });
        ActivityNativeFullBinding activityNativeFullBinding = this.mBinding;
        if (activityNativeFullBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            activityNativeFullBinding = null;
        }
        activityNativeFullBinding.viewClose.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.app.ad.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NativeFullActivity.t(this.a, view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void t(NativeFullActivity nativeFullActivity, View view) {
        ActivityNativeFullBinding activityNativeFullBinding = nativeFullActivity.mBinding;
        if (activityNativeFullBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            activityNativeFullBinding = null;
        }
        AppCompatImageView appCompatImageView = activityNativeFullBinding.ivClose;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "ivClose");
        if (appCompatImageView.getVisibility() == 0) {
            nativeFullActivity.r();
            nativeFullActivity.finish();
        }
    }

    public static final Handler u() {
        return new Handler(Looper.getMainLooper());
    }

    public static final WindowInsetsCompat v(View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, "v");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
        return windowInsetsCompat;
    }

    public static final void x(NativeFullActivity nativeFullActivity, View view) {
        LogUtils.INSTANCE.debugInfo(nativeFullActivity.TAG, "原生广告被点击");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void z(NativeFullActivity nativeFullActivity) {
        try {
            if (nativeFullActivity.isDestroyed() || nativeFullActivity.isFinishing()) {
                return;
            }
            ActivityNativeFullBinding activityNativeFullBinding = nativeFullActivity.mBinding;
            if (activityNativeFullBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                activityNativeFullBinding = null;
            }
            activityNativeFullBinding.ivClose.setVisibility(0);
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(nativeFullActivity.TAG, "倒计时回调执行异常: " + e.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(savedInstanceState);
        ActivityNativeFullBinding activityNativeFullBinding = null;
        EdgeToEdge.enable$default(this, (SystemBarStyle) null, (SystemBarStyle) null, 3, (Object) null);
        ActivityNativeFullBinding activityNativeFullBindingInflate = ActivityNativeFullBinding.inflate(getLayoutInflater());
        this.mBinding = activityNativeFullBindingInflate;
        if (activityNativeFullBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            activityNativeFullBindingInflate = null;
        }
        setContentView(activityNativeFullBindingInflate.getRoot());
        ActivityNativeFullBinding activityNativeFullBinding2 = this.mBinding;
        if (activityNativeFullBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
        } else {
            activityNativeFullBinding = activityNativeFullBinding2;
        }
        ViewCompat.setOnApplyWindowInsetsListener(activityNativeFullBinding.getRoot(), new OnApplyWindowInsetsListener() { // from class: com.mathsolvenow.panda.app.ad.p
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return NativeFullActivity.v(view, windowInsetsCompat);
            }
        });
        s();
        w();
    }

    public void onDestroy() {
        ActivityNativeFullBinding activityNativeFullBinding = null;
        q().removeCallbacksAndMessages(null);
        ActivityNativeFullBinding activityNativeFullBinding2 = this.mBinding;
        if (activityNativeFullBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
        } else {
            activityNativeFullBinding = activityNativeFullBinding2;
        }
        activityNativeFullBinding.template.destroyNativeAd();
        super.onDestroy();
    }

    public boolean onKeyDown(int keyCode, @Nullable KeyEvent event) {
        LogUtils.INSTANCE.debugInfo(this.TAG, "onKeyDown 调用");
        ActivityNativeFullBinding activityNativeFullBinding = this.mBinding;
        if (activityNativeFullBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            activityNativeFullBinding = null;
        }
        AppCompatImageView appCompatImageView = activityNativeFullBinding.ivClose;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "ivClose");
        if (appCompatImageView.getVisibility() == 8) {
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    public final void p(NativeAd nativeAd) {
        MediaContent mediaContent = nativeAd.getMediaContent();
        if (mediaContent != null) {
            this.mediaAspectRatio = Float.valueOf(mediaContent.getAspectRatio());
            if (mediaContent.hasVideoContent() && mediaContent.getDuration() < this.videoDuration) {
                this.videoDuration = mediaContent.getDuration();
            }
            LogUtils.INSTANCE.debugInfo(this.TAG, "获取广告媒体信息，mediaAspectRatio:" + this.mediaAspectRatio + " videoDuration:" + this.videoDuration + " ");
        }
    }

    public final Handler q() {
        return (Handler) this.mHandler.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r() {
        if (isDestroyed()) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "Activity已销毁，跳过handleAdClose");
        } else {
            NativeHistoryAdHelper.INSTANCE.getAd().handleAdClosed();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w() {
        NativeHistoryAdHelper nativeHistoryAdHelper = NativeHistoryAdHelper.INSTANCE;
        NativeAd currentAd = nativeHistoryAdHelper.getAd().getCurrentAd();
        if (currentAd == null) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "原生广告为空，关闭Activity");
            nativeHistoryAdHelper.getAd().handleAdShowFail();
            finish();
            return;
        }
        ActivityNativeFullBinding activityNativeFullBinding = this.mBinding;
        ActivityNativeFullBinding activityNativeFullBinding2 = null;
        if (activityNativeFullBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            activityNativeFullBinding = null;
        }
        activityNativeFullBinding.template.setNativeAd(currentAd);
        LogUtils.INSTANCE.debugInfo(this.TAG, "原生广告设置成功");
        ActivityNativeFullBinding activityNativeFullBinding3 = this.mBinding;
        if (activityNativeFullBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
        } else {
            activityNativeFullBinding2 = activityNativeFullBinding3;
        }
        activityNativeFullBinding2.template.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.app.ad.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NativeFullActivity.x(this.a, view);
            }
        });
        p(currentAd);
        y();
    }

    public final void y() {
        this.videoDuration = AppConstantInfo.INSTANCE.isDebug() ? 0.0f : this.videoDuration;
        q().postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.app.ad.t
            @Override // java.lang.Runnable
            public final void run() {
                NativeFullActivity.z(this.a);
            }
        }, (long) (this.videoDuration * 1000));
    }
}
