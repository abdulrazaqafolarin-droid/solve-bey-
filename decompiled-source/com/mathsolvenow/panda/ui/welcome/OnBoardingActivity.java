package com.mathsolvenow.panda.ui.welcome;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ResourceUtils;
import com.blankj.utilcode.util.StringUtils;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.libbase.ext.view.EdgeToEdgeExtKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.main.MainActivity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OnBoardingActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0002DEB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J!\u0010\u0017\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0003R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010)R\u0016\u0010.\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010)R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R!\u0010=\u001a\b\u0012\u0004\u0012\u000208078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\t0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\t0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010@¨\u0006F"}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/OnBoardingActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "keyCode", "Landroid/view/KeyEvent;", "event", "", "onKeyDown", "(ILandroid/view/KeyEvent;)Z", "position", "x", "(I)V", "w", "Lcom/google/android/material/tabs/TabLayout$Tab;", "tab", "selected", "v", "(Lcom/google/android/material/tabs/TabLayout$Tab;Z)V", "t", "u", "Landroidx/viewpager2/widget/ViewPager2;", "a", "Landroidx/viewpager2/widget/ViewPager2;", "pager", "Lcom/google/android/material/tabs/TabLayout;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/google/android/material/tabs/TabLayout;", "tabIndicator", "Lcom/hjq/shape/view/ShapeTextView;", "c", "Lcom/hjq/shape/view/ShapeTextView;", "btnStart", "Landroid/view/View;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/view/View;", "layoutParent", "e", "roleContainer", "f", "viewPagerGroup", "Landroidx/recyclerview/widget/RecyclerView;", "g", "Landroidx/recyclerview/widget/RecyclerView;", "rvRoles", "Landroid/widget/TextView;", "h", "Landroid/widget/TextView;", "tvSkip", "", "Lcom/mathsolvenow/panda/ui/welcome/OnBoardingActivity$OnboardPage;", "i", "Lkotlin/Lazy;", "o", "()Ljava/util/List;", "pages", "", "j", "Ljava/util/List;", "selectStep", CampaignEx.JSON_KEY_AD_K, "clickStep", "OnboardPage", "OnboardAdapter", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnBoardingActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ViewPager2 pager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public TabLayout tabIndicator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public ShapeTextView btnStart;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public View layoutParent;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public View roleContainer;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public View viewPagerGroup;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public RecyclerView rvRoles;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public TextView tvSkip;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy pages = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.welcome.b
        public final Object invoke() {
            return OnBoardingActivity.s();
        }
    });

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> selectStep = new ArrayList();

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> clickStep = new ArrayList();

    /* JADX INFO: compiled from: OnBoardingActivity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/OnBoardingActivity$OnboardAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "", "Lcom/mathsolvenow/panda/ui/welcome/OnBoardingActivity$OnboardPage;", "pages", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;Ljava/util/List;)V", "", "getItemCount", "()I", "position", "Landroidx/fragment/app/Fragment;", "createFragment", "(I)Landroidx/fragment/app/Fragment;", "i", "Ljava/util/List;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class OnboardAdapter extends FragmentStateAdapter {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final List<OnboardPage> pages;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnboardAdapter(@NotNull AppCompatActivity appCompatActivity, @NotNull List<OnboardPage> list) {
            super(appCompatActivity);
            Intrinsics.checkNotNullParameter(appCompatActivity, "activity");
            Intrinsics.checkNotNullParameter(list, "pages");
            this.pages = list;
        }

        @NotNull
        public Fragment createFragment(int position) {
            OnboardPage onboardPage = this.pages.get(position);
            return OnboardFragment.INSTANCE.newInstance(onboardPage.getImageRes(), onboardPage.getTitle(), onboardPage.getDescription(), position == this.pages.size() - 1);
        }

        public int getItemCount() {
            return this.pages.size();
        }
    }

    /* JADX INFO: compiled from: OnBoardingActivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\nJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/OnBoardingActivity$OnboardPage;", "", "", "imageRes", "", CampaignEx.JSON_KEY_TITLE, "description", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "copy", "(ILjava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/welcome/OnBoardingActivity$OnboardPage;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getImageRes", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getTitle", "c", "getDescription", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OnboardPage {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int imageRes;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String description;

        public OnboardPage(int i, @NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, CampaignEx.JSON_KEY_TITLE);
            Intrinsics.checkNotNullParameter(str2, "description");
            this.imageRes = i;
            this.title = str;
            this.description = str2;
        }

        public static /* synthetic */ OnboardPage copy$default(OnboardPage onboardPage, int i, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = onboardPage.imageRes;
            }
            if ((i2 & 2) != 0) {
                str = onboardPage.title;
            }
            if ((i2 & 4) != 0) {
                str2 = onboardPage.description;
            }
            return onboardPage.copy(i, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getImageRes() {
            return this.imageRes;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        public final OnboardPage copy(int imageRes, @NotNull String title, @NotNull String description) {
            Intrinsics.checkNotNullParameter(title, CampaignEx.JSON_KEY_TITLE);
            Intrinsics.checkNotNullParameter(description, "description");
            return new OnboardPage(imageRes, title, description);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnboardPage)) {
                return false;
            }
            OnboardPage onboardPage = (OnboardPage) other;
            return this.imageRes == onboardPage.imageRes && Intrinsics.areEqual(this.title, onboardPage.title) && Intrinsics.areEqual(this.description, onboardPage.description);
        }

        @NotNull
        public final String getDescription() {
            return this.description;
        }

        public final int getImageRes() {
            return this.imageRes;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.imageRes) * 31) + this.title.hashCode()) * 31) + this.description.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnboardPage(imageRes=" + this.imageRes + ", title=" + this.title + ", description=" + this.description + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void p(OnBoardingActivity onBoardingActivity, TabLayout.Tab tab, int i) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        View viewInflate = LayoutInflater.from(onBoardingActivity).inflate(R.layout.item_tab, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(R.id.viewSelected);
        View viewFindViewById2 = viewInflate.findViewById(R.id.viewUnselected);
        float f = onBoardingActivity.getResources().getDisplayMetrics().density;
        int i2 = (int) (16 * f);
        int i3 = (int) (6 * f);
        int i4 = (int) (4 * f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i2, i3);
        layoutParams.gravity = 17;
        layoutParams.setMargins(i4, 0, i4, 0);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i3, i3);
        layoutParams2.gravity = 17;
        layoutParams2.setMargins(i4, 0, i4, 0);
        if (i == 0) {
            viewFindViewById.setVisibility(0);
            viewFindViewById2.setVisibility(8);
            viewFindViewById.setLayoutParams(layoutParams);
        } else {
            viewFindViewById.setVisibility(8);
            viewFindViewById2.setVisibility(0);
            viewFindViewById2.setLayoutParams(layoutParams2);
        }
        tab.setCustomView(viewInflate);
    }

    public static final void q(OnBoardingActivity onBoardingActivity, View view) {
        onBoardingActivity.t();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void r(OnBoardingActivity onBoardingActivity, View view) {
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.onboarding_identity_page_skip);
        MainActivity.Companion.start$default(MainActivity.INSTANCE, onBoardingActivity, null, 2, null);
    }

    public static final List s() {
        String string = StringUtils.getString(R.string.snap_solve_succeed);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = StringUtils.getString(R.string.no_need_for_typing);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        OnboardPage onboardPage = new OnboardPage(R.mipmap.ic_onboarding_step1, string, string2);
        String string3 = StringUtils.getString(R.string.step_by_step_solution);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = StringUtils.getString(R.string.meet_solvi);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        OnboardPage onboardPage2 = new OnboardPage(R.mipmap.ic_onboarding_step2, string3, string4);
        String string5 = StringUtils.getString(R.string.step_by_step_solution);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        String string6 = StringUtils.getString(R.string.meet_solvi);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        return CollectionsKt.listOf(new OnboardPage[]{onboardPage, onboardPage2, new OnboardPage(R.mipmap.ic_onboarding_step2, string5, string6)});
    }

    public final List<OnboardPage> o() {
        return (List) this.pages.getValue();
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        TextView textView = null;
        EdgeToEdgeExtKt.setupEdgeToEdge$default(this, false, 1, null);
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(savedInstanceState);
        setContentView(R.layout.activity_on_boarding);
        EdgeToEdgeExtKt.setAppearanceLightStatusBars(this, true);
        this.layoutParent = findViewById(R.id.main);
        this.pager = findViewById(R.id.pager);
        this.tabIndicator = findViewById(R.id.tabIndicator);
        this.btnStart = findViewById(R.id.btnStart);
        this.roleContainer = findViewById(R.id.groupRoleViews);
        this.viewPagerGroup = findViewById(R.id.groupViewPager);
        this.rvRoles = findViewById(R.id.rvRoles);
        this.tvSkip = (TextView) findViewById(R.id.tvSkip);
        ViewPager2 viewPager2 = this.pager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pager");
            viewPager2 = null;
        }
        viewPager2.setAdapter(new OnboardAdapter(this, o()));
        Preferences.INSTANCE.getGlobal().putBoolean("IsShowBoarding", true);
        TabLayout tabLayout = this.tabIndicator;
        if (tabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabIndicator");
            tabLayout = null;
        }
        ViewPager2 viewPager3 = this.pager;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pager");
            viewPager3 = null;
        }
        new TabLayoutMediator(tabLayout, viewPager3, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.mathsolvenow.panda.ui.welcome.c
            public final void onConfigureTab(TabLayout.Tab tab, int i) {
                OnBoardingActivity.p(this.a, tab, i);
            }
        }).attach();
        TabLayout tabLayout2 = this.tabIndicator;
        if (tabLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabIndicator");
            tabLayout2 = null;
        }
        tabLayout2.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.mathsolvenow.panda.ui.welcome.OnBoardingActivity.onCreate.2
            public void onTabSelected(TabLayout.Tab tab) {
                OnBoardingActivity.this.v(tab, true);
            }

            public void onTabUnselected(TabLayout.Tab tab) {
                OnBoardingActivity.this.v(tab, false);
            }

            public void onTabReselected(TabLayout.Tab tab) {
            }
        });
        ViewPager2 viewPager4 = this.pager;
        if (viewPager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pager");
            viewPager4 = null;
        }
        viewPager4.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.mathsolvenow.panda.ui.welcome.OnBoardingActivity.onCreate.3

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public int lastPosition;

            {
                ViewPager2 viewPager5 = OnBoardingActivity.this.pager;
                if (viewPager5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pager");
                    viewPager5 = null;
                }
                this.lastPosition = viewPager5.getCurrentItem();
            }

            public void onPageScrollStateChanged(int state) {
                super.onPageScrollStateChanged(state);
                if (state == 0) {
                    ViewPager2 viewPager5 = OnBoardingActivity.this.pager;
                    if (viewPager5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pager");
                        viewPager5 = null;
                    }
                    int currentItem = viewPager5.getCurrentItem();
                    int i = this.lastPosition;
                    if (currentItem == i || currentItem <= i) {
                        return;
                    }
                    OnBoardingActivity.this.w(i);
                    this.lastPosition = currentItem;
                }
            }

            public void onPageSelected(int position) {
                ShapeTextView shapeTextView = null;
                if (position == CollectionsKt.getLastIndex(OnBoardingActivity.this.o())) {
                    View view = OnBoardingActivity.this.layoutParent;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("layoutParent");
                        view = null;
                    }
                    view.setBackground(ResourceUtils.getDrawable(R.mipmap.bg_onboarding_step_last));
                    ShapeTextView shapeTextView2 = OnBoardingActivity.this.btnStart;
                    if (shapeTextView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnStart");
                    } else {
                        shapeTextView = shapeTextView2;
                    }
                    shapeTextView.getShapeDrawableBuilder().setSolidGradientColors(ColorUtils.getColor(R.color.c_007aff), ColorUtils.getColor(R.color.c_a620ff)).intoBackground();
                } else {
                    View view2 = OnBoardingActivity.this.layoutParent;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("layoutParent");
                        view2 = null;
                    }
                    view2.setBackground(ResourceUtils.getDrawable(R.mipmap.bg_onboarding_step_first));
                    ShapeTextView shapeTextView3 = OnBoardingActivity.this.btnStart;
                    if (shapeTextView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnStart");
                    } else {
                        shapeTextView = shapeTextView3;
                    }
                    shapeTextView.getShapeDrawableBuilder().setSolidGradientColors(ColorUtils.getColor(R.color.c_007aff), ColorUtils.getColor(R.color.c_007aff)).intoBackground();
                }
                OnBoardingActivity.this.x(position);
            }
        });
        View view = this.btnStart;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnStart");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.welcome.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                OnBoardingActivity.q(this.a, view2);
            }
        });
        TextView textView2 = this.tvSkip;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSkip");
        } else {
            textView = textView2;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.welcome.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                OnBoardingActivity.r(this.a, view2);
            }
        });
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.mathsolvenow.panda.ui.welcome.OnBoardingActivity.onCreate.6
            {
                super(true);
            }

            public void handleOnBackPressed() {
                FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.onboarding_identity_page_skip);
                MainActivity.Companion.start$default(MainActivity.INSTANCE, OnBoardingActivity.this, null, 2, null);
                OnBoardingActivity.this.finish();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onKeyDown(int keyCode, @Nullable KeyEvent event) {
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.onboarding_identity_page_skip);
        MainActivity.Companion.start$default(MainActivity.INSTANCE, this, null, 2, null);
        return super.onKeyDown(keyCode, event);
    }

    public final void t() {
        ViewPager2 viewPager2 = this.pager;
        ViewPager2 viewPager3 = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pager");
            viewPager2 = null;
        }
        if (viewPager2.getCurrentItem() == CollectionsKt.getLastIndex(o())) {
            ViewPager2 viewPager4 = this.pager;
            if (viewPager4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pager");
            } else {
                viewPager3 = viewPager4;
            }
            w(viewPager3.getCurrentItem());
            u();
            return;
        }
        ViewPager2 viewPager5 = this.pager;
        if (viewPager5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pager");
            viewPager5 = null;
        }
        if (viewPager5.getCurrentItem() + 1 < o().size()) {
            ViewPager2 viewPager6 = this.pager;
            if (viewPager6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pager");
                viewPager6 = null;
            }
            w(viewPager6.getCurrentItem());
            ViewPager2 viewPager7 = this.pager;
            if (viewPager7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pager");
            } else {
                viewPager3 = viewPager7;
            }
            viewPager3.setCurrentItem(viewPager3.getCurrentItem() + 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u() {
        startActivity(new Intent((Context) this, (Class<?>) SelectGuideActivity.class));
        finish();
    }

    public final void v(TabLayout.Tab tab, boolean selected) {
        float f = getResources().getDisplayMetrics().density;
        int i = (int) (16 * f);
        int i2 = (int) (6 * f);
        int i3 = (int) (4 * f);
        TabLayout tabLayout = this.tabIndicator;
        if (tabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabIndicator");
            tabLayout = null;
        }
        int tabCount = tabLayout.getTabCount();
        for (int i4 = 0; i4 < tabCount; i4++) {
            TabLayout tabLayout2 = this.tabIndicator;
            if (tabLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabIndicator");
                tabLayout2 = null;
            }
            TabLayout.Tab tabAt = tabLayout2.getTabAt(i4);
            View customView = tabAt != null ? tabAt.getCustomView() : null;
            View viewFindViewById = customView != null ? customView.findViewById(R.id.viewSelected) : null;
            View viewFindViewById2 = customView != null ? customView.findViewById(R.id.viewUnselected) : null;
            ViewPager2 viewPager2 = this.pager;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pager");
                viewPager2 = null;
            }
            if (i4 == viewPager2.getCurrentItem()) {
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(0);
                }
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setVisibility(8);
                }
                if (viewFindViewById != null) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i2);
                    layoutParams.gravity = 17;
                    layoutParams.setMargins(i3, 0, i3, 0);
                    viewFindViewById.setLayoutParams(layoutParams);
                }
            } else {
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(8);
                }
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setVisibility(0);
                }
                if (viewFindViewById2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i2, i2);
                    layoutParams2.gravity = 17;
                    layoutParams2.setMargins(i3, 0, i3, 0);
                    viewFindViewById2.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public final void w(int position) {
        LogUtils.INSTANCE.debugInfo("ONBOARDING", "uploadStepClick:" + position);
        if (this.clickStep.contains(Integer.valueOf(position))) {
            return;
        }
        if (position == 0) {
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.onboarding_scan_solve_page_next);
        } else if (position != 1) {
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.onboarding_subjes_page_page_next);
        } else {
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.onboarding_step_solve_page_next);
        }
        this.clickStep.add(Integer.valueOf(position));
    }

    public final void x(int position) {
        LogUtils.INSTANCE.debugInfo("ONBOARDING", "uploadStepShow:" + position);
        if (this.selectStep.contains(Integer.valueOf(position))) {
            return;
        }
        if (position == 0) {
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.onboarding_scan_solve_page);
        } else if (position != 1) {
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.onboarding_subjes_page_page);
        } else {
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.onboarding_step_solve_page);
        }
        this.selectStep.add(Integer.valueOf(position));
    }
}
