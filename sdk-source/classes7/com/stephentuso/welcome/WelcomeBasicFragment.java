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
public class WelcomeBasicFragment extends Fragment implements WelcomePage.OnChangeListener {
    public static final String KEY_DESCRIPTION = "description";
    public static final String KEY_DESCRIPTION_COLOR = "description_color";
    public static final String KEY_DESCRIPTION_TYPEFACE_PATH = "description_typeface";
    public static final String KEY_DRAWABLE_ID = "drawable_id";
    public static final String KEY_HEADER_COLOR = "header_color";
    public static final String KEY_HEADER_TYPEFACE_PATH = "header_typeface";
    public static final String KEY_SHOW_ANIM = "show_anim";
    public static final String KEY_TITLE = "title";
    public ImageView a = null;
    public TextView b = null;
    public TextView c = null;
    public boolean d = true;

    public static WelcomeBasicFragment newInstance(@DrawableRes int i, String str, String str2, boolean z, String str3, String str4, @ColorInt int i2, @ColorInt int i3) {
        Bundle bundle = new Bundle();
        bundle.putInt("drawable_id", i);
        bundle.putString("title", str);
        bundle.putString("description", str2);
        bundle.putBoolean(KEY_SHOW_ANIM, z);
        bundle.putString("header_typeface", str3);
        bundle.putString("description_typeface", str4);
        bundle.putInt("header_color", i2);
        bundle.putInt("description_color", i3);
        WelcomeBasicFragment welcomeBasicFragment = new WelcomeBasicFragment();
        welcomeBasicFragment.setArguments(bundle);
        return welcomeBasicFragment;
    }

    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.wel_fragment_basic, viewGroup, false);
        Bundle arguments = getArguments();
        this.a = (ImageView) viewInflate.findViewById(R.id.wel_image);
        this.b = (TextView) viewInflate.findViewById(R.id.wel_title);
        this.c = (TextView) viewInflate.findViewById(R.id.wel_description);
        if (arguments == null) {
            return viewInflate;
        }
        this.d = arguments.getBoolean(KEY_SHOW_ANIM, this.d);
        this.a.setImageResource(arguments.getInt("drawable_id"));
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

    @Override // com.stephentuso.welcome.WelcomePage.OnChangeListener
    public void onWelcomeScreenPageScrolled(int i, float f, int i2) {
        ImageView imageView;
        if (!this.d || (imageView = this.a) == null) {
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
