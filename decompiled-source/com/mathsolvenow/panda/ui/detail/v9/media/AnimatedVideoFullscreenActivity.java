package com.mathsolvenow.panda.ui.detail.v9.media;

import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.VideoView;
import androidx.appcompat.app.AppCompatActivity;
import com.mathsolvenow.libbase.ext.view.EdgeToEdgeExtKt;
import com.mathsolvenow.panda.databinding.ActivityAnimatedVideoFullscreenBinding;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AnimatedVideoFullscreenActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000b\u0010\u0003R\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/media/AnimatedVideoFullscreenActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onPause", "onResume", "onDestroy", "", "a", "Lkotlin/Lazy;", "o", "()Ljava/lang/String;", "videoUrl", "Lcom/mathsolvenow/panda/databinding/ActivityAnimatedVideoFullscreenBinding;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/databinding/ActivityAnimatedVideoFullscreenBinding;", "binding", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnimatedVideoFullscreenActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy videoUrl = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.d
        public final Object invoke() {
            return AnimatedVideoFullscreenActivity.s(this.a);
        }
    });

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public ActivityAnimatedVideoFullscreenBinding binding;

    /* JADX INFO: compiled from: AnimatedVideoFullscreenActivity.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/media/AnimatedVideoFullscreenActivity$Companion;", "", "<init>", "()V", "EXTRA_VIDEO_URL", "", "start", "", "context", "Landroid/content/Context;", "videoUrl", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void start(@NotNull Context context, @NotNull String videoUrl) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
            if (StringsKt.isBlank(videoUrl)) {
                return;
            }
            Intent intent = new Intent(context, (Class<?>) AnimatedVideoFullscreenActivity.class);
            intent.putExtra(CampaignEx.JSON_KEY_VIDEO_URL, videoUrl);
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    private final String o() {
        return (String) this.videoUrl.getValue();
    }

    public static final void p(VideoView videoView, MediaPlayer mediaPlayer) {
        mediaPlayer.setLooping(true);
        mediaPlayer.setVolume(0.0f, 0.0f);
        videoView.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean q(AnimatedVideoFullscreenActivity animatedVideoFullscreenActivity, MediaPlayer mediaPlayer, int i, int i2) {
        animatedVideoFullscreenActivity.finish();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void r(AnimatedVideoFullscreenActivity animatedVideoFullscreenActivity, View view) {
        animatedVideoFullscreenActivity.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String s(AnimatedVideoFullscreenActivity animatedVideoFullscreenActivity) {
        String stringExtra = animatedVideoFullscreenActivity.getIntent().getStringExtra(CampaignEx.JSON_KEY_VIDEO_URL);
        return stringExtra == null ? "" : stringExtra;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(savedInstanceState);
        if (StringsKt.isBlank(o())) {
            finish();
            return;
        }
        setRequestedOrientation(6);
        EdgeToEdgeExtKt.hideSystemBars(this);
        ActivityAnimatedVideoFullscreenBinding activityAnimatedVideoFullscreenBindingInflate = ActivityAnimatedVideoFullscreenBinding.inflate(getLayoutInflater());
        this.binding = activityAnimatedVideoFullscreenBindingInflate;
        ActivityAnimatedVideoFullscreenBinding activityAnimatedVideoFullscreenBinding = null;
        if (activityAnimatedVideoFullscreenBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAnimatedVideoFullscreenBindingInflate = null;
        }
        setContentView(activityAnimatedVideoFullscreenBindingInflate.getRoot());
        ActivityAnimatedVideoFullscreenBinding activityAnimatedVideoFullscreenBinding2 = this.binding;
        if (activityAnimatedVideoFullscreenBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAnimatedVideoFullscreenBinding2 = null;
        }
        final VideoView videoView = activityAnimatedVideoFullscreenBinding2.videoView;
        videoView.setVideoURI(Uri.parse(o()));
        videoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.a
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) {
                AnimatedVideoFullscreenActivity.p(videoView, mediaPlayer);
            }
        });
        videoView.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.b
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                return AnimatedVideoFullscreenActivity.q(this.a, mediaPlayer, i, i2);
            }
        });
        ActivityAnimatedVideoFullscreenBinding activityAnimatedVideoFullscreenBinding3 = this.binding;
        if (activityAnimatedVideoFullscreenBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAnimatedVideoFullscreenBinding3 = null;
        }
        activityAnimatedVideoFullscreenBinding3.btnClose.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnimatedVideoFullscreenActivity.r(this.a, view);
            }
        });
        ActivityAnimatedVideoFullscreenBinding activityAnimatedVideoFullscreenBinding4 = this.binding;
        if (activityAnimatedVideoFullscreenBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityAnimatedVideoFullscreenBinding = activityAnimatedVideoFullscreenBinding4;
        }
        activityAnimatedVideoFullscreenBinding.btnClose.bringToFront();
    }

    public void onDestroy() {
        ActivityAnimatedVideoFullscreenBinding activityAnimatedVideoFullscreenBinding = this.binding;
        if (activityAnimatedVideoFullscreenBinding != null) {
            if (activityAnimatedVideoFullscreenBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityAnimatedVideoFullscreenBinding = null;
            }
            activityAnimatedVideoFullscreenBinding.videoView.stopPlayback();
        }
        super.onDestroy();
    }

    public void onPause() {
        super/*androidx.fragment.app.FragmentActivity*/.onPause();
        ActivityAnimatedVideoFullscreenBinding activityAnimatedVideoFullscreenBinding = this.binding;
        if (activityAnimatedVideoFullscreenBinding != null) {
            if (activityAnimatedVideoFullscreenBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityAnimatedVideoFullscreenBinding = null;
            }
            activityAnimatedVideoFullscreenBinding.videoView.pause();
        }
    }

    public void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        ActivityAnimatedVideoFullscreenBinding activityAnimatedVideoFullscreenBinding = this.binding;
        if (activityAnimatedVideoFullscreenBinding != null) {
            if (activityAnimatedVideoFullscreenBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityAnimatedVideoFullscreenBinding = null;
            }
            activityAnimatedVideoFullscreenBinding.videoView.start();
        }
    }
}
