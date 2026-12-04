package com.mathsolvenow.panda.ui.welcome;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.splashscreen.SplashScreen;
import com.blankj.utilcode.util.LanguageUtils;
import com.mathsolvenow.libbase.ext.view.EdgeToEdgeExtKt;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.AppStatusManager;
import com.mathsolvenow.panda.databinding.ActivityWelcomeBinding;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.main.MainActivity;
import com.mathsolvenow.panda.ui.main.home.NewHomeExperiment;
import com.mathsolvenow.panda.ui.welcome.onboarding.NewOnboardingActivity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WelcomeActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/WelcomeActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/content/Context;", "newBase", "", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", CampaignEx.JSON_KEY_AD_K, "", "a", "I", "AD_TYPE_INTERSTITIAL", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "TAG", "Ljava/util/concurrent/atomic/AtomicBoolean;", "c", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isStartMain", "Lcom/mathsolvenow/panda/databinding/ActivityWelcomeBinding;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/mathsolvenow/panda/databinding/ActivityWelcomeBinding;", "binding", "Landroid/os/Handler;", "e", "Landroid/os/Handler;", "mainHandler", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWelcomeActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WelcomeActivity.kt\ncom/mathsolvenow/panda/ui/welcome/WelcomeActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,105:1\n1#2:106\n*E\n"})
public final class WelcomeActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public ActivityWelcomeBinding binding;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int AD_TYPE_INTERSTITIAL = 1;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "Welcom_AD";

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean isStartMain = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Handler mainHandler = new Handler(Looper.getMainLooper());

    public void attachBaseContext(@Nullable Context newBase) {
        if (newBase != null) {
            LanguageUtils.attachBaseContext(newBase);
        }
        super.attachBaseContext(newBase);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k() {
        if (this.isStartMain.get()) {
            return;
        }
        this.isStartMain.set(true);
        if (Preferences.INSTANCE.getGlobal().getBoolean("IsShowBoarding", false)) {
            MainActivity.Companion.start$default(MainActivity.INSTANCE, this, null, 2, null);
        } else {
            startActivity(new Intent((Context) this, (Class<?>) (NewHomeExperiment.INSTANCE.initialize() ? NewOnboardingActivity.class : OnBoardingActivity.class)));
        }
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(@Nullable Bundle savedInstanceState) {
        AppStatusManager.INSTANCE.setAppStatus(1);
        SplashScreen.Companion.installSplashScreen(this);
        ActivityWelcomeBinding activityWelcomeBinding = null;
        EdgeToEdgeExtKt.setupEdgeToEdge$default(this, false, 1, null);
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(savedInstanceState);
        ActivityWelcomeBinding activityWelcomeBindingInflate = ActivityWelcomeBinding.inflate(getLayoutInflater());
        this.binding = activityWelcomeBindingInflate;
        if (activityWelcomeBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityWelcomeBinding = activityWelcomeBindingInflate;
        }
        setContentView(activityWelcomeBinding.getRoot());
        EdgeToEdgeExtKt.hideSystemBars(this);
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        firebaseLogger.logEvent(FirebaseEvent.app_start);
        App.Companion companion = App.INSTANCE;
        if (companion.getAppLunchTime() == -1) {
            k();
            return;
        }
        firebaseLogger.logEvent(FirebaseEvent.app_start_cold, MapsKt.mapOf(TuplesKt.to("startTime", Long.valueOf(System.currentTimeMillis() - companion.getAppLunchTime()))));
        companion.setAppLunchTime(-1L);
        k();
    }

    public void onDestroy() {
        super.onDestroy();
        this.mainHandler.removeCallbacksAndMessages(null);
    }
}
