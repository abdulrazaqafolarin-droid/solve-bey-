package com.tapadoo.alerter;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.LightingColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.r1;
import androidx.window.layout.e;
import androidx.window.layout.g;
import com.tapadoo.alerter.utils.ExAlertKt;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Alert.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 á\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002á\u0001B1\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0012\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0017\u0010\u0010J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b+\u0010*J\u0017\u0010,\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b,\u0010*J\u000f\u0010.\u001a\u00020\u000eH\u0000¢\u0006\u0004\b-\u0010\u0010J\u0017\u00100\u001a\u00020\u000e2\b\b\u0001\u0010/\u001a\u00020\u0007¢\u0006\u0004\b0\u0010&J\u0017\u00102\u001a\u00020\u000e2\b\b\u0001\u00101\u001a\u00020\u0007¢\u0006\u0004\b2\u0010&J\u0015\u00105\u001a\u00020\u000e2\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\u000e2\b\b\u0001\u00107\u001a\u00020\u0007¢\u0006\u0004\b8\u0010&J\u0017\u0010:\u001a\u00020\u000e2\b\b\u0001\u00109\u001a\u00020\u0007¢\u0006\u0004\b:\u0010&J\r\u0010;\u001a\u00020\u000e¢\u0006\u0004\b;\u0010\u0010J\u0015\u00108\u001a\u00020\u000e2\u0006\u0010=\u001a\u00020<¢\u0006\u0004\b8\u0010>J\u0017\u0010@\u001a\u00020\u000e2\b\b\u0001\u0010?\u001a\u00020\u0007¢\u0006\u0004\b@\u0010&J\u0015\u0010C\u001a\u00020\u000e2\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bC\u0010DJ\u0015\u0010E\u001a\u00020\u000e2\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bE\u0010DJ\u0015\u0010:\u001a\u00020\u000e2\u0006\u0010F\u001a\u00020<¢\u0006\u0004\b:\u0010>J\u0017\u0010G\u001a\u00020\u000e2\b\b\u0001\u0010?\u001a\u00020\u0007¢\u0006\u0004\bG\u0010&J\u0017\u0010I\u001a\u00020\u000e2\b\b\u0001\u0010H\u001a\u00020\u0007¢\u0006\u0004\bI\u0010&J\u0017\u0010J\u001a\u00020\u000e2\b\b\u0001\u0010/\u001a\u00020\u0007¢\u0006\u0004\bJ\u0010&J\u0015\u0010J\u001a\u00020\u000e2\u0006\u0010L\u001a\u00020K¢\u0006\u0004\bJ\u0010MJ\u001f\u0010J\u001a\u00020\u000e2\b\b\u0001\u0010/\u001a\u00020\u00072\u0006\u0010O\u001a\u00020N¢\u0006\u0004\bJ\u0010PJ\u0015\u0010I\u001a\u00020\u000e2\u0006\u0010R\u001a\u00020Q¢\u0006\u0004\bI\u0010SJ\u0015\u0010I\u001a\u00020\u000e2\u0006\u00104\u001a\u000203¢\u0006\u0004\bI\u00106J\u0017\u0010U\u001a\u00020\u000e2\b\b\u0001\u0010T\u001a\u00020\u0007¢\u0006\u0004\bU\u0010&J\u0017\u0010V\u001a\u00020\u000e2\b\b\u0001\u0010T\u001a\u00020\u0007¢\u0006\u0004\bV\u0010&J\u0015\u0010W\u001a\u00020\u000e2\u0006\u0010W\u001a\u00020\u001a¢\u0006\u0004\bW\u0010XJ\u0017\u0010Y\u001a\u00020\u000e2\b\b\u0001\u0010H\u001a\u00020\u0007¢\u0006\u0004\bY\u0010&J\u0017\u0010Z\u001a\u00020\u000e2\b\b\u0001\u0010/\u001a\u00020\u0007¢\u0006\u0004\bZ\u0010&J\u0015\u0010Z\u001a\u00020\u000e2\u0006\u0010L\u001a\u00020K¢\u0006\u0004\bZ\u0010MJ\u001f\u0010Z\u001a\u00020\u000e2\b\b\u0001\u0010/\u001a\u00020\u00072\u0006\u0010O\u001a\u00020N¢\u0006\u0004\bZ\u0010PJ\u0015\u0010Y\u001a\u00020\u000e2\u0006\u0010R\u001a\u00020Q¢\u0006\u0004\bY\u0010SJ\u0015\u0010Y\u001a\u00020\u000e2\u0006\u00104\u001a\u000203¢\u0006\u0004\bY\u00106J\u0017\u0010[\u001a\u00020\u000e2\b\b\u0001\u0010T\u001a\u00020\u0007¢\u0006\u0004\b[\u0010&J\u0017\u0010\\\u001a\u00020\u000e2\b\b\u0001\u0010T\u001a\u00020\u0007¢\u0006\u0004\b\\\u0010&J\u0015\u0010]\u001a\u00020\u000e2\u0006\u0010]\u001a\u00020\u001a¢\u0006\u0004\b]\u0010XJ\u0015\u0010_\u001a\u00020\u000e2\u0006\u0010^\u001a\u00020\u001a¢\u0006\u0004\b_\u0010XJ\u0015\u0010a\u001a\u00020\u000e2\u0006\u0010`\u001a\u00020\u0007¢\u0006\u0004\ba\u0010&J\u0015\u0010c\u001a\u00020\u000e2\u0006\u0010b\u001a\u00020\u001a¢\u0006\u0004\bc\u0010XJ\r\u0010d\u001a\u00020\u001a¢\u0006\u0004\bd\u0010eJ\r\u0010f\u001a\u00020\u000e¢\u0006\u0004\bf\u0010\u0010J\u0015\u0010h\u001a\u00020\u000e2\u0006\u0010g\u001a\u00020\u001a¢\u0006\u0004\bh\u0010XJ\u0015\u0010i\u001a\u00020\u000e2\u0006\u0010g\u001a\u00020\u001a¢\u0006\u0004\bi\u0010XJ\u0015\u0010k\u001a\u00020\u000e2\u0006\u0010j\u001a\u00020\u001a¢\u0006\u0004\bk\u0010XJ\u0015\u0010m\u001a\u00020\u000e2\u0006\u0010l\u001a\u00020\u001a¢\u0006\u0004\bm\u0010XJ\u0017\u0010n\u001a\u00020\u000e2\b\b\u0001\u0010/\u001a\u00020\u0007¢\u0006\u0004\bn\u0010&J\u0017\u0010o\u001a\u00020\u000e2\b\b\u0001\u0010/\u001a\u00020\u0007¢\u0006\u0004\bo\u0010&J\u0015\u0010q\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020p¢\u0006\u0004\bq\u0010rJ\u0015\u0010t\u001a\u00020\u000e2\u0006\u0010s\u001a\u00020\u001a¢\u0006\u0004\bt\u0010XJ\u0017\u0010w\u001a\u00020\u000e2\b\u0010v\u001a\u0004\u0018\u00010u¢\u0006\u0004\bw\u0010xJ\u0017\u0010{\u001a\u00020\u000e2\u0006\u0010z\u001a\u00020yH\u0007¢\u0006\u0004\b{\u0010|J'\u0010~\u001a\u00020\u000e2\u0006\u0010F\u001a\u00020<2\b\b\u0001\u0010}\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0002¢\u0006\u0004\b~\u0010\u007fJ\u0011\u0010\u0081\u0001\u001a\u00030\u0080\u0001¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u0011\u0010\u0083\u0001\u001a\u00030\u0080\u0001¢\u0006\u0006\b\u0083\u0001\u0010\u0082\u0001J\u0011\u0010\u0084\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\b\u0084\u0001\u0010eJ\u001a\u0010\u0086\u0001\u001a\u00020\u000e2\u0007\u0010\u0085\u0001\u001a\u00020\u001dH\u0016¢\u0006\u0005\b\u0086\u0001\u0010 J$\u0010\u0088\u0001\u001a\u00020\u000e2\u0007\u0010\u0085\u0001\u001a\u00020\u001d2\u0007\u0010\u0087\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001a\u0010\u008b\u0001\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0011\u0010\u008a\u0001R+\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u008c\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b\u000f\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R(\u0010\u0098\u0001\u001a\u00020'8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0005\b\u0097\u0001\u0010*R(\u0010\u009c\u0001\u001a\u00020'8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0099\u0001\u0010\u0094\u0001\u001a\u0006\b\u009a\u0001\u0010\u0096\u0001\"\u0005\b\u009b\u0001\u0010*R*\u0010¤\u0001\u001a\u00030\u009d\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001R\u0018\u0010W\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u0019\u0010¨\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¦\u0001R\u0018\u0010j\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010¦\u0001R\u0018\u0010l\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0001\u0010¦\u0001R\u0018\u0010]\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¦\u0001R\u0018\u0010_\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010¦\u0001R\u0019\u0010®\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0001\u0010¦\u0001R\u001c\u0010²\u0001\u001a\u0005\u0018\u00010¯\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u0018\u0010d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010¦\u0001R-\u0010¹\u0001\u001a\u0016\u0012\u0005\u0012\u00030µ\u00010´\u0001j\n\u0012\u0005\u0012\u00030µ\u0001`¶\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R*\u0010¿\u0001\u001a\u0004\u0018\u00010A8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bº\u0001\u0010»\u0001\u001a\u0006\b¼\u0001\u0010½\u0001\"\u0005\b¾\u0001\u0010DR\u0019\u0010Á\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010¦\u0001R\u0018\u0010s\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010¦\u0001R\u001a\u0010v\u001a\u0004\u0018\u00010u8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R1\u0010Ë\u0001\u001a\u00020\u00072\u0007\u0010Å\u0001\u001a\u00020\u00078\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0006\bÆ\u0001\u0010Ç\u0001\u001a\u0006\bÈ\u0001\u0010É\u0001\"\u0005\bÊ\u0001\u0010&R\"\u0010Ð\u0001\u001a\u0004\u0018\u00010\u001d8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÌ\u0001\u0010Í\u0001\u001a\u0006\bÎ\u0001\u0010Ï\u0001R\"\u0010Ô\u0001\u001a\u0005\u0018\u00010Ñ\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u001e\u0010Í\u0001\u001a\u0006\bÒ\u0001\u0010Ó\u0001R \u0010×\u0001\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÕ\u0001\u0010Í\u0001\u001a\u0006\bÖ\u0001\u0010É\u0001R\u0017\u0010Ù\u0001\u001a\u00020\u00078BX\u0082\u0004¢\u0006\b\u001a\u0006\bØ\u0001\u0010É\u0001R\u0017\u0010Û\u0001\u001a\u00020\u00078BX\u0082\u0004¢\u0006\b\u001a\u0006\bÚ\u0001\u0010É\u0001R\u0017\u0010Ý\u0001\u001a\u00020\u00078BX\u0082\u0004¢\u0006\b\u001a\u0006\bÜ\u0001\u0010É\u0001R)\u0010Þ\u0001\u001a\u00020\u00072\u0007\u0010Þ\u0001\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\u000f\u001a\u0006\bß\u0001\u0010É\u0001\"\u0005\bà\u0001\u0010&¨\u0006â\u0001"}, d2 = {"Lcom/tapadoo/alerter/Alert;", "Landroid/widget/FrameLayout;", "Landroid/view/View$OnClickListener;", "Landroid/view/animation/Animation$AnimationListener;", "Lcom/tapadoo/alerter/SwipeDismissTouchListener$DismissCallbacks;", "Landroid/content/Context;", "context", "", "layoutId", "Landroid/util/AttributeSet;", "attrs", "defStyle", "<init>", "(Landroid/content/Context;ILandroid/util/AttributeSet;I)V", "", "b", "()V", "a", "onAttachedToWindow", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "onDetachedFromWindow", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "listener", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "visibility", "setVisibility", "(I)V", "Landroid/view/animation/Animation;", "animation", "onAnimationStart", "(Landroid/view/animation/Animation;)V", "onAnimationEnd", "onAnimationRepeat", "removeFromParent$alerter_release", "removeFromParent", "color", "setAlertBackgroundColor", "resource", "setAlertBackgroundResource", "Landroid/graphics/drawable/Drawable;", "drawable", "setAlertBackgroundDrawable", "(Landroid/graphics/drawable/Drawable;)V", "titleId", "setTitle", "textId", "setText", "disableOutsideTouch", "", "title", "(Ljava/lang/CharSequence;)V", "textAppearance", "setTitleAppearance", "Landroid/graphics/Typeface;", "typeface", "setTitleTypeface", "(Landroid/graphics/Typeface;)V", "setTextTypeface", "text", "setTextAppearance", "iconId", "setIcon", "setIconColorFilter", "Landroid/graphics/ColorFilter;", "colorFilter", "(Landroid/graphics/ColorFilter;)V", "Landroid/graphics/PorterDuff$Mode;", "mode", "(ILandroid/graphics/PorterDuff$Mode;)V", "Landroid/graphics/Bitmap;", "bitmap", "(Landroid/graphics/Bitmap;)V", "size", "setIconSize", "setIconPixelSize", "showIcon", "(Z)V", "setRightIcon", "setRightIconColorFilter", "setRightIconSize", "setRightIconPixelSize", "showRightIcon", "enabled", "enableClickAnimation", "position", "setRightIconPosition", "dismissible", "setDismissible", "isDismissible", "()Z", "enableSwipeToDismiss", "shouldPulse", "pulseIcon", "pulseRightIcon", "enableInfiniteDuration", "setEnableInfiniteDuration", "enableProgress", "setEnableProgress", "setProgressColorRes", "setProgressColorInt", "Lcom/tapadoo/alerter/OnShowAlertListener;", "setOnShowListener", "(Lcom/tapadoo/alerter/OnShowAlertListener;)V", "vibrationEnabled", "setVibrationEnabled", "Landroid/net/Uri;", "soundUri", "setSound", "(Landroid/net/Uri;)V", "", "elevation", "setBackgroundElevation", "(F)V", "style", "addButton", "(Ljava/lang/CharSequence;ILandroid/view/View$OnClickListener;)V", "Landroid/widget/TextView;", "getTitle", "()Landroid/widget/TextView;", "getText", "canDismiss", "view", "onDismiss", "touch", "onTouch", "(Landroid/view/View;Z)V", "Lcom/tapadoo/alerter/OnShowAlertListener;", "onShowListener", "Lcom/tapadoo/alerter/OnHideAlertListener;", "Lcom/tapadoo/alerter/OnHideAlertListener;", "getOnHideListener$alerter_release", "()Lcom/tapadoo/alerter/OnHideAlertListener;", "setOnHideListener$alerter_release", "(Lcom/tapadoo/alerter/OnHideAlertListener;)V", "onHideListener", "c", "Landroid/view/animation/Animation;", "getEnterAnimation$alerter_release", "()Landroid/view/animation/Animation;", "setEnterAnimation$alerter_release", "enterAnimation", "d", "getExitAnimation$alerter_release", "setExitAnimation$alerter_release", "exitAnimation", "", "e", "J", "getDuration$alerter_release", "()J", "setDuration$alerter_release", "(J)V", "duration", "f", "Z", "g", "enableIconPulse", "h", "i", "j", "k", "l", "enableRightIconPurse", "Ljava/lang/Runnable;", "m", "Ljava/lang/Runnable;", "runningAnimation", "n", "Ljava/util/ArrayList;", "Landroid/widget/Button;", "Lkotlin/collections/ArrayList;", "o", "Ljava/util/ArrayList;", "buttons", "p", "Landroid/graphics/Typeface;", "getButtonTypeFace", "()Landroid/graphics/Typeface;", "setButtonTypeFace", "buttonTypeFace", "q", "marginSet", "r", "s", "Landroid/net/Uri;", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "t", "I", "getLayoutGravity", "()I", "setLayoutGravity", "layoutGravity", "u", "Lkotlin/Lazy;", "getLayoutContainer", "()Landroid/view/View;", "layoutContainer", "Landroid/view/Display;", "getCurrentDisplay", "()Landroid/view/Display;", "currentDisplay", "w", "getNavigationBarHeight", "navigationBarHeight", "getPhysicalScreenHeight", "physicalScreenHeight", "getUsableScreenHeight", "usableScreenHeight", "getCutoutsHeight", "cutoutsHeight", "contentGravity", "getContentGravity", "setContentGravity", "Companion", "alerter_release"}, k = 1, mv = {1, 4, 1})
@SuppressLint({"ViewConstructor"})
public final class Alert extends FrameLayout implements View.OnClickListener, Animation.AnimationListener, SwipeDismissTouchListener.DismissCallbacks {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public OnShowAlertListener onShowListener;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public OnHideAlertListener onHideListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public Animation enterAnimation;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Animation exitAnimation;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public long duration;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean showIcon;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean enableIconPulse;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean enableInfiniteDuration;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean enableProgress;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean showRightIcon;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean enableClickAnimation;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public boolean enableRightIconPurse;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public Runnable runningAnimation;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean isDismissible;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public ArrayList<Button> buttons;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @Nullable
    public Typeface buttonTypeFace;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public boolean marginSet;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public boolean vibrationEnabled;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public Uri soundUri;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public int layoutGravity;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @Nullable
    public final Lazy layoutContainer;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Lazy currentDisplay;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Lazy navigationBarHeight;
    public HashMap x;

