package com.stephentuso.welcome;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.LayoutRes;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class WelcomeParallaxFragment extends Fragment implements WelcomePage.OnChangeListener {
    public static final String KEY_DESCRIPTION = "description";
    public static final String KEY_DESCRIPTION_COLOR = "description_color";
    public static final String KEY_DESCRIPTION_TYPEFACE_PATH = "description_typeface";
    public static final String KEY_END_FACTOR = "end_factor";
    public static final String KEY_HEADER_COLOR = "header_color";
    public static final String KEY_HEADER_TYPEFACE_PATH = "header_typeface";
    public static final String KEY_LAYOUT_ID = "drawable_id";
    public static final String KEY_PARALLAX_RECURSIVE = "parallax_recursive";
    public static final String KEY_START_FACTOR = "start_factor";
    public static final String KEY_TITLE = "title";
    public FrameLayout a = null;
    public TextView b = null;
    public TextView c = null;
    public float d = 0.2f;
    public float e = 1.0f;
    public float f = 0.0f;
    public boolean g = false;

    public static WelcomeParallaxFragment newInstance(@LayoutRes int i, String str, String str2, float f, float f2, boolean z, String str3, String str4, @ColorInt int i2, @ColorInt int i3) {
        Bundle bundle = new Bundle();
        bundle.putInt("drawable_id", i);
        bundle.putString("title", str);
        bundle.putString("description", str2);
        bundle.putFloat("start_factor", f);
        bundle.putFloat("end_factor", f2);
        bundle.putBoolean("parallax_recursive", z);
        bundle.putString("header_typeface", str3);
        bundle.putString("description_typeface", str4);
        bundle.putInt("header_color", i2);
        bundle.putInt("description_color", i3);
        WelcomeParallaxFragment welcomeParallaxFragment = new WelcomeParallaxFragment();
        welcomeParallaxFragment.setArguments(bundle);
        return welcomeParallaxFragment;
    }

    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.wel_fragment_parallax, viewGroup, false);
        Bundle arguments = getArguments();
        this.a = (FrameLayout) viewInflate.findViewById(R.id.wel_parallax_frame);
        this.b = (TextView) viewInflate.findViewById(R.id.wel_title);
        this.c = (TextView) viewInflate.findViewById(R.id.wel_description);
        if (arguments == null) {
            return viewInflate;
        }
        this.d = arguments.getFloat("start_factor", this.d);
        this.e = arguments.getFloat("end_factor", this.e);
        this.g = arguments.getBoolean("parallax_recursive", this.g);
        layoutInflater.inflate(arguments.getInt("drawable_id"), (ViewGroup) this.a, true);
        if (arguments.getString("title") != null) {
            this.b.setText(arguments.getString("title"));
        }
        if (arguments.getString("description") != null) {
            this.c.setText(arguments.getString("description"));
        }
        int i = arguments.getInt("header_color", -1);
        if (i != -1) {
            this.b.setTextColor(i);
        }
        int i2 = arguments.getInt("description_color", -1);
        if (i2 != -1) {
            this.c.setTextColor(i2);
        }
        WelcomeUtils.h(this.b, arguments.getString("header_typeface"), getActivity());
        WelcomeUtils.h(this.c, arguments.getString("description_typeface"), getActivity());
        return viewInflate;
    }

    public void onStart() {
        super.onStart();
        this.f = (this.e - this.d) / (WelcomeUtils.d(this.a.getChildAt(0), this.g) - 1);
    }

    @Override // com.stephentuso.welcome.WelcomePage.OnChangeListener
    public void onWelcomeScreenPageScrolled(int i, float f, int i2) {
        FrameLayout frameLayout = this.a;
        if (frameLayout != null) {
            WelcomeUtils.applyParallaxEffect(frameLayout.getChildAt(0), this.g, i2, this.d, this.f);
        }
    }

    @Override // com.stephentuso.welcome.WelcomePage.OnChangeListener
    public void onWelcomeScreenPageScrollStateChanged(int i, int i2) {
    }

    @Override // com.stephentuso.welcome.WelcomePage.OnChangeListener
    public void onWelcomeScreenPageSelected(int i, int i2) {
    }
}
