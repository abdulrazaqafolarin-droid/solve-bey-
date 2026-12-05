package com.tapadoo.alerter;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.annotation.AnimRes;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Alerter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 x2\u00020\u0001:\u0001xB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00002\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00002\b\b\u0001\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\nJ\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\nJ\u0015\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\nJ\u0017\u0010\u0019\u001a\u00020\u00002\b\b\u0001\u0010\u0018\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\nJ\u0015\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\rJ\u0015\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u0011J\u0017\u0010\u001c\u001a\u00020\u00002\b\b\u0001\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\nJ\u0017\u0010\u001e\u001a\u00020\u00002\b\b\u0001\u0010\u001d\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\nJ\u0017\u0010 \u001a\u00020\u00002\b\b\u0001\u0010\u001f\u001a\u00020\u0007¢\u0006\u0004\b \u0010\nJ\u0015\u0010#\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00002\b\b\u0001\u0010%\u001a\u00020\u0007¢\u0006\u0004\b&\u0010\nJ\u0017\u0010(\u001a\u00020\u00002\b\b\u0001\u0010'\u001a\u00020\u0007¢\u0006\u0004\b(\u0010\nJ\u0015\u0010(\u001a\u00020\u00002\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b(\u0010+J\u0015\u0010(\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b(\u0010$J\u0017\u0010-\u001a\u00020\u00002\b\b\u0001\u0010,\u001a\u00020\u0007¢\u0006\u0004\b-\u0010\nJ\u0017\u0010.\u001a\u00020\u00002\b\b\u0001\u0010,\u001a\u00020\u0007¢\u0006\u0004\b.\u0010\nJ\u0017\u00100\u001a\u00020\u00002\b\b\u0001\u0010/\u001a\u00020\u0007¢\u0006\u0004\b0\u0010\nJ\u0015\u00100\u001a\u00020\u00002\u0006\u00102\u001a\u000201¢\u0006\u0004\b0\u00103J\u001f\u00100\u001a\u00020\u00002\b\b\u0001\u0010/\u001a\u00020\u00072\u0006\u00105\u001a\u000204¢\u0006\u0004\b0\u00106J\r\u00107\u001a\u00020\u0000¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u00002\b\b\u0001\u00109\u001a\u00020\u0007¢\u0006\u0004\b:\u0010\nJ\u0015\u0010:\u001a\u00020\u00002\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b:\u0010+J\u0015\u0010:\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b:\u0010$J\u0017\u0010;\u001a\u00020\u00002\b\b\u0001\u0010,\u001a\u00020\u0007¢\u0006\u0004\b;\u0010\nJ\u0017\u0010<\u001a\u00020\u00002\b\b\u0001\u0010,\u001a\u00020\u0007¢\u0006\u0004\b<\u0010\nJ\u0017\u0010=\u001a\u00020\u00002\b\b\u0001\u0010/\u001a\u00020\u0007¢\u0006\u0004\b=\u0010\nJ\u0015\u0010=\u001a\u00020\u00002\u0006\u00102\u001a\u000201¢\u0006\u0004\b=\u00103J\u001f\u0010=\u001a\u00020\u00002\b\b\u0001\u0010/\u001a\u00020\u00072\u0006\u00105\u001a\u000204¢\u0006\u0004\b=\u00106J\u0015\u0010>\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0007¢\u0006\u0004\b>\u0010\nJ\u0015\u0010A\u001a\u00020\u00002\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bA\u0010BJ\u0015\u0010E\u001a\u00020\u00002\u0006\u0010D\u001a\u00020C¢\u0006\u0004\bE\u0010FJ\u0015\u0010I\u001a\u00020\u00002\u0006\u0010H\u001a\u00020G¢\u0006\u0004\bI\u0010JJ\u0015\u0010K\u001a\u00020\u00002\u0006\u0010K\u001a\u00020G¢\u0006\u0004\bK\u0010JJ\u0015\u0010L\u001a\u00020\u00002\u0006\u0010H\u001a\u00020G¢\u0006\u0004\bL\u0010JJ\u0015\u0010M\u001a\u00020\u00002\u0006\u0010M\u001a\u00020G¢\u0006\u0004\bM\u0010JJ\u0015\u0010O\u001a\u00020\u00002\u0006\u0010N\u001a\u00020G¢\u0006\u0004\bO\u0010JJ\u0015\u0010Q\u001a\u00020\u00002\u0006\u0010P\u001a\u00020G¢\u0006\u0004\bQ\u0010JJ\u0015\u0010T\u001a\u00020\u00002\u0006\u0010S\u001a\u00020R¢\u0006\u0004\bT\u0010UJ\u0015\u0010W\u001a\u00020\u00002\u0006\u0010S\u001a\u00020V¢\u0006\u0004\bW\u0010XJ\r\u0010Y\u001a\u00020\u0000¢\u0006\u0004\bY\u00108J\u0015\u0010[\u001a\u00020\u00002\u0006\u0010Z\u001a\u00020G¢\u0006\u0004\b[\u0010JJ\u001b\u0010^\u001a\u00020\u00002\n\b\u0002\u0010]\u001a\u0004\u0018\u00010\\H\u0007¢\u0006\u0004\b^\u0010_J\r\u0010`\u001a\u00020\u0000¢\u0006\u0004\b`\u00108J\u0015\u0010a\u001a\u00020\u00002\u0006\u0010Z\u001a\u00020G¢\u0006\u0004\ba\u0010JJ\u0017\u0010b\u001a\u00020\u00002\b\b\u0001\u0010/\u001a\u00020\u0007¢\u0006\u0004\bb\u0010\nJ\u0017\u0010c\u001a\u00020\u00002\b\b\u0001\u0010/\u001a\u00020\u0007¢\u0006\u0004\bc\u0010\nJ\u0015\u0010e\u001a\u00020\u00002\u0006\u0010d\u001a\u00020G¢\u0006\u0004\be\u0010JJ\u0017\u0010g\u001a\u00020\u00002\b\b\u0001\u0010f\u001a\u00020\u0007¢\u0006\u0004\bg\u0010\nJ\u0017\u0010h\u001a\u00020\u00002\b\b\u0001\u0010f\u001a\u00020\u0007¢\u0006\u0004\bh\u0010\nJ'\u0010k\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u000b2\b\b\u0003\u0010i\u001a\u00020\u00072\u0006\u0010j\u001a\u00020?¢\u0006\u0004\bk\u0010lJ\u0015\u0010m\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bm\u0010\u0011J\u0017\u0010p\u001a\u00020\u00002\u0006\u0010o\u001a\u00020nH\u0007¢\u0006\u0004\bp\u0010qJ\u000f\u0010s\u001a\u0004\u0018\u00010r¢\u0006\u0004\bs\u0010tR\u0018\u0010w\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010v¨\u0006y"}, d2 = {"Lcom/tapadoo/alerter/Alerter;", "", "<init>", "()V", "Lcom/tapadoo/alerter/Alert;", "show", "()Lcom/tapadoo/alerter/Alert;", "", "titleId", "setTitle", "(I)Lcom/tapadoo/alerter/Alerter;", "", "title", "(Ljava/lang/CharSequence;)Lcom/tapadoo/alerter/Alerter;", "Landroid/graphics/Typeface;", "typeface", "setTitleTypeface", "(Landroid/graphics/Typeface;)Lcom/tapadoo/alerter/Alerter;", "textAppearance", "setTitleAppearance", "layoutGravity", "setLayoutGravity", "gravity", "setContentGravity", "textId", "setText", "text", "setTextTypeface", "setTextAppearance", "colorInt", "setBackgroundColorInt", "colorResId", "setBackgroundColorRes", "Landroid/graphics/drawable/Drawable;", "drawable", "setBackgroundDrawable", "(Landroid/graphics/drawable/Drawable;)Lcom/tapadoo/alerter/Alerter;", "drawableResId", "setBackgroundResource", "iconId", "setIcon", "Landroid/graphics/Bitmap;", "bitmap", "(Landroid/graphics/Bitmap;)Lcom/tapadoo/alerter/Alerter;", "size", "setIconSize", "setIconPixelSize", "color", "setIconColorFilter", "Landroid/graphics/ColorFilter;", "colorFilter", "(Landroid/graphics/ColorFilter;)Lcom/tapadoo/alerter/Alerter;", "Landroid/graphics/PorterDuff$Mode;", "mode", "(ILandroid/graphics/PorterDuff$Mode;)Lcom/tapadoo/alerter/Alerter;", "hideIcon", "()Lcom/tapadoo/alerter/Alerter;", "rightIconId", "setRightIcon", "setRightIconSize", "setRightIconPixelSize", "setRightIconColorFilter", "setRightIconPosition", "Landroid/view/View$OnClickListener;", "onClickListener", "setOnClickListener", "(Landroid/view/View$OnClickListener;)Lcom/tapadoo/alerter/Alerter;", "", "milliseconds", "setDuration", "(J)Lcom/tapadoo/alerter/Alerter;", "", "pulse", "enableIconPulse", "(Z)Lcom/tapadoo/alerter/Alerter;", "showIcon", "enableRightIconPulse", "showRightIcon", "enabled", "enableClickAnimation", "infiniteDuration", "enableInfiniteDuration", "Lcom/tapadoo/alerter/OnShowAlertListener;", "listener", "setOnShowListener", "(Lcom/tapadoo/alerter/OnShowAlertListener;)Lcom/tapadoo/alerter/Alerter;", "Lcom/tapadoo/alerter/OnHideAlertListener;", "setOnHideListener", "(Lcom/tapadoo/alerter/OnHideAlertListener;)Lcom/tapadoo/alerter/Alerter;", "enableSwipeToDismiss", "enable", "enableVibration", "Landroid/net/Uri;", "uri", "setSound", "(Landroid/net/Uri;)Lcom/tapadoo/alerter/Alerter;", "disableOutsideTouch", "enableProgress", "setProgressColorRes", "setProgressColorInt", "dismissible", "setDismissable", "animation", "setEnterAnimation", "setExitAnimation", "style", "onClick", "addButton", "(Ljava/lang/CharSequence;ILandroid/view/View$OnClickListener;)Lcom/tapadoo/alerter/Alerter;", "setButtonTypeface", "", "elevation", "setElevation", "(F)Lcom/tapadoo/alerter/Alerter;", "Landroid/view/View;", "getLayoutContainer", "()Landroid/view/View;", "a", "Lcom/tapadoo/alerter/Alert;", "alert", "Companion", "alerter_release"}, k = 1, mv = {1, 4, 1})
public final class Alerter {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static WeakReference<ViewGroup> b;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Alert alert;

