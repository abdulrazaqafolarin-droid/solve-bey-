package com.stephentuso.welcome;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.LayoutRes;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class WelcomeFullScreenParallaxFragment extends Fragment implements WelcomePage.OnChangeListener {
    public static final String KEY_END_FACTOR = "end_factor";
    public static final String KEY_LAYOUT_ID = "drawable_id";
    public static final String KEY_PARALLAX_RECURSIVE = "parallax_recursive";
    public static final String KEY_START_FACTOR = "start_factor";
    public FrameLayout a = null;
    public float b = 0.2f;
    public float c = 1.0f;
    public float d = 0.0f;
    public boolean e = false;

    public static WelcomeFullScreenParallaxFragment newInstance(@LayoutRes int i, float f, float f2, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putInt("drawable_id", i);
        bundle.putFloat("start_factor", f);
        bundle.putFloat("end_factor", f2);
        bundle.putBoolean("parallax_recursive", z);
        WelcomeFullScreenParallaxFragment welcomeFullScreenParallaxFragment = new WelcomeFullScreenParallaxFragment();
        welcomeFullScreenParallaxFragment.setArguments(bundle);
        return welcomeFullScreenParallaxFragment;
    }

    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.wel_fragment_parallax_full_screen, viewGroup, false);
        Bundle arguments = getArguments();
        this.a = (FrameLayout) viewInflate.findViewById(R.id.wel_parallax_frame);
        if (arguments == null) {
            return viewInflate;
        }
        this.b = arguments.getFloat("start_factor", this.b);
        this.c = arguments.getFloat("end_factor", this.c);
        this.e = arguments.getBoolean("parallax_recursive", this.e);
        layoutInflater.inflate(arguments.getInt("drawable_id"), (ViewGroup) this.a, true);
        return viewInflate;
    }

    public void onStart() {
        super.onStart();
        this.d = (this.c - this.b) / (WelcomeUtils.d(this.a.getChildAt(0), this.e) - 1);
    }

    @Override // com.stephentuso.welcome.WelcomePage.OnChangeListener
    public void onWelcomeScreenPageScrolled(int i, float f, int i2) {
        FrameLayout frameLayout = this.a;
        if (frameLayout != null) {
            WelcomeUtils.applyParallaxEffect(frameLayout.getChildAt(0), this.e, i2, this.b, this.d);
        }
    }

    @Override // com.stephentuso.welcome.WelcomePage.OnChangeListener
    public void onWelcomeScreenPageScrollStateChanged(int i, int i2) {
    }

    @Override // com.stephentuso.welcome.WelcomePage.OnChangeListener
    public void onWelcomeScreenPageSelected(int i, int i2) {
    }
}
