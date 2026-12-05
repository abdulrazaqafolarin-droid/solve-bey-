package com.blankj.utilcode.util;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.IntRange;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.snackbar.Snackbar;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class SnackbarUtils {
    public static final int LENGTH_INDEFINITE = -2;
    public static final int LENGTH_LONG = 0;
    public static final int LENGTH_SHORT = -1;
    public static WeakReference<Snackbar> k;
    public View a;
    public CharSequence b;
    public int c;
    public int d;
    public int e;
    public int f;
    public CharSequence g;
    public int h;
    public View.OnClickListener i;
    public int j;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Duration {
    }

    public SnackbarUtils(View view) {
        b();
        this.a = view;
    }

    public static ViewGroup a(View view) {
        ViewGroup viewGroup = null;
        while (!(view instanceof CoordinatorLayout)) {
            if (view instanceof FrameLayout) {
                if (view.getId() == 16908290) {
                    return (ViewGroup) view;
                }
                viewGroup = (ViewGroup) view;
            }
            if (view != null) {
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            if (view == null) {
                return viewGroup;
            }
        }
        return (ViewGroup) view;
    }

    public static void addView(@LayoutRes int i, @NonNull ViewGroup.LayoutParams layoutParams) {
        Snackbar.SnackbarLayout view = getView();
        if (view != null) {
            view.setPadding(0, 0, 0, 0);
            view.addView(LayoutInflater.from(view.getContext()).inflate(i, (ViewGroup) null), -1, layoutParams);
        }
    }

    public static void dismiss() {
        WeakReference<Snackbar> weakReference = k;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        k.get().dismiss();
        k = null;
    }

    public static View getView() {
        Snackbar snackbar = k.get();
        if (snackbar == null) {
            return null;
        }
        return snackbar.getView();
    }

    public static SnackbarUtils with(@NonNull View view) {
        return new SnackbarUtils(view);
    }

    public final void b() {
        this.b = "";
        this.c = -16777217;
        this.d = -16777217;
        this.e = -1;
        this.f = -1;
        this.g = "";
        this.h = -16777217;
        this.j = 0;
    }

    public SnackbarUtils setAction(@NonNull CharSequence charSequence, @NonNull View.OnClickListener onClickListener) {
        return setAction(charSequence, -16777217, onClickListener);
    }

    public SnackbarUtils setBgColor(@ColorInt int i) {
        this.d = i;
        return this;
    }

    public SnackbarUtils setBgResource(@DrawableRes int i) {
        this.e = i;
        return this;
    }

    public SnackbarUtils setBottomMargin(@IntRange(from = 1) int i) {
        this.j = i;
        return this;
    }

    public SnackbarUtils setDuration(int i) {
        this.f = i;
        return this;
    }

    public SnackbarUtils setMessage(@NonNull CharSequence charSequence) {
        this.b = charSequence;
        return this;
    }

    public SnackbarUtils setMessageColor(@ColorInt int i) {
        this.c = i;
        return this;
    }

    public Snackbar show() {
        return show(false);
    }

    public void showError() {
        showError(false);
    }

    public void showSuccess() {
        showSuccess(false);
    }

    public void showWarning() {
        showWarning(false);
    }

    public SnackbarUtils setAction(@NonNull CharSequence charSequence, @ColorInt int i, @NonNull View.OnClickListener onClickListener) {
        this.g = charSequence;
        this.h = i;
        this.i = onClickListener;
        return this;
    }

    public Snackbar show(boolean z2) {
        CoordinatorLayout coordinatorLayout = this.a;
        if (coordinatorLayout == null) {
            return null;
        }
        if (z2) {
            ViewGroup viewGroupA = a(coordinatorLayout);
            CoordinatorLayout coordinatorLayoutFindViewWithTag = viewGroupA.findViewWithTag("topSnackBarCoordinatorLayout");
            if (coordinatorLayoutFindViewWithTag == null) {
                coordinatorLayoutFindViewWithTag = new CoordinatorLayout(coordinatorLayout.getContext());
                coordinatorLayoutFindViewWithTag.setTag("topSnackBarCoordinatorLayout");
                coordinatorLayoutFindViewWithTag.setRotation(180.0f);
                coordinatorLayoutFindViewWithTag.setElevation(100.0f);
                viewGroupA.addView((View) coordinatorLayoutFindViewWithTag, -1, -1);
            }
            coordinatorLayout = coordinatorLayoutFindViewWithTag;
        }
        if (this.c != -16777217) {
            SpannableString spannableString = new SpannableString(this.b);
            spannableString.setSpan(new ForegroundColorSpan(this.c), 0, spannableString.length(), 33);
            k = new WeakReference<>(Snackbar.make(coordinatorLayout, spannableString, this.f));
        } else {
            k = new WeakReference<>(Snackbar.make(coordinatorLayout, this.b, this.f));
        }
        Snackbar snackbar = k.get();
        Snackbar.SnackbarLayout view = snackbar.getView();
        if (z2) {
            for (int i = 0; i < view.getChildCount(); i++) {
                view.getChildAt(i).setRotation(180.0f);
            }
        }
        int i2 = this.e;
        if (i2 != -1) {
            view.setBackgroundResource(i2);
        } else {
            int i3 = this.d;
            if (i3 != -16777217) {
                view.setBackgroundColor(i3);
            }
        }
        if (this.j != 0) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin = this.j;
        }
        if (this.g.length() > 0 && this.i != null) {
            int i4 = this.h;
            if (i4 != -16777217) {
                snackbar.setActionTextColor(i4);
            }
            snackbar.setAction(this.g, this.i);
        }
        snackbar.show();
        return snackbar;
    }

    public void showError(boolean z2) {
        this.d = -65536;
        this.c = -1;
        this.h = -1;
        show(z2);
    }

    public void showSuccess(boolean z2) {
        this.d = -13912576;
        this.c = -1;
        this.h = -1;
        show(z2);
    }

    public void showWarning(boolean z2) {
        this.d = -16128;
        this.c = -1;
        this.h = -1;
        show(z2);
    }

    public static void addView(@NonNull View view, @NonNull ViewGroup.LayoutParams layoutParams) {
        Snackbar.SnackbarLayout view2 = getView();
        if (view2 != null) {
            view2.setPadding(0, 0, 0, 0);
            view2.addView(view, layoutParams);
        }
    }
}
