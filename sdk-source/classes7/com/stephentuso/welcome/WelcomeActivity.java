package com.stephentuso.welcome;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public abstract class WelcomeActivity extends AppCompatActivity {
    public static final String WELCOME_SCREEN_KEY = "welcome_screen_key";
    public WelcomeFragmentPagerAdapter a;
    public WelcomeConfiguration b;
    public WelcomeItemList c = new WelcomeItemList(new OnWelcomeScreenPageChangeListener[0]);
    protected ViewPager viewPager;

    public class WelcomeFragmentPagerAdapter extends FragmentPagerAdapter {
        public WelcomeFragmentPagerAdapter(FragmentManager fragmentManager) {
            super(fragmentManager);
        }

        public int getCount() {
            return WelcomeActivity.this.b.pageCount();
        }

        public Fragment getItem(int i) {
            return WelcomeActivity.this.b.createFragment(i);
        }
    }

    public boolean canScrollToNextPage() {
        if (this.b.isRtl()) {
            if (getNextPageIndex() < this.b.lastViewablePageIndex()) {
                return false;
            }
        } else if (getNextPageIndex() > this.b.lastViewablePageIndex()) {
            return false;
        }
        return true;
    }

    public boolean canScrollToPreviousPage() {
        if (this.b.isRtl()) {
            if (getPreviousPageIndex() > this.b.firstPageIndex()) {
                return false;
            }
        } else if (getPreviousPageIndex() < this.b.firstPageIndex()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void cancelWelcomeScreen() {
        p(0);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void completeWelcomeScreen() {
        WelcomeSharedPreferencesHelper.storeWelcomeCompleted(this, m());
        p(-1);
        finish();
        if (this.b.getExitAnimation() != -1) {
            overridePendingTransition(R.anim.wel_none, this.b.getExitAnimation());
        }
    }

    public abstract WelcomeConfiguration configuration();

    public int getNextPageIndex() {
        return this.viewPager.getCurrentItem() + (this.b.isRtl() ? -1 : 1);
    }

    public int getPreviousPageIndex() {
        return this.viewPager.getCurrentItem() + (this.b.isRtl() ? 1 : -1);
    }

    public final void l(WelcomeViewWrapper welcomeViewWrapper, View.OnClickListener onClickListener) {
        if (welcomeViewWrapper.c() != null) {
            welcomeViewWrapper.i(onClickListener);
            this.c.add(welcomeViewWrapper);
        }
    }

    public final String m() {
        return WelcomeUtils.getKey(getClass());
    }

    public boolean n() {
        if (!canScrollToNextPage()) {
            return false;
        }
        this.viewPager.setCurrentItem(getNextPageIndex());
        return true;
    }

    public boolean o() {
        if (!canScrollToPreviousPage()) {
            return false;
        }
        this.viewPager.setCurrentItem(getPreviousPageIndex());
        return true;
    }

    public void onBackPressed() {
        if (this.b.getBackButtonNavigatesPages() && o()) {
            return;
        }
        if (this.b.getCanSkip() && this.b.getBackButtonSkips()) {
            completeWelcomeScreen();
        } else {
            cancelWelcomeScreen();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        ActionBar supportActionBar;
        this.b = configuration();
        super/*androidx.fragment.app.FragmentActivity*/.onCreate((Bundle) null);
        setContentView(R.layout.wel_activity_welcome);
        this.a = new WelcomeFragmentPagerAdapter(getSupportFragmentManager());
        ViewPager viewPagerFindViewById = findViewById(R.id.wel_view_pager);
        this.viewPager = viewPagerFindViewById;
        viewPagerFindViewById.setAdapter(this.a);
        this.c = new WelcomeItemList(new OnWelcomeScreenPageChangeListener[0]);
        View.inflate(this, this.b.getBottomLayoutResId(), (FrameLayout) findViewById(R.id.wel_bottom_frame));
        if (this.b.getShowActionBarBackButton() && (supportActionBar = getSupportActionBar()) != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(true);
        }
        l(new SkipButton(findViewById(R.id.wel_button_skip)), new View.OnClickListener() { // from class: com.stephentuso.welcome.WelcomeActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                WelcomeActivity.this.completeWelcomeScreen();
            }
        });
        l(new PreviousButton(findViewById(R.id.wel_button_prev)), new View.OnClickListener() { // from class: com.stephentuso.welcome.WelcomeActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                WelcomeActivity.this.o();
            }
        });
        l(new NextButton(findViewById(R.id.wel_button_next)), new View.OnClickListener() { // from class: com.stephentuso.welcome.WelcomeActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                WelcomeActivity.this.n();
            }
        });
        l(new DoneButton(findViewById(R.id.wel_button_done)), new View.OnClickListener() { // from class: com.stephentuso.welcome.WelcomeActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                WelcomeActivity.this.completeWelcomeScreen();
            }
        });
        View viewFindViewById = findViewById(R.id.wel_button_bar_first);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.stephentuso.welcome.WelcomeActivity.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    WelcomeActivity.this.onButtonBarFirstPressed();
                }
            });
        }
        View viewFindViewById2 = findViewById(R.id.wel_button_bar_second);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.stephentuso.welcome.WelcomeActivity.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    WelcomeActivity.this.onButtonBarSecondPressed();
                }
            });
        }
        WelcomeViewPagerIndicator welcomeViewPagerIndicator = (WelcomeViewPagerIndicator) findViewById(R.id.wel_pager_indicator);
        if (welcomeViewPagerIndicator != null) {
            this.c.add(welcomeViewPagerIndicator);
        }
        WelcomeBackgroundView welcomeBackgroundView = (WelcomeBackgroundView) findViewById(R.id.wel_background_view);
        WelcomeViewHider welcomeViewHider = new WelcomeViewHider(findViewById(R.id.wel_root));
        welcomeViewHider.a(new WelcomeViewHider.OnViewHiddenListener() { // from class: com.stephentuso.welcome.WelcomeActivity.7
            @Override // com.stephentuso.welcome.WelcomeViewHider.OnViewHiddenListener
            public void onViewHidden() {
                WelcomeActivity.this.completeWelcomeScreen();
            }
        });
        this.c.a(welcomeBackgroundView, welcomeViewHider, this.b.getPages());
        this.c.setup(this.b);
        this.viewPager.addOnPageChangeListener(this.c);
        this.viewPager.setCurrentItem(this.b.firstPageIndex());
        this.c.onPageSelected(this.viewPager.getCurrentItem());
    }

    public void onDestroy() {
        super.onDestroy();
        ViewPager viewPager = this.viewPager;
        if (viewPager != null) {
            viewPager.clearOnPageChangeListeners();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (!this.b.getShowActionBarBackButton() || menuItem.getItemId() != 16908332) {
            return super/*android.app.Activity*/.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p(int i) {
        Intent intent = getIntent();
        intent.putExtra(WELCOME_SCREEN_KEY, m());
        setResult(i, intent);
    }

    public void onButtonBarFirstPressed() {
    }

    public void onButtonBarSecondPressed() {
    }
}
