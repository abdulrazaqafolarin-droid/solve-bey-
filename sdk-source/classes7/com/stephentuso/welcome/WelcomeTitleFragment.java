package com.stephentuso.welcome;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class WelcomeTitleFragment extends Fragment implements WelcomePage.OnChangeListener {
    public int a;
    public String b = "";
    public boolean c = true;
    public TextView d = null;
    public ImageView e = null;

    public static WelcomeTitleFragment newInstance(@DrawableRes int i, String str, boolean z, @Nullable String str2, @ColorInt int i2) {
        WelcomeTitleFragment welcomeTitleFragment = new WelcomeTitleFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("drawable_id", i);
        bundle.putString("title", str);
        bundle.putBoolean(WelcomeBasicFragment.KEY_SHOW_ANIM, z);
        bundle.putString("typeface_path", str2);
        bundle.putInt("title_color", i2);
        welcomeTitleFragment.setArguments(bundle);
        return welcomeTitleFragment;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.wel_fragment_title, viewGroup, false);
        this.e = (ImageView) viewInflate.findViewById(R.id.wel_image);
        this.d = (TextView) viewInflate.findViewById(R.id.wel_title);
        return viewInflate;
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        this.a = arguments.getInt("drawable_id");
        this.b = arguments.getString("title");
        this.e.setImageResource(this.a);
        this.d.setText(this.b);
        int i = arguments.getInt("title_color", -1);
        if (i != -1) {
            this.d.setTextColor(i);
        }
        this.c = arguments.getBoolean(WelcomeBasicFragment.KEY_SHOW_ANIM, this.c);
        WelcomeUtils.h(this.d, arguments.getString("typeface_path"), getActivity());
    }

    @Override // com.stephentuso.welcome.WelcomePage.OnChangeListener
    public void onWelcomeScreenPageScrolled(int i, float f, int i2) {
        ImageView imageView;
        if (!this.c || (imageView = this.e) == null) {
            return;
        }
        imageView.setTranslationX((-i2) * 0.8f);
    }

    @Override // com.stephentuso.welcome.WelcomePage.OnChangeListener
    public void onWelcomeScreenPageScrollStateChanged(int i, int i2) {
    }

    @Override // com.stephentuso.welcome.WelcomePage.OnChangeListener
    public void onWelcomeScreenPageSelected(int i, int i2) {
    }
}