    @JvmOverloads
    public Alert(@NotNull Context context, @LayoutRes int i) {
        this(context, i, null, 0, 12, null);
    }

    private final Display getCurrentDisplay() {
        return (Display) this.currentDisplay.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getCutoutsHeight() {
        WindowInsets rootWindowInsets;
        DisplayCutout displayCutoutA;
        int iA;
        int iA2;
        DisplayCutout cutout;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            Display currentDisplay = getCurrentDisplay();
            if (currentDisplay == null || (cutout = currentDisplay.getCutout()) == null) {
                return 0;
            }
            iA = g.a(cutout);
            iA2 = e.a(cutout);
        } else {
            if (i < 28 || (rootWindowInsets = getRootWindowInsets()) == null || (displayCutoutA = r1.a(rootWindowInsets)) == null) {
                return 0;
            }
            iA = g.a(displayCutoutA);
            iA2 = e.a(displayCutoutA);
        }
        return iA + iA2;
    }

    private final int getNavigationBarHeight() {
        return ((Number) this.navigationBarHeight.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getPhysicalScreenHeight() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display currentDisplay = getCurrentDisplay();
        if (currentDisplay != null) {
            currentDisplay.getRealMetrics(displayMetrics);
        }
        return displayMetrics.heightPixels;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getUsableScreenHeight() {
        Resources system = Resources.getSystem();
        Intrinsics.checkNotNullExpressionValue(system, "Resources.getSystem()");
        return system.getDisplayMetrics().heightPixels;
    }

    public void _$_clearFindViewByIdCache() {
        HashMap map = this.x;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this.x == null) {
            this.x = new HashMap();
        }
        View view = (View) this.x.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.x.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final void a() {
        try {
            this.exitAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.tapadoo.alerter.Alert$hide$1
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(@NotNull Animation animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.removeFromParent$alerter_release();
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(@NotNull Animation animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(@NotNull Animation animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Alert alert = this.a;
                    int i = R.id.llAlertBackground;
                    LinearLayout linearLayout = (LinearLayout) alert._$_findCachedViewById(i);
                    if (linearLayout != null) {
                        linearLayout.setOnClickListener(null);
                    }
                    LinearLayout linearLayout2 = (LinearLayout) this.a._$_findCachedViewById(i);
                    if (linearLayout2 != null) {
                        linearLayout2.setClickable(false);
                    }
                }
            });
            startAnimation(this.exitAnimation);
        } catch (Exception e) {
            Log.e(Alert.class.getSimpleName(), Log.getStackTraceString(e));
        }
    }

    public final void addButton(@NotNull CharSequence text, @StyleRes int style, @NotNull View.OnClickListener onClick) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Button button = new Button(new ContextThemeWrapper(getContext(), style), null, style);
        button.setText(text);
        button.setOnClickListener(onClick);
        this.buttons.add(button);
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.llAlertBackground);
        if (linearLayout != null) {
            linearLayout.setPadding(linearLayout.getPaddingLeft(), linearLayout.getPaddingTop(), linearLayout.getPaddingRight(), linearLayout.getPaddingBottom() / 2);
        }
    }