    /* JADX INFO: compiled from: Alerter.kt */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\rJ/\u0010\u0011\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0011\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0013J\u001b\u0010\u0014\u001a\u00020\u00102\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J1\u0010\u0016\u001a\u00020\b2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\"\u001a\u00020!8FX\u0087\u0004¢\u0006\f\u0012\u0004\b$\u0010\u0003\u001a\u0004\b\"\u0010#R\u001e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010&¨\u0006'"}, d2 = {"Lcom/tapadoo/alerter/Alerter$Companion;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "layoutId", "Lcom/tapadoo/alerter/Alerter;", "create", "(Landroid/app/Activity;I)Lcom/tapadoo/alerter/Alerter;", "Landroid/app/Dialog;", "dialog", "(Landroid/app/Dialog;I)Lcom/tapadoo/alerter/Alerter;", "Lcom/tapadoo/alerter/OnHideAlertListener;", "listener", "", "clearCurrent", "(Landroid/app/Activity;Landroid/app/Dialog;Lcom/tapadoo/alerter/OnHideAlertListener;)V", "(Landroid/app/Activity;Lcom/tapadoo/alerter/OnHideAlertListener;)V", "hide", "(Lcom/tapadoo/alerter/OnHideAlertListener;)V", "a", "(Landroid/app/Activity;Landroid/app/Dialog;I)Lcom/tapadoo/alerter/Alerter;", "Landroid/view/ViewGroup;", "decorView", "c", "(Landroid/view/ViewGroup;Lcom/tapadoo/alerter/OnHideAlertListener;)V", "Lcom/tapadoo/alerter/Alert;", "childView", "Ljava/lang/Runnable;", "b", "(Lcom/tapadoo/alerter/Alert;Lcom/tapadoo/alerter/OnHideAlertListener;)Ljava/lang/Runnable;", "", "isShowing", "()Z", "isShowing$annotations", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "alerter_release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        public Companion() {
        }

        public static /* synthetic */ void clearCurrent$default(Companion companion, Activity activity, Dialog dialog, OnHideAlertListener onHideAlertListener, int i, Object obj) {
            if ((i & 4) != 0) {
                onHideAlertListener = null;
            }
            companion.clearCurrent(activity, dialog, onHideAlertListener);
        }

        public static /* synthetic */ Alerter create$default(Companion companion, Activity activity, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = R.layout.alerter_alert_default_layout;
            }
            return companion.create(activity, i);
        }

        public static /* synthetic */ void hide$default(Companion companion, OnHideAlertListener onHideAlertListener, int i, Object obj) {
            if ((i & 1) != 0) {
                onHideAlertListener = null;
            }
            companion.hide(onHideAlertListener);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v1 */
        /* JADX WARN: Type inference failed for: r12v5, types: [com.tapadoo.alerter.Alert] */
        /* JADX WARN: Type inference failed for: r12v9 */
        /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.jvm.internal.DefaultConstructorMarker] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v4, types: [com.tapadoo.alerter.Alert] */
        /* JADX WARN: Type inference failed for: r1v8 */
        @JvmStatic
        public final Alerter a(Activity activity, Dialog dialog, @LayoutRes int layoutId) {
            ?? alert;
            Window window;
            Window it;
            ?? alert2 = 0;
            alert2 = 0;
            Alerter alerter = new Alerter(alert2);
            clearCurrent$default(this, activity, dialog, null, 4, null);
            if (dialog == null || (it = dialog.getWindow()) == null) {
                if (activity != null && (window = activity.getWindow()) != null) {
                    View decorView = window.getDecorView();
                    if (decorView == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
                    }
                    Alerter.b = new WeakReference((ViewGroup) decorView);
                    View decorView2 = window.getDecorView();
                    Intrinsics.checkNotNullExpressionValue(decorView2, "it.decorView");
                    Context context = decorView2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "it.decorView.context");
                    alert2 = new Alert(context, layoutId, null, 0, 12, null);
                }
                alert = alert2;
            } else {
                Intrinsics.checkNotNullExpressionValue(it, "it");
                View decorView3 = it.getDecorView();
                if (decorView3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
                }
                Alerter.b = new WeakReference((ViewGroup) decorView3);
                View decorView4 = it.getDecorView();
                Intrinsics.checkNotNullExpressionValue(decorView4, "it.decorView");
                Context context2 = decorView4.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "it.decorView.context");
                alert = new Alert(context2, layoutId, null, 0, 12, null);
            }
            alerter.alert = alert;
            return alerter;
        }

        public final Runnable b(final Alert childView, final OnHideAlertListener listener) {
            return new Runnable() { // from class: com.tapadoo.alerter.Alerter$Companion$getRemoveViewRunnable$1
                @Override // java.lang.Runnable
                public final void run() {
                    Alert alert = childView;
                    if (alert != null) {
                        ViewParent parent = alert.getParent();
                        if (!(parent instanceof ViewGroup)) {
                            parent = null;
                        }
                        ViewGroup viewGroup = (ViewGroup) parent;
                        if (viewGroup != null) {
                            viewGroup.removeView(childView);
                        }
                    }
                    OnHideAlertListener onHideAlertListener = listener;
                    if (onHideAlertListener != null) {
                        onHideAlertListener.onHide();
                    }
                }
            };
        }

        public final void c(ViewGroup decorView, OnHideAlertListener listener) {
            Alert alert;
            int childCount = decorView.getChildCount();
            if (childCount < 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (decorView.getChildAt(i) instanceof Alert) {
                    View childAt = decorView.getChildAt(i);
                    if (childAt == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.tapadoo.alerter.Alert");
                    }
                    alert = (Alert) childAt;
                } else {
                    alert = null;
                }
                if (alert != null && alert.getWindowToken() != null) {
                    ViewCompat.animate(alert).alpha(0.0f).withEndAction(b(alert, listener));
                }
                if (i == childCount) {
                    return;
                } else {
                    i++;
                }
            }
        }

        @JvmStatic
        @JvmOverloads
        public final void clearCurrent(@Nullable Activity activity) {
            clearCurrent$default(this, activity, null, 2, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Alerter create(@NotNull Activity activity) {
            return create$default(this, activity, 0, 2, (Object) null);
        }

        @JvmStatic
        @JvmOverloads
        public final void hide() {
            hide$default(this, null, 1, null);
        }

        public final boolean isShowing() {
            ViewGroup viewGroup;
            WeakReference weakReference = Alerter.b;
            return (weakReference == null || (viewGroup = (ViewGroup) weakReference.get()) == null || viewGroup.findViewById(R.id.llAlertBackground) == null) ? false : true;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void clearCurrent$default(Companion companion, Activity activity, OnHideAlertListener onHideAlertListener, int i, Object obj) {
            if ((i & 2) != 0) {
                onHideAlertListener = null;
            }
            companion.clearCurrent(activity, onHideAlertListener);
        }

        public static /* synthetic */ Alerter create$default(Companion companion, Dialog dialog, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = R.layout.alerter_alert_default_layout;
            }
            return companion.create(dialog, i);
        }

        @JvmStatic
        @JvmOverloads
        public final void clearCurrent(@Nullable Activity activity, @Nullable Dialog dialog) {
            clearCurrent$default(this, activity, dialog, null, 4, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Alerter create(@NotNull Dialog dialog) {
            return create$default(this, dialog, 0, 2, (Object) null);
        }

        @JvmStatic
        @JvmOverloads
        public final void hide(@Nullable OnHideAlertListener listener) {
            ViewGroup it;
            WeakReference weakReference = Alerter.b;
            if (weakReference == null || (it = (ViewGroup) weakReference.get()) == null) {
                if (listener != null) {
                    listener.onHide();
                }
            } else {
                Companion companion = Alerter.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(it, "it");
                companion.c(it, listener);
            }
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001a  */
        /* JADX WARN: Code duplicated, block: B:18:0x0027  */
        /* JADX WARN: Code duplicated, block: B:21:0x002c  */
        /* JADX WARN: Code duplicated, block: B:24:0x0031  */
        @JvmStatic
        @JvmOverloads
        public final void clearCurrent(@Nullable Activity activity, @Nullable Dialog dialog, @Nullable OnHideAlertListener listener) {
            View decorView;
            ViewGroup viewGroup;
            Window window;
            ViewGroup viewGroup2 = null;
            if (dialog == null) {
                if (activity != null || (window = activity.getWindow()) == null) {
                    decorView = null;
                } else {
                    decorView = window.getDecorView();
                }
                if (!(decorView instanceof ViewGroup)) {
                    decorView = null;
                }
                viewGroup = (ViewGroup) decorView;
                if (viewGroup != null) {
                    Alerter.INSTANCE.c(viewGroup, listener);
                    viewGroup2 = viewGroup;
                }
            } else {
                Window window2 = dialog.getWindow();
                View decorView2 = window2 != null ? window2.getDecorView() : null;
                if (!(decorView2 instanceof ViewGroup)) {
                    decorView2 = null;
                }
                ViewGroup viewGroup3 = (ViewGroup) decorView2;
                if (viewGroup3 != null) {
                    viewGroup2 = viewGroup3;
                } else {
                    if (activity != null) {
                        decorView = null;
                    } else {
                        decorView = null;
                    }
                    if (!(decorView instanceof ViewGroup)) {
                        decorView = null;
                    }
                    viewGroup = (ViewGroup) decorView;
                    if (viewGroup != null) {
                        Alerter.INSTANCE.c(viewGroup, listener);
                        viewGroup2 = viewGroup;
                    }
                }
            }
            if (viewGroup2 == null && listener != null) {
                listener.onHide();
                Unit unit = Unit.INSTANCE;
            }
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Alerter create(@NotNull Activity activity, int layoutId) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return a(activity, null, layoutId);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Alerter create(@NotNull Dialog dialog, int layoutId) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            return a(null, dialog, layoutId);
        }

        @JvmStatic
        @JvmOverloads
        public final void clearCurrent(@Nullable Activity activity, @Nullable OnHideAlertListener listener) {
            clearCurrent(activity, null, listener);
        }

        @JvmStatic
        public static /* synthetic */ void isShowing$annotations() {
        }
    }

    public Alerter() {
    }

    public static /* synthetic */ Alerter addButton$default(Alerter alerter, CharSequence charSequence, int i, View.OnClickListener onClickListener, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = R.style.AlertButton;
        }
        return alerter.addButton(charSequence, i, onClickListener);
    }

    @JvmStatic
    @JvmOverloads
    public static final void clearCurrent(@Nullable Activity activity) {
        Companion.clearCurrent$default(INSTANCE, activity, null, 2, null);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Alerter create(@NotNull Activity activity) {
        return Companion.create$default(INSTANCE, activity, 0, 2, (Object) null);
    }

    @JvmStatic
    @JvmOverloads
    public static final void hide() {
        Companion.hide$default(INSTANCE, null, 1, null);
    }

    public static final boolean isShowing() {
        return INSTANCE.isShowing();
    }

    public static /* synthetic */ Alerter setSound$default(Alerter alerter, Uri uri, int i, Object obj) {
        if ((i & 1) != 0) {
            uri = RingtoneManager.getDefaultUri(2);
        }
        return alerter.setSound(uri);
    }

    @NotNull
    public final Alerter addButton(@NotNull CharSequence text, @StyleRes int style, @NotNull View.OnClickListener onClick) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Alert alert = this.alert;
        if (alert != null) {
            alert.addButton(text, style, onClick);
        }
        return this;
    }

    @NotNull
    public final Alerter disableOutsideTouch() {
        Alert alert = this.alert;
        if (alert != null) {
            alert.disableOutsideTouch();
        }
        return this;
    }

    @NotNull
    public final Alerter enableClickAnimation(boolean enabled) {
        Alert alert = this.alert;
        if (alert != null) {
            alert.enableClickAnimation(enabled);
        }
        return this;
    }

    @NotNull
    public final Alerter enableIconPulse(boolean pulse) {
        Alert alert = this.alert;
        if (alert != null) {
            alert.pulseIcon(pulse);
        }
        return this;
    }

    @NotNull
    public final Alerter enableInfiniteDuration(boolean infiniteDuration) {
        Alert alert = this.alert;
        if (alert != null) {
            alert.setEnableInfiniteDuration(infiniteDuration);
        }
        return this;
    }

    @NotNull
    public final Alerter enableProgress(boolean enable) {
        Alert alert = this.alert;
        if (alert != null) {
            alert.setEnableProgress(enable);
        }
        return this;
    }

    @NotNull
    public final Alerter enableRightIconPulse(boolean pulse) {
        Alert alert = this.alert;
        if (alert != null) {
            alert.pulseRightIcon(pulse);
        }
        return this;
    }

    @NotNull
    public final Alerter enableSwipeToDismiss() {
        Alert alert = this.alert;
        if (alert != null) {
            alert.enableSwipeToDismiss();
        }
        return this;
    }

    @NotNull
    public final Alerter enableVibration(boolean enable) {
        Alert alert = this.alert;
        if (alert != null) {
            alert.setVibrationEnabled(enable);
        }
        return this;
    }

    @Nullable
    public final View getLayoutContainer() {
        Alert alert = this.alert;
        if (alert != null) {
            return alert.getLayoutContainer();
        }
        return null;
    }

    @NotNull
    public final Alerter hideIcon() {
        Alert alert = this.alert;
        if (alert != null) {
            alert.showIcon(false);
        }
        return this;
    }

    @NotNull
    public final Alerter setBackgroundColorInt(@ColorInt int colorInt) {
        Alert alert = this.alert;
        if (alert != null) {
            alert.setAlertBackgroundColor(colorInt);
        }
        return this;
    }

    @NotNull
    public final Alerter setBackgroundColorRes(@ColorRes int colorResId) {
        ViewGroup it;
        Alert alert;
        WeakReference<ViewGroup> weakReference = b;
        if (weakReference != null && (it = weakReference.get()) != null && (alert = this.alert) != null) {
            Intrinsics.checkNotNullExpressionValue(it, "it");
            Context context = it.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "it.context");
            alert.setAlertBackgroundColor(ContextCompat.getColor(context.getApplicationContext(), colorResId));
        }
        return this;
    }

    @NotNull
    public final Alerter setBackgroundDrawable(@NotNull Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Alert alert = this.alert;
        if (alert != null) {
            alert.setAlertBackgroundDrawable(drawable);
        }
        return this;
    }

    @NotNull
    public final Alerter setBackgroundResource(@DrawableRes int drawableResId) {
        Alert alert = this.alert;
        if (alert != null) {
            alert.setAlertBackgroundResource(drawableResId);
        }
        return this;
    }

    @NotNull
    public final Alerter setButtonTypeface(@NotNull Typeface typeface) {
        Intrinsics.checkNotNullParameter(typeface, "typeface");
        Alert alert = this.alert;
        if (alert != null) {
            alert.setButtonTypeFace(typeface);
        }
        return this;
    }

    @NotNull
    public final Alerter setContentGravity(int gravity) {
        Alert alert = this.alert;
        if (alert != null) {
            alert.setContentGravity(gravity);
        }
        return this;
    }

    @NotNull
    public final Alerter setDismissable(boolean dismissible) {
        Alert alert = this.alert;
        if (alert != null) {
            alert.setDismissible(dismissible);
        }
        return this;
    }

    @NotNull
    public final Alerter setDuration(long milliseconds) {
        Alert alert = this.alert;
        if (alert != null) {
            alert.setDuration$alerter_release(milliseconds);
        }
        return this;
    }

    @RequiresApi(21)
    @NotNull
    public final Alerter setElevation(float elevation) {
        Alert alert = this.alert;
        if (alert != null) {
            alert.setBackgroundElevation(elevation);
        }
        return this;
    }

    @NotNull
    public final Alerter setEnterAnimation(@AnimRes int animation) {
        Alert alert = this.alert;
        if (alert != null) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(alert != null ? alert.getContext() : null, animation);
            Intrinsics.checkNotNullExpressionValue(animationLoadAnimation, "AnimationUtils.loadAnima…lert?.context, animation)");
            alert.setEnterAnimation$alerter_release(animationLoadAnimation);
        }
        return this;
    }

    @NotNull
    public final Alerter setExitAnimation(@AnimRes int animation) {
        Alert alert = this.alert;
        if (alert != null) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(alert != null ? alert.getContext() : null, animation);
            Intrinsics.checkNotNullExpressionValue(animationLoadAnimation, "AnimationUtils.loadAnima…lert?.context, animation)");
            alert.setExitAnimation$alerter_release(animationLoadAnimation);
        }
        return this;
    }

    @NotNull
    public final Alerter setIcon(@DrawableRes int iconId) {
        Alert alert = this.alert;
        if (alert != null) {
            alert.setIcon(iconId);
        }
        return this;
    }

    @NotNull
    public final Alerter setIconColorFilter(@ColorInt int color) {
        Alert alert = this.alert;
        if (alert != null) {
            alert.setIconColorFilter(color);
        }
        return this;
    }

    @NotNull
    public final Alerter setIconPixelSize(@Px int size) {
        Alert alert = this.alert;
        if (alert != null) {
            alert.setIconPixelSize(size);
        }
        return this;
    }

    @NotNull
    public final Alerter setIconSize(@DimenRes int size) {
        Alert alert = this.alert;
        if (alert != null) {
            alert.setIconSize(size);
        }
        return this;
    }

    @NotNull
    public final Alerter setLayoutGravity(int layoutGravity) {
        Alert alert = this.alert;
        if (alert != null) {
            alert.setLayoutGravity(layoutGravity);
        }
        return this;
    }

    @NotNull
    public final Alerter setOnClickListener(@NotNull View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        Alert alert = this.alert;
        if (alert != null) {
            alert.setOnClickListener(onClickListener);
        }
        return this;
    }

    @NotNull
    public final Alerter setOnHideListener(@NotNull OnHideAlertListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Alert alert = this.alert;
        if (alert != null) {
            alert.setOnHideListener$alerter_release(listener);
        }
        return this;
    }

    @NotNull
    public final Alerter setOnShowListener(@NotNull OnShowAlertListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Alert alert = this.alert;
        if (alert != null) {
            alert.setOnShowListener(listener);
        }
        return this;
    }

    @NotNull
    public final Alerter setProgressColorInt(@ColorInt int color) {
        Alert alert = this.alert;
        if (alert != null) {
            alert.setProgressColorInt(color);
        }
        return this;
    }

    @NotNull
    public final Alerter setProgressColorRes(@ColorRes int color) {
        Alert alert = this.alert;
        if (alert != null) {
            alert.setProgressColorRes(color);
        }
        return this;
    }

    @NotNull
    public final Alerter setRightIcon(@DrawableRes int rightIconId) {
        Alert alert = this.alert;
        if (alert != null) {
            alert.setRightIcon(rightIconId);
        }
        return this;
    }

    @NotNull
    public final Alerter setRightIconColorFilter(@ColorInt int color) {
        Alert alert = this.alert;
        if (alert != null) {
            alert.setRightIconColorFilter(color);
        }
        return this;
    }

    @NotNull
    public final Alerter setRightIconPixelSize(@Px int size) {
        Alert alert = this.alert;
        if (alert != null) {
            alert.setRightIconPixelSize(size);
        }
        return this;
    }

    @NotNull
    public final Alerter setRightIconPosition(int gravity) {
        Alert alert = this.alert;
        if (alert != null) {
            alert.setRightIconPosition(gravity);
        }
        return this;
    }

    @NotNull
    public final Alerter setRightIconSize(@DimenRes int size) {
        Alert alert = this.alert;
        if (alert != null) {
            alert.setRightIconSize(size);
        }
        return this;
    }

    @JvmOverloads
    @NotNull
    public final Alerter setSound() {
        return setSound$default(this, null, 1, null);
    }

    @NotNull
    public final Alerter setText(@StringRes int textId) {
        Alert alert = this.alert;
        if (alert != null) {
            alert.setText(textId);
        }
        return this;
    }

    @NotNull
    public final Alerter setTextAppearance(@StyleRes int textAppearance) {
        Alert alert = this.alert;
        if (alert != null) {
            alert.setTextAppearance(textAppearance);
        }
        return this;
    }

    @NotNull
    public final Alerter setTextTypeface(@NotNull Typeface typeface) {
        Intrinsics.checkNotNullParameter(typeface, "typeface");
        Alert alert = this.alert;
        if (alert != null) {
            alert.setTextTypeface(typeface);
        }
        return this;
    }

    @NotNull
    public final Alerter setTitle(@StringRes int titleId) {
        Alert alert = this.alert;
        if (alert != null) {
            alert.setTitle(titleId);
        }
        return this;
    }

    @NotNull
    public final Alerter setTitleAppearance(@StyleRes int textAppearance) {
        Alert alert = this.alert;
        if (alert != null) {
            alert.setTitleAppearance(textAppearance);
        }
        return this;
    }

    @NotNull
    public final Alerter setTitleTypeface(@NotNull Typeface typeface) {
        Intrinsics.checkNotNullParameter(typeface, "typeface");
        Alert alert = this.alert;
        if (alert != null) {
            alert.setTitleTypeface(typeface);
        }
        return this;
    }

    @Nullable
    public final Alert show() {
        final ViewGroup viewGroup;
        WeakReference<ViewGroup> weakReference = b;
        if (weakReference != null && (viewGroup = weakReference.get()) != null) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tapadoo.alerter.Alerter$show$$inlined$let$lambda$1
                @Override // java.lang.Runnable
                public final void run() {
                    viewGroup.addView(this.alert);
                }
            });
        }
        return this.alert;
    }

    @NotNull
    public final Alerter showIcon(boolean showIcon) {
        Alert alert = this.alert;
        if (alert != null) {
            alert.showIcon(showIcon);
        }
        return this;
    }

    @NotNull
    public final Alerter showRightIcon(boolean showRightIcon) {
        Alert alert = this.alert;
        if (alert != null) {
            alert.showRightIcon(showRightIcon);
        }
        return this;
    }

    public /* synthetic */ Alerter(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @JvmStatic
    @JvmOverloads
    public static final void clearCurrent(@Nullable Activity activity, @Nullable Dialog dialog) {
        Companion.clearCurrent$default(INSTANCE, activity, dialog, null, 4, null);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Alerter create(@NotNull Activity activity, int i) {
        return INSTANCE.create(activity, i);
    }

    @JvmStatic
    @JvmOverloads
    public static final void hide(@Nullable OnHideAlertListener onHideAlertListener) {
        INSTANCE.hide(onHideAlertListener);
    }

    @NotNull
    public final Alerter setIcon(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Alert alert = this.alert;
        if (alert != null) {
            alert.setIcon(bitmap);
        }
        return this;
    }

    @NotNull
    public final Alerter setIconColorFilter(@NotNull ColorFilter colorFilter) {
        Intrinsics.checkNotNullParameter(colorFilter, "colorFilter");
        Alert alert = this.alert;
        if (alert != null) {
            alert.setIconColorFilter(colorFilter);
        }
        return this;
    }

    @NotNull
    public final Alerter setRightIcon(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Alert alert = this.alert;
        if (alert != null) {
            alert.setRightIcon(bitmap);
        }
        return this;
    }

    @NotNull
    public final Alerter setRightIconColorFilter(@NotNull ColorFilter colorFilter) {
        Intrinsics.checkNotNullParameter(colorFilter, "colorFilter");
        Alert alert = this.alert;
        if (alert != null) {
            alert.setRightIconColorFilter(colorFilter);
        }
        return this;
    }

    @JvmOverloads
    @NotNull
    public final Alerter setSound(@Nullable Uri uri) {
        Alert alert = this.alert;
        if (alert != null) {
            alert.setSound(uri);
        }
        return this;
    }

    @NotNull
    public final Alerter setText(@NotNull CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Alert alert = this.alert;
        if (alert != null) {
            alert.setText(text);
        }
        return this;
    }

    @NotNull
    public final Alerter setTitle(@NotNull CharSequence title) {
        Intrinsics.checkNotNullParameter(title, "title");
        Alert alert = this.alert;
        if (alert != null) {
            alert.setTitle(title);
        }
        return this;
    }

    @JvmStatic
    @JvmOverloads
    public static final void clearCurrent(@Nullable Activity activity, @Nullable Dialog dialog, @Nullable OnHideAlertListener onHideAlertListener) {
        INSTANCE.clearCurrent(activity, dialog, onHideAlertListener);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Alerter create(@NotNull Dialog dialog) {
        return Companion.create$default(INSTANCE, dialog, 0, 2, (Object) null);
    }

    @NotNull
    public final Alerter setIcon(@NotNull Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Alert alert = this.alert;
        if (alert != null) {
            alert.setIcon(drawable);
        }
        return this;
    }

    @NotNull
    public final Alerter setIconColorFilter(@ColorInt int color, @NotNull PorterDuff.Mode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Alert alert = this.alert;
        if (alert != null) {
            alert.setIconColorFilter(color, mode);
        }
        return this;
    }

    @NotNull
    public final Alerter setRightIcon(@NotNull Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Alert alert = this.alert;
        if (alert != null) {
            alert.setRightIcon(drawable);
        }
        return this;
    }

    @NotNull
    public final Alerter setRightIconColorFilter(@ColorInt int color, @NotNull PorterDuff.Mode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Alert alert = this.alert;
        if (alert != null) {
            alert.setRightIconColorFilter(color, mode);
        }
        return this;
    }

    @JvmStatic
    @JvmOverloads
    public static final void clearCurrent(@Nullable Activity activity, @Nullable OnHideAlertListener onHideAlertListener) {
        INSTANCE.clearCurrent(activity, onHideAlertListener);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Alerter create(@NotNull Dialog dialog, int i) {
        return INSTANCE.create(dialog, i);
    }
}
