package com.mathsolvenow.panda.ui.login;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.databinding.ViewLoginSubjectTypewriterBinding;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LoginSubjectTypewriterView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001;B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\fJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\fJ\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u000f\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\fJ\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\fJ\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010*R\u0016\u0010.\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u001c\u00100\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010/R\u0016\u00103\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u00104R\u0016\u00108\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u00107R\u0016\u0010:\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u00109¨\u0006<"}, d2 = {"Lcom/mathsolvenow/panda/ui/login/LoginSubjectTypewriterView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "onAttachedToWindow", "()V", "onDetachedFromWindow", "start", "stop", "", "", "c", "()Ljava/util/List;", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "h", "()J", "j", "", "show", "i", "(Z)V", "Lcom/mathsolvenow/panda/databinding/ViewLoginSubjectTypewriterBinding;", "a", "Lcom/mathsolvenow/panda/databinding/ViewLoginSubjectTypewriterBinding;", "binding", "Landroid/os/Handler;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/os/Handler;", "mainHandler", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "tickRunnable", "Landroid/animation/ValueAnimator;", "Landroid/animation/ValueAnimator;", "cursorAnimator", "e", "Z", "isRunning", "Ljava/util/List;", "words", "g", "I", "currentWordIndex", "Ljava/lang/String;", "displayedText", "Lcom/mathsolvenow/panda/ui/login/LoginSubjectTypewriterView$TypewriterMode;", "Lcom/mathsolvenow/panda/ui/login/LoginSubjectTypewriterView$TypewriterMode;", "mode", "J", "lastModeChangeTime", "TypewriterMode", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLoginSubjectTypewriterView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginSubjectTypewriterView.kt\ncom/mathsolvenow/panda/ui/login/LoginSubjectTypewriterView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,193:1\n1#2:194\n*E\n"})
public final class LoginSubjectTypewriterView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ViewLoginSubjectTypewriterBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Handler mainHandler;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Runnable tickRunnable;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public ValueAnimator cursorAnimator;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean isRunning;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public List<String> words;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int currentWordIndex;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public String displayedText;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public TypewriterMode mode;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public long lastModeChangeTime;

    /* JADX INFO: compiled from: LoginSubjectTypewriterView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/mathsolvenow/panda/ui/login/LoginSubjectTypewriterView$TypewriterMode;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum TypewriterMode {
        INITIAL_DELAY,
        TYPING,
        PAUSING_AFTER_TYPE,
        DELETING,
        PAUSING_AFTER_DELETE;

        public static final /* synthetic */ EnumEntries g = EnumEntriesKt.enumEntries(d());
    }

    /* JADX INFO: compiled from: LoginSubjectTypewriterView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TypewriterMode.values().length];
            try {
                iArr[TypewriterMode.INITIAL_DELAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TypewriterMode.TYPING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TypewriterMode.PAUSING_AFTER_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TypewriterMode.DELETING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TypewriterMode.PAUSING_AFTER_DELETE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LoginSubjectTypewriterView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void e(LoginSubjectTypewriterView loginSubjectTypewriterView) throws NoWhenBranchMatchedException {
        if (loginSubjectTypewriterView.isRunning) {
            loginSubjectTypewriterView.j();
            loginSubjectTypewriterView.d();
        }
    }

    public static final void g(LoginSubjectTypewriterView loginSubjectTypewriterView, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "animator");
        View view = loginSubjectTypewriterView.binding.viewCursor;
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public final List<String> c() {
        return CollectionsKt.listOf(new String[]{getContext().getString(R.string.photograph_subject_math), getContext().getString(R.string.photograph_subject_physics), getContext().getString(R.string.photograph_subject_chemistry), getContext().getString(R.string.login_copy_allsubject)});
    }

    public final void d() {
        if (this.isRunning) {
            Runnable runnable = new Runnable() { // from class: com.mathsolvenow.panda.ui.login.b0
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                @Override // java.lang.Runnable
                public final void run() throws NoWhenBranchMatchedException {
                    LoginSubjectTypewriterView.e(this.a);
                }
            };
            this.tickRunnable = runnable;
            this.mainHandler.postDelayed(runnable, h());
        }
    }

    public final void f() {
        ValueAnimator valueAnimator = this.cursorAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.binding.viewCursor.setAlpha(1.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.setRepeatMode(2);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.mathsolvenow.panda.ui.login.c0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                LoginSubjectTypewriterView.g(this.a, valueAnimator2);
            }
        });
        valueAnimatorOfFloat.start();
        this.cursorAnimator = valueAnimatorOfFloat;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final long h() throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[this.mode.ordinal()];
        if (i == 1) {
            return 100L;
        }
        if (i == 2) {
            return 80L;
        }
        if (i == 3) {
            return 100L;
        }
        if (i == 4) {
            return 50L;
        }
        if (i == 5) {
            return 100L;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void i(boolean show) {
        this.binding.viewCursor.setVisibility(show ? 0 : 4);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void j() throws NoWhenBranchMatchedException {
        boolean z;
        if (this.words.isEmpty()) {
            return;
        }
        String str = this.words.get(this.currentWordIndex);
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.lastModeChangeTime;
        String strSubstring = this.displayedText;
        int i = WhenMappings.$EnumSwitchMapping$0[this.mode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (jElapsedRealtime >= (this.currentWordIndex == CollectionsKt.getLastIndex(this.words) ? 800L : 150L)) {
                            this.currentWordIndex = (this.currentWordIndex + 1) % this.words.size();
                            this.mode = TypewriterMode.TYPING;
                            this.lastModeChangeTime = SystemClock.elapsedRealtime();
                            strSubstring = "";
                            z = true;
                        }
                    } else if (this.displayedText.length() > 0) {
                        strSubstring = StringsKt.dropLast(this.displayedText, 1);
                        z = true;
                    } else {
                        this.mode = TypewriterMode.PAUSING_AFTER_DELETE;
                        this.lastModeChangeTime = SystemClock.elapsedRealtime();
                    }
                } else if (jElapsedRealtime >= 600) {
                    this.mode = TypewriterMode.DELETING;
                    this.lastModeChangeTime = SystemClock.elapsedRealtime();
                }
                z = false;
            } else if (this.displayedText.length() < str.length()) {
                strSubstring = str.substring(0, this.displayedText.length() + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                z = true;
            } else {
                this.mode = TypewriterMode.PAUSING_AFTER_TYPE;
                this.lastModeChangeTime = SystemClock.elapsedRealtime();
                z = false;
            }
        } else if (jElapsedRealtime >= 300) {
            this.mode = TypewriterMode.TYPING;
            this.lastModeChangeTime = SystemClock.elapsedRealtime();
            z = true;
        } else {
            z = false;
        }
        if (z && !Intrinsics.areEqual(strSubstring, this.displayedText)) {
            this.displayedText = strSubstring;
            this.binding.tvSubject.setText(strSubstring);
        }
        TypewriterMode typewriterMode = this.mode;
        i(typewriterMode == TypewriterMode.TYPING || typewriterMode == TypewriterMode.DELETING);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.words = c();
        start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        stop();
        super.onDetachedFromWindow();
    }

    public final void start() {
        stop();
        this.isRunning = true;
        if (this.words.isEmpty()) {
            this.words = c();
        }
        this.currentWordIndex = 0;
        this.displayedText = "";
        this.mode = TypewriterMode.INITIAL_DELAY;
        this.lastModeChangeTime = SystemClock.elapsedRealtime();
        this.binding.tvSubject.setText("");
        i(true);
        f();
        d();
    }

    public final void stop() {
        this.isRunning = false;
        Runnable runnable = this.tickRunnable;
        if (runnable != null) {
            this.mainHandler.removeCallbacks(runnable);
        }
        this.tickRunnable = null;
        ValueAnimator valueAnimator = this.cursorAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.cursorAnimator = null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LoginSubjectTypewriterView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ LoginSubjectTypewriterView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LoginSubjectTypewriterView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewLoginSubjectTypewriterBinding viewLoginSubjectTypewriterBindingInflate = ViewLoginSubjectTypewriterBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewLoginSubjectTypewriterBindingInflate, "inflate(...)");
        this.binding = viewLoginSubjectTypewriterBindingInflate;
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.words = CollectionsKt.emptyList();
        this.displayedText = "";
        this.mode = TypewriterMode.INITIAL_DELAY;
    }
}
