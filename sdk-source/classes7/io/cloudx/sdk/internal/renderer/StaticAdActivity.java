package io.cloudx.sdk.internal.renderer;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedCallback;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StaticAdActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\b\u001a\u00020\u0005H\u0014¨\u0006\n"}, d2 = {"Lio/cloudx/sdk/internal/renderer/StaticAdActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStaticAdActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StaticAdActivity.kt\nio/cloudx/sdk/internal/renderer/StaticAdActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,124:1\n1#2:125\n*E\n"})
public final class StaticAdActivity extends ComponentActivity {

    @Nullable
    public static StaticWebView a;

    @Nullable
    public static StaticAdActivity b;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final MutableStateFlow<Boolean> c = StateFlowKt.MutableStateFlow(Boolean.FALSE);

    /* JADX INFO: compiled from: StaticAdActivity.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0003R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\fR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lio/cloudx/sdk/internal/renderer/StaticAdActivity$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lio/cloudx/sdk/internal/renderer/StaticWebView;", "staticWebView", "", "show", "(Landroid/content/Context;Lio/cloudx/sdk/internal/renderer/StaticWebView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lio/cloudx/sdk/internal/renderer/StaticWebView;", "Lio/cloudx/sdk/internal/renderer/StaticAdActivity;", "currentActivity", "Lio/cloudx/sdk/internal/renderer/StaticAdActivity;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "dismiss", "Lkotlinx/coroutines/flow/MutableStateFlow;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a() {
            StaticAdActivity.c.setValue(Boolean.TRUE);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Nullable
        public final Object show(@NotNull Context context, @NotNull StaticWebView staticWebView, @NotNull Continuation<? super Unit> continuation) {
            StaticAdActivity$Companion$show$1 staticAdActivity$Companion$show$1;
            if (continuation instanceof StaticAdActivity$Companion$show$1) {
                staticAdActivity$Companion$show$1 = (StaticAdActivity$Companion$show$1) continuation;
                int i = staticAdActivity$Companion$show$1.label;
                if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                    staticAdActivity$Companion$show$1.label = i - IntCompanionObject.MIN_VALUE;
                } else {
                    staticAdActivity$Companion$show$1 = new StaticAdActivity$Companion$show$1(this, continuation);
                }
            } else {
                staticAdActivity$Companion$show$1 = new StaticAdActivity$Companion$show$1(this, continuation);
            }
            Object objFirst = staticAdActivity$Companion$show$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = staticAdActivity$Companion$show$1.label;
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(objFirst);
                    StaticAdActivity.a = staticWebView;
                    Intent intent = new Intent(context, (Class<?>) StaticAdActivity.class);
                    intent.addFlags(268435456);
                    context.startActivity(intent);
                    MutableStateFlow mutableStateFlow = StaticAdActivity.c;
                    StaticAdActivity$Companion$show$2 staticAdActivity$Companion$show$2 = new StaticAdActivity$Companion$show$2(null);
                    staticAdActivity$Companion$show$1.label = 1;
                    objFirst = FlowKt.first(mutableStateFlow, staticAdActivity$Companion$show$2, staticAdActivity$Companion$show$1);
                    if (objFirst == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objFirst);
                }
                ((Boolean) objFirst).booleanValue();
                StaticAdActivity.c.setValue(Boxing.boxBoolean(false));
                ComponentActivity componentActivity = StaticAdActivity.b;
                if (componentActivity != null) {
                    componentActivity.finish();
                }
                StaticAdActivity.a = null;
                return Unit.INSTANCE;
            } catch (Throwable th) {
                StaticAdActivity.c.setValue(Boxing.boxBoolean(false));
                ComponentActivity componentActivity2 = StaticAdActivity.b;
                if (componentActivity2 != null) {
                    componentActivity2.finish();
                }
                StaticAdActivity.a = null;
                throw th;
            }
        }

        public Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void i(StaticAdActivity staticAdActivity, View view) {
        INSTANCE.a();
        staticAdActivity.finish();
    }

    public static final WindowInsetsCompat j(int i, int i2, int i3, int i4, Button button, int i5, int i6, View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        v.setPadding(i + insets2.left, i2 + insets2.top, i3 + insets2.right, i4 + insets2.bottom);
        ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = i5 + insets2.top;
        layoutParams2.rightMargin = i6 + insets2.right;
        button.setLayoutParams(layoutParams2);
        return WindowInsetsCompat.CONSUMED;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = this;
        StaticWebView staticWebView = a;
        if (staticWebView == null) {
            INSTANCE.a();
            return;
        }
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        staticWebView.setVisibility(0);
        staticWebView.setFitsSystemWindows(false);
        frameLayout.addView(staticWebView, new FrameLayout.LayoutParams(-1, -1));
        final Button button = new Button(this);
        button.setText("Close");
        button.setOnClickListener(new View.OnClickListener() { // from class: io.cloudx.sdk.internal.renderer.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StaticAdActivity.i(this.a, view);
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388661);
        frameLayout.addView(button, layoutParams);
        final int paddingLeft = frameLayout.getPaddingLeft();
        final int paddingTop = frameLayout.getPaddingTop();
        final int paddingRight = frameLayout.getPaddingRight();
        final int paddingBottom = frameLayout.getPaddingBottom();
        final int i = layoutParams.topMargin;
        final int i2 = layoutParams.rightMargin;
        ViewCompat.setOnApplyWindowInsetsListener(frameLayout, new OnApplyWindowInsetsListener() { // from class: io.cloudx.sdk.internal.renderer.b
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return StaticAdActivity.j(paddingLeft, paddingTop, paddingRight, paddingBottom, button, i, i2, view, windowInsetsCompat);
            }
        });
        ViewCompat.requestApplyInsets(frameLayout);
        setContentView(frameLayout);
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: io.cloudx.sdk.internal.renderer.StaticAdActivity.onCreate.2
            {
                super(true);
            }

            public void handleOnBackPressed() {
                StaticAdActivity.INSTANCE.a();
                StaticAdActivity.this.finish();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDestroy() {
        super/*android.app.Activity*/.onDestroy();
        b = null;
    }
}
