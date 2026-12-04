package com.mathsolvenow.panda.ui.view;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.airbnb.lottie.LottieAnimationView;
import com.hjq.shape.view.ShapeEditText;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FollowupInputView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\f0\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u0019\u001a\u00020\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0004\b\u0019\u0010\u0014J\r\u0010\u001a\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\fH\u0014¢\u0006\u0004\b%\u0010\u001dJ\u000f\u0010&\u001a\u00020\fH\u0002¢\u0006\u0004\b&\u0010\u001dJ\u000f\u0010'\u001a\u00020\fH\u0002¢\u0006\u0004\b'\u0010\u001dR\u0014\u0010*\u001a\u00020\u00168\u0002X\u0082D¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\u000f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u00102R\u001e\u00105\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R$\u00108\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u001e\u00109\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u00104R\u0016\u0010;\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00102R\u0018\u0010=\u001a\u00020\u0006*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u0010<¨\u0006>"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/FollowupInputView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "locked", "", "setLocked", "(Z)V", "isLocked", "()Z", "Lkotlin/Function0;", "callback", "setOnLockedClickCallback", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function1;", "", "setOnTextChangedCallback", "(Lkotlin/jvm/functions/Function1;)V", "setOnUnlockCallback", "getText", "()Ljava/lang/String;", "clearText", "()V", "Lcom/hjq/shape/view/ShapeEditText;", "getEditText", "()Lcom/hjq/shape/view/ShapeEditText;", "Landroid/view/MotionEvent;", "ev", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "onAttachedToWindow", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "g", "a", "Ljava/lang/String;", "TAG", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/hjq/shape/view/ShapeEditText;", "editText", "Lcom/airbnb/lottie/LottieAnimationView;", "c", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieView", "Z", "e", "Lkotlin/jvm/functions/Function0;", "onLockedClickCallback", "f", "Lkotlin/jvm/functions/Function1;", "onTextChangedCallback", "onUnlockCallback", "h", "hasSetupVipListener", "(I)I", "dp", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFollowupInputView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FollowupInputView.kt\ncom/mathsolvenow/panda/ui/view/FollowupInputView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,229:1\n256#2,2:230\n*S KotlinDebug\n*F\n+ 1 FollowupInputView.kt\ncom/mathsolvenow/panda/ui/view/FollowupInputView\n*L\n126#1:230,2\n*E\n"})
public final class FollowupInputView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public ShapeEditText editText;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public LottieAnimationView lottieView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean isLocked;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onLockedClickCallback;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public Function1<? super String, Unit> onTextChangedCallback;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onUnlockCallback;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean hasSetupVipListener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FollowupInputView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void e(FollowupInputView followupInputView, View view) {
        if (followupInputView.isLocked) {
            LogUtils.INSTANCE.debugInfo(followupInputView.TAG, "锁定状态点击，触发回调");
            Function0<Unit> function0 = followupInputView.onLockedClickCallback;
            if (function0 != null) {
                function0.invoke();
            }
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Followup_FreeLimit_Click);
        }
    }

    public static final void f(FollowupInputView followupInputView, View view, boolean z) {
        if (followupInputView.isLocked && z) {
            ShapeEditText shapeEditText = followupInputView.editText;
            if (shapeEditText != null) {
                shapeEditText.clearFocus();
            }
            Function0<Unit> function0 = followupInputView.onLockedClickCallback;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public final int c(int i) {
        return (int) ((i * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final void clearText() {
        Editable text;
        ShapeEditText shapeEditText = this.editText;
        if (shapeEditText == null || (text = shapeEditText.getText()) == null) {
            return;
        }
        text.clear();
    }

    public final void d() {
        LayoutInflater.from(getContext()).inflate(R.layout.view_followup_input, (ViewGroup) this, true);
        this.editText = findViewById(R.id.followupEditText);
        LottieAnimationView lottieAnimationViewFindViewById = findViewById(R.id.followupLottieView);
        this.lottieView = lottieAnimationViewFindViewById;
        if (lottieAnimationViewFindViewById != null) {
            lottieAnimationViewFindViewById.setAnimation("lottie/followup_unlock.json");
            lottieAnimationViewFindViewById.setRepeatCount(-1);
        }
        ShapeEditText shapeEditText = this.editText;
        if (shapeEditText != null) {
            shapeEditText.addTextChangedListener(new TextWatcher() { // from class: com.mathsolvenow.panda.ui.view.FollowupInputView$initView$2
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable s) {
                    String string;
                    Function1 function1 = this.a.onTextChangedCallback;
                    if (function1 != null) {
                        if (s == null || (string = s.toString()) == null) {
                            string = "";
                        }
                        function1.invoke(string);
                    }
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                }
            });
        }
        setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FollowupInputView.e(this.a, view);
            }
        });
        ShapeEditText shapeEditText2 = this.editText;
        if (shapeEditText2 != null) {
            shapeEditText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.mathsolvenow.panda.ui.view.a0
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    FollowupInputView.f(this.a, view, z);
                }
            });
        }
    }

    public final void g() {
        LifecycleOwner lifecycleOwner;
        if (this.hasSetupVipListener || (lifecycleOwner = ViewTreeLifecycleOwner.get(this)) == null) {
            return;
        }
        lifecycleOwner.getLifecycle().addObserver(new FollowupInputView$setupVipBuyListener$1(this, lifecycleOwner));
    }

    @Nullable
    public final ShapeEditText getEditText() {
        return this.editText;
    }

    @NotNull
    public final String getText() {
        Editable text;
        String string;
        String string2;
        ShapeEditText shapeEditText = this.editText;
        return (shapeEditText == null || (text = shapeEditText.getText()) == null || (string = text.toString()) == null || (string2 = StringsKt.trim(string).toString()) == null) ? "" : string2;
    }

    /* JADX INFO: renamed from: isLocked, reason: from getter */
    public final boolean getIsLocked() {
        return this.isLocked;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        g();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@Nullable MotionEvent ev) {
        if (this.isLocked) {
            return true;
        }
        return super.onInterceptTouchEvent(ev);
    }

    public final void setLocked(boolean locked) {
        if (this.isLocked == locked) {
            return;
        }
        if (locked) {
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Followup_FreeLimit_Lock);
        }
        this.isLocked = locked;
        LogUtils.INSTANCE.debugInfo(this.TAG, "设置限制状态: locked=" + locked);
        ShapeEditText shapeEditText = this.editText;
        if (shapeEditText != null) {
            shapeEditText.setFocusable(!locked);
            shapeEditText.setFocusableInTouchMode(!locked);
            shapeEditText.setClickable(!locked);
            if (locked) {
                shapeEditText.setHint(shapeEditText.getContext().getString(R.string.unlock_unlimited_followups));
                shapeEditText.setText("");
                shapeEditText.setPadding(c(40), shapeEditText.getPaddingTop(), shapeEditText.getPaddingRight(), shapeEditText.getPaddingBottom());
            } else {
                shapeEditText.setHint(shapeEditText.getContext().getString(R.string.ask_follow_up));
                shapeEditText.setPadding(c(12), shapeEditText.getPaddingTop(), shapeEditText.getPaddingRight(), shapeEditText.getPaddingBottom());
            }
        }
        LottieAnimationView lottieAnimationView = this.lottieView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(locked ? 0 : 8);
        }
        if (locked) {
            LottieAnimationView lottieAnimationView2 = this.lottieView;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.playAnimation();
                return;
            }
            return;
        }
        LottieAnimationView lottieAnimationView3 = this.lottieView;
        if (lottieAnimationView3 != null) {
            lottieAnimationView3.pauseAnimation();
        }
    }

    public final void setOnLockedClickCallback(@NotNull Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.onLockedClickCallback = callback;
    }

    public final void setOnTextChangedCallback(@NotNull Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.onTextChangedCallback = callback;
    }

    public final void setOnUnlockCallback(@NotNull Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.onUnlockCallback = callback;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FollowupInputView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ FollowupInputView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FollowupInputView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "FollowupInputView";
        d();
    }
}
