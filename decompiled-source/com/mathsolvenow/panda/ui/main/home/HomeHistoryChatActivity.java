package com.mathsolvenow.panda.ui.main.home;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import com.mathsolvenow.libbaseimpl.base.BaseActivity;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.databinding.ActivityHomeHistoryChatBinding;
import com.mathsolvenow.panda.ui.appweb.AppWebPayload;
import com.mathsolvenow.panda.ui.main.MainViewModel;
import com.mathsolvenow.panda.ui.main.aitutor.AITutorFragment;
import com.mathsolvenow.panda.ui.main.history.HistoryFragment;
import com.mathsolvenow.panda.ui.view.TitleView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: HomeHistoryChatActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \n2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/HomeHistoryChatActivity;", "Lcom/mathsolvenow/libbaseimpl/base/BaseActivity;", "Lcom/mathsolvenow/panda/ui/main/MainViewModel;", "Lcom/mathsolvenow/panda/databinding/ActivityHomeHistoryChatBinding;", "<init>", "()V", "initView", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHomeHistoryChatActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeHistoryChatActivity.kt\ncom/mathsolvenow/panda/ui/main/home/HomeHistoryChatActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,45:1\n1#2:46\n163#3,2:47\n*S KotlinDebug\n*F\n+ 1 HomeHistoryChatActivity.kt\ncom/mathsolvenow/panda/ui/main/home/HomeHistoryChatActivity\n*L\n29#1:47,2\n*E\n"})
public final class HomeHistoryChatActivity extends BaseActivity<MainViewModel, ActivityHomeHistoryChatBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: HomeHistoryChatActivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/HomeHistoryChatActivity$Companion;", "", "<init>", "()V", "start", "", "context", "Landroid/content/Context;", AppWebPayload.PRESENTATION_PAGE, "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void start(@NotNull Context context, int page) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.startActivity(new Intent(context, (Class<?>) HomeHistoryChatActivity.class).putExtra(AppWebPayload.PRESENTATION_PAGE, page));
        }

        public Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void s(HomeHistoryChatActivity homeHistoryChatActivity, View view) {
        homeHistoryChatActivity.finish();
    }

    public static final WindowInsetsCompat t(boolean z, View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, "root");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.statusBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        view.setPadding(insets.left, insets.top, insets.right, z ? 0 : windowInsetsCompat.getInsets(WindowInsetsCompat.Type.navigationBars()).bottom);
        return new WindowInsetsCompat.Builder(windowInsetsCompat).setInsets(WindowInsetsCompat.Type.statusBars(), Insets.NONE).build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void initView(@Nullable Bundle savedInstanceState) {
        final boolean z = getIntent().getIntExtra(AppWebPayload.PRESENTATION_PAGE, 1) == 2;
        TitleView titleView = ((ActivityHomeHistoryChatBinding) getMDatabind()).titleView;
        String string = getString(z ? R.string.new_home_chat : R.string.new_home_history);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        titleView.setText(string);
        ((ActivityHomeHistoryChatBinding) getMDatabind()).titleView.setBackClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.main.home.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeHistoryChatActivity.s(this.a, view);
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(((ActivityHomeHistoryChatBinding) getMDatabind()).layoutRoot, new OnApplyWindowInsetsListener() { // from class: com.mathsolvenow.panda.ui.main.home.d
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return HomeHistoryChatActivity.t(z, view, windowInsetsCompat);
            }
        });
        if (savedInstanceState == null && !z) {
            FirebaseLogger.INSTANCE.logEvent("Recode_History_PageEnter");
        }
        if (savedInstanceState == null) {
            Fragment aITutorFragment = z ? new AITutorFragment() : new HistoryFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean("standalone", true);
            aITutorFragment.setArguments(bundle);
            getSupportFragmentManager().beginTransaction().replace(R.id.contentHost, aITutorFragment).commit();
        }
    }
}
