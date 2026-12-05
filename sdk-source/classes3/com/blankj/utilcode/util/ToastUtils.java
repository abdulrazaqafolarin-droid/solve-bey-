package com.blankj.utilcode.util;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.CallSuper;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.bumptech.glide.request.target.Target;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class ToastUtils {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ToastUtils f52l = make();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static WeakReference<IToast> f53m;
    public String a;
    public int b = -1;
    public int c = -1;
    public int d = -1;
    public int e = -16777217;
    public int f = -1;
    public int g = -16777217;
    public int h = -1;
    public boolean i = false;
    public Drawable[] j = new Drawable[4];
    public boolean k = false;

    public static abstract class AbsToast implements IToast {
        public Toast a = new Toast(Utils.getApp());
        public ToastUtils b;
        public View c;

        public AbsToast(ToastUtils toastUtils) {
            this.b = toastUtils;
            if (toastUtils.b == -1 && this.b.c == -1 && this.b.d == -1) {
                return;
            }
            this.a.setGravity(this.b.b, this.b.c, this.b.d);
        }

        @Override // com.blankj.utilcode.util.ToastUtils.IToast
        public void a(View view) {
            this.c = view;
            this.a.setView(view);
        }

        @Override // com.blankj.utilcode.util.ToastUtils.IToast
        public void c(CharSequence charSequence) {
            View viewR = this.b.r(charSequence);
            if (viewR != null) {
                a(viewR);
                e();
                return;
            }
            View view = this.a.getView();
            this.c = view;
            if (view == null || view.findViewById(R.id.message) == null) {
                a(UtilsBridge.G0(com.blankj.utilcode.R.layout.utils_toast_view));
            }
            TextView textView = (TextView) this.c.findViewById(R.id.message);
            textView.setText(charSequence);
            if (this.b.g != -16777217) {
                textView.setTextColor(this.b.g);
            }
            if (this.b.h != -1) {
                textView.setTextSize(this.b.h);
            }
            f(textView);
            e();
        }

        @Override // com.blankj.utilcode.util.ToastUtils.IToast
        @CallSuper
        public void cancel() {
            Toast toast = this.a;
            if (toast != null) {
                toast.cancel();
            }
            this.a = null;
            this.c = null;
        }

        public View d(int i) {
            Bitmap bitmapF1 = UtilsBridge.f1(this.c);
            ImageView imageView = new ImageView(Utils.getApp());
            imageView.setTag("TAG_TOAST" + i);
            imageView.setImageBitmap(bitmapF1);
            return imageView;
        }

        public final void e() {
            if (UtilsBridge.x0()) {
                a(d(-1));
            }
        }

        public final void f(TextView textView) {
            if (this.b.f != -1) {
                this.c.setBackgroundResource(this.b.f);
                textView.setBackgroundColor(0);
                return;
            }
            if (this.b.e != -16777217) {
                Drawable background = this.c.getBackground();
                Drawable background2 = textView.getBackground();
                if (background != null && background2 != null) {
                    background.mutate().setColorFilter(new PorterDuffColorFilter(this.b.e, PorterDuff.Mode.SRC_IN));
                    textView.setBackgroundColor(0);
                } else if (background != null) {
                    background.mutate().setColorFilter(new PorterDuffColorFilter(this.b.e, PorterDuff.Mode.SRC_IN));
                } else if (background2 != null) {
                    background2.mutate().setColorFilter(new PorterDuffColorFilter(this.b.e, PorterDuff.Mode.SRC_IN));
                } else {
                    this.c.setBackgroundColor(this.b.e);
                }
            }
        }
    }

    public static final class ActivityToast extends AbsToast {
        public static int f;
        public Utils.ActivityLifecycleCallbacks d;
        public IToast e;

        public ActivityToast(ToastUtils toastUtils) {
            super(toastUtils);
        }

        @Override // com.blankj.utilcode.util.ToastUtils.IToast
        public void b(int i) {
            if (this.a == null) {
                return;
            }
            if (!UtilsBridge.q0()) {
                this.e = k(i);
                return;
            }
            boolean z2 = false;
            for (Activity activity : UtilsBridge.J()) {
                if (UtilsBridge.o0(activity)) {
                    if (z2) {
                        l(activity, f, true);
                    } else {
                        this.e = m(activity, i);
                        z2 = true;
                    }
                }
            }
            if (!z2) {
                this.e = k(i);
                return;
            }
            j();
            UtilsBridge.V0(new Runnable() { // from class: com.blankj.utilcode.util.ToastUtils.ActivityToast.1
                @Override // java.lang.Runnable
                public void run() {
                    ActivityToast.this.cancel();
                }
            }, i == 0 ? 2000L : 3500L);
            f++;
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbsToast, com.blankj.utilcode.util.ToastUtils.IToast
        public void cancel() {
            Window window;
            if (i()) {
                n();
                for (Activity activity : UtilsBridge.J()) {
                    if (UtilsBridge.o0(activity) && (window = activity.getWindow()) != null) {
                        ViewGroup viewGroup = (ViewGroup) window.getDecorView();
                        StringBuilder sb = new StringBuilder();
                        sb.append("TAG_TOAST");
                        sb.append(f - 1);
                        View viewFindViewWithTag = viewGroup.findViewWithTag(sb.toString());
                        if (viewFindViewWithTag != null) {
                            try {
                                viewGroup.removeView(viewFindViewWithTag);
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
            }
            IToast iToast = this.e;
            if (iToast != null) {
                iToast.cancel();
                this.e = null;
            }
            super.cancel();
        }

        public final boolean i() {
            return this.d != null;
        }

        public final void j() {
            final int i = f;
            Utils.ActivityLifecycleCallbacks activityLifecycleCallbacks = new Utils.ActivityLifecycleCallbacks() { // from class: com.blankj.utilcode.util.ToastUtils.ActivityToast.2
                @Override // com.blankj.utilcode.util.Utils.ActivityLifecycleCallbacks
                public void onActivityCreated(@NonNull Activity activity) {
                    if (ActivityToast.this.i()) {
                        ActivityToast.this.l(activity, i, false);
                    }
                }
            };
            this.d = activityLifecycleCallbacks;
            UtilsBridge.b(activityLifecycleCallbacks);
        }

        public final IToast k(int i) {
            SystemToast systemToast = new SystemToast(this.b);
            systemToast.a = this.a;
            systemToast.b(i);
            return systemToast;
        }

        public final void l(Activity activity, int i, boolean z2) {
            Window window = activity.getWindow();
            if (window != null) {
                ViewGroup viewGroup = (ViewGroup) window.getDecorView();
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = this.a.getGravity();
                layoutParams.bottomMargin = this.a.getYOffset() + UtilsBridge.a0();
                layoutParams.topMargin = this.a.getYOffset() + UtilsBridge.e0();
                layoutParams.leftMargin = this.a.getXOffset();
                View viewD = d(i);
                if (z2) {
                    viewD.setAlpha(0.0f);
                    viewD.animate().alpha(1.0f).setDuration(200L).start();
                }
                viewGroup.addView(viewD, layoutParams);
            }
        }

        public final IToast m(Activity activity, int i) {
            WindowManagerToast windowManagerToast = new WindowManagerToast(this.b, activity.getWindowManager(), 99);
            windowManagerToast.c = d(-1);
            windowManagerToast.a = this.a;
            windowManagerToast.b(i);
            return windowManagerToast;
        }

        public final void n() {
            UtilsBridge.S0(this.d);
            this.d = null;
        }
    }

    public interface IToast {
        void a(View view);

        void b(int i);

        void c(CharSequence charSequence);

        void cancel();
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface MODE {
        public static final String DARK = "dark";
        public static final String LIGHT = "light";
    }

    public static final class SystemToast extends AbsToast {

        public static class SafeHandler extends Handler {
            public Handler a;

            @Override // android.os.Handler
            public void dispatchMessage(@NonNull Message message) {
                try {
                    this.a.dispatchMessage(message);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // android.os.Handler
            public void handleMessage(@NonNull Message message) {
                this.a.handleMessage(message);
            }
        }

        public SystemToast(ToastUtils toastUtils) {
            super(toastUtils);
        }

        @Override // com.blankj.utilcode.util.ToastUtils.IToast
        public void b(int i) {
            Toast toast = this.a;
            if (toast == null) {
                return;
            }
            toast.setDuration(i);
            this.a.show();
        }
    }

    public static final class UtilsMaxWidthRelativeLayout extends RelativeLayout {
        public static final int a = UtilsBridge.w(80.0f);

        public UtilsMaxWidthRelativeLayout(Context context) {
            super(context);
        }

        @Override // android.widget.RelativeLayout, android.view.View
        public void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(UtilsBridge.K() - a, Target.SIZE_ORIGINAL), i2);
        }

        public UtilsMaxWidthRelativeLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public UtilsMaxWidthRelativeLayout(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
        }
    }

    public static void cancel() {
        UtilsBridge.U0(new Runnable() { // from class: com.blankj.utilcode.util.ToastUtils.1
            @Override // java.lang.Runnable
            public void run() {
                if (ToastUtils.f53m != null) {
                    IToast iToast = (IToast) ToastUtils.f53m.get();
                    if (iToast != null) {
                        iToast.cancel();
                    }
                    WeakReference unused = ToastUtils.f53m = null;
                }
            }
        });
    }

    @NonNull
    public static ToastUtils getDefaultMaker() {
        return f52l;
    }

    public static CharSequence m(CharSequence charSequence) {
        if (charSequence == null) {
            return "toast null";
        }
        return charSequence.length() == 0 ? "toast nothing" : charSequence;
    }

    @NonNull
    public static ToastUtils make() {
        return new ToastUtils();
    }

    public static IToast n(ToastUtils toastUtils) {
        if (toastUtils.k || !NotificationManagerCompat.from(Utils.getApp()).areNotificationsEnabled() || UtilsBridge.v0()) {
            return UtilsBridge.v0() ? new WindowManagerToast(toastUtils, 2038) : new ActivityToast(toastUtils);
        }
        return new SystemToast(toastUtils);
    }

    public static void o(@NonNull View view, int i, ToastUtils toastUtils) {
        p(view, null, i, toastUtils);
    }

    public static void p(@Nullable final View view, @Nullable final CharSequence charSequence, final int i, @NonNull ToastUtils toastUtils) {
        UtilsBridge.U0(new Runnable() { // from class: com.blankj.utilcode.util.ToastUtils.2
            @Override // java.lang.Runnable
            public void run() {
                ToastUtils.cancel();
                IToast iToastN = ToastUtils.n(ToastUtils.this);
                WeakReference unused = ToastUtils.f53m = new WeakReference(iToastN);
                View view2 = view;
                if (view2 != null) {
                    iToastN.a(view2);
                } else {
                    iToastN.c(charSequence);
                }
                iToastN.b(i);
            }
        });
    }

    public static void q(@Nullable CharSequence charSequence, int i, ToastUtils toastUtils) {
        p(null, m(charSequence), i, toastUtils);
    }

    public static void showLong(@Nullable CharSequence charSequence) {
        q(charSequence, 1, f52l);
    }

    public static void showShort(@Nullable CharSequence charSequence) {
        q(charSequence, 0, f52l);
    }

    public final int l() {
        return this.i ? 1 : 0;
    }

    public final View r(CharSequence charSequence) {
        if (!MODE.DARK.equals(this.a) && !MODE.LIGHT.equals(this.a)) {
            Drawable[] drawableArr = this.j;
            if (drawableArr[0] == null && drawableArr[1] == null && drawableArr[2] == null && drawableArr[3] == null) {
                return null;
            }
        }
        View viewG0 = UtilsBridge.G0(com.blankj.utilcode.R.layout.utils_toast_view);
        TextView textView = (TextView) viewG0.findViewById(R.id.message);
        if (MODE.DARK.equals(this.a)) {
            ((GradientDrawable) viewG0.getBackground().mutate()).setColor(Color.parseColor("#BB000000"));
            textView.setTextColor(-1);
        }
        textView.setText(charSequence);
        if (this.j[0] != null) {
            View viewFindViewById = viewG0.findViewById(com.blankj.utilcode.R.id.utvLeftIconView);
            ViewCompat.setBackground(viewFindViewById, this.j[0]);
            viewFindViewById.setVisibility(0);
        }
        if (this.j[1] != null) {
            View viewFindViewById2 = viewG0.findViewById(com.blankj.utilcode.R.id.utvTopIconView);
            ViewCompat.setBackground(viewFindViewById2, this.j[1]);
            viewFindViewById2.setVisibility(0);
        }
        if (this.j[2] != null) {
            View viewFindViewById3 = viewG0.findViewById(com.blankj.utilcode.R.id.utvRightIconView);
            ViewCompat.setBackground(viewFindViewById3, this.j[2]);
            viewFindViewById3.setVisibility(0);
        }
        if (this.j[3] != null) {
            View viewFindViewById4 = viewG0.findViewById(com.blankj.utilcode.R.id.utvBottomIconView);
            ViewCompat.setBackground(viewFindViewById4, this.j[3]);
            viewFindViewById4.setVisibility(0);
        }
        return viewG0;
    }

    @NonNull
    public final ToastUtils setBgColor(@ColorInt int i) {
        this.e = i;
        return this;
    }

    @NonNull
    public final ToastUtils setBgResource(@DrawableRes int i) {
        this.f = i;
        return this;
    }

    @NonNull
    public final ToastUtils setBottomIcon(int i) {
        return setBottomIcon(ContextCompat.getDrawable(Utils.getApp(), i));
    }

    @NonNull
    public final ToastUtils setDurationIsLong(boolean z2) {
        this.i = z2;
        return this;
    }

    @NonNull
    public final ToastUtils setGravity(int i, int i2, int i3) {
        this.b = i;
        this.c = i2;
        this.d = i3;
        return this;
    }

    @NonNull
    public final ToastUtils setLeftIcon(@DrawableRes int i) {
        return setLeftIcon(ContextCompat.getDrawable(Utils.getApp(), i));
    }

    @NonNull
    public final ToastUtils setMode(String str) {
        this.a = str;
        return this;
    }

    @NonNull
    public final ToastUtils setNotUseSystemToast() {
        this.k = true;
        return this;
    }

    @NonNull
    public final ToastUtils setRightIcon(@DrawableRes int i) {
        return setRightIcon(ContextCompat.getDrawable(Utils.getApp(), i));
    }

    @NonNull
    public final ToastUtils setTextColor(@ColorInt int i) {
        this.g = i;
        return this;
    }

    @NonNull
    public final ToastUtils setTextSize(int i) {
        this.h = i;
        return this;
    }

    @NonNull
    public final ToastUtils setTopIcon(@DrawableRes int i) {
        return setTopIcon(ContextCompat.getDrawable(Utils.getApp(), i));
    }

    public final void show(@Nullable CharSequence charSequence) {
        q(charSequence, l(), this);
    }

    public static void showLong(@StringRes int i) {
        q(UtilsBridge.f0(i), 1, f52l);
    }

    public static void showShort(@StringRes int i) {
        q(UtilsBridge.f0(i), 0, f52l);
    }

    @NonNull
    public final ToastUtils setBottomIcon(@Nullable Drawable drawable) {
        this.j[3] = drawable;
        return this;
    }

    @NonNull
    public final ToastUtils setLeftIcon(@Nullable Drawable drawable) {
        this.j[0] = drawable;
        return this;
    }

    @NonNull
    public final ToastUtils setRightIcon(@Nullable Drawable drawable) {
        this.j[2] = drawable;
        return this;
    }

    @NonNull
    public final ToastUtils setTopIcon(@Nullable Drawable drawable) {
        this.j[1] = drawable;
        return this;
    }

    public final void show(@StringRes int i) {
        q(UtilsBridge.f0(i), l(), this);
    }

    public static void showLong(@StringRes int i, Object... objArr) {
        q(UtilsBridge.g0(i, objArr), 1, f52l);
    }

    public static void showShort(@StringRes int i, Object... objArr) {
        q(UtilsBridge.g0(i, objArr), 0, f52l);
    }

    public final void show(@StringRes int i, Object... objArr) {
        q(UtilsBridge.g0(i, objArr), l(), this);
    }

    public static final class WindowManagerToast extends AbsToast {
        public WindowManager d;
        public WindowManager.LayoutParams e;

        public WindowManagerToast(ToastUtils toastUtils, int i) {
            super(toastUtils);
            this.e = new WindowManager.LayoutParams();
            this.d = (WindowManager) Utils.getApp().getSystemService("window");
            this.e.type = i;
        }

        @Override // com.blankj.utilcode.util.ToastUtils.IToast
        public void b(int i) {
            if (this.a == null) {
                return;
            }
            WindowManager.LayoutParams layoutParams = this.e;
            layoutParams.height = -2;
            layoutParams.width = -2;
            layoutParams.format = -3;
            layoutParams.windowAnimations = R.style.Animation.Toast;
            layoutParams.setTitle("ToastWithoutNotification");
            WindowManager.LayoutParams layoutParams2 = this.e;
            layoutParams2.flags = 152;
            layoutParams2.packageName = Utils.getApp().getPackageName();
            this.e.gravity = this.a.getGravity();
            WindowManager.LayoutParams layoutParams3 = this.e;
            int i2 = layoutParams3.gravity;
            if ((i2 & 7) == 7) {
                layoutParams3.horizontalWeight = 1.0f;
            }
            if ((i2 & 112) == 112) {
                layoutParams3.verticalWeight = 1.0f;
            }
            layoutParams3.x = this.a.getXOffset();
            this.e.y = this.a.getYOffset();
            this.e.horizontalMargin = this.a.getHorizontalMargin();
            this.e.verticalMargin = this.a.getVerticalMargin();
            try {
                WindowManager windowManager = this.d;
                if (windowManager != null) {
                    windowManager.addView(this.c, this.e);
                }
            } catch (Exception unused) {
            }
            UtilsBridge.V0(new Runnable() { // from class: com.blankj.utilcode.util.ToastUtils.WindowManagerToast.1
                @Override // java.lang.Runnable
                public void run() {
                    WindowManagerToast.this.cancel();
                }
            }, i == 0 ? 2000L : 3500L);
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbsToast, com.blankj.utilcode.util.ToastUtils.IToast
        public void cancel() {
            try {
                WindowManager windowManager = this.d;
                if (windowManager != null) {
                    windowManager.removeViewImmediate(this.c);
                    this.d = null;
                }
            } catch (Exception unused) {
            }
            super.cancel();
        }

        public WindowManagerToast(ToastUtils toastUtils, WindowManager windowManager, int i) {
            super(toastUtils);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            this.e = layoutParams;
            this.d = windowManager;
            layoutParams.type = i;
        }
    }

    public static void showLong(@Nullable String str, Object... objArr) {
        q(UtilsBridge.F(str, objArr), 1, f52l);
    }

    public static void showShort(@Nullable String str, Object... objArr) {
        q(UtilsBridge.F(str, objArr), 0, f52l);
    }

    public final void show(@Nullable String str, Object... objArr) {
        q(UtilsBridge.F(str, objArr), l(), this);
    }

    public final void show(@NonNull View view) {
        o(view, l(), this);
    }
}
