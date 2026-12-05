package com.afollestad.materialdialogs;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import androidx.annotation.CheckResult;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.Px;
import androidx.annotation.StringRes;
import androidx.appcompat.widget.AppCompatButton;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.afollestad.materialdialogs.actions.DialogActionExtKt;
import com.afollestad.materialdialogs.callbacks.DialogCallbackExtKt;
import com.afollestad.materialdialogs.internal.list.DialogAdapter;
import com.afollestad.materialdialogs.internal.main.DialogLayout;
import com.afollestad.materialdialogs.list.DialogListExtKt;
import com.afollestad.materialdialogs.message.DialogMessageSettings;
import com.afollestad.materialdialogs.utils.ColorsKt;
import com.afollestad.materialdialogs.utils.DialogsKt;
import com.afollestad.materialdialogs.utils.FontsKt;
import com.afollestad.materialdialogs.utils.MDUtil;
import com.afollestad.materialdialogs.utils.ViewsKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MaterialDialog.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u001e\u0018\u0000 \u008f\u00012\u00020\u0001:\u0002\u008f\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u001b\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0015\u001a\u00020\u00002\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0018\u001a\u00020\u00002\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0018\u0010\u0019JB\u0010\u001f\u001a\u00020\u00002\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u001a2\u001b\b\u0002\u0010\u001e\u001a\u0015\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\b\u0018\u00010\u001b¢\u0006\u0002\b\u001d¢\u0006\u0004\b\u001f\u0010 JC\u0010#\u001a\u00020\u00002\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u001a2\u001c\b\u0002\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u001bj\u0004\u0018\u0001`!¢\u0006\u0004\b#\u0010 J\r\u0010$\u001a\u00020\u0000¢\u0006\u0004\b$\u0010%JC\u0010&\u001a\u00020\u00002\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u001a2\u001c\b\u0002\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u001bj\u0004\u0018\u0001`!¢\u0006\u0004\b&\u0010 J\r\u0010'\u001a\u00020\u0000¢\u0006\u0004\b'\u0010%JE\u0010(\u001a\u00020\u00002\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u001a2\u001c\b\u0002\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u001bj\u0004\u0018\u0001`!H\u0007¢\u0006\u0004\b(\u0010 J\u000f\u0010)\u001a\u00020\u0000H\u0007¢\u0006\u0004\b)\u0010%J\u000f\u0010*\u001a\u00020\u0000H\u0007¢\u0006\u0004\b*\u0010%J%\u0010,\u001a\u00020\u00002\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0003\u0010+\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b,\u0010-J%\u00100\u001a\u00020\u00002\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b0\u00101J\u0019\u00103\u001a\u00020\u00002\b\b\u0002\u00103\u001a\u000202H\u0007¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\bH\u0016¢\u0006\u0004\b5\u0010\nJ)\u00105\u001a\u00020\u00002\u0017\u00106\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u001b¢\u0006\u0002\b\u001dH\u0086\b¢\u0006\u0004\b5\u00107J\u0015\u00108\u001a\u00020\u00002\u0006\u00108\u001a\u000202¢\u0006\u0004\b8\u00104J\u0017\u00109\u001a\u00020\b2\u0006\u00108\u001a\u000202H\u0017¢\u0006\u0004\b9\u0010:J\u0015\u0010;\u001a\u00020\u00002\u0006\u00108\u001a\u000202¢\u0006\u0004\b;\u00104J\u0017\u0010<\u001a\u00020\b2\u0006\u0010;\u001a\u000202H\u0017¢\u0006\u0004\b<\u0010:J\u000f\u0010=\u001a\u00020\bH\u0016¢\u0006\u0004\b=\u0010\nJ\u0017\u0010B\u001a\u00020\b2\u0006\u0010?\u001a\u00020>H\u0000¢\u0006\u0004\b@\u0010AR#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020D0C8\u0006¢\u0006\f\n\u0004\b\u000b\u0010E\u001a\u0004\bF\u0010GR*\u0010M\u001a\u0002022\u0006\u0010H\u001a\u0002028\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010:R.\u0010U\u001a\u0004\u0018\u00010N2\b\u0010H\u001a\u0004\u0018\u00010N8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR.\u0010Y\u001a\u0004\u0018\u00010N2\b\u0010H\u001a\u0004\u0018\u00010N8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010P\u001a\u0004\bW\u0010R\"\u0004\bX\u0010TR.\u0010]\u001a\u0004\u0018\u00010N2\b\u0010H\u001a\u0004\u0018\u00010N8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010P\u001a\u0004\b[\u0010R\"\u0004\b\\\u0010TR*\u0010;\u001a\u0002022\u0006\u0010H\u001a\u0002028\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010I\u001a\u0004\b_\u0010K\"\u0004\b`\u0010:R*\u00108\u001a\u0002022\u0006\u0010H\u001a\u0002028\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010I\u001a\u0004\bb\u0010K\"\u0004\bc\u0010:R.\u00100\u001a\u0004\u0018\u00010.2\b\u0010H\u001a\u0004\u0018\u00010.8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\u0018\u0010,\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0017\u0010q\u001a\u00020l8\u0006¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR0\u0010w\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u001bj\u0002`!0r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bs\u0010t\u001a\u0004\bu\u0010vR0\u0010z\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u001bj\u0002`!0r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bx\u0010t\u001a\u0004\by\u0010vR0\u0010}\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u001bj\u0002`!0r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b{\u0010t\u001a\u0004\b|\u0010vR1\u0010\u0080\u0001\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u001bj\u0002`!0r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b~\u0010t\u001a\u0004\b\u007f\u0010vR,\u0010\u0082\u0001\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u001bj\u0002`!0r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010tR,\u0010\u0084\u0001\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u001bj\u0002`!0r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010tR,\u0010\u0086\u0001\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u001bj\u0002`!0r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010tR\u001b\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u0010\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001b\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u0010\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001¨\u0006\u0090\u0001"}, d2 = {"Lcom/afollestad/materialdialogs/MaterialDialog;", "Landroid/app/Dialog;", "Landroid/content/Context;", "windowContext", "Lcom/afollestad/materialdialogs/DialogBehavior;", "dialogBehavior", "<init>", "(Landroid/content/Context;Lcom/afollestad/materialdialogs/DialogBehavior;)V", "", "b", "()V", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "T", "", "key", "config", "(Ljava/lang/String;)Ljava/lang/Object;", "", "res", "Landroid/graphics/drawable/Drawable;", "drawable", "icon", "(Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;)Lcom/afollestad/materialdialogs/MaterialDialog;", TtmlNode.RUBY_TEXT, "title", "(Ljava/lang/Integer;Ljava/lang/String;)Lcom/afollestad/materialdialogs/MaterialDialog;", "", "Lkotlin/Function1;", "Lcom/afollestad/materialdialogs/message/DialogMessageSettings;", "Lkotlin/ExtensionFunctionType;", "applySettings", "message", "(Ljava/lang/Integer;Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Lcom/afollestad/materialdialogs/MaterialDialog;", "Lcom/afollestad/materialdialogs/DialogCallback;", "click", "positiveButton", "clearPositiveListeners", "()Lcom/afollestad/materialdialogs/MaterialDialog;", "negativeButton", "clearNegativeListeners", "neutralButton", "clearNeutralListeners", "noAutoDismiss", "literal", "maxWidth", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/afollestad/materialdialogs/MaterialDialog;", "", "literalDp", "cornerRadius", "(Ljava/lang/Float;Ljava/lang/Integer;)Lcom/afollestad/materialdialogs/MaterialDialog;", "", "debugMode", "(Z)Lcom/afollestad/materialdialogs/MaterialDialog;", "show", "func", "(Lkotlin/jvm/functions/Function1;)Lcom/afollestad/materialdialogs/MaterialDialog;", "cancelable", "setCancelable", "(Z)V", "cancelOnTouchOutside", "setCanceledOnTouchOutside", "dismiss", "Lcom/afollestad/materialdialogs/WhichButton;", "which", "onActionButtonClicked$core", "(Lcom/afollestad/materialdialogs/WhichButton;)V", "onActionButtonClicked", "", "", "Ljava/util/Map;", "getConfig", "()Ljava/util/Map;", "<set-?>", "Z", "getAutoDismissEnabled", "()Z", "setAutoDismissEnabled$core", "autoDismissEnabled", "Landroid/graphics/Typeface;", "c", "Landroid/graphics/Typeface;", "getTitleFont", "()Landroid/graphics/Typeface;", "setTitleFont$core", "(Landroid/graphics/Typeface;)V", "titleFont", "d", "getBodyFont", "setBodyFont$core", "bodyFont", "e", "getButtonFont", "setButtonFont$core", "buttonFont", "f", "getCancelOnTouchOutside", "setCancelOnTouchOutside$core", "g", "getCancelable", "setCancelable$core", CmcdData.Factory.STREAMING_FORMAT_HLS, "Ljava/lang/Float;", "getCornerRadius", "()Ljava/lang/Float;", "setCornerRadius$core", "(Ljava/lang/Float;)V", CmcdData.Factory.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/Integer;", "Lcom/afollestad/materialdialogs/internal/main/DialogLayout;", "j", "Lcom/afollestad/materialdialogs/internal/main/DialogLayout;", "getView", "()Lcom/afollestad/materialdialogs/internal/main/DialogLayout;", "view", "", "k", "Ljava/util/List;", "getPreShowListeners$core", "()Ljava/util/List;", "preShowListeners", CmcdData.Factory.STREAM_TYPE_LIVE, "getShowListeners$core", "showListeners", "m", "getDismissListeners$core", "dismissListeners", "n", "getCancelListeners$core", "cancelListeners", "o", "positiveListeners", TtmlNode.TAG_P, "negativeListeners", "q", "neutralListeners", "r", "Landroid/content/Context;", "getWindowContext", "()Landroid/content/Context;", CmcdData.Factory.STREAMING_FORMAT_SS, "Lcom/afollestad/materialdialogs/DialogBehavior;", "getDialogBehavior", "()Lcom/afollestad/materialdialogs/DialogBehavior;", "Companion", "core"}, k = 1, mv = {1, 4, 0})
public final class MaterialDialog extends Dialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static DialogBehavior t = ModalDialog.INSTANCE;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Object> config;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean autoDismissEnabled;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Typeface titleFont;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public Typeface bodyFont;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Typeface buttonFont;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean cancelOnTouchOutside;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public boolean cancelable;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public Float cornerRadius;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @Px
    public Integer maxWidth;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final DialogLayout view;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final List<Function1<MaterialDialog, Unit>> preShowListeners;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final List<Function1<MaterialDialog, Unit>> showListeners;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final List<Function1<MaterialDialog, Unit>> dismissListeners;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final List<Function1<MaterialDialog, Unit>> cancelListeners;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final List<Function1<MaterialDialog, Unit>> positiveListeners;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final List<Function1<MaterialDialog, Unit>> negativeListeners;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final List<Function1<MaterialDialog, Unit>> neutralListeners;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Context windowContext;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final DialogBehavior dialogBehavior;

    /* JADX INFO: compiled from: MaterialDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R$\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/afollestad/materialdialogs/MaterialDialog$Companion;", "", "()V", "DEFAULT_BEHAVIOR", "Lcom/afollestad/materialdialogs/DialogBehavior;", "DEFAULT_BEHAVIOR$annotations", "getDEFAULT_BEHAVIOR", "()Lcom/afollestad/materialdialogs/DialogBehavior;", "setDEFAULT_BEHAVIOR", "(Lcom/afollestad/materialdialogs/DialogBehavior;)V", "core"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final DialogBehavior getDEFAULT_BEHAVIOR() {
            return MaterialDialog.t;
        }

        public final void setDEFAULT_BEHAVIOR(@NotNull DialogBehavior dialogBehavior) {
            Intrinsics.checkParameterIsNotNull(dialogBehavior, "<set-?>");
            MaterialDialog.t = dialogBehavior;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void DEFAULT_BEHAVIOR$annotations() {
        }
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WhichButton.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[WhichButton.POSITIVE.ordinal()] = 1;
            iArr[WhichButton.NEGATIVE.ordinal()] = 2;
            iArr[WhichButton.NEUTRAL.ordinal()] = 3;
        }
    }

    public /* synthetic */ MaterialDialog(Context context, DialogBehavior dialogBehavior, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? t : dialogBehavior);
    }

    public static /* synthetic */ MaterialDialog cornerRadius$default(MaterialDialog materialDialog, Float f, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f = null;
        }
        if ((i2 & 2) != 0) {
            num = null;
        }
        return materialDialog.cornerRadius(f, num);
    }

    public static /* synthetic */ MaterialDialog debugMode$default(MaterialDialog materialDialog, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        return materialDialog.debugMode(z);
    }

    @NotNull
    public static final DialogBehavior getDEFAULT_BEHAVIOR() {
        return t;
    }

    public static /* synthetic */ MaterialDialog icon$default(MaterialDialog materialDialog, Integer num, Drawable drawable, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = null;
        }
        if ((i2 & 2) != 0) {
            drawable = null;
        }
        return materialDialog.icon(num, drawable);
    }

    public static /* synthetic */ MaterialDialog maxWidth$default(MaterialDialog materialDialog, Integer num, Integer num2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = null;
        }
        if ((i2 & 2) != 0) {
            num2 = null;
        }
        return materialDialog.maxWidth(num, num2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MaterialDialog message$default(MaterialDialog materialDialog, Integer num, CharSequence charSequence, Function1 function1, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = null;
        }
        if ((i2 & 2) != 0) {
            charSequence = null;
        }
        if ((i2 & 4) != 0) {
            function1 = null;
        }
        return materialDialog.message(num, charSequence, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MaterialDialog negativeButton$default(MaterialDialog materialDialog, Integer num, CharSequence charSequence, Function1 function1, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = null;
        }
        if ((i2 & 2) != 0) {
            charSequence = null;
        }
        if ((i2 & 4) != 0) {
            function1 = null;
        }
        return materialDialog.negativeButton(num, charSequence, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MaterialDialog neutralButton$default(MaterialDialog materialDialog, Integer num, CharSequence charSequence, Function1 function1, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = null;
        }
        if ((i2 & 2) != 0) {
            charSequence = null;
        }
        if ((i2 & 4) != 0) {
            function1 = null;
        }
        return materialDialog.neutralButton(num, charSequence, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MaterialDialog positiveButton$default(MaterialDialog materialDialog, Integer num, CharSequence charSequence, Function1 function1, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = null;
        }
        if ((i2 & 2) != 0) {
            charSequence = null;
        }
        if ((i2 & 4) != 0) {
            function1 = null;
        }
        return materialDialog.positiveButton(num, charSequence, function1);
    }

    public static final void setDEFAULT_BEHAVIOR(@NotNull DialogBehavior dialogBehavior) {
        t = dialogBehavior;
    }

    public static /* synthetic */ MaterialDialog title$default(MaterialDialog materialDialog, Integer num, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = null;
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        return materialDialog.title(num, str);
    }

    public final void a() {
        int iResolveColor$default = ColorsKt.resolveColor$default(this, null, Integer.valueOf(R.attr.md_background_color), new Function0<Integer>() { // from class: com.afollestad.materialdialogs.MaterialDialog$invalidateBackgroundColorAndRadius$backgroundColor$1
            {
                super(0);
            }

            public final int d() {
                return ColorsKt.resolveColor$default(this.this$0, null, Integer.valueOf(R.attr.colorBackgroundFloating), null, 5, null);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                return Integer.valueOf(d());
            }
        }, 1, null);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        DialogBehavior dialogBehavior = this.dialogBehavior;
        DialogLayout dialogLayout = this.view;
        Float f = this.cornerRadius;
        dialogBehavior.setBackgroundColor(dialogLayout, iResolveColor$default, f != null ? f.floatValue() : MDUtil.INSTANCE.resolveDimen(this.windowContext, R.attr.md_corner_radius, new Function0<Float>() { // from class: com.afollestad.materialdialogs.MaterialDialog$invalidateBackgroundColorAndRadius$1
            {
                super(0);
            }

            public final float d() {
                Context context = this.this$0.getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                return context.getResources().getDimension(R.dimen.md_dialog_default_corner_radius);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                return Float.valueOf(d());
            }
        }));
    }

    public final void b() {
        DialogBehavior dialogBehavior = this.dialogBehavior;
        Context context = this.windowContext;
        Integer num = this.maxWidth;
        Window window = getWindow();
        if (window == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(window, "window!!");
        dialogBehavior.setWindowConstraints(context, window, this.view, num);
    }

    @NotNull
    public final MaterialDialog cancelOnTouchOutside(boolean cancelable) {
        setCanceledOnTouchOutside(cancelable);
        return this;
    }

    @NotNull
    public final MaterialDialog cancelable(boolean cancelable) {
        setCancelable(cancelable);
        return this;
    }

    @NotNull
    public final MaterialDialog clearNegativeListeners() {
        this.negativeListeners.clear();
        return this;
    }

    @Deprecated(message = "Use of neutral buttons is discouraged, see https://material.io/design/components/dialogs.html#actions.")
    @NotNull
    public final MaterialDialog clearNeutralListeners() {
        this.neutralListeners.clear();
        return this;
    }

    @NotNull
    public final MaterialDialog clearPositiveListeners() {
        this.positiveListeners.clear();
        return this;
    }

    public final <T> T config(@NotNull String key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        return (T) this.config.get(key);
    }

    @NotNull
    public final MaterialDialog cornerRadius(@Nullable Float literalDp, @DimenRes @Nullable Integer res) {
        Float fValueOf;
        MDUtil.INSTANCE.assertOneSet("cornerRadius", literalDp, res);
        if (res != null) {
            fValueOf = Float.valueOf(this.windowContext.getResources().getDimension(res.intValue()));
        } else {
            Resources resources = this.windowContext.getResources();
            Intrinsics.checkExpressionValueIsNotNull(resources, "windowContext.resources");
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            if (literalDp == null) {
                Intrinsics.throwNpe();
            }
            fValueOf = Float.valueOf(TypedValue.applyDimension(1, literalDp.floatValue(), displayMetrics));
        }
        this.cornerRadius = fValueOf;
        a();
        return this;
    }

    @CheckResult
    @NotNull
    public final MaterialDialog debugMode(boolean debugMode) {
        this.view.setDebugMode(debugMode);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() throws TypeCastException {
        if (this.dialogBehavior.onDismiss()) {
            return;
        }
        DialogsKt.hideKeyboard(this);
        super.dismiss();
    }

    public final boolean getAutoDismissEnabled() {
        return this.autoDismissEnabled;
    }

    @Nullable
    public final Typeface getBodyFont() {
        return this.bodyFont;
    }

    @Nullable
    public final Typeface getButtonFont() {
        return this.buttonFont;
    }

    @NotNull
    public final List<Function1<MaterialDialog, Unit>> getCancelListeners$core() {
        return this.cancelListeners;
    }

    public final boolean getCancelOnTouchOutside() {
        return this.cancelOnTouchOutside;
    }

    public final boolean getCancelable() {
        return this.cancelable;
    }

    @NotNull
    public final Map<String, Object> getConfig() {
        return this.config;
    }

    @Nullable
    public final Float getCornerRadius() {
        return this.cornerRadius;
    }

    @NotNull
    public final DialogBehavior getDialogBehavior() {
        return this.dialogBehavior;
    }

    @NotNull
    public final List<Function1<MaterialDialog, Unit>> getDismissListeners$core() {
        return this.dismissListeners;
    }

    @NotNull
    public final List<Function1<MaterialDialog, Unit>> getPreShowListeners$core() {
        return this.preShowListeners;
    }

    @NotNull
    public final List<Function1<MaterialDialog, Unit>> getShowListeners$core() {
        return this.showListeners;
    }

    @Nullable
    public final Typeface getTitleFont() {
        return this.titleFont;
    }

    @NotNull
    public final DialogLayout getView() {
        return this.view;
    }

    @NotNull
    public final Context getWindowContext() {
        return this.windowContext;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    @NotNull
    public final MaterialDialog icon(@DrawableRes @Nullable Integer res, @Nullable Drawable drawable) throws TypeCastException {
        MDUtil.INSTANCE.assertOneSet("icon", drawable, res);
        DialogsKt.populateIcon(this, this.view.getTitleLayout().getIconView$core(), res, drawable);
        return this;
    }

    @NotNull
    public final MaterialDialog maxWidth(@DimenRes @Nullable Integer res, @Px @Nullable Integer literal) {
        MDUtil.INSTANCE.assertOneSet("maxWidth", res, literal);
        Integer num = this.maxWidth;
        boolean z = (num == null || num == null || num.intValue() != 0) ? false : true;
        if (res != null) {
            literal = Integer.valueOf(this.windowContext.getResources().getDimensionPixelSize(res.intValue()));
        } else if (literal == null) {
            Intrinsics.throwNpe();
        }
        this.maxWidth = literal;
        if (z) {
            b();
        }
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    @NotNull
    public final MaterialDialog message(@StringRes @Nullable Integer res, @Nullable CharSequence text, @Nullable Function1<? super DialogMessageSettings, Unit> applySettings) throws TypeCastException {
        MDUtil.INSTANCE.assertOneSet("message", text, res);
        this.view.getContentLayout().setMessage(this, res, text, this.bodyFont, applySettings);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    @NotNull
    public final MaterialDialog negativeButton(@StringRes @Nullable Integer res, @Nullable CharSequence text, @Nullable Function1<? super MaterialDialog, Unit> click) throws TypeCastException {
        if (click != null) {
            this.negativeListeners.add(click);
        }
        AppCompatButton actionButton = DialogActionExtKt.getActionButton(this, WhichButton.NEGATIVE);
        if (res != null || text != null || !ViewsKt.isVisible(actionButton)) {
            DialogsKt.populateText(this, actionButton, (32 & 2) != 0 ? null : res, (32 & 4) != 0 ? null : text, (32 & 8) != 0 ? 0 : android.R.string.cancel, this.buttonFont, (32 & 32) != 0 ? null : null);
        }
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    @Deprecated(message = "Use of neutral buttons is discouraged, see https://material.io/design/components/dialogs.html#actions.")
    @NotNull
    public final MaterialDialog neutralButton(@StringRes @Nullable Integer res, @Nullable CharSequence text, @Nullable Function1<? super MaterialDialog, Unit> click) throws TypeCastException {
        if (click != null) {
            this.neutralListeners.add(click);
        }
        AppCompatButton actionButton = DialogActionExtKt.getActionButton(this, WhichButton.NEUTRAL);
        if (res != null || text != null || !ViewsKt.isVisible(actionButton)) {
            DialogsKt.populateText(this, actionButton, (32 & 2) != 0 ? null : res, (32 & 4) != 0 ? null : text, (32 & 8) != 0 ? 0 : 0, this.buttonFont, (32 & 32) != 0 ? null : null);
        }
        return this;
    }

    @CheckResult
    @NotNull
    public final MaterialDialog noAutoDismiss() {
        this.autoDismissEnabled = false;
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public final void onActionButtonClicked$core(@NotNull WhichButton which) throws TypeCastException {
        Intrinsics.checkParameterIsNotNull(which, "which");
        int i2 = WhenMappings.$EnumSwitchMapping$0[which.ordinal()];
        if (i2 == 1) {
            DialogCallbackExtKt.invokeAll(this.positiveListeners, this);
            Object listAdapter = DialogListExtKt.getListAdapter(this);
            if (!(listAdapter instanceof DialogAdapter)) {
                listAdapter = null;
            }
            DialogAdapter dialogAdapter = (DialogAdapter) listAdapter;
            if (dialogAdapter != null) {
                dialogAdapter.positiveButtonClicked();
            }
        } else if (i2 == 2) {
            DialogCallbackExtKt.invokeAll(this.negativeListeners, this);
        } else if (i2 == 3) {
            DialogCallbackExtKt.invokeAll(this.neutralListeners, this);
        }
        if (this.autoDismissEnabled) {
            dismiss();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    @NotNull
    public final MaterialDialog positiveButton(@StringRes @Nullable Integer res, @Nullable CharSequence text, @Nullable Function1<? super MaterialDialog, Unit> click) throws TypeCastException {
        if (click != null) {
            this.positiveListeners.add(click);
        }
        AppCompatButton actionButton = DialogActionExtKt.getActionButton(this, WhichButton.POSITIVE);
        if (res == null && text == null && ViewsKt.isVisible(actionButton)) {
            return this;
        }
        DialogsKt.populateText(this, actionButton, (32 & 2) != 0 ? null : res, (32 & 4) != 0 ? null : text, (32 & 8) != 0 ? 0 : android.R.string.ok, this.buttonFont, (32 & 32) != 0 ? null : null);
        return this;
    }

    public final void setAutoDismissEnabled$core(boolean z) {
        this.autoDismissEnabled = z;
    }

    public final void setBodyFont$core(@Nullable Typeface typeface) {
        this.bodyFont = typeface;
    }

    public final void setButtonFont$core(@Nullable Typeface typeface) {
        this.buttonFont = typeface;
    }

    public final void setCancelOnTouchOutside$core(boolean z) {
        this.cancelOnTouchOutside = z;
    }

    @Override // android.app.Dialog
    @Deprecated(message = "Use fluent cancelable(Boolean) instead.", replaceWith = @ReplaceWith(expression = "cancelable(cancelable)", imports = {}))
    public void setCancelable(boolean cancelable) {
        this.cancelable = cancelable;
        super.setCancelable(cancelable);
    }

    public final void setCancelable$core(boolean z) {
        this.cancelable = z;
    }

    @Override // android.app.Dialog
    @Deprecated(message = "Use fluent cancelOnTouchOutside(Boolean) instead.", replaceWith = @ReplaceWith(expression = "cancelOnTouchOutside(cancelOnTouchOutside)", imports = {}))
    public void setCanceledOnTouchOutside(boolean cancelOnTouchOutside) {
        this.cancelOnTouchOutside = cancelOnTouchOutside;
        super.setCanceledOnTouchOutside(cancelOnTouchOutside);
    }

    public final void setCornerRadius$core(@Nullable Float f) {
        this.cornerRadius = f;
    }

    public final void setTitleFont$core(@Nullable Typeface typeface) {
        this.titleFont = typeface;
    }

    @Override // android.app.Dialog
    public void show() {
        b();
        DialogsKt.preShow(this);
        this.dialogBehavior.onPreShow(this);
        super.show();
        this.dialogBehavior.onPostShow(this);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    @NotNull
    public final MaterialDialog title(@StringRes @Nullable Integer res, @Nullable String text) throws TypeCastException {
        MDUtil.INSTANCE.assertOneSet("title", text, res);
        DialogsKt.populateText(this, this.view.getTitleLayout().getTitleView$core(), (32 & 2) != 0 ? null : res, (32 & 4) != 0 ? null : text, (32 & 8) != 0 ? 0 : 0, this.titleFont, (32 & 32) != 0 ? null : Integer.valueOf(R.attr.md_color_title));
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaterialDialog(@NotNull Context context, @NotNull DialogBehavior dialogBehavior) {
        super(context, ThemeKt.inferTheme(context, dialogBehavior));
        Intrinsics.checkParameterIsNotNull(context, "windowContext");
        Intrinsics.checkParameterIsNotNull(dialogBehavior, "dialogBehavior");
        this.windowContext = context;
        this.dialogBehavior = dialogBehavior;
        this.config = new LinkedHashMap();
        this.autoDismissEnabled = true;
        this.cancelOnTouchOutside = true;
        this.cancelable = true;
        this.preShowListeners = new ArrayList();
        this.showListeners = new ArrayList();
        this.dismissListeners = new ArrayList();
        this.cancelListeners = new ArrayList();
        this.positiveListeners = new ArrayList();
        this.negativeListeners = new ArrayList();
        this.neutralListeners = new ArrayList();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Window window = getWindow();
        if (window == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(window, "window!!");
        Intrinsics.checkExpressionValueIsNotNull(layoutInflaterFrom, "layoutInflater");
        ViewGroup viewGroupCreateView = dialogBehavior.createView(context, window, layoutInflaterFrom, this);
        setContentView(viewGroupCreateView);
        DialogLayout dialogLayout = dialogBehavior.getDialogLayout(viewGroupCreateView);
        dialogLayout.attachDialog(this);
        this.view = dialogLayout;
        this.titleFont = FontsKt.font$default(this, null, Integer.valueOf(R.attr.md_font_title), 1, null);
        this.bodyFont = FontsKt.font$default(this, null, Integer.valueOf(R.attr.md_font_body), 1, null);
        this.buttonFont = FontsKt.font$default(this, null, Integer.valueOf(R.attr.md_font_button), 1, null);
        a();
    }

    @NotNull
    public final MaterialDialog show(@NotNull Function1<? super MaterialDialog, Unit> func) {
        Intrinsics.checkParameterIsNotNull(func, "func");
        func.invoke(this);
        show();
        return this;
    }
}