    @TargetApi(11)
    public final void b() {
        if (this.enableInfiniteDuration) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.tapadoo.alerter.Alert$startHideAnimation$1
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a();
            }
        };
        this.runningAnimation = runnable;
        postDelayed(runnable, this.duration);
    }

    @Override // com.tapadoo.alerter.SwipeDismissTouchListener.DismissCallbacks
    /* JADX INFO: renamed from: canDismiss, reason: from getter */
    public boolean getIsDismissible() {
        return this.isDismissible;
    }

    public final void disableOutsideTouch() {
        FrameLayout flClickShield = (FrameLayout) _$_findCachedViewById(R.id.flClickShield);
        Intrinsics.checkNotNullExpressionValue(flClickShield, "flClickShield");
        flClickShield.setClickable(true);
    }

    public final void enableClickAnimation(boolean enabled) {
        this.enableClickAnimation = enabled;
    }

    public final void enableSwipeToDismiss() {
        LinearLayout it = (LinearLayout) _$_findCachedViewById(R.id.llAlertBackground);
        Intrinsics.checkNotNullExpressionValue(it, "it");
        it.setOnTouchListener(new SwipeDismissTouchListener(it, new SwipeDismissTouchListener.DismissCallbacks() { // from class: com.tapadoo.alerter.Alert$enableSwipeToDismiss$$inlined$let$lambda$1
            @Override // com.tapadoo.alerter.SwipeDismissTouchListener.DismissCallbacks
            /* JADX INFO: renamed from: canDismiss */
            public boolean getIsDismissible() {
                return true;
            }

            @Override // com.tapadoo.alerter.SwipeDismissTouchListener.DismissCallbacks
            public void onDismiss(@NotNull View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                this.a.removeFromParent$alerter_release();
            }

            @Override // com.tapadoo.alerter.SwipeDismissTouchListener.DismissCallbacks
            public void onTouch(@NotNull View view, boolean touch) {
                Intrinsics.checkNotNullParameter(view, "view");
            }
        }));
    }

    @Nullable
    public final Typeface getButtonTypeFace() {
        return this.buttonTypeFace;
    }

    public final int getContentGravity() {
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.llAlertBackground);
        ViewGroup.LayoutParams layoutParams = linearLayout != null ? linearLayout.getLayoutParams() : null;
        if (layoutParams != null) {
            return ((FrameLayout.LayoutParams) layoutParams).gravity;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
    }

    /* JADX INFO: renamed from: getDuration$alerter_release, reason: from getter */
    public final long getDuration() {
        return this.duration;
    }

    @NotNull
    /* JADX INFO: renamed from: getEnterAnimation$alerter_release, reason: from getter */
    public final Animation getEnterAnimation() {
        return this.enterAnimation;
    }

    @NotNull
    /* JADX INFO: renamed from: getExitAnimation$alerter_release, reason: from getter */
    public final Animation getExitAnimation() {
        return this.exitAnimation;
    }

    @Nullable
    public final View getLayoutContainer() {
        return (View) this.layoutContainer.getValue();
    }

    public final int getLayoutGravity() {
        return this.layoutGravity;
    }

    @Nullable
    /* JADX INFO: renamed from: getOnHideListener$alerter_release, reason: from getter */
    public final OnHideAlertListener getOnHideListener() {
        return this.onHideListener;
    }

    @NotNull
    public final TextView getText() {
        AppCompatTextView tvText = _$_findCachedViewById(R.id.tvText);
        Intrinsics.checkNotNullExpressionValue(tvText, "tvText");
        return tvText;
    }

    @NotNull
    public final TextView getTitle() {
        AppCompatTextView tvTitle = _$_findCachedViewById(R.id.tvTitle);
        Intrinsics.checkNotNullExpressionValue(tvTitle, "tvTitle");
        return tvTitle;
    }

    public final boolean isDismissible() {
        return this.isDismissible;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(@NotNull Animation animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        OnShowAlertListener onShowAlertListener = this.onShowListener;
        if (onShowAlertListener != null) {
            onShowAlertListener.onShow();
        }
        b();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(@NotNull Animation animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(@NotNull Animation animation) {
        AppCompatImageView appCompatImageView_$_findCachedViewById;
        AppCompatImageView appCompatImageView_$_findCachedViewById2;
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (isInEditMode()) {
            return;
        }
        setVisibility(0);
        if (this.vibrationEnabled) {
            performHapticFeedback(1);
        }
        if (this.soundUri != null) {
            RingtoneManager.getRingtone(getContext(), this.soundUri).play();
        }
        if (this.enableProgress) {
            AppCompatImageView appCompatImageView_$_findCachedViewById3 = _$_findCachedViewById(R.id.ivIcon);
            if (appCompatImageView_$_findCachedViewById3 != null) {
                appCompatImageView_$_findCachedViewById3.setVisibility(4);
            }
            AppCompatImageView appCompatImageView_$_findCachedViewById4 = _$_findCachedViewById(R.id.ivRightIcon);
            if (appCompatImageView_$_findCachedViewById4 != null) {
                appCompatImageView_$_findCachedViewById4.setVisibility(4);
            }
            ProgressBar progressBar = (ProgressBar) _$_findCachedViewById(R.id.pbProgress);
            if (progressBar != null) {
                progressBar.setVisibility(0);
                return;
            }
            return;
        }
        if (this.showIcon) {
            int i = R.id.ivIcon;
            AppCompatImageView appCompatImageView_$_findCachedViewById5 = _$_findCachedViewById(i);
            if (appCompatImageView_$_findCachedViewById5 != null) {
                appCompatImageView_$_findCachedViewById5.setVisibility(0);
            }
            if (this.enableIconPulse && (appCompatImageView_$_findCachedViewById2 = _$_findCachedViewById(i)) != null) {
                appCompatImageView_$_findCachedViewById2.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.alerter_pulse));
            }
        } else {
            FrameLayout frameLayout = (FrameLayout) _$_findCachedViewById(R.id.flIconContainer);
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
        }
        if (!this.showRightIcon) {
            FrameLayout frameLayout2 = (FrameLayout) _$_findCachedViewById(R.id.flRightIconContainer);
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
                return;
            }
            return;
        }
        int i2 = R.id.ivRightIcon;
        AppCompatImageView appCompatImageView_$_findCachedViewById6 = _$_findCachedViewById(i2);
        if (appCompatImageView_$_findCachedViewById6 != null) {
            appCompatImageView_$_findCachedViewById6.setVisibility(0);
        }
        if (!this.enableRightIconPurse || (appCompatImageView_$_findCachedViewById = _$_findCachedViewById(i2)) == null) {
            return;
        }
        appCompatImageView_$_findCachedViewById.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.alerter_pulse));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        Drawable rippleDrawable;
        super.onAttachedToWindow();
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.llAlertBackground);
        if (this.enableClickAnimation) {
            Context context = linearLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            rippleDrawable = ExAlertKt.getRippleDrawable(context);
        } else {
            rippleDrawable = null;
        }
        linearLayout.setForeground(rippleDrawable);
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
        int i = this.layoutGravity;
        ((FrameLayout.LayoutParams) layoutParams).gravity = i;
        if (i != 48) {
            linearLayout.setPadding(linearLayout.getPaddingLeft(), ExAlertKt.getDimenPixelSize(this, R.dimen.alerter_padding_default), linearLayout.getPaddingRight(), ExAlertKt.getDimenPixelSize(this, R.dimen.alerter_alert_padding));
        }
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        if (layoutParams2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
        if (this.layoutGravity != 48) {
            marginLayoutParams.bottomMargin = getNavigationBarHeight();
        }
        this.enterAnimation.setAnimationListener(this);
        setAnimation(this.enterAnimation);
        for (Button button : this.buttons) {
            Typeface typeface = this.buttonTypeFace;
            if (typeface != null) {
                button.setTypeface(typeface);
            }
            ((LinearLayout) _$_findCachedViewById(R.id.llButtonContainer)).addView(button);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.isDismissible) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.enterAnimation.setAnimationListener(null);
    }

    @Override // com.tapadoo.alerter.SwipeDismissTouchListener.DismissCallbacks
    public void onDismiss(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        FrameLayout frameLayout = (FrameLayout) _$_findCachedViewById(R.id.flClickShield);
        if (frameLayout != null) {
            frameLayout.removeView((LinearLayout) _$_findCachedViewById(R.id.llAlertBackground));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (!this.marginSet) {
            this.marginSet = true;
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = ExAlertKt.getDimenPixelSize(this, R.dimen.alerter_alert_negative_margin_top);
            if (Build.VERSION.SDK_INT >= 28) {
                LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.llAlertBackground);
                linearLayout.setPadding(linearLayout.getPaddingLeft(), linearLayout.getPaddingTop() + (ExAlertKt.notchHeight(this) / 2), linearLayout.getPaddingRight(), linearLayout.getPaddingBottom());
            }
        }
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    @Override // com.tapadoo.alerter.SwipeDismissTouchListener.DismissCallbacks
    public void onTouch(@NotNull View view, boolean touch) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (touch) {
            removeCallbacks(this.runningAnimation);
        } else {
            b();
        }
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.performClick();
        return super.onTouchEvent(event);
    }

    public final void pulseIcon(boolean shouldPulse) {
        this.enableIconPulse = shouldPulse;
    }

    public final void pulseRightIcon(boolean shouldPulse) {
        this.enableRightIconPurse = shouldPulse;
    }

    public final void removeFromParent$alerter_release() {
        clearAnimation();
        setVisibility(8);
        postDelayed(new Runnable() { // from class: com.tapadoo.alerter.Alert$removeFromParent$1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (this.a.getParent() != null) {
                        try {
                            ViewParent parent = this.a.getParent();
                            if (parent == null) {
                                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
                            }
                            ((ViewGroup) parent).removeView(this.a);
                            OnHideAlertListener onHideListener = this.a.getOnHideListener();
                            if (onHideListener != null) {
                                onHideListener.onHide();
                            }
                        } catch (Exception unused) {
                            Log.e(Alert$removeFromParent$1.class.getSimpleName(), "Cannot remove from parent layout");
                        }
                    }
                } catch (Exception e) {
                    Log.e(Alert$removeFromParent$1.class.getSimpleName(), Log.getStackTraceString(e));
                }
            }
        }, 100);
    }

    public final void setAlertBackgroundColor(@ColorInt int color) {
        ((LinearLayout) _$_findCachedViewById(R.id.llAlertBackground)).setBackgroundColor(color);
    }

    public final void setAlertBackgroundDrawable(@NotNull Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        ViewCompat.setBackground((LinearLayout) _$_findCachedViewById(R.id.llAlertBackground), drawable);
    }

    public final void setAlertBackgroundResource(@DrawableRes int resource) {
        ((LinearLayout) _$_findCachedViewById(R.id.llAlertBackground)).setBackgroundResource(resource);
    }

    @RequiresApi(21)
    public final void setBackgroundElevation(float elevation) {
        LinearLayout llAlertBackground = (LinearLayout) _$_findCachedViewById(R.id.llAlertBackground);
        Intrinsics.checkNotNullExpressionValue(llAlertBackground, "llAlertBackground");
        llAlertBackground.setElevation(elevation);
    }

    public final void setButtonTypeFace(@Nullable Typeface typeface) {
        this.buttonTypeFace = typeface;
    }

    public final void setContentGravity(int i) {
        AppCompatTextView appCompatTextView_$_findCachedViewById = _$_findCachedViewById(R.id.tvTitle);
        ViewGroup.LayoutParams layoutParams = appCompatTextView_$_findCachedViewById != null ? appCompatTextView_$_findCachedViewById.getLayoutParams() : null;
        if (!(layoutParams instanceof LinearLayout.LayoutParams)) {
            layoutParams = null;
        }
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        if (layoutParams2 != null) {
            layoutParams2.gravity = i;
        }
        int i2 = R.id.tvText;
        AppCompatTextView appCompatTextView_$_findCachedViewById2 = _$_findCachedViewById(i2);
        ViewGroup.LayoutParams layoutParams3 = appCompatTextView_$_findCachedViewById2 != null ? appCompatTextView_$_findCachedViewById2.getLayoutParams() : null;
        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) (layoutParams3 instanceof LinearLayout.LayoutParams ? layoutParams3 : null);
        if (layoutParams4 != null) {
            layoutParams4.gravity = i;
        }
        AppCompatTextView appCompatTextView_$_findCachedViewById3 = _$_findCachedViewById(i2);
        if (appCompatTextView_$_findCachedViewById3 != null) {
            appCompatTextView_$_findCachedViewById3.setLayoutParams(layoutParams4);
        }
    }

    public final void setDismissible(boolean dismissible) {
        this.isDismissible = dismissible;
    }

    public final void setDuration$alerter_release(long j) {
        this.duration = j;
    }

    public final void setEnableInfiniteDuration(boolean enableInfiniteDuration) {
        this.enableInfiniteDuration = enableInfiniteDuration;
    }

    public final void setEnableProgress(boolean enableProgress) {
        this.enableProgress = enableProgress;
    }

    public final void setEnterAnimation$alerter_release(@NotNull Animation animation) {
        Intrinsics.checkNotNullParameter(animation, "<set-?>");
        this.enterAnimation = animation;
    }

    public final void setExitAnimation$alerter_release(@NotNull Animation animation) {
        Intrinsics.checkNotNullParameter(animation, "<set-?>");
        this.exitAnimation = animation;
    }

    public final void setIcon(@DrawableRes int iconId) {
        AppCompatImageView appCompatImageView_$_findCachedViewById = _$_findCachedViewById(R.id.ivIcon);
        if (appCompatImageView_$_findCachedViewById != null) {
            appCompatImageView_$_findCachedViewById.setImageDrawable(AppCompatResources.getDrawable(getContext(), iconId));
        }
    }

    public final void setIconColorFilter(@ColorInt int color) {
        AppCompatImageView appCompatImageView_$_findCachedViewById = _$_findCachedViewById(R.id.ivIcon);
        if (appCompatImageView_$_findCachedViewById != null) {
            appCompatImageView_$_findCachedViewById.setColorFilter(color);
        }
    }

    public final void setIconPixelSize(@Px int size) {
        int i = R.id.ivIcon;
        AppCompatImageView ivIcon = _$_findCachedViewById(i);
        Intrinsics.checkNotNullExpressionValue(ivIcon, "ivIcon");
        AppCompatImageView ivIcon2 = _$_findCachedViewById(i);
        Intrinsics.checkNotNullExpressionValue(ivIcon2, "ivIcon");
        ViewGroup.LayoutParams layoutParams = ivIcon2.getLayoutParams();
        layoutParams.width = size;
        layoutParams.height = size;
        setMinimumWidth(size);
        setMinimumHeight(size);
        Unit unit = Unit.INSTANCE;
        ivIcon.setLayoutParams(layoutParams);
    }

    public final void setIconSize(@DimenRes int size) {
        setIconPixelSize(ExAlertKt.getDimenPixelSize(this, size));
    }

    public final void setLayoutGravity(int i) {
        if (i != 48) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.alerter_slide_in_from_bottom);
            Intrinsics.checkNotNullExpressionValue(animationLoadAnimation, "AnimationUtils.loadAnima…ter_slide_in_from_bottom)");
            this.enterAnimation = animationLoadAnimation;
            Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(getContext(), R.anim.alerter_slide_out_to_bottom);
            Intrinsics.checkNotNullExpressionValue(animationLoadAnimation2, "AnimationUtils.loadAnima…rter_slide_out_to_bottom)");
            this.exitAnimation = animationLoadAnimation2;
        }
        this.layoutGravity = i;
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener listener) {
        ((LinearLayout) _$_findCachedViewById(R.id.llAlertBackground)).setOnClickListener(listener);
    }

    public final void setOnHideListener$alerter_release(@Nullable OnHideAlertListener onHideAlertListener) {
        this.onHideListener = onHideAlertListener;
    }

    public final void setOnShowListener(@NotNull OnShowAlertListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onShowListener = listener;
    }

    public final void setProgressColorInt(@ColorInt int color) {
        Drawable progressDrawable;
        ProgressBar progressBar = (ProgressBar) _$_findCachedViewById(R.id.pbProgress);
        if (progressBar == null || (progressDrawable = progressBar.getProgressDrawable()) == null) {
            return;
        }
        progressDrawable.setColorFilter(new LightingColorFilter(-16777216, color));
    }

    public final void setProgressColorRes(@ColorRes int color) {
        Drawable progressDrawable;
        ProgressBar progressBar = (ProgressBar) _$_findCachedViewById(R.id.pbProgress);
        if (progressBar == null || (progressDrawable = progressBar.getProgressDrawable()) == null) {
            return;
        }
        progressDrawable.setColorFilter(new LightingColorFilter(-16777216, ContextCompat.getColor(getContext(), color)));
    }

    public final void setRightIcon(@DrawableRes int iconId) {
        AppCompatImageView appCompatImageView_$_findCachedViewById = _$_findCachedViewById(R.id.ivRightIcon);
        if (appCompatImageView_$_findCachedViewById != null) {
            appCompatImageView_$_findCachedViewById.setImageDrawable(AppCompatResources.getDrawable(getContext(), iconId));
        }
    }

    public final void setRightIconColorFilter(@ColorInt int color) {
        AppCompatImageView appCompatImageView_$_findCachedViewById = _$_findCachedViewById(R.id.ivRightIcon);
        if (appCompatImageView_$_findCachedViewById != null) {
            appCompatImageView_$_findCachedViewById.setColorFilter(color);
        }
    }

    public final void setRightIconPixelSize(@Px int size) {
        int i = R.id.ivRightIcon;
        AppCompatImageView ivRightIcon = _$_findCachedViewById(i);
        Intrinsics.checkNotNullExpressionValue(ivRightIcon, "ivRightIcon");
        AppCompatImageView ivRightIcon2 = _$_findCachedViewById(i);
        Intrinsics.checkNotNullExpressionValue(ivRightIcon2, "ivRightIcon");
        ViewGroup.LayoutParams layoutParams = ivRightIcon2.getLayoutParams();
        layoutParams.width = size;
        layoutParams.height = size;
        setMinimumWidth(size);
        setMinimumHeight(size);
        Unit unit = Unit.INSTANCE;
        ivRightIcon.setLayoutParams(layoutParams);
    }

    public final void setRightIconPosition(int position) {
        if (position == 48 || position == 17 || position == 16 || position == 80) {
            int i = R.id.flRightIconContainer;
            FrameLayout flRightIconContainer = (FrameLayout) _$_findCachedViewById(i);
            Intrinsics.checkNotNullExpressionValue(flRightIconContainer, "flRightIconContainer");
            FrameLayout flRightIconContainer2 = (FrameLayout) _$_findCachedViewById(i);
            Intrinsics.checkNotNullExpressionValue(flRightIconContainer2, "flRightIconContainer");
            ViewGroup.LayoutParams layoutParams = flRightIconContainer2.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            }
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.gravity = position;
            Unit unit = Unit.INSTANCE;
            flRightIconContainer.setLayoutParams(layoutParams2);
        }
    }

    public final void setRightIconSize(@DimenRes int size) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        setRightIconPixelSize(context.getResources().getDimensionPixelSize(size));
    }

    public final void setSound(@Nullable Uri soundUri) {
        this.soundUri = soundUri;
    }

    public final void setText(@StringRes int textId) {
        String string = getContext().getString(textId);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(textId)");
        setText(string);
    }

    public final void setTextAppearance(@StyleRes int textAppearance) {
        AppCompatTextView appCompatTextView_$_findCachedViewById = _$_findCachedViewById(R.id.tvText);
        if (appCompatTextView_$_findCachedViewById != null) {
            appCompatTextView_$_findCachedViewById.setTextAppearance(textAppearance);
        }
    }

    public final void setTextTypeface(@NotNull Typeface typeface) {
        Intrinsics.checkNotNullParameter(typeface, "typeface");
        AppCompatTextView appCompatTextView_$_findCachedViewById = _$_findCachedViewById(R.id.tvText);
        if (appCompatTextView_$_findCachedViewById != null) {
            appCompatTextView_$_findCachedViewById.setTypeface(typeface);
        }
    }

    public final void setTitle(@StringRes int titleId) {
        String string = getContext().getString(titleId);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(titleId)");
        setTitle(string);
    }

    public final void setTitleAppearance(@StyleRes int textAppearance) {
        AppCompatTextView appCompatTextView_$_findCachedViewById = _$_findCachedViewById(R.id.tvTitle);
        if (appCompatTextView_$_findCachedViewById != null) {
            appCompatTextView_$_findCachedViewById.setTextAppearance(textAppearance);
        }
    }

    public final void setTitleTypeface(@NotNull Typeface typeface) {
        Intrinsics.checkNotNullParameter(typeface, "typeface");
        AppCompatTextView appCompatTextView_$_findCachedViewById = _$_findCachedViewById(R.id.tvTitle);
        if (appCompatTextView_$_findCachedViewById != null) {
            appCompatTextView_$_findCachedViewById.setTypeface(typeface);
        }
    }

    public final void setVibrationEnabled(boolean vibrationEnabled) {
        this.vibrationEnabled = vibrationEnabled;
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(i)");
            childAt.setVisibility(visibility);
        }
    }

    public final void showIcon(boolean showIcon) {
        this.showIcon = showIcon;
    }

    public final void showRightIcon(boolean showRightIcon) {
        this.showRightIcon = showRightIcon;
    }

    @JvmOverloads
    public Alert(@NotNull Context context, @LayoutRes int i, @Nullable AttributeSet attributeSet) {
        this(context, i, attributeSet, 0, 8, null);
    }

    public final void setIcon(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        AppCompatImageView appCompatImageView_$_findCachedViewById = _$_findCachedViewById(R.id.ivIcon);
        if (appCompatImageView_$_findCachedViewById != null) {
            appCompatImageView_$_findCachedViewById.setImageBitmap(bitmap);
        }
    }

    public final void setIconColorFilter(@NotNull ColorFilter colorFilter) {
        Intrinsics.checkNotNullParameter(colorFilter, "colorFilter");
        AppCompatImageView appCompatImageView_$_findCachedViewById = _$_findCachedViewById(R.id.ivIcon);
        if (appCompatImageView_$_findCachedViewById != null) {
            appCompatImageView_$_findCachedViewById.setColorFilter(colorFilter);
        }
    }

    public final void setRightIcon(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        AppCompatImageView appCompatImageView_$_findCachedViewById = _$_findCachedViewById(R.id.ivRightIcon);
        if (appCompatImageView_$_findCachedViewById != null) {
            appCompatImageView_$_findCachedViewById.setImageBitmap(bitmap);
        }
    }

    public final void setRightIconColorFilter(@NotNull ColorFilter colorFilter) {
        Intrinsics.checkNotNullParameter(colorFilter, "colorFilter");
        AppCompatImageView appCompatImageView_$_findCachedViewById = _$_findCachedViewById(R.id.ivRightIcon);
        if (appCompatImageView_$_findCachedViewById != null) {
            appCompatImageView_$_findCachedViewById.setColorFilter(colorFilter);
        }
    }

    public final void setText(@NotNull CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (TextUtils.isEmpty(text)) {
            return;
        }
        int i = R.id.tvText;
        AppCompatTextView appCompatTextView_$_findCachedViewById = _$_findCachedViewById(i);
        if (appCompatTextView_$_findCachedViewById != null) {
            appCompatTextView_$_findCachedViewById.setVisibility(0);
        }
        AppCompatTextView appCompatTextView_$_findCachedViewById2 = _$_findCachedViewById(i);
        if (appCompatTextView_$_findCachedViewById2 != null) {
            appCompatTextView_$_findCachedViewById2.setText(text);
        }
    }

    public final void setTitle(@NotNull CharSequence title) {
        Intrinsics.checkNotNullParameter(title, "title");
        if (TextUtils.isEmpty(title)) {
            return;
        }
        int i = R.id.tvTitle;
        AppCompatTextView appCompatTextView_$_findCachedViewById = _$_findCachedViewById(i);
        if (appCompatTextView_$_findCachedViewById != null) {
            appCompatTextView_$_findCachedViewById.setVisibility(0);
        }
        AppCompatTextView appCompatTextView_$_findCachedViewById2 = _$_findCachedViewById(i);
        if (appCompatTextView_$_findCachedViewById2 != null) {
            appCompatTextView_$_findCachedViewById2.setText(title);
        }
    }

    public /* synthetic */ Alert(Context context, int i, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, i, (i3 & 4) != 0 ? null : attributeSet, (i3 & 8) != 0 ? 0 : i2);
    }

    public final void setIcon(@NotNull Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        AppCompatImageView appCompatImageView_$_findCachedViewById = _$_findCachedViewById(R.id.ivIcon);
        if (appCompatImageView_$_findCachedViewById != null) {
            appCompatImageView_$_findCachedViewById.setImageDrawable(drawable);
        }
    }

    public final void setIconColorFilter(@ColorInt int color, @NotNull PorterDuff.Mode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        AppCompatImageView appCompatImageView_$_findCachedViewById = _$_findCachedViewById(R.id.ivIcon);
        if (appCompatImageView_$_findCachedViewById != null) {
            appCompatImageView_$_findCachedViewById.setColorFilter(color, mode);
        }
    }

    public final void setRightIcon(@NotNull Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        AppCompatImageView appCompatImageView_$_findCachedViewById = _$_findCachedViewById(R.id.ivRightIcon);
        if (appCompatImageView_$_findCachedViewById != null) {
            appCompatImageView_$_findCachedViewById.setImageDrawable(drawable);
        }
    }

    public final void setRightIconColorFilter(@ColorInt int color, @NotNull PorterDuff.Mode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        AppCompatImageView appCompatImageView_$_findCachedViewById = _$_findCachedViewById(R.id.ivRightIcon);
        if (appCompatImageView_$_findCachedViewById != null) {
            appCompatImageView_$_findCachedViewById.setColorFilter(color, mode);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Alert(@NotNull final Context context, @LayoutRes int i, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.alerter_slide_in_from_top);
        Intrinsics.checkNotNullExpressionValue(animationLoadAnimation, "AnimationUtils.loadAnima…lerter_slide_in_from_top)");
        this.enterAnimation = animationLoadAnimation;
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.alerter_slide_out_to_top);
        Intrinsics.checkNotNullExpressionValue(animationLoadAnimation2, "AnimationUtils.loadAnima…alerter_slide_out_to_top)");
        this.exitAnimation = animationLoadAnimation2;
        this.duration = 3000L;
        this.showIcon = true;
        this.enableIconPulse = true;
        this.enableClickAnimation = true;
        this.enableRightIconPurse = true;
        this.isDismissible = true;
        this.buttons = new ArrayList<>();
        this.vibrationEnabled = true;
        this.layoutGravity = 48;
        this.layoutContainer = LazyKt.lazy(new Function0<View>() { // from class: com.tapadoo.alerter.Alert$layoutContainer$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final View invoke() {
                return this.this$0.findViewById(R.id.vAlertContentContainer);
            }
        });
        this.currentDisplay = LazyKt.lazy(new Function0<Display>() { // from class: com.tapadoo.alerter.Alert$currentDisplay$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @Nullable
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final Display invoke() {
                if (Build.VERSION.SDK_INT >= 30) {
                    return context.getDisplay();
                }
                Object systemService = context.getApplicationContext().getSystemService("window");
                if (systemService != null) {
                    return ((WindowManager) systemService).getDefaultDisplay();
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.WindowManager");
            }
        });
        this.navigationBarHeight = LazyKt.lazy(new Function0<Integer>() { // from class: com.tapadoo.alerter.Alert$navigationBarHeight$2
            {
                super(0);
            }

            public final int d() {
                return (this.this$0.getPhysicalScreenHeight() - this.this$0.getUsableScreenHeight()) - this.this$0.getCutoutsHeight();
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(d());
            }
        });
        View.inflate(context, R.layout.alerter_alert_view, this);
        int i3 = R.id.vAlertContentContainer;
        ViewStub vAlertContentContainer = (ViewStub) findViewById(i3);
        Intrinsics.checkNotNullExpressionValue(vAlertContentContainer, "vAlertContentContainer");
        vAlertContentContainer.setLayoutResource(i);
        ((ViewStub) findViewById(i3)).inflate();
        setHapticFeedbackEnabled(true);
        ViewCompat.setTranslationZ(this, IntCompanionObject.MAX_VALUE);
        ((LinearLayout) _$_findCachedViewById(R.id.llAlertBackground)).setOnClickListener(this);
    }
}
