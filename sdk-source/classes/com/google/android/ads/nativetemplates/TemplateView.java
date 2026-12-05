package com.google.android.ads.nativetemplates;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes.dex */
public class TemplateView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public NativeTemplateStyle f1227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public NativeAd f1228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public NativeAdView f1229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f1230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f1231f;
    public RatingBar g;
    public TextView h;
    public ImageView i;
    public MediaView j;
    public Button k;
    public ConstraintLayout l;
    public LayoutInflater m;

    public TemplateView(Context context) {
        super(context);
    }

    private void setLayoutInflater(Context context) {
        this.m = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    public final boolean a(NativeAd nativeAd) {
        return !TextUtils.isEmpty(nativeAd.getStore()) && TextUtils.isEmpty(nativeAd.getAdvertiser());
    }

    public final void b() {
        TextView textView;
        TextView textView2;
        TextView textView3;
        Button button;
        TextView textView4;
        TextView textView5;
        TextView textView6;
        Button button2;
        Button button3;
        TextView textView7;
        TextView textView8;
        TextView textView9;
        Button button4;
        TextView textView10;
        TextView textView11;
        TextView textView12;
        ColorDrawable mainBackgroundColor = this.f1227b.getMainBackgroundColor();
        if (mainBackgroundColor != null) {
            ConstraintLayout constraintLayout = this.l;
            if (constraintLayout != null) {
                constraintLayout.setBackground(mainBackgroundColor);
            }
            TextView textView13 = this.f1230e;
            if (textView13 != null) {
                textView13.setBackground(mainBackgroundColor);
            }
            TextView textView14 = this.f1231f;
            if (textView14 != null) {
                textView14.setBackground(mainBackgroundColor);
            }
            TextView textView15 = this.h;
            if (textView15 != null) {
                textView15.setBackground(mainBackgroundColor);
            }
        }
        Typeface primaryTextTypeface = this.f1227b.getPrimaryTextTypeface();
        if (primaryTextTypeface != null && (textView12 = this.f1230e) != null) {
            textView12.setTypeface(primaryTextTypeface);
        }
        Typeface secondaryTextTypeface = this.f1227b.getSecondaryTextTypeface();
        if (secondaryTextTypeface != null && (textView11 = this.f1231f) != null) {
            textView11.setTypeface(secondaryTextTypeface);
        }
        Typeface tertiaryTextTypeface = this.f1227b.getTertiaryTextTypeface();
        if (tertiaryTextTypeface != null && (textView10 = this.h) != null) {
            textView10.setTypeface(tertiaryTextTypeface);
        }
        Typeface callToActionTextTypeface = this.f1227b.getCallToActionTextTypeface();
        if (callToActionTextTypeface != null && (button4 = this.k) != null) {
            button4.setTypeface(callToActionTextTypeface);
        }
        if (this.f1227b.getPrimaryTextTypefaceColor() != null && (textView9 = this.f1230e) != null) {
            textView9.setTextColor(this.f1227b.getPrimaryTextTypefaceColor().intValue());
        }
        if (this.f1227b.getSecondaryTextTypefaceColor() != null && (textView8 = this.f1231f) != null) {
            textView8.setTextColor(this.f1227b.getSecondaryTextTypefaceColor().intValue());
        }
        if (this.f1227b.getTertiaryTextTypefaceColor() != null && (textView7 = this.h) != null) {
            textView7.setTextColor(this.f1227b.getTertiaryTextTypefaceColor().intValue());
        }
        if (this.f1227b.getCallToActionTypefaceColor() != null && (button3 = this.k) != null) {
            button3.setTextColor(this.f1227b.getCallToActionTypefaceColor().intValue());
        }
        float callToActionTextSize = this.f1227b.getCallToActionTextSize();
        if (callToActionTextSize > 0.0f && (button2 = this.k) != null) {
            button2.setTextSize(callToActionTextSize);
        }
        float primaryTextSize = this.f1227b.getPrimaryTextSize();
        if (primaryTextSize > 0.0f && (textView6 = this.f1230e) != null) {
            textView6.setTextSize(primaryTextSize);
        }
        float secondaryTextSize = this.f1227b.getSecondaryTextSize();
        if (secondaryTextSize > 0.0f && (textView5 = this.f1231f) != null) {
            textView5.setTextSize(secondaryTextSize);
        }
        float tertiaryTextSize = this.f1227b.getTertiaryTextSize();
        if (tertiaryTextSize > 0.0f && (textView4 = this.h) != null) {
            textView4.setTextSize(tertiaryTextSize);
        }
        ColorDrawable callToActionBackgroundColor = this.f1227b.getCallToActionBackgroundColor();
        if (callToActionBackgroundColor != null && (button = this.k) != null) {
            button.setBackground(callToActionBackgroundColor);
        }
        ColorDrawable primaryTextBackgroundColor = this.f1227b.getPrimaryTextBackgroundColor();
        if (primaryTextBackgroundColor != null && (textView3 = this.f1230e) != null) {
            textView3.setBackground(primaryTextBackgroundColor);
        }
        ColorDrawable secondaryTextBackgroundColor = this.f1227b.getSecondaryTextBackgroundColor();
        if (secondaryTextBackgroundColor != null && (textView2 = this.f1231f) != null) {
            textView2.setBackground(secondaryTextBackgroundColor);
        }
        ColorDrawable tertiaryTextBackgroundColor = this.f1227b.getTertiaryTextBackgroundColor();
        if (tertiaryTextBackgroundColor != null && (textView = this.h) != null) {
            textView.setBackground(tertiaryTextBackgroundColor);
        }
        invalidate();
        requestLayout();
    }

    public final boolean c() {
        return (this.f1229d == null || this.k == null || this.f1230e == null || this.f1231f == null || this.h == null || this.j == null || this.i == null || this.g == null) ? false : true;
    }

    public final void d(Context context, @Nullable AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes;
        if (attributeSet == null || (typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.TemplateView, 0, 0)) == null) {
            return;
        }
        try {
            this.f1226a = typedArrayObtainStyledAttributes.getResourceId(R.styleable.TemplateView_gnt_template_type, R.layout.gnt_medium_template_view);
            typedArrayObtainStyledAttributes.recycle();
            if (this.m == null) {
                setLayoutInflater(context);
            }
            this.m.inflate(this.f1226a, this);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public void destroyNativeAd() {
        NativeAd nativeAd = this.f1228c;
        if (nativeAd != null) {
            nativeAd.destroy();
        }
    }

    public NativeAdView getNativeAdView() {
        return this.f1229d;
    }

    public NativeTemplateStyle getStyles() {
        return this.f1227b;
    }

    public String getTemplateTypeName() {
        int i = this.f1226a;
        if (i == R.layout.gnt_medium_template_view) {
            return "medium_template";
        }
        if (i == R.layout.gnt_small_template_view) {
            return "small_template";
        }
        return i == R.layout.gnt_full_template_view ? "full_template" : "";
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f1229d = findViewById(R.id.native_ad_view);
        this.f1230e = (TextView) findViewById(R.id.primary);
        this.f1231f = (TextView) findViewById(R.id.secondary);
        this.h = (TextView) findViewById(R.id.body);
        RatingBar ratingBar = (RatingBar) findViewById(R.id.rating_bar);
        this.g = ratingBar;
        ratingBar.setEnabled(false);
        this.k = (Button) findViewById(R.id.cta);
        this.i = (ImageView) findViewById(R.id.icon);
        this.j = findViewById(R.id.media_view);
        this.l = (ConstraintLayout) findViewById(R.id.background);
    }

    public void setNativeAd(NativeAd nativeAd) {
        this.f1228c = nativeAd;
        if (c()) {
            String store = nativeAd.getStore();
            String advertiser = nativeAd.getAdvertiser();
            String headline = nativeAd.getHeadline();
            String body = nativeAd.getBody();
            String callToAction = nativeAd.getCallToAction();
            Double starRating = nativeAd.getStarRating();
            NativeAd.Image icon = nativeAd.getIcon();
            this.f1229d.setCallToActionView(this.k);
            this.f1229d.setHeadlineView(this.f1230e);
            this.f1229d.setMediaView(this.j);
            this.f1231f.setVisibility(0);
            if (a(nativeAd)) {
                this.f1229d.setStoreView(this.f1231f);
            } else if (TextUtils.isEmpty(advertiser)) {
                store = "";
            } else {
                this.f1229d.setAdvertiserView(this.f1231f);
                store = advertiser;
            }
            this.f1230e.setText(headline);
            this.k.setText(callToAction);
            if (starRating == null || starRating.doubleValue() <= AudioStats.AUDIO_AMPLITUDE_NONE) {
                this.f1231f.setText(store);
                this.f1231f.setVisibility(0);
                this.g.setVisibility(8);
            } else {
                this.f1231f.setVisibility(8);
                this.g.setVisibility(0);
                this.g.setRating(starRating.floatValue());
                this.f1229d.setStarRatingView(this.g);
            }
            if (icon != null) {
                this.i.setVisibility(0);
                this.i.setImageDrawable(icon.getDrawable());
                this.f1229d.setIconView(this.i);
            } else {
                this.i.setVisibility(8);
            }
            TextView textView = this.h;
            if (textView != null) {
                textView.setText(body);
                this.f1229d.setBodyView(this.h);
            }
            this.f1229d.setNativeAd(nativeAd);
        }
    }

    public void setStyles(NativeTemplateStyle nativeTemplateStyle) {
        this.f1227b = nativeTemplateStyle;
        b();
    }

    public TemplateView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        d(context, attributeSet);
    }

    public TemplateView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        d(context, attributeSet);
    }
}
