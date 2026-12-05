package com.github.boybeak.skbglobal;

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: KeyboardObserver.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
@Metadata(d1 = {"\u0000q\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001-\u0018\u0000 E2\u00020\u0001:\u0002FEB\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\"\u0010!\u001a\u0010\u0012\f\u0012\n \u001e*\u0004\u0018\u00010\u00020\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001b\u0010(\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b\u001f\u0010%R\u0014\u0010+\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010*R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010*R\u0014\u0010/\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u000e048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R$\u0010:\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b9\u0010\u0018\u001a\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010\u0018R\u0018\u0010A\u001a\u00020?*\u00020>8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010@R\u0016\u0010D\u001a\u0004\u0018\u00010B8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010C¨\u0006G"}, d2 = {"Lcom/github/boybeak/skbglobal/KeyboardObserver;", "", "Landroid/app/Activity;", "activity", "", "showDebug", "<init>", "(Landroid/app/Activity;Z)V", "notifyNow", "", "watch", "(Z)V", "unwatch", "()V", "Lcom/github/boybeak/skbglobal/KeyboardObserver$Callback;", "callback", "addCallback", "(Lcom/github/boybeak/skbglobal/KeyboardObserver$Callback;)V", "removeCallback", "Landroid/widget/PopupWindow;", "h", "(Landroid/app/Activity;)Landroid/widget/PopupWindow;", "g", "a", "Z", "", "b", "F", "density", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "c", "Ljava/lang/ref/WeakReference;", "activityRef", "d", "Lkotlin/Lazy;", "f", "()Landroid/widget/PopupWindow;", "rulerPopWin", "e", "cursorPopWin", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "rulerRect", "cursorRect", "com/github/boybeak/skbglobal/KeyboardObserver$rulerLayoutChangeListener$1", "Lcom/github/boybeak/skbglobal/KeyboardObserver$rulerLayoutChangeListener$1;", "rulerLayoutChangeListener", "Landroid/view/View$OnLayoutChangeListener;", "i", "Landroid/view/View$OnLayoutChangeListener;", "cursorLayoutChangeListener", "Ljava/util/LinkedList;", "j", "Ljava/util/LinkedList;", "callbacks", "<set-?>", "k", "isWatching", "()Z", "l", "notifyOnceWatch", "", "", "(Ljava/lang/Number;)I", "dp", "Landroid/view/View;", "()Landroid/view/View;", "decorView", "Companion", "Callback", "skb-global_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class KeyboardObserver {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean showDebug;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final float density;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final WeakReference<Activity> activityRef;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy rulerPopWin;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy cursorPopWin;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Rect rulerRect;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Rect cursorRect;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final KeyboardObserver$rulerLayoutChangeListener$1 rulerLayoutChangeListener;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final View.OnLayoutChangeListener cursorLayoutChangeListener;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final LinkedList<Callback> callbacks;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean isWatching;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public boolean notifyOnceWatch;

    /* JADX INFO: compiled from: KeyboardObserver.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/github/boybeak/skbglobal/KeyboardObserver$Callback;", "", "onKeyboardHeightChanged", "", ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, "", "skb-global_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface Callback {
        void onKeyboardHeightChanged(int height);
    }

    /* JADX INFO: compiled from: KeyboardObserver.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/github/boybeak/skbglobal/KeyboardObserver$Companion;", "", "()V", "create", "Lcom/github/boybeak/skbglobal/KeyboardObserver;", "activity", "Landroid/app/Activity;", "showDebug", "", "skb-global_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ KeyboardObserver create$default(Companion companion, Activity activity, boolean z2, int i, Object obj) {
            if ((i & 2) != 0) {
                z2 = false;
            }
            return companion.create(activity, z2);
        }

        @NotNull
        public final KeyboardObserver create(@NotNull Activity activity, boolean showDebug) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return new KeyboardObserver(activity, showDebug, null);
        }

        public Companion() {
        }
    }

    public /* synthetic */ KeyboardObserver(Activity activity, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity, z2);
    }

    public static final void b(KeyboardObserver keyboardObserver, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Intrinsics.checkNotNullParameter(keyboardObserver, "this$0");
        if (keyboardObserver.f().isShowing()) {
            keyboardObserver.f().dismiss();
        }
        keyboardObserver.f().showAtLocation(keyboardObserver.d(), 8388693, 0, 0);
        keyboardObserver.f().getContentView().addOnLayoutChangeListener(keyboardObserver.rulerLayoutChangeListener);
    }

    public static /* synthetic */ void watch$default(KeyboardObserver keyboardObserver, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z2 = false;
        }
        keyboardObserver.watch(z2);
    }

    public final void addCallback(@NotNull Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.callbacks.contains(callback)) {
            return;
        }
        this.callbacks.add(callback);
    }

    public final PopupWindow c() {
        return (PopupWindow) this.cursorPopWin.getValue();
    }

    public final View d() {
        Window window;
        Activity activity = this.activityRef.get();
        if (activity == null || (window = activity.getWindow()) == null) {
            return null;
        }
        return window.getDecorView();
    }

    public final int e(Number number) {
        return (int) (number.floatValue() * this.density);
    }

    public final PopupWindow f() {
        return (PopupWindow) this.rulerPopWin.getValue();
    }

    public final PopupWindow g(Activity activity) {
        View view;
        PopupWindow popupWindow = new PopupWindow(activity);
        if (this.showDebug) {
            FrameLayout frameLayout = new FrameLayout(activity);
            View view2 = new View(activity);
            view2.setBackground(new ColorDrawable(-65536));
            frameLayout.addView(view2, new FrameLayout.LayoutParams(-1, e(1), 80));
            view = frameLayout;
        } else {
            view = new View(activity);
        }
        popupWindow.setContentView(view);
        popupWindow.setBackgroundDrawable(null);
        popupWindow.setWidth(this.showDebug ? e(80) : 1);
        popupWindow.setHeight(-1);
        popupWindow.setElevation(0.0f);
        popupWindow.setSoftInputMode(16);
        popupWindow.setInputMethodMode(1);
        popupWindow.setFocusable(false);
        popupWindow.setTouchable(false);
        popupWindow.setOutsideTouchable(false);
        return popupWindow;
    }

    public final PopupWindow h(Activity activity) {
        View view;
        PopupWindow popupWindow = new PopupWindow(activity);
        if (this.showDebug) {
            TextView textView = new TextView(activity);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setStroke(e(1), -3355444);
            textView.setBackground(gradientDrawable);
            textView.setGravity(81);
            textView.setTextColor(-65536);
            view = textView;
        } else {
            view = new View(activity);
        }
        popupWindow.setContentView(view);
        popupWindow.setBackgroundDrawable(null);
        popupWindow.setWidth(this.showDebug ? e(80) : 1);
        popupWindow.setHeight(-1);
        popupWindow.setElevation(0.0f);
        popupWindow.setFocusable(false);
        popupWindow.setTouchable(false);
        popupWindow.setOutsideTouchable(false);
        return popupWindow;
    }

    /* JADX INFO: renamed from: isWatching, reason: from getter */
    public final boolean getIsWatching() {
        return this.isWatching;
    }

    public final void removeCallback(@NotNull Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callbacks.remove(callback);
    }

    public final void unwatch() {
        c().getContentView().removeOnLayoutChangeListener(this.cursorLayoutChangeListener);
        if (c().isShowing()) {
            c().dismiss();
        }
        f().getContentView().removeOnLayoutChangeListener(this.rulerLayoutChangeListener);
        if (f().isShowing()) {
            f().dismiss();
        }
        this.notifyOnceWatch = false;
        this.isWatching = false;
    }

    public final void watch(boolean notifyNow) {
        this.notifyOnceWatch = notifyNow;
        if (c().isShowing()) {
            return;
        }
        c().showAtLocation(d(), 8388693, 0, 0);
        c().getContentView().addOnLayoutChangeListener(this.cursorLayoutChangeListener);
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [com.github.boybeak.skbglobal.KeyboardObserver$rulerLayoutChangeListener$1] */
    public KeyboardObserver(final Activity activity, boolean z2) {
        this.showDebug = z2;
        this.density = activity.getResources().getDisplayMetrics().density;
        this.activityRef = new WeakReference<>(activity);
        this.rulerPopWin = LazyKt.lazy(new Function0<PopupWindow>() { // from class: com.github.boybeak.skbglobal.KeyboardObserver$rulerPopWin$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final PopupWindow invoke() {
                return this.this$0.h(activity);
            }
        });
        this.cursorPopWin = LazyKt.lazy(new Function0<PopupWindow>() { // from class: com.github.boybeak.skbglobal.KeyboardObserver$cursorPopWin$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final PopupWindow invoke() {
                return this.this$0.g(activity);
            }
        });
        this.rulerRect = new Rect();
        this.cursorRect = new Rect();
        this.rulerLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: com.github.boybeak.skbglobal.KeyboardObserver$rulerLayoutChangeListener$1

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public int lastKeyboardHeight;

            public final void a(int keyboardHeight) {
                if (!this.b.callbacks.isEmpty()) {
                    ArrayList arrayList = new ArrayList(this.b.callbacks);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((KeyboardObserver.Callback) it.next()).onKeyboardHeightChanged(keyboardHeight);
                    }
                    arrayList.clear();
                }
                this.lastKeyboardHeight = keyboardHeight;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(@Nullable View v2, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                this.b.f().getContentView().removeOnLayoutChangeListener(this);
                boolean isWatching = this.b.getIsWatching();
                if (!this.b.getIsWatching()) {
                    this.b.isWatching = true;
                }
                this.b.f().getContentView().getGlobalVisibleRect(this.b.rulerRect);
                this.b.c().getContentView().getGlobalVisibleRect(this.b.cursorRect);
                int i = this.b.rulerRect.bottom - this.b.cursorRect.bottom;
                if (this.b.notifyOnceWatch) {
                    if (!isWatching || i != this.lastKeyboardHeight) {
                        a(i);
                    }
                } else if (!isWatching) {
                    this.lastKeyboardHeight = i;
                } else if (i != this.lastKeyboardHeight) {
                    a(i);
                }
                if (i != this.lastKeyboardHeight) {
                    a(i);
                }
                if (this.b.showDebug) {
                    Intrinsics.checkNotNull(v2, "null cannot be cast to non-null type android.widget.TextView");
                    TextView textView = (TextView) v2;
                    textView.setText(String.valueOf(i));
                    textView.setPadding(0, 0, 0, Math.max(i - textView.getLineHeight(), 0));
                }
            }
        };
        this.cursorLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: com.github.boybeak.skbglobal.a
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                KeyboardObserver.b(this.a, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        };
        this.callbacks = new LinkedList<>();
    }
}
